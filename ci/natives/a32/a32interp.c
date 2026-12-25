// a32: an interpreter for 32-bit ARM code that exists only at run time. Everything in the app's libraries was
// recompiled ahead of time, but a JIT (Mono, which Unity's older games script in) writes new ARM code into memory as
// the game runs, and even its interpreter mode makes small trampolines that way. When the dispatcher meets a guest
// address with no recompiled code (a32rt.S, a32_not_found), it saves the guest's registers into the context and calls
// a32_interp, which runs ARM-mode instructions one at a time until the guest reaches code that was recompiled (or an
// import, or the exit), and hands that address back. Covered: what Mono's ARM back end emits: data processing with
// every shift form and condition, MOVW/MOVT, multiplies and divides, loads and stores of every size and addressing
// mode, LDM/STM, branches and interworking, exclusives, bit-field and extend instructions, CLZ/REV, VFP arithmetic,
// compares, conversions and moves, VLDR/VSTR/VLDM/VSTM, VMRS/VMSR, and the thread pointer read (MRC p15).
#include <math.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "a32rt.h"

#define THUNK_BASE 0xFFFE0000u
#define EXIT_MARK 0xFFFFFFF0u
extern uint32_t a32_table[];          // pairs (guest address, host offset), sorted by guest address
extern uint32_t a32_table_n;

int a32_has_code(uint32_t pc) {
    pc &= ~1u;
    uint32_t lo = 0, hi = a32_table_n;
    while (lo < hi) {
        uint32_t mid = (lo + hi) / 2, g = a32_table[2 * mid];
        if (g == pc) return 1;
        if (g < pc) lo = mid + 1; else hi = mid;
    }
    return 0;
}

struct st { struct a32ctx *c; uint32_t r[16], f; uint8_t *v;
             uint32_t ex_addr; int ex_size; uint64_t ex_val; };   // the exclusive monitor: LDREX's address, size, value
#define MEM(a) (s->c->window + (uint32_t)(a))
static uint32_t ld32(struct st *s, uint32_t a) { uint32_t v; memcpy(&v, MEM(a), 4); return v; }
static uint16_t ld16(struct st *s, uint32_t a) { uint16_t v; memcpy(&v, MEM(a), 2); return v; }
static void st32(struct st *s, uint32_t a, uint32_t v) { memcpy(MEM(a), &v, 4); }
static void st16(struct st *s, uint32_t a, uint16_t v) { memcpy(MEM(a), &v, 2); }
// guest d<n> = host v<n/2> half n%2; s<n> = word n of the same block
static double getd(struct st *s, int n) { double d; memcpy(&d, s->v + 8 * n, 8); return d; }
static void setd(struct st *s, int n, double d) { memcpy(s->v + 8 * n, &d, 8); }
static float getf(struct st *s, int n) { float f; memcpy(&f, s->v + 4 * n, 4); return f; }
static void setf(struct st *s, int n, float f) { memcpy(s->v + 4 * n, &f, 4); }
static uint32_t sgetw(struct st *s, int n) { uint32_t w; memcpy(&w, s->v + 4 * n, 4); return w; }
static void ssetw(struct st *s, int n, uint32_t w) { memcpy(s->v + 4 * n, &w, 4); }

