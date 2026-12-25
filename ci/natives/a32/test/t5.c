// a32 test set 5: NEON forms seen in Unity's engine (float constants in vectors, shifts by register, narrowing
// adds, shift-insert, pairwise widening adds, vorr/vbic immediates), flag-setting tst with a register shift (ARM
// mode only), loads with a subtracted post-index register. Same intrinsics on both sides (arm_neon.h).
#include <arm_neon.h>
typedef unsigned u32;
void fconst(float *o) { float32x4_t a = vmovq_n_f32(1.0f), b = vmovq_n_f32(-0.25f); vst1q_f32(o, vaddq_f32(vld1q_f32(o), a)); vst1q_f32(o + 4, vmulq_f32(vld1q_f32(o + 4), b)); float32x2_t c = vmov_n_f32(2.5f); vst1_f32(o + 8, vadd_f32(vld1_f32(o + 8), c)); }
void shlreg(int *o, const int *s) { vst1q_s32(o, vshlq_s32(vld1q_s32(o), vld1q_s32(s))); vst1q_u32((u32 *)o + 4, vshlq_u32(vld1q_u32((u32 *)o + 4), vld1q_s32(s))); int16x4_t h = vld1_s16((short *)(o + 8)); vst1_s16((short *)(o + 8), vshl_s16(h, vld1_s16((const short *)s))); vst1q_s32(o + 12, vrshlq_s32(vld1q_s32(o + 12), vld1q_s32(s))); int64x1_t d = vld1_s64((long long *)(o + 16)); vst1_s64((long long *)(o + 16), vshl_s64(d, vld1_s64((const long long *)s))); }
void narrow(short *o) { int16x8_t a = vld1q_s16(o), b = vld1q_s16(o + 8); vst1_s8((signed char *)(o + 16), vaddhn_s16(a, b)); vst1_s8((signed char *)(o + 20), vsubhn_s16(a, b)); vst1_s8((signed char *)(o + 24), vraddhn_s16(a, b)); }
void insert(u32 *o) { uint32x4_t a = vld1q_u32(o), b = vld1q_u32(o + 4); vst1q_u32(o + 8, vsriq_n_u32(a, b, 7)); vst1q_u32(o + 12, vsliq_n_u32(a, b, 9)); uint32x2_t c = vld1_u32(o), d = vld1_u32(o + 4); vst1_u32(o + 16, vsri_n_u32(c, d, 31)); }
void pairs(unsigned char *o) { uint8x16_t a = vld1q_u8(o); vst1q_u16((unsigned short *)(o + 16), vpaddlq_u8(a)); uint16x8_t w = vld1q_u16((unsigned short *)(o + 32)); vst1q_u16((unsigned short *)(o + 32), vpadalq_u8(w, a)); vst1_u64((unsigned long long *)(o + 48), vpaddl_u32(vld1_u32((u32 *)o))); }
void immops(u32 *o) { uint32x4_t a = vld1q_u32(o); vst1q_u32(o + 4, vorrq_u32(a, vdupq_n_u32(0x3f000000))); vst1q_u32(o + 8, vbicq_u32(a, vdupq_n_u32(0xff00))); uint16x4_t h = vld1_u16((unsigned short *)o); vst1_u16((unsigned short *)(o + 12), vbic_u16(h, vdup_n_u16(0x00f0))); }
#if defined(__arm__) && !defined(__thumb__)
u32 tstreg(u32 a, u32 b, u32 c, u32 cin) { u32 r; __asm__("cmp %4, #1\n tst %1, %2, lsl %3\n mov %0, #0\n orrcs %0, %0, #1\n orreq %0, %0, #2" : "=&r"(r) : "r"(a), "r"(b), "r"(c), "r"(cin) : "cc"); return r; }
u32 tstlsr(u32 a, u32 b, u32 c, u32 cin) { u32 r; __asm__("cmp %4, #1\n tst %1, %2, lsr %3\n mov %0, #0\n orrcs %0, %0, #1\n orreq %0, %0, #2" : "=&r"(r) : "r"(a), "r"(b), "r"(c), "r"(cin) : "cc"); return r; }
u32 tstasr(u32 a, u32 b, u32 c, u32 cin) { u32 r; __asm__("cmp %4, #1\n tst %1, %2, asr %3\n mov %0, #0\n orrcs %0, %0, #1\n orreq %0, %0, #2" : "=&r"(r) : "r"(a), "r"(b), "r"(c), "r"(cin) : "cc"); return r; }
u32 ldpost(u32 *p, u32 k) { u32 a, b; __asm__("ldr %0, [%2], -%3\n ldr %1, [%2]" : "=&r"(a), "=&r"(b), "+r"(p) : "r"(k)); return a * 3 + b; }
// a constant written as "#imm8, #rot" (Unity's PLT entries: add ip, pc, #16, #12)
// ARM-mode switches: a table of offsets from an adr base (clang), a run of branches (gcc)
u32 swoff(u32 a);
__asm__(".text\n .arm\n .globl swoff\n .type swoff,%function\nswoff:\n push {r4, r5, r11, lr}\n and r4, r0, #3\n"
        " add r5, pc, #4\n ldr r4, [r5, r4, lsl #2]\n add pc, r5, r4\n"
        " .word 16, 24, 32, 40\n mov r0, #7\n b 1f\n mov r0, #8\n b 1f\n mov r0, #9\n b 1f\n mov r0, #10\n"
        "1: pop {r4, r5, r11, pc}\n");
