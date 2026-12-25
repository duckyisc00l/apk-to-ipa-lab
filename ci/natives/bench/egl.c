/* Screens and GL on the bench: an ANativeWindow is a picture in memory, EGL is Mesa's (drawn by the processor) on
   off-screen surfaces, and each eglSwapBuffers copies the frame into the window's picture, which the bench's
   screenshots show in the view's place. What an app may use is held to what an iPhone has: OpenGL ES 3.0, and only
   the GL functions the iPhone shim carries (../lx/shim/gl.txt). */
#define _GNU_SOURCE
#include <dlfcn.h>
#include <pthread.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include "../lx/shim/lx_shim.h"
#define V __attribute__((visibility("default")))
#define F(ret, name, ...) V ret lxs_##name(__VA_ARGS__)
void *lx_shim_sym(const char *n); const char *lx_gpu_name(void);
extern const char *const bench_gl_names[]; extern const long bench_gl_count;   // gl.txt, made by build.sh

// ---------- windows ----------
struct lx_window { int magic, refs, lw, lh, w, h, fmt; uint32_t *px; int pw, ph; long frames; uint32_t *cpu; int cw, ch; };
static pthread_mutex_t wm = PTHREAD_MUTEX_INITIALIZER;
struct lx_window *bench_window(struct lx_window *w, int lw, int lh) {
  pthread_mutex_lock(&wm); if (!w) { w = calloc(1, sizeof *w); w->magic = 0x5f776e64; w->fmt = 1; } w->lw = lw; w->lh = lh; pthread_mutex_unlock(&wm); return w; }
struct lx_window *lx_window_for_layer(void *p) { struct lx_window *w = p; if (w) w->refs++; return w; }
long bench_window_read(struct lx_window *w, int *size, uint32_t *out, int cap) {   // the last frame, top row first, 0xAARRGGBB
  pthread_mutex_lock(&wm); size[0] = w->pw; size[1] = w->ph; if (out && w->px && cap >= w->pw * w->ph) memcpy(out, w->px, (size_t)w->pw * w->ph * 4); long f = w->frames; pthread_mutex_unlock(&wm); return f; }
static void show(struct lx_window *w, const uint8_t *rgba, int W, int H, int flip) {
  pthread_mutex_lock(&wm);
  if (w->pw != W || w->ph != H) { free(w->px); w->px = malloc((size_t)W * H * 4 + 4); w->pw = W; w->ph = H; }
  for (int y = 0; y < H; y++) { const uint8_t *s = rgba + (size_t)(flip ? H - 1 - y : y) * W * 4; uint32_t *d = w->px + (size_t)y * W;
    for (int x = 0; x < W; x++, s += 4) d[x] = 0xff000000u | (uint32_t)s[0] << 16 | (uint32_t)s[1] << 8 | s[2]; }
  if (!w->frames++) fprintf(stderr, "bench: first frame, %dx%d\n", W, H);
  pthread_mutex_unlock(&wm); }
void bench_show(struct lx_window *w, const uint8_t *rgba, int W, int H, int flip) { show(w, rgba, W, H, flip); }   // vulkan.c
struct wenv { void **table; void *real; };
F(struct lx_window *, ANativeWindow_fromSurface, struct wenv *env, void *surface) {
  if (!surface) return NULL; void *real = env->real; void **t = *(void ***)real;
  void *cls = ((void *(*)(void *, void *))t[31])(real, surface);
  void *mid = ((void *(*)(void *, void *, const char *, const char *))t[33])(real, cls, "lab$nativeLayer", "()J");
  if (!mid) { ((void (*)(void *))t[17])(real); return NULL; }
  struct lx_window *w = (struct lx_window *)(intptr_t)((int64_t (*)(void *, void *, void *, const void *))t[54])(real, surface, mid, NULL);
  if (!w) { lx_log(5, "lx", "ANativeWindow_fromSurface: the Surface's layer isn't made yet"); return NULL; }
  if (!w->refs++) { char m[96]; snprintf(m, sizeof m, "ANativeWindow from a Surface: %dx%d", w->lw, w->lh); lx_log(4, "lx", m); }
  return w; }
