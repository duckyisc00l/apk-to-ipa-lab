// a32 test 4: DSP instructions, Thumb register shifts and vector compares with zero, recompiled vs native 64-bit
#include <stdio.h>
#include <stdint.h>
#include <string.h>
#include <sys/mman.h>
#include "../a32rt.h"
#define R2(f) int ref_##f(int, int);
#define R3(f) int ref_##f(int, int, int);
R2(smulbb_) R2(smultb_) R2(smulbt_) R2(smultt_) R3(smlabb_) R3(smlatt_) R2(smulwb_) R3(smlawt_) R2(smmul_) R2(smmulr_)
R3(smmla_) R3(smmls_) R2(pkhbt_) R2(pkhtb_) int ref_uxtb16_(int); R2(uxtab16_) R2(lsrs2_) R2(asrs2_)
unsigned ref_flagsreg(unsigned, unsigned), ref_flagsset(unsigned); int ref_optmatch(int, int), ref_svcs(int); unsigned ref_adrneon(unsigned), ref_swadr(unsigned);
void ref_cmpz(const int *, int *); void ref_cmpzf(const float *, int *);
static uint8_t *W; static struct a32ctx C; static int fails, runs;
#define G(p) ((uint32_t)((uint8_t *)(p) - W))
static uint32_t call(const char *f, uint32_t a, uint32_t b, uint32_t c) {
    uint32_t pc = a32_sym(f); if (!pc) { printf("no symbol %s\n", f); fails++; return 0; }
    C.sp = 0xE0000000u; return (uint32_t)a32_call(&C, pc, a, b, c, 0);
}
static void check(const char *what, uint32_t a, uint32_t b, uint32_t got, uint32_t want) {
    runs++; if (got != want) { fails++; printf("FAIL %s(%#x,%#x): got %#x want %#x\n", what, a, b, got, want); }
}
int main(void) {
    W = mmap(0, 1ull << 32, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANONYMOUS | MAP_NORESERVE, -1, 0);
    C.window = W; C.tp = 0xD0000000u; a32_init(W);
    uint32_t v[] = {0, 1, 0xFFFFFFFFu, 0x7FFF8000u, 0x80007FFFu, 0x12345678u, 0xDEADBEEFu, 0x00010002u, 300, 0xFFFF0001u};
    for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) {
        uint32_t a = v[i], b = v[j], c = v[(i + j) % 10];
#define T2(f) check(#f, a, b, call(#f, a, b, 0), (uint32_t)ref_##f(a, b));
#define T3(f) check(#f, a, b, call(#f, a, b, c), (uint32_t)ref_##f(a, b, c));
        T2(smulbb_) T2(smultb_) T2(smulbt_) T2(smultt_) T3(smlabb_) T3(smlatt_) T2(smulwb_) T3(smlawt_) T2(smmul_)
        T2(smmulr_) T3(smmla_) T3(smmls_) T2(pkhbt_) T2(pkhtb_) T2(uxtab16_)
        check("uxtb16_", a, 0, call("uxtb16_", a, 0, 0), (uint32_t)ref_uxtb16_(a));
        check("lsrs2_", a, j * 7, call("lsrs2_", a, j * 7, 0), (uint32_t)ref_lsrs2_(a, j * 7));
        check("asrs2_", a, j * 7, call("asrs2_", a, j * 7, 0), (uint32_t)ref_asrs2_(a, j * 7));
        check("flagsreg", a, b, call("flagsreg", a, b, 0), ref_flagsreg(a, b));
        check("flagsset", a, 0, call("flagsset", a, 0, 0), ref_flagsset(a));
        check("optmatch", j & 3, a & 1, call("optmatch", j & 3, a & 1, 0), (uint32_t)ref_optmatch(j & 3, a & 1));
        check("svc", j, 0, call("svcs", j, 0, 0), (uint32_t)ref_svcs(j));
        check("adr.w and vld1/vst1", j, 0, call("adrneon", j, 0, 0), (uint32_t)ref_adrneon(j));
        check("tbb with an adr table", j, 0, call("swadr", j, 0, 0), (uint32_t)ref_swadr(j));
    }
    int *gi = (int *)(W + 0x80000000u), *go = (int *)(W + 0x80001000u), ro[16];
    int iv[][4] = {{0, 1, -1, 5}, {-7, 0, 0, 3}, {2147483647, -2147483647 - 1, 0, 9}};
    for (int k = 0; k < 3; k++) {
        memcpy(gi, iv[k], 16); call("cmpz", G(gi), G(go), 0); ref_cmpz(iv[k], ro);
        for (int i = 0; i < 16; i++) check("cmpz", k, i, go[i], ro[i]);
    }
    float fv[][4] = {{0.0f, -0.0f, 1.5f, -2.0f}, {1e-30f, -1e30f, 0.0f, 3.0f}};
    for (int k = 0; k < 2; k++) {
        memcpy(gi, fv[k], 16); call("cmpzf", G(gi), G(go), 0); ref_cmpzf(fv[k], ro);
        for (int i = 0; i < 12; i++) check("cmpzf", k, i, go[i], ro[i]);
    }
    printf("a32 test4: %d of %d checks agree\n", runs - fails, runs);
    return fails != 0;
}
