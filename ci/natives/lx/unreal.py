#!/usr/bin/env python3
"""unreal.py LIB.so [MB]: Unreal's memory allocator, made to fit an iPhone (changes LIB.so in place).

Unreal 5's allocator (MallocBinned3) starts by reserving 1 GB of addresses for each of its 48 sizes of block, 48 GB in one
piece, and quits when it can't have them. How many addresses an iPhone gives an app depends on the phone: a game maker
measured a little over 50 GB on iPhone 12 and 13, and only a few GB on older ones unless the app is signed with Apple's
extended-virtual-addressing entitlement (developer.apple.com/forums/thread/695885). So Unreal 5 would close as it starts on
an older iPhone and just about fit on a newer one. The Simulator can't show it (a Mac program has all the addresses it
wants); natives-bench can (BENCH_VA_GB=5). Here the 1 GB becomes 64 MB (3 GB in all) in the few places the engine's code uses
it. A size whose piece is full borrows from the next size up and in the end from separate memory, so nothing fails for
being smaller.

The places are found from the code itself: the reservation, the global that keeps its address, every function that reads
that global. If anything isn't as expected the library stays as it was, and a line says so.
"""
import bisect, os, re, struct, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from elf import Elf, R, PF_X  # noqa: E402

OLD = 30                      # 1 << 30: a pool's share of the addresses, as Epic builds it
INDEX = ("lsr", "ubfx", "shifted", "lsl")
ANY = "through a pointer"


def bitmask(n, immr, imms, wide):
    """an arm64 logical immediate, decoded"""
    size = 64 if wide else 32
    x = (n << 6) | (~imms & 0x3F)
    if x == 0:
        return None
    ln = x.bit_length() - 1
    e = 1 << ln
    s, r = imms & (e - 1), immr & (e - 1)
    if s == e - 1:
        return None
    v = (1 << (s + 1)) - 1
    v = ((v >> r) | (v << (e - r))) & ((1 << e) - 1) if r else v
    out = 0
    for i in range(0, size, e):
        out |= v << i
    return out


def run_of_ones(v):
    """(lowest bit, length) when v is one run of ones, else None"""
    if not v:
        return None
    lo = (v & -v).bit_length() - 1
    t = v >> lo
    return (lo, t.bit_length()) if t & (t + 1) == 0 else None


def logical(w, lo, length, wide):
    """the same logical-immediate instruction with one run of ones from bit lo"""
    size = 64 if wide else 32
    return (w & ~(0x7FF << 12) & 0xFFFFFFFF) | ((1 if wide else 0) << 22) | (((size - lo) % size) << 16) | ((length - 1) << 10)


class Code:
    def __init__(self, path):
        self.e = Elf(path)
        self.d = bytearray(self.e.data)
        self.x = [p for p in self.e.loads if p["flags"] & PF_X]
        eh = next((p for p in self.e.phdrs if p["type"] == 0x6474E550), None)
        if not eh:
            raise ValueError("no table of functions (.eh_frame_hdr)")
        o = eh["offset"]
        if self.d[o] != 1 or self.d[o + 2] != 0x03 or self.d[o + 3] != 0x3B:
            raise ValueError("an unknown form of .eh_frame_hdr")
        n = struct.unpack_from("<I", self.d, o + 8)[0]
        t = struct.unpack_from(f"<{2 * n}i", self.d, o + 12)
        self.starts = [eh["vaddr"] + a for a in t[::2]]

    def w(self, va):
        return struct.unpack_from("<I", self.d, self.e.off(va))[0]

    def put(self, va, w):
        struct.pack_into("<I", self.d, self.e.off(va), w)

    def func(self, va):
        i = bisect.bisect_right(self.starts, va) - 1
        if i < 0:
            return None
        s = self.starts[i]
        end = self.starts[i + 1] if i + 1 < len(self.starts) else s + 0x4000
        return s, min(end, s + 0x20000)

    def words(self, s, e):
        o = self.e.off(s)
        return struct.unpack_from(f"<{(e - s) // 4}I", self.d, o)


