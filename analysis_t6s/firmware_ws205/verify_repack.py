"""Verify an offline, in-memory round trip of the official WS205 0.3.0 UFW."""

from binascii import crc_hqx
import argparse
from hashlib import sha256
import json
from pathlib import Path
import struct
import sys


ROOT = Path(__file__).resolve().parent
TOOLS = ROOT.parent / "tools" / "jl-misctools"
sys.path[:0] = [str(TOOLS / "deps"), str(TOOLS / "firmware")]
from jltech.chipkeybin import chipkeybin_decode
from jltech.cipher import jl_enc_cipher, jl_sfc_cipher


UFW = ROOT / "update_WS205_CN_v0.3.0_251120.ufw"
ORIGINAL_HASH = "2fc43054a7986af067594c0b1af70ae9abd7aaff067d3427c3b0f1f9e29c61b3"
HEADER_SIZE = 0x40
ENTRY_SIZE = 0x50
FLASH_START = 0x400
FLASH_END = 0xC7400
APP_BASE = 0x2020
APP_END = 0xA1EBC
APP_HEADER = APP_BASE + 32
APP_DATA = APP_BASE + 0x100
APP_DATA_END = APP_DATA + 654746
APP_LOAD = 0x06000100
EQ_GROUP_READ = 0x0600FD96
STREAM_HEADER = 0xC3859
STREAM_DATA = STREAM_HEADER + 32
STREAM_END = STREAM_DATA + 0x3000
BAND_OFFSET = 0xFEB + 8 + 7 * 16
# Inner entry precedes its enclosing area so the outer CRC covers the updated inner header.
JLFS_ENTRIES = (
    (APP_HEADER, APP_DATA, APP_DATA_END, b"app.bin"),
    (APP_BASE, APP_HEADER, APP_END, b"app_area_head"),
    (STREAM_HEADER, STREAM_DATA, STREAM_END, b"stream.bin"),
)


def require(condition, message):
    if not condition:
        raise ValueError(message)


def crc(data):
    return crc_hqx(data, 0)


def enc(data):
    copy = bytearray(data)
    jl_enc_cipher(copy, 0, len(copy))
    return copy


def decode(image):
    header = enc(image[:HEADER_SIZE])
    header_crc, directory_crc, size, count = struct.unpack_from("<HHIH", header)
    directory_end = HEADER_SIZE + count * ENTRY_SIZE
    directory = image[HEADER_SIZE:directory_end]
    require(size == len(image) and count == 9, "Unexpected UFW size or entry count")
    require(crc(header[2:]) == header_crc, "UFW header CRC mismatch")
    require(crc(directory) == directory_crc, "UFW directory CRC mismatch")
    require(header[16:22] == b"AC701N", "Unexpected UFW chip")
    first_entry = enc(directory[:ENTRY_SIZE])
    entry_type, _, flash_crc, _, start, size = struct.unpack_from("<HHHHII", first_entry)
    require(entry_type == 0 and (start, start + size) == (FLASH_START, FLASH_END),
            "Unexpected Flash entry")
    flash = bytearray(image[FLASH_START:FLASH_END])
    require(crc(flash) == flash_crc, "Flash entry CRC mismatch")

    config_header = enc(flash[0x40:0x60])
    require(config_header[16:30] == b"isd_config.ini", "Unexpected Flash configuration entry")
    require(crc(config_header[2:]) == struct.unpack_from("<H", config_header)[0],
            "Flash configuration header CRC mismatch")
    config_offset = struct.unpack_from("<I", config_header, 4)[0]
    key_blob, key_crc = struct.unpack_from("<32sH", flash, config_offset)
    require(crc(key_blob) == key_crc, "Flash key record CRC mismatch")
    key = chipkeybin_decode(key_blob)
    jl_sfc_cipher(flash, APP_BASE, len(flash) - APP_BASE, APP_BASE, key)

    for offset, start, end, name in JLFS_ENTRIES:
        entry_header = flash[offset:offset + 32]
        entry_header_crc, data_crc = struct.unpack_from("<HH", entry_header)
        label = name.decode("ascii")
        require(entry_header[16:].split(b"\0", 1)[0] == name, f"Expected JLFS entry {label}")
        require(crc(entry_header[2:]) == entry_header_crc, f"{label} header CRC mismatch")
        require(crc(flash[start:end]) == data_crc, f"{label} data CRC mismatch")
    return header, first_entry, directory_end, flash, key


def repack(image, header, first_entry, directory_end, flash, key):
    flash = bytearray(flash)
    for offset, start, end, _ in JLFS_ENTRIES:
        struct.pack_into("<H", flash, offset + 2, crc(flash[start:end]))
        struct.pack_into("<H", flash, offset, crc(flash[offset + 2:offset + 32]))
    jl_sfc_cipher(flash, APP_BASE, len(flash) - APP_BASE, APP_BASE, key)
    first_entry = bytearray(first_entry)
    struct.pack_into("<H", first_entry, 4, crc(flash))
    directory = enc(first_entry) + image[HEADER_SIZE + ENTRY_SIZE:directory_end]
    header = bytearray(header)
    struct.pack_into("<H", header, 2, crc(directory))
    struct.pack_into("<H", header, 0, crc(header[2:]))
    return enc(header) + directory + image[directory_end:FLASH_START] + flash + image[FLASH_END:]


