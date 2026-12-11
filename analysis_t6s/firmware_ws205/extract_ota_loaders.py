"""Extract and disassemble the three Bluetooth loaders from the official WS205 UFW."""

from hashlib import sha256
from pathlib import Path
import struct
import subprocess

from verify_repack import ORIGINAL_HASH, ROOT, UFW, crc, require, verify_loaders


OUTPUT = ROOT / "loader_analysis"
ROM_HASH = "7cae0a02e3ab3755c1e392f03c89222dd701065ec9bd3ec8ac109a7b3f40f793"
OBJDUMP = ROOT.parent / "tools/jieli-toolchain/C$/JL/pi32/bin/llvm-objdump.exe"


def decode_block(data, history, size):
    output = bytearray(history)
    start = len(output)
    end = start + size
    cursor = 0

    def read_length(length):
        nonlocal cursor
        if length == 15:
            while True:
                require(cursor < len(data), "Truncated LZ4 length")
                extension = data[cursor]
                cursor += 1
                length += extension
                if extension != 255:
                    break
        return length

    while cursor < len(data):
        token = data[cursor]
        cursor += 1
        literals = read_length(token >> 4)
        require(cursor + literals <= len(data) and len(output) + literals <= end,
                "Invalid LZ4 literal length")
        output.extend(data[cursor:cursor + literals])
        cursor += literals
        if cursor == len(data):
            break
        require(cursor + 2 <= len(data), "Truncated LZ4 offset")
        offset = struct.unpack_from("<H", data, cursor)[0]
        cursor += 2
        match = read_length(token & 15) + 4
        require(0 < offset <= len(output) and len(output) + match <= end, "Invalid LZ4 match")
        for _ in range(match):
            output.append(output[-offset])
    require(len(output) == end, "Incorrect LZ4 output size")
    return output[start:]


def unpack_loader(blob, rom):
    header_crc, code_crc, code_size, load_address, entry_offset = struct.unpack_from("<HHIII", blob)
    require(crc(blob[2:32]) == header_crc, "Loader header CRC mismatch")
    cursor = 32
    code = bytearray()
    history = rom[-65536:]
    while cursor < len(blob):
        require(cursor + 8 <= len(blob), "Truncated loader block header")
        packed, size = struct.unpack_from("<II", blob, cursor)
        cursor += 8
        require(0 < packed <= size <= 4096 and cursor + packed <= len(blob), "Invalid loader block")
        chunk = blob[cursor:cursor + packed]
        if packed != size:
            chunk = decode_block(chunk, history, size)
        code.extend(chunk)
        history = (history + chunk)[-65536:]
        cursor += packed
    require(len(code) == code_size and crc(code) == code_crc, "Loader code CRC mismatch")
    require(0 <= entry_offset < code_size, "Unexpected loader entry")
    return bytes(code), load_address, load_address + entry_offset


def inspection_elf(code, load_address, entry_point):
    # Generic ELF32 plus -triple=pi32v2 lets the vendor disassembler read raw code at its load address.
    names = b"\0.text\0.shstrtab\0"
    header_size = 52
    names_offset = header_size + len(code)
    section_offset = (names_offset + len(names) + 3) & ~3
    ident = b"\x7fELF\x01\x01\x01" + bytes(9)
    header = struct.pack("<16sHHIIIIIHHHHHH", ident, 2, 0, 1, entry_point, 0, section_offset,
                         0, header_size, 0, 0, 40, 3, 2)
    text = struct.pack("<10I", 1, 1, 6, load_address, header_size, len(code), 0, 0, 2, 0)
    strings = struct.pack("<10I", 7, 3, 0, 0, names_offset, len(names), 0, 0, 1, 0)
    return (header + code + names).ljust(section_offset, b"\0") + bytes(40) + text + strings


def main():
    original = UFW.read_bytes()
    require(sha256(original).hexdigest() == ORIGINAL_HASH, "Unexpected UFW baseline")
    rom = (OUTPUT / "br28-rom.image").read_bytes()
    require(sha256(rom).hexdigest() == ROM_HASH, "Unexpected BR28 ROM dictionary")
    entries = verify_loaders(original)
    for name in ("edr_ota2.bin", "ble_ota.bin", "ble_app_ota.bin"):
        code, address, entry = unpack_loader(entries[name], rom)
        stem = OUTPUT / Path(name).stem
        stem.with_suffix(".decoded.bin").write_bytes(code)
        elf = stem.with_suffix(".elf")
        elf.write_bytes(inspection_elf(code, address, entry))
        with stem.with_suffix(".asm").open("wb") as output:
            subprocess.run([str(OBJDUMP), "-d", "-triple=pi32v2", str(elf)], stdout=output, check=True)
        print(f"{name}: {len(code):#x} decoded bytes, load={address:#x}, entry={entry:#x}, CRC={crc(code):04x}")


if __name__ == "__main__":
    main()