def globals_of(ws, s):
    """addresses a function forms from adrp + offset: {address: (loaded, stored, taken)} (which path runs is not followed)"""
    pages, out = {}, {}
    for _ in range(2):        # twice: a page set up late can be used early, after a jump back
        for k, w in enumerate(ws):
            rd, rn = w & 31, (w >> 5) & 31
            if w & 0x9F000000 == 0x90000000:
                imm = ((w >> 5) & 0x7FFFF) << 2 | (w >> 29) & 3
                imm -= (1 << 21) if imm >> 20 else 0
                pages.setdefault(rd, set()).add((((s + 4 * k) >> 12) + imm) << 12)
            elif w & 0xFFE0FFE0 == 0xAA0003E0:
                m = (w >> 16) & 31
                if m in pages:
                    pages.setdefault(rd, set()).update(pages[m])
            elif rn in pages:
                if w & 0xFFC00000 == 0xF9400000 or w & 0xFFC00000 == 0xF9000000:
                    off, i = ((w >> 10) & 0xFFF) * 8, 0 if w & 0x00400000 else 1
                elif w & 0xFFC00000 == 0x91000000:
                    off, i = (w >> 10) & 0xFFF, 2
                else:
                    continue
                for p in pages[rn]:
                    t = out.setdefault(p + off, [0, 0, 0])
                    t[i] += 1
    return out


def base_of(ws, k, s, slots=()):
    """for a shift at index k: the globals whose value was subtracted from the shifted register just before it"""
    src = (ws[k] >> 5) & 31
    for i in range(k - 1, max(-1, k - 8), -1):
        x = ws[i]
        if x & 0xFFE0FC00 == 0xCB000000 and x & 31 == src:                 # sub src, pointer, base
            break
    else:
        return set()

    def address(reg, i, depth):
        """what the register holds before instruction i: ('at', address), or ('in', address): the value kept there"""
        for j in range(i - 1, max(-1, i - 40), -1):
            y = ws[j]
            if y & 31 != reg:
                continue
            rn = (y >> 5) & 31
            if y & 0x9F000000 == 0x90000000:
                imm = ((y >> 5) & 0x7FFFF) << 2 | (y >> 29) & 3
                imm -= (1 << 21) if imm >> 20 else 0
                return "at", (((s + 4 * j) >> 12) + imm) << 12
            if depth > 4 or y & 0x0A000000 == 0x08000000 and y & 0x00400000 == 0:   # stores name a register without writing it
                continue
            if y & 0xFFE0FFE0 == 0xAA0003E0:
                return address((y >> 16) & 31, j, depth + 1)
            if y & 0xFFC00000 in (0xF9400000, 0x91000000):
                a = address(rn, j, depth + 1)
                if a and y & 0xFFC00000 == 0x91000000 and a[0] == "at":
                    return "at", a[1] + ((y >> 10) & 0xFFF)
                if a and y & 0xFFC00000 == 0xF9400000:
                    at = a[1] + ((y >> 10) & 0xFFF) * 8
                    if a[0] == "at":
                        return "in", at
                    if ((y >> 10) & 0xFFF) == 0 and a[1] in slots:             # through a pointer to it
                        return "through", a[1]
                # the page may have been set up before this window: the offset alone says which global it can be
                return ("off", ((y >> 10) & 0xFFF) * 8) if y & 0xFFC00000 == 0xF9400000 else None
            return None
        return None
    r = address((x >> 16) & 31, i, 0)
    if not r:
        return set()
    if r[0] == "through":
        return {ANY}
    if r[0] == "in":
        return {r[1]}
    if r[0] == "off":
        return {a for a in globals_of(ws, s) if a & 0xFFF == r[1]}
    return set()


def shifts(w):
    """does this instruction shift by a pool's 30 bits (or 34: thirty more, for sixteen pools at once)?"""
    if w & 0xFFC0FC00 == 0xD340FC00:
        return (w >> 16) & 63 in (OLD, OLD + 4)
    if w & 0x7F200000 in (0x0B000000, 0x4B000000, 0x2B000000, 0x6B000000) and w >> 31:
        return (w >> 10) & 63 in (OLD, OLD + 4)
    if w & 0xFFC00000 == 0xD3400000:
        return (w >> 16) & 63 == 64 - OLD or (w >> 16) & 63 == OLD
    return False


