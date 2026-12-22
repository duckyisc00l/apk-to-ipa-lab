"""peekxref.py LIB.so TEXT: the places in the code that point at the string holding TEXT (adrp + add, or adr).
Release builds keep their error messages, so this finds the code that reports an error the screen or log shows
(Unity 6 on the Simulator: "Failed to load Il2CPP")."""
import os, struct, sys
sys.path.insert(0, os.path.join(os.path.dirname(os.path.abspath(__file__)), "lx"))
from elf import Elf

def main():
    lib, text = sys.argv[1], sys.argv[2].encode()
    e = Elf(lib)
    d = e.data
    targets = set()
    i = d.find(text)
    while i >= 0:
        s = d.rfind(b"\0", 0, i) + 1   # the start of the string that holds it
        for p in e.loads:
            if p["offset"] <= s < p["offset"] + p["filesz"]:
                targets.add(s - p["offset"] + p["vaddr"]); targets.add(i - p["offset"] + p["vaddr"])
        i = d.find(text, i + 1)
    if not targets:
        print(f"{text.decode()!r}: not in {os.path.basename(lib)}"); return
    print("string at " + ", ".join(hex(t) for t in sorted(targets)))
    hits = []
    for p in e.loads:
        if not p["flags"] & 1:
            continue
        base, off, n = p["vaddr"], p["offset"], p["filesz"] // 4
        words = struct.unpack_from(f"<{n}I", d, off)
        for k, w in enumerate(words):
            pc = base + 4 * k
            if (w & 0x9F000000) == 0x10000000:   # adr
                imm = ((w >> 29) & 3) | (((w >> 5) & 0x7FFFF) << 2)
                if imm & (1 << 20): imm -= 1 << 21
                if pc + imm in targets: hits.append(pc)
            elif (w & 0x9F000000) == 0x90000000:   # adrp, then an add on the same register within a few instructions
                imm = ((w >> 29) & 3) | (((w >> 5) & 0x7FFFF) << 2)
                if imm & (1 << 20): imm -= 1 << 21
                page, rd = (pc & ~0xFFF) + (imm << 12), w & 31
                for j in range(k + 1, min(k + 8, n)):
                    v = words[j]
                    if (v & 0xFFC00000) == 0x91000000 and ((v >> 5) & 31) == rd:
                        if page + ((v >> 10) & 0xFFF) in targets: hits.append(base + 4 * j)
                        break
    print("used at " + (", ".join(hex(h) for h in hits[:20]) or "(nowhere found)"))
    for h in hits[:20]:
        print(f"{os.path.basename(lib)} {hex(h)}")

main()