#define FN 0x80000000u
#define FZ 0x40000000u
#define FC 0x20000000u
#define FV 0x10000000u
static int cond(uint32_t cc, uint32_t f) {
    int n = !!(f & FN), z = !!(f & FZ), c = !!(f & FC), v = !!(f & FV), r;
    switch (cc >> 1) {
        case 0: r = z; break; case 1: r = c; break; case 2: r = n; break; case 3: r = v; break;
        case 4: r = c && !z; break; case 5: r = n == v; break; case 6: r = !z && n == v; break; default: return 1;
    }
    return (cc & 1) ? !r : r;
}
static void nz(struct st *s, uint32_t r) { s->f = (s->f & ~(FN | FZ)) | (r & FN) | (r ? 0 : FZ); }
static void setc(struct st *s, int c) { s->f = c ? s->f | FC : s->f & ~FC; }
static void setv(struct st *s, int v) { s->f = v ? s->f | FV : s->f & ~FV; }
static uint32_t addc(struct st *s, uint32_t a, uint32_t b, int cin, int setflags) {
    uint64_t u = (uint64_t)a + b + (uint32_t)cin; uint32_t r = (uint32_t)u;
    if (setflags) { nz(s, r); setc(s, (int)(u >> 32)); setv(s, (int)((~(a ^ b) & (a ^ r)) >> 31)); }
    return r;
}
static uint32_t shift(uint32_t v, int type, int amt, int cin, int *cout) {   // amt already decoded (32 for LSR/ASR #0)
    *cout = cin;
    switch (type) {
        case 0: if (!amt) return v; if (amt < 32) { *cout = (v >> (32 - amt)) & 1; return v << amt; } *cout = amt == 32 ? (int)(v & 1) : 0; return 0;
        case 1: if (!amt) return v; if (amt < 32) { *cout = (v >> (amt - 1)) & 1; return v >> amt; } *cout = amt == 32 ? (int)(v >> 31) : 0; return 0;
        case 2: if (!amt) return v; if (amt < 32) { *cout = (v >> (amt - 1)) & 1; return (uint32_t)((int32_t)v >> amt); } *cout = (int)(v >> 31); return (uint32_t)((int32_t)v >> 31);
        default: if (!amt) return v; amt &= 31; if (!amt) { *cout = (int)(v >> 31); return v; } *cout = (v >> (amt - 1)) & 1; return (v >> amt) | (v << (32 - amt));
    }
}
static uint32_t rrx(uint32_t v, int cin, int *cout) { *cout = v & 1; return (v >> 1) | ((uint32_t)cin << 31); }
static uint32_t die_entry, die_lr;
static void die(struct st *s, uint32_t pc, uint32_t i, const char *why) {
    fprintf(stderr, "a32 interp: %s at guest %#x (instruction %08x; entered at %#x, return address %#x, lr now %#x)\n", why, pc, i, die_entry, die_lr, s->r[14]); abort();
}
// the operand of a data-processing or load/store register form
static uint32_t opnd_reg(struct st *s, uint32_t i, int *cout) {
    uint32_t rm = s->r[i & 15]; int type = (i >> 5) & 3, cin = !!(s->f & FC);
    if (i & 0x10) {                                       // by a register
        int amt = s->r[(i >> 8) & 15] & 0xFF;
        if ((i & 15) == 15) rm += 4;                      // pc reads 12 ahead in this form
        if (!amt) { *cout = cin; return rm; }
        if (type == 3) { *cout = cin; uint32_t r = rm; int a = amt & 31; if (!a) { *cout = (int)(rm >> 31); return rm; } return shift(r, 3, a, cin, cout); }
        return shift(rm, type, amt, cin, cout);
    }
    int amt = (i >> 7) & 31;
    if (type == 3 && !amt) return rrx(rm, cin, cout);
    if ((type == 1 || type == 2) && !amt) amt = 32;
    return shift(rm, type, amt, cin, cout);
}
static uint32_t ror_imm(uint32_t i, int cin, int *cout) {
    uint32_t v = i & 0xFF; int rot = ((i >> 8) & 15) * 2;
    if (!rot) { *cout = cin; return v; }
    v = (v >> rot) | (v << (32 - rot)); *cout = (int)(v >> 31); return v;
}
static void writepc(struct st *s, uint32_t v, uint32_t *next) { *next = v; }   // interworking: bit 0 kept, the dispatcher reads it

static uint32_t interp_one(struct st *s, uint32_t pc, uint32_t i);

static unsigned long long interp_count; static int trace = -1;
static void report(void) { fprintf(stderr, "a32 interp: %llu instructions of run-time code interpreted\n", interp_count); }
struct a32_libinfo_t { const char *name, *soname; uint32_t lo, hi, exidx, exidx_n, exp_first, exp_end; };
int a32_lib_of(uint32_t addr); const struct a32_libinfo_t *a32_lib(uint32_t i);
static void where(char *b, size_t n, uint32_t a) {
    int l = a32_lib_of(a & ~1u);
    if (l >= 0) snprintf(b, n, "%s+%#x", a32_lib((uint32_t)l)->name, (a & ~1u) - a32_lib((uint32_t)l)->lo); else snprintf(b, n, "%#x", a);
}
static __thread struct st *interp_cur;   // the run-time code this thread is interpreting, for crash reports
// for a signal that lands while this thread interprets: the guest registers the interpreter holds (ctx->r is stale
// then: its sp sat above the interpreted code's live frames, so a guest handler's frame went over them)
int a32_interp_state(uint32_t *gr, uint32_t *gpc) {
    struct st *s = interp_cur;
    if (!s) return 0;
    memcpy(gr, s->r, 15 * 4); *gpc = s->r[15] - 8;
    return 1;
}
uint32_t a32_interp(struct a32ctx *c, uint32_t pc) {
    struct st S, *s = &S;
    struct st *outer = interp_cur;
    if (trace < 0) { trace = getenv("A32_INTERP_TRACE") != NULL; if (trace) atexit(report); }
    s->c = c; memcpy(s->r, c->r, 15 * 4); s->f = (uint32_t)c->nzcv; s->v = c->vregs; s->ex_size = 0;
    {   // where the guest came from, for the reports below
        char a[96], l[96]; where(a, sizeof a, pc); where(l, sizeof l, c->r[14]);
        int inlib = a32_lib_of(pc & ~1u) >= 0;
        if ((inlib && (pc & 1)) || pc < 0x01000000u) {   // Thumb code the recompiler missed, or a bad pointer
            fprintf(stderr, "a32: a jump to %s, where nothing was recompiled (return address %s; r0-r3 %#x %#x %#x %#x, sp %#x)\n",
                    a, l, c->r[0], c->r[1], c->r[2], c->r[3], c->r[13]);
            abort();
        }
        if (inlib) {   // ARM code in a library that the recompiler didn't reach: interpreted from the library's own bytes
            static uint32_t seen[64]; static int nseen;
            int k, known = 0;
            for (k = 0; k < nseen && k < 64; k++) known |= seen[k] == pc;
            if (!known && nseen < 64) {
                seen[nseen++] = pc;
                fprintf(stderr, "a32: interpreting %s, which the recompiler missed (return address %s)%s\n", a, l,
                        nseen == 64 ? "; no more of these reported" : "");
            }
        }
        die_entry = pc; die_lr = c->r[14];
        if (trace) fprintf(stderr, "a32 interp: entering run-time code at %s (return address %s)\n", a, l);
    }
    if (pc & 1) die(s, pc, 0, "Thumb code made at run time is not interpreted yet");
    s->r[15] = pc + 8; interp_cur = s;
    for (unsigned long n = 0;; n++) {
        if (n && ((pc & ~1u) >= THUNK_BASE || a32_has_code(pc))) break;
        if (pc & 1) die(s, pc, 0, "a branch into Thumb code made at run time");
        uint32_t i = ld32(s, pc);
        s->r[15] = pc + 8;
        pc = interp_one(s, pc, i);
        if (trace) __atomic_fetch_add(&interp_count, 1, __ATOMIC_RELAXED);
    }
    interp_cur = outer;
    memcpy(c->r, s->r, 15 * 4); c->r[13] = s->r[13]; c->nzcv = s->f & 0xF0000000u;
    return pc;
}

