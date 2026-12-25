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
#elif defined(__arm__)
u32 tstreg(u32 a, u32 b, u32 c, u32 cin) { return 0xFFFFFFFF; } u32 tstlsr(u32 a, u32 b, u32 c, u32 cin) { return 0xFFFFFFFF; }
u32 tstasr(u32 a, u32 b, u32 c, u32 cin) { return 0xFFFFFFFF; } u32 ldpost(u32 *p, u32 k) { return 0xFFFFFFFF; }
#else
static u32 fl(u32 a, unsigned long long v, int carry) { return ((a & (u32)v) == 0 ? 2 : 0) | carry; }
u32 tstreg(u32 a, u32 b, u32 c, u32 cin) { int n = c & 255; int cy = cin >= 1; unsigned long long v = n >= 33 ? 0 : (unsigned long long)b << n; if (n) cy = n > 32 ? 0 : (int)((v >> 32) & 1); return fl(a, v, cy); }
u32 tstlsr(u32 a, u32 b, u32 c, u32 cin) { int n = c & 255; int cy = cin >= 1; u32 v = n >= 32 ? 0 : b >> n; if (n) cy = n > 32 ? 0 : (int)((b >> (n - 1)) & 1); return fl(a, v, cy); }
u32 tstasr(u32 a, u32 b, u32 c, u32 cin) { int n = c & 255; int cy = cin >= 1; int sb = (int)b; u32 v = n >= 32 ? (u32)(sb >> 31) : (u32)(sb >> n); if (n) cy = n >= 32 ? (int)(b >> 31) : (int)((b >> (n - 1)) & 1); return fl(a, v, cy); }
u32 ldpost(u32 *p, u32 k) { u32 a = p[0], b = *(u32 *)((char *)p - k); return a * 3 + b; }
#endif
void dupld(const unsigned *p, unsigned *o) { uint32x2x2_t r; r.val[0] = vld1_dup_u32(p); __asm__("" : "+w"(r.val[0])); uint32x4_t q = vld1q_dup_u32(p + 1); vst1q_u32(o, q); vst1_u32(o + 4, r.val[0]); }
void widen(const unsigned short *p, unsigned *o) { uint16x4_t a = vld1_u16(p); vst1q_u32(o, vshll_n_u16(a, 16)); int32x2_t b = vld1_s32((const int *)p); vst1q_s64((long long *)(o + 4), vshll_n_s32(b, 32)); vst1q_u32(o + 8, vshll_n_u16(a, 3)); }
void sh64i(unsigned long long *o) { uint64x1_t a = vld1_u64(o), b = vld1_u64(o + 1); int64x1_t c = vld1_s64((long long *)o + 2); vst1_u64(o + 4, vshl_n_u64(a, 32)); vst1_s64((long long *)o + 5, vshr_n_s64(c, 7)); vst1_u64(o + 6, vsra_n_u64(a, b, 13)); vst1_u64(o + 7, vrshr_n_u64(b, 5)); }
#ifdef __arm__
void h16(const float *p, unsigned short *o, float *back) { __asm__ volatile(".fpu neon-fp16\n vld1.32 {d16, d17}, [%0]\n vcvt.f16.f32 d18, q8\n vst1.16 {d18}, [%1]\n vcvt.f32.f16 q10, d18\n vst1.32 {d20, d21}, [%2]" : : "r"(p), "r"(o), "r"(back) : "d16", "d17", "d18", "d20", "d21", "memory"); }
#else
void h16(const float *p, unsigned short *o, float *back) { float16x4_t h = vcvt_f16_f32(vld1q_f32(p)); vst1_u16(o, vreinterpret_u16_f16(h)); vst1q_f32(back, vcvt_f32_f16(h)); }
#endif