def verify_loaders(image):
    entry_offset = HEADER_SIZE + 5 * ENTRY_SIZE
    entry = enc(image[entry_offset:entry_offset + ENTRY_SIZE])
    entry_type, _, data_crc, _, offset, size = struct.unpack_from("<HHHHII", entry)
    require(entry_type == 100 and entry[64:72] == b"ota.bin\0", "Unexpected OTA loader entry")
    loaders = image[offset:offset + size]
    require(crc(loaders) == data_crc, "OTA loader archive CRC mismatch")
    table_end = struct.unpack_from("<I", loaders, 4)[0]
    require(table_end == 9 * 32, "Unexpected OTA loader directory size")
    entries = {}
    for header in range(0, table_end, 32):
        header_crc, file_crc, start, size, _, _, index, name = struct.unpack_from(
            "<HHIIBBH16s", loaders, header)
        require(index == len(entries) and table_end <= start <= start + size <= len(loaders),
                "Invalid OTA loader directory entry")
        require(crc(loaders[header + 2:header + 32]) == header_crc, "OTA loader header CRC mismatch")
        require(crc(loaders[start:start + size]) == file_crc, "OTA loader data CRC mismatch")
        entries[name.split(b"\0", 1)[0].decode("ascii")] = loaders[start:start + size]
    return entries


def verify_app_code_patch(original, header, first_entry, directory_end, flash, key):
    offset = APP_DATA + EQ_GROUP_READ - APP_LOAD
    factory = bytes.fromhex("49 45")  # r1 = b[r4+5] (u)
    probe = bytes.fromhex("41 20")  # r1 = 0
    require(flash[offset:offset + 2] == factory, "Unexpected preset read instruction")
    modified = bytearray(flash)
    modified[offset:offset + 2] = probe
    sample = repack(original, header, first_entry, directory_end, modified, key)
    _, _, _, decoded, _ = decode(sample)
    require(decoded[APP_DATA:APP_DATA_END] == modified[APP_DATA:APP_DATA_END],
            "Application instruction did not round-trip")

    allowed_offsets = set(range(4)) | {HEADER_SIZE + 4, HEADER_SIZE + 5}
    for start, size in ((APP_BASE, 4), (APP_HEADER, 4), (offset, len(probe))):
        allowed_offsets.update(range(FLASH_START + start, FLASH_START + start + size))
    changed = {i for i, (before, after) in enumerate(zip(original, sample)) if before != after}
    require(len(sample) == len(original) and changed <= allowed_offsets, "Unexpected code probe differences")
    return {
        "instruction_address": f"0x{EQ_GROUP_READ:08X}",
        "before": factory.hex(),
        "after": probe.hex(),
        "changed_ufw_bytes": len(changed),
        "sample_sha256": sha256(sample).hexdigest(),
    }


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--patch-manifest", type=Path, help="Write a JSON byte diff, not an upgrade file")
    args = parser.parse_args()
    original = UFW.read_bytes()
    require(sha256(original).hexdigest() == ORIGINAL_HASH, "Input is not the verified official UFW")
    header, first_entry, directory_end, flash, key = decode(original)
    loader_names = list(verify_loaders(original))
    rebuilt = repack(original, header, first_entry, directory_end, flash, key)
    require(rebuilt == original, "No-change round trip is not byte-exact")
    require(flash[STREAM_DATA:STREAM_END] == (ROOT / "audio_resources" / "stream.bin").read_bytes(),
            "Extracted EQ resource differs from the verified copy")
    code_probe = verify_app_code_patch(original, header, first_entry, directory_end, flash, key)

    band = STREAM_DATA + BAND_OFFSET
    index, kind, hz, gain, q = struct.unpack_from("<HHIff", flash, band)
    require((index, hz, gain) == (7, 5620, -9.5), "Unexpected classic EQ filter")
    struct.pack_into("<f", flash, band + 8, -10.5)
    sample = repack(original, header, first_entry, directory_end, flash, key)
    _, _, _, decoded_sample, _ = decode(sample)
    require(decoded_sample[band:band + 16] == struct.pack("<HHIff", index, kind, hz, -10.5, q),
            "Example EQ change failed readback")

    allowed_offsets = set(range(4)) | {HEADER_SIZE + 4, HEADER_SIZE + 5}
    allowed_offsets.update(range(FLASH_START + STREAM_HEADER, FLASH_START + STREAM_HEADER + 4))
    allowed_offsets.update(range(FLASH_START + band + 8, FLASH_START + band + 12))
    changed = [i for i, (before, after) in enumerate(zip(original, sample)) if before != after]
    require(len(sample) == len(original) and set(changed) <= allowed_offsets, "Unexpected UFW differences")
    if args.patch_manifest:
        edits = [{"offset": i, "before": f"{original[i]:02x}", "after": f"{sample[i]:02x}"} for i in changed]
        replay = bytearray(original)
        for edit in edits:
            offset = edit["offset"]
            require(replay[offset] == int(edit["before"], 16), "Patch precondition mismatch")
            replay[offset] = int(edit["after"], 16)
        require(replay == sample, "Patch replay mismatch")
        with args.patch_manifest.open("x", encoding="utf-8") as output:
            json.dump({
                "purpose": "WS205 offline EQ resource validation only",
                "baseline_sha256": ORIGINAL_HASH,
                "patched_sha256": sha256(sample).hexdigest(),
                "edits": edits,
            }, output, indent=2)
            output.write("\n")
    print(json.dumps({
        "no_change_roundtrip_byte_exact": True,
        "original_bytes": len(original),
        "original_sha256": ORIGINAL_HASH,
        "crc_verified_ota_loaders": loader_names,
        "in_memory_code_probe": code_probe,
        "in_memory_sample": {"preset": 0, "frequency_hz": hz, "old_gain_db": gain, "new_gain_db": -10.5},
        "changed_ufw_offsets": [f"0x{i:06X}" for i in changed],
        "sample_sha256": sha256(sample).hexdigest(),
        "modified_ufw_written": False,
    }, indent=2))


if __name__ == "__main__":
    main()