F(void, ANativeWindow_acquire, struct lx_window *w) { if (w) __atomic_add_fetch(&w->refs, 1, __ATOMIC_SEQ_CST); }
F(void, ANativeWindow_release, struct lx_window *w) { if (w && w->refs > 0) __atomic_sub_fetch(&w->refs, 1, __ATOMIC_SEQ_CST); }
// the window's own size, as Android answers it; its buffers can have another (setBuffersGeometry)
F(int, ANativeWindow_getWidth, struct lx_window *w) { return w->lw; }
F(int, ANativeWindow_getHeight, struct lx_window *w) { return w->lh; }
void bench_window_size(struct lx_window *w, int *W, int *H) { *W = w->w > 0 ? w->w : w->lw; *H = w->h > 0 ? w->h : w->lh; }
void *lx_window_layer(void *w) { return w; }   // the Metal layer lx_vulkan.c asks for: here the window itself
F(int, ANativeWindow_getFormat, struct lx_window *w) { return w->fmt; }
F(int, ANativeWindow_setBuffersGeometry, struct lx_window *w, int a, int b, int f) { w->w = a; w->h = b; if (f) w->fmt = f; return 0; }
F(int, ANativeWindow_setBuffersTransform, struct lx_window *w, int t) { (void)w; (void)t; return 0; }
F(int, ANativeWindow_setFrameRate, struct lx_window *w, float r, int c) { (void)w; (void)r; (void)c; return 0; }
F(int, ANativeWindow_setFrameRateWithChangeStrategy, struct lx_window *w, float r, int c, int s) { (void)w; (void)r; (void)c; (void)s; return 0; }
F(int, ANativeWindow_setBuffersDataSpace, struct lx_window *w, int d) { (void)w; (void)d; return 0; }
struct wbuf { int32_t width, height, stride, format; void *bits; uint32_t reserved[6]; };
F(int, ANativeWindow_lock, struct lx_window *w, struct wbuf *o, void *dirty) { (void)dirty; int a, b; bench_window_size(w, &a, &b); if (a <= 0 || b <= 0) return -22;
  if (!w->cpu || w->cw != a || w->ch != b) { free(w->cpu); w->cpu = calloc((size_t)a * b, 4); w->cw = a; w->ch = b; }
  o->width = a; o->height = b; o->stride = a; o->format = w->fmt == 4 ? 4 : 1; o->bits = w->cpu; return 0; }
F(int, ANativeWindow_unlockAndPost, struct lx_window *w) { if (!w->cpu) return -22; if (w->fmt != 4) show(w, (uint8_t *)w->cpu, w->cw, w->ch, 0); return 0; }

// ---------- EGL and GL, from Mesa ----------
typedef void *P;
static void *LE, *LG; static P (*getproc)(const char *); static pthread_once_t once = PTHREAD_ONCE_INIT;
static void open_(void) {
  LE = dlopen("libEGL.so.1", RTLD_NOW | RTLD_LOCAL); LG = dlopen("libGLESv2.so.2", RTLD_NOW | RTLD_LOCAL);
  if (!LE || !LG) fprintf(stderr, "bench: no Mesa GL here (%s): nothing is drawn\n", dlerror());
  if (LE) getproc = (P (*)(const char *))dlsym(LE, "eglGetProcAddress"); }
static P real_(const char *n) { pthread_once(&once, open_); P p = NULL; if (n[0] == 'g' && LG) p = dlsym(LG, n); if (!p && LE) p = dlsym(LE, n); if (!p && getproc) p = getproc(n); return p; }
void *bench_real(const char *n) { return real_(n); }   // vulkan.c
#define R(ret, name, ...) static ret (*r_)(__VA_ARGS__); if (!r_) r_ = (ret (*)(__VA_ARGS__))real_(#name)
static int name_cmp(const void *a, const void *b) { return strcmp((const char *)a, *(const char *const *)b); }
void *bench_gl(const char *n) {
  if (!strncmp(n, "egl", 3) && n[3] >= 'A' && n[3] <= 'Z') return real_(n);
  if (!strncmp(n, "gl", 2) && n[2] >= 'A' && n[2] <= 'Z') return bsearch(n, bench_gl_names, (size_t)bench_gl_count, sizeof(char *), name_cmp) ? real_(n) : NULL;   // not on iPhone: not here either
  return NULL; }
