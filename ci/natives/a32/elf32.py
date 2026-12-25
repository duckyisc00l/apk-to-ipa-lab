"""a32: the parts of a 32-bit ARM ELF shared library (armeabi-v7a .so) that the recompiler needs.

Segments (what goes where in the guest's 4 GB window), the dynamic symbols, relocations (REL, never RELA on ARM) and
init arrays. Read only: nothing here runs the library.
"""
import struct

PT_LOAD, PT_DYNAMIC, PT_ARM_EXIDX = 1, 2, 0x70000001
PF_X, PF_W, PF_R = 1, 2, 4
DT = dict(NULL=0, NEEDED=1, PLTRELSZ=2, HASH=4, STRTAB=5, SYMTAB=6, RELA=7, STRSZ=10, SYMENT=11, INIT=12, FINI=13,
          SONAME=14, REL=17, RELSZ=18, JMPREL=23, INIT_ARRAY=25, FINI_ARRAY=26, INIT_ARRAYSZ=27, FINI_ARRAYSZ=28,
          GNU_HASH=0x6ffffef5, VERSYM=0x6ffffff0, RELCOUNT=0x6ffffffa, ANDROID_REL=0x6000000f, ANDROID_RELSZ=0x60000010)
R_ARM = dict(NONE=0, ABS32=2, REL32=3, COPY=20, GLOB_DAT=21, JUMP_SLOT=22, RELATIVE=23, TLS_DTPMOD32=17,
             TLS_DTPOFF32=18, TLS_TPOFF32=19, IRELATIVE=160)
RNAME = {v: k for k, v in R_ARM.items()}
STT_FUNC, STT_OBJECT, STT_TLS, STT_GNU_IFUNC = 2, 1, 6, 10
SHN_UNDEF = 0


class Seg:
    def __init__(self, vaddr, memsz, off, filesz, flags):
        self.vaddr, self.memsz, self.off, self.filesz, self.flags = vaddr, memsz, off, filesz, flags

    def __repr__(self):
        return "Seg(%#x+%#x %s)" % (self.vaddr, self.memsz, "".join(c for c, b in (("r", 4), ("w", 2), ("x", 1)) if self.flags & b))


class Sym:
    def __init__(self, name, value, size, typ, bind, shndx):
        self.name, self.value, self.size, self.type, self.bind, self.shndx = name, value, size, typ, bind, shndx

    @property
    def defined(self):
        return self.shndx != SHN_UNDEF


