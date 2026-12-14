// lx shim: the media NDK (AMediaFormat, AMediaCodec, AMediaExtractor). AMediaFormat is a real key/value store, since
// apps build formats for their own use. The hardware decoders behind AMediaCodec and AMediaExtractor are Android's own,
// so here they answer "unsupported", and the libraries that use them (FFmpeg, VLC, mpv, ExoPlayer's native parts) fall back
// to their software decoders, as they do on Android devices without a hardware decoder.
#include "lx_shim.h"
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define LXD(type, name) type lxs_##name
enum { OK = 0, E_UNSUPPORTED = -10002, E_INVALID_OBJECT = -10003, E_INVALID_PARAMETER = -10004 };
LXD(const char *, AMEDIAFORMAT_KEY_MIME) = "mime";
LXD(const char *, AMEDIAFORMAT_KEY_WIDTH) = "width";
LXD(const char *, AMEDIAFORMAT_KEY_HEIGHT) = "height";
LXD(const char *, AMEDIAFORMAT_KEY_COLOR_FORMAT) = "color-format";
LXD(const char *, AMEDIAFORMAT_KEY_SAMPLE_RATE) = "sample-rate";
LXD(const char *, AMEDIAFORMAT_KEY_CHANNEL_COUNT) = "channel-count";
LXD(const char *, AMEDIAFORMAT_KEY_BIT_RATE) = "bitrate";
LXD(const char *, AMEDIAFORMAT_KEY_DURATION) = "durationUs";
LXD(const char *, AMEDIAFORMAT_KEY_FRAME_RATE) = "frame-rate";
LXD(const char *, AMEDIAFORMAT_KEY_I_FRAME_INTERVAL) = "i-frame-interval";
LXD(const char *, AMEDIAFORMAT_KEY_MAX_INPUT_SIZE) = "max-input-size";
LXD(const char *, AMEDIAFORMAT_KEY_LANGUAGE) = "language";
LXD(const char *, AMEDIAFORMAT_KEY_IS_ADTS) = "is-adts";
LXD(const char *, AMEDIAFORMAT_KEY_AAC_PROFILE) = "aac-profile";
LXD(const char *, AMEDIAFORMAT_KEY_CHANNEL_MASK) = "channel-mask";
LXD(const char *, AMEDIAFORMAT_KEY_CSD) = "csd";
LXD(const char *, AMEDIAFORMAT_KEY_CSD_0) = "csd-0";
LXD(const char *, AMEDIAFORMAT_KEY_CSD_1) = "csd-1";
LXD(const char *, AMEDIAFORMAT_KEY_CSD_2) = "csd-2";
LXD(const char *, AMEDIAFORMAT_KEY_ROTATION) = "rotation-degrees";
LXD(const char *, AMEDIAFORMAT_KEY_STRIDE) = "stride";
LXD(const char *, AMEDIAFORMAT_KEY_SLICE_HEIGHT) = "slice-height";
LXD(const char *, AMEDIAFORMAT_KEY_PCM_ENCODING) = "pcm-encoding";
LXD(const char *, AMEDIAFORMAT_KEY_MAX_WIDTH) = "max-width";
LXD(const char *, AMEDIAFORMAT_KEY_MAX_HEIGHT) = "max-height";
LXD(const char *, AMEDIAFORMAT_KEY_LOW_LATENCY) = "low-latency";
LXD(const char *, AMEDIAFORMAT_KEY_OPERATING_RATE) = "operating-rate";
LXD(const char *, AMEDIAFORMAT_KEY_PRIORITY) = "priority";
LXD(const char *, AMEDIAFORMAT_KEY_COLOR_RANGE) = "color-range";
LXD(const char *, AMEDIAFORMAT_KEY_COLOR_STANDARD) = "color-standard";
LXD(const char *, AMEDIAFORMAT_KEY_COLOR_TRANSFER) = "color-transfer";
LXD(const char *, AMEDIAFORMAT_KEY_PROFILE) = "profile";
LXD(const char *, AMEDIAFORMAT_KEY_LEVEL) = "level";
LXD(const char *, AMEDIAFORMAT_KEY_TRACK_ID) = "track-id";
LXD(const char *, AMEDIAFORMAT_KEY_DISPLAY_WIDTH) = "display-width";
LXD(const char *, AMEDIAFORMAT_KEY_DISPLAY_HEIGHT) = "display-height";
LXD(const char *, AMEDIAFORMAT_KEY_ENCODER_DELAY) = "encoder-delay";
LXD(const char *, AMEDIAFORMAT_KEY_ENCODER_PADDING) = "encoder-padding";
LXD(const char *, AMEDIAFORMAT_KEY_IS_DEFAULT) = "is-default";
LXD(const char *, AMEDIAFORMAT_KEY_IS_AUTOSELECT) = "is-autoselect";
LXD(const char *, AMEDIAFORMAT_KEY_IS_FORCED_SUBTITLE) = "is-forced-subtitle";
LXD(const char *, AMEDIAFORMAT_KEY_BITRATE_MODE) = "bitrate-mode";
LXD(const char *, AMEDIAFORMAT_KEY_COMPLEXITY) = "complexity";
LXD(const char *, AMEDIAFORMAT_KEY_LATENCY) = "latency";

