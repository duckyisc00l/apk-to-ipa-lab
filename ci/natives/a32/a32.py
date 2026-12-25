"""a32: recompile 32-bit ARM Android libraries (armeabi-v7a .so: ARM and Thumb-2 code) into 64-bit ARM code, ahead
of time, so 32-bit-only apps and games (most hobby Unity games built with Mono, Dec 25 count: 53 of 99) can run on an
iPhone, which runs 64-bit code only and lets no app make code while it runs.

How the guest (the 32-bit library) lives inside the host (the 64-bit app):
  * Memory: one 4 GB window; a guest address is an offset into it. The host keeps the window's start in x28, and every
    guest load or store is [x28, wN, uxtw]. Each library is placed at a fixed guest address chosen here, so its
    relocations are applied once, now, and its whole image (code too: literal pools are read as data) is copied into
    the window when the app starts.
  * Registers: guest r0-r12 live in w0-w12, sp in w13, lr in w14; the flags are the host's own NZCV (ARM and AArch64
    agree on N, Z, C and V for add, subtract and compare). x15-x17 and x19-x26 are scratch, x27 points to the thread's
    context, x28 is the window. Guest VFP/NEON registers: q0-q15 = v0-v15 (d2n and d2n+1 are the two halves of vN).
  * Code: every guest instruction found by following the code from its entry points (exported functions, init
    arrays, code pointers in relocations, call and branch targets) becomes a few host instructions with a label.
    Direct branches stay direct. A branch to an address only known while running (return, call through a pointer,
    switch table) goes through a32_dispatch, which maps a guest address to its label (table built here, cached).
  * Calls out (imports such as __aeabi_uidivmod or libc functions) are guest addresses in a reserved range at the
    top of the window; the dispatcher sends them to host code.
Output: one AArch64 assembly file (Linux ELF or Mach-O, same text), plus a report of what could not be translated.

Usage: python3 -I a32.py OUT.s lib1.so [lib2.so ...]   (first library at guest address 0x01000000)
"""
import argparse, os, struct, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
DT_INIT_TAG = 12
DATA_NAMES = {"__stack_chk_guard", "__sF", "environ", "sys_signame", "sys_siglist", "optarg", "optind", "opterr", "optopt"}
from elf32 import Elf32, PF_X, PF_W, R_ARM, RNAME, STT_FUNC, STT_GNU_IFUNC, STT_OBJECT  # noqa: E402
from capstone import Cs, CS_ARCH_ARM, CS_MODE_THUMB, CS_MODE_ARM  # noqa: E402
from capstone import arm as A  # noqa: E402
from neon import Neon, Unsupported  # noqa: E402

THUNK_BASE = 0xFFFE0000      # imports: THUNK_BASE + 16 * index
EXIT_MARK = 0xFFFFFFF0       # the return address a32_call gives the guest: returning there leaves the guest
LIB_BASE = 0x01000000
DATA_IMPORTS = 0x00800000     # imported variables live here (below the first library)
REG = {**{"r%d" % i: "w%d" % i for i in range(13)}, "sb": "w9", "sl": "w10", "fp": "w11", "ip": "w12",
       "r13": "w13", "sp": "w13", "r14": "w14", "lr": "w14"}
CC = {A.ARM_CC_EQ: "eq", A.ARM_CC_NE: "ne", A.ARM_CC_HS: "hs", A.ARM_CC_LO: "lo", A.ARM_CC_MI: "mi",
      A.ARM_CC_PL: "pl", A.ARM_CC_VS: "vs", A.ARM_CC_VC: "vc", A.ARM_CC_HI: "hi", A.ARM_CC_LS: "ls",
      A.ARM_CC_GE: "ge", A.ARM_CC_LT: "lt", A.ARM_CC_GT: "gt", A.ARM_CC_LE: "le"}
INV = {"eq": "ne", "ne": "eq", "hs": "lo", "lo": "hs", "mi": "pl", "pl": "mi", "vs": "vc", "vc": "vs",
       "hi": "ls", "ls": "hi", "ge": "lt", "lt": "ge", "gt": "le", "le": "gt"}
# imports the runtime answers itself, on the guest's own registers (ARM run-time ABI helpers)
NATIVE_THUNKS = ["__aeabi_idiv", "__aeabi_uidiv", "__aeabi_idivmod", "__aeabi_uidivmod", "__aeabi_ldivmod",
                 "__aeabi_uldivmod", "__aeabi_memcpy", "__aeabi_memcpy4", "__aeabi_memcpy8", "__aeabi_memset",
                 "__aeabi_memset4", "__aeabi_memset8", "__aeabi_memclr", "__aeabi_memclr4", "__aeabi_memclr8",
                 "__aeabi_memmove", "__aeabi_memmove4", "__aeabi_memmove8", "__aeabi_llsl", "__aeabi_llsr",
                 "__aeabi_lasr"]


def imm_to(reg, v):
    """lines that put the 32-bit constant v into reg (a w register)"""
    v &= 0xFFFFFFFF
    lo, hi = v & 0xFFFF, v >> 16
    if hi == 0:
        return ["movz %s, #%d" % (reg, lo)]
    if lo == 0:
        return ["movz %s, #%d, lsl #16" % (reg, hi)]
    if v == 0xFFFFFFFF:
        return ["movn %s, #0" % reg]
    if hi == 0xFFFF:
        return ["movn %s, #%d" % (reg, (~v) & 0xFFFF)]
    return ["movz %s, #%d" % (reg, lo), "movk %s, #%d, lsl #16" % (reg, hi)]


def _lsl2(o):
    """a memory operand's index is shifted left by 2 (capstone gives it as the operand's shift, or as lshift)"""
    return o.mem.lshift == 2 or (o.shift.type == A.ARM_SFT_LSL and o.shift.value == 2)


class _Imm:
    """an immediate operand, made from capstone's "#imm8, #rot" pair"""
    def __init__(self, v):
        self.type, self.imm = A.ARM_OP_IMM, v
        self.shift = type("S", (), {"type": 0, "value": 0})()
        self.subtracted = False


ROT_IMM_OPS = {A.ARM_INS_ADD, A.ARM_INS_SUB, A.ARM_INS_ADC, A.ARM_INS_SBC, A.ARM_INS_RSB, A.ARM_INS_RSC, A.ARM_INS_AND,
               A.ARM_INS_ORR, A.ARM_INS_EOR, A.ARM_INS_BIC, A.ARM_INS_MOV, A.ARM_INS_MVN, A.ARM_INS_CMP, A.ARM_INS_CMN,
               A.ARM_INS_TST, A.ARM_INS_TEQ}


class Lib:
    def __init__(self, path, base):
        self.path, self.name = path, os.path.basename(path)
        self.elf = Elf32(open(path, "rb").read())
        self.base = base
        lo = min(s.vaddr for s in self.elf.segs)
        hi = max(s.vaddr + s.memsz for s in self.elf.segs)
        self.lo, self.hi = lo, hi
        self.tag = "".join(c if c.isalnum() else "_" for c in self.name)

    def g(self, va):
        return self.base + va


FAR_GUEST = 0x10000   # guest distance past which a conditional branch may not reach (host code is ~4x the guest's)

NORETURN = {"abort", "exit", "_exit", "_Exit", "__stack_chk_fail", "__cxa_throw", "__cxa_rethrow",
            "__cxa_bad_cast", "__cxa_bad_typeid", "__cxa_pure_virtual", "__cxa_deleted_virtual",
            "_ZSt9terminatev", "__assert2", "__assert", "longjmp", "siglongjmp", "_longjmp", "pthread_exit",
            "__fortify_fatal", "__cxa_call_unexpected", "_Unwind_Resume", "__gxx_personality_v0_noreturn",
            "_ZSt17__throw_bad_allocv", "_ZSt20__throw_length_errorPKc", "_ZSt20__throw_out_of_rangePKc",
            "_ZNSt6__ndk120__throw_length_errorEPKc", "_ZNSt6__ndk120__throw_out_of_rangeEPKc",
            "_ZSt19__throw_logic_errorPKc", "__libc_fatal", "quick_exit"}