#define EGL_SURFACE_TYPE 0x3033
F(P, eglGetDisplay, P n) { (void)n; static P d; if (!d) { R(P, eglGetPlatformDisplay, unsigned, P, const intptr_t *); if (!r_) return NULL; d = r_(0x31DD /* surfaceless */, NULL, NULL); } return d; }
F(P, eglGetPlatformDisplay, unsigned p, P n, const intptr_t *a) { (void)p; (void)n; (void)a; return lxs_eglGetDisplay(NULL); }
F(P, eglGetPlatformDisplayEXT, unsigned p, P n, const int *a) { (void)p; (void)n; (void)a; return lxs_eglGetDisplay(NULL); }
F(unsigned, eglTerminate, P d) { (void)d; return 1; }
F(unsigned, eglChooseConfig, P d, const int *a, P *c, int n, int *out) { R(unsigned, eglChooseConfig, P, const int *, P *, int, int *); if (!r_) return 0;
  int b[128], k = 0, st = 0; for (; a && a[0] != 0x3038 && k < 120; a += 2) { int key = a[0], v = a[1];
    if (key == EGL_SURFACE_TYPE) { v = 1 /* pbuffer */; st = 1; } if (key == 0x3142 /* RECORDABLE_ANDROID */ || key == 0x314A /* FRAMEBUFFER_TARGET_ANDROID */ || key == 0x302E /* NATIVE_VISUAL_ID */) continue; if (key == 0x3040 && v > 0) v &= ~8; b[k++] = key; b[k++] = v; }
  if (!st) { b[k++] = EGL_SURFACE_TYPE; b[k++] = 1; } b[k] = 0x3038; return r_(d, b, c, n, out); }
F(unsigned, eglGetConfigAttrib, P d, P c, int a, int *v) { R(unsigned, eglGetConfigAttrib, P, P, int, int *); if (!r_) return 0; unsigned r = r_(d, c, a, v);
  if (r && a == EGL_SURFACE_TYPE) *v |= 4; if (r && a == 0x302E) *v = 1; return r; }
static __thread int err_;   // an error of our own making, asked for once by eglGetError
F(int, eglGetError, void) { if (err_) { int e = err_; err_ = 0; return e; } R(int, eglGetError, void); return r_ ? r_() : 0x3000; }
// like ../lx/shim/lx_egl.c on iPhone: asked for OpenGL ES 3.1 or 3.2, it makes a 3.0 context, and the app reads the version it got
F(P, eglCreateContext, P d, P c, P share, const int *a) { R(P, eglCreateContext, P, P, P, const int *); if (!r_) return NULL; int maj = 1, min = 0;
  for (const int *q = a; q && q[0] != 0x3038; q += 2) { if (q[0] == 0x3098) maj = q[1]; if (q[0] == 0x30FB) min = q[1]; }
  if (maj > 3 || (maj == 3 && min > 0)) { static int said; if (said++ < 3) { char m[120]; snprintf(m, sizeof m, "the app asks for OpenGL ES %d.%d; iPhones stop at 3.0", maj, min); lx_log(4, "lx", m); } }
  int at[] = { 0x3098, maj >= 3 ? 3 : maj, 0x3038 }; return r_(d, c, share, at); }
struct surf { P egl; struct lx_window *w; int W, H; struct surf *next; }; static struct surf *surfs; static pthread_mutex_t sm = PTHREAD_MUTEX_INITIALIZER;
static struct surf *surf_of(P e) { pthread_mutex_lock(&sm); struct surf *s = surfs; while (s && s->egl != e) s = s->next; pthread_mutex_unlock(&sm); return s; }
F(P, eglCreateWindowSurface, P d, P c, struct lx_window *w, const int *a) { (void)a; R(P, eglCreatePbufferSurface, P, P, const int *); if (!r_ || !w || w->magic != 0x5f776e64) return NULL;
  int W, H; bench_window_size(w, &W, &H); int at[] = { 0x3057, W > 0 ? W : 1, 0x3056, H > 0 ? H : 1, 0x3038 };
  P e = r_(d, c, at); if (!e) { fprintf(stderr, "bench: Mesa wouldn't make a %dx%d surface\n", W, H); return NULL; }
  struct surf *s = calloc(1, sizeof *s); s->egl = e; s->w = w; s->W = at[1]; s->H = at[3]; lxs_ANativeWindow_acquire(w); pthread_mutex_lock(&sm); s->next = surfs; surfs = s; pthread_mutex_unlock(&sm); return e; }