u32 swbr(u32 a);
__asm__(".text\n .arm\n .globl swbr\n .type swbr,%function\nswbr:\n cmp r0, #2\n addls pc, pc, r0, lsl #2\n"
        " b 3f\n b 0f\n b 1f\n b 2f\n0: mov r0, #100\n bx lr\n1: mov r0, #200\n bx lr\n2: mov r0, #300\n bx lr\n"
        "3: mov r0, #0\n bx lr\n");
u32 sw3(u32 a) { return swoff(a) * 1000000 + swbr(a & 3) * 100; }
// post-indexed load whose offset register is also its destination: the base moves by the offset's old value
u32 ldself(u32 *p, u32 k);
__asm__(".text\n .arm\n .globl ldself\n .type ldself,%function\nldself:\n mov r2, r0\n mov r0, r1\n ldr r0, [r2], r0\n"
        " ldr r1, [r2]\n add r0, r0, r0, lsl #1\n add r0, r0, r1\n bx lr\n");
u32 rotimm(u32 a) { u32 r; __asm__("add %0, %1, #16, #12\n eor %0, %0, #0xff, #8\n sub %0, %0, #3, #2" : "=&r"(r) : "r"(a)); return r; }
#elif defined(__arm__)
u32 tstreg(u32 a, u32 b, u32 c, u32 cin) { return 0xFFFFFFFF; } u32 tstlsr(u32 a, u32 b, u32 c, u32 cin) { return 0xFFFFFFFF; }
u32 tstasr(u32 a, u32 b, u32 c, u32 cin) { return 0xFFFFFFFF; } u32 ldpost(u32 *p, u32 k) { return 0xFFFFFFFF; }
u32 rotimm(u32 a) { return 0xFFFFFFFF; } u32 sw3(u32 a) { return 0xFFFFFFFF; } u32 ldself(u32 *p, u32 k) { return 0xFFFFFFFF; }
#else
static u32 fl(u32 a, unsigned long long v, int carry) { return ((a & (u32)v) == 0 ? 2 : 0) | carry; }
u32 tstreg(u32 a, u32 b, u32 c, u32 cin) { int n = c & 255; int cy = cin >= 1; unsigned long long v = n >= 33 ? 0 : (unsigned long long)b << n; if (n) cy = n > 32 ? 0 : (int)((v >> 32) & 1); return fl(a, v, cy); }
u32 tstlsr(u32 a, u32 b, u32 c, u32 cin) { int n = c & 255; int cy = cin >= 1; u32 v = n >= 32 ? 0 : b >> n; if (n) cy = n > 32 ? 0 : (int)((b >> (n - 1)) & 1); return fl(a, v, cy); }
u32 tstasr(u32 a, u32 b, u32 c, u32 cin) { int n = c & 255; int cy = cin >= 1; int sb = (int)b; u32 v = n >= 32 ? (u32)(sb >> 31) : (u32)(sb >> n); if (n) cy = n >= 32 ? (int)(b >> 31) : (int)((b >> (n - 1)) & 1); return fl(a, v, cy); }
u32 ldpost(u32 *p, u32 k) { u32 a = p[0], b = *(u32 *)((char *)p - k); return a * 3 + b; }
u32 ldself(u32 *p, u32 k) { u32 a = p[0], b = *(u32 *)((char *)p + k); return a * 3 + b; }
u32 sw3(u32 a) { static const u32 o[4] = {7, 8, 9, 10}, b[4] = {100, 200, 300, 0};
                  return o[a & 3] * 1000000 + b[a & 3] * 100; }
