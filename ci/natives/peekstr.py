"""peekstr.py LIB.so 0xADDR [SPAN]: strings the code before ADDR points at (adrp + add pairs), oldest first.
Release builds keep their error messages and source file names, so these say which function a crash address is in."""
import os, re, subprocess, sys
sys.path.insert(0, os.path.join(os.path.dirname(os.path.abspath(__file__)), "lx"))
from elf import Elf

def main():
    lib, addr = sys.argv[1], int(sys.argv[2], 0)
    span = int(sys.argv[3], 0) if len(sys.argv) > 3 else 0x800
    od = os.environ.get("OD", "llvm-objdump")
    e = Elf(lib)
    out = subprocess.run([od, "-d", "--no-show-raw-insn", f"--start-address={max(0, addr - span)}", f"--stop-address={addr + 0x40}", lib],
                         capture_output=True, text=True).stdout
    page, seen = {}, []
    for line in out.splitlines():
        m = re.match(r"\s*([0-9a-f]+):\s+(\w+)\s+(.*)", line)
        if not m:
            continue
        at, op, args = int(m.group(1), 16), m.group(2), m.group(3)
        a = [x.strip() for x in re.sub(r"<[^>]*>", "", args.split("//")[0]).split(",")]
        if op == "adrp" and len(a) == 2:
            page[a[0]] = int(a[1].split()[0], 16)
        elif (op == "add" and len(a) == 3 and a[1] in page and a[2].startswith("#")) or (op == "adr" and len(a) == 2):
            va = page[a[1]] + int(a[2][1:], 0) if op == "add" else int(a[1].split()[0], 16)
            try:
                b = e.read(va, 120)
            except Exception:
                continue
            s = b.split(b"\0")[0]
            if 1 <= len(s) < 4 and all(32 <= c < 127 for c in s):
                print(f"  {at:#x}: {s.decode()!r} (short)")
            elif len(s) >= 4 and all(32 <= c < 127 for c in s):
                t = s.decode()
                if t not in seen:
                    seen.append(t)
                    print(f"  {at:#x}: {t}")
    if not seen:
        print("  (no strings)")

main()
