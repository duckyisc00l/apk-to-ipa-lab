"""a32: VFP (floating point) and NEON (vector) instructions.

Guest registers sit in host vector registers the way ARM stacks them: q<n> = v<n>, d<k> = half k&1 of v<k>>1,
s<k> = lane k&3 of v<k>>2. Host scratch: v16-v31. A host scalar write clears the rest of its vector register, so
every write to a guest s or d register goes through a scratch register and a lane insert; reads of lane 0 use the
host register directly.
"""
import re
import struct
from capstone import arm as A


class Unsupported(Exception):
    pass


def kind(name):
    """('s'|'d'|'q', number) for a register name, or None"""
    if len(name) >= 2 and name[0] in "sdq" and name[1:].isdigit():
        return name[0], int(name[1:])
    return None


def loc(k, n):
    if k == "s":
        return "v%d" % (n >> 2), "s", n & 3
    if k == "d":
        return "v%d" % (n >> 1), "d", n & 1
    return "v%d" % n, "q", 0


ARR = {("q", 8): "16b", ("q", 16): "8h", ("q", 32): "4s", ("q", 64): "2d",
       ("d", 8): "8b", ("d", 16): "4h", ("d", 32): "2s", ("d", 64): "1d"}
LANE = {8: "b", 16: "h", 32: "s", 64: "d"}


def dtypes(i):
    """data types from the mnemonic: 'vcvt.f32.s32' -> ['f32', 's32']; 'vaddgt.f32' -> ['f32']"""
    parts = i.mnemonic.split(".")[1:]
    return parts


def esize(dt):
    digits = "".join(c for c in dt if c.isdigit())
    return int(digits) if digits else 32