u32 rotimm(u32 a) { return ((a + 0x01000000u) ^ 0xff000000u) - 0xc0000000u; }
#endif
void dupld(const unsigned *p, unsigned *o) { uint32x2x2_t r; r.val[0] = vld1_dup_u32(p); __asm__("" : "+w"(r.val[0])); uint32x4_t q = vld1q_dup_u32(p + 1); vst1q_u32(o, q); vst1_u32(o + 4, r.val[0]); }
void widen(const unsigned short *p, unsigned *o) { uint16x4_t a = vld1_u16(p); vst1q_u32(o, vshll_n_u16(a, 16)); int32x2_t b = vld1_s32((const int *)p); vst1q_s64((long long *)(o + 4), vshll_n_s32(b, 32)); vst1q_u32(o + 8, vshll_n_u16(a, 3)); }
void sh64i(unsigned long long *o) { uint64x1_t a = vld1_u64(o), b = vld1_u64(o + 1); int64x1_t c = vld1_s64((long long *)o + 2); vst1_u64(o + 4, vshl_n_u64(a, 32)); vst1_s64((long long *)o + 5, vshr_n_s64(c, 7)); vst1_u64(o + 6, vsra_n_u64(a, b, 13)); vst1_u64(o + 7, vrshr_n_u64(b, 5)); }
#ifdef __arm__
void h16(const float *p, unsigned short *o, float *back) { __asm__ volatile(".fpu neon-fp16\n vld1.32 {d16, d17}, [%0]\n vcvt.f16.f32 d18, q8\n vst1.16 {d18}, [%1]\n vcvt.f32.f16 q10, d18\n vst1.32 {d20, d21}, [%2]" : : "r"(p), "r"(o), "r"(back) : "d16", "d17", "d18", "d20", "d21", "memory"); }
#else
void h16(const float *p, unsigned short *o, float *back) { float16x4_t h = vcvt_f16_f32(vld1q_f32(p)); vst1_u16(o, vreinterpret_u16_f16(h)); vst1q_f32(back, vcvt_f32_f16(h)); }
#endif
// halving subtract, saturating shift by an immediate, signed-to-unsigned narrowing, doubling high multiply
void sat(int *o) {
    short *s = (short *)o; int16x8_t a = vld1q_s16(s), b = vld1q_s16(s + 8);
    vst1q_s16(s + 16, vhsubq_s16(a, b)); vst1_s16(s + 24, vhsub_s16(vget_low_s16(a), vget_low_s16(b)));
    vst1q_u16((unsigned short *)s + 28, vqshlq_n_u16(vreinterpretq_u16_s16(a), 6));
    vst1_u8((unsigned char *)o + 72, vqshrun_n_s16(a, 2));
    vst1q_s16(s + 40, vqdmulhq_s16(a, b)); vst1q_s32(o + 24, vqdmulhq_s32(vld1q_s32(o), vld1q_s32(o + 4)));
}
// USAT and SSAT, and the guest's flags across them
#ifdef __arm__
int usat8(int x) { return __builtin_arm_usat(x, 8); } int ssat12(int x) { return __builtin_arm_ssat(x, 12); }
int usat0(int x) { return __builtin_arm_usat(x, 0); } int usat31(int x) { return __builtin_arm_usat(x, 31); }
int ssat1(int x) { return __builtin_arm_ssat(x, 1); } int ssat32(int x) { return __builtin_arm_ssat(x, 32); }
int usatsh(int x) { int r; __asm__(".syntax unified\n usat %0, #10, %1, asr #3" : "=r"(r) : "r"(x)); return r; }
int ssatsh(int x) { int r; __asm__(".syntax unified\n ssat %0, #16, %1, lsl #4" : "=r"(r) : "r"(x)); return r; }
int satflags(int x, int y) { int r; __asm__(".syntax unified\n cmp %1, %2\n usat %0, #8, %1\n it lt\n addlt %0, %0, #1000" : "=&r"(r) : "r"(x), "r"(y) : "cc"); return r; }
#else
static int cl(long long x, long long lo, long long hi) { return (int)(x < lo ? lo : x > hi ? hi : x); }
int usat8(int x) { return cl(x, 0, 255); } int ssat12(int x) { return cl(x, -2048, 2047); }
int usat0(int x) { return 0 * x; } int usat31(int x) { return cl(x, 0, 0x7fffffff); }
int ssat1(int x) { return cl(x, -1, 0); } int ssat32(int x) { return x; }
int usatsh(int x) { return cl(x >> 3, 0, 1023); } int ssatsh(int x) { return cl((long long)(int)((unsigned)x << 4), -32768, 32767); }
int satflags(int x, int y) { return cl(x, 0, 255) + (x < y ? 1000 : 0); }
#endif
