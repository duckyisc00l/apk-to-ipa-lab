// lx shim: small Android-only pieces found by the census: bionic's math helpers, ATrace (no-op), the few GLES 3.1 calls
// iOS's GLES lacks (no-op, logged once), AMediaMuxer (reports failure), AHardwareBuffer in plain memory, and
// mount-table / HAL lookups that have no iOS meaning.
#include "lx_shim.h"
#include <math.h>
#include <pthread.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>

ssize_t lxs_recvfrom(int fd, void *b, size_t n, int f, void *a, uint32_t *an);
static void once(const char *what) { lx_log(5, "lx", what); }
#define ONCE(msg) do { static int said; if (!said) { said = 1; once(msg); } } while (0)

// ---------- bionic math: FP_* values are bionic's, not Darwin's ----------
static int fpc(int c) { switch (c) { case FP_INFINITE: return 1; case FP_NAN: return 2; case FP_NORMAL: return 4; case FP_SUBNORMAL: return 8; default: return 16; } }
LXS(int, __fpclassifyd, double x) { return fpc(fpclassify(x)); }
LXS(int, __fpclassify, double x) { return fpc(fpclassify(x)); }
LXS(int, __fpclassifyf, float x) { return fpc(fpclassify(x)); }
LXS(int, __isfinite, double x) { return isfinite(x) != 0; }
LXS(int, __isfinitef, float x) { return isfinite(x) != 0; }
LXS(int, __isinf, double x) { return isinf(x) != 0; }
LXS(int, __isinff, float x) { return isinf(x) != 0; }
LXS(int, __isnan, double x) { return isnan(x) != 0; }
LXS(int, __isnanf, float x) { return isnan(x) != 0; }
LXS(int, __isnormal, double x) { return isnormal(x) != 0; }
LXS(int, __isnormalf, float x) { return isnormal(x) != 0; }
LXS(int, __signbit, double x) { return signbit(x) != 0; }
LXS(int, __signbitf, float x) { return signbit(x) != 0; }
LXS(int, isinf, double x) { return isinf(x) != 0; }
LXS(int, isnan, double x) { return isnan(x) != 0; }
LXS(int, isinff, float x) { return isinf(x) != 0; }
LXS(int, isnanf, float x) { return isnan(x) != 0; }
LXS(int, finite, double x) { return isfinite(x) != 0; }
LXS(int, finitef, float x) { return isfinite(x) != 0; }

LXS(ssize_t, __recvfrom_chk, int fd, void *b, size_t n, size_t bn, int f, void *a, uint32_t *an) {
  if (n > bn) abort();
  return lxs_recvfrom(fd, b, n, f, a, an);
}

// ---------- tracing (systrace): nothing records it on iOS ----------
LXS(int, ATrace_isEnabled, void) { return 0; }
LXS(void, ATrace_beginSection, const char *n) { (void)n; }
LXS(void, ATrace_endSection, void) {}
LXS(void, ATrace_beginAsyncSection, const char *n, int32_t c) { (void)n; (void)c; }
LXS(void, ATrace_endAsyncSection, const char *n, int32_t c) { (void)n; (void)c; }
LXS(void, ATrace_setCounter, const char *n, int64_t v) { (void)n; (void)v; }

// ---------- GLES 3.1 calls iOS's GLES (3.0) doesn't have ----------
LXS(void, glBindImageTexture, unsigned u, unsigned t, int l, unsigned char la, int y, unsigned a, unsigned f) {
  (void)u; (void)t; (void)l; (void)la; (void)y; (void)a; (void)f; ONCE("glBindImageTexture: GLES 3.1 isn't on iOS (ignored)"); }
LXS(void, glFramebufferParameteri, unsigned t, unsigned p, int v) { (void)t; (void)p; (void)v; ONCE("glFramebufferParameteri: GLES 3.1 isn't on iOS (ignored)"); }
LXS(void, glMemoryBarrier, unsigned b) { (void)b; }
LXS(void, glMemoryBarrierByRegion, unsigned b) { (void)b; }
LXS(void, glDispatchCompute, unsigned x, unsigned y, unsigned z) { (void)x; (void)y; (void)z; ONCE("glDispatchCompute: GPU compute (GLES 3.1) isn't on iOS (ignored)"); }