class Neon:
    """mixin for the Translator: self.addr, self.cond, imm_to and REG come from a32.py"""

    # ---- moving guest FP registers in and out of host scratch ----
    def rs(self, name, tmp):
        """(lines, host scalar name) reading guest s/d register into scratch number tmp (or directly when lane 0)"""
        k, n = kind(name)
        v, sz, lane = loc(k, n)
        if lane == 0:
            return [], "%s%s" % (sz, v[1:])
        return ["mov v%d.%s[0], %s.%s[%d]" % (tmp, sz, v, sz, lane)], "%s%d" % (sz, tmp)

    def ws(self, name, src_tmp):
        k, n = kind(name)
        v, sz, lane = loc(k, n)
        return ["mov %s.%s[%d], v%d.%s[0]" % (v, sz, lane, src_tmp, sz)]

    def rvec(self, name, tmp, size):
        """(lines, 'vN.arr') reading a guest q or d register as a vector of size-bit lanes"""
        k, n = kind(name)
        v, sz, lane = loc(k, n)
        if k == "q":
            return [], "%s.%s" % (v, ARR[("q", size)])
        if lane == 0:
            return [], "%s.%s" % (v, ARR[("d", size)])
        return ["mov v%d.d[0], %s.d[1]" % (tmp, v)], "v%d.%s" % (tmp, ARR[("d", size)])

    def wvec(self, name, tmp):
        """lines writing scratch vN (full q, or its low half for a d) to the guest register"""
        k, n = kind(name)
        v, sz, lane = loc(k, n)
        if k == "q":
            return ["mov %s.16b, v%d.16b" % (v, tmp)]
        return ["mov %s.d[%d], v%d.d[0]" % (v, lane, tmp)]

    # ---- dispatch ----
    def fp(self, lib, i):
        m, ops = i.id, i.operands
        regs = [i.reg_name(o.reg) for o in ops if o.type == A.ARM_OP_REG]
        dts = dtypes(i)
        vfp_regs = [r for r in regs if kind(r)]
        scalar = any(kind(r)[0] == "s" for r in vfp_regs) or (dts and dts[0] == "f64")
        if m in (A.ARM_INS_VLDR, A.ARM_INS_VSTR):
            return self.vldr(lib, i)
        if m in (A.ARM_INS_VLDMIA, A.ARM_INS_VSTMIA, A.ARM_INS_VLDMDB, A.ARM_INS_VSTMDB, A.ARM_INS_VPUSH,
                 A.ARM_INS_VPOP):
            return self.vldm(lib, i)
        if m in (A.ARM_INS_VMOV, A.ARM_INS_FCONSTD, A.ARM_INS_FCONSTS, A.ARM_INS_FMDHR, A.ARM_INS_FMDLR):
            return self.vmov(lib, i)
        if m == A.ARM_INS_FMSTAT:   # vmrs APSR_nzcv, fpscr
            return ["ldr w17, [x27, #24]", "msr nzcv, x17"]
        if m in (A.ARM_INS_VMRS, A.ARM_INS_VMSR):
            return self.vmrs(i)
        if m in (A.ARM_INS_VCMP, A.ARM_INS_VCMPE):
            return self.vcmp(i)
        if m == A.ARM_INS_VCVT and scalar or (m == A.ARM_INS_VCVT and any(kind(r)[0] == "s" for r in vfp_regs)):
            return self.vcvt_scalar(i)
        if scalar:
            return self.vfp_arith(i)
        if m in (A.ARM_INS_VLD1, A.ARM_INS_VST1, A.ARM_INS_VLD2, A.ARM_INS_VST2, A.ARM_INS_VLD3, A.ARM_INS_VST3,
                 A.ARM_INS_VLD4, A.ARM_INS_VST4):
            return self.vldst(lib, i)
        return self.neon(i)

    # ---- loads and stores ----
    def vldr(self, lib, i):
        r = i.reg_name(i.operands[0].reg)
        k, n = kind(r)
        al, ar, wb = self.addr(lib, i, i.operands[1].mem)
        if i.id == A.ARM_INS_VLDR:
            return al + ["ldr %s16, [x28, %s, uxtw]" % (k, ar)] + self.ws(r, 16)
        rl, src = self.rs(r, 16)
        return al + rl + ["str %s, [x28, %s, uxtw]" % (src, ar)]

    def vldm(self, lib, i):
        m, ops = i.id, i.operands
        if m in (A.ARM_INS_VPUSH, A.ARM_INS_VPOP):
            base, regs, wb = "w13", [i.reg_name(o.reg) for o in ops], True
            down, load = m == A.ARM_INS_VPUSH, m == A.ARM_INS_VPOP
        else:
            base = self.REG[i.reg_name(ops[0].reg)]
            regs, wb = [i.reg_name(o.reg) for o in ops[1:]], i.writeback
            down = m in (A.ARM_INS_VLDMDB, A.ARM_INS_VSTMDB)
            load = m in (A.ARM_INS_VLDMIA, A.ARM_INS_VLDMDB)
        sz = 4 if kind(regs[0])[0] == "s" else 8
        total = sz * len(regs)
        L = ["sub w15, %s, #%d" % (base, total) if down else "mov w15, %s" % base, "add x17, x28, w15, uxtw"]
        for j, r in enumerate(regs):
            k = kind(r)[0]
            if load:
                L += ["ldr %s16, [x17, #%d]" % (k, j * sz)] + self.ws(r, 16)
            else:
                rl, src = self.rs(r, 16)
                L += rl + ["str %s, [x17, #%d]" % (src, j * sz)]
        if wb:
            L.append(("sub %s, %s, #%d" if down else "add %s, %s, #%d") % (base, base, total))
        return L

    def vldst(self, lib, i):
        """vld1-4 / vst1-4: whole registers, one lane ({d0[1]}), or all lanes ({d0[]}); post-increment"""
        m, ops = i.id, i.operands
        regs = [i.reg_name(o.reg) for o in ops if o.type == A.ARM_OP_REG and kind(i.reg_name(o.reg))]
        lanes = [o.neon_lane for o in ops if o.type == A.ARM_OP_REG and kind(i.reg_name(o.reg))]
        mem = [o for o in ops if o.type == A.ARM_OP_MEM][0].mem
        after = [o for o in ops[ops.index([o for o in ops if o.type == A.ARM_OP_MEM][0]) + 1:]
                 if o.type == A.ARM_OP_REG]
        dts = dtypes(i)
        es = esize(dts[0]) if dts else 8
        nway = {A.ARM_INS_VLD1: 1, A.ARM_INS_VST1: 1, A.ARM_INS_VLD2: 2, A.ARM_INS_VST2: 2, A.ARM_INS_VLD3: 3,
                A.ARM_INS_VST3: 3, A.ARM_INS_VLD4: 4, A.ARM_INS_VST4: 4}[m]
        load = m in (A.ARM_INS_VLD1, A.ARM_INS_VLD2, A.ARM_INS_VLD3, A.ARM_INS_VLD4)
        base = self.REG[i.reg_name(mem.base)]
        L = ["add x17, x28, %s, uxtw" % base]
        alllanes = "[]" in i.op_str
        if all(kind(r)[0] == "d" for r in regs) is False:
            raise Unsupported("vld/vst with q registers named directly")
        if lanes and lanes[0] >= 0 or alllanes:
            # one element per register (lane form), or one element copied to all lanes
            if alllanes:
                arr = ARR[("d", es)]
                op = "ld%dr" % nway
                if nway == 1 and len(regs) > 1:   # vld1 {d16[], d17[]}: one element, copied to every register
                    L.append("ld1r {v16.%s}, [x17]" % arr)
                    for r in regs:
                        L += self.wvec(r, 16)
                else:
                    tmps = ["v%d.%s" % (16 + j, arr) for j in range(len(regs))]
                    L.append("%s {%s}, [x17]" % (op, ", ".join(tmps)))
                    for j, r in enumerate(regs):
                        L += self.wvec(r, 16 + j)
                moved = (es // 8) * nway
            else:
                ln = lanes[0]
                for j, r in enumerate(regs):
                    k, n = kind(r)
                    v, _, half = loc(k, n)
                    idx = half * (64 // es) + ln
                    if load:
                        L.append("ld1 {%s.%s}[%d], [x17], #%d" % (v, LANE[es], idx, es // 8))
                    else:
                        L.append("st1 {%s.%s}[%d], [x17], #%d" % (v, LANE[es], idx, es // 8))
                moved = (es // 8) * len(regs)
        else:
            arr = ARR[("d", es)]
            if nway == 1:
                for j, r in enumerate(regs):
                    if load:
                        L += ["ldr d16, [x17, #%d]" % (8 * j)] + self.wvec(r, 16)
                    else:
                        rl, src = self.rvec(r, 16, 64)
                        L += rl + ["str d%s, [x17, #%d]" % (src.split(".")[0][1:], 8 * j)]
            else:
                if nway == 2 and len(regs) == 4:   # vld2 {d0-d3}: two 128-bit structures-of-2
                    qa = ARR[("q", es)]
                    if load:
                        L.append("ld2 {v16.%s, v17.%s}, [x17]" % (qa, qa))
                        for j, r in enumerate(regs):
                            k, n = kind(r)
                            v, _, half = loc(k, n)
                            L.append("mov %s.d[%d], v%d.d[%d]" % (v, half, 16 + j // 2, j % 2))
                    else:
                        for j, r in enumerate(regs):
                            k, n = kind(r)
                            v, _, half = loc(k, n)
                            L.append("mov v%d.d[%d], %s.d[%d]" % (16 + j // 2, j % 2, v, half))
                        L.append("st2 {v16.%s, v17.%s}, [x17]" % (qa, qa))
                    moved = 32
                    if i.writeback:
                        L.append("add %s, %s, %s" % (base, base, self.REG[i.reg_name(after[0].reg)]) if after else
                                 "add %s, %s, #%d" % (base, base, moved))
                    elif after:
                        L.append("add %s, %s, %s" % (base, base, self.REG[i.reg_name(after[0].reg)]))
                    return L
                if len(regs) != nway:
                    raise Unsupported("vld%d/vst%d with %d registers" % (nway, nway, len(regs)))
                tmps = ["v%d.%s" % (16 + j, arr) for j in range(nway)]
                if load:
                    L.append("ld%d {%s}, [x17]" % (nway, ", ".join(tmps)))
                    for j, r in enumerate(regs):
                        L += self.wvec(r, 16 + j)
                else:
                    for j, r in enumerate(regs):
                        rl, src = self.rvec(r, 24 + j, es)
                        L += rl + ["mov v%d.8b, %s" % (16 + j, src.replace("." + arr, ".8b"))]
                    L.append("st%d {%s}, [x17]" % (nway, ", ".join(tmps)))
            moved = 8 * len(regs)
        if i.writeback:
            if after:
                L.append("add %s, %s, %s" % (base, base, self.REG[i.reg_name(after[0].reg)]))
            else:
                L.append("add %s, %s, #%d" % (base, base, moved))
        elif after:
            L.append("add %s, %s, %s" % (base, base, self.REG[i.reg_name(after[0].reg)]))
        return L

    # ---- moves ----
    def vmov(self, lib, i):
        ops = i.operands
        names = [i.reg_name(o.reg) if o.type == A.ARM_OP_REG else None for o in ops]
        core = [n for n in names if n and n in self.REG]
        fpr = [n for n in names if n and kind(n)]
        dts = dtypes(i)
        # vmov.32 d0[1], r0 / vmov.32 r0, d0[1] (also .8 .16 .s8 .u16 ...)
        if len(ops) == 2 and any(o.type == A.ARM_OP_REG and o.vector_index >= 0 for o in ops):
            es = esize(dts[0]) if dts else 32
            sgn = dts and dts[0].startswith("s")
            if kind(names[0]):
                k, n = kind(names[0])
                v, _, half = loc(k, n)
                idx = half * (64 // es) + ops[0].vector_index
                return ["mov %s.%s[%d], %s" % (v, LANE[es], idx, self.REG[names[1]])]
            k, n = kind(names[1])
            v, _, half = loc(k, n)
            idx = half * (64 // es) + ops[1].vector_index
            op = "smov" if sgn and es < 32 else "umov"
            return ["%s %s, %s.%s[%d]" % (op, self.REG[names[0]], v, LANE[es], idx)]
        # immediate
        if len(ops) == 2 and ops[1].type in (A.ARM_OP_FP, A.ARM_OP_IMM) and kind(names[0]):
            k, n = kind(names[0])
            if ops[1].type == A.ARM_OP_FP and (k == "s" or (k == "d" and (not dts or dts[0] == "f64"))):
                return ["fmov %s16, #%r" % (k, ops[1].fp)] + self.ws(names[0], 16)
            imm = ops[1].imm if ops[1].type == A.ARM_OP_IMM else None
            if ops[1].type == A.ARM_OP_FP:   # vmov.f32 q8, #1.0: the float's bits in every lane
                imm = struct.unpack("<I", struct.pack("<f", ops[1].fp))[0]
                dts = ["i32"]
            return self.vmov_imm(i, names[0], imm, dts)
        # core <-> fp
        if len(fpr) == 1 and len(core) == 1:
            k, n = kind(fpr[0])
            if names[0] in self.REG:     # vmov r0, s1
                rl, src = self.rs(fpr[0], 16)
                return rl + ["fmov %s, %s" % (self.REG[names[0]], src)]
            return ["fmov s16, %s" % self.REG[names[1]]] + self.ws(fpr[0], 16)
        if len(core) == 2 and len(fpr) == 1:   # vmov r0, r1, d2 / vmov d2, r0, r1
            if names[0] in self.REG:
                rl, src = self.rs(fpr[0], 16)
                a, b = self.REG[names[0]], self.REG[names[1]]
                return rl + ["fmov x15, %s" % src, "mov %s, w15" % a, "lsr x15, x15, #32", "mov %s, w15" % b]
            a, b = self.REG[names[1]], self.REG[names[2]]
            return ["mov w15, %s" % a, "bfi x15, %s, #32, #32" % b.replace("w", "x"), "fmov d16, x15"] + \
                self.ws(fpr[0], 16)
        if len(core) == 2 and len(fpr) == 2:   # vmov r0, r1, s2, s3 / vmov s2, s3, r0, r1
            if names[0] in self.REG:
                l1, s1 = self.rs(fpr[0], 16)
                l2, s2 = self.rs(fpr[1], 17)
                return l1 + l2 + ["fmov %s, %s" % (self.REG[names[0]], s1), "fmov %s, %s" % (self.REG[names[1]], s2)]
            return ["fmov s16, %s" % self.REG[names[2]]] + self.ws(fpr[0], 16) + \
                ["fmov s16, %s" % self.REG[names[3]]] + self.ws(fpr[1], 16)
        if len(fpr) == 2:   # register to register
            ka, na = kind(fpr[0])
            if ka == "q" or (ka == "d" and not (dts and dts[0] == "f64")):
                rl, src = self.rvec(fpr[1], 17, 64)
                if ka == "q":
                    return ["mov %s.16b, %s" % (loc("q", na)[0], src.replace(".2d", ".16b"))]
                return rl + ["mov v16.8b, %s" % src.replace(".1d", ".8b")] + self.wvec(fpr[0], 16)
            rl, src = self.rs(fpr[1], 17)
            return rl + ["fmov %s16, %s" % (ka, src)] + self.ws(fpr[0], 16)
        raise Unsupported("vmov form " + i.op_str)

    def vmov_imm(self, i, dst, imm, dts):
        """vmov.i32 q8, #0 and friends: the immediate repeated in every lane"""
        k, n = kind(dst)
        es = esize(dts[0]) if dts else 32
        if imm is None:
            raise Unsupported("vmov immediate " + i.op_str)
        mn = "mvni" if i.id == A.ARM_INS_VMVN else "movi"
        v = imm & ((1 << es) - 1) if es < 64 else imm
        if es == 64:
            L = ["mov x15, #%d" % (v & 0xFFFF)] + ["movk x15, #%d, lsl #%d" % ((v >> s) & 0xFFFF, s) for s in (16, 32, 48)]
            L += ["dup v16.2d, x15"]
        else:
            L = ["mov w15, #%d" % (v & 0xFFFF)] + (["movk w15, #%d, lsl #16" % (v >> 16)] if v >> 16 else [])
            L += ["dup v16.%s, w15" % ARR[("q", es)]]
        if mn == "mvni":
            L += ["mvn v16.16b, v16.16b"]
        return L + self.wvec(dst, 16)

    # ---- flags ----
    def vmrs(self, i):
        names = [i.reg_name(o.reg) for o in i.operands if o.type == A.ARM_OP_REG]
        if i.id == A.ARM_INS_VMRS:
            if names[0] == "apsr_nzcv":
                return ["ldr w17, [x27, #24]", "msr nzcv, x17"]
            return ["ldr w17, [x27, #24]", "ldr w15, [x27, #28]", "orr %s, w17, w15" % self.REG[names[0]]]
        # vmsr fpscr, rX: keep the control bits (rounding mode is not applied yet)
        return ["str %s, [x27, #28]" % self.REG[names[1]]]

    def vcmp(self, i):
        ops = i.operands
        a = i.reg_name(ops[0].reg)
        l1, s1 = self.rs(a, 16)
        if len(ops) > 1 and ops[1].type == A.ARM_OP_REG:
            l2, s2 = self.rs(i.reg_name(ops[1].reg), 17)
        else:
            l2, s2 = [], "#0.0"
        # the comparison goes to FPSCR (ctx+24), not to the integer flags, until vmrs APSR_nzcv
        return l1 + l2 + ["mrs x15, nzcv", "fcmp %s, %s" % (s1, s2), "mrs x17, nzcv", "str w17, [x27, #24]",
                          "msr nzcv, x15"]

    # ---- scalar arithmetic ----
    def vfp_arith(self, i):
        m, ops = i.id, i.operands
        names = [i.reg_name(o.reg) for o in ops if o.type == A.ARM_OP_REG]
        two = {A.ARM_INS_VADD: "fadd", A.ARM_INS_VSUB: "fsub", A.ARM_INS_VMUL: "fmul", A.ARM_INS_VDIV: "fdiv",
               A.ARM_INS_VNMUL: "fnmul", A.ARM_INS_VMAXNM: "fmaxnm", A.ARM_INS_VMINNM: "fminnm"}
        one = {A.ARM_INS_VNEG: "fneg", A.ARM_INS_VABS: "fabs", A.ARM_INS_VSQRT: "fsqrt"}
        k = kind(names[0])[0]
        if m in two:
            if len(names) == 2:
                names = [names[0]] + names
            l1, a = self.rs(names[1], 17)
            l2, b = self.rs(names[2], 18)
            return l1 + l2 + ["%s %s16, %s, %s" % (two[m], k, a, b)] + self.ws(names[0], 16)
        if m in one:
            l1, a = self.rs(names[1], 17)
            return l1 + ["%s %s16, %s" % (one[m], k, a)] + self.ws(names[0], 16)
        if m in (A.ARM_INS_VMLA, A.ARM_INS_VMLS, A.ARM_INS_VNMLA, A.ARM_INS_VNMLS):
            # unfused, as ARM's VMLA: round the product, then add
            l0, d = self.rs(names[0], 19)
            l1, a = self.rs(names[1], 17)
            l2, b = self.rs(names[2], 18)
            L = l0 + l1 + l2 + ["fmul %s20, %s, %s" % (k, a, b)]
            if m == A.ARM_INS_VMLA:
                L.append("fadd %s16, %s, %s20" % (k, d, k))
            elif m == A.ARM_INS_VMLS:
                L.append("fsub %s16, %s, %s20" % (k, d, k))
            elif m == A.ARM_INS_VNMLA:   # -(d) - a*b
                L += ["fneg %s21, %s" % (k, d), "fsub %s16, %s21, %s20" % (k, k, k)]
            else:                         # -(d) + a*b
                L += ["fneg %s21, %s" % (k, d), "fadd %s16, %s21, %s20" % (k, k, k)]
            return L + self.ws(names[0], 16)
        if m in (A.ARM_INS_VFMA, A.ARM_INS_VFMS, A.ARM_INS_VFNMA, A.ARM_INS_VFNMS):
            l0, d = self.rs(names[0], 19)
            l1, a = self.rs(names[1], 17)
            l2, b = self.rs(names[2], 18)
            op = {A.ARM_INS_VFMA: "fmadd", A.ARM_INS_VFMS: "fmsub", A.ARM_INS_VFNMA: "fnmadd",
                  A.ARM_INS_VFNMS: "fnmsub"}[m]
            return l0 + l1 + l2 + ["%s %s16, %s, %s, %s" % (op, k, a, b, d)] + self.ws(names[0], 16)
        raise Unsupported(i.mnemonic + " " + i.op_str)

    def vcvt_scalar(self, i):
        ops = i.operands
        names = [i.reg_name(o.reg) for o in ops if o.type == A.ARM_OP_REG]
        dts = dtypes(i)
        to, fr = dts[0], dts[1]
        fbits = [o.imm for o in ops if o.type == A.ARM_OP_IMM]
        fb = ", #%d" % fbits[0] if fbits and fbits[0] else ""
        rl, src = self.rs(names[1], 17)
        if to.startswith("f") and fr.startswith("f"):          # f32 <-> f64
            k = "d" if to == "f64" else "s"
            return rl + ["fcvt %s16, %s" % (k, src)] + self.ws(names[0], 16)
        if fr.startswith("f"):                                 # float -> integer (toward zero)
            op = "fcvtzs" if to.startswith("s") else "fcvtzu"
            if i.mnemonic.startswith("vcvtr"):
                op = op.replace("fcvtz", "fcvtn")
            dst_k = kind(names[0])[0]
            if esize(to) == 16:
                raise Unsupported("vcvt to 16-bit fixed point")
            return rl + ["%s w15, %s%s" % (op, src, fb), "fmov s16, w15"] + self.ws(names[0], 16)
        # integer -> float
        op = "scvtf" if fr.startswith("s") else "ucvtf"
        k = "d" if to == "f64" else "s"
        return rl + ["fmov w15, %s" % src.replace("d", "s") if src.startswith("s") else "fmov w15, s%s" % src[1:],
                     "%s %s16, w15%s" % (op, k, fb)] + self.ws(names[0], 16)

    def neon_shift_imm(self, i, names, ops, m, sh, sg, es, q, arr):
        l1, a = self.rvec(names[1] if len(names) > 1 else names[0], 17, es)
        if m == A.ARM_INS_VSHL:
            return l1 + ["shl v16.%s, %s, #%d" % (arr, a, sh)] + self.wvec(names[0], 16)
        if m in (A.ARM_INS_VSHR, A.ARM_INS_VRSHR):
            op = ("s" if sg else "u") + ("rshr" if m == A.ARM_INS_VRSHR else "shr")
            return l1 + ["%s v16.%s, %s, #%d" % (op, arr, a, sh)] + self.wvec(names[0], 16)
        l0, d = self.rvec(names[0], 19, es)
        return l0 + l1 + ["mov v16.16b, %s" % (d.split(".")[0] + ".16b"),
                          "%s v16.%s, %s, #%d" % ("ssra" if sg else "usra", arr, a, sh)] + self.wvec(names[0], 16)

    # ---- NEON vectors ----
    def neon(self, i):
        m, ops = i.id, i.operands
        names = [i.reg_name(o.reg) for o in ops if o.type == A.ARM_OP_REG]
        dts = dtypes(i)
        if not names or not kind(names[0]):
            raise Unsupported(i.mnemonic + " " + i.op_str)
        dt = dts[0] if dts else "i32"
        es = esize(dt)
        fl = dt.startswith("f")
        sg = dt.startswith("s")
        q = kind(names[0])[0] == "q"
        width = "q" if q else "d"
        arr = ARR[(width, es)]

        def bin_(op, accumulate=False, scalar_idx=None):
            if len(names) == 2:
                srcs = [names[0], names[1]]
            else:
                srcs = names[1:3]
            L = []
            l1, a = self.rvec(srcs[0], 17, es)
            if scalar_idx is not None:   # by-scalar form: last operand is d<k>[lane]
                k2, n2 = kind(srcs[1])
                v2, _, half = loc(k2, n2)
                idx = half * (64 // es) + scalar_idx
                b = "%s.%s[%d]" % (v2, LANE[es], idx)
            else:
                l2, b = self.rvec(srcs[1], 18, es)
                L += l2
            L += l1
            if accumulate:
                l0, d = self.rvec(names[0], 19, es)
                L += l0 + ["mov v16.16b, %s" % (d.split(".")[0] + ".16b")]
            if op in ("and", "orr", "eor", "bic", "orn", "bsl", "bit", "bif"):
                a8 = a.split(".")[0] + (".16b" if q else ".8b")
                b8 = b.split(".")[0] + (".16b" if q else ".8b")
                L.append("%s v16.%s, %s, %s" % (op, "16b" if q else "8b", a8, b8))
            else:
                L.append("%s v16.%s, %s, %s" % (op, arr, a, b))
            return L + self.wvec(names[0], 16)

        scalar_idx = None
        if ops and ops[-1].type == A.ARM_OP_REG and ops[-1].vector_index >= 0:
            scalar_idx = ops[-1].vector_index

        if m in (A.ARM_INS_VCEQ, A.ARM_INS_VCGE, A.ARM_INS_VCGT, A.ARM_INS_VCLE, A.ARM_INS_VCLT) and \
                ops[-1].type in (A.ARM_OP_IMM, A.ARM_OP_FP) and len(names) == 2:     # compare with zero
            op = {A.ARM_INS_VCEQ: "cmeq", A.ARM_INS_VCGE: "cmge", A.ARM_INS_VCGT: "cmgt", A.ARM_INS_VCLE: "cmle",
                  A.ARM_INS_VCLT: "cmlt"}[m]
            l1, a = self.rvec(names[1], 17, es)
            return l1 + ["%s v16.%s, %s, %s" % ("f" + op if fl else op, arr, a, "#0.0" if fl else "#0")] + \
                self.wvec(names[0], 16)
        if m in (A.ARM_INS_VORR, A.ARM_INS_VBIC) and ops[-1].type == A.ARM_OP_IMM:
            L = self.vmov_imm(i, "q15", ops[-1].imm, dts)[:-1]   # immediate into v16 only
            l0, d = self.rvec(names[0], 19, es)
            op = "orr" if m == A.ARM_INS_VORR else "bic"
            b8 = "16b" if q else "8b"
            return L + l0 + ["%s v16.%s, %s, v16.%s" % (op, b8, d.split(".")[0] + "." + b8, b8)] + self.wvec(names[0], 16)
        if m in (A.ARM_INS_VSHL, A.ARM_INS_VRSHL, A.ARM_INS_VQSHL, A.ARM_INS_VQRSHL) and len(names) == 3 and \
                ops[-1].type == A.ARM_OP_REG:     # shift each lane by the signed low byte of the other's lane
            u = "u" if dt.startswith("u") else "s"
            op = {A.ARM_INS_VSHL: u + "shl", A.ARM_INS_VRSHL: u + "rshl", A.ARM_INS_VQSHL: u + "qshl",
                  A.ARM_INS_VQRSHL: u + "qrshl"}[m]
            if es == 64 and not q:      # one 64-bit lane: the scalar form (no .1d vector form on arm64)
                l1, a = self.rvec(names[1], 17, 64)
                l2, b = self.rvec(names[2], 18, 64)
                return l1 + l2 + ["%s d16, d%s, d%s" % (op, a.split(".")[0][1:], b.split(".")[0][1:])] + \
                    self.wvec(names[0], 16)
            return bin_(op)
        if m in (A.ARM_INS_VADDHN, A.ARM_INS_VSUBHN, A.ARM_INS_VRADDHN, A.ARM_INS_VRSUBHN):   # q + q -> high halves
            l1, a = self.rvec(names[1], 17, es)
            l2, b = self.rvec(names[2], 18, es)
            op = {A.ARM_INS_VADDHN: "addhn", A.ARM_INS_VSUBHN: "subhn", A.ARM_INS_VRADDHN: "raddhn",
                  A.ARM_INS_VRSUBHN: "rsubhn"}[m]
            return l1 + l2 + ["%s v16.%s, %s, %s" % (op, ARR[("d", es // 2)], a, b)] + self.wvec(names[0], 16)
        if m in (A.ARM_INS_VSRI, A.ARM_INS_VSLI) and ops[-1].type == A.ARM_OP_IMM:   # shift and insert
            l1, a = self.rvec(names[1], 17, es)
            l0, d = self.rvec(names[0], 19, es)
            return l0 + l1 + ["mov v16.16b, %s" % (d.split(".")[0] + ".16b"),
                              "%s v16.%s, %s, #%d" % ("sri" if m == A.ARM_INS_VSRI else "sli", arr, a, ops[-1].imm)] + \
                self.wvec(names[0], 16)
        if m in (A.ARM_INS_VPADDL, A.ARM_INS_VPADAL) and len(names) == 2:   # pairwise add, widening
            u = "u" if dt.startswith("u") else "s"
            l1, a = self.rvec(names[1], 17, es)
            L = l1
            if m == A.ARM_INS_VPADAL:
                l0, d = self.rvec(names[0], 19, es * 2)
                L = l0 + l1 + ["mov v16.16b, %s" % (d.split(".")[0] + ".16b")]
            return L + ["%s v16.%s, %s" % (u + ("addlp" if m == A.ARM_INS_VPADDL else "adalp"),
                                           ARR[(width, es * 2)], a)] + self.wvec(names[0], 16)
        intop = {A.ARM_INS_VADD: "add", A.ARM_INS_VSUB: "sub", A.ARM_INS_VMUL: "mul", A.ARM_INS_VAND: "and",
                 A.ARM_INS_VORR: "orr", A.ARM_INS_VEOR: "eor", A.ARM_INS_VBIC: "bic", A.ARM_INS_VORN: "orn"}
        fop = {A.ARM_INS_VADD: "fadd", A.ARM_INS_VSUB: "fsub", A.ARM_INS_VMUL: "fmul", A.ARM_INS_VMAX: "fmax",
               A.ARM_INS_VMIN: "fmin", A.ARM_INS_VPADD: "faddp", A.ARM_INS_VABD: "fabd", A.ARM_INS_VCEQ: "fcmeq",
               A.ARM_INS_VCGE: "fcmge", A.ARM_INS_VCGT: "fcmgt", A.ARM_INS_VRECPS: "frecps",
               A.ARM_INS_VRSQRTS: "frsqrts"}
        if fl and m in fop and (len(names) == 3 or len(names) == 2):
            if scalar_idx is not None and m == A.ARM_INS_VMUL:
                return bin_("fmul", scalar_idx=scalar_idx)
            return bin_(fop[m])
        if not fl and m in intop:
            if scalar_idx is not None:
                return bin_("mul", scalar_idx=scalar_idx)
            return bin_(intop[m])
        if m in (A.ARM_INS_VMLA, A.ARM_INS_VMLS):
            if fl:   # unfused: product rounded, then added
                l0, d = self.rvec(names[0], 19, es)
                l1, a = self.rvec(names[1], 17, es)
                if scalar_idx is not None:
                    k2, n2 = kind(names[2])
                    v2, _, half = loc(k2, n2)
                    b = "%s.%s[%d]" % (v2, LANE[es], half * (64 // es) + scalar_idx)
                    l2 = []
                else:
                    l2, b = self.rvec(names[2], 18, es)
                return l0 + l1 + l2 + ["fmul v20.%s, %s, %s" % (arr, a, b),
                                       "%s v16.%s, %s, v20.%s" % ("fadd" if m == A.ARM_INS_VMLA else "fsub", arr, d,
                                                                 arr)] + self.wvec(names[0], 16)
            return bin_("mla" if m == A.ARM_INS_VMLA else "mls", accumulate=True, scalar_idx=scalar_idx)
        if m in (A.ARM_INS_VFMA, A.ARM_INS_VFMS):
            return bin_("fmla" if m == A.ARM_INS_VFMA else "fmls", accumulate=True)
        if m in (A.ARM_INS_VMAX, A.ARM_INS_VMIN):
            return bin_(("smax" if sg else "umax") if m == A.ARM_INS_VMAX else ("smin" if sg else "umin"))
        if m in (A.ARM_INS_VCEQ, A.ARM_INS_VCGT, A.ARM_INS_VCGE, A.ARM_INS_VTST) and len(names) == 3:
            op = {A.ARM_INS_VCEQ: "cmeq", A.ARM_INS_VTST: "cmtst",
                  A.ARM_INS_VCGT: "cmgt" if sg else "cmhi", A.ARM_INS_VCGE: "cmge" if sg else "cmhs"}[m]
            return bin_(op)
        if m in (A.ARM_INS_VQDMULH, A.ARM_INS_VQRDMULH) and len(names) == 3 and ops[-1].type == A.ARM_OP_REG and \
                ops[-1].vector_index == -1:
            return bin_("sqdmulh" if m == A.ARM_INS_VQDMULH else "sqrdmulh")
        if m in (A.ARM_INS_VQADD, A.ARM_INS_VQSUB, A.ARM_INS_VHADD, A.ARM_INS_VHSUB, A.ARM_INS_VRHADD, A.ARM_INS_VABD,
                 A.ARM_INS_VPADD, A.ARM_INS_VPMAX, A.ARM_INS_VPMIN):
            u = "u" if dt.startswith("u") else "s"
            op = {A.ARM_INS_VQADD: u + "qadd", A.ARM_INS_VQSUB: u + "qsub", A.ARM_INS_VHADD: u + "hadd", A.ARM_INS_VHSUB: u + "hsub",
                  A.ARM_INS_VRHADD: u + "rhadd", A.ARM_INS_VABD: u + "abd", A.ARM_INS_VPADD: "addp",
                  A.ARM_INS_VPMAX: u + "maxp", A.ARM_INS_VPMIN: u + "minp"}[m]
            return bin_(op)
        if m in (A.ARM_INS_VBSL, A.ARM_INS_VBIT, A.ARM_INS_VBIF):
            return bin_({A.ARM_INS_VBSL: "bsl", A.ARM_INS_VBIT: "bit", A.ARM_INS_VBIF: "bif"}[m], accumulate=True)
        if m in (A.ARM_INS_VNEG, A.ARM_INS_VABS, A.ARM_INS_VMVN, A.ARM_INS_VCNT, A.ARM_INS_VCLZ,
                 A.ARM_INS_VRECPE, A.ARM_INS_VRSQRTE) and len(names) == 2:
            op = {A.ARM_INS_VNEG: "fneg" if fl else "neg", A.ARM_INS_VABS: "fabs" if fl else "abs",
                  A.ARM_INS_VMVN: "mvn", A.ARM_INS_VCNT: "cnt", A.ARM_INS_VCLZ: "clz",
                  A.ARM_INS_VRECPE: "frecpe" if fl else "urecpe", A.ARM_INS_VRSQRTE: "frsqrte" if fl else "ursqrte"}[m]
            l1, a = self.rvec(names[1], 17, es)
            if op in ("mvn", "cnt"):
                a = a.split(".")[0] + (".16b" if q else ".8b")
                return l1 + ["%s v16.%s, %s" % (op, "16b" if q else "8b", a)] + self.wvec(names[0], 16)
            return l1 + ["%s v16.%s, %s" % (op, arr, a)] + self.wvec(names[0], 16)
        if m == A.ARM_INS_VMVN and ops[1].type == A.ARM_OP_IMM:
            return self.vmov_imm(i, names[0], ops[1].imm, dts)
        if m == A.ARM_INS_VDUP:
            if names[1] in self.REG:
                return ["dup v16.%s, %s" % (arr, self.REG[names[1]])] + self.wvec(names[0], 16)
            k2, n2 = kind(names[1])
            v2, _, half = loc(k2, n2)
            idx = half * (64 // es) + ops[1].vector_index
            return ["dup v16.%s, %s.%s[%d]" % (arr, v2, LANE[es], idx)] + self.wvec(names[0], 16)
        if m == A.ARM_INS_VEXT:
            n_el = ops[-1].imm
            l1, a = self.rvec(names[1], 17, 8)
            l2, b = self.rvec(names[2], 18, 8)
            b8 = "16b" if q else "8b"
            return l1 + l2 + ["ext v16.%s, %s, %s, #%d" % (b8, a.split(".")[0] + "." + b8, b.split(".")[0] + "." + b8,
                                                           n_el * es // 8)] + self.wvec(names[0], 16)
        if m == A.ARM_INS_VMOVL:   # widen d -> q
            l1, a = self.rvec(names[1], 17, es)
            op = "sxtl" if sg else "uxtl"
            return l1 + ["%s v16.%s, %s" % (op, ARR[("q", es * 2)], a)] + self.wvec(names[0], 16)
        if m in (A.ARM_INS_VMOVN, A.ARM_INS_VQMOVN, A.ARM_INS_VQMOVUN):   # narrow q -> d
            src_es = es   # dt names the source lanes (i16 -> 8-bit result)
            l1, a = self.rvec(names[1], 17, src_es)
            op = {A.ARM_INS_VMOVN: "xtn", A.ARM_INS_VQMOVN: "sqxtn" if sg else "uqxtn", A.ARM_INS_VQMOVUN: "sqxtun"}[m]
            return l1 + ["%s v16.%s, %s" % (op, ARR[("d", src_es // 2)], a)] + self.wvec(names[0], 16)
        if m in (A.ARM_INS_VSHL, A.ARM_INS_VSHR, A.ARM_INS_VSRA, A.ARM_INS_VRSHR, A.ARM_INS_VSHRN, A.ARM_INS_VQSHRN,
                 A.ARM_INS_VQRSHRN, A.ARM_INS_VRSHRN, A.ARM_INS_VSHLL, A.ARM_INS_VQSHL, A.ARM_INS_VQSHLU,
                 A.ARM_INS_VQSHRUN, A.ARM_INS_VQRSHRUN) and ops[-1].type == A.ARM_OP_IMM:
            sh = ops[-1].imm
            if es == 64 and not q and m in (A.ARM_INS_VSHL, A.ARM_INS_VSHR, A.ARM_INS_VSRA, A.ARM_INS_VRSHR):
                # one 64-bit lane: arm64 has no .1d vector form, so the scalar one (d registers)
                out = self.neon_shift_imm(i, names, ops, m, sh, sg, es, q, arr)
                return [re.sub(r"\bv(\d+)\.1d\b", r"d\1", x) for x in out]
            l1, a = self.rvec(names[1] if len(names) > 1 else names[0], 17, es)
            if m == A.ARM_INS_VSHL:
                return l1 + ["shl v16.%s, %s, #%d" % (arr, a, sh)] + self.wvec(names[0], 16)
            if m in (A.ARM_INS_VQSHL, A.ARM_INS_VQSHLU):   # saturating left shift by an immediate
                op = "sqshlu" if m == A.ARM_INS_VQSHLU else ("sqshl" if sg else "uqshl")
                out = l1 + ["%s v16.%s, %s, #%d" % (op, arr, a, sh)] + self.wvec(names[0], 16)
                return [re.sub(r"\bv(\d+)\.1d\b", r"d\1", x) for x in out] if es == 64 and not q else out
            if m in (A.ARM_INS_VSHR, A.ARM_INS_VRSHR):
                op = ("s" if sg else "u") + ("rshr" if m == A.ARM_INS_VRSHR else "shr")
                return l1 + ["%s v16.%s, %s, #%d" % (op, arr, a, sh)] + self.wvec(names[0], 16)
            if m in (A.ARM_INS_VQSHRUN, A.ARM_INS_VQRSHRUN):   # signed source, unsigned narrowed result
                op = "sqshrun" if m == A.ARM_INS_VQSHRUN else "sqrshrun"
                return l1 + ["%s v16.%s, %s, #%d" % (op, ARR[("d", es // 2)], a, sh)] + self.wvec(names[0], 16)
            if m == A.ARM_INS_VSRA:
                l0, d = self.rvec(names[0], 19, es)
                return l0 + l1 + ["mov v16.16b, %s" % (d.split(".")[0] + ".16b"),
                                  "%s v16.%s, %s, #%d" % ("ssra" if sg else "usra", arr, a, sh)] + self.wvec(names[0], 16)
            if m == A.ARM_INS_VSHLL:     # by the full lane width it is shll (sign does not matter then)
                op = "shll" if sh == es else ("sshll" if sg else "ushll")
                return l1 + ["%s v16.%s, %s, #%d" % (op, ARR[("q", es * 2)], a, sh)] + \
                    self.wvec(names[0], 16)
            op = {A.ARM_INS_VSHRN: "shrn", A.ARM_INS_VRSHRN: "rshrn", A.ARM_INS_VQSHRN: "sqshrn" if sg else "uqshrn",
                  A.ARM_INS_VQRSHRN: "sqrshrn" if sg else "uqrshrn"}[m]
            return l1 + ["%s v16.%s, %s, #%d" % (op, ARR[("d", es // 2)], a, sh)] + self.wvec(names[0], 16)
        if m in (A.ARM_INS_VMULL, A.ARM_INS_VMLAL, A.ARM_INS_VMLSL, A.ARM_INS_VADDL, A.ARM_INS_VSUBL,
                 A.ARM_INS_VADDW, A.ARM_INS_VSUBW, A.ARM_INS_VABDL, A.ARM_INS_VQDMULL):
            u = "s" if sg or dt.startswith("i") and m == A.ARM_INS_VQDMULL else "u"
            if dt.startswith("p"):
                raise Unsupported("polynomial multiply")
            wide = ARR[("q", es * 2)]
            nar = ARR[("d", es)]
            if m in (A.ARM_INS_VADDW, A.ARM_INS_VSUBW):
                l1, a = self.rvec(names[1], 17, es * 2)
                l2, b = self.rvec(names[2], 18, es)
                op = u + ("addw" if m == A.ARM_INS_VADDW else "subw")
                return l1 + l2 + ["%s v16.%s, %s, %s" % (op, wide, a, b)] + self.wvec(names[0], 16)
            l1, a = self.rvec(names[1], 17, es)
            if scalar_idx is not None:
                k2, n2 = kind(names[2])
                v2, _, half = loc(k2, n2)
                b = "%s.%s[%d]" % (v2, LANE[es], half * (64 // es) + scalar_idx)
                l2 = []
            else:
                l2, b = self.rvec(names[2], 18, es)
            op = {A.ARM_INS_VMULL: u + "mull", A.ARM_INS_VMLAL: u + "mlal", A.ARM_INS_VMLSL: u + "mlsl",
                  A.ARM_INS_VADDL: u + "addl", A.ARM_INS_VSUBL: u + "subl", A.ARM_INS_VABDL: u + "abdl",
                  A.ARM_INS_VQDMULL: "sqdmull"}[m]
            pre = []
            if m in (A.ARM_INS_VMLAL, A.ARM_INS_VMLSL):
                l0, d = self.rvec(names[0], 19, es * 2)
                pre = l0 + ["mov v16.16b, %s" % (d.split(".")[0] + ".16b")]
            return pre + l1 + l2 + ["%s v16.%s, %s, %s" % (op, wide, a, b)] + self.wvec(names[0], 16)
        if m == A.ARM_INS_VCVT and sorted(dts[:2]) == ["f16", "f32"]:   # half precision: narrow or widen
            if dts[0] == "f16":
                l1, a = self.rvec(names[1], 17, 32)
                return l1 + ["fcvtn v16.4h, %s" % a] + self.wvec(names[0], 16)
            l1, a = self.rvec(names[1], 17, 16)
            return l1 + ["fcvtl v16.4s, %s" % a] + self.wvec(names[0], 16)
        if m == A.ARM_INS_VCVT:   # vector float <-> int (toward zero), optional fixed-point bits
            to, fr = dts[0], dts[1]
            fbits = [o.imm for o in ops if o.type == A.ARM_OP_IMM]
            fb = ", #%d" % fbits[0] if fbits and fbits[0] else ""
            l1, a = self.rvec(names[1], 17, 32)
            a32 = ARR[(width, 32)]
            if fr.startswith("f"):
                op = "fcvtzs" if to.startswith("s") else "fcvtzu"
            else:
                op = "scvtf" if fr.startswith("s") else "ucvtf"
            return l1 + ["%s v16.%s, %s%s" % (op, a32, a, fb)] + self.wvec(names[0], 16)
        if m in (A.ARM_INS_VREV16, A.ARM_INS_VREV32, A.ARM_INS_VREV64):
            l1, a = self.rvec(names[1], 17, es)
            op = {A.ARM_INS_VREV16: "rev16", A.ARM_INS_VREV32: "rev32", A.ARM_INS_VREV64: "rev64"}[m]
            return l1 + ["%s v16.%s, %s" % (op, arr, a)] + self.wvec(names[0], 16)
        if m in (A.ARM_INS_VZIP, A.ARM_INS_VUZP, A.ARM_INS_VTRN):
            # both registers change: d = first halves, m = second halves
            la, a = self.rvec(names[0], 17, es)
            lb, b = self.rvec(names[1], 18, es)
            p1, p2 = {A.ARM_INS_VZIP: ("zip1", "zip2"), A.ARM_INS_VUZP: ("uzp1", "uzp2"),
                      A.ARM_INS_VTRN: ("trn1", "trn2")}[m]
            if m == A.ARM_INS_VZIP and not q:   # 64-bit: zip1 of the halves gives both results in one 128-bit vector
                return la + lb + ["zip1 v16.%s, %s, %s" % (ARR[("q", es)], a.replace(arr, ARR[("q", es)]),
                                                         b.replace(arr, ARR[("q", es)])),
                                  "mov v20.d[0], v16.d[1]"] + self.wvec(names[0], 16) + self.wvec(names[1], 20)
            if m == A.ARM_INS_VUZP and not q:
                return la + lb + ["mov v21.d[0], %s" % (a.split(".")[0] + ".d[0]"),
                                  "mov v21.d[1], %s" % (b.split(".")[0] + ".d[0]"),
                                  "uzp1 v16.%s, v21.%s, v21.%s" % (arr, arr, arr),
                                  "uzp2 v20.%s, v21.%s, v21.%s" % (arr, arr, arr)] + \
                    self.wvec(names[0], 16) + self.wvec(names[1], 20)
            return la + lb + ["%s v16.%s, %s, %s" % (p1, arr, a, b), "%s v20.%s, %s, %s" % (p2, arr, a, b)] + \
                self.wvec(names[0], 16) + self.wvec(names[1], 20)
        if m == A.ARM_INS_VSWP:
            la, a = self.rvec(names[0], 17, 64)
            lb, b = self.rvec(names[1], 18, 64)
            return la + lb + ["mov v16.16b, %s" % (b.split(".")[0] + ".16b"),
                              "mov v20.16b, %s" % (a.split(".")[0] + ".16b")] + \
                self.wvec(names[0], 16) + self.wvec(names[1], 20)
        if m in (A.ARM_INS_VTBL, A.ARM_INS_VTBX):
            tab = names[1:-1]
            if len(tab) > 4:
                raise Unsupported("vtbl")
            L = ["movi v21.16b, #0", "movi v22.16b, #0"]
            for j, r in enumerate(tab):   # pack the table d registers into v21, v22
                rl, src = self.rvec(r, 17, 64)
                L += rl + ["mov v%d.d[%d], %s" % (21 + j // 2, j % 2, src.split(".")[0] + ".d[0]")]
            li, ix = self.rvec(names[-1], 18, 8)
            ntab = (len(tab) + 1) // 2
            regs_ = ", ".join("v%d.16b" % (21 + k) for k in range(ntab))
            if m == A.ARM_INS_VTBX:
                l0, d = self.rvec(names[0], 19, 8)
                L += l0 + ["mov v16.8b, %s" % d]
                return L + li + ["tbx v16.8b, {%s}, %s" % (regs_, ix)] + self.wvec(names[0], 16)
            return L + li + ["tbl v16.8b, {%s}, %s" % (regs_, ix)] + self.wvec(names[0], 16)
        raise Unsupported(i.mnemonic + " " + i.op_str)
