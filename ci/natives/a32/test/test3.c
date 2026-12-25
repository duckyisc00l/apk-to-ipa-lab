// a32 test 3: C library calls from recompiled 32-bit code, against the same code built for 64-bit
#include <stdio.h>
#include <stdint.h>
#include <string.h>
#include <sys/mman.h>
#include "../a32rt.h"
int ref_list(int); int ref_fmt(char *, int, long long, double, const char *); int ref_fmt2(char *, unsigned);
int ref_grow(int); int ref_parse(const char *); int ref_zeroes(int);
static uint8_t *W; static struct a32ctx C; static int fails, runs;
#define G(p) ((uint32_t)((uint8_t *)(p) - W))
static void check(const char *what, uint64_t got, uint64_t want) {
    runs++; if (got != want) { fails++; printf("FAIL %s: got %#llx want %#llx\n", what, (unsigned long long)got, (unsigned long long)want); }
}
static uint32_t call(const char *f, uint32_t a, uint32_t b, uint32_t c, uint32_t d) { C.sp = 0xE0000000u; return (uint32_t)a32_call(&C, a32_sym(f), a, b, c, d); }
int main(void) {
    W = mmap(0, 1ull << 32, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANONYMOUS | MAP_NORESERVE, -1, 0);
    C.window = W; int miss = a32_init(W); check("imports bound", miss, 0);
    for (int n = 0; n < 300; n += 37) check("list", call("list", n, 0, 0, 0), ref_list(n));
    for (int n = 1; n < 200; n += 23) check("grow", call("grow", n, 0, 0, 0), ref_grow(n));
    for (int n = 1; n < 5000; n += 999) check("zeroes", call("zeroes", n, 0, 0, 0), ref_zeroes(n));
    char *gs = (char *)W + 0x80000000u; const char *ins[] = {"42 3.25tail", "0x1F -1.5", "-17 0.004xyz", "077 1e2!"};
    for (int k = 0; k < 4; k++) { strcpy(gs, ins[k]); check(ins[k], call("parse", G(gs), 0, 0, 0), (uint32_t)ref_parse(ins[k])); }
    char *go = (char *)W + 0x80001000u, lo[256]; strcpy(gs, "hello");
    double d = 3.14159; uint64_t du; memcpy(&du, &d, 8); long long b = -1234567890123LL;
    // fmt(out, a, b, d, s): out r0, a r1, b r2:r3, d on stack (8-aligned), s after it
    uint32_t sp = 0xE0000000u - 32; uint32_t *st = (uint32_t *)(W + sp);
    st[0] = (uint32_t)du; st[1] = du >> 32; st[2] = G(gs);
    C.sp = sp; uint32_t n1 = (uint32_t)a32_call(&C, a32_sym("fmt"), G(go), 77, (uint32_t)b, (uint64_t)b >> 32);
    uint32_t n2 = ref_fmt(lo, 77, b, d, "hello");
    check("fmt len", n1, n2); runs++; if (strcmp(go, lo)) { fails++; printf("FAIL fmt: '%s' vs '%s'\n", go, lo); }
    n1 = call("fmt2", G(go), 4000000123u, 0, 0); n2 = ref_fmt2(lo, 4000000123u);
    check("fmt2 len", n1, n2); runs++; if (strcmp(go, lo)) { fails++; printf("FAIL fmt2: '%s' vs '%s'\n", go, lo); }
    printf("a32 test3: %d of %d checks agree\n", runs - fails, runs);
    return fails != 0;
}