static uint32_t vfp(struct st *s, uint32_t pc, uint32_t i);
static uint32_t interp_one(struct st *s, uint32_t pc, uint32_t i) {
    uint32_t next = pc + 4, cc = i >> 28;
    uint32_t *r = s->r;
    if (cc == 15) {                                       // unconditional space
        if ((i & 0xFE000000) == 0xFA000000) {             // BLX imm: to Thumb
            int32_t off = ((int32_t)(i << 8) >> 6) | ((i >> 23) & 2);
            r[14] = pc + 4; return (pc + 8 + (uint32_t)off) | 1;
        }
        if ((i & 0xFFF00000) == 0xF5700000) {             // DMB/DSB/ISB/CLREX: other cores see the order (a real Mac runs
            if ((i & 0xF0) == 0x10) s->ex_size = 0;       // the threads at once, as a phone does)
            else __atomic_thread_fence(__ATOMIC_SEQ_CST);
            return next;
        }
        if ((i & 0xFD70F000) == 0xF550F000 || (i & 0xFF70F000) == 0xF650F000) return next;   // PLD/PLI
        die(s, pc, i, "an unconditional instruction (NEON?) not interpreted");
    }
    if (cc != 14 && !cond(cc, s->f)) return next;
    uint32_t op = (i >> 25) & 7;
    int cout;
    switch (op) {
    case 0: case 1: {
        if (op == 0) {
            if ((i & 0x0FFFFFD0) == 0x012FFF10) { uint32_t t = r[i & 15]; if (i & 0x20) r[14] = pc + 4; return t; }   // BX / BLX reg
            if ((i & 0x0FFF0FF0) == 0x016F0F10) { uint32_t v = r[i & 15]; r[(i >> 12) & 15] = v ? (uint32_t)__builtin_clz(v) : 32; return next; }
            if ((i & 0x0FBF0FFF) == 0x010F0000) { r[(i >> 12) & 15] = s->f & 0xF0000000u; return next; }          // MRS
            if ((i & 0x0FB0FFF0) == 0x0120F000) { if (i & 0x80000) s->f = r[i & 15] & 0xF0000000u; return next; }  // MSR reg (flags)
            if ((i & 0x0F0000F0) == 0x00000090) {         // multiplies
                uint32_t rd = (i >> 16) & 15, rn = (i >> 12) & 15, rs = (i >> 8) & 15, rm = i & 15, k = (i >> 21) & 15;
                int S = (i >> 20) & 1;
                if (k == 0 || k == 1) { uint32_t v = r[rm] * r[rs] + (k ? r[rn] : 0); r[rd] = v; if (S) nz(s, v); return next; }
                if (k == 3) { r[rd] = r[rn] - r[rm] * r[rs]; return next; }                                     // MLS
                if (k >= 4) {
                    uint64_t v;
                    if (k & 2) v = (uint64_t)((int64_t)(int32_t)r[rm] * (int32_t)r[rs]); else v = (uint64_t)r[rm] * r[rs];
                    if (k & 1) v += (uint64_t)r[rn] | (uint64_t)r[rd] << 32;
                    r[rn] = (uint32_t)v; r[rd] = (uint32_t)(v >> 32);
                    if (S) { s->f = (s->f & ~(FN | FZ)) | ((uint32_t)(v >> 32) & FN) | (v ? 0 : FZ); }
                    return next;
                }
                die(s, pc, i, "multiply form");
            }
            if ((i & 0x0F8000F0) == 0x01800090 && ((i >> 8) & 15) == 15) {   // LDREX/STREX (word, double, byte, half)
                uint32_t rn = (i >> 16) & 15, rd = (i >> 12) & 15, rt = i & 15, k = (i >> 21) & 3, L = (i >> 20) & 1;
                // a plain load and a store that always succeeded lost other threads' updates between them (Mono's
                // Interlocked and lock code, run here, on a Mac's cores at once, Dec 25): LDREX keeps what it read,
                // and STREX is a compare-and-swap against it, so it fails if another thread stored there meanwhile
                uint32_t a = r[rn]; int size = k == 0 ? 4 : k == 1 ? 8 : k == 2 ? 1 : 2;
                void *p = MEM(a);
                if (L) {
                    uint64_t v;
                    if (size == 4) v = __atomic_load_n((uint32_t *)p, __ATOMIC_SEQ_CST);
                    else if (size == 8) v = __atomic_load_n((uint64_t *)p, __ATOMIC_SEQ_CST);
                    else if (size == 1) v = __atomic_load_n((uint8_t *)p, __ATOMIC_SEQ_CST);
                    else v = __atomic_load_n((uint16_t *)p, __ATOMIC_SEQ_CST);
                    if (size == 8) { r[rd] = (uint32_t)v; r[rd + 1] = (uint32_t)(v >> 32); } else r[rd] = (uint32_t)v;
                    s->ex_addr = a; s->ex_size = size; s->ex_val = v;
                } else {
                    int ok = 0;
                    if (s->ex_size == size && s->ex_addr == a) {
                        if (size == 4) { uint32_t e = (uint32_t)s->ex_val; ok = __atomic_compare_exchange_n((uint32_t *)p, &e, r[rt], 0, __ATOMIC_SEQ_CST, __ATOMIC_SEQ_CST); }
                        else if (size == 8) { uint64_t e = s->ex_val, n = r[rt] | (uint64_t)r[rt + 1] << 32; ok = __atomic_compare_exchange_n((uint64_t *)p, &e, n, 0, __ATOMIC_SEQ_CST, __ATOMIC_SEQ_CST); }
                        else if (size == 1) { uint8_t e = (uint8_t)s->ex_val; ok = __atomic_compare_exchange_n((uint8_t *)p, &e, (uint8_t)r[rt], 0, __ATOMIC_SEQ_CST, __ATOMIC_SEQ_CST); }
                        else { uint16_t e = (uint16_t)s->ex_val; ok = __atomic_compare_exchange_n((uint16_t *)p, &e, (uint16_t)r[rt], 0, __ATOMIC_SEQ_CST, __ATOMIC_SEQ_CST); }
                    }
                    s->ex_size = 0;
                    r[rd] = ok ? 0 : 1;
                }
                return next;
            }
            if ((i & 0x0E000090) == 0x00000090 && (i & 0x60)) {   // halfword, signed byte, doubleword
                uint32_t P = (i >> 24) & 1, U = (i >> 23) & 1, I = (i >> 22) & 1, W = (i >> 21) & 1, L = (i >> 20) & 1;
                uint32_t rn = (i >> 16) & 15, rt = (i >> 12) & 15, sh = (i >> 5) & 3;
                uint32_t off = I ? (((i >> 4) & 0xF0) | (i & 15)) : r[i & 15];
                uint32_t base = rn == 15 ? (r[15] & ~3u) : r[rn], addr = U ? base + off : base - off, a = P ? addr : base;
                if (sh == 1) { if (L) r[rt] = ld16(s, a); else st16(s, a, (uint16_t)r[rt]); }
                else if (sh == 2) { if (L) r[rt] = (uint32_t)(int32_t)(int8_t)*MEM(a); else { r[rt] = ld32(s, a); r[rt + 1] = ld32(s, a + 4); } }
                else { if (L) r[rt] = (uint32_t)(int32_t)(int16_t)ld16(s, a); else { st32(s, a, r[rt]); st32(s, a + 4, r[rt + 1]); } }
                if (!P || W) r[rn] = addr;
                return next;
            }
        } else {
            if ((i & 0x0FB00000) == 0x03000000) { uint32_t imm = ((i >> 4) & 0xF000) | (i & 0xFFF), rd = (i >> 12) & 15;   // MOVW / MOVT
                r[rd] = (i & 0x00400000) ? (r[rd] & 0xFFFF) | imm << 16 : imm; return next; }
            if ((i & 0x0FB0F000) == 0x0320F000) { if ((i & 0x000F0000) && (i & 0x80000)) s->f = ror_imm(i, 0, &cout) & 0xF0000000u; return next; }   // MSR imm / hints
        }
        uint32_t opc = (i >> 21) & 15, S = (i >> 20) & 1, rn = (i >> 16) & 15, rd = (i >> 12) & 15;
        int cin = !!(s->f & FC);
        uint32_t b = op == 1 ? ror_imm(i, cin, &cout) : opnd_reg(s, i, &cout);
        uint32_t a = r[rn];
        if (rn == 15 && op == 0 && (i & 0x10)) a += 4;
        uint32_t res = 0; int logic = 0, wr = 1;
        switch (opc) {
            case 0: res = a & b; logic = 1; break;
            case 1: res = a ^ b; logic = 1; break;
            case 2: res = addc(s, a, ~b, 1, S); break;
            case 3: res = addc(s, b, ~a, 1, S); break;
            case 4: res = addc(s, a, b, 0, S); break;
            case 5: res = addc(s, a, b, cin, S); break;
            case 6: res = addc(s, a, ~b, cin, S); break;
            case 7: res = addc(s, b, ~a, cin, S); break;
            case 8: res = a & b; logic = 1; wr = 0; break;
            case 9: res = a ^ b; logic = 1; wr = 0; break;
            case 10: res = addc(s, a, ~b, 1, 1); wr = 0; break;
            case 11: res = addc(s, a, b, 0, 1); wr = 0; break;
            case 12: res = a | b; logic = 1; break;
            case 13: res = b; logic = 1; break;
            case 14: res = a & ~b; logic = 1; break;
            case 15: res = ~b; logic = 1; break;
        }
        if (logic && (S || !wr)) { nz(s, res); setc(s, cout); }
        if (wr) { if (rd == 15) { writepc(s, res, &next); return next; } r[rd] = res; }
        return next;
    }
    case 2: case 3: {
        if (op == 3 && (i & 0x10)) {                       // media instructions
            uint32_t rd = (i >> 12) & 15, rm = i & 15, rn = (i >> 16) & 15;
            if ((i & 0x0F8000F0) == 0x06800070 && (i & 0x00300000)) {   // the extends (bits 22-20: which one)
                uint32_t k = (i >> 20) & 7, rot = ((i >> 10) & 3) * 8, v = r[rm];   // SXTB/SXTH/UXTB/UXTH (+ add forms)
                v = rot ? (v >> rot) | (v << (32 - rot)) : v;
                uint32_t e;
                switch (k) { case 2: e = (uint32_t)(int32_t)(int8_t)v; break; case 3: e = (uint32_t)(int32_t)(int16_t)v; break;
                             case 6: e = v & 0xFF; break; case 7: e = v & 0xFFFF; break; default: die(s, pc, i, "extend form"); e = 0; }
                r[rd] = rn == 15 ? e : r[rn] + e; return next;
            }
            if ((i & 0x0FFF0FF0) == 0x06BF0F30) { r[rd] = __builtin_bswap32(r[rm]); return next; }                    // REV
            if ((i & 0x0FFF0FF0) == 0x06BF0FB0) { uint32_t v = r[rm]; r[rd] = ((v & 0x00FF00FF) << 8) | ((v >> 8) & 0x00FF00FF); return next; }   // REV16
            if ((i & 0x0FFF0FF0) == 0x06FF0FB0) { uint32_t v = r[rm]; r[rd] = (uint32_t)(int32_t)(int16_t)(((v & 0xFF) << 8) | ((v >> 8) & 0xFF)); return next; }   // REVSH
            if ((i & 0x0FA00070) == 0x07A00050) {          // UBFX / SBFX
                uint32_t lsb = (i >> 7) & 31, w = ((i >> 16) & 31) + 1, v = r[rm] >> lsb;
                if (w < 32) { v &= (1u << w) - 1; if (!(i & 0x00400000) && (v >> (w - 1)) & 1) v |= ~((1u << w) - 1); }
                r[rd] = v; return next;
            }
            if ((i & 0x0FE00070) == 0x07C00010) {          // BFI / BFC
                uint32_t lsb = (i >> 7) & 31, msb = (i >> 16) & 31;
                if (msb >= lsb) { uint32_t w = msb - lsb + 1, mask = (w == 32 ? 0xFFFFFFFFu : ((1u << w) - 1)) << lsb;
                    uint32_t src = rm == 15 ? 0 : r[rm] << lsb; r[rd] = (r[rd] & ~mask) | (src & mask); }
                return next;
            }
            if ((i & 0x0FF0F0F0) == 0x0710F010) { int32_t a = (int32_t)r[rm], b = (int32_t)r[(i >> 8) & 15]; r[rn] = (uint32_t)(b == 0 ? 0 : (a == INT32_MIN && b == -1) ? a : a / b); return next; }   // SDIV
            if ((i & 0x0FF0F0F0) == 0x0730F010) { uint32_t a = r[rm], b = r[(i >> 8) & 15]; r[rn] = b ? a / b : 0; return next; }   // UDIV
            die(s, pc, i, "media instruction not interpreted");
        }
        uint32_t P = (i >> 24) & 1, U = (i >> 23) & 1, B = (i >> 22) & 1, W = (i >> 21) & 1, L = (i >> 20) & 1;
        uint32_t rn = (i >> 16) & 15, rt = (i >> 12) & 15;
        uint32_t off = op == 2 ? (i & 0xFFF) : opnd_reg(s, i & ~0x10u, &cout);
        uint32_t base = rn == 15 ? (r[15] & ~3u) : r[rn], addr = U ? base + off : base - off, a = P ? addr : base;
        if (L) { uint32_t v = B ? *MEM(a) : ld32(s, a); if (!P || W) r[rn] = addr; if (rt == 15) return v; r[rt] = v; }
        else { uint32_t v = rt == 15 ? pc + 8 : r[rt]; if (B) *MEM(a) = (uint8_t)v; else st32(s, a, v); if (!P || W) r[rn] = addr; }
        return next;
    }
    case 4: {                                              // LDM / STM
        uint32_t P = (i >> 24) & 1, U = (i >> 23) & 1, W = (i >> 21) & 1, L = (i >> 20) & 1, rn = (i >> 16) & 15, list = i & 0xFFFF;
        uint32_t n = (uint32_t)__builtin_popcount(list), base = r[rn];
        uint32_t a = U ? (P ? base + 4 : base) : (P ? base - 4 * n : base - 4 * n + 4);
        uint32_t wb = U ? base + 4 * n : base - 4 * n, newpc = 0; int topc = 0;
        for (int k = 0; k < 16; k++) if (list & (1u << k)) {
            if (L) { uint32_t v = ld32(s, a); if (k == 15) { newpc = v; topc = 1; } else r[k] = v; }
            else st32(s, a, k == 15 ? pc + 8 : r[k]);
            a += 4;
        }
        if (W && !(L && (list & (1u << rn)))) r[rn] = wb;
        return topc ? newpc : next;
    }
    case 5: {                                              // B / BL
        int32_t off = (int32_t)(i << 8) >> 6;
        if (i & 0x01000000) r[14] = pc + 4;
        return pc + 8 + (uint32_t)off;
    }
    default:
        if ((i & 0x0F000000) == 0x0F000000) die(s, pc, i, "a system call in code made at run time");
        if ((i & 0x0FFF0FFF) == 0x0E1D0F70) { r[(i >> 12) & 15] = s->c->tp; return next; }       // MRC p15: thread pointer
        if (((i >> 8) & 0xE) == 0xA) return vfp(s, pc, i);
        die(s, pc, i, "coprocessor instruction not interpreted");
    }
    return next;
}

