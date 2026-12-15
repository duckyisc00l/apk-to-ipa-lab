// Decodes pictures with an app's own translated libGDX library (gdx2d_load, the code behind Pixmap) on macOS, and
// with stb_image built for the Mac as the reference, so a picture the app calls corrupt can be checked outside it.
// Usage: pngcheck LIB.so FILE... (the gen_png.py test pictures run first).
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdint.h>
#include <signal.h>
#include <execinfo.h>
#include <unistd.h>
#define STB_IMAGE_IMPLEMENTATION
#define STBI_NO_STDIO
#include "stb_image.h"
#include "probe_png.h"
void lx_start(void);
void *lx_sym(const char *lib, const char *name);
extern char lx0_t[] __asm__("lx0_t"), lx0_d[] __asm__("lx0_d");
static void on_fault(int sig) {
  void *f[64]; int n = backtrace(f, 64);
  fprintf(stderr, "signal %d\n", sig);
  for (int i = 0; i < n; i++) {
    char *a = f[i];
    if (a >= lx0_t && a < lx0_d) fprintf(stderr, "  #%d lib+0x%lx\n", i, (long)(a - lx0_t));
    else { char **s = backtrace_symbols(&f[i], 1); fprintf(stderr, "  #%d %s\n", i, s ? s[0] : "?"); }
  }
  _exit(128 + sig);
}
typedef struct { uint32_t width, height, format, blend, scale; const unsigned char *pixels; } gdx2d_pixmap;
static gdx2d_pixmap *(*g_load)(const unsigned char *, uint32_t);
static const char *(*g_reason)(void);
static unsigned char *(*s_load)(const unsigned char *, int, int *, int *, int *, int);
static const char *(*s_reason)(void);
static unsigned fnv(const unsigned char *p, long n) { unsigned h = 2166136261u; for (long i = 0; i < n; i++) h = (h ^ p[i]) * 16777619u; return h; }
static int check(const char *name, const unsigned char *d, int len) {
  int w = 0, h = 0, c = 0;
  unsigned char *ref = stbi_load_from_memory(d, len, &w, &h, &c, 0);
  unsigned rh = ref ? fnv(ref, (long)w * h * c) : 0;
  printf("%s (%d bytes): Mac stb %s %dx%dx%d hash %08x\n", name, len, ref ? "ok" : stbi_failure_reason(), w, h, c, rh);
  int ok = 1;
  if (g_load) {
    gdx2d_pixmap *p = g_load(d, (uint32_t)len);
    if (!p) { printf("  FAIL translated gdx2d_load: %s\n", g_reason ? g_reason() : "?"); ok = 0; }
    else {
      unsigned gh = fnv(p->pixels, (long)p->width * p->height * p->format);
      int same = ref && p->width == (uint32_t)w && p->height == (uint32_t)h && p->format == (uint32_t)c && gh == rh;
      printf("  %s translated gdx2d_load %ux%u format %u hash %08x\n", same ? "PASS" : "FAIL", p->width, p->height, p->format, gh);
      ok = same;
    }
  }
  if (s_load) {
    int w2 = 0, h2 = 0, c2 = 0; unsigned char *q = s_load(d, len, &w2, &h2, &c2, 0);
    if (!q) { printf("  FAIL translated stbi_load_from_memory: %s\n", s_reason ? s_reason() : "?"); ok = 0; }
    else {
      unsigned qh = fnv(q, (long)w2 * h2 * c2); int same = ref && w2 == w && h2 == h && c2 == c && qh == rh;
      printf("  %s translated stbi_load_from_memory %dx%dx%d hash %08x\n", same ? "PASS" : "FAIL", w2, h2, c2, qh); ok &= same;
    }
  }
  free(ref);
  return ok;
}
int main(int argc, char **argv) {
  signal(SIGSEGV, on_fault); signal(SIGBUS, on_fault); signal(SIGABRT, on_fault); signal(SIGILL, on_fault); signal(SIGTRAP, on_fault);
  setvbuf(stdout, NULL, _IONBF, 0);
  if (argc < 2) { fprintf(stderr, "usage: pngcheck LIB.so FILE...\n"); return 2; }
  const char *lib = argv[1];
  lx_start();
  g_load = lx_sym(lib, "gdx2d_load"); g_reason = lx_sym(lib, "gdx2d_get_failure_reason");
  s_load = lx_sym(lib, "stbi_load_from_memory"); s_reason = lx_sym(lib, "stbi_failure_reason");
  printf("%s exports: gdx2d_load %s, gdx2d_get_failure_reason %s, stbi_load_from_memory %s, stbi_failure_reason %s\n", lib,
         g_load ? "yes" : "no", g_reason ? "yes" : "no", s_load ? "yes" : "no", s_reason ? "yes" : "no");
  if (!g_load && !s_load) return 2;
  int pass = 0, total = 0;
  for (size_t i = 0; i < sizeof png_cases / sizeof *png_cases; i++, total++) pass += check(png_cases[i].name, png_cases[i].d, png_cases[i].len);
  for (int i = 2; i < argc; i++, total++) {
    FILE *f = fopen(argv[i], "rb"); if (!f) { printf("FAIL cannot open %s\n", argv[i]); continue; }
    fseek(f, 0, SEEK_END); long n = ftell(f); fseek(f, 0, SEEK_SET);
    unsigned char *d = malloc(n); fread(d, 1, n, f); fclose(f);
    printf("  first bytes %02x %02x %02x %02x %02x %02x %02x %02x, chunks:", d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7]);
    for (long o = 8, k = 0; o + 8 <= n && k < 12; k++) { unsigned L = (unsigned)d[o] << 24 | d[o+1] << 16 | d[o+2] << 8 | d[o+3]; printf(" %.4s:%u", (char *)d + o + 4, L); o += 12 + L; }
    printf("\n");
    pass += check(argv[i], d, (int)n); free(d);
  }
  printf("TOTAL %d of %d\n", pass, total);
  return pass == total ? 0 : 1;
}