// ---------- AMediaMuxer: writing MP4 files from native code isn't carried yet; callers see a failure ----------
LXS(void *, AMediaMuxer_new, int fd, int fmt) { (void)fd; (void)fmt; ONCE("AMediaMuxer: recording to a video file from native code isn't supported yet"); return NULL; }
LXS(int, AMediaMuxer_delete, void *m) { (void)m; return 0; }
LXS(ssize_t, AMediaMuxer_addTrack, void *m, const void *f) { (void)m; (void)f; return -10000; }
LXS(int, AMediaMuxer_setOrientationHint, void *m, int d) { (void)m; (void)d; return -10000; }
LXS(int, AMediaMuxer_setLocation, void *m, float a, float b) { (void)m; (void)a; (void)b; return -10000; }
LXS(int, AMediaMuxer_start, void *m) { (void)m; return -10000; }
LXS(int, AMediaMuxer_stop, void *m) { (void)m; return -10000; }
LXS(int, AMediaMuxer_writeSampleData, void *m, size_t t, const uint8_t *d, const void *i) { (void)m; (void)t; (void)d; (void)i; return -10000; }

// ---------- AHardwareBuffer: a buffer in ordinary memory (enough for CPU readers/writers such as TFLite, image codecs) ----------
struct ahb_desc { uint32_t width, height, layers, format; uint64_t usage; uint32_t stride, rfu0; uint64_t rfu1; };
struct ahb { struct ahb_desc d; int refs; size_t size; unsigned char *px; };
static size_t ahb_bytes(const struct ahb_desc *d) {
  size_t px = (size_t)d->width * d->height * (d->layers ? d->layers : 1);
  switch (d->format) {
    case 1: case 2: case 0x2b: return px * 4;      // RGBA/RGBX 8888, RGBA 1010102
    case 3: return px * 3;                          // RGB 888
    case 4: return px * 2;                          // RGB 565
    case 0x16: return px * 8;                       // RGBA FP16
    case 0x21: return (size_t)d->width;             // BLOB
    case 0x23: return px + px / 2;                  // YUV 420
    case 0x38: return px;                           // R8
    default: return px * 4;
  }
}
LXS(int, AHardwareBuffer_allocate, const struct ahb_desc *d, struct ahb **out) {
  struct ahb *b = calloc(1, sizeof *b); if (!b) return -12;
  b->d = *d; b->d.stride = d->width; b->refs = 1; b->size = ahb_bytes(d);
  b->px = calloc(1, b->size ? b->size : 1); if (!b->px) { free(b); return -12; }
  *out = b; return 0;
}
static pthread_mutex_t ahb_mu = PTHREAD_MUTEX_INITIALIZER;
LXS(void, AHardwareBuffer_acquire, struct ahb *b) { if (b) { pthread_mutex_lock(&ahb_mu); b->refs++; pthread_mutex_unlock(&ahb_mu); } }
LXS(void, AHardwareBuffer_release, struct ahb *b) {
  if (!b) return;
  pthread_mutex_lock(&ahb_mu); int gone = --b->refs <= 0; pthread_mutex_unlock(&ahb_mu);
  if (gone) { free(b->px); free(b); }
}
LXS(void, AHardwareBuffer_describe, const struct ahb *b, struct ahb_desc *d) { *d = b->d; }
LXS(int, AHardwareBuffer_lock, struct ahb *b, uint64_t usage, int32_t fence, const void *rect, void **out) {
  (void)usage; (void)rect; if (fence >= 0) close(fence);
  *out = b->px; return 0;
}
LXS(int, AHardwareBuffer_unlock, struct ahb *b, int32_t *fence) { (void)b; if (fence) *fence = -1; return 0; }
LXS(int, AHardwareBuffer_isSupported, const struct ahb_desc *d) { (void)d; return 1; }
LXS(void *, AHardwareBuffer_toHardwareBuffer, void *env, struct ahb *b) { (void)env; (void)b; ONCE("AHardwareBuffer_toHardwareBuffer: no Java HardwareBuffer on this runtime"); return NULL; }
LXS(struct ahb *, AHardwareBuffer_fromHardwareBuffer, void *env, void *o) { (void)env; (void)o; return NULL; }

// ---------- no mount table, no hardware modules ----------
LXS(void *, getmntent, void *f) { (void)f; return NULL; }
LXS(char *, hasmntopt, const void *m, const char *o) { (void)m; (void)o; return NULL; }
LXS(int, hw_get_module, const char *id, const void **m) { (void)id; if (m) *m = NULL; return -2; }   // -ENOENT
