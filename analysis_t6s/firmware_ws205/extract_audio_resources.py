"""Extract the CRC-checked WS205 0.3.0 audio resource entries offline."""

from binascii import crc_hqx
from hashlib import sha256
from pathlib import Path
import struct
import sys


root = Path(__file__).resolve().parent
tools = root.parent / "tools" / "jl-misctools"
sys.path[:0] = [str(tools / "deps"), str(tools / "firmware")]
from jltech.cipher import jl_sfc_cipher

image = (root / "update_WS205_CN_v0.3.0_251120.ufw").read_bytes()
flash = bytearray(image[0x400:0xC7400])
if len(flash) != 0xC7000:
    raise ValueError("Unexpected flash image length")
base = 0x2020
# Decode from the SFC base. Resuming a block cipher at an unaligned resource
# header uses the wrong per-block position, even with the correct key.
jl_sfc_cipher(flash, base, len(flash) - base, base, 9734)

output = root / "audio_resources"
output.mkdir(exist_ok=True)
offset = 0xC062F
for expected_name in ("p11_code.bin", "scene.bin", "stream.bin", "config.dat"):
    header_crc, data_crc, relative, size, flags, _, last, raw_name = struct.unpack_from(
        "<HHIIBBH16s", flash, offset
    )
    name = raw_name.split(b"\0", 1)[0].decode("ascii")
    if name != expected_name or flags != 0x82 or not 32 <= relative < size <= len(flash) - offset:
        raise ValueError(f"Unexpected entry at {offset:#x}: {name!r}")
    data = flash[offset + relative:offset + size]
    if crc_hqx(flash[offset + 2:offset + 32], 0) != header_crc or crc_hqx(data, 0) != data_crc:
        raise ValueError(f"CRC mismatch in {name}")
    if name in ("scene.bin", "stream.bin"):
        (output / name).write_bytes(data)
    print(f"{name} at {offset:#08x}: {len(data)} bytes, CRC {data_crc:04x}, SHA256 {sha256(data).hexdigest()}")
    if bool(last) != (name == "config.dat"):
        raise ValueError(f"Unexpected end marker in {name}")
    offset += size
