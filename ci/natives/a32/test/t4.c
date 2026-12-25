// a32 test set 4: ARM DSP instructions (halfword and top-word multiplies, pack, uxtb16), Thumb register shifts,
// vector compares with zero. The 32-bit build uses the instructions; the 64-bit reference spells out what they do.
typedef unsigned u32; typedef long long i64;
#ifdef __arm__
#define ASM3(ins, a, b) ({ int r_; __asm__(ins " %0, %1, %2" : "=r"(r_) : "r"(a), "r"(b)); r_; })
#define ASM4(ins, a, b, c) ({ int r_; __asm__(ins " %0, %1, %2, %3" : "=r"(r_) : "r"(a), "r"(b), "r"(c)); r_; })
int smulbb_(int a, int b) { return ASM3("smulbb", a, b); }
int smultb_(int a, int b) { return ASM3("smultb", a, b); }
int smulbt_(int a, int b) { return ASM3("smulbt", a, b); }
int smultt_(int a, int b) { return ASM3("smultt", a, b); }
int smlabb_(int a, int b, int c) { return ASM4("smlabb", a, b, c); }
int smlatt_(int a, int b, int c) { return ASM4("smlatt", a, b, c); }
int smulwb_(int a, int b) { return ASM3("smulwb", a, b); }
int smlawt_(int a, int b, int c) { return ASM4("smlawt", a, b, c); }
int smmul_(int a, int b) { return ASM3("smmul", a, b); }
int smmulr_(int a, int b) { return ASM3("smmulr", a, b); }
int smmla_(int a, int b, int c) { return ASM4("smmla", a, b, c); }
int smmls_(int a, int b, int c) { return ASM4("smmls", a, b, c); }
int pkhbt_(int a, int b) { int r; __asm__("pkhbt %0, %1, %2, lsl #8" : "=r"(r) : "r"(a), "r"(b)); return r; }
int pkhtb_(int a, int b) { int r; __asm__("pkhtb %0, %1, %2, asr #12" : "=r"(r) : "r"(a), "r"(b)); return r; }
int uxtb16_(int a) { int r; __asm__("uxtb16 %0, %1, ror #8" : "=r"(r) : "r"(a)); return r; }
int uxtab16_(int a, int b) { return ASM3("uxtab16", a, b); }
int lsrs2_(int a, int b) { int r = a; __asm__(".syntax unified\n lsrs %0, %1" : "+l"(r) : "l"(b) : "cc"); return r; }
int asrs2_(int a, int b) { int r = a; __asm__(".syntax unified\n asrs %0, %1" : "+l"(r) : "l"(b) : "cc"); return r; }
#else
static int bh(int x) { return (short)x; } static int th(int x) { return x >> 16; }
int smulbb_(int a, int b) { return bh(a) * bh(b); }
int smultb_(int a, int b) { return th(a) * bh(b); }
int smulbt_(int a, int b) { return bh(a) * th(b); }
int smultt_(int a, int b) { return th(a) * th(b); }
int smlabb_(int a, int b, int c) { return (int)((u32)(bh(a) * bh(b)) + (u32)c); }
int smlatt_(int a, int b, int c) { return (int)((u32)(th(a) * th(b)) + (u32)c); }
int smulwb_(int a, int b) { return (int)(((i64)a * bh(b)) >> 16); }
int smlawt_(int a, int b, int c) { return (int)((u32)(((i64)a * th(b)) >> 16) + (u32)c); }
int smmul_(int a, int b) { return (int)(((i64)a * b) >> 32); }
int smmulr_(int a, int b) { return (int)(((i64)a * b + 0x80000000ll) >> 32); }
int smmla_(int a, int b, int c) { return (int)((((i64)c << 32) + (i64)a * b) >> 32); }
int smmls_(int a, int b, int c) { return (int)((((i64)c << 32) - (i64)a * b) >> 32); }
int pkhbt_(int a, int b) { return (int)(((u32)a & 0xffff) | (((u32)b << 8) & 0xffff0000u)); }
int pkhtb_(int a, int b) { return (int)(((u32)a & 0xffff0000u) | ((u32)(b >> 12) & 0xffff)); }
int uxtb16_(int a) { u32 x = ((u32)a >> 8) | ((u32)a << 24); return (int)(x & 0x00ff00ffu); }
int uxtab16_(int a, int b) { u32 x = (u32)b & 0x00ff00ffu; return (int)((((u32)a + x) & 0xffff) | ((((u32)a & 0xffff0000u) + (x & 0xffff0000u)))); }
int lsrs2_(int a, int b) { b &= 255; return b >= 32 ? 0 : (int)((u32)a >> b); }
int asrs2_(int a, int b) { b &= 255; return b >= 32 ? (a < 0 ? -1 : 0) : a >> b; }
#endif
// vector compares with zero (clang emits vceq/vcge/vcgt/vcle/vclt #0)
void cmpz(const int *a, int *o) {
    for (int i = 0; i < 4; i++) { o[i] = (a[i] == 0 ? -1 : 0); o[4 + i] = (a[i] > 0 ? -1 : 0); o[8 + i] = (a[i] <= 0 ? -1 : 0); o[12 + i] = (a[i] < 0 ? -1 : 0); }
}
void cmpzf(const float *a, int *o) {
    for (int i = 0; i < 4; i++) { o[i] = (a[i] == 0 ? -1 : 0); o[4 + i] = (a[i] >= 0 ? -1 : 0); o[8 + i] = (a[i] < 0 ? -1 : 0); }
}
// the flags read and written as a register (MRS / MSR APSR)
#ifdef __arm__
unsigned flagsreg(unsigned a, unsigned b) { unsigned r; __asm__(".syntax unified\n cmp %1, %2\n mrs %0, apsr" : "=r"(r) : "r"(a), "r"(b) : "cc"); return r & 0xf0000000u; }
unsigned flagsset(unsigned f) { unsigned r; __asm__(".syntax unified\n msr apsr_nzcvq, %1\n mov %0, #0\n it eq\n orreq %0, %0, #1\n it cs\n orrcs %0, %0, #2\n it mi\n orrmi %0, %0, #4\n it vs\n orrvs %0, %0, #8" : "=&r"(r) : "r"(f) : "cc"); return r; }
#else
unsigned flagsreg(unsigned a, unsigned b) { unsigned n = (int)(a - b) < 0, z = a == b, c = a >= b, v = (((a ^ b) & (a ^ (a - b))) >> 31) & 1; return n << 31 | z << 30 | c << 29 | v << 28; }
unsigned flagsset(unsigned f) { return ((f >> 30) & 1) | (((f >> 29) & 1) << 1) | (((f >> 31) & 1) << 2) | (((f >> 28) & 1) << 3); }
#endif
// an exact string match written as a loop (clang makes an IT block with a conditional ldrb.w and cmp: test 8's Mono stub)
static const char *const optv[4] = {"--interp", "--interpreter", "--inter", "x"};
static int seen_;
static void __attribute__((noinline)) opt_(int argc, const char *const *argv) { const char *a = argv[0], *w = "--interp"; int k = 0; while (a[k] && a[k] == w[k]) k++; if (argc == 1 && k == 8 && !a[8]) seen_ = 1; }
int optmatch(int which, int argc) { seen_ = 0; opt_(argc, &optv[which & 3]); return seen_; }
// raw system calls (svc #0, number in r7), as Mono's __clear_cache makes them: cacheflush, sched_yield, an unknown one
#ifdef __arm__
static int svc_(int n, int a) { register int r0 __asm__("r0") = a; register int rn __asm__("r4") = n;
    __asm__ volatile("push {r7}\n mov r7, %1\n svc #0\n pop {r7}" : "+r"(r0) : "r"(rn) : "memory"); return r0; }
