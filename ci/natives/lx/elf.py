"""Minimal ELF64 little-endian reader for Android arm64 shared libraries (no dependencies).

Reads program headers, the dynamic section, dynamic symbols and every relocation format Android uses:
RELA (.rela.dyn / .rela.plt), RELR (DT_RELR or Android's DT_ANDROID_RELR) and Android's packed APS2 relocations.
"""
import struct

PT_LOAD, PT_DYNAMIC, PT_TLS, PT_GNU_EH_FRAME = 1, 2, 7, 0x6474E550
PF_X, PF_W, PF_R = 1, 2, 4
DT = dict(NULL=0, NEEDED=1, PLTRELSZ=2, HASH=4, STRTAB=5, SYMTAB=6, RELA=7, RELASZ=8, RELAENT=9, STRSZ=10, SYMENT=11,
          INIT=12, FINI=13, SONAME=14, REL=17, JMPREL=23, PLTREL=20, INIT_ARRAY=25, FINI_ARRAY=26, INIT_ARRAYSZ=27,
          FINI_ARRAYSZ=28, FLAGS=30, PREINIT_ARRAY=32, PREINIT_ARRAYSZ=33, RELRSZ=35, RELR=36, RELRENT=37,
          GNU_HASH=0x6FFFFEF5, VERSYM=0x6FFFFFF0, VERNEED=0x6FFFFFFE, VERDEF=0x6FFFFFFC,
          ANDROID_REL=0x6000000F, ANDROID_RELSZ=0x60000010, ANDROID_RELA=0x60000011, ANDROID_RELASZ=0x60000012,
          ANDROID_RELR=0x6FFFE000, ANDROID_RELRSZ=0x6FFFE001)
R = dict(NONE=0, ABS64=257, GLOB_DAT=1025, JUMP_SLOT=1026, RELATIVE=1027, TLS_DTPMOD64=1028, TLS_DTPREL64=1029,
         TLS_TPREL64=1030, TLSDESC=1031, IRELATIVE=1032, COPY=1024)
RNAME = {v: k for k, v in R.items()}


class Sym:
    __slots__ = ("name", "value", "size", "bind", "type", "shndx", "index", "version")

    def __repr__(self):
        return f"Sym({self.name!r}, {self.value:#x}, bind={self.bind}, type={self.type}, shndx={self.shndx})"

    @property
    def defined(self):
        return self.shndx != 0


