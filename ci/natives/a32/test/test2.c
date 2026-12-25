// a32 test 2: floating point and NEON code, recompiled 32-bit vs native 64-bit
#include <stdio.h>
#include <stdint.h>
#include <string.h>
#include <math.h>
#include <sys/mman.h>
#include "../a32rt.h"
typedef unsigned u32;
float ref_fmadd(float, float, float); double ref_dmix(double, double); float ref_fsum(const float *, int);
double ref_dsum(const double *, int); int ref_f2i(float); u32 ref_d2u(double); float ref_i2f(int); double ref_u2d(u32);
float ref_fabs_(float); int ref_fcmp(float, float); int ref_dcmp(double, double); float ref_fmaxv(const float *, int);
void ref_vscale(float *, int, float); void ref_vadd_i(int *, const int *, const int *, int); u32 ref_bytesum(const unsigned char *, int);
void ref_mat4(float *, const float *, const float *); float ref_fsqrt_(float); double ref_d2d(float); float ref_dtof(double);
static uint8_t *W; static struct a32ctx C; static int fails, runs;
#define G(p) ((uint32_t)((uint8_t *)(p) - W))
static u32 fb(float f) { u32 u; memcpy(&u, &f, 4); return u; }
static uint64_t db(double d) { uint64_t u; memcpy(&u, &d, 8); return u; }
static float bf(u32 u) { float f; memcpy(&f, &u, 4); return f; }
static double bd(uint64_t u) { double d; memcpy(&d, &u, 8); return d; }
static uint64_t call(const char *f, uint32_t a, uint32_t b, uint32_t c, uint32_t d) {
    uint32_t pc = a32_sym(f); if (!pc) { printf("no symbol %s\n", f); return 0; }
    C.sp = 0xE0000000u; return a32_call(&C, pc, a, b, c, d);
}
static void check(const char *what, uint64_t got, uint64_t want) {
    runs++; if (got != want) { fails++; printf("FAIL %s: got %#llx want %#llx\n", what, (unsigned long long)got, (unsigned long long)want); }
}
int main(void) {
    W = mmap(0, 1ull << 32, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANONYMOUS | MAP_NORESERVE, -1, 0);
    C.window = W; a32_init(W);
    float fs[] = {0.0f, 1.0f, -2.5f, 3.25e10f, -1e-20f, 7.75f, 100.0f, -0.0f, 0.333333f};
    double ds[] = {0.0, 1.0, -2.5, 1e300, -3e-300, 7.75, 1234567.125};
    for (int a = 0; a < 9; a++) for (int b = 0; b < 9; b++) {
        check("fmadd", (u32)call("fmadd", fb(fs[a]), fb(fs[b]), fb(fs[(a + b) % 9]), 0), fb(ref_fmadd(fs[a], fs[b], fs[(a + b) % 9])));
        check("fcmp", (u32)call("fcmp", fb(fs[a]), fb(fs[b]), 0, 0), (u32)ref_fcmp(fs[a], fs[b]));
    }
    check("fcmp nan", (u32)call("fcmp", fb(NAN), fb(1.0f), 0, 0), (u32)ref_fcmp(NAN, 1.0f));
    for (int a = 0; a < 7; a++) for (int b = 0; b < 7; b++) {
        check("dmix", call("dmix", (u32)db(ds[a]), db(ds[a]) >> 32, (u32)db(ds[b]), db(ds[b]) >> 32), db(ref_dmix(ds[a], ds[b])));
        check("dcmp", (u32)call("dcmp", (u32)db(ds[a]), db(ds[a]) >> 32, (u32)db(ds[b]), db(ds[b]) >> 32), (u32)ref_dcmp(ds[a], ds[b]));
    }
    for (int a = 0; a < 9; a++) {
        check("f2i", (u32)call("f2i", fb(fs[a]), 0, 0, 0), (u32)ref_f2i(fs[a]));
        check("fabs", (u32)call("fabs_", fb(fs[a]), 0, 0, 0), fb(ref_fabs_(fs[a])));
        check("fsqrt", (u32)call("fsqrt_", fb(fabsf(fs[a])), 0, 0, 0), fb(ref_fsqrt_(fabsf(fs[a]))));
        check("d2d", call("d2d", fb(fs[a]), 0, 0, 0), db(ref_d2d(fs[a])));
        check("i2f", (u32)call("i2f", a * 12345 - 50000, 0, 0, 0), fb(ref_i2f(a * 12345 - 50000)));
        check("u2d", call("u2d", 0xFFFFFFF0u - a * 7777777u, 0, 0, 0), db(ref_u2d(0xFFFFFFF0u - a * 7777777u)));
    }
    for (int a = 0; a < 7; a++) {
        check("d2u", (u32)call("d2u", (u32)db(ds[a]), db(ds[a]) >> 32, 0, 0), ref_d2u(ds[a]));
        check("dtof", (u32)call("dtof", (u32)db(ds[a]), db(ds[a]) >> 32, 0, 0), fb(ref_dtof(ds[a])));
    }
    float *gf = (float *)(W + 0x80000000u); float lf[40];
    for (int k = 0; k < 40; k++) lf[k] = gf[k] = (float)(k * 1.25 - 17.0 + (k % 3) * 0.001);
    for (int n = 1; n <= 40; n += 3) { check("fsum", (u32)call("fsum", G(gf), n, 0, 0), fb(ref_fsum(lf, n))); check("fmaxv", (u32)call("fmaxv", G(gf), n, 0, 0), fb(ref_fmaxv(lf, n))); }
    double *gd = (double *)(W + 0x80001000u); double ld[21];
    for (int k = 0; k < 21; k++) ld[k] = gd[k] = k * 0.75 - 3.0;
    for (int n = 0; n <= 21; n += 4) check("dsum", call("dsum", G(gd), n, 0, 0), db(ref_dsum(ld, n)));
    call("vscale", G(gf), 37, fb(0.37f), 0); ref_vscale(lf, 37, 0.37f);
    check("vscale", memcmp(gf, lf, 40 * 4) != 0, 0);
    int *ga = (int *)(W + 0x80002000u), *gb = ga + 64, *gdst = ga + 128, la[64], lb[64], ldst[64] = {0};
    for (int k = 0; k < 64; k++) { la[k] = ga[k] = k * 77 - 1000; lb[k] = gb[k] = k * k; gdst[k] = 0; }
    call("vadd_i", G(gdst), G(ga), G(gb), 61); ref_vadd_i(ldst, la, lb, 61);
    check("vadd_i", memcmp(gdst, ldst, 64 * 4) != 0, 0);
    unsigned char *gu = W + 0x80003000u, lu[300];
    for (int k = 0; k < 300; k++) lu[k] = gu[k] = (unsigned char)(k * 37 + 11);
    for (int n = 0; n < 300; n += 37) check("bytesum", (u32)call("bytesum", G(gu), n, 0, 0), ref_bytesum(lu, n));
    float *gm = (float *)(W + 0x80004000u), lm[48];
    for (int k = 0; k < 32; k++) lm[k] = gm[k] = (float)(k % 7) - 2.5f + k * 0.125f;
    call("mat4", G(gm + 32), G(gm), G(gm + 16), 0); ref_mat4(lm + 32, lm, lm + 16);
    check("mat4", memcmp(gm + 32, lm + 32, 64) != 0, 0);
    printf("a32 test2: %d of %d checks agree\n", runs - fails, runs);
    return fails != 0;
}