F(P, eglCreatePlatformWindowSurface, P d, P c, struct lx_window *w, const intptr_t *a) { (void)a; return lxs_eglCreateWindowSurface(d, c, w, NULL); }
F(unsigned, eglDestroySurface, P d, P e) { R(unsigned, eglDestroySurface, P, P); struct surf *s = surf_of(e);
  if (s) { pthread_mutex_lock(&sm); struct surf **p = &surfs; while (*p != s) p = &(*p)->next; *p = s->next; pthread_mutex_unlock(&sm); lxs_ANativeWindow_release(s->w); free(s); } return r_ ? r_(d, e) : 1; }
F(unsigned, eglSwapInterval, P d, int n) { (void)d; (void)n; return 1; }
F(unsigned, eglSwapBuffers, P d, P e) { struct surf *s = surf_of(e); if (!s) { R(unsigned, eglSwapBuffers, P, P); return r_ ? r_(d, e) : 1; }
  static void (*rp)(int, int, int, int, unsigned, unsigned, void *), (*bf)(unsigned, unsigned), (*gi)(unsigned, int *), (*ps)(unsigned, int), (*bb)(unsigned, unsigned);
  if (!rp) { rp = real_("glReadPixels"); bf = real_("glBindFramebuffer"); gi = real_("glGetIntegerv"); ps = real_("glPixelStorei"); bb = real_("glBindBuffer"); }
  // a frame is copied at most 30 times a second: reading it back costs more than most games' drawing
  static __thread struct timespec last; struct timespec n; clock_gettime(CLOCK_MONOTONIC, &n); double dt = (n.tv_sec - last.tv_sec) + (n.tv_nsec - last.tv_nsec) / 1e9;
  if (rp && (dt > 0.033 || !s->w->frames)) { last = n; static __thread uint8_t *buf; static __thread size_t cap; size_t need = (size_t)s->W * s->H * 4; if (cap < need) { free(buf); buf = malloc(need); cap = need; }
    int rf = 0, al = 4, rl = 0, sr = 0, sp = 0, pb = 0; gi(0x8CAA, &rf); gi(0x0D05, &al); gi(0x0D02, &rl); gi(0x0D03, &sr); gi(0x0D04, &sp); gi(0x88ED, &pb);
    bf(0x8CA8, 0); ps(0x0D05, 4); ps(0x0D02, 0); ps(0x0D03, 0); ps(0x0D04, 0); if (pb) bb(0x88EB, 0);
    rp(0, 0, s->W, s->H, 0x1908, 0x1401, buf); show(s->w, buf, s->W, s->H, 1);
    bf(0x8CA8, (unsigned)rf); ps(0x0D05, al); ps(0x0D02, rl); ps(0x0D03, sr); ps(0x0D04, sp); if (pb) bb(0x88EB, (unsigned)pb); }
  else { static void (*fl)(void); if (!fl) fl = real_("glFlush"); if (fl) fl(); __atomic_add_fetch(&s->w->frames, 1, __ATOMIC_SEQ_CST); }
  // a phone's screen refreshes 60 times a second and the swap waits for it
  static __thread uint64_t due; uint64_t now = (uint64_t)n.tv_sec * 1000000000ull + (uint64_t)n.tv_nsec; if (due > now && due - now < 50000000) { struct timespec t = { 0, (long)(due - now) }; nanosleep(&t, NULL); now = due; } due = now + 16666667;
  return 1; }
