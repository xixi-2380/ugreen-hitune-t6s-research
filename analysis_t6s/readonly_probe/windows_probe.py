"""Read-only T6s queries over Windows Bluetooth SPP, independent of ADB."""
import argparse
import binascii
import ctypes
import json
import re
import select
import socket
import struct
import subprocess
import time
import uuid
from pathlib import Path


SERVICE_ID = uuid.UUID('00001101-0000-1000-8000-00805f9b34fb')
QUERIES = {
    'version': 'AABBCC0101002190',
    'state': 'AABBCC0401003191',
    'ug1_eq': 'AABBCC200101B05A',
    'rcsp_eq': 'FEDCBAC007000601FF00001010EF',
    'rcsp_keys': 'FEDCBAC0C1000502FFFFFFFFEF',
}


def paired_address():
    command = r"""
$devices = Get-PnpDevice -Class Bluetooth -PresentOnly -ErrorAction Stop |
    Where-Object { $_.FriendlyName -eq 'UGREEN HiTune T6s' }
foreach ($device in $devices) {
    if ($device.InstanceId -match '^BTHENUM\\DEV_([0-9A-Fa-f]{12})\\') { $Matches[1] }
}
"""
    result = subprocess.run(['powershell.exe', '-NoProfile', '-NonInteractive', '-Command', command],
                            check=True, capture_output=True, timeout=15)
    addresses = set(re.findall(rb'(?m)^[0-9A-Fa-f]{12}\r?$', result.stdout))
    if len(addresses) != 1:
        raise RuntimeError('Expected one previously paired UGREEN HiTune T6s in Windows')
    return int(addresses.pop().strip(), 16)


def connect_spp(sock, address):
    # Windows SDK ws2bth.h packs SOCKADDR_BTH on one-byte boundaries.
    target = struct.pack('<HQ16sI', socket.AF_BLUETOOTH, address, SERVICE_ID.bytes_le, 0)
    winsock = ctypes.WinDLL('Ws2_32.dll')
    winsock.connect.argtypes = [ctypes.c_size_t, ctypes.c_void_p, ctypes.c_int]
    sock.setblocking(False)
    if winsock.connect(sock.fileno(), ctypes.create_string_buffer(target), len(target)) != 0:
        error = winsock.WSAGetLastError()
        if error != 10035:  # WSAEWOULDBLOCK
            raise OSError(error, 'Windows RFCOMM connect failed')
        _, ready, failed = select.select([], [sock], [sock], 12)
        if not (ready or failed):
            raise TimeoutError('No response opening the Windows RFCOMM control connection')
        error = sock.getsockopt(socket.SOL_SOCKET, socket.SO_ERROR)
        if error:
            raise OSError(error, 'Windows RFCOMM connect failed')


def version_reply(stream):
    for match in re.finditer(b'\xdd\xee\xff\x01\x01\x06', stream):
        frame = stream[match.start():match.start() + 14]
        if len(frame) == 14 and binascii.crc_hqx(frame[3:-2], 0xffff) == int.from_bytes(frame[-2:], 'little'):
            payload = frame[6:-2]
            return ['.'.join(map(str, payload[i:i + 3])) for i in (0, 3)]
    return None


def collect(sock, name, record, seconds):
    packet = bytes.fromhex(QUERIES[name])
    sock.settimeout(3)
    sock.sendall(packet)
    record('tx', name, packet.hex().upper())
    deadline = time.monotonic() + seconds
    data = bytearray()
    while time.monotonic() < deadline:
        sock.settimeout(max(0.01, deadline - time.monotonic()))
        try:
            chunk = sock.recv(4096)
        except TimeoutError:
            break
        if not chunk:
            raise ConnectionError('Earbuds closed the RFCOMM connection')
        record('rx', name, chunk.hex().upper())
        data.extend(chunk)
        if len(data) > 65536:
            raise RuntimeError('Receive limit exceeded')
        if name == 'version' and version_reply(data):
            break
    return data


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('capture', type=Path)
    args = parser.parse_args()
    with args.capture.open('x', encoding='utf-8') as out:
        def record(kind, query, value):
            event = {'time': time.time(), 'kind': kind, 'query': query, 'value': value}
            print(json.dumps(event), file=out, flush=True)

        phase = 'device_lookup'
        try:
            address = paired_address()
            phase = 'connect'
            record('event', phase, 'paired_device_found')
            with socket.socket(socket.AF_BLUETOOTH, socket.SOCK_STREAM, socket.BTPROTO_RFCOMM) as sock:
                connect_spp(sock, address)
                record('event', phase, 'connected')
                phase = 'version'
                version = version_reply(collect(sock, phase, record, 4))
                if version is None:
                    raise RuntimeError('No valid UG1 version response')
                record('event', phase, version)
                for phase in ('state', 'ug1_eq', 'rcsp_eq', 'rcsp_keys'):
                    collect(sock, phase, record, 5)
            record('event', 'end', 'complete')
        except (OSError, RuntimeError, subprocess.SubprocessError) as error:
            record('error', phase, str(error))
            parser.exit(1, f'{phase}: {error}\n')


if __name__ == '__main__':
    main()