def rewrite(ws, new):
    """the function's instructions with the pool's size changed: {index: (word, what)}"""
    d, out = OLD - new, {}
    for k, w in enumerate(ws):
        wide = w >> 31
        if w & 0xFF800000 == 0xD3000000 and w & 0x00400000:                      # ubfm x: lsr, lsl, ubfx, ubfiz
            immr, imms = (w >> 16) & 63, (w >> 10) & 63
            if imms == 63 and immr in (OLD, OLD + 4):
                out[k] = (w & ~(63 << 16) | (immr - d) << 16, f"lsr #{immr}")
            elif immr == 64 - OLD and imms < immr:                               # lsl / ubfiz to bit 30
                top = 63 - OLD
                out[k] = ((w & ~(63 << 16 | 63 << 10)) | (64 - new) << 16 | ((63 - new) if imms == top else imms) << 10, "lsl/ubfiz #30")
            elif immr == OLD and imms > immr:                                    # ubfx from bit 30
                out[k] = ((w & ~(63 << 16 | 63 << 10)) | new << 16 | (imms - d) << 10, "ubfx #30")
        elif w & 0x1F000000 == 0x0B000000 and not w & 0x00200000 and wide or w & 0x1F000000 == 0x0A000000 and wide:
            amount, kind = (w >> 10) & 63, (w >> 22) & 3                         # add, sub, cmp, orr... with a shifted register
            if kind == 0 and amount == OLD or kind == 1 and amount in (OLD, OLD + 4):
                out[k] = (w & ~(63 << 10) & 0xFFFFFFFF | (amount - d) << 10, f"shifted operand #{amount}")
        elif w & 0x1F800000 == 0x12000000:                                       # and, orr, eor, tst with a mask
            v = bitmask((w >> 22) & 1, (w >> 16) & 63, (w >> 10) & 63, wide)
            r = v is not None and run_of_ones(v)
            if r and r[0] == OLD and r[1] > 1:
                out[k] = (logical(w, new, r[1] + d, wide), "mask from bit 30")
            elif r and r == (0, OLD):
                out[k] = (logical(w, 0, new, wide), "mask below bit 30")
            elif r and r == (OLD, 1):
                out[k] = (logical(w, new, 1, wide), "1 GB")
        elif w & 0x7FE00000 == 0x52A00000 and (w >> 5) & 0xFFFF == 1 << (OLD - 16):          # mov w, #0x40000000
            out[k] = (w & ~(0xFFFF << 5) | (1 << (new - 16)) << 5, "1 GB")
        elif w & 0x7FE00000 == 0x72A00000 and (w >> 5) & 0xFFFF == 1 << (OLD - 16):          # movk: 1 GB and a little
            before = [x for x in ws[max(0, k - 4):k] if x & 0x7FE00000 == 0x52800000 and x & 31 == w & 31]
            if before:
                out[k] = (w & ~(0xFFFF << 5) | (1 << (new - 16)) << 5, "1 GB and a little")
    return out


def reservations(c):
    """mov x, #(pools << 30) followed by a call: (address, pools, words the constant takes)"""
    for p in c.x:
        for m in re.finditer(rb"[\x00-\x1f\x20-\xff][\x01\x02]\xc0\xd2", bytes(c.d[p["offset"]:p["offset"] + p["filesz"]])):
            if m.start() % 4:
                continue
            va = p["vaddr"] + m.start()
            ws = c.words(va, va + 24)
            w, n = ws[0], 1
            if w & 0xFFE00000 != 0xD2C00000:
                continue
            size = ((w >> 5) & 0xFFFF) << 32
            if ws[1] & 0xFFE0001F == 0xF2A00000 | w & 31:
                size |= ((ws[1] >> 5) & 0xFFFF) << 16
                n = 2
            if size & ((1 << OLD) - 1) or not 40 <= size >> OLD <= 64:
                continue
            if any(x & 0xFC000000 == 0x94000000 for x in ws[n:n + 3]):
                yield va, size >> OLD, n