enum { T_I32, T_I64, T_F, T_D, T_S, T_B, T_RECT };
struct kv { char *key; int t; union { int32_t i; int64_t l; float f; double d; char *s; struct { void *p; size_t n; } b; int32_t r[4]; } v; };
struct fmt { struct kv *e; int n, cap; char *str; };
static struct kv *find(struct fmt *f, const char *k) { for (int i = 0; i < f->n; i++) if (!strcmp(f->e[i].key, k)) return &f->e[i]; return NULL; }
static void drop(struct kv *e) { if (e->t == T_S) free(e->v.s); if (e->t == T_B) free(e->v.b.p); }
static struct kv *slot(struct fmt *f, const char *k) {
  struct kv *e = find(f, k); if (e) { drop(e); return e; }
  if (f->n == f->cap) { f->cap = f->cap ? f->cap * 2 : 8; f->e = realloc(f->e, f->cap * sizeof *f->e); }
  e = &f->e[f->n++]; memset(e, 0, sizeof *e); e->key = strdup(k); return e;
}
LXS(struct fmt *, AMediaFormat_new, void) { return calloc(1, sizeof(struct fmt)); }
LXS(int, AMediaFormat_delete, struct fmt *f) {
  if (!f) return E_INVALID_OBJECT;
  for (int i = 0; i < f->n; i++) { drop(&f->e[i]); free(f->e[i].key); }
  free(f->e); free(f->str); free(f); return OK;
}
LXS(int, AMediaFormat_clear, struct fmt *f) { for (int i = 0; i < f->n; i++) { drop(&f->e[i]); free(f->e[i].key); } f->n = 0; return OK; }
LXS(int, AMediaFormat_copy, struct fmt *to, struct fmt *from) {
  lxs_AMediaFormat_clear(to);
  for (int i = 0; i < from->n; i++) {
    struct kv *e = slot(to, from->e[i].key); e->t = from->e[i].t; e->v = from->e[i].v;
    if (e->t == T_S) e->v.s = strdup(from->e[i].v.s);
    if (e->t == T_B) { e->v.b.p = malloc(e->v.b.n); memcpy(e->v.b.p, from->e[i].v.b.p, e->v.b.n); }
  }
  return OK;
}
LXS(void, AMediaFormat_setInt32, struct fmt *f, const char *k, int32_t v) { struct kv *e = slot(f, k); e->t = T_I32; e->v.i = v; }
LXS(void, AMediaFormat_setInt64, struct fmt *f, const char *k, int64_t v) { struct kv *e = slot(f, k); e->t = T_I64; e->v.l = v; }
LXS(void, AMediaFormat_setFloat, struct fmt *f, const char *k, float v) { struct kv *e = slot(f, k); e->t = T_F; e->v.f = v; }
LXS(void, AMediaFormat_setDouble, struct fmt *f, const char *k, double v) { struct kv *e = slot(f, k); e->t = T_D; e->v.d = v; }
LXS(void, AMediaFormat_setSize, struct fmt *f, const char *k, size_t v) { struct kv *e = slot(f, k); e->t = T_I64; e->v.l = (int64_t)v; }
LXS(void, AMediaFormat_setString, struct fmt *f, const char *k, const char *v) { struct kv *e = slot(f, k); e->t = T_S; e->v.s = strdup(v ? v : ""); }
LXS(void, AMediaFormat_setBuffer, struct fmt *f, const char *k, const void *p, size_t n) { struct kv *e = slot(f, k); e->t = T_B; e->v.b.p = malloc(n); memcpy(e->v.b.p, p, n); e->v.b.n = n; }
LXS(void, AMediaFormat_setRect, struct fmt *f, const char *k, int32_t l, int32_t t, int32_t r, int32_t b) { struct kv *e = slot(f, k); e->t = T_RECT; e->v.r[0] = l; e->v.r[1] = t; e->v.r[2] = r; e->v.r[3] = b; }
LXS(int, AMediaFormat_getInt32, struct fmt *f, const char *k, int32_t *o) { struct kv *e = find(f, k); if (!e || e->t != T_I32) return 0; *o = e->v.i; return 1; }
LXS(int, AMediaFormat_getInt64, struct fmt *f, const char *k, int64_t *o) { struct kv *e = find(f, k); if (!e || e->t != T_I64) return 0; *o = e->v.l; return 1; }
LXS(int, AMediaFormat_getFloat, struct fmt *f, const char *k, float *o) { struct kv *e = find(f, k); if (!e || e->t != T_F) return 0; *o = e->v.f; return 1; }
LXS(int, AMediaFormat_getDouble, struct fmt *f, const char *k, double *o) { struct kv *e = find(f, k); if (!e || e->t != T_D) return 0; *o = e->v.d; return 1; }
LXS(int, AMediaFormat_getSize, struct fmt *f, const char *k, size_t *o) { struct kv *e = find(f, k); if (!e || e->t != T_I64) return 0; *o = (size_t)e->v.l; return 1; }
LXS(int, AMediaFormat_getString, struct fmt *f, const char *k, const char **o) { struct kv *e = find(f, k); if (!e || e->t != T_S) return 0; *o = e->v.s; return 1; }
LXS(int, AMediaFormat_getBuffer, struct fmt *f, const char *k, void **p, size_t *n) { struct kv *e = find(f, k); if (!e || e->t != T_B) return 0; *p = e->v.b.p; *n = e->v.b.n; return 1; }
LXS(int, AMediaFormat_getRect, struct fmt *f, const char *k, int32_t *l, int32_t *t, int32_t *r, int32_t *b) { struct kv *e = find(f, k); if (!e || e->t != T_RECT) return 0; *l = e->v.r[0]; *t = e->v.r[1]; *r = e->v.r[2]; *b = e->v.r[3]; return 1; }
LXS(const char *, AMediaFormat_toString, struct fmt *f) {
  size_t n = 2; for (int i = 0; i < f->n; i++) n += strlen(f->e[i].key) + 40 + (f->e[i].t == T_S ? strlen(f->e[i].v.s) : 0);
  free(f->str); f->str = malloc(n); char *p = f->str; p += sprintf(p, "{");
  for (int i = 0; i < f->n; i++) {
    struct kv *e = &f->e[i]; p += sprintf(p, "%s%s: ", i ? ", " : "", e->key);
    if (e->t == T_I32) p += sprintf(p, "int32(%d)", e->v.i); else if (e->t == T_I64) p += sprintf(p, "int64(%lld)", (long long)e->v.l);
    else if (e->t == T_F) p += sprintf(p, "float(%g)", e->v.f); else if (e->t == T_D) p += sprintf(p, "double(%g)", e->v.d);
    else if (e->t == T_S) p += sprintf(p, "string(%s)", e->v.s); else if (e->t == T_B) p += sprintf(p, "data(%zu bytes)", e->v.b.n);
    else p += sprintf(p, "rect(%d,%d,%d,%d)", e->v.r[0], e->v.r[1], e->v.r[2], e->v.r[3]);
  }
  sprintf(p, "}"); return f->str;
}
// no hardware decoders or encoders here: creation returns NULL, which callers treat as "not available"
LXS(void *, AMediaCodec_createDecoderByType, const char *mime) { (void)mime; return NULL; }
LXS(void *, AMediaCodec_createEncoderByType, const char *mime) { (void)mime; return NULL; }
LXS(void *, AMediaCodec_createCodecByName, const char *name) { (void)name; return NULL; }
LXS(int, AMediaCodec_configure, void *c) { (void)c; return E_INVALID_OBJECT; }
LXS(int, AMediaCodec_start, void *c) { (void)c; return E_INVALID_OBJECT; }
LXS(int, AMediaCodec_stop, void *c) { (void)c; return E_INVALID_OBJECT; }
LXS(int, AMediaCodec_flush, void *c) { (void)c; return E_INVALID_OBJECT; }
LXS(int, AMediaCodec_delete, void *c) { (void)c; return E_INVALID_OBJECT; }
LXS(int, AMediaCodec_releaseOutputBuffer, void *c) { (void)c; return E_INVALID_OBJECT; }
LXS(int, AMediaCodec_releaseOutputBufferAtTime, void *c) { (void)c; return E_INVALID_OBJECT; }
LXS(int, AMediaCodec_queueInputBuffer, void *c) { (void)c; return E_INVALID_OBJECT; }
LXS(int, AMediaCodec_setOutputSurface, void *c) { (void)c; return E_INVALID_OBJECT; }
LXS(int, AMediaCodec_setParameters, void *c) { (void)c; return E_INVALID_OBJECT; }
LXS(int, AMediaCodec_signalEndOfInputStream, void *c) { (void)c; return E_INVALID_OBJECT; }
LXS(int, AMediaCodec_setAsyncNotifyCallback, void *c) { (void)c; return E_INVALID_OBJECT; }
LXS(int, AMediaCodec_getName, void *c, char **out) { (void)c; if (out) *out = NULL; return E_INVALID_OBJECT; }
LXS(void, AMediaCodec_releaseName, void *c, char *n) { (void)c; free(n); }
LXS(ssize_t, AMediaCodec_dequeueInputBuffer, void *c, int64_t t) { (void)c; (void)t; return -1; }    // TRY_AGAIN_LATER
LXS(ssize_t, AMediaCodec_dequeueOutputBuffer, void *c, void *info, int64_t t) { (void)c; (void)info; (void)t; return -1; }
LXS(void *, AMediaCodec_getInputBuffer, void *c, size_t i, size_t *n) { (void)c; (void)i; if (n) *n = 0; return NULL; }
LXS(void *, AMediaCodec_getOutputBuffer, void *c, size_t i, size_t *n) { (void)c; (void)i; if (n) *n = 0; return NULL; }
LXS(struct fmt *, AMediaCodec_getOutputFormat, void *c) { (void)c; return lxs_AMediaFormat_new(); }
LXS(struct fmt *, AMediaCodec_getInputFormat, void *c) { (void)c; return lxs_AMediaFormat_new(); }
LXS(struct fmt *, AMediaCodec_getBufferFormat, void *c, size_t i) { (void)c; (void)i; return lxs_AMediaFormat_new(); }
LXS(int, AMediaCodecActionCode_isRecoverable, int a) { (void)a; return 0; }
LXS(int, AMediaCodecActionCode_isTransient, int a) { (void)a; return 0; }
// the extractor exists but can't open sources (its demuxers are Android's); callers then use their own
struct extractor { int dummy; };
LXS(struct extractor *, AMediaExtractor_new, void) { return calloc(1, sizeof(struct extractor)); }
LXS(int, AMediaExtractor_delete, struct extractor *x) { free(x); return OK; }
LXS(int, AMediaExtractor_setDataSourceFd, struct extractor *x, int fd, int64_t off, int64_t n) { (void)x; (void)fd; (void)off; (void)n; return E_UNSUPPORTED; }
LXS(int, AMediaExtractor_setDataSource, struct extractor *x, const char *loc) { (void)x; (void)loc; return E_UNSUPPORTED; }
LXS(int, AMediaExtractor_setDataSourceCustom, struct extractor *x, void *src) { (void)x; (void)src; return E_UNSUPPORTED; }
LXS(size_t, AMediaExtractor_getTrackCount, struct extractor *x) { (void)x; return 0; }
LXS(struct fmt *, AMediaExtractor_getTrackFormat, struct extractor *x, size_t i) { (void)x; (void)i; return lxs_AMediaFormat_new(); }
LXS(struct fmt *, AMediaExtractor_getFileFormat, struct extractor *x) { (void)x; return lxs_AMediaFormat_new(); }
LXS(int, AMediaExtractor_selectTrack, struct extractor *x, size_t i) { (void)x; (void)i; return E_INVALID_PARAMETER; }
LXS(int, AMediaExtractor_unselectTrack, struct extractor *x, size_t i) { (void)x; (void)i; return E_INVALID_PARAMETER; }
LXS(ssize_t, AMediaExtractor_readSampleData, struct extractor *x, uint8_t *b, size_t n) { (void)x; (void)b; (void)n; return -1; }
LXS(int, AMediaExtractor_advance, struct extractor *x) { (void)x; return 0; }
LXS(int64_t, AMediaExtractor_getSampleTime, struct extractor *x) { (void)x; return -1; }
LXS(int, AMediaExtractor_getSampleTrackIndex, struct extractor *x) { (void)x; return -1; }
LXS(uint32_t, AMediaExtractor_getSampleFlags, struct extractor *x) { (void)x; return 0; }
LXS(int, AMediaExtractor_seekTo, struct extractor *x, int64_t t, int mode) { (void)x; (void)t; (void)mode; return E_UNSUPPORTED; }
LXS(int64_t, AMediaExtractor_getCachedDuration, struct extractor *x) { (void)x; return -1; }
