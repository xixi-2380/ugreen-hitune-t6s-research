"""Extract AVRCP button commands from an Android HCI snoop file or bugreport ZIP."""
import argparse
from contextlib import contextmanager
import json
from pathlib import Path, PurePosixPath
import re
import struct
import zipfile


SNOOP_EPOCH = 0x00DCDDB30F2F8000
AVCTP_PSM = 0x0017
BUTTONS = {0x41: 'volume_up', 0x42: 'volume_down', 0x44: 'play', 0x45: 'stop',
           0x46: 'pause', 0x48: 'rewind', 0x49: 'fast_forward',
           0x4B: 'next', 0x4C: 'previous'}


@contextmanager
def snoop_stream(path, entry):
    if not zipfile.is_zipfile(path):
        if entry:
            raise ValueError('--entry requires a bugreport ZIP')
        with path.open('rb') as stream:
            yield stream
        return
    with zipfile.ZipFile(path) as archive:
        entries = [name for name in archive.namelist()
                   if PurePosixPath(name).name in ('btsnoop_hci.log', 'btsnoop_hci.log.last')]
        if entry:
            if entry not in entries:
                raise ValueError('Specified entry is not an Android HCI snoop log')
        elif len(entries) == 1:
            entry = entries[0]
        else:
            raise ValueError(f'Choose an exact --entry from {entries!r}. A compressed btsnooz summary requires conversion first.')
        with archive.open(entry) as stream:
            yield stream


def l2cap_signals(data):
    offset = 0
    while offset + 4 <= len(data):
        code, identifier, length = struct.unpack_from('<BBH', data, offset)
        offset += 4
        if offset + length > len(data):
            break
        yield code, identifier, data[offset:offset + length]
        offset += length


def decode(stream, peer=None, start=None, end=None):
    if stream.read(16) != b'btsnoop\0' + struct.pack('>II', 1, 1002):
        raise ValueError('Expected a version 1 btsnoop file using HCI UART (H4)')
    links = {}
    pending = {}
    channels = set()
    fragments = {}
    events = []
    channel_count = records = truncated = unbound_commands = matching_links = 0

    def forget_link(handle):
        links.pop(handle, None)
        for table in (pending, fragments):
            for key in list(table):
                if key[0] == handle:
                    del table[key]
        channels.difference_update([key for key in channels if key[0] == handle])

    while header := stream.read(24):
        if len(header) != 24:
            raise ValueError('Incomplete btsnoop record header')
        original, included, flags, _, timestamp = struct.unpack('>IIIIQ', header)
        if not 0 < included <= min(original, 65540):
            raise ValueError('Invalid btsnoop record length')
        packet = stream.read(included)
        if len(packet) != included:
            raise ValueError('Incomplete btsnoop packet')
        records += 1
        incoming = bool(flags & 1)
        timestamp_ms = (timestamp - SNOOP_EPOCH) // 1000
        if included < original:
            truncated += 1
            if packet[0] == 2 and len(packet) >= 3:
                handle = struct.unpack_from('<H', packet, 1)[0] & 0xfff
                fragments.pop((handle, incoming), None)
            continue
        if packet[0] == 4 and len(packet) >= 6 and len(packet) == packet[2] + 3 and packet[3] == 0:
            if packet[1] in (3, 5):
                handle = struct.unpack_from('<H', packet, 4)[0] & 0xfff
                forget_link(handle)
                if packet[1] == 3 and len(packet) >= 14 and packet[12] == 1:
                    links[handle] = packet[6:12][::-1]
                    if peer is None or links[handle] == peer:
                        matching_links += 1
        if packet[0] != 2 or len(packet) < 5:
            continue
        header_word, acl_size = struct.unpack_from('<HH', packet, 1)
        if len(packet) != acl_size + 5:
            continue
        handle = header_word & 0xfff
        if peer is not None and links.get(handle) != peer:
            continue
        key = (handle, incoming)
        if (header_word >> 12) & 3 == 1:
            if key not in fragments:
                continue
            pdu = fragments.pop(key) + packet[5:]
        else:
            fragments.pop(key, None)
            pdu = packet[5:]
        if len(pdu) < 4:
            continue
        size, cid = struct.unpack_from('<HH', pdu)
        if len(pdu) < size + 4:
            fragments[key] = pdu
            continue
        if len(pdu) != size + 4:
            continue
        data = pdu[4:]
        if cid == 1:
            for code, identifier, payload in l2cap_signals(data):
                if code == 2 and len(payload) == 4:
                    psm, source = struct.unpack('<HH', payload)
                    pending[handle, incoming, identifier] = (psm, source)
                elif code == 3 and len(payload) == 8:
                    dest, source, result, _ = struct.unpack('<HHHH', payload)
                    request = (handle, not incoming, identifier)
                    if result == 0 and pending.get(request) == (AVCTP_PSM, source) and min(source, dest) >= 0x40:
                        channels.update(((handle, not incoming, dest), (handle, incoming, source)))
                        channel_count += 1
                    if result != 1:  # Pending responses may be followed by success.
                        pending.pop(request, None)
                elif code in (6, 7) and len(payload) == 4:
                    dest, source = struct.unpack('<HH', payload)
                    direction = incoming if code == 6 else not incoming
                    channels.discard((handle, direction, dest))
                    channels.discard((handle, not direction, source))
            continue
        if (start is not None and timestamp_ms < start) or (end is not None and timestamp_ms > end):
            continue
        # Single AVCTP command with AVRCP PID, AV/C control and panel pass-through opcode.
        if (len(data) < 8 or data[0] & 15 or data[1:6] != b'\x11\x0e\x00\x48\x7c'
                or len(data) != 8 + data[7]):
            continue
        if (handle, incoming, cid) not in channels:
            unbound_commands += 1
            continue
        button = data[6] & 127
        events.append({'time_ms': timestamp_ms, 'direction': 'received' if incoming else 'sent',
                       'button': BUTTONS.get(button, f'0x{button:02X}'),
                       'edge': 'release' if data[6] & 128 else 'press'})
    return {'records': records, 'truncated_records': truncated, 'matching_classic_links': matching_links,
            'avctp_channels_opened': channel_count,
            'unbound_pass_through_candidates': unbound_commands, 'events': events}


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('capture', type=Path)
    parser.add_argument('--entry', help='Exact member name if the ZIP has multiple HCI logs')
    parser.add_argument('--peer', help='Optional paired classic Bluetooth MAC (never emitted)')
    parser.add_argument('--window', type=Path, help='Existing phone/windows gesture result JSON with time bounds')
    args = parser.parse_args()
    peer = re.sub('[:-]', '', args.peer) if args.peer else None
    if peer is not None and not re.fullmatch('[0-9A-Fa-f]{12}', peer):
        parser.error('--peer must be a 12-digit Bluetooth MAC')
    try:
        window = json.loads(args.window.read_text(encoding='utf-8')) if args.window else {}
        start, end = window.get('begin_phone_time'), window.get('end_phone_time')
        if args.window and (not isinstance(start, int) or not isinstance(end, int) or start > end):
            raise ValueError('Invalid gesture window timestamps')
        with snoop_stream(args.capture, args.entry) as stream:
            report = decode(stream, bytes.fromhex(peer) if peer else None, start, end)
        print(json.dumps(report, indent=2))
    except (ValueError, OSError) as error:
        parser.exit(1, f'{error}\n')


if __name__ == '__main__':
    main()
