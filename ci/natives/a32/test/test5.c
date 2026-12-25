// a32 test 5: NEON forms from Unity's engine, tst with register shifts, subtracted post-index loads
#include <stdio.h>
#include <stdint.h>
#include <string.h>
#include <sys/mman.h>
#include "../a32rt.h"
typedef unsigned u32;
void ref_fconst(float *); void ref_shlreg(int *, const int *); void ref_narrow(short *); void ref_insert(u32 *);
void ref_pairs(unsigned char *); void ref_immops(u32 *); u32 ref_tstreg(u32, u32, u32, u32); u32 ref_tstlsr(u32, u32, u32, u32);
u32 ref_tstasr(u32, u32, u32, u32); u32 ref_ldpost(u32 *, u32);
void ref_sh64i(unsigned long long *); void ref_h16(const float *, unsigned short *, float *);
void ref_dupld(const unsigned *, unsigned *); void ref_widen(const unsigned short *, unsigned *);
void ref_sat(int *); u32 ref_rotimm(u32), ref_sw3(u32), ref_ldself(u32 *, u32), ref_postmix(u32 *); int ref_usat8(int), ref_ssat12(int), ref_usat0(int), ref_usat31(int), ref_ssat1(int), ref_ssat32(int), ref_usatsh(int), ref_ssatsh(int), ref_satflags(int, int);
static uint8_t *W; static struct a32ctx C; static int fails, runs, arm_mode = -1;
#define G(p) ((uint32_t)((uint8_t *)(p) - W))
static uint32_t call(const char *f, uint32_t a, uint32_t b, uint32_t c, uint32_t d) {
    uint32_t pc = a32_sym(f); if (!pc) { printf("no symbol %s\n", f); fails++; return 0; }
    C.sp = 0xE0000000u; return (uint32_t)a32_call(&C, pc, a, b, c, d);
}
static void cmpmem(const char *what, const void *a, const void *b, int n) {
    runs++; if (memcmp(a, b, n)) { fails++; printf("FAIL %s:", what); for (int i = 0; i < n; i++) printf(" %02x/%02x", ((uint8_t *)a)[i], ((uint8_t *)b)[i]); printf("\n"); }
}
static uint32_t seed = 12345; static uint32_t rnd(void) { seed = seed * 1103515245u + 12345u; return seed ^ (seed >> 15); }
int main(void) {
    W = mmap(0, 1ull << 32, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANONYMOUS | MAP_NORESERVE, -1, 0);
    C.window = W; C.tp = 0xD0000000u; a32_init(W);
    uint8_t *g = W + 0x80000000u, *g2 = W + 0x80010000u, buf[256], sb[64];
    for (int round = 0; round < 40; round++) {
        for (int i = 0; i < 256; i++) buf[i] = rnd();
        float *f = (float *)buf; for (int i = 0; i < 12; i++) f[i] = (float)(int)(rnd() % 2000) / 8.0f - 100.0f;
        memcpy(g, buf, 256); call("fconst", G(g), 0, 0, 0); ref_fconst((float *)buf); cmpmem("fconst", g, buf, 48);
        for (int i = 0; i < 256; i++) buf[i] = rnd();
        for (int i = 0; i < 64; i++) sb[i] = (uint8_t)((int)(rnd() % 80) - 40);   // shift counts -40..39 per byte
        int *si = (int *)sb; for (int i = 0; i < 4; i++) si[i] = (int)(signed char)sb[i * 4];
        short *ss = (short *)sb; if (round & 1) for (int i = 0; i < 4; i++) ss[i] = (short)(signed char)sb[i];
        memcpy(g, buf, 256); memcpy(g2, sb, 64); call("shlreg", G(g), G(g2), 0, 0); ref_shlreg((int *)buf, (int *)sb); cmpmem("shlreg", g, buf, 72);
        for (int i = 0; i < 256; i++) buf[i] = rnd();
        memcpy(g, buf, 256); call("narrow", G(g), 0, 0, 0); ref_narrow((short *)buf); cmpmem("narrow", g, buf, 56);
        memcpy(g, buf, 256); call("insert", G(g), 0, 0, 0); ref_insert((u32 *)buf); cmpmem("insert", g, buf, 72);
        memcpy(g, buf, 256); call("pairs", G(g), 0, 0, 0); ref_pairs(buf); cmpmem("pairs", g, buf, 56);
        memcpy(g, buf, 256); call("dupld", G(g), G(g + 128), 0, 0); ref_dupld((u32 *)buf, (u32 *)(buf + 128)); cmpmem("dupld", g + 128, buf + 128, 24);
        memcpy(g, buf, 256); call("widen", G(g), G(g + 128), 0, 0); ref_widen((unsigned short *)buf, (u32 *)(buf + 128)); cmpmem("widen", g + 128, buf + 128, 48);
        memcpy(g, buf, 256); call("sh64i", G(g), 0, 0, 0); ref_sh64i((unsigned long long *)buf); cmpmem("sh64i", g, buf, 64);
        { float *hf = (float *)buf; for (int i = 0; i < 4; i++) hf[i] = (float)((int)(rnd() % 20000) - 10000) / 7.0f; if (round == 3) hf[0] = 70000.0f; if (round == 4) hf[1] = 1e-6f;
          memcpy(g, buf, 256); call("h16", G(g), G(g + 64), G(g + 96), 0); ref_h16((float *)buf, (unsigned short *)(buf + 64), (float *)(buf + 96)); cmpmem("h16", g + 64, buf + 64, 48); }
        memcpy(g, buf, 256); call("immops", G(g), 0, 0, 0); ref_immops((u32 *)buf); cmpmem("immops", g, buf, 56);
        { short *s = (short *)buf; if (round == 2) { s[0] = -32768; s[8] = -32768; s[1] = 32767; s[9] = -32768; }
          memcpy(g, buf, 256); call("sat", G(g), 0, 0, 0); ref_sat((int *)buf); cmpmem("sat", g, buf, 112); }
        { static const char *fs[] = {"usat8", "ssat12", "usat0", "usat31", "ssat1", "ssat32", "usatsh", "ssatsh"};
          static int (*rf[])(int) = {ref_usat8, ref_ssat12, ref_usat0, ref_usat31, ref_ssat1, ref_ssat32, ref_usatsh, ref_ssatsh};
          int xs[] = {(int)rnd(), (int)(rnd() % 600) - 300, (int)(rnd() % 9000) - 4500, 0, -1, 255, 256, (int)0x80000000u, 0x7fffffff};
          for (int f = 0; f < 8; f++) for (int k = 0; k < 9; k++) { u32 x = call(fs[f], (u32)xs[k], 0, 0, 0); u32 y = (u32)rf[f](xs[k]); char w[48]; snprintf(w, sizeof w, "%s(%d)", fs[f], xs[k]); cmpmem(w, &x, &y, 4); }
          for (int k = 0; k < 9; k++) { u32 x = call("satflags", (u32)xs[k], (u32)xs[(k + 3) % 9], 0, 0); u32 y = (u32)ref_satflags(xs[k], xs[(k + 3) % 9]); cmpmem("satflags", &x, &y, 4); } }
        if (arm_mode < 0) arm_mode = call("tstreg", 0, 0, 0, 0) != 0xFFFFFFFFu;
        if (arm_mode) {
            u32 a = rnd(), b = rnd(), cs[] = {0, 1, 5, 31, 32, 33, 40, 255, 256, 0x1234, 0x120 + (rnd() & 63)};
            if (round & 1) a = 0;
            for (int k = 0; k < 11; k++) for (u32 cin = 0; cin < 2; cin++) {
                u32 x, y; char w[64];
                snprintf(w, sizeof w, "tstreg(%#x,%#x,%u,%u)", a, b, cs[k], cin); x = call("tstreg", a, b, cs[k], cin); y = ref_tstreg(a, b, cs[k], cin); cmpmem(w, &x, &y, 4);
                snprintf(w, sizeof w, "tstlsr(%#x,%#x,%u,%u)", a, b, cs[k], cin); x = call("tstlsr", a, b, cs[k], cin); y = ref_tstlsr(a, b, cs[k], cin); cmpmem(w, &x, &y, 4);
                snprintf(w, sizeof w, "tstasr(%#x,%#x,%u,%u)", a, b, cs[k], cin); x = call("tstasr", a, b, cs[k], cin); y = ref_tstasr(a, b, cs[k], cin); cmpmem(w, &x, &y, 4);
            }
            u32 *p = (u32 *)(g + 128); memcpy(g, buf, 256); u32 k = (rnd() % 32) * 4;
            u32 x = call("ldpost", G(p), k, 0, 0), y = ref_ldpost((u32 *)(buf + 128), k); cmpmem("ldpost", &x, &y, 4);
            x = call("ldself", G(p), k, 0, 0); y = ref_ldself((u32 *)(buf + 128), k); cmpmem("ldr r0, [rB], r0", &x, &y, 4);
            { u32 *q = (u32 *)(g + 160); memcpy(g, buf, 256); x = call("postmix", G(q), 0, 0, 0); y = ref_postmix((u32 *)(buf + 160)); cmpmem("ARM post-indexed ldrh/ldrsb/strh/ldrd", &x, &y, 4); cmpmem("strh written", g + 150, buf + 150, 40); }
            u32 ra = rnd(), rx = call("rotimm", ra, 0, 0, 0), ry = ref_rotimm(ra); cmpmem("rotated constant", &rx, &ry, 4);
            u32 sx = call("sw3", ra, 0, 0, 0), sy = ref_sw3(ra); cmpmem("ARM switch", &sx, &sy, 4);
        }
    }
    printf("a32 test5: %d of %d checks agree%s\n", runs - fails, runs, arm_mode ? "" : " (ARM-mode-only checks skipped in Thumb)");
    return fails != 0;
}