def main():
    path, mb = sys.argv[1], int(sys.argv[2]) if len(sys.argv) > 2 else int(os.environ.get("LX_UE_POOL_MB", "64"))
    name = os.path.basename(path)
    if mb >= 1024 or mb < 16 or mb & (mb - 1):
        print(f"unreal: {name}: left as it is (pools of {mb} MB)")
        return 0
    new = (mb << 20).bit_length() - 1
    c = Code(path)
    sites = []
    for va, pools, n in reservations(c):
        f = c.func(va)
        ws = c.words(*f)
        if any(shifts(w) for w in ws) and any(w & 0x7FFFFFE0 == 0x52A80000 for w in ws):
            sites.append((va, pools, n, f))
    if len(sites) != 1:
        print(f"unreal: {name}: no 1 GB pools reserved at once" if not sites else f"unreal: {name}: {len(sites)} places look like the reservation, so nothing was changed")
        return 0
    va, pools, n, ctor = sites[0]
    # the global that keeps the reservation's address: the one subtracted from a pointer before a shift by 30 or 34, in the
    # functions beside the constructor (one source file), and used by the constructor too
    lo, hi = bisect.bisect_left(c.starts, ctor[0] - 0x20000), bisect.bisect_left(c.starts, ctor[1] + 0x20000)
    near = [f for f in (c.func(s) for s in c.starts[lo:hi]) if f[1] > f[0]]
    mine = {a for a, t in globals_of(c.words(*ctor), ctor[0]).items() if t[0] or t[1]}
    votes = {}
    for f in near:
        ws = c.words(*f)
        for k, w in enumerate(ws):
            if w & 0xFFC0FC00 == 0xD340FC00 and (w >> 16) & 63 in (OLD, OLD + 4):
                for a in base_of(ws, k, f[0]):
                    if a in mine:
                        votes[a] = votes.get(a, 0) + 1
    if not votes:
        print(f"unreal: {name}: {pools} GB is reserved at {va:#x}, but not how it is used; nothing was changed")
        return 0
    G = max(votes, key=votes.get)
    slots = set()                      # pointers to it (other source files reach it through one)
    for o, t, sym, add in c.e.relocs:
        if t == R["RELATIVE"] and (add if add is not None else c.e.u64(o)) == G:
            slots.add(o)
        elif t in (R["ABS64"], R["GLOB_DAT"]) and c.e.syms[sym].defined and c.e.syms[sym].value + (add or 0) == G:
            slots.add(o)
    # every function that turns a pointer into a pool's number, wherever it is, and those beside the constructor that go the
    # other way (address = start + (number << 30))
    funcs = {ctor}
    for f in near:
        ws = c.words(*f)
        if G in globals_of(ws, f[0]) and any(what.startswith(INDEX) for _, what in rewrite(ws, new).values()):
            funcs.add(f)
    for p in c.x:
        code = bytes(c.d[p["offset"]:p["offset"] + p["filesz"]])
        for m in re.finditer(rb"[\x00-\xff][\xfc-\xff][\x5e\x62]\xd3", code):
            if m.start() % 4 == 0:
                at = p["vaddr"] + m.start()
                s0 = max(p["vaddr"], at - 64)
                if {G, ANY} & base_of(c.words(s0, at + 4), (at - s0) // 4, s0, slots):
                    f = c.func(at)
                    if f:
                        funcs.add(f)
    changes = {}
    for f in funcs:
        for k, (w, what) in rewrite(c.words(*f), new).items():
            changes[f[0] + 4 * k] = (w, what)
    # the reservation itself
    total = pools << new
    rd = c.w(va) & 31
    parts = [(0xD2800000 | h << 21 | ((total >> (16 * h)) & 0xFFFF) << 5 | rd) for h in range(4) if (total >> (16 * h)) & 0xFFFF]
    parts = [parts[0]] + [p | 0x20000000 for p in parts[1:]]
    if len(parts) > n:
        print(f"unreal: {name}: {total:#x} doesn't fit in the reservation's code; nothing was changed")
        return 0
    for i in range(n):
        changes[va + 4 * i] = (parts[i] if i < len(parts) else 0xD503201F, "the reservation")
    index = sum(1 for _, what in changes.values() if what.startswith(INDEX))
    if index < 3 or not any(what == "1 GB" for _, what in changes.values()):
        print(f"unreal: {name}: only {len(changes)} places found, fewer than the engine must have; nothing was changed")
        return 0
    for a, (w, _) in changes.items():
        c.put(a, w)
    open(path, "wb").write(c.d)
    print(f"unreal: {name}: the engine reserved {pools} x 1 GB of addresses at once, too much for an iPhone; now "
          f"{pools} x {mb} MB = {total / (1 << 30):.4g} GB ({len(changes)} instructions in {len(funcs)} functions)")
    if "-v" in sys.argv or os.environ.get("LX_UE_VERBOSE"):
        print(f"  its address is kept at {G:#x} (pointers to that: {', '.join(hex(a) for a in sorted(slots)) or 'none'})")
        for a in sorted(changes):
            print(f"  {a:#x} {changes[a][1]}")
    return 0


if __name__ == "__main__":
    try:
        sys.exit(main())
    except (ValueError, KeyError, struct.error) as x:
        print(f"unreal: {os.path.basename(sys.argv[1])}: {x}; nothing was changed")