class Elf:
    def __init__(self, path):
        self.path = path
        self.data = open(path, "rb").read()
        d = self.data
        if d[:4] != b"\x7fELF" or d[4] != 2 or d[5] != 1:
            raise ValueError(f"{path}: not a 64-bit little-endian ELF")
        (self.type, self.machine, _, self.entry, phoff, shoff, _, _, phentsize, phnum, shentsize, shnum,
         shstrndx) = struct.unpack_from("<HHIQQQIHHHHHH", d, 16)
        if self.machine != 183:
            raise ValueError(f"{path}: not arm64 (machine {self.machine})")
        self.phdrs = []
        for i in range(phnum):
            t, fl, off, va, pa, fsz, msz, al = struct.unpack_from("<IIQQQQQQ", d, phoff + i * phentsize)
            self.phdrs.append(dict(type=t, flags=fl, offset=off, vaddr=va, filesz=fsz, memsz=msz, align=al))
        self.sections = []
        if shoff and shnum:
            for i in range(shnum):
                nm, t, fl, ad, off, sz, ln, inf, al, es = struct.unpack_from("<IIQQQQIIQQ", d, shoff + i * shentsize)
                self.sections.append(dict(name_off=nm, type=t, flags=fl, addr=ad, offset=off, size=sz, link=ln, info=inf, entsize=es))
            if shstrndx < len(self.sections):
                st = self.sections[shstrndx]
                for s in self.sections:
                    s["name"] = self._cstr(st["offset"] + s["name_off"])
        self.loads = [p for p in self.phdrs if p["type"] == PT_LOAD]
        self.tls = next((p for p in self.phdrs if p["type"] == PT_TLS), None)
        self._dynamic()

    # --- memory view (virtual address -> bytes from the file) ---
    def off(self, va):
        for p in self.loads:
            if p["vaddr"] <= va < p["vaddr"] + p["filesz"]:
                return va - p["vaddr"] + p["offset"]
        return None

    def read(self, va, n):
        o = self.off(va)
        if o is None:
            return b"\0" * n
        return self.data[o:o + n]

    def u64(self, va):
        return struct.unpack("<Q", self.read(va, 8))[0]

    def _cstr(self, o):
        e = self.data.index(b"\0", o)
        return self.data[o:e].decode("utf-8", "replace")

    def _dynamic(self):
        self.dyn = {}
        self.needed = []
        dp = next((p for p in self.phdrs if p["type"] == PT_DYNAMIC), None)
        if not dp:
            raise ValueError(f"{self.path}: no dynamic section")
        o = dp["offset"]
        raw = []
        while True:
            tag, val = struct.unpack_from("<qQ", self.data, o)
            o += 16
            if tag == 0:
                break
            raw.append((tag, val))
            self.dyn.setdefault(tag, val)
        strtab = self.off(self.dyn[DT["STRTAB"]])
        self.dynstr = lambda i: self._cstr(strtab + i)  # noqa: E731
        self.needed = [self.dynstr(v) for t, v in raw if t == DT["NEEDED"]]
        self.soname = self.dynstr(self.dyn[DT["SONAME"]]) if DT["SONAME"] in self.dyn else None
        self._symbols()
        self.relocs = self._relocs()

    def _nsyms(self):
        if DT["HASH"] in self.dyn:
            return struct.unpack("<I", self.read(self.dyn[DT["HASH"]] + 4, 4))[0]
        # GNU hash: walk the chains to find the highest symbol index
        gh = self.dyn[DT["GNU_HASH"]]
        nbuckets, symoffset, bloom_size, _ = struct.unpack("<IIII", self.read(gh, 16))
        buckets_va = gh + 16 + 8 * bloom_size
        buckets = struct.unpack(f"<{nbuckets}I", self.read(buckets_va, 4 * nbuckets))
        last = max(buckets) if buckets else 0
        if last < symoffset:
            return symoffset
        chain_va = buckets_va + 4 * nbuckets
        while True:
            h = struct.unpack("<I", self.read(chain_va + 4 * (last - symoffset), 4))[0]
            if h & 1:
                return last + 1
            last += 1

    def _symbols(self):
        n = self._nsyms()
        base = self.dyn[DT["SYMTAB"]]
        vs = self.dyn.get(DT["VERSYM"])
        self.syms = []
        for i in range(n):
            name, info, other, shndx, value, size = struct.unpack("<IBBHQQ", self.read(base + 24 * i, 24))
            s = Sym()
            s.name, s.value, s.size, s.bind, s.type, s.shndx, s.index = self.dynstr(name), value, size, info >> 4, info & 15, shndx, i
            s.version = struct.unpack("<H", self.read(vs + 2 * i, 2))[0] if vs else 0
            self.syms.append(s)

    def exports(self):
        return [s for s in self.syms if s.defined and s.name and s.bind in (1, 2) and not (s.version & 0x8000)]

    def _relocs(self):
        out = []   # (offset, type, symindex, addend)
        def rela(va, size):
            for i in range(size // 24):
                o, info, a = struct.unpack("<QQq", self.read(va + 24 * i, 24))
                out.append((o, info & 0xFFFFFFFF, info >> 32, a))
        if DT["RELA"] in self.dyn:
            rela(self.dyn[DT["RELA"]], self.dyn[DT["RELASZ"]])
        if DT["JMPREL"] in self.dyn:
            if self.dyn.get(DT["PLTREL"], 7) != 7:
                raise ValueError("REL (not RELA) PLT relocations")
            rela(self.dyn[DT["JMPREL"]], self.dyn[DT["PLTRELSZ"]])
        if DT["REL"] in self.dyn or DT["ANDROID_REL"] in self.dyn:
            raise ValueError("REL relocations on arm64")
        for t, sz in ((DT["RELR"], DT["RELRSZ"]), (DT["ANDROID_RELR"], DT["ANDROID_RELRSZ"])):
            if t in self.dyn:
                out += [(o, R["RELATIVE"], 0, None) for o in self._relr(self.dyn[t], self.dyn[sz])]
        if DT["ANDROID_RELA"] in self.dyn:
            out += self._aps2(self.dyn[DT["ANDROID_RELA"]], self.dyn[DT["ANDROID_RELASZ"]])
        return out

    def _relr(self, va, size):
        words = struct.unpack(f"<{size // 8}Q", self.read(va, size))
        res, where = [], 0
        for w in words:
            if not w & 1:
                res.append(w)
                where = w + 8
            else:
                b, w = 0, w >> 1
                while w:
                    if w & 1:
                        res.append(where + 8 * b)
                    w >>= 1
                    b += 1
                where += 8 * 63
        return res

    def _aps2(self, va, size):
        """Android packed relocations (APS2): SLEB128 groups (bionic linker/linker_sleb128.h + packed_reloc_iterator)."""
        buf = self.read(va, size)
        if buf[:4] != b"APS2":
            raise ValueError("unknown packed relocation format")
        pos = [4]

        def sleb():
            r, sh = 0, 0
            while True:
                b = buf[pos[0]]
                pos[0] += 1
                r |= (b & 0x7F) << sh
                sh += 7
                if not b & 0x80:
                    if b & 0x40:
                        r -= 1 << sh
                    return r
        n, off = sleb(), sleb()
        out, info, addend = [], 0, 0
        while len(out) < n:
            gsize, gflags = sleb(), sleb()
            by_info, by_delta, by_addend, has_addend = gflags & 1, gflags & 2, gflags & 4, gflags & 8
            delta = sleb() if by_delta else None
            if by_info:
                info = sleb()
            if has_addend and by_addend:
                addend += sleb()
            elif not has_addend:
                addend = 0
            for _ in range(gsize):
                off += delta if by_delta else sleb()
                if not by_info:
                    info = sleb()
                if has_addend and not by_addend:
                    addend += sleb()
                info &= (1 << 64) - 1
                out.append((off & ((1 << 64) - 1), info & 0xFFFFFFFF, info >> 32, addend))
        return out

    def init_array(self):
        res = []
        for t, sz in ((DT["PREINIT_ARRAY"], DT["PREINIT_ARRAYSZ"]), (DT["INIT_ARRAY"], DT["INIT_ARRAYSZ"])):
            if t in self.dyn:
                res += [self.dyn[t] + 8 * i for i in range(self.dyn[sz] // 8)]
        return res