F(unsigned, eglSwapBuffersWithDamageKHR, P d, P e, const int *r, int n) { (void)r; (void)n; return lxs_eglSwapBuffers(d, e); }
F(unsigned, eglSwapBuffersWithDamageEXT, P d, P e, const int *r, int n) { (void)r; (void)n; return lxs_eglSwapBuffers(d, e); }
F(unsigned, eglPresentationTimeANDROID, P d, P e, int64_t t) { (void)d; (void)e; (void)t; return 1; }
// fences answered as already signalled and images refused, as the iPhone's shim does (lx_egl.c): Swappy needs these
static int fence_token;
F(P, eglCreateSyncKHR, P d, unsigned type, const int *a) { (void)d; (void)type; (void)a; R(void, glFinish, void); if (r_) r_(); return &fence_token; }
F(unsigned, eglDestroySyncKHR, P d, P s) { (void)d; (void)s; return 1; }
F(int, eglClientWaitSyncKHR, P d, P s, int f, uint64_t t) { (void)d; (void)s; (void)f; (void)t; return 0x30F6; }
F(unsigned, eglGetSyncAttribKHR, P d, P s, int attr, int *v) { (void)d; (void)s; if (v) *v = attr == 0x30F1 ? 0x30F2 : attr == 0x30F7 ? 0x30F9 : attr == 0x30F8 ? 0x30F0 : 0; return 1; }
F(unsigned, eglSetDamageRegionKHR, P d, P e, const int *r, int n) { (void)d; (void)e; (void)r; (void)n; return 1; }
F(unsigned, eglWaitClient, void) { R(void, glFlush, void); if (r_) r_(); return 1; }
F(unsigned, eglWaitGL, void) { R(void, glFlush, void); if (r_) r_(); return 1; }
F(unsigned, eglWaitNative, int e) { (void)e; return 1; }
F(P, eglCreateImageKHR, P d, P c, unsigned t, P b, const int *a) { (void)d; (void)c; (void)t; (void)b; (void)a; return NULL; }
F(unsigned, eglDestroyImageKHR, P d, P i) { (void)d; (void)i; return 1; }
F(int, eglDupNativeFenceFDANDROID, P d, P s) { (void)d; (void)s; return -1; }
F(unsigned, eglSurfaceAttrib, P d, P e, int a, int v) { (void)d; (void)e; (void)a; (void)v; return 1; }
F(const char *, eglQueryString, P d, int n) { R(const char *, eglQueryString, P, int); if (n == 0x3055) return "EGL_KHR_create_context EGL_KHR_surfaceless_context EGL_KHR_fence_sync EGL_KHR_image_base EGL_KHR_gl_texture_2D_image EGL_ANDROID_presentation_time EGL_KHR_swap_buffers_with_damage "; return r_ ? r_(d, n) : ""; }
// only the extensions an iPhone names (from its Simulator, iOS 18 and 26) and Mesa has too: engines call an extension's
// functions as soon as they see its name
static const char apple[] = " GL_OES_standard_derivatives GL_EXT_color_buffer_half_float GL_EXT_debug_label GL_EXT_debug_marker GL_EXT_pvrtc_sRGB GL_EXT_read_format_bgra GL_EXT_separate_shader_objects GL_EXT_shader_framebuffer_fetch GL_EXT_shader_texture_lod GL_EXT_shadow_samplers GL_EXT_texture_filter_anisotropic GL_APPLE_clip_distance GL_APPLE_color_buffer_packed_float GL_APPLE_copy_texture_levels GL_APPLE_rgb_422 GL_APPLE_texture_format_BGRA8888 GL_IMG_read_format GL_IMG_texture_compression_pvrtc ";
static char exts[4096]; static const char *extv[64]; static int extn; static pthread_once_t exto = PTHREAD_ONCE_INIT;
static void ext_init(void) { R(const char *, glGetString, unsigned); const char *m = r_ ? r_(0x1F03) : NULL; if (!m) m = ""; char *c = strdup(apple), *sv = NULL; size_t k = 0;
  for (char *t = strtok_r(c, " ", &sv); t; t = strtok_r(NULL, " ", &sv)) { const char *q = strstr(m, t); size_t l = strlen(t); if (!q || (q[l] && q[l] != ' ')) continue; extv[extn++] = strdup(t); k += (size_t)snprintf(exts + k, sizeof exts - k, "%s ", t); } }
