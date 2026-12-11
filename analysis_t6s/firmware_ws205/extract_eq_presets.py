"""Decode the WS205 0.3.0 MusicEqBt groups into JSON or a WebView asset."""

import argparse
from hashlib import sha256
import json
from pathlib import Path
import struct


root = Path(__file__).resolve().parent
parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument("--web-asset", type=Path, help="Also write the JavaScript data asset")
args = parser.parse_args()
data = (root / "audio_resources" / "stream.bin").read_bytes()
stream_hash = sha256(data).hexdigest()
if stream_hash != "566ee479bf6c52076074ed2d086d527dbbe54c51946ad04d09253f42c14b3a33":
    raise ValueError("Unexpected WS205 stream.bin")

presets = []
for mode in range(9):
    entry = 0x788 + mode * 32
    tag, node, name_hash, variant, group, offset, size = struct.unpack_from("<4HBII", data, entry)
    if (tag, node, name_hash, group) != (0x737B, 24, 0x0132, mode):
        raise ValueError(f"Unexpected MusicEqBt index entry at {entry:#x}")
    offset += 0x677
    overall, flag, count, reserved = struct.unpack_from("<fBBH", data, offset)
    if size != 8 + count * 16 or offset + size > len(data):
        raise ValueError(f"Invalid EQ group size at {offset:#x}")
    filters = []
    for i in range(count):
        index, kind, hz, db, q = struct.unpack_from("<HHIff", data, offset + 8 + i * 16)
        if index != i:
            raise ValueError(f"Invalid filter index in mode {mode}")
        filters.append(dict(index=index, type=kind, hz=hz, db=round(db, 4), q=round(q, 4)))
    presets.append(dict(mode=mode, variant=variant, offset=offset, overallDb=overall, flag=flag,
                        reserved=reserved, filters=filters))

catalog = dict(model="WS205", firmware="0.3.0", node="MusicEqBt", streamSha256=stream_hash, presets=presets)
(root / "audio_resources" / "eq_presets.json").write_text(
    json.dumps(catalog, indent=2) + "\n", encoding="utf-8"
)
if args.web_asset:
    args.web_asset.write_text("window.T6sFactoryEq = " + json.dumps(catalog, separators=(",", ":")) + ";\n",
                              encoding="utf-8")
print(f"Decoded {len(presets)} MusicEqBt groups and {sum(len(p['filters']) for p in presets)} filters")