// ---------------- VFP ----------------
static void fcmp(struct st *s, double a, double b) {
    uint32_t f = isnan(a) || isnan(b) ? (FC | FV) : a == b ? (FZ | FC) : a < b ? FN : FC;
    s->c->fpscr_flags = f;
}
static uint32_t vfp(struct st *s, uint32_t pc, uint32_t i) {
    uint32_t next = pc + 4, *r = s->r;
    int dbl = (i >> 8) & 1;
    uint32_t D = (i >> 22) & 1, Vd = (i >> 12) & 15, N = (i >> 7) & 1, Vn = (i >> 16) & 15, M = (i >> 5) & 1, Vm = i & 15;
    int d = dbl ? (int)(D << 4 | Vd) : (int)(Vd << 1 | D), n = dbl ? (int)(N << 4 | Vn) : (int)(Vn << 1 | N), m = dbl ? (int)(M << 4 | Vm) : (int)(Vm << 1 | M);
    if ((i & 0x0E000000) == 0x0C000000) {                  // loads, stores and two-register moves
        if ((i & 0x0FE00FD0) == 0x0C400B10) { int dm = (int)(M << 4 | Vm); uint32_t rt = (i >> 12) & 15, rt2 = (i >> 16) & 15;   // VMOV r, r <-> d
            if (i & 0x100000) { r[rt] = sgetw(s, 2 * dm); r[rt2] = sgetw(s, 2 * dm + 1); } else { ssetw(s, 2 * dm, r[rt]); ssetw(s, 2 * dm + 1, r[rt2]); } return next; }
        if ((i & 0x0FE00FD0) == 0x0C400A10) { int sm = (int)(Vm << 1 | M); uint32_t rt = (i >> 12) & 15, rt2 = (i >> 16) & 15;   // VMOV r, r <-> s, s
            if (i & 0x100000) { r[rt] = sgetw(s, sm); r[rt2] = sgetw(s, sm + 1); } else { ssetw(s, sm, r[rt]); ssetw(s, sm + 1, r[rt2]); } return next; }
        uint32_t P = (i >> 24) & 1, U = (i >> 23) & 1, W = (i >> 21) & 1, L = (i >> 20) & 1, rn = (i >> 16) & 15, imm = (i & 0xFF) * 4;
        uint32_t base = rn == 15 ? (r[15] & ~3u) : r[rn];
        if (P && !W) {                                     // VLDR / VSTR
            uint32_t a = U ? base + imm : base - imm;
            if (dbl) { if (L) { ssetw(s, 2 * d, ld32(s, a)); ssetw(s, 2 * d + 1, ld32(s, a + 4)); } else { st32(s, a, sgetw(s, 2 * d)); st32(s, a + 4, sgetw(s, 2 * d + 1)); } }
            else { if (L) ssetw(s, d, ld32(s, a)); else st32(s, a, sgetw(s, d)); }
            return next;
        }
        uint32_t words = i & 0xFF, a = U ? base : base - imm;   // VLDM / VSTM (IA, DB with writeback)
        int first = dbl ? 2 * d : d;
        if (dbl && (i & 1)) words--;                       // FLDMX/FSTMX: an odd count, the last word is format data
        for (uint32_t k = 0; k < words; k++) { if (L) ssetw(s, first + (int)k, ld32(s, a + 4 * k)); else st32(s, a + 4 * k, sgetw(s, first + (int)k)); }
        if (W) r[rn] = U ? base + imm : base - imm;
        return next;
    }
    if ((i & 0x0F000010) == 0x0E000010) {                  // register transfers
        if ((i & 0x0FFF0FFF) == 0x0EF10A10) { uint32_t rt = (i >> 12) & 15;   // VMRS
            if (rt == 15) s->f = (s->f & 0x0FFFFFFFu) | (s->c->fpscr_flags & 0xF0000000u); else r[rt] = s->c->fpscr_flags | s->c->fpscr_ctrl; return next; }
        if ((i & 0x0FFF0FFF) == 0x0EE10A10) { s->c->fpscr_ctrl = r[(i >> 12) & 15] & 0x0FFFFFFFu; return next; }   // VMSR
        if ((i & 0x0FE00F7F) == 0x0E000A10) { int sn = (int)(Vn << 1 | N); uint32_t rt = (i >> 12) & 15;   // VMOV s <-> r
            if (i & 0x100000) r[rt] = sgetw(s, sn); else ssetw(s, sn, r[rt]); return next; }
        if ((i & 0x0F900F1F) == 0x0E000B10) { int dn = (int)(N << 4 | Vn); ssetw(s, 2 * dn + (int)((i >> 21) & 1), r[(i >> 12) & 15]); return next; }   // VMOV.32 d[x], r
        if ((i & 0x0F900F1F) == 0x0E100B10) { int dn = (int)(N << 4 | Vn); r[(i >> 12) & 15] = sgetw(s, 2 * dn + (int)((i >> 21) & 1)); return next; }   // VMOV.32 r, d[x]
        die(s, pc, i, "VFP transfer not interpreted");
    }
    uint32_t opc1 = (i >> 20) & 0xB, opc2 = (i >> 16) & 15, o6 = (i >> 6) & 1;
#define A_ (dbl ? getd(s, n) : (double)getf(s, n))
#define B_ (dbl ? getd(s, m) : (double)getf(s, m))
#define D_ (dbl ? getd(s, d) : (double)getf(s, d))
#define OUT(x) do { double t_ = (x); if (dbl) setd(s, d, t_); else setf(s, d, (float)t_); } while (0)
    if (!dbl) {                                            // single precision done in float, so rounding matches
        float a = getf(s, n), b = getf(s, m), c = getf(s, d);
        switch (opc1) {
            case 0: setf(s, d, o6 ? c - a * b : c + a * b); return next;
            case 1: setf(s, d, o6 ? -c - a * b : -c + a * b); return next;   // VNMLA, VNMLS
            case 2: setf(s, d, o6 ? -(a * b) : a * b); return next;
            case 3: setf(s, d, o6 ? a - b : a + b); return next;
            case 8: setf(s, d, a / b); return next;
            case 0xA: setf(s, d, o6 ? fmaf(-a, b, c) : fmaf(a, b, c)); return next;
            case 9: setf(s, d, o6 ? fmaf(-a, b, -c) : fmaf(a, b, -c)); return next;   // VFNMA, VFNMS
        }
    } else {
        switch (opc1) {
            case 0: OUT(o6 ? D_ - A_ * B_ : D_ + A_ * B_); return next;
            case 1: OUT(o6 ? -D_ - A_ * B_ : -D_ + A_ * B_); return next;
            case 2: OUT(o6 ? -(A_ * B_) : A_ * B_); return next;
            case 3: OUT(o6 ? A_ - B_ : A_ + B_); return next;
            case 8: OUT(A_ / B_); return next;
            case 0xA: OUT(o6 ? fma(-A_, B_, D_) : fma(A_, B_, D_)); return next;
            case 9: OUT(o6 ? fma(-A_, B_, -D_) : fma(A_, B_, -D_)); return next;
        }
    }
    if (opc1 != 0xB) die(s, pc, i, "VFP operation not interpreted");
    if (!o6) {                                             // VMOV immediate
        uint32_t imm8 = ((i >> 12) & 0xF0) | (i & 15);
        if (dbl) { uint64_t b = ((uint64_t)(imm8 >> 7) << 63) | ((uint64_t)(((imm8 >> 6) & 1) ? 0x3FC : 0x400) << 52) | ((uint64_t)((imm8 >> 4) & 3) << 52) | ((uint64_t)(imm8 & 15) << 48);
                   double v; memcpy(&v, &b, 8); setd(s, d, v); }
        else { uint32_t b = ((imm8 >> 7) << 31) | ((((imm8 >> 6) & 1) ? 0x7Cu : 0x80u) << 23) | (((imm8 >> 4) & 3) << 23) | ((imm8 & 15) << 19); ssetw(s, d, b); }
        return next;
    }
    int o7 = (i >> 7) & 1;
    switch (opc2) {
        case 0: if (o7) OUT(fabs(B_)); else { if (dbl) { ssetw(s, 2 * d, sgetw(s, 2 * m)); ssetw(s, 2 * d + 1, sgetw(s, 2 * m + 1)); } else ssetw(s, d, sgetw(s, m)); } return next;
        case 1: if (o7) OUT(sqrt(B_)); else { if (dbl) { ssetw(s, 2 * d, sgetw(s, 2 * m)); ssetw(s, 2 * d + 1, sgetw(s, 2 * m + 1) ^ 0x80000000u); } else ssetw(s, d, sgetw(s, m) ^ 0x80000000u); } return next;
        case 4: fcmp(s, D_, B_); return next;
        case 5: fcmp(s, D_, 0.0); return next;
        case 7:                                            // VCVT between double and single
            if (dbl) { int sd = (int)(Vd << 1 | D); setf(s, sd, (float)getd(s, m)); }
            else { int dd = (int)(D << 4 | Vd); setd(s, dd, (double)getf(s, m)); }
            return next;
        case 8: {                                          // VCVT integer (in a single register) to float
            int sm = (int)(Vm << 1 | M); uint32_t w = sgetw(s, sm);
            double v = o7 ? (double)(int32_t)w : (double)w;
            OUT(v); return next;
        }
        case 12: case 13: {                                // VCVT float to integer (round toward zero, or by FPSCR)
            int sd = (int)(Vd << 1 | D); double v = B_;
            if (!o7) v = nearbyint(v);
            uint32_t w;
            if (opc2 == 13) { w = isnan(v) ? 0 : v >= 2147483647.0 ? 0x7FFFFFFFu : v <= -2147483648.0 ? 0x80000000u : (uint32_t)(int32_t)v; }
            else { w = isnan(v) || v <= 0 ? 0 : v >= 4294967295.0 ? 0xFFFFFFFFu : (uint32_t)v; }
            ssetw(s, sd, w); return next;
        }
    }
    die(s, pc, i, "VFP operation not interpreted");
    return next;
}

