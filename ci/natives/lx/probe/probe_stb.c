// Decodes PNGs with stb_image (the decoder libGDX, raylib and many games carry in their .so) and checks every pixel.
// Built into libprobe.so by the NDK; probe_png.h comes from gen_png.py at build time.
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#define STB_IMAGE_IMPLEMENTATION
#define STBI_ONLY_PNG
#define STBI_NO_STDIO
#define STBI_NO_HDR
#define STBI_NO_LINEAR
#include "stb_image.h"
#include "probe_png.h"

static int one(char *out, int *pos, int n, const char *name, const unsigned char *d, int len, int w, int h, int ch,
               unsigned hash) {
  int x = 0, y = 0, c = 0;
  unsigned char *p = stbi_load_from_memory(d, len, &x, &y, &c, 0);
  if (!p) { *pos += snprintf(out + *pos, n - *pos, "FAIL png %s: %s\n", name, stbi_failure_reason()); return 0; }
  unsigned hs = 2166136261u;
  for (long i = 0; i < (long)x * y * c; i++) hs = (hs ^ p[i]) * 16777619u;
  int ok = x == w && y == h && c == ch && hs == hash;
  *pos += snprintf(out + *pos, n - *pos, "%s png %s: %dx%dx%d hash %08x (want %08x)\n", ok ? "PASS" : "FAIL", name, x, y, c,
                   hs, hash);
  stbi_image_free(p);
  return ok;
}

__attribute__((visibility("default"))) int lx_probe_stb(char *out, int n) {
  int pos = 0, ok = 0, cnt = (int)(sizeof png_cases / sizeof *png_cases);
  out[0] = 0;
  for (int i = 0; i < cnt; i++) {
    const struct png_case *c = &png_cases[i];
    ok += one(out, &pos, n, c->name, c->d, c->len, c->w, c->h, c->ch, c->hash);
  }
  return ok * 1000 + cnt;  // like lx_probe_run: passed * 1000 + total
}