class Translator(Neon):
    REG = REG

    def __init__(self, libs):
        self.libs = libs
        self.switch_n, self.switch_tbl = {}, {}
        for k, lib in enumerate(libs):
            lib.lidx = k
        self.missing = set()       # (lib, va) branched to directly but not translated: stubs to the dispatcher
        self._pcrel = {}           # explore(): register -> value from a pc-relative load / movw+movt, for code_consts
        self.dead_flags = False    # set per instruction by run(): nothing reads the flags it would set
        self.comments = bool(os.environ.get("A32_COMMENTS"))
        self.report = []
        self.imports = []          # symbol names, index = thunk number
        self.import_ix = {}
        self.marks = {}            # lib -> bytearray over [lo, hi): 1 = Thumb instruction starts here, 2 = ARM
        self.it_pending = {}       # (lib, va) -> instruction decoded together with its IT instruction
        self.n_insns = 0
        self.dataimp = {}          # imported variables: name -> (guest address, size), in DATA_IMPORTS
        self.data_top = DATA_IMPORTS
        self.out = []
        self.cs_t = Cs(CS_ARCH_ARM, CS_MODE_THUMB)
        self.cs_a = Cs(CS_ARCH_ARM, CS_MODE_ARM)
        for c in (self.cs_t, self.cs_a):
            c.detail = True
        self.labels = set()
        self.n_lbl = 0

    # ---------- symbols and imports ----------
    def lookup(self, name):
        for lib in self.libs:
            for s in lib.elf.syms:
                if s.name == name and s.defined and s.bind in (1, 2):
                    return lib, s
        return None

    def thunk(self, name):
        if name not in self.import_ix:
            self.import_ix[name] = len(self.imports)
            self.imports.append(name)
        return THUNK_BASE + 16 * self.import_ix[name]

    def sym_addr(self, lib, idx):
        s = lib.elf.syms[idx]
        if s.defined:
            return lib.g(s.value)
        f = self.lookup(s.name)
        if f:
            return f[0].g(f[1].value)
        # a variable of the C library (__stack_chk_guard, __sF, environ) or of OpenSL ES (SL_IID_*): guest memory.
        # Some linkers leave an imported variable untyped, so the known names count too.
        if s.type == STT_OBJECT or s.name.startswith("SL_IID_") or s.name in DATA_NAMES:
            if s.name not in self.dataimp:
                size = max(s.size, 4)
                self.dataimp[s.name] = (self.data_top, size)
                self.data_top = (self.data_top + size + 15) & ~15
            return self.dataimp[s.name][0]
        return self.thunk(s.name)

    # ---------- guest images (relocations applied) ----------
    def image(self, lib):
        e = lib.elf
        img = bytearray(lib.hi - lib.lo)
        for s in e.segs:
            img[s.vaddr - lib.lo: s.vaddr - lib.lo + s.filesz] = e.data[s.off: s.off + s.filesz]
        for off, typ, si in e.rels:
            o = off - lib.lo
            cur = struct.unpack_from("<I", img, o)[0]
            if typ == R_ARM["RELATIVE"]:
                v = cur + lib.base
            elif typ in (R_ARM["GLOB_DAT"], R_ARM["JUMP_SLOT"]):
                v = self.sym_addr(lib, si)
            elif typ == R_ARM["ABS32"]:
                v = self.sym_addr(lib, si) + cur
            elif typ == R_ARM["NONE"]:
                continue
            else:
                self.report.append("%s: relocation %s at %#x not handled" % (lib.name, RNAME.get(typ, typ), off))
                continue
            struct.pack_into("<I", img, o, v & 0xFFFFFFFF)
        return img

    # ---------- finding the code ----------
    def entries(self, lib, img):
        """(va, thumb?) of every place code may start, from what the library itself says"""
        e, out = lib.elf, []
        for s in e.syms:
            if s.defined and s.type in (STT_FUNC, STT_GNU_IFUNC) and s.value:
                out.append((s.value & ~1, bool(s.value & 1)))
        # code pointers in the data: relocated words that point into executable segments
        for off, typ, si in e.rels:
            if typ in (R_ARM["RELATIVE"], R_ARM["ABS32"]):
                v = struct.unpack_from("<I", img, off - lib.lo)[0] - lib.base
                if e.is_code(v & ~1):
                    out.append((v & ~1, bool(v & 1)))
        for v in e.init_array():
            if v and e.is_code(v & ~1):
                out.append((v & ~1, bool(v & 1)))
        return out

    def explore_exidx(self, lib):
        """functions the walk didn't reach (called only through pointers made at run time, like Unity's callbacks)
        but listed in .ARM.exidx, which names every function the unwinder knows. The table has no Thumb bit, so a
        function takes the mode of the code just before it, if its first instructions decode in that mode"""
        ex = lib.elf.exidx
        if not ex:
            return
        mk = self.marks.setdefault(lib, bytearray(lib.hi - lib.lo))
        starts, n_new = [], 0
        for k in range(ex[1] // 8):
            a = ex[0] + 8 * k
            try:
                w0 = lib.elf.u32(a)
            except ValueError:
                break
            off = w0 & 0x7FFFFFFF
            if off & 0x40000000:
                off -= 0x80000000
            fa = (a + off) & 0xFFFFFFFF
            if not (lib.lo <= fa < lib.hi) or not lib.elf.is_code(fa) or mk[fa - lib.lo]:
                continue
            mode = 0
            for b in range(fa - 1, max(lib.lo, fa - 0x10000) - 1, -1):
                if mk[b - lib.lo] in (1, 2):
                    mode = mk[b - lib.lo]
                    break
            for thumb in ((True, False) if mode != 2 else (False, True)):
                if not thumb and fa & 3:
                    continue
                ok = True
                va = fa
                for _ in range(3):
                    j = self.decode(lib, va, thumb)
                    if j is None or j.id in (A.ARM_INS_UDF, A.ARM_INS_BKPT, A.ARM_INS_SVC):
                        ok = False
                        break
                    va += j.size
                self.it_pending.clear()
                if ok and (thumb or self.looks_like_arm_function(lib, fa)):
                    starts.append((fa, thumb))
                    break
        before = self.n_insns
        if starts:
            self.explore(lib, starts)
        self.report.append("%s: %d functions found only through .ARM.exidx (%d instructions)" %
                           (lib.name, len(starts), self.n_insns - before))

    def decode(self, lib, va, thumb):
        """the instruction at va. Instructions inside an IT block come from decoding the block in one go (decoded
        one by one, capstone forgets the block: no condition, and 16-bit forms look flag-setting)"""
        key = (lib, va)
        if key in self.it_pending:
            return self.it_pending.pop(key)
        try:
            b = lib.elf.bytes_at(va, 4)
        except ValueError:
            return None
        cs = self.cs_t if thumb else self.cs_a
        i = next(cs.disasm(b, va, 1), None)
        if i is None:
            return None
        if thumb and i.id == A.ARM_INS_IT:
            n = len(i.mnemonic.split()[0]) - 1
            blk = list(cs.disasm(lib.elf.bytes_at(va, 2 + 4 * n), va, n + 1))
            for j in blk[1:]:
                self.it_pending[(lib, j.address)] = j
        return i

    def dcached(self, lib, mk, va):
        """decode for run(): looking ahead decodes instructions early, and an IT block's instructions can only be
        decoded once (with the IT), so every decode goes through this cache"""
        i = self._dc.get(va)
        if i is None:
            i = self.decode(lib, va, mk[va - lib.lo] == 1)
            self._dc[va] = i
        return i

    FLAG_READERS = None

    def flags_dead_after(self, lib, mk, i, look=10):
        """True when no instruction can read the flags i sets: on the straight path after it, something sets all
        of N, Z, C and V first (cmp, adds...), or the function returns or calls out (flags are not kept across
        calls). Anything unclear (a branch, a conditional instruction, an IT block, adc/sbc) counts as a read"""
        if Translator.FLAG_READERS is None:
            Translator.FLAG_READERS = {A.ARM_INS_ADC, A.ARM_INS_SBC, A.ARM_INS_RSC, A.ARM_INS_RRX, A.ARM_INS_IT,
                                       A.ARM_INS_MRS}
        writers = (A.ARM_INS_CMP, A.ARM_INS_CMN)
        arith = (A.ARM_INS_ADD, A.ARM_INS_SUB, A.ARM_INS_RSB, A.ARM_INS_ADC, A.ARM_INS_SBC, A.ARM_INS_RSC)
        va = i.address + i.size
        for _ in range(look):
            if not (lib.lo <= va < lib.hi) or mk[va - lib.lo] not in (1, 2):
                return False
            j = self.dcached(lib, mk, va)
            if j is None or j.cc != A.ARM_CC_AL or j.id in Translator.FLAG_READERS:
                return False
            if j.id in writers or (j.id in arith and j.update_flags):
                return True
            if j.id in (A.ARM_INS_BL, A.ARM_INS_BLX):
                return True
            if j.id == A.ARM_INS_BX and j.operands[0].type == A.ARM_OP_REG and j.operands[0].reg == A.ARM_REG_LR:
                return True
            if j.id == A.ARM_INS_POP and any(o.reg == A.ARM_REG_PC for o in j.operands):
                return True
            if j.id in (A.ARM_INS_B, A.ARM_INS_CBZ, A.ARM_INS_CBNZ, A.ARM_INS_TBB, A.ARM_INS_TBH, A.ARM_INS_BX) or \
                    self.is_indirect_jump(j):
                return False
            if j.id == A.ARM_INS_VMRS or j.mnemonic.startswith("vmrs"):
                return False
            if any(o.type == A.ARM_OP_REG and o.reg == A.ARM_REG_PC for o in j.operands):
                return False
            va = j.address + j.size
        return False

    def is_thumb(self, lib, va):
        return self.marks[lib][va - lib.lo] == 1

    def explore(self, lib, starts):
        work = list(starts)
        mk = self.marks.setdefault(lib, bytearray(lib.hi - lib.lo))
        while work:
            va, thumb = work.pop()
            self._pcrel = {}
            while True:
                if not lib.lo <= va < lib.hi or mk[va - lib.lo] or not lib.elf.is_code(va):
                    break
                i = self.decode(lib, va, thumb)
                if i is None:
                    self.report.append("%s: can't decode at %#x (%s)" % (lib.name, va, "thumb" if thumb else "arm"))
                    break
                if any(mk[b - lib.lo] == 3 for b in range(va, min(va + i.size, lib.hi))):
                    break                       # runs into a literal pool (data) the code reads
                mk[va - lib.lo] = 1 if thumb else 2
                self.n_insns += 1
                nxt, ends = va + i.size, False
                m = i.id
                self.mark_literal(lib, mk, i, thumb)
                if m in (A.ARM_INS_B, A.ARM_INS_CBZ, A.ARM_INS_CBNZ, A.ARM_INS_BL, A.ARM_INS_BLX):
                    t = self.target(i)
                    if m in (A.ARM_INS_BL, A.ARM_INS_BLX) and t is not None and i.cc == A.ARM_CC_AL and \
                            self.plt_name(lib, t & ~1) in NORETURN:
                        ends = True             # nothing after a call to abort/__stack_chk_fail/__cxa_throw...
                    if t is not None:
                        tthumb = thumb if m != A.ARM_INS_BLX else not thumb
                        if m == A.ARM_INS_BLX and i.operands[0].type == A.ARM_OP_REG:
                            tthumb = None
                        if tthumb is not None:
                            work.append((t & ~1, tthumb))
                    if m == A.ARM_INS_B and i.cc == A.ARM_CC_AL:
                        ends = True
                elif m in (A.ARM_INS_TBB, A.ARM_INS_TBH):
                    for t in self.table_targets(lib, i):
                        work.append((t, True))
                    ends = True
                elif m == A.ARM_INS_BX and i.operands[0].reg == A.ARM_REG_PC:
                    work.append(((va + (4 if thumb else 8)) & ~3, False))      # bx pc: on into ARM code
                    ends = i.cc == A.ARM_CC_AL
                elif self.is_indirect_jump(i):
                    if not thumb:
                        for t in self.arm_switch_targets(lib, mk, i):
                            work.append((t & ~1, bool(t & 1)))
                    ends = i.cc == A.ARM_CC_AL
                for t in self.code_consts(lib, i, thumb):
                    work.append(t)
                if ends:
                    break
                va = nxt
        self.it_pending.clear()

    def in_it(self, lib, va):
        return False   # IT blocks: the last instruction of an IT block may be a conditional return; cc says so

    def mark_literal(self, lib, mk, i, thumb):
        """mark the words a pc-relative load reads (ldr/ldrd/vldr rX, [pc, #n]) as data (3), so a run of code
        that falls off its end (a call that never returns) stops there instead of decoding the pool"""
        if i.id not in (A.ARM_INS_LDR, A.ARM_INS_LDRD, A.ARM_INS_VLDR, A.ARM_INS_LDRH, A.ARM_INS_LDRB,
                        A.ARM_INS_LDRSH, A.ARM_INS_LDRSB):
            return
        for o in i.operands:
            if o.type == A.ARM_OP_MEM and o.mem.base == A.ARM_REG_PC and o.mem.index == 0:
                pc = (i.address + 4) & ~3 if thumb else i.address + 8
                a = pc + o.mem.disp
                n = 8 if i.id in (A.ARM_INS_LDRD,) or (i.id == A.ARM_INS_VLDR and
                                                        A.ARM_REG_D0 <= i.operands[0].reg <= A.ARM_REG_D31) else 4
                for b in range(a, a + n):
                    if lib.lo <= b < lib.hi and mk[b - lib.lo] == 0:
                        mk[b - lib.lo] = 3

    def plt_name(self, lib, t):
        """the imported function a PLT entry at t jumps to (add ip, pc, #a; add ip, ip, #b; ldr pc, [ip, #c]!)"""
        cache = self.__dict__.setdefault("_plt_cache", {})
        k = (lib, t)
        if k in cache:
            return cache[k]
        name = None
        e = lib.elf
        if e.plt and e.plt[0] <= t < e.plt[1]:
            try:
                ins = list(self.cs_a.disasm(e.bytes_at(t, 16), t, 4))
            except ValueError:
                ins = []
            slot, ok = None, False
            for j in ins:
                ops = j.operands
                if j.id == A.ARM_INS_ADD and len(ops) in (3, 4) and ops[2].type == A.ARM_OP_IMM:
                    imm = ops[2].imm & 0xFFFFFFFF
                    if len(ops) == 4 and ops[3].type == A.ARM_OP_IMM:   # "#imm8, #rot": imm8 rotated right by rot
                        r = ops[3].imm & 31
                        imm = ((imm >> r) | (imm << (32 - r))) & 0xFFFFFFFF if r else imm
                    if ops[1].reg == A.ARM_REG_PC:
                        slot = j.address + 8 + imm
                    elif ops[1].reg == A.ARM_REG_IP and slot is not None:
                        slot += imm
                elif j.id == A.ARM_INS_LDR and ops[0].reg == A.ARM_REG_PC and slot is not None:
                    slot += ops[1].mem.disp
                    ok = True
                    break
            if ok:
                if not hasattr(e, "_slot_names"):
                    e._slot_names = {}
                    for off, typ, si in e.rels:
                        if typ == R_ARM["JUMP_SLOT"] and si:
                            e._slot_names[off] = e.syms[si].name
                name = e._slot_names.get(slot & 0xFFFFFFFF)
        cache[k] = name
        return name

    def code_consts(self, lib, i, thumb):
        """addresses of code the instruction computes: a function's address made pc-relative, as position-independent
        code does it (ldr rX, [pc, #n] or movw/movt rX, then add rX, pc): callbacks and thread start routines that are
        never called directly. Only a Thumb address (odd) is taken as code, or an ARM one that starts like a function;
        an adr is not (it points at constants kept in the code)."""
        st = self._pcrel
        m, ops = i.id, i.operands
        out = []
        if m == A.ARM_INS_LDR and len(ops) == 2 and ops[1].type == A.ARM_OP_MEM and ops[1].mem.base == A.ARM_REG_PC \
                and ops[1].mem.index == 0 and ops[0].reg != A.ARM_REG_PC:
            pc = (i.address + 4) & ~3 if thumb else i.address + 8
            try:
                st[ops[0].reg] = lib.elf.u32(pc + ops[1].mem.disp)
            except ValueError:
                st.pop(ops[0].reg, None)
            return out
        if m in (A.ARM_INS_MOVW, A.ARM_INS_MOV) and len(ops) == 2 and ops[1].type == A.ARM_OP_IMM and \
                ops[0].reg != A.ARM_REG_PC:   # capstone names Thumb's movw "mov"
            st[ops[0].reg] = ops[1].imm & (0xFFFF if m == A.ARM_INS_MOVW else 0xFFFFFFFF)
            return out
        if m == A.ARM_INS_MOVT and len(ops) == 2 and ops[0].reg in st:
            st[ops[0].reg] = (st[ops[0].reg] & 0xFFFF) | ((ops[1].imm & 0xFFFF) << 16)
            return out
        if m == A.ARM_INS_ADD and ops and ops[0].type == A.ARM_OP_REG:
            regs = [o.reg for o in ops if o.type == A.ARM_OP_REG]
            d = regs[0]
            srcs = regs[1:] if len(regs) > 2 else regs
            if A.ARM_REG_PC in srcs and len(regs) in (2, 3):
                other = [r for r in srcs if r != A.ARM_REG_PC]
                base = other[0] if other else d
                if base in st and all(o.shift.type == A.ARM_SFT_INVALID for o in ops if o.type == A.ARM_OP_REG):
                    v = (st.pop(base) + i.address + (4 if thumb else 8)) & 0xFFFFFFFF
                    if v & 1 and lib.elf.is_code(v & ~1):
                        out.append((v & ~1, True))
                    elif not v & 3 and lib.elf.is_code(v) and self.looks_like_arm_function(lib, v):
                        out.append((v, False))
                    return out
        # anything else that writes a register forgets what it held
        if ops and ops[0].type == A.ARM_OP_REG and m not in (A.ARM_INS_CMP, A.ARM_INS_CMN, A.ARM_INS_TST, A.ARM_INS_TEQ,
                                                             A.ARM_INS_STR, A.ARM_INS_STRB, A.ARM_INS_STRH, A.ARM_INS_STRD,
                                                             A.ARM_INS_PUSH):
            st.pop(ops[0].reg, None)
        return out

    def arm_switch_targets(self, lib, mk, i):
        """targets of an ARM-mode switch, from the instructions just before the jump. Three shapes:
          addls pc, pc, rI, lsl #2           a run of branches right after (gcc)
          ldr pc, [pc, rI, lsl #2]           a table of addresses right after
          add rB, pc, #k ... ldr rO, [rB, rI, lsl #2] ... add pc, rB, rO
                                             a table of offsets from rB (clang; Unity's xxhash tail)
        The entry count comes from "cmp rI, #c" (c + 1 entries) or "and rI, rX, #2^n-1" (2^n entries) before it.
        The table's words are marked as data. Returns guest addresses (bit 0 set for Thumb)"""
        ops, va = i.operands, i.address
        back = []
        for k in range(1, 20):
            a = va - 4 * k
            if not lib.lo <= a < lib.hi or mk[a - lib.lo] != 2:
                break
            j = self.decode(lib, a, False)
            if j is None:
                break
            back.append(j)

        def count(reg, start=0):
            for j in back[start:]:
                jo = j.operands
                if j.id == A.ARM_INS_CMP and len(jo) == 2 and jo[0].type == A.ARM_OP_REG and jo[0].reg == reg and \
                        jo[1].type == A.ARM_OP_IMM:
                    return (jo[1].imm & 0xFFFFFFFF) + 1
                if j.id == A.ARM_INS_AND and len(jo) == 3 and jo[0].type == A.ARM_OP_REG and jo[0].reg == reg and \
                        jo[2].type == A.ARM_OP_IMM:
                    v = jo[2].imm & 0xFFFFFFFF
                    return v + 1 if v and not (v & (v + 1)) and v < 4096 else None
                if jo and jo[0].type == A.ARM_OP_REG and jo[0].reg == reg and j.id not in (A.ARM_INS_STR, A.ARM_INS_CMP,
                                                                                             A.ARM_INS_TST):
                    return None             # set some other way: unknown bound
            return None

        def word(a):
            return struct.unpack("<I", lib.elf.bytes_at(a, 4))[0]

        def mark(a, n):
            for b in range(a, a + 4 * n):
                if lib.lo <= b < lib.hi and not mk[b - lib.lo]:
                    mk[b - lib.lo] = 3

        out = []
        m = i.id
        # addls pc, pc, rI, lsl #2
        if m == A.ARM_INS_ADD and len(ops) == 3 and ops[1].type == A.ARM_OP_REG and ops[1].reg == A.ARM_REG_PC and \
                ops[2].type == A.ARM_OP_REG and ops[2].shift.type == A.ARM_SFT_LSL and ops[2].shift.value == 2:
            n = count(ops[2].reg)
            if n and n <= 1024:
                out = [va + 8 + 4 * k for k in range(n)]
        # ldr pc, [pc, rI, lsl #2]
        elif m == A.ARM_INS_LDR and len(ops) == 2 and ops[1].type == A.ARM_OP_MEM and ops[1].mem.base == A.ARM_REG_PC \
                and ops[1].mem.index != 0 and _lsl2(ops[1]) and not ops[1].subtracted:
            n = count(ops[1].mem.index)
            if n and n <= 1024:
                base = va + 8
                try:
                    out = [word(base + 4 * k) for k in range(n)]
                except ValueError:
                    out = []
                mark(base, n)
        # a linker's long-branch veneer: ldr ip, [pc]; add pc, ip, pc; .word target - (here + 8)
        elif m == A.ARM_INS_ADD and len(ops) == 3 and ops[2].type == A.ARM_OP_REG and ops[2].reg == A.ARM_REG_PC and \
                ops[1].type == A.ARM_OP_REG and back and back[0].id == A.ARM_INS_LDR and \
                back[0].operands[0].reg == ops[1].reg and back[0].operands[1].type == A.ARM_OP_MEM and \
                back[0].operands[1].mem.base == A.ARM_REG_PC and back[0].operands[1].mem.index == 0:
            try:
                lit = lib.elf.u32(back[0].address + 8 + back[0].operands[1].mem.disp)
                out = [(lit + va + 8) & 0xFFFFFFFF]
            except ValueError:
                out = []
        # add pc, rB, rO with rO = [rB + rI << 2] and rB = pc + k
        elif m == A.ARM_INS_ADD and len(ops) == 3 and all(o.type == A.ARM_OP_REG and o.shift.type == A.ARM_SFT_INVALID
                                                           for o in ops[1:]):
            for rb, ro in ((ops[1].reg, ops[2].reg), (ops[2].reg, ops[1].reg)):
                ld = idx = base = None
                for j in back:
                    jo = j.operands
                    if ld is None and j.id == A.ARM_INS_LDR and len(jo) == 2 and jo[0].reg == ro and \
                            jo[1].type == A.ARM_OP_MEM and jo[1].mem.base == rb and jo[1].mem.index != 0 and \
                            _lsl2(jo[1]) and not jo[1].subtracted and j.cc == A.ARM_CC_AL:
                        ld, idx = j, jo[1].mem.index
                        continue
                    if jo and jo[0].type == A.ARM_OP_REG and jo[0].reg == rb:
                        if j.id == A.ARM_INS_ADD and len(jo) == 3 and jo[1].type == A.ARM_OP_REG and \
                                jo[1].reg == A.ARM_REG_PC and jo[2].type == A.ARM_OP_IMM:
                            base = (j.address + 8 + (jo[2].imm & 0xFFFFFFFF)) & 0xFFFFFFFF
                        elif j.id == A.ARM_INS_ADR:
                            base = jo[1].imm & 0xFFFFFFFF
                        break
                    if ld is None and jo and jo[0].type == A.ARM_OP_REG and jo[0].reg == ro and \
                            j.id not in (A.ARM_INS_STR, A.ARM_INS_CMP, A.ARM_INS_TST):
                        break
                if ld is None or base is None:
                    continue
                n = count(idx, back.index(ld) + 1)
                if n and n > 1024:
                    continue
                try:
                    if n:
                        out = [(base + word(base + 4 * k)) & 0xFFFFFFFF for k in range(n)]
                    else:   # the bound is checked somewhere else: read until the table runs into the first case
                        out, first, k = [], None, 0
                        while k < 1024 and (first is None or base + 4 * k < first):
                            t = (base + word(base + 4 * k)) & 0xFFFFFFFF
                            if not (lib.lo <= t < lib.hi) or t & 3 or t <= base:
                                break
                            out.append(t)
                            first = t if first is None else min(first, t)
                            k += 1
                        if out:
                            self.report.append("%s: switch at %#x: no bounds check found, read %d entries" %
                                               (lib.name, va, len(out)))
                except ValueError:
                    out = []
                mark(base, len(out))
                break
        good = [t for t in out if lib.lo <= (t & ~1) < lib.hi and lib.elf.is_code(t & ~1) and (t & 1 or not t & 3)]
        if out and len(good) != len(out):
            self.report.append("%s: switch at %#x: %d of %d targets look wrong, none followed" %
                               (lib.name, va, len(out) - len(good), len(out)))
            return []
        in_plt = lib.elf.plt and lib.elf.plt[0] <= va < lib.elf.plt[1]
        if not out and not in_plt and (m == A.ARM_INS_ADD or (m == A.ARM_INS_LDR and len(ops) == 2 and
                                                              ops[1].type == A.ARM_OP_MEM and
                                                              ops[1].mem.base != A.ARM_REG_SP)):
            self.report.append("%s: jump through a register at %#x (%s %s): targets not known" %
                               (lib.name, va, i.mnemonic, i.op_str))
        self.n_switch = getattr(self, "n_switch", 0) + (1 if out else 0)
        return good

    def looks_like_arm_function(self, lib, va):
        if lib.elf.plt and lib.elf.plt[0] <= va < lib.elf.plt[1]:
            return True                                     # a PLT entry (a thunk on the way to an import)
        try:
            j = next(self.cs_a.disasm(lib.elf.bytes_at(va, 4), va, 1), None)
        except ValueError:
            return False
        if j is None:
            return False
        # a function's first instruction always runs: unconditional (constants read as ARM code mostly look
        # conditional, since their top four bits are seldom 1110)
        return j.cc == A.ARM_CC_AL and j.id not in (A.ARM_INS_SVC, A.ARM_INS_CDP, A.ARM_INS_LDC, A.ARM_INS_STC,
                                                     A.ARM_INS_MCR, A.ARM_INS_MRC, A.ARM_INS_UDF)

    def target(self, i):
        for o in i.operands:
            if o.type == A.ARM_OP_IMM:
                return o.imm & 0xFFFFFFFF
        return None

    def is_indirect_jump(self, i):
        m = i.id
        if m in (A.ARM_INS_BX, A.ARM_INS_BXJ):
            return True
        if m in (A.ARM_INS_POP, A.ARM_INS_LDM, A.ARM_INS_LDMDB, A.ARM_INS_LDMIB, A.ARM_INS_LDMDA):
            return any(o.type == A.ARM_OP_REG and o.reg == A.ARM_REG_PC for o in i.operands)
        if m in (A.ARM_INS_LDR, A.ARM_INS_MOV, A.ARM_INS_ADD, A.ARM_INS_SUB) and i.operands and \
                i.operands[0].type == A.ARM_OP_REG and i.operands[0].reg == A.ARM_REG_PC:
            return True
        return False

    def table_targets(self, lib, i):
        """targets of a tbb/tbh switch: the entry count comes from the bounds check just before it (cmp rI, #N)"""
        mem = i.operands[0].mem
        tbl = i.address + 4
        if mem.base != A.ARM_REG_PC:
            tbl = self.adr_before(lib, i, mem.base)
            if tbl is None:
                self.report.append("%s: switch table at %#x not based on pc or an adr" % (lib.name, i.address))
                return []
            self.switch_tbl[(lib, i.address)] = tbl
        n = None
        for back in range(2, 24, 2):
            j = None
            if True:
                try:
                    j = next(self.cs_t.disasm(lib.elf.bytes_at(i.address - back, 4), i.address - back, 1), None)
                except ValueError:
                    j = None
            if j and j.id == A.ARM_INS_CMP and len(j.operands) == 2 and j.operands[0].type == A.ARM_OP_REG and \
                    j.operands[0].reg == mem.index and j.operands[1].type == A.ARM_OP_IMM:
                n = j.operands[1].imm + 1
                break
        base = i.address + 4     # targets are counted from the tbb/tbh itself, wherever the table is
        size = 1 if i.id == A.ARM_INS_TBB else 2
        if n is None:
            n = 0   # read until the table runs into the first target
            first = None
            while n < 1024:
                e = lib.elf.bytes_at(tbl + n * size, size)
                t = base + 2 * (e[0] if size == 1 else struct.unpack("<H", e)[0])
                first = t if first is None else min(first, t)
                n += 1
                if tbl + n * size >= first > tbl or (first <= tbl and n >= 256):
                    break
            self.report.append("%s: switch at %#x: no bounds check found, read %d entries" % (lib.name, i.address, n))
        self.switch_n[(lib, i.address)] = n
        mk = self.marks.get(lib)
        if tbl != i.address + 4 and mk is not None:     # a table elsewhere: keep its bytes out of the code
            for b in range(tbl, min(tbl + n * size, lib.hi)):
                if mk[b - lib.lo] == 0:
                    mk[b - lib.lo] = 3
        out = []
        for k in range(n):
            e = lib.elf.bytes_at(tbl + k * size, size)
            out.append(base + 2 * (e[0] if size == 1 else struct.unpack("<H", e)[0]))
        return out

    def adr_before(self, lib, i, reg):
        """the address an adr (or add rX, pc, #imm) just before i put in reg: "adr.w r0, T; tbb [r0, r1]" """
        for back in range(2, 20, 2):
            try:
                j = next(self.cs_t.disasm(lib.elf.bytes_at(i.address - back, 4), i.address - back, 1), None)
            except ValueError:
                j = None
            if not j or j.address + j.size > i.address:
                continue
            jo = j.operands
            if not jo or jo[0].type != A.ARM_OP_REG or jo[0].reg != reg:
                continue
            pc = (j.address + 4) & ~3
            if j.id == A.ARM_INS_ADR and len(jo) == 2 and jo[1].type == A.ARM_OP_IMM:
                return pc + jo[1].imm
            if j.id in (A.ARM_INS_ADD, A.ARM_INS_ADDW, A.ARM_INS_SUB, A.ARM_INS_SUBW) and len(jo) == 3 and \
                    jo[1].type == A.ARM_OP_REG and jo[1].reg == A.ARM_REG_PC and jo[2].type == A.ARM_OP_IMM:
                return pc + (jo[2].imm if j.id in (A.ARM_INS_ADD, A.ARM_INS_ADDW) else -jo[2].imm)
            return None     # something else wrote it
        return None

    # ---------- translation of one instruction ----------
    def lbl(self, lib, va):
        return "L%d_%x" % (lib.lidx, va)

    def is_far(self, lib, i, t):
        """may a conditional branch from i to t be out of reach (1 MB of host code)? Far in the guest, or a stub
        (stubs sit at the end of the output)"""
        t &= 0xFFFFFFFF
        mk = self.marks.get(lib)
        if mk is None or not (lib.lo <= t < lib.hi) or mk[t - lib.lo] not in (1, 2):
            return True
        return abs(t - i.address) > FAR_GUEST

    def blbl(self, lib, t):
        """label for a direct branch target: the translated instruction, or (when nothing was translated there:
        data read as code jumping off into data) a stub that hands the address to the dispatcher, which reports it"""
        t &= 0xFFFFFFFF
        mk = self.marks.get(lib)
        if mk is not None and lib.lo <= t < lib.hi and mk[t - lib.lo] in (1, 2):
            return self.lbl(lib, t)
        self.missing.add((lib, t))
        return "Lm%d_%x" % (lib.lidx, t)

    def fresh(self):
        self.n_lbl += 1
        return "Lt%d" % self.n_lbl

    def pcval(self, lib, i):
        thumb = self.is_thumb(lib, i.address)
        return lib.g(i.address + (4 if thumb else 8))

    def rd(self, lib, i, o, scratch="w17"):
        """(lines, host register) giving the value of a guest register operand (pc reads give a constant)"""
        if o.reg == A.ARM_REG_PC:
            return imm_to(scratch, self.pcval(lib, i)), scratch
        n = i.reg_name(o.reg)
        if n not in REG:
            raise Unsupported("register " + n)
        return [], REG[n]

    def wr(self, i, o):
        n = i.reg_name(o.reg)
        if o.reg == A.ARM_REG_PC:
            return "pc"
        if n not in REG:
            raise Unsupported("register " + n)
        return REG[n]

    def shifted(self, lib, i, o, scratch):
        """(lines, operand text) for an operand register with its shift: 'w3' or 'w3, lsl #2' or a computed scratch"""
        lines, r = self.rd(lib, i, o, scratch)
        st, sv = o.shift.type, o.shift.value
        if st == A.ARM_SFT_INVALID or (st == A.ARM_SFT_LSL and sv == 0):
            return lines, r
        if st in (A.ARM_SFT_LSL, A.ARM_SFT_LSR, A.ARM_SFT_ASR):
            nm = {A.ARM_SFT_LSL: "lsl", A.ARM_SFT_LSR: "lsr", A.ARM_SFT_ASR: "asr"}[st]
            if sv == 32:   # ARM lsr #32 = 0, asr #32 = all sign bits
                if st == A.ARM_SFT_LSR:
                    return lines, "wzr"
                return lines + ["asr %s, %s, #31" % (scratch, r)], scratch
            return lines, "%s, %s #%d" % (r, nm, sv)
        if st == A.ARM_SFT_ROR:
            return lines + ["ror %s, %s, #%d" % (scratch, r, sv)], scratch
        if st == A.ARM_SFT_RRX:   # (C << 31) | (r >> 1): C from the flags
            return lines + ["cset w15, hs", "extr %s, w15, %s, #1" % (scratch, r)], scratch
        if st in (A.ARM_SFT_LSL_REG, A.ARM_SFT_LSR_REG, A.ARM_SFT_ASR_REG, A.ARM_SFT_ROR_REG):
            amt = REG[i.reg_name(sv)]
            return lines + self.regshift(st, r, amt, scratch), scratch
        raise Unsupported("shift %d" % st)

    def regshift(self, st, r, amt, dst):
        """shift r by register amt with ARM's rules (bottom byte; 32 or more empties it), without touching flags"""
        if st in (A.ARM_SFT_ROR_REG, A.ARM_SFT_ROR):
            return ["ror %s, %s, %s" % (dst, r, amt)]
        L = ["and w15, %s, #0xff" % amt]
        if st in (A.ARM_SFT_LSL_REG, A.ARM_SFT_LSR_REG):
            L += ["lsr w16, w15, #6", "neg w16, w16", "asr w16, w16, #31",       # all ones when amount >= 64
                  "mov %s, %s" % ("w26", r)]
            op = "lsl" if st == A.ARM_SFT_LSL_REG else "lsr"
            L += ["%s x26, x26, x15" % op, "bic %s, w26, w16" % dst]
            return L
        # asr: amounts of 64 or more become 63 (all sign bits)
        L += ["lsr w16, w15, #6", "neg w16, w16", "asr w16, w16, #31", "and w16, w16, #63", "orr w15, w15, w16",
              "and w15, w15, #63", "sxtw x26, %s" % r, "asr x26, x26, x15", "mov %s, w26" % dst]
        return L

    def operand2(self, lib, i, o, scratch="w17"):
        """(lines, text) for a flexible second operand: register (shifted) or immediate"""
        if o.type == A.ARM_OP_REG:
            return self.shifted(lib, i, o, scratch)
        if o.type == A.ARM_OP_IMM:
            return imm_to(scratch, o.imm), scratch
        raise Unsupported("operand type %d" % o.type)

    def nz_flags(self, res, carry=None):
        """set N and Z from res, C from carry ('keep', 'set', 'clear', or a w register holding 0/1), V kept"""
        L = ["mrs x22, nzcv", "cmp %s, #0" % res, "mrs x23, nzcv", "and x23, x23, #0xc0000000"]
        if carry in (None, "keep"):
            L += ["and x22, x22, #0x30000000"]
        elif carry == "set":
            L += ["and x22, x22, #0x10000000", "orr x22, x22, #0x20000000"]
        elif carry == "clear":
            L += ["and x22, x22, #0x10000000"]
        else:
            L += ["and x22, x22, #0x10000000", "bfi x22, %s, #29, #1" % carry.replace("w", "x")]
        return L + ["orr x22, x22, x23", "msr nzcv, x22"]

    def shifter_carry(self, lib, i, o):
        """(lines, carry) for a logical S instruction: where C comes from (the shifter, or kept)"""
        if o.type == A.ARM_OP_IMM:
            v = o.imm & 0xFFFFFFFF
            b = v & 0xFF
            rotated = v > 0xFF and v not in (b * 0x00010001, b * 0x01000100 >> 0, b * 0x01010101) \
                and not (v == ((v >> 8) & 0xFF) * 0x01000100) and not (v == (v & 0xFF) * 0x00010001)
            if rotated:
                return [], "set" if v >> 31 else "clear"
            return [], "keep"
        st, sv = o.shift.type, o.shift.value
        if st == A.ARM_SFT_INVALID or (st == A.ARM_SFT_LSL and sv == 0):
            return [], "keep"
        lines, r = self.rd(lib, i, o, "w17")
        if st == A.ARM_SFT_LSL:
            return lines + ["ubfx w24, %s, #%d, #1" % (r, 32 - sv)], "w24"
        if st in (A.ARM_SFT_LSR, A.ARM_SFT_ASR, A.ARM_SFT_ROR):
            return lines + ["ubfx w24, %s, #%d, #1" % (r, (sv - 1) & 31)], "w24"
        if st == A.ARM_SFT_RRX:
            return lines + ["and w24, %s, #1" % r], "w24"
        if st in (A.ARM_SFT_LSL_REG, A.ARM_SFT_LSR_REG, A.ARM_SFT_ASR_REG):
            # shift by a register: C is the last bit shifted out, or kept when the amount (low byte) is 0. The
            # amount is clamped to 40 and the shift done in 64 bits, so 32 and over come out right
            amt = REG[i.reg_name(sv)]
            L = lines + ["mrs x20, nzcv", "and w21, %s, #0xff" % amt, "mov w25, #40", "cmp w21, #40",
                         "csel w21, w21, w25, lo"]
            if st == A.ARM_SFT_LSL_REG:
                L += ["mov w25, %s" % r, "lsl x25, x25, x21", "ubfx x25, x25, #32, #1"]
            elif st == A.ARM_SFT_LSR_REG:
                L += ["mov w25, %s" % r, "lsl x25, x25, #1", "lsr x25, x25, x21", "and x25, x25, #1"]
            else:
                L += ["sxtw x25, %s" % r, "lsl x25, x25, #1", "asr x25, x25, x21", "and x25, x25, #1"]
            return L + ["cmp w21, #0", "ubfx w24, w20, #29, #1", "csel w24, w24, w25, eq", "msr nzcv, x20"], "w24"
        raise Unsupported("flag-setting rotate by register in a logical instruction")

    def addr(self, lib, i, mem, post_imm=None):
        """(lines, address register, writeback lines) for a memory operand"""
        L = []
        if mem.base == A.ARM_REG_PC:
            thumb = self.is_thumb(lib, i.address)
            pc = (i.address + 4) & ~3 if thumb else i.address + 8
            if mem.index:     # ldr rX, [pc, rY]: a table next to the code
                idx = REG[i.reg_name(mem.index)]
                op = "sub" if i.operands[-1].subtracted else "add"
                return imm_to("w16", lib.g(pc)) + ["%s w16, w16, %s" % (op, idx)], "w16", []
            return imm_to("w16", lib.g(pc + mem.disp)), "w16", []
        base = REG[i.reg_name(mem.base)]
        if post_imm is not None:   # post-indexed: access at base, then base += offset
            if isinstance(post_imm, str):
                # the new base is worked out before the access: "ldr r0, [r5], r0" moves r5 by r0's old value
                # (Unity's GfxDeviceGLES default states, Dec 25)
                return ["%s w24, %s, %s" % ("sub" if post_imm.startswith("-") else "add", base,
                                            post_imm.lstrip("-"))], base, ["mov %s, w24" % base]
            wb = ["add %s, %s, #%d" % (base, base, post_imm) if post_imm >= 0 else
                  "sub %s, %s, #%d" % (base, base, -post_imm)]
            return [], base, wb
        if mem.index:
            idx = REG[i.reg_name(mem.index)]
            st, sv = mem.lshift if hasattr(mem, "lshift") else 0, 0
            sh = ""
            sft = i.operands[-1].shift
            if sft.type in (A.ARM_SFT_LSL, A.ARM_SFT_LSR, A.ARM_SFT_ASR) and sft.value:
                sh = ", %s #%d" % ({A.ARM_SFT_LSL: "lsl", A.ARM_SFT_LSR: "lsr", A.ARM_SFT_ASR: "asr"}[sft.type],
                                   sft.value)
            elif sft.type not in (A.ARM_SFT_INVALID, A.ARM_SFT_LSL):
                raise Unsupported("memory index shift %d" % i.operands[-1].shift.type)
            op = "sub" if i.operands[-1].subtracted else "add"
            L.append("%s w16, %s, %s%s" % (op, base, idx, sh))
            r = "w16"
        elif mem.disp:
            d = mem.disp
            if i.operands[-1].subtracted:
                d = -abs(d)
            if -4095 <= d <= 4095:
                L.append("add w16, %s, #%d" % (base, d) if d >= 0 else "sub w16, %s, #%d" % (base, -d))
            else:
                L += imm_to("w16", d) + ["add w16, %s, w16" % base]
            r = "w16"
        else:
            r = base
        wb = ["mov %s, w16" % base] if i.writeback and r == "w16" else []
        return L, r, wb

    def tr(self, lib, i):
        """host lines for one guest instruction (without its label), or raises Unsupported"""
        m, ops = i.id, i.operands
        cc = CC.get(i.cc)
        nxt = lib.g(i.address + i.size)
        thumb = self.is_thumb(lib, i.address)
        L = []

        def dispatch(src):
            return (["mov w16, %s" % src] if src != "w16" else []) + ["b a32_dispatch"]

        # ---- branches ----
        if m == A.ARM_INS_B:
            t = self.target(i)
            far = self.is_far(lib, i, t)
            if cc and far:   # b.cond reaches only 1 MB of host code: skip over a plain b instead
                sk = self.fresh()
                return ["b.%s %s" % (INV[cc], sk), "b %s" % self.blbl(lib, t), sk + ":"]
            if cc:
                return ["b.%s %s" % (cc, self.blbl(lib, t))]
            return ["b %s" % self.blbl(lib, t)]
        if m in (A.ARM_INS_CBZ, A.ARM_INS_CBNZ):
            r = REG[i.reg_name(ops[0].reg)]
            t = self.target(i)
            if self.is_far(lib, i, t):
                sk = self.fresh()
                return ["%s %s, %s" % ("cbnz" if m == A.ARM_INS_CBZ else "cbz", r, sk), "b %s" % self.blbl(lib, t),
                        sk + ":"]
            return ["%s %s, %s" % ("cbz" if m == A.ARM_INS_CBZ else "cbnz", r, self.blbl(lib, t))]
        if m in (A.ARM_INS_BL, A.ARM_INS_BLX) and ops[0].type == A.ARM_OP_IMM:
            t = self.target(i)
            return self.cond(cc, imm_to("w14", nxt | (1 if thumb else 0)) + ["b %s" % self.blbl(lib, t & ~1)])
        if m == A.ARM_INS_BX and ops[0].reg == A.ARM_REG_PC:
            return self.cond(cc, ["b %s" % self.blbl(lib, (i.address + (4 if thumb else 8)) & ~3)])
        if m in (A.ARM_INS_BX, A.ARM_INS_BLX):
            r = REG.get(i.reg_name(ops[0].reg))
            if r is None:
                raise Unsupported("bx " + i.reg_name(ops[0].reg))
            body = ["mov w16, %s" % r]
            if m == A.ARM_INS_BLX:
                body += imm_to("w14", nxt | (1 if thumb else 0))
            return self.cond(cc, body + ["b a32_dispatch"])
        if m in (A.ARM_INS_TBB, A.ARM_INS_TBH):
            mem = ops[0].mem
            idx = REG[i.reg_name(mem.index)]
            base = lib.g(i.address + 4)
            n = self.switch_n.get((lib, i.address), 0)
            L = imm_to("w17", base)
            tb = "w17" if mem.base == A.ARM_REG_PC else REG[i.reg_name(mem.base)]   # tbb [r0, r1]: the table at r0
            if m == A.ARM_INS_TBB:
                L += ["add w16, %s, %s" % (tb, idx), "ldrb w16, [x28, w16, uxtw]"]
            else:
                L += ["add w16, %s, %s, lsl #1" % (tb, idx), "ldrh w16, [x28, w16, uxtw]"]
            L += ["add w16, w17, w16, lsl #1", "b a32_dispatch"]
            return self.cond(cc, L)
        if m == A.ARM_INS_IT:
            return []
        if m in (A.ARM_INS_NOP, A.ARM_INS_YIELD, A.ARM_INS_PLD, A.ARM_INS_PLDW, A.ARM_INS_PLI, A.ARM_INS_HINT):
            return []
        if m in (A.ARM_INS_DMB, A.ARM_INS_DSB):
            return ["dmb ish"]
        if m == A.ARM_INS_ISB:
            return ["isb"]
        if m in (A.ARM_INS_UDF, A.ARM_INS_TRAP, A.ARM_INS_BKPT):
            return self.cond(cc, imm_to("w16", lib.g(i.address)) + ["b a32_trap"])
        # a raw system call (svc #0, number in r7): a32_svc (a32sys_hand.c) does it, then the dispatcher goes on after it.
        # Mono's __clear_cache flushes the code it made this way
        if m == A.ARM_INS_SVC:
            return self.cond(cc, imm_to("w16", lib.g(i.address + i.size) | (1 if thumb else 0)) + ["b a32_svc_entry"])

        # ---- loads and stores ----
        if m in (A.ARM_INS_LDR, A.ARM_INS_LDRB, A.ARM_INS_LDRH, A.ARM_INS_LDRSB, A.ARM_INS_LDRSH,
                 A.ARM_INS_STR, A.ARM_INS_STRB, A.ARM_INS_STRH, A.ARM_INS_LDRT, A.ARM_INS_STRT,
                 A.ARM_INS_LDRBT, A.ARM_INS_STRBT, A.ARM_INS_LDRHT, A.ARM_INS_STRHT):
            post = None
            memop = ops[1]
            # capstone says post_index False for ARM-mode ldrh/strh/ldrsb/ldrsh "[r2], #2" but gives the offset as a
            # third operand with writeback set: that is post-indexing too (Unity's mesh index loop never ended, Dec 25)
            if (getattr(i, "post_index", False) or i.writeback) and len(ops) > 2:
                po = ops[2]
                if po.type == A.ARM_OP_IMM:
                    post = -abs(po.imm) if po.subtracted else po.imm    # ARM mode: "#-4" is 4 with subtracted set
                else:
                    pl, pt = self.shifted(lib, i, po, "w25")
                    if pl:
                        raise Unsupported("post-index shifted register")
                    post = ("-" if po.subtracted else "") + pt
            elif getattr(i, "post_index", False):
                post = 0
            al, ar, wb = self.addr(lib, i, memop.mem, post)
            host = {A.ARM_INS_LDR: "ldr", A.ARM_INS_LDRB: "ldrb", A.ARM_INS_LDRH: "ldrh", A.ARM_INS_LDRSB: "ldrsb",
                    A.ARM_INS_LDRSH: "ldrsh", A.ARM_INS_STR: "str", A.ARM_INS_STRB: "strb", A.ARM_INS_STRH: "strh",
                    A.ARM_INS_LDRT: "ldr", A.ARM_INS_STRT: "str", A.ARM_INS_LDRBT: "ldrb", A.ARM_INS_STRBT: "strb",
                    A.ARM_INS_LDRHT: "ldrh", A.ARM_INS_STRHT: "strh"}[m]
            if host.startswith("ldr"):
                if ops[0].reg == A.ARM_REG_PC:
                    body = al + ["ldr w16, [x28, %s, uxtw]" % ar] + [x.replace("w16", "w15") for x in wb]
                    if wb and ar == "w16":
                        body = al + ["mov w15, w16", "ldr w16, [x28, w15, uxtw]"] + \
                            ["mov %s, w15" % x.split()[1].rstrip(",") for x in wb]
                    return self.cond(cc, body + ["b a32_dispatch"])
                rt = self.wr(i, ops[0])
                body = al + ["%s %s, [x28, %s, uxtw]" % (host, rt, ar)] + wb
            else:
                sl, rt = self.rd(lib, i, ops[0], "w15")
                body = al + sl + ["%s %s, [x28, %s, uxtw]" % (host, rt, ar)] + wb
            return self.cond(cc, body)
        if m in (A.ARM_INS_LDRD, A.ARM_INS_STRD):
            post = None
            if (getattr(i, "post_index", False) or i.writeback) and len(ops) > 3:   # capstone: as for ldrh above
                if ops[3].type != A.ARM_OP_IMM:
                    raise Unsupported("ldrd/strd post-index register")
                post = -abs(ops[3].imm) if ops[3].subtracted else ops[3].imm
            al, ar, wb = self.addr(lib, i, ops[2].mem, post)
            r1, r2 = self.wr(i, ops[0]), self.wr(i, ops[1])
            op = "ldp" if m == A.ARM_INS_LDRD else "stp"
            return self.cond(cc, al + ["add x17, x28, %s, uxtw" % ar, "%s %s, %s, [x17]" % (op, r1, r2)] + wb)
        if m in (A.ARM_INS_LDREX, A.ARM_INS_LDREXB, A.ARM_INS_LDREXH, A.ARM_INS_STREX, A.ARM_INS_STREXB,
                 A.ARM_INS_STREXH, A.ARM_INS_LDREXD, A.ARM_INS_STREXD):
            memop = ops[-1].mem
            base = REG[i.reg_name(memop.base)]
            L = ["add x17, x28, %s, uxtw" % base] if not memop.disp else \
                ["add w16, %s, #%d" % (base, memop.disp), "add x17, x28, w16, uxtw"]
            sfx = {A.ARM_INS_LDREXB: "b", A.ARM_INS_STREXB: "b", A.ARM_INS_LDREXH: "h", A.ARM_INS_STREXH: "h"}.get(m, "")
            if m in (A.ARM_INS_LDREX, A.ARM_INS_LDREXB, A.ARM_INS_LDREXH):
                L.append("ldxr%s %s, [x17]" % (sfx, self.wr(i, ops[0])))
            elif m == A.ARM_INS_LDREXD:
                L.append("ldxp %s, %s, [x17]" % (self.wr(i, ops[0]), self.wr(i, ops[1])))
            elif m == A.ARM_INS_STREXD:
                L.append("stxp w15, %s, %s, [x17]" % (self.wr(i, ops[1]), self.wr(i, ops[2])))
                L.append("mov %s, w15" % self.wr(i, ops[0]))
            else:
                L.append("stxr%s w15, %s, [x17]" % (sfx, self.wr(i, ops[1])))
                L.append("mov %s, w15" % self.wr(i, ops[0]))
            return self.cond(cc, L)
        if m == A.ARM_INS_CLREX:
            return ["clrex"]
        if m in (A.ARM_INS_PUSH, A.ARM_INS_POP, A.ARM_INS_LDM, A.ARM_INS_STM, A.ARM_INS_LDMDB, A.ARM_INS_STMDB,
                 A.ARM_INS_LDMIB, A.ARM_INS_STMIB, A.ARM_INS_LDMDA, A.ARM_INS_STMDA):
            return self.cond(cc, self.multi(lib, i))

        # ---- floating point and vectors ----
        if i.mnemonic.startswith("v"):
            return self.cond(cc, self.fp(lib, i))
        # ---- data processing ----
        return self.cond(cc, self.alu(lib, i))

    def cond(self, cc, body):
        if not cc or not body:
            return body
        skip = self.fresh()
        return ["b.%s %s" % (INV[cc], skip)] + body + [skip + ":"]

    def multi(self, lib, i):
        m, ops = i.id, i.operands
        if m in (A.ARM_INS_PUSH, A.ARM_INS_POP):
            base, regs, wb = "w13", [o.reg for o in ops], True
            kind = "db" if m == A.ARM_INS_PUSH else "ia"
            load = m == A.ARM_INS_POP
        else:
            base = REG[i.reg_name(ops[0].reg)]
            regs, wb = [o.reg for o in ops[1:]], i.writeback
            kind = {A.ARM_INS_LDM: "ia", A.ARM_INS_STM: "ia", A.ARM_INS_LDMDB: "db", A.ARM_INS_STMDB: "db",
                    A.ARM_INS_LDMIB: "ib", A.ARM_INS_STMIB: "ib", A.ARM_INS_LDMDA: "da", A.ARM_INS_STMDA: "da"}[m]
            load = m in (A.ARM_INS_LDM, A.ARM_INS_LDMDB, A.ARM_INS_LDMIB, A.ARM_INS_LDMDA)
        n = len(regs)
        start = {"ia": 0, "ib": 4, "db": -4 * n, "da": -4 * n + 4}[kind]
        L = []
        if start >= 0:
            L.append("add w15, %s, #%d" % (base, start))
        else:
            L.append("sub w15, %s, #%d" % (base, -start))
        L.append("add x17, x28, w15, uxtw")
        names = []
        for r in regs:
            if r == A.ARM_REG_PC:
                if not load:   # a store of pc stores the guest's pc (this instruction + 8, or + 4 in Thumb)
                    L[:0] = imm_to("w16", lib.g(i.address + (4 if self.is_thumb(lib, i.address) else 8)))
                names.append("w16")
            else:
                names.append(REG[i.reg_name(r)])
        k = 0
        while k < n:
            if k + 1 < n and names[k] != names[k + 1]:
                L.append("%s %s, %s, [x17, #%d]" % ("ldp" if load else "stp", names[k], names[k + 1], 4 * k))
                k += 2
            else:
                L.append("%s %s, [x17, #%d]" % ("ldr" if load else "str", names[k], 4 * k))
                k += 1
        if wb and not (load and base in names):
            if kind in ("ia", "ib"):
                L.append("add %s, %s, #%d" % (base, base, 4 * n))
            else:
                L.append("sub %s, %s, #%d" % (base, base, 4 * n))
        if "w16" in names:
            L.append("b a32_dispatch")
        return L

    def alu(self, lib, i):
        m, ops = i.id, i.operands
        # ARM's "#imm8, #rot" (a constant rotated right, as capstone gives it when the rotation can't be folded:
        # "add ip, pc, #16, #12" in Unity's PLT): one constant
        if len(ops) >= 2 and ops[-1].type == A.ARM_OP_IMM and ops[-2].type == A.ARM_OP_IMM and m in ROT_IMM_OPS:
            v, r = ops[-2].imm & 0xFFFFFFFF, ops[-1].imm & 31
            ops = list(ops[:-2]) + [_Imm(((v >> r) | (v << (32 - r))) & 0xFFFFFFFF if r else v)]
        S = i.update_flags and not (self.dead_flags and m not in (A.ARM_INS_CMP, A.ARM_INS_CMN, A.ARM_INS_TST,
                                                                  A.ARM_INS_TEQ))
        L = []
        name = i.mnemonic.split(".")[0]

        def dst():
            return self.wr(i, ops[0])

        def finish(res_lines, d):
            """d may be 'pc': the result is a branch target"""
            if d == "pc":
                return [x.replace("{D}", "w16") for x in res_lines] + ["b a32_dispatch"]
            return [x.replace("{D}", d) for x in res_lines]

        # moves (ARM-mode lsl/lsr/asr/ror rd, rm, #n come as two operands with the shift on rm: a shifted mov)
        if m in (A.ARM_INS_LSL, A.ARM_INS_LSR, A.ARM_INS_ASR, A.ARM_INS_ROR, A.ARM_INS_RRX) and len(ops) == 2 and \
                ops[1].type == A.ARM_OP_REG and ops[1].shift.type != A.ARM_SFT_INVALID:
            m = A.ARM_INS_MOV
        if m == A.ARM_INS_MOVS:     # Thumb movs rd, rm (encoded as lsls rd, rm, #0): capstone's own id
            m = A.ARM_INS_MOV
        if m in (A.ARM_INS_MOV, A.ARM_INS_MVN) and len(ops) == 2:
            d = dst()
            l2, src = self.operand2(lib, i, ops[1])
            op = "mov" if m == A.ARM_INS_MOV else "mvn"
            body = l2 + (["%s {D}, %s" % (op, src)] if op == "mvn" or src != "{D}" else [])
            if op == "mov" and "," in src:   # shifted register: mov rd, rm, lsl #n is an lsl
                body = l2 + ["orr {D}, wzr, %s" % src]
            if S:
                cl, carry = self.shifter_carry(lib, i, ops[1])
                return cl + finish(body, d) + self.nz_flags(d if d != "pc" else "w16", carry)
            return finish(body, d)
        if m == A.ARM_INS_MOVW:
            return finish(imm_to("{D}", ops[1].imm & 0xFFFF), dst())
        if m == A.ARM_INS_MOVT:
            return finish(["movk {D}, #%d, lsl #16" % (ops[1].imm & 0xFFFF)], dst())
        if m == A.ARM_INS_ADR:
            thumb = self.is_thumb(lib, i.address)
            pc = (i.address + 4) & ~3 if thumb else i.address + 8
            return finish(imm_to("{D}", lib.g(pc + ops[1].imm)), dst())
        # shifts written as instructions (lsl r0, r1, #2 / lsls r0, r1, r2)
        if m in (A.ARM_INS_LSL, A.ARM_INS_LSR, A.ARM_INS_ASR, A.ARM_INS_ROR) and len(ops) == 2:
            ops = [ops[0], ops[0], ops[1]]      # lsls r3, r0 (Thumb): r3 = r3 shifted by r0
        if m in (A.ARM_INS_LSL, A.ARM_INS_LSR, A.ARM_INS_ASR, A.ARM_INS_ROR, A.ARM_INS_RRX):
            d = dst()
            src_o = ops[1] if len(ops) >= 2 else ops[0]
            sl, src = self.rd(lib, i, src_o, "w17")
            if m == A.ARM_INS_RRX:
                body = sl + ["cset w15, hs", "extr {D}, w15, %s, #1" % src]
                carry_l, carry = ["and w24, %s, #1" % src], "w24"
            elif len(ops) == 3 and ops[2].type == A.ARM_OP_IMM:
                sv = ops[2].imm
                nm = {A.ARM_INS_LSL: "lsl", A.ARM_INS_LSR: "lsr", A.ARM_INS_ASR: "asr", A.ARM_INS_ROR: "ror"}[m]
                if sv == 0 and m == A.ARM_INS_LSL:
                    body, carry_l, carry = sl + ["mov {D}, %s" % src], [], "keep"
                elif sv == 32:
                    body = sl + (["mov {D}, wzr"] if m in (A.ARM_INS_LSR, A.ARM_INS_LSL) else ["asr {D}, %s, #31" % src])
                    carry_l, carry = ["ubfx w24, %s, #31, #1" % src], "w24"
                else:
                    body = sl + ["%s {D}, %s, #%d" % (nm, src, sv)]
                    bit = 32 - sv if m == A.ARM_INS_LSL else sv - 1
                    carry_l, carry = ["ubfx w24, %s, #%d, #1" % (src, bit)], "w24"
            else:
                amt = REG[i.reg_name(ops[2].reg)]
                st = {A.ARM_INS_LSL: A.ARM_SFT_LSL_REG, A.ARM_INS_LSR: A.ARM_SFT_LSR_REG,
                      A.ARM_INS_ASR: A.ARM_SFT_ASR_REG, A.ARM_INS_ROR: A.ARM_SFT_ROR_REG}[m]
                body = sl + ["mov w25, %s" % src, "mov w21, %s" % amt] + self.regshift(st, "w25", "w21", "{D}")
                if S:
                    return self.regshift_flags(m, sl, src, amt, d)
                carry_l, carry = [], "keep"
            if S:
                return carry_l + finish(body, d) + self.nz_flags(d if d != "pc" else "w16", carry)
            return finish(body, d)
        # three-operand arithmetic and logic (two-operand forms: rd is also the first source)
        ar = {A.ARM_INS_ADD: "add", A.ARM_INS_SUB: "sub", A.ARM_INS_ADC: "adc", A.ARM_INS_SBC: "sbc",
              A.ARM_INS_RSB: "rsb", A.ARM_INS_RSC: "rsc", A.ARM_INS_AND: "and", A.ARM_INS_ORR: "orr",
              A.ARM_INS_EOR: "eor", A.ARM_INS_BIC: "bic", A.ARM_INS_ORN: "orn"}
        if m in ar:
            op = ar[m]
            if len(ops) == 2:
                ops = [ops[0], ops[0], ops[1]]
            d = self.wr(i, ops[0])
            l1, a = self.rd(lib, i, ops[1], "w15")
            # Thumb's addw/subw rd, pc, #imm (adr.w, as capstone gives it) start from the pc rounded down to 4, unlike
            # add rd, pc (register), which takes it as it is. Unity's format-table constructor read its constants 2
            # bytes off without this (Flappy Bird's division by zero, Dec 25)
            if ops[1].type == A.ARM_OP_REG and ops[1].reg == A.ARM_REG_PC and ops[2].type == A.ARM_OP_IMM and \
                    m in (A.ARM_INS_ADD, A.ARM_INS_SUB) and self.is_thumb(lib, i.address):
                l1, a = imm_to("w15", lib.g((i.address + 4) & ~3)), "w15"
            l2, b = self.operand2(lib, i, ops[2], "w17")
            logical = op in ("and", "orr", "eor", "bic", "orn")
            if op in ("rsb", "rsc"):
                if "," in b:   # shifted register: put it in a scratch first
                    l2 += ["orr w17, wzr, %s" % b]
                    b = "w17"
                hop = "sub" if op == "rsb" else "sbc"
                body = l1 + l2 + ["%s%s {D}, %s, %s" % (hop, "s" if S else "", b, a)]
                return finish(body, d)
            if op in ("adc", "sbc") and "," in b:
                l2 += ["orr w17, wzr, %s" % b]
                b = "w17"
            if op in ("add", "sub") and b.startswith("w17") and len(ops[2:]) and ops[2].type == A.ARM_OP_IMM:
                v = ops[2].imm & 0xFFFFFFFF
                if v < 4096:
                    l2, b = [], "#%d" % v
                elif (-v) & 0xFFFFFFFF < 4096:
                    op = "sub" if op == "add" else "add"
                    l2, b = [], "#%d" % ((-v) & 0xFFFFFFFF)
            if logical and S:
                cl, carry = self.shifter_carry(lib, i, ops[2])
                hop = op
                body = l1 + l2 + ["%s {D}, %s, %s" % (hop, a, b)]
                return cl + finish(body, d) + self.nz_flags(d if d != "pc" else "w16", carry)
            if logical and "ror" in b and op not in ("and", "orr", "eor", "bic", "orn"):
                pass
            body = l1 + l2 + ["%s%s {D}, %s, %s" % (op, "s" if S else "", a, b)]
            return finish(body, d)
        if m in (A.ARM_INS_CMP, A.ARM_INS_CMN, A.ARM_INS_TST, A.ARM_INS_TEQ):
            l1, a = self.rd(lib, i, ops[0], "w15")
            l2, b = self.operand2(lib, i, ops[1], "w17")
            if m in (A.ARM_INS_CMP, A.ARM_INS_CMN):
                if ops[1].type == A.ARM_OP_IMM:
                    v = ops[1].imm & 0xFFFFFFFF
                    if v < 4096:
                        l2, b = [], "#%d" % v
                return l1 + l2 + ["%s %s, %s" % ("cmp" if m == A.ARM_INS_CMP else "cmn", a, b)]
            cl, carry = self.shifter_carry(lib, i, ops[1])
            op = "and" if m == A.ARM_INS_TST else "eor"
            return cl + l1 + l2 + ["%s w25, %s, %s" % (op, a, b)] + self.nz_flags("w25", carry)
        # multiplies
        if m in (A.ARM_INS_MUL, A.ARM_INS_MLA, A.ARM_INS_MLS):
            d = dst()
            if len(ops) == 2:
                ops = [ops[0], ops[0], ops[1]]
            a, b = REG[i.reg_name(ops[1].reg)], REG[i.reg_name(ops[2].reg)]
            if m == A.ARM_INS_MUL:
                body = ["mul {D}, %s, %s" % (a, b)]
            else:
                c = REG[i.reg_name(ops[3].reg)]
                body = ["%s {D}, %s, %s, %s" % ("madd" if m == A.ARM_INS_MLA else "msub", a, b, c)]
            return finish(body, d) + (self.nz_flags(d) if S else [])
        # halfword and most-significant-word multiplies (DSP): the Q flag they may set is not kept
        hm = {A.ARM_INS_SMULBB: "bb", A.ARM_INS_SMULBT: "bt", A.ARM_INS_SMULTB: "tb", A.ARM_INS_SMULTT: "tt",
              A.ARM_INS_SMLABB: "bb", A.ARM_INS_SMLABT: "bt", A.ARM_INS_SMLATB: "tb", A.ARM_INS_SMLATT: "tt"}
        if m in hm:
            d = dst()
            a, b = REG[i.reg_name(ops[1].reg)], REG[i.reg_name(ops[2].reg)]
            xa, xb = hm[m]
            body = ["%s w15, %s" % ("sxth" if xa == "b" else "asr", a) + ("" if xa == "b" else ", #16"),
                    "%s w17, %s" % ("sxth" if xb == "b" else "asr", b) + ("" if xb == "b" else ", #16")]
            if len(ops) == 4:
                body.append("madd {D}, w15, w17, %s" % REG[i.reg_name(ops[3].reg)])
            else:
                body.append("mul {D}, w15, w17")
            return finish(body, d)
        wm = {A.ARM_INS_SMULWB: "b", A.ARM_INS_SMULWT: "t", A.ARM_INS_SMLAWB: "b", A.ARM_INS_SMLAWT: "t"}
        if m in wm:
            d = dst()
            a, b = REG[i.reg_name(ops[1].reg)], REG[i.reg_name(ops[2].reg)]
            body = ["sxth w17, %s" % b if wm[m] == "b" else "asr w17, %s, #16" % b,
                    "smull x15, %s, w17" % a, "asr x15, x15, #16"]
            if len(ops) == 4:
                body.append("add w15, w15, %s" % REG[i.reg_name(ops[3].reg)])
            return finish(body + ["mov {D}, w15"], d)
        smm = {A.ARM_INS_SMMUL: A.ARM_INS_SMMUL, A.ARM_INS_SMMULR: A.ARM_INS_SMMUL, A.ARM_INS_SMMLA: A.ARM_INS_SMMLA,
               A.ARM_INS_SMMLAR: A.ARM_INS_SMMLA, A.ARM_INS_SMMLS: A.ARM_INS_SMMLS, A.ARM_INS_SMMLSR: A.ARM_INS_SMMLS}
        if m in smm:
            rnd = m in (A.ARM_INS_SMMULR, A.ARM_INS_SMMLAR, A.ARM_INS_SMMLSR)
            m = smm[m]
            d = dst()
            a, b = REG[i.reg_name(ops[1].reg)], REG[i.reg_name(ops[2].reg)]
            body = ["smull x15, %s, %s" % (a, b)]
            if m != A.ARM_INS_SMMUL:     # ra in the top word, plus (smmla) or minus (smmls) the product
                body += ["mov w17, %s" % REG[i.reg_name(ops[3].reg)], "lsl x17, x17, #32",
                         "%s x15, x17, x15" % ("add" if m == A.ARM_INS_SMMLA else "sub")]
            if rnd:
                body += ["mov x17, #0x80000000", "add x15, x15, x17"]
            return finish(body + ["lsr x15, x15, #32", "mov {D}, w15"], d)
        if m in (A.ARM_INS_PKHBT, A.ARM_INS_PKHTB):
            d = dst()
            a, b = REG[i.reg_name(ops[1].reg)], REG[i.reg_name(ops[2].reg)]
            sh = ops[2].shift.value if ops[2].shift.type != A.ARM_SFT_INVALID else 0
            if m == A.ARM_INS_PKHBT:   # bottom of a, top of (b lsl sh)
                return finish(["lsl w17, %s, #%d" % (b, sh), "bfxil w17, %s, #0, #16" % a, "mov {D}, w17"], d)
            sh = sh or 32                # top of a, bottom of (b asr sh)
            return finish(["asr w17, %s, #%d" % (b, min(sh, 31)), "and w15, %s, #0xffff0000" % a,
                           "bfxil w15, w17, #0, #16", "mov {D}, w15"], d)
        if m in (A.ARM_INS_UXTB16, A.ARM_INS_UXTAB16):
            d = dst()
            src_o = ops[-1]
            r = REG[i.reg_name(src_o.reg)]
            rot = src_o.shift.value if src_o.shift.type == A.ARM_SFT_ROR else 0
            body = (["ror w17, %s, #%d" % (r, rot)] if rot else ["mov w17, %s" % r]) + \
                ["and w17, w17, #0x00ff00ff"]
            if m == A.ARM_INS_UXTAB16:   # add the halves separately
                n = REG[i.reg_name(ops[1].reg)]
                body += ["add w15, %s, w17" % n, "and w15, w15, #0xffff",
                         "and w16, %s, #0xffff0000" % n, "and w24, w17, #0xffff0000", "add w16, w16, w24",
                         "orr w15, w15, w16"]
                return finish(body + ["mov {D}, w15"], d)
            return finish(body + ["mov {D}, w17"], d)
        if m in (A.ARM_INS_UMULL, A.ARM_INS_SMULL, A.ARM_INS_UMLAL, A.ARM_INS_SMLAL):
            lo, hi = self.wr(i, ops[0]), self.wr(i, ops[1])
            a, b = REG[i.reg_name(ops[2].reg)], REG[i.reg_name(ops[3].reg)]
            sg = "s" if m in (A.ARM_INS_SMULL, A.ARM_INS_SMLAL) else "u"
            L = ["%smull x15, %s, %s" % (sg, a, b)]
            if m in (A.ARM_INS_UMLAL, A.ARM_INS_SMLAL):
                L += ["mov w17, %s" % lo, "bfi x17, %s, #32, #32" % hi.replace("w", "x"), "add x15, x15, x17"]
            L += ["mov %s, w15" % lo, "lsr x15, x15, #32", "mov %s, w15" % hi]
            if S:
                L += ["cmp x15, #0"]   # rare; N and Z of the 64-bit result
                raise Unsupported("flag-setting long multiply")
            return L
        if m == A.ARM_INS_UMAAL:
            lo, hi = self.wr(i, ops[0]), self.wr(i, ops[1])
            a, b = REG[i.reg_name(ops[2].reg)], REG[i.reg_name(ops[3].reg)]
            return ["umull x15, %s, %s" % (a, b), "add x15, x15, %s, uxtw" % lo, "add x15, x15, %s, uxtw" % hi,
                    "mov %s, w15" % lo, "lsr x15, x15, #32", "mov %s, w15" % hi]
        if m in (A.ARM_INS_SDIV, A.ARM_INS_UDIV):
            d = dst()
            if len(ops) == 2:
                ops = [ops[0], ops[0], ops[1]]
            a, b = REG[i.reg_name(ops[1].reg)], REG[i.reg_name(ops[2].reg)]
            return finish(["%s {D}, %s, %s" % ("sdiv" if m == A.ARM_INS_SDIV else "udiv", a, b)], d)
        # the flags as a register (MRS/MSR with APSR or CPSR): the guest's N, Z, C, V are the host's, in the same bits
        if m == A.ARM_INS_MRS and ops and ops[0].type == A.ARM_OP_REG and "psr" in i.op_str.lower():
            return finish(["mrs x15, nzcv", "mov {D}, w15"], dst())
        if m == A.ARM_INS_MSR and "psr" in i.op_str.lower() and ops and ops[-1].type == A.ARM_OP_REG:
            fld = i.op_str.split(",")[0].strip().lower()
            if "nzcv" not in fld and not fld.endswith("_f") and "_fs" not in fld and "_fc" not in fld and fld not in ("apsr", "cpsr"):
                return []                                     # GE bits or the control field only: nothing to keep here
            return ["and w15, %s, #0xf0000000" % REG[i.reg_name(ops[-1].reg)], "msr nzcv, x15"]
        # saturation to a bit count (USAT, SSAT): compares on scratch registers, the guest's flags kept around them
        if m in (A.ARM_INS_USAT, A.ARM_INS_SSAT):
            d = dst()
            n, src = ops[1].imm, ops[2]
            r = REG[i.reg_name(src.reg)]
            k = src.shift.value if src.shift.type in (A.ARM_SFT_LSL, A.ARM_SFT_ASR) else 0
            L = [("lsl w15, %s, #%d" if src.shift.type == A.ARM_SFT_LSL else "asr w15, %s, #%d") % (r, k) if k else "mov w15, %s" % r,
                 "mrs x22, nzcv"]
            if m == A.ARM_INS_USAT:
                L += ["cmp w15, #0", "csel w15, wzr, w15, lt"]
                hi = (1 << n) - 1
                L += ["mov w21, #%d" % hi, "cmp w15, w21", "csel {D}, w21, w15, gt"] if n < 31 else \
                     (["mov {D}, w15"] if n == 31 else ["mov {D}, w15"])
            else:
                if n >= 32:
                    L += ["mov {D}, w15"]
                else:
                    hi, lo = (1 << (n - 1)) - 1, -(1 << (n - 1))
                    L += ["mov w21, #%d" % hi, "cmp w15, w21", "csel w15, w21, w15, gt",
                          "mov w21, #%d" % lo, "cmp w15, w21", "csel {D}, w21, w15, lt"]
            return finish(L + ["msr nzcv, x22"], d)
        # bit fields and byte work
        one = {A.ARM_INS_CLZ: "clz", A.ARM_INS_REV: "rev", A.ARM_INS_REV16: "rev16", A.ARM_INS_RBIT: "rbit"}
        if m in one:
            return finish(["%s {D}, %s" % (one[m], REG[i.reg_name(ops[1].reg)])], dst())
        if m == A.ARM_INS_REVSH:
            return finish(["rev16 w15, %s" % REG[i.reg_name(ops[1].reg)], "sxth {D}, w15"], dst())
        ext = {A.ARM_INS_UXTB: "uxtb", A.ARM_INS_UXTH: "uxth", A.ARM_INS_SXTB: "sxtb", A.ARM_INS_SXTH: "sxth"}
        if m in ext:
            r = REG[i.reg_name(ops[1].reg)]
            rot = ops[1].shift.value if ops[1].shift.type == A.ARM_SFT_ROR else 0
            pre = ["ror w15, %s, #%d" % (r, rot)] if rot else []
            return finish(pre + ["%s {D}, %s" % (ext[m], "w15" if rot else r)], dst())
        exta = {A.ARM_INS_UXTAB: "uxtb", A.ARM_INS_UXTAH: "uxth", A.ARM_INS_SXTAB: "sxtb", A.ARM_INS_SXTAH: "sxth"}
        if m in exta:
            a, r = REG[i.reg_name(ops[1].reg)], REG[i.reg_name(ops[2].reg)]
            rot = ops[2].shift.value if ops[2].shift.type == A.ARM_SFT_ROR else 0
            pre = ["ror w15, %s, #%d" % (r, rot)] if rot else []
            return finish(pre + ["add {D}, %s, %s, %s" % (a, "w15" if rot else r, exta[m])], dst())
        if m in (A.ARM_INS_UBFX, A.ARM_INS_SBFX):
            r = REG[i.reg_name(ops[1].reg)]
            return finish(["%s {D}, %s, #%d, #%d" % ("ubfx" if m == A.ARM_INS_UBFX else "sbfx", r, ops[2].imm,
                                                    ops[3].imm)], dst())
        if m == A.ARM_INS_BFI:
            r = REG[i.reg_name(ops[1].reg)]
            return finish(["bfi {D}, %s, #%d, #%d" % (r, ops[2].imm, ops[3].imm)], dst())
        if m == A.ARM_INS_BFC:
            return finish(["bfi {D}, wzr, #%d, #%d" % (ops[1].imm, ops[2].imm)], dst())
        if m == A.ARM_INS_MRC:
            # mrc p15, 0, rX, c13, c0, 3: the thread pointer (Android's TLS block)
            if i.op_str.replace(" ", "").startswith("p15,#0,") and "c13,c0,#3" in i.op_str.replace(" ", ""):
                rt = REG[i.reg_name(ops[2].reg)]
                return ["ldr %s, [x27, #16]" % rt]
            raise Unsupported("mrc " + i.op_str)
        raise Unsupported(i.mnemonic + " " + i.op_str)

    def regshift_flags(self, m, sl, src, amt, d):
        """lsls/lsrs/asrs/rors by a register, with the carry ARM gives (unchanged when the amount is 0)"""
        L = sl + ["mov w25, %s" % src, "and w21, %s, #0xff" % amt, "mrs x22, nzcv"]
        st = {A.ARM_INS_LSL: A.ARM_SFT_LSL_REG, A.ARM_INS_LSR: A.ARM_SFT_LSR_REG, A.ARM_INS_ASR: A.ARM_SFT_ASR_REG,
              A.ARM_INS_ROR: A.ARM_SFT_ROR_REG}[m]
        res = "w20"
        L += self.regshift(st, "w25", "w21", res)
        # carry into w24
        if m == A.ARM_INS_LSL:
            L += ["cmp w21, #63", "mov w15, #63", "csel w15, w21, w15, ls", "mov w26, w25", "lsl x26, x26, x15",
                  "ubfx x24, x26, #32, #1"]
        elif m == A.ARM_INS_LSR:
            L += ["cmp w21, #63", "mov w15, #63", "csel w15, w21, w15, ls", "mov w26, w25", "lsl x26, x26, #1",
                  "lsr x26, x26, x15", "and w24, w26, #1"]
        elif m == A.ARM_INS_ASR:
            L += ["cmp w21, #63", "mov w15, #63", "csel w15, w21, w15, ls", "sxtw x26, w25", "lsl x26, x26, #1",
                  "asr x26, x26, x15", "and w24, w26, #1"]
        else:
            L += ["lsr w24, %s, #31" % res]
        L += ["ubfx x15, x22, #29, #1", "cmp w21, #0", "csel w24, w15, w24, eq"]   # amount 0: carry unchanged
        L += ["cmp %s, #0" % res, "mrs x23, nzcv", "and x23, x23, #0xc0000000", "and x22, x22, #0x10000000",
              "bfi x22, x24, #29, #1", "orr x22, x22, x23", "msr nzcv, x22"]
        if d == "pc":
            return L + ["mov w16, %s" % res, "b a32_dispatch"]
        return L + ["mov %s, %s" % (d, res)]

    # ---------- whole output ----------
    def run(self, out_path):
        """writes the assembly to out_path as it goes (a big engine has millions of instructions), the guest images
        to out_path's folder as .bin files; gives the number of instructions not translated"""
        self.switch_n = {}
        self.switch_tbl = {}   # tbb/tbh whose table is not right after them: its address
        imgs = {}
        for lib in self.libs:
            imgs[lib] = self.image(lib)
        for lib in self.libs:
            self.explore(lib, self.entries(lib, imgs[lib]))
            self.explore_exidx(lib)
        outdir = os.path.dirname(os.path.abspath(out_path))
        stem = os.path.splitext(os.path.basename(out_path))[0]
        f = open(out_path, "w", buffering=1 << 20)
        tf_path = out_path + ".table.tmp"
        tf = open(tf_path, "w", buffering=1 << 20)
        w = f.write
        w("\n".join(["// a32: recompiled from 32-bit ARM by ci/natives/a32/a32.py. Do not edit.",
                     "#ifdef __APPLE__", "#define SYM(x) _##x", "#define RODATA .section __TEXT,__const",
                     "#define RODATA_PTR .section __DATA,__const",
                     "#else", "#define SYM(x) x", "#define RODATA .section .rodata",
                     "#define RODATA_PTR .section .data.rel.ro,\"aw\"", "#endif",
                     ".text", ".p2align 2", ".globl SYM(a32_code_base)", "SYM(a32_code_base):"]) + "\n")
        bad = 0
        n_table = 0
        for lib in self.libs:
            mk = self.marks.get(lib) or bytearray()
            import re
            self._dc = {}
            for mo in re.finditer(b"[\x01\x02]", mk):
                off = mo.start()
                va = lib.lo + off
                thumb = mk[off] == 1
                i = self.dcached(lib, mk, va)
                self._dc.pop(va, None)
                lb = self.lbl(lib, va)
                if self.comments:
                    w("%s:   // %s %s\n" % (lb, i.mnemonic, i.op_str))
                else:
                    w(lb + ":\n")
                self.dead_flags = i.update_flags and self.flags_dead_after(lib, mk, i)
                tf.write(".word %d, %s - SYM(a32_code_base)\n" % (lib.g(va), lb))
                n_table += 1
                if (lib.name, va - lib.lo) in PROBES:   # bench only: log the guest's registers each time it gets here
                    for x in imm_to("w17", lib.g(va) | (1 if thumb else 0)) + ["bl a32_probe_entry"]:
                        w("    " + x + "\n")
                try:
                    lines = self.tr(lib, i)
                except (Unsupported, KeyError, IndexError, TypeError, AttributeError, ValueError) as ex:
                    bad += 1
                    self.report.append("%s: %#x %s %s: %s" % (lib.name, va, i.mnemonic, i.op_str, ex))
                    lines = imm_to("w16", lib.g(va)) + ["b a32_untranslated"]
                for x in lines:
                    w(x + "\n" if x.endswith(":") else "    " + x + "\n")
                nx = va + i.size
                if not (lib.lo <= nx < lib.hi and mk[nx - lib.lo] in (1, 2)):
                    for x in imm_to("w16", lib.g(nx)):
                        w("    " + x + "\n")
                    w("    b a32_dispatch\n")
            self.it_pending.clear()
        for lib, t in sorted(self.missing, key=lambda x: (x[0].lidx, x[1])):
            w("Lm%d_%x:\n" % (lib.lidx, t))
            for x in imm_to("w16", lib.g(t) & 0xFFFFFFFF):
                w("    " + x + "\n")
            w("    b a32_dispatch\n")
        tf.close()
        # dispatch table: guest addresses ascending (libraries are placed in ascending order, addresses ascending)
        w("RODATA\n.p2align 3\n.globl SYM(a32_table)\nSYM(a32_table):\n")
        with open(tf_path) as t:
            for line in t:
                w(line)
        os.unlink(tf_path)
        w(".globl SYM(a32_table_n)\nSYM(a32_table_n): .word %d\n" % n_table)
        w(".globl SYM(a32_imports_n)\nSYM(a32_imports_n): .word %d\n" % len(self.imports))
        # the tables of names hold pointers, which the loader fills in when the app starts: on Apple they must not be
        # in __TEXT, which is mapped read-only (Flappy Bird's Simulator app died of SIGBUS before main, Dec 25)
        w("RODATA_PTR\n")
        w(".p2align 3\n.globl SYM(a32_imports)\nSYM(a32_imports):\n")
        for k in range(len(self.imports)):
            w(".quad Lstr_imp%d\n" % k)
        for k, nm in enumerate(self.imports):
            w("Lstr_imp%d: .asciz \"%s\"\n" % (k, nm))
        exps, ranges = [], []
        for lib in self.libs:
            first = len(exps)
            for sy in lib.elf.syms:
                if sy.defined and sy.name and sy.bind in (1, 2):
                    exps.append((sy.name, lib.g(sy.value)))
            ranges.append((first, len(exps)))
        # per library: file name, soname, guest span, its .ARM.exidx (for the C++ unwinder), its exports' range
        w(".p2align 3\n.globl SYM(a32_libinfo)\nSYM(a32_libinfo):\n")
        for k, lib in enumerate(self.libs):
            ex = lib.elf.exidx
            w(".quad Lstr_lname%d, Lstr_lsoname%d\n.word %d, %d, %d, %d, %d, %d\n" % (
                k, k, lib.g(lib.lo), lib.g(lib.hi), lib.g(ex[0]) if ex else 0, (ex[1] // 8) if ex else 0,
                ranges[k][0], ranges[k][1]))
        for k, lib in enumerate(self.libs):
            w("Lstr_lname%d: .asciz \"%s\"\nLstr_lsoname%d: .asciz \"%s\"\n" % (
                k, lib.name, k, lib.elf.soname or lib.name))
        w(".p2align 3\n.globl SYM(a32_exports_n)\nSYM(a32_exports_n): .word %d\n" % len(exps))
        w(".p2align 3\n.globl SYM(a32_exports)\nSYM(a32_exports):\n")
        for k, (nm, v) in enumerate(exps):
            w(".quad Lstr_exp%d, %d\n" % (k, v))
        for k, (nm, v) in enumerate(exps):
            w("Lstr_exp%d: .asciz \"%s\"\n" % (k, nm))
        w(".p2align 3\n.globl SYM(a32_dataimports_n)\nSYM(a32_dataimports_n): .word %d\n" % len(self.dataimp))
        w(".p2align 3\n.globl SYM(a32_dataimports)\nSYM(a32_dataimports):\n")
        for k, (nm, (g, sz)) in enumerate(self.dataimp.items()):
            w(".quad Lstr_dat%d, %d, %d\n" % (k, g, sz))
        for k, nm in enumerate(self.dataimp):
            w("Lstr_dat%d: .asciz \"%s\"\n" % (k, nm))
        # constructors: each library's DT_INIT and .init_array, the libraries it needs first (as the Android linker)
        order, seen = [], set()
        byname = {}
        for lib in self.libs:
            byname[lib.name] = lib
            if lib.elf.soname:
                byname[lib.elf.soname] = lib
        def visit(lib):
            if lib.name in seen:
                return
            seen.add(lib.name)
            for nd in lib.elf.needed:
                if nd in byname:
                    visit(byname[nd])
            order.append(lib)
        for lib in self.libs:
            visit(lib)
        inits = []
        for lib in order:
            di = lib.elf.dyn.get(DT_INIT_TAG)
            for v in ([di] if di else []) + lib.elf.init_array():
                if v not in (0, 0xFFFFFFFF) and lib.elf.is_code(v & ~1):
                    inits.append(lib.g(v))
        w(".p2align 3\n.globl SYM(a32_inits_n)\nSYM(a32_inits_n): .word %d\n" % len(inits))
        w(".globl SYM(a32_inits)\nSYM(a32_inits):\n" + "".join(".word %d\n" % v for v in inits))
        w(".word 0\n")
        # guest images, as raw files beside the assembly
        w(".data\n.p2align 4\n.globl SYM(a32_libs_n)\nSYM(a32_libs_n): .word %d\n" % len(self.libs))
        w(".p2align 3\n.globl SYM(a32_libs)\nSYM(a32_libs):\n")
        for lib in self.libs:
            w(".quad La32_img_%s, %d, %d\n" % (lib.tag, lib.g(lib.lo), len(imgs[lib])))
        for lib in self.libs:
            bn = "%s.%s.bin" % (stem, lib.tag)
            with open(os.path.join(outdir, bn), "wb") as bf:
                bf.write(imgs[lib])
            w(".p2align 4\nLa32_img_%s:\n.incbin \"%s\"\n" % (lib.tag, os.path.join(outdir, bn)))
        f.close()
        return bad


# A32_PROBES="libunity.so:7ec530 libunity.so:7f4664": the Linux bench logs the guest's registers at those places
# (offsets in the library as its own disassembly shows them; a32_probe in a32rt.c)
PROBES = set()
for _p in os.environ.get("A32_PROBES", "").split():
    _n, _, _o = _p.rpartition(":")
    PROBES.add((_n, int(_o, 16)))


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("out")
    ap.add_argument("libs", nargs="+")
    a = ap.parse_args()
    libs, base = [], LIB_BASE
    for p in a.libs:
        lib = Lib(p, base - Lib(p, 0).lo if False else base)
        libs.append(lib)
        base = (base + lib.hi + 0xFFFFF) & ~0xFFFFF
    t = Translator(libs)
    bad = t.run(a.out)
    n = t.n_insns
    with open(os.path.splitext(a.out)[0] + ".report.txt", "w") as f:
        f.write("a32: %d instructions found, %d not translated, %d imports\n" % (n, bad, len(t.imports)))
        f.write("imports: %s\n" % " ".join(t.imports))
        import collections
        hist = collections.Counter()
        for r in t.report:
            parts = r.split(": ", 2)
            if len(parts) == 3 and parts[1].startswith("0x"):
                hist[parts[1].split()[1].split(".")[0]] += 1
        if hist:
            f.write("not translated, by instruction: %s\n" % ", ".join("%s %d" % kv for kv in hist.most_common()))
        for r in t.report:
            f.write(r + "\n")
    print("a32: %d instructions, %d not translated, %d imports (report: %s)" %
          (n, bad, len(t.imports), os.path.splitext(a.out)[0] + ".report.txt"))


if __name__ == "__main__":
    main()
