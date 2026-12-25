// a32 test 12: code made at run time, interpreted (a32interp.c)
#include <math.h>
#include <stdio.h>
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <sys/mman.h>
#include "../a32rt.h"
static int fails, runs;
static void check(const char *w, long long got, long long want) { runs++; if (got != want) { fails++; printf("FAIL %s: got %lld (%#llx) want %lld (%#llx)\n", w, got, (unsigned long long)got, want, (unsigned long long)want); } }
static uint32_t ror(uint32_t v, int n) { return (v >> n) | (v << (32 - n)); }
static int32_t arith(uint32_t a, uint32_t b) {
    uint32_t r2 = a + (b << 3); uint32_t r3 = (int32_t)r2 - 100 < 0 && !(((r2 ^ 100) & (r2 ^ (r2 - 100))) >> 31) ? 0 : r2 - 100;
    { int32_t x = (int32_t)r2; int64_t d = (int64_t)x - 100; if (d < 0) r3 = 0; else r3 = r2 - 100; }
    uint32_t r4 = a ^ ror(b, 7), r5 = a * b; uint64_t p = (uint64_t)r4 * r5;
    uint32_t r0 = (uint32_t)p + (uint32_t)(p >> 32) + r3 + (r4 ? (uint32_t)__builtin_clz(r4) : 32);
    r0 ^= 0x56781234u; r0 += (r5 >> 3) & 0x1FF; r0 += 30; r0 += (uint32_t)((int32_t)r0 / 7);
    return -(int32_t)r0;
}
int main(void) {
    uint8_t *W = mmap(0, 1ull << 32, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANONYMOUS | MAP_NORESERVE, -1, 0);
    int miss = a32_init(W); if (miss) printf("note: %d imports without host code\n", miss);
    struct a32ctx *c = a32_thread_ctx();
    uint32_t pairs[][2] = {{1, 2}, {100, 3}, {0xFFFFFFF0u, 5}, {12345, 67890}, {0, 0}, {0x80000000u, 0x7FFFFFFFu}};
    for (int k = 0; k < 6; k++) { uint32_t w[2] = {pairs[k][0], pairs[k][1]}; char n[64]; snprintf(n, sizeof n, "arithmetic (%#x, %#x)", w[0], w[1]);
        check(n, (int32_t)a32_callx(c, a32_sym("run_arith"), w, 2), arith(w[0], w[1])); }
    uint32_t g = a32_malloc(c, 64); int32_t *p = (int32_t *)(W + g), q[16];
    for (int k = 0; k < 16; k++) p[k] = q[k] = (int32_t)(0x01020304u * (uint32_t)(k + 1) ^ 0x8F7E6D5Cu);
    int32_t r1 = q[0] + ((uint8_t *)q)[5] + ((int16_t *)q)[3] + ((int8_t *)q)[9] + ((uint16_t *)q)[5];
    q[4] = r1; q[6] = q[0]; q[7] = q[1]; q[4] = q[4] + q[5]; q[4] += 1;
    check("loads and stores", (int32_t)a32_callx(c, a32_sym("run_mem"), &g, 1), r1);
    check("memory after", memcmp(p, q, 64), 0);
    uint32_t x = 20; check("calls into recompiled code and back", (int32_t)a32_callx(c, a32_sym("run_call"), &x, 1), (20 * 2 + 1 + 1) * 2 + 1);
    double ds[][2] = {{3.0, 1.5}, {-2.25, 4.0}, {1e10, 3.0}};
    for (int k = 0; k < 3; k++) {
        uint32_t gd = a32_malloc(c, 64); double *d = (double *)(W + gd); d[0] = ds[k][0]; d[1] = ds[k][1];
        double d4 = (d[0] + d[1]) * d[0] / d[1]; int32_t i4 = d4 >= 2147483647.0 ? 0x7FFFFFFF : (int32_t)d4;
        double d7 = fabs(-d[0]) - d[0]; uint64_t b7; memcpy(&b7, &d7, 8);
        int32_t want = i4 + (d[0] > d[1] ? 1 : 2) + (int32_t)(uint32_t)(b7 >> 32);
        char n[48]; snprintf(n, sizeof n, "floating point (%g, %g)", d[0], d[1]);
        check(n, (int32_t)a32_callx(c, a32_sym("run_fp"), &gd, 1), want);
        float f; memcpy(&f, (uint8_t *)d + 24, 4);
        check("double result", d[2] == d4, 1); check("single result", f == (float)d4, 1); check("square root", d[4] == sqrt(0.5), 1); check("int to double", d[5] == (double)i4, 1);
    }
    check("exclusive loads and stores from four threads at once lose no update", (int32_t)a32_callx(c, a32_sym("run_inc_mt"), NULL, 0), 200000);
    check("a signal in run-time code: its registers, and its stack left alone", (int32_t)a32_callx(c, a32_sym("run_spin_sig"), NULL, 0), 11);
    printf("a32 test12: %d of %d checks agree\n", runs - fails, runs);
    return fails != 0;
}