int svcs(int k) { return svc_(0xF0002, 0x1000) * 100 + svc_(158, 0) * 10 + (svc_(9999, k) == -38); }
#else
int svcs(int k) { (void)k; return 1; }
#endif
// adr.w at a half-word that isn't word-aligned (the base is the pc rounded down to 4), then NEON loads and a store
// of what it points at, as Unity's texture-format table constructor does it (libunity+0x73150, Dec 25)
#if defined(__arm__) && defined(__thumb__)
unsigned adrneon(unsigned k);
__asm__(".text\n .thumb\n .syntax unified\n .p2align 2\n .globl adrneon\n .type adrneon,%function\n .thumb_func\nadrneon:\n"
        " nop\n adr.w r1, 1f\n vld1.64 {d16, d17}, [r1]\n sub sp, #16\n mov r2, sp\n vst1.32 {d16, d17}, [r2]\n"
        " and r0, r0, #3\n ldr r0, [r2, r0, lsl #2]\n add sp, #16\n bx lr\n .p2align 3\n1: .word 0x11111111, 0x22222222, 0x33333333, 0x44444444\n");
#else
unsigned adrneon(unsigned k) { static const unsigned v[4] = {0x11111111, 0x22222222, 0x33333333, 0x44444444}; return v[k & 3]; }
#endif
// a switch whose table an adr puts in a register: "adr.w r2, T; tbb [r2, r0]" (libunity+0x38029a, Dec 25); the
// targets still count from the tbb, the table sits after the cases
#if defined(__arm__) && defined(__thumb__)
unsigned swadr(unsigned k);
__asm__(".text\n .thumb\n .syntax unified\n .p2align 2\n .globl swadr\n .type swadr,%function\n .thumb_func\nswadr:\n"
        " and r0, r0, #7\n cmp r0, #3\n bhi 9f\n adr.w r2, 8f\n tbb [r2, r0]\n0:\n1: movs r0, #11\n bx lr\n"
        "2: movs r0, #22\n bx lr\n3: movs r0, #33\n bx lr\n4: movs r0, #44\n bx lr\n9: movs r0, #0\n bx lr\n"
        " .p2align 2\n8: .byte (1b-0b)/2, (3b-0b)/2, (2b-0b)/2, (4b-0b)/2\n .p2align 1\n");
#else
unsigned swadr(unsigned k) { static const unsigned v[8] = {11, 33, 22, 44, 0, 0, 0, 0}; return v[k & 7]; }
#endif