// ---- where a 32-bit thread is, for the stall and crash reports (the Linux bench asks; see a32bench.c) ----
extern char a32_code_base[];
struct a32ctx *a32_thread_ctx_if_any(void);
static int is_call_before(struct a32ctx *c, uint32_t ret) {   // the guest instruction before ret is a call
    if (ret & 1) {
        uint32_t a = ret & ~1u;
        if (a < 0x01000004u) return 0;
        uint16_t h1 = *(uint16_t *)A32_G(c, a - 4), h2 = *(uint16_t *)A32_G(c, a - 2);
        if ((h1 & 0xF800) == 0xF000 && (h2 & 0xC000) == 0xC000) return 1;       // bl / blx
        return (h2 & 0xFF87) == 0x4780;                                           // blx rM
    }
    if (ret < 0x01000004u || (ret & 3)) return 0;
    uint32_t i = *(uint32_t *)A32_G(c, ret - 4);
    return (i & 0x0F000000) == 0x0B000000 || (i & 0x0FFFFFF0) == 0x012FFF30 || (i & 0xFE000000) == 0xFA000000;
}
// host pc in the recompiled code -> the guest instruction it belongs to (0 if it isn't recompiled code)
uint32_t a32_guest_of_host(const void *pc);
static uint32_t guest_of_host(const void *pc) { return a32_guest_of_host(pc); }
uint32_t a32_guest_of_host(const void *pc) {
    uintptr_t off = (uintptr_t)pc - (uintptr_t)a32_code_base;
    if ((uintptr_t)pc < (uintptr_t)a32_code_base || !a32_table_n || off > a32_table[2 * (a32_table_n - 1) + 1] + 65536u) return 0;
    uint32_t lo = 0, hi = a32_table_n;
    while (hi - lo > 1) { uint32_t mid = (lo + hi) / 2; if (a32_table[2 * mid + 1] <= off) lo = mid; else hi = mid; }
    return a32_table[2 * lo];
}
// writes "thread is in 32-bit code at lib+off (return address ...), called from ..." into out; 0 if this thread never ran
// guest code, 2 if pc is in recompiled code itself, 1 if the thread is in host code called from it
int a32_describe_thread(const void *pc, const unsigned long long *regs, char *out, size_t n) {
    struct a32ctx *c = a32_thread_ctx_if_any();
    if (!c || !n) return 0;
    uint32_t g = guest_of_host(pc), lr, sp;
    char a[160], l[96]; size_t k;
    struct st *in = interp_cur;
    if (g) { lr = (uint32_t)regs[14]; sp = (uint32_t)regs[13]; where(a, sizeof a, g); }
    else if (in) {   // in the interpreter: the run-time (JIT) instruction it was on
        lr = in->r[14]; sp = in->r[13];
        snprintf(a, sizeof a, "run-time code %#x (interpreted; r0-r3 %#x %#x %#x %#x)", in->r[15] - 8, in->r[0], in->r[1], in->r[2], in->r[3]);
    }
    else { lr = c->r[14]; sp = c->r[13]; snprintf(a, sizeof a, "host code called from 32-bit code"); }
    where(l, sizeof l, lr);
    k = (size_t)snprintf(out, n, "32-bit: at %s, lr %s", a, l);
    int found = 0;
    for (uint32_t p = sp & ~3u, end = p + 16384; p < end && k + 1 < n && found < 12 && p >= 0x01000000u; p += 4) {
        uint32_t v = *(uint32_t *)A32_G(c, p);
        if (a32_lib_of(v & ~1u) < 0 || !is_call_before(c, v)) continue;
        where(l, sizeof l, v);
        k += (size_t)snprintf(out + k, n - k, "%s%s", found ? ", " : "; called from ", l);
        found++;
    }
    if (g) k += (size_t)snprintf(out + k, n > k ? n - k : 0, "; r0-r3 %#x %#x %#x %#x",
                                 (uint32_t)regs[0], (uint32_t)regs[1], (uint32_t)regs[2], (uint32_t)regs[3]);
    return g ? 2 : 1;
}
