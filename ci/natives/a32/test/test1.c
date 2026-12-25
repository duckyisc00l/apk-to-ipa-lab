// a32 test 1: run t1.c's functions as recompiled 32-bit code and as native 64-bit code; the results must agree.
#include <stdio.h>
#include <stdint.h>
#include <string.h>
#include <sys/mman.h>
#include "../a32rt.h"
typedef unsigned u32; typedef unsigned long long u64; typedef long long i64;
int ref_add(int, int); int ref_fib(int); int ref_sum(const int *, int); void ref_rev(char *, int); u64 ref_mul64(u64, u64);
i64 ref_sh64(i64, int); u32 ref_divu(u32, u32); int ref_divs(int, int); int ref_sw(int); int ref_bump(int);
int ref_clz_(u32); u32 ref_bits(u32); int ref_many(int, int, int, int, int, int, int); int ref_cond(int, int);
struct pt { short x; unsigned char y; int z; }; int ref_pts(struct pt *, int);
static uint8_t *W; static struct a32ctx C;
static int fails, runs;
#define G(p) ((uint32_t)((uint8_t *)(p) - W))
static uint64_t call(const char *f, uint32_t a, uint32_t b, uint32_t c, uint32_t d) {
    uint32_t pc = a32_sym(f); if (!pc) { printf("no symbol %s\n", f); return 0; }
    C.sp = 0xE0000000u; return a32_call(&C, pc, a, b, c, d);
}
static void check(const char *what, uint64_t got, uint64_t want) {
    runs++; if (got != want) { fails++; printf("FAIL %s: got %#llx want %#llx\n", what, (unsigned long long)got, (unsigned long long)want); }
}
int main(void) {
    W = mmap(0, 1ull << 32, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANONYMOUS | MAP_NORESERVE, -1, 0);
    if (W == MAP_FAILED) { perror("mmap"); return 1; }
    C.window = W; C.tp = 0xD0000000u;
    int miss = a32_init(W); if (miss) printf("note: %d imports without host code\n", miss);
    int vals[] = {3, -7, 100000, 42, -1, 0, 9, 8};
    for (int a = -3; a < 5; a++) for (int b = -2; b < 4; b++) {
        char w[64]; snprintf(w, sizeof w, "add(%d,%d)", a, b); check(w, (uint32_t)call("add", a, b, 0, 0), (uint32_t)ref_add(a, b));
        snprintf(w, sizeof w, "cond(%d,%d)", a, b); check(w, (uint32_t)call("cond", a, b, 0, 0), (uint32_t)ref_cond(a, b));
        snprintf(w, sizeof w, "divs(%d,%d)", a * 1000 + 7, b); check(w, (uint32_t)call("divs", a * 1000 + 7, b, 0, 0), (uint32_t)ref_divs(a * 1000 + 7, b));
    }
    for (int n = 0; n < 20; n++) { char w[32]; snprintf(w, sizeof w, "fib(%d)", n); check(w, (uint32_t)call("fib", n, 0, 0, 0), (uint32_t)ref_fib(n)); }
    int *gv = (int *)(W + 0x80000000u); memcpy(gv, vals, sizeof vals);
    for (int n = 0; n <= 8; n++) check("sum", (uint32_t)call("sum", G(gv), n, 0, 0), (uint32_t)ref_sum(vals, n));
    char *gs = (char *)(W + 0x80001000u); char rs[32]; strcpy(gs, "hello, recompiled world"); strcpy(rs, gs);
    call("rev", G(gs), strlen(gs), 0, 0); ref_rev(rs, strlen(rs)); check("rev", strcmp(gs, rs) != 0, 0);
    u64 xs[] = {0, 1, 0xFFFFFFFFull, 0x123456789ABCDEFull, 0xFFFFFFFFFFFFFFFFull, 77};
    for (int i = 0; i < 6; i++) for (int j = 0; j < 6; j++) {
        check("mul64", call("mul64", (uint32_t)xs[i], xs[i] >> 32, (uint32_t)xs[j], xs[j] >> 32), ref_mul64(xs[i], xs[j]));
        check("sh64", call("sh64", (uint32_t)xs[i], xs[i] >> 32, j * 9, 0), (u64)ref_sh64(xs[i], j * 9));
    }
    u32 us[] = {0, 1, 7, 0x80000000u, 0xFFFFFFFFu, 123456789, 3};
    for (int i = 0; i < 7; i++) for (int j = 0; j < 7; j++) check("divu", (uint32_t)call("divu", us[i], us[j], 0, 0), ref_divu(us[i], us[j]));
    for (int i = 0; i < 7; i++) {
        check("clz", (uint32_t)call("clz_", us[i], 0, 0, 0), (uint32_t)ref_clz_(us[i]));
        check("bits", (uint32_t)call("bits", us[i], 0, 0, 0), ref_bits(us[i]));
    }
    for (int x = -2; x < 9; x++) check("sw", (uint32_t)call("sw", x, 0, 0, 0), (uint32_t)ref_sw(x));
    for (int k = 1; k < 5; k++) check("bump", (uint32_t)call("bump", k, 0, 0, 0), (uint32_t)ref_bump(k));
    struct pt ps[4] = {{3, 200, -5}, {-1000, 7, 1 << 20}, {32767, 255, 0}, {-32768, 0, -1}};
    struct pt *gp = (struct pt *)(W + 0x80002000u); memcpy(gp, ps, sizeof ps);
    check("pts", (uint32_t)call("pts", G(gp), 4, 0, 0), (uint32_t)ref_pts(ps, 4));
    uint32_t addf = a32_sym("add");
    check("callp", (uint32_t)call("callp", addf, 20, 0, 0), (uint32_t)(ref_add(20, 21) * 2));
    // seven arguments: the last three on the guest stack
    uint32_t sp = 0xE0000000u - 16; uint32_t *st = (uint32_t *)(W + sp); st[0] = 5; st[1] = (uint32_t)-6; st[2] = 7;
    C.sp = sp; check("many", (uint32_t)a32_call(&C, a32_sym("many"), 1, 2, 3, 4), (uint32_t)ref_many(1, 2, 3, 4, 5, -6, 7));
    printf("a32 test1: %d of %d checks agree\n", runs - fails, runs);
    return fails != 0;
}