class Elf32:
    def __init__(self, data):
        if data[:4] != b"\x7fELF" or data[4] != 1 or data[5] != 1:
            raise ValueError("not a little-endian 32-bit ELF")
        self.data = data
        (self.type, self.machine, _, self.entry, phoff, shoff, _, _, phentsize, phnum, shentsize, shnum,
         shstrndx) = struct.unpack_from("<HHIIIIIHHHHHH", data, 16)
        if self.machine != 40:
            raise ValueError("not ARM (e_machine %d)" % self.machine)
        self.segs, self.dyn_off, self.exidx = [], None, None
        for i in range(phnum):
            t, off, va, _, fsz, msz, fl, _ = struct.unpack_from("<8I", data, phoff + i * phentsize)
            if t == PT_LOAD:
                self.segs.append(Seg(va, msz, off, fsz, fl))
            elif t == PT_DYNAMIC:
                self.dyn_off = (va, fsz)
            elif t == PT_ARM_EXIDX:
                self.exidx = (va, msz)
        self.dyn = {}
        self.needed = []
        if self.dyn_off:
            va, sz = self.dyn_off
            for i in range(sz // 8):
                tag, val = struct.unpack_from("<iI", self.bytes_at(va + 8 * i, 8))
                if tag == 0:
                    break
                if tag == DT["NEEDED"]:
                    self.needed.append(val)
                else:
                    self.dyn.setdefault(tag, val)
        strtab = self.dyn.get(DT["STRTAB"])
        self.needed = [self.cstr(strtab + n) for n in self.needed] if strtab else []
        self.soname = self.cstr(strtab + self.dyn[DT["SONAME"]]) if DT["SONAME"] in self.dyn else None
        self.syms = self._syms()
        self.rels = self._rels()
        # code ranges from the section headers, when present: executable segments often hold .rodata too, and
        # data there read as instructions is junk
        self.code = []
        self.plt = None
        try:
            if shoff and shnum and shentsize >= 40 and shoff + shnum * shentsize <= len(data):
                hdrs = [struct.unpack_from("<10I", data, shoff + i * shentsize) for i in range(shnum)]
                stro = hdrs[shstrndx][4] if shstrndx < shnum else None
                for h in hdrs:
                    name = b""
                    if stro is not None:
                        e = data.find(b"\0", stro + h[0])
                        name = data[stro + h[0]:e]
                    if h[1] == 1 and h[2] & 4 and h[3] and h[5]:          # PROGBITS, SHF_EXECINSTR
                        self.code.append((h[3], h[3] + h[5]))
                        if name == b".plt":
                            self.plt = (h[3], h[3] + h[5])
        except struct.error:
            self.code = []

    # --- memory as the library sees it (by virtual address) ---
    def seg_of(self, va):
        for s in self.segs:
            if s.vaddr <= va < s.vaddr + s.memsz:
                return s
        return None

    def bytes_at(self, va, n):
        s = self.seg_of(va)
        if s is None:
            raise ValueError("address %#x is in no segment" % va)
        o = va - s.vaddr
        b = self.data[s.off + o: s.off + min(o + n, s.filesz)]
        return b + b"\0" * (n - len(b))

    def u32(self, va):
        return struct.unpack("<I", self.bytes_at(va, 4))[0]

    def cstr(self, va):
        out = bytearray()
        while True:
            c = self.bytes_at(va + len(out), 1)[0]
            if c == 0:
                return out.decode("utf-8", "replace")
            out.append(c)

    def is_exec(self, va):
        s = self.seg_of(va)
        return bool(s and s.flags & PF_X)

    def is_code(self, va):
        """may code be at va: inside an executable section (or segment, with no section headers)"""
        if self.code:
            return any(lo <= va < hi for lo, hi in self.code)
        return self.is_exec(va)

    def _nsyms(self):
        if DT["HASH"] in self.dyn:
            return self.u32(self.dyn[DT["HASH"]] + 4)
        if DT["GNU_HASH"] in self.dyn:   # count from the GNU hash chains
            h = self.dyn[DT["GNU_HASH"]]
            nb, symoff, bloom, _ = struct.unpack("<4I", self.bytes_at(h, 16))
            buckets = h + 16 + 4 * bloom
            chains = buckets + 4 * nb
            last = max([self.u32(buckets + 4 * i) for i in range(nb)] + [0])
            if last < symoff:
                return symoff
            while not self.u32(chains + 4 * (last - symoff)) & 1:
                last += 1
            return last + 1
        return 0

    def _syms(self):
        st, strtab = self.dyn.get(DT["SYMTAB"]), self.dyn.get(DT["STRTAB"])
        if not st:
            return []
        out = []
        for i in range(self._nsyms()):
            name, value, size, info, _, shndx = struct.unpack("<IIIBBH", self.bytes_at(st + 16 * i, 16))
            out.append(Sym(self.cstr(strtab + name) if name else "", value, size, info & 15, info >> 4, shndx))
        return out

    def _rels(self):
        """(offset, type, symbol index) of every dynamic relocation: REL table, PLT table (Android's packed
        APS2 relocations are not read yet and are reported by the caller)"""
        out = []
        for tab, sz in ((DT["REL"], DT["RELSZ"]), (DT["JMPREL"], DT["PLTRELSZ"])):
            if tab in self.dyn:
                a, n = self.dyn[tab], self.dyn.get(sz, 0)
                for i in range(n // 8):
                    off, info = struct.unpack("<II", self.bytes_at(a + 8 * i, 8))
                    out.append((off, info & 0xff, info >> 8))
        return out

    def init_array(self):
        a, n = self.dyn.get(DT["INIT_ARRAY"]), self.dyn.get(DT["INIT_ARRAYSZ"], 0)
        return [self.u32(a + 4 * i) for i in range(n // 4)] if a else []
