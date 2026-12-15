#!/usr/bin/env python3
# Apple's compiled icon pack (Assets.car) for an app icon, made without a Mac or Xcode's actool.
#   carwriter.py <AppIcon.appiconset dir> <out Assets.car>
# appicon-car-template.json holds the layout actool (Xcode 16.4) wrote for build.sh's icon slots: header, key format,
# the size lists iOS picks from, and each picture's key, name and size (no pixels). This fills in the pictures, each
# stored on its own (actool packs the small ones into shared sheets; iOS reads both) as BGRA rows in LZFSE chunks.
import json, os, shutil, struct, subprocess, sys, uuid
from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
LZFSE = None if os.environ.get("LZFSE_OFF") else shutil.which("lzfse")

def lzfse(raw):
    if LZFSE:   # the lzfse tool (Ubuntu/WSL: apt install lzfse) makes it about 10 times smaller
        r = subprocess.run([LZFSE, "-encode"], input=raw, capture_output=True)
        if r.returncode == 0 and r.stdout: return r.stdout
    out = b""   # else LZFSE's own stored blocks: valid, just not compressed
    for i in range(0, len(raw), 1 << 20):
        part = raw[i:i + (1 << 20)]; out += b"bvx-" + struct.pack("<I", len(part)) + part
    return out + b"bvx$"

def picture(im, name, w, h, scale):
    """one icon picture: CoreUI's ISTC header, its TLVs, then MLEC chunks of BGRA rows"""
    im = im.convert("RGBA").resize((w, h), Image.LANCZOS)
    bpr = (w * 4 + 31) // 32 * 32                      # rows padded to 32 bytes, as actool writes them
    raw = im.tobytes("raw", "BGRA", bpr)               # icons are flattened on white, so no alpha to premultiply
    rows = max(1, h // 3); chunks = []
    for y in range(0, h, rows):
        part = raw[y * bpr:min(h, y + rows) * bpr]; z = lzfse(part)
        chunks.append(b"KCBC" + struct.pack("<IIII", 0, 0, min(rows, h - y), len(z)) + z)
    body = b"MLEC" + struct.pack("<III", 3, 4, len(chunks)) + b"".join(chunks)
    tlv = (struct.pack("<II", 0x3e9, 20) + struct.pack("<5I", 1, 0, 0, w, h)
           + struct.pack("<II", 0x3eb, 28) + struct.pack("<7I", 1, 0, 0, 0, 0, w, h)
           + struct.pack("<II", 0x3ec, 8) + struct.pack("<If", 0, 1.0)
           + struct.pack("<II", 0x3ee, 4) + struct.pack("<I", 1)
           + struct.pack("<II", 0x3ef, 4) + struct.pack("<I", bpr))
    nm = name.encode()[:127].ljust(128, b"\0")
    head = (b"ISTC" + struct.pack("<IIIII", 1, 0, w, h, scale) + b"BGRA" + struct.pack("<IIHH", 1, 0, 0xc, 0)
            + nm + struct.pack("<IIII", len(tlv), 1, 0, len(body)))
    return head + tlv + body

class Bom:
    def __init__(self): self.blocks = [b""]          # block 0 is always empty
    def add(self, data): self.blocks.append(data); return len(self.blocks) - 1
    def tree(self, entries, blocksize, flag):
        """one-leaf BOM tree: entries are (key block or inline value, value block)"""
        assert 12 + 8 * len(entries) <= blocksize
        node = struct.pack(">HHII", 1, len(entries), 0, 0) + b"".join(struct.pack(">II", v, k) for k, v in entries)
        leaf = self.add(node.ljust(blocksize, b"\0"))
        return self.add(b"tree" + struct.pack(">IIII", 1, leaf, blocksize, len(entries)) + bytes([flag]))
    def write(self, path, variables):
        body = bytearray(512); offs = []
        for b in self.blocks:
            if not b: offs.append((0, 0)); continue
            offs.append((len(body), len(b))); body += b
            body += b"\0" * (-len(body) % 16)
        vars_ = struct.pack(">I", len(variables)) + b"".join(struct.pack(">IB", i, len(n)) + n.encode() for n, i in variables)
        voff = len(body); body += vars_
        index = struct.pack(">I", len(offs)) + b"".join(struct.pack(">II", a, l) for a, l in offs) + struct.pack(">I", 0)
        ioff = len(body); body += index
        body[:32] = b"BOMStore" + struct.pack(">6I", 1, sum(1 for b in self.blocks if b), ioff, len(index), voff, len(vars_))
        open(path, "wb").write(bytes(body))

def main(iconset, out):
    T = json.load(open(os.path.join(HERE, "appicon-car-template.json")))
    files = {i["filename"] for i in json.load(open(os.path.join(iconset, "Contents.json")))["images"] if "filename" in i}
    big = max(files, key=lambda f: Image.open(os.path.join(iconset, f)).size[0])
    src = {f: Image.open(os.path.join(iconset, f)) for f in files}
    bom = Bom(); variables = []; count = 0
    for name in T["vars"]:
        t = T[name]
        if name == "RENDITIONS":
            entries = []
            for it in t["items"]:
                if "sism" in it: value = bytes.fromhex(it["sism"])
                else: value = picture(src.get(it["name"], src[big]), it["name"], it["w"], it["h"], it["scale"])
                entries.append((bom.add(bytes.fromhex(it["key"])), bom.add(value)))
            count = len(entries); variables.append((name, bom.tree(entries, t["blocksize"], t["flag"])))
        elif isinstance(t, dict):
            entries = [(k if isinstance(k, int) else bom.add(bytes.fromhex(k)), bom.add(bytes.fromhex(v))) for k, v in t["items"]]
            variables.append((name, bom.tree(entries, t["blocksize"], t["flag"])))
        else:
            b = bytearray.fromhex(t)
            if name == "CARHEADER":
                struct.pack_into("<I", b, 16, count or len(T["RENDITIONS"]["items"]))   # rendition count
                b[404:420] = uuid.uuid4().bytes
            variables.append((name, bom.add(bytes(b))))
    bom.write(out, variables)

if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2])