F(const unsigned char *, glGetStringi, unsigned n, unsigned i) { if (n == 0x1F03) { pthread_once(&exto, ext_init); return i < (unsigned)extn ? (const unsigned char *)extv[i] : NULL; } R(const unsigned char *, glGetStringi, unsigned, unsigned); return r_ ? r_(n, i) : NULL; }
F(const unsigned char *, glGetString, unsigned n) { if (n == 0x1F03) { pthread_once(&exto, ext_init); return (const unsigned char *)exts; } R(const unsigned char *, glGetString, unsigned);
  if (n == 0x1F02) return (const unsigned char *)"OpenGL ES 3.0 Apple (test bench)"; if (n == 0x8B8C) return (const unsigned char *)"OpenGL ES GLSL ES 3.00";
  if (n == 0x1F00) return (const unsigned char *)"Apple Inc."; if (n == 0x1F01) { const char *g = lx_gpu_name(); return (const unsigned char *)(g ? g : "Apple GPU (test bench)"); } return r_ ? r_(n) : NULL; }
F(void, glGetIntegerv, unsigned n, int *v) { R(void, glGetIntegerv, unsigned, int *); if (r_) r_(n, v); if (n == 0x821B) *v = 3; if (n == 0x821C) *v = 0; if (n == 0x821D) { pthread_once(&exto, ext_init); *v = extn; } }
// Apple's debugging names, which Mesa names as an extension too: nothing to do here
F(void, glLabelObjectEXT, unsigned t, unsigned o, int l, const char *s) { (void)t; (void)o; (void)l; (void)s; }
F(void, glGetObjectLabelEXT, unsigned t, unsigned o, int n, int *l, char *s) { (void)t; (void)o; if (l) *l = 0; if (s && n > 0) *s = 0; }
F(void, glInsertEventMarkerEXT, int l, const char *s) { (void)l; (void)s; }
F(void, glPushGroupMarkerEXT, int l, const char *s) { (void)l; (void)s; }
F(void, glPopGroupMarkerEXT, void) {}
F(P, eglGetProcAddress, const char *n) { P p = lx_shim_sym(n); if (!p) p = bench_gl(n); static int said; if (!p && said++ < 40) fprintf(stderr, "lx: eglGetProcAddress %s: not on iPhone\n", n); return p; }

// ---------- the runtime's own EGL (NativeBench.java ctx0 to free0) ----------
static P jd, jcfg; static pthread_once_t jo = PTHREAD_ONCE_INIT;
static void java_up(void) { P d = lxs_eglGetDisplay(NULL); unsigned (*up)(P, int *, int *) = (unsigned (*)(P, int *, int *))real_("eglInitialize"); int n = 0, a[] = { 0x3040, 0x40, 0x3024, 8, 0x3023, 8, 0x3022, 8, 0x3021, 8, 0x3025, 24, 0x3026, 8, 0x3038 };
  if (d && up && up(d, NULL, NULL) && lxs_eglChooseConfig(d, a, &jcfg, 1, &n) && n) jd = d; else fprintf(stderr, "bench: no OpenGL ES for a GLSurfaceView\n"); }
P bench_ctx(int version, P share) { pthread_once(&jo, java_up); if (!jd) return NULL; int a[] = { 0x3098, version, 0x3038 }; return lxs_eglCreateContext(jd, jcfg, share, a); }
P bench_surf(struct lx_window *w, int W, int H) { pthread_once(&jo, java_up); if (!jd) return NULL; if (w) return lxs_eglCreateWindowSurface(jd, jcfg, w, NULL); R(P, eglCreatePbufferSurface, P, P, const int *); int a[] = { 0x3057, W, 0x3056, H, 0x3038 }; return r_ ? r_(jd, jcfg, a) : NULL; }
int bench_cur(P s, P c) { pthread_once(&jo, java_up); R(unsigned, eglMakeCurrent, P, P, P, P); return jd && r_ && r_(jd, s, s, c); }
void bench_swap(P s) { if (jd && s) lxs_eglSwapBuffers(jd, s); }
void bench_free(P s, P c) { if (!jd) return; if (s) { unsigned (*f)(P, P) = (unsigned (*)(P, P))lx_shim_sym("eglDestroySurface"); if (!f) f = (unsigned (*)(P, P))real_("eglDestroySurface"); if (f) f(jd, s); } if (c) { R(unsigned, eglDestroyContext, P, P); if (r_) r_(jd, c); } }
