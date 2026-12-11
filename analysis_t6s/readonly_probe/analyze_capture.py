from pathlib import Path
import binascii
import json
import subprocess

root = Path(__file__).resolve().parent
adb = root.parent/'tools/platform-tools/adb.exe'
capture_path = root.parent/'device_capture/probe-capture.jsonl'
raw = subprocess.run([str(adb), 'exec-out', 'run-as', 'org.ugreenresearch.t6sreadonly',
                      'cat', 'files/capture.jsonl'], check=True, capture_output=True).stdout
capture_path.write_bytes(raw)
observed = int(subprocess.run([str(adb), 'shell', 'date', '+%s'],
                             check=True, capture_output=True, text=True).stdout.strip())*1000
events = [json.loads(line) for line in raw.splitlines() if line.strip()]

def modbus(data):
    value = 65535
    for byte in data:
        value ^= byte
        for _ in range(8):
            value = value >> 1 ^ 0xa001 if value & 1 else value >> 1
    return value

requests = []
for event in events:
    if event['kind'] != 'tx':
        continue
    packet = bytes.fromhex(event['value'])
    cmd = packet[3]
    assert cmd in (1, 4, 13, 32), f'Unexpected command: {cmd}'
    assert packet[:3] == bytes.fromhex('AABBCC')
    assert packet[4:6] == bytes([1, 1 if cmd == 32 else 0])
    assert modbus(packet[3:-2]) == int.from_bytes(packet[-2:], 'little')
    requests.append({'time': event['time'], 'command': cmd})

stream = b''.join(bytes.fromhex(e['value']) for e in events if e['kind'] == 'rx')
frames = []
for offset in range(len(stream)-8):
    if stream[offset:offset+3] != bytes.fromhex('DDEEFF'):
        continue
    size = stream[offset+5]+8
    frame = stream[offset:offset+size]
    if len(frame) != size:
        continue
    if binascii.crc_hqx(frame[3:-2], 65535) != int.from_bytes(frame[-2:], 'little'):
        continue
    frames.append(frame)

summary = {'requests_checked': len(requests), 'all_requests_read_only': True,
           'response_checksum': 'CRC-16/CCITT-FALSE, little-endian',
           'valid_response_commands': [frame[3] for frame in frames]}
for frame in frames:
    payload = frame[6:-2]
    if frame[3] == 1 and len(payload) == 6:
        summary['firmware_left'] = '.'.join(str(x) for x in payload[:3])
        summary['firmware_right'] = '.'.join(str(x) for x in payload[3:])
    if frame[3] == 4 and len(payload) >= 16:
        summary['device_state'] = dict(zip(['left_battery','right_battery','case_battery_raw',
                                          'noise_mode','eq_mode','dual_link'], payload[:6]))
    if frame[3] == 13:
        summary.setdefault('connected_device_slots', []).append(payload[1])
eq = [r for r in requests if r['command'] == 32]
if eq:
    time = eq[-1]['time']
    rx_after = b''.join(bytes.fromhex(e['value']) for e in events
                        if e['kind'] == 'rx' and e['time'] >= time)
    summary['eq_query'] = {'elapsed_seconds': max(0, (observed-time)/1000),
                           'received_bytes_after_query': len(rx_after),
                           'app_frame_header_for_cmd32_seen': bytes.fromhex('DDEEFF20') in rx_after}
summary['transport_errors'] = [e['value'] for e in events if e['kind'] == 'error']
path = root.parent/'device_capture/probe-summary.json'
path.write_text(json.dumps(summary, ensure_ascii=False, indent=2)+'\n', encoding='utf8')
print(json.dumps(summary, ensure_ascii=False, indent=2))
