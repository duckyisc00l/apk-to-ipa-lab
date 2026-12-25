// a32 test set 12 (guest side): code made at run time. ARM-mode functions are copied into fresh memory and called
// there, where nothing was recompiled, so the interpreter (a32interp.c) runs them; they call back into recompiled
// code and return into the copy, as a JIT's code does.
typedef unsigned u32;
void *mmap(void *, u32, int, int, int, long); void *memcpy(void *, const void *, u32);
#ifdef __arm__
__asm__(".pushsection .text.jit, \"ax\"\n .p2align 2\n .arm\n .syntax unified\n .arch_extension idiv\n .fpu vfpv3\n"
        ".globl jit_start\njit_start:\n"
        // j_arith(a, b): shifts, flags and conditions, multiplies, clz, movw/movt, ubfx, a loop, a local call
        "j_arith:\n push {r4, r5, lr}\n add r2, r0, r1, lsl #3\n subs r3, r2, #100\n movlt r3, #0\n eor r4, r0, r1, ror #7\n"
        " mul r5, r0, r1\n umull r0, r1, r4, r5\n add r0, r0, r1\n add r0, r0, r3\n clz r1, r4\n add r0, r0, r1\n"
        " movw r2, #0x1234\n movt r2, #0x5678\n eor r0, r0, r2\n ubfx r1, r5, #3, #9\n add r0, r0, r1\n mov r1, #0\n"
        "1: add r1, r1, #3\n cmp r1, #30\n blt 1b\n add r0, r0, r1\n mov r2, #7\n sdiv r1, r0, r2\n add r0, r0, r1\n"
        " bl 2f\n pop {r4, r5, pc}\n2: rsb r0, r0, #0\n mov pc, lr\n"
        // j_mem(p): loads and stores of every size, pre-index writeback, ldrd/strd, ldm/stm, ldrex/strex
        "j_mem:\n push {r4-r7, lr}\n ldr r1, [r0]\n ldrb r2, [r0, #5]\n ldrsh r3, [r0, #6]\n ldrsb r4, [r0, #9]\n ldrh r5, [r0, #10]\n"
        " add r1, r1, r2\n add r1, r1, r3\n add r1, r1, r4\n add r1, r1, r5\n str r1, [r0, #16]!\n ldrd r2, r3, [r0, #-16]\n"
        " strd r2, r3, [r0, #8]\n mov r6, r0\n ldmia r6!, {r2, r3}\n add r2, r2, r3\n stmdb r6, {r2, r3}\n"
        " ldrex r7, [r0]\n add r7, r7, #1\n strex r2, r7, [r0]\n add r0, r1, r2\n pop {r4-r7, pc}\n"
        // j_call(fn, x): calls recompiled code twice through a register and is returned to in the copy
        "j_call:\n push {r4, lr}\n mov r4, r0\n mov r0, r1\n blx r4\n add r0, r0, #1\n blx r4\n pop {r4, pc}\n"
        // j_fp(p): VFP loads, arithmetic, conversions, a compare read through vmrs, an immediate, square root
        "j_fp:\n vldr d0, [r0]\n vldr d1, [r0, #8]\n vadd.f64 d2, d0, d1\n vmul.f64 d3, d2, d0\n vdiv.f64 d4, d3, d1\n"
        " vstr d4, [r0, #16]\n vcvt.f32.f64 s10, d4\n vstr s10, [r0, #24]\n vcvt.s32.f64 s11, d4\n vmov r1, s11\n"
        " vcmp.f64 d0, d1\n vmrs APSR_nzcv, fpscr\n movgt r2, #1\n movle r2, #2\n vmov.f64 d5, #0.5\n vsqrt.f64 d6, d5\n"
        " vstr d6, [r0, #32]\n vneg.f64 d7, d0\n vabs.f64 d7, d7\n vsub.f64 d7, d7, d0\n vmov r3, s15\n"
        " vmov s12, r1\n vcvt.f64.s32 d6, s12\n vstr d6, [r0, #40]\n add r0, r1, r2\n add r0, r0, r3\n bx lr\n"
        ".globl jit_end\njit_end:\n .popsection\n");
extern char jit_start[], jit_end[], j_arith[], j_mem[], j_call[], j_fp[];
static char *buf;
static char *at(char *f) {
    if (!buf) { buf = mmap(0, 4096, 7, 0x22, -1, 0); memcpy(buf, jit_start, (u32)(jit_end - jit_start)); }
    return buf + (f - jit_start);
}
int twice(int x) { return x * 2 + 1; }
int run_arith(int a, int b) { return ((int (*)(int, int))at(j_arith))(a, b); }
int run_mem(int *p) { return ((int (*)(int *))at(j_mem))(p); }
int run_call(int x) { return ((int (*)(int (*)(int), int))at(j_call))(twice, x); }
int run_fp(double *p) { return ((int (*)(double *))at(j_fp))(p); }
#else
int run_arith(int a, int b) { return 0; } int run_mem(int *p) { return 0; } int run_call(int x) { return 0; } int run_fp(double *p) { return 0; }
#endif
