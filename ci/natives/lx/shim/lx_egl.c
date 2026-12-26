// lx shim, graphics: EGL on Apple's EAGL, ANativeWindow over a CAEAGLLayer, and the GL entry points (lx_gl.s finds
// each OpenGL ES function in iOS the first time it's called). iOS has no default framebuffer, so every window surface
// is a framebuffer whose colour buffer is the layer, and binding framebuffer 0 binds the current surface's instead.
#include "lx_shim.h"
#include <CoreFoundation/CoreFoundation.h>
#include <CoreGraphics/CoreGraphics.h>
#include <dispatch/dispatch.h>
#include <dlfcn.h>
#include <objc/message.h>
#include <objc/runtime.h>
#include <pthread.h>
#include <stdlib.h>
#include <string.h>

#define MSG(R, ...) ((R (*)(__VA_ARGS__))objc_msgSend)
#define SEL_(s) sel_registerName(s)
typedef void *id_;

// ---------- finding GL functions ----------
static void *gles;
static pthread_once_t gl_once = PTHREAD_ONCE_INIT;
static void open_gles(void) {
  gles = dlopen("/System/Library/Frameworks/OpenGLES.framework/OpenGLES", RTLD_LAZY);
  if (!gles) gles = RTLD_DEFAULT;
}
static void gl_missing(void) {}
void *lxg_find(const char *name) {
  pthread_once(&gl_once, open_gles);
  void *p = dlsym(gles, name);
  if (!p) p = dlsym(RTLD_DEFAULT, name);
  if (!p) { char b[160]; snprintf(b, sizeof b, "GL function %s isn't on this device", name); lx_log(5, "lx", b); p = (void *)gl_missing; }
  return p;
}
#define GLF(ret, name, ...) static ret (*name##_p)(__VA_ARGS__); \
  static ret (*name##_get(void))(__VA_ARGS__) { if (!name##_p) name##_p = (ret (*)(__VA_ARGS__))lxg_find(#name); return name##_p; }
GLF(void, glBindFramebuffer, unsigned, unsigned)
GLF(const unsigned char *, glGetString, unsigned)
GLF(void, glBindRenderbuffer, unsigned, unsigned)
GLF(void, glGenFramebuffers, int, unsigned *)
GLF(void, glGenRenderbuffers, int, unsigned *)
GLF(void, glDeleteFramebuffers, int, const unsigned *)
GLF(void, glDeleteRenderbuffers, int, const unsigned *)
GLF(void, glFramebufferRenderbuffer, unsigned, unsigned, unsigned, unsigned)
GLF(void, glRenderbufferStorage, unsigned, unsigned, int, int)
GLF(void, glGetRenderbufferParameteriv, unsigned, unsigned, int *)
GLF(void, glGetIntegerv, unsigned, int *)
GLF(void, glViewport, int, int, int, int)
GLF(void, glFlush, void)
GLF(void, glReadPixels, int, int, int, int, unsigned, unsigned, void *)
GLF(unsigned, glCheckFramebufferStatus, unsigned)
enum { FB = 0x8D40, RB = 0x8D41, COLOR0 = 0x8CE0, DEPTH_ATT = 0x8D00, STENCIL_ATT = 0x8D20, RB_W = 0x8D42, RB_H = 0x8D43,
       D24S8 = 0x88F0, D16 = 0x81A5, D24 = 0x81A6, S8 = 0x8D48, RGBA8 = 0x8058, FB_BINDING = 0x8CA6 };

// ---------- ANativeWindow: a CAEAGLLayer (GPU drawing) that can also show CPU-drawn buffers ----------
struct lx_window { int magic, refs; id_ layer; int w, h, fmt; void *cpu; int cpu_w, cpu_h; struct lx_window *next; };
static struct lx_window *windows; static pthread_mutex_t win_mu = PTHREAD_MUTEX_INITIALIZER;
// the window's size in screen pixels (what Android's window size is, and what touches are measured in). The layer
// may draw at less (the Simulator's software OpenGL ES, IosExtras.simGlScale): drawable_size is what it draws at
static double screen_scale(void) {
  static double s; if (s > 0) return s;
  id_ scr = MSG(id_, id_, SEL)((id_)objc_getClass("UIScreen"), SEL_("mainScreen"));
  double v = scr ? MSG(double, id_, SEL)(scr, SEL_("scale")) : 0; if (v <= 0) return 1;
  return s = v;
}
static void drawable_size(id_ layer, int *w, int *h) {
  CGRect b = MSG(CGRect, id_, SEL)(layer, SEL_("bounds")); double s = MSG(double, id_, SEL)(layer, SEL_("contentsScale"));
  if (s <= 0) s = 1;
  *w = (int)(b.size.width * s + 0.5); *h = (int)(b.size.height * s + 0.5);
}
static void layer_size(id_ layer, int *w, int *h) {
  CGRect b = MSG(CGRect, id_, SEL)(layer, SEL_("bounds")); double s = MSG(double, id_, SEL)(layer, SEL_("contentsScale"));
  double full = screen_scale(); if (s <= 0 || s < full) s = full;
  *w = (int)(b.size.width * s + 0.5); *h = (int)(b.size.height * s + 0.5);
}
struct lx_window *lx_window_for_layer(void *layer) {   // also for the runtime (SurfaceView, NativeActivity)
  if (!layer) return NULL;
  pthread_mutex_lock(&win_mu);
  struct lx_window *w;
  for (w = windows; w; w = w->next) if (w->layer == layer) break;
  if (!w) { w = calloc(1, sizeof *w); w->magic = 0x5f776e64; w->layer = layer; w->fmt = 1; w->next = windows; windows = w; MSG(id_, id_, SEL)(layer, SEL_("retain")); }
  w->refs++;
  pthread_mutex_unlock(&win_mu);
  return w;
}
struct wenv { void **table; void *real; };
LXS(struct lx_window *, ANativeWindow_fromSurface, struct wenv *env, void *surface) {
  if (!surface) return NULL;
  void *real = env->real; void **t = *(void ***)real;
  void *cls = ((void *(*)(void *, void *))t[31])(real, surface);
  void *mid = ((void *(*)(void *, void *, const char *, const char *))t[33])(real, cls, "lab$nativeLayer", "()J");
  if (!mid) { ((void (*)(void *))t[17])(real); lx_log(5, "lx", "ANativeWindow_fromSurface: this Surface has no GPU layer yet"); return NULL; }
  int64_t layer = ((int64_t (*)(void *, void *, void *, const void *))t[54])(real, surface, mid, NULL);   // CallLongMethodA
  if (!layer) { lx_log(5, "lx", "ANativeWindow_fromSurface: the Surface's layer isn't made yet"); return NULL; }
  struct lx_window *w = lx_window_for_layer((void *)(intptr_t)layer);
  if (w->refs == 1) { int a, b; layer_size(w->layer, &a, &b); char m[96]; snprintf(m, sizeof m, "ANativeWindow from a Surface: %dx%d", a, b); lx_log(4, "lx", m); }
  return w;
}
LXS(void, ANativeWindow_acquire, struct lx_window *w) { if (w) { pthread_mutex_lock(&win_mu); w->refs++; pthread_mutex_unlock(&win_mu); } }
LXS(void, ANativeWindow_release, struct lx_window *w) { if (w) { pthread_mutex_lock(&win_mu); if (w->refs > 0) w->refs--; pthread_mutex_unlock(&win_mu); } }   // kept: the layer outlives it
// the window's own size, whatever size its buffers were given: that is what Android answers, and Unreal divides touches by
// it (it draws at 648x1280 in a 1170x2289 window; told 648x1280, every tap landed far from the finger, Dec 23)
LXS(int, ANativeWindow_getWidth, struct lx_window *w) { int a, b; layer_size(w->layer, &a, &b); return a; }
LXS(int, ANativeWindow_getHeight, struct lx_window *w) { int a, b; layer_size(w->layer, &a, &b); return b; }
static void buffer_size(struct lx_window *w, int *W, int *H) { layer_size(w->layer, W, H); if (w->w > 0) *W = w->w; if (w->h > 0) *H = w->h; }
LXS(int, ANativeWindow_getFormat, struct lx_window *w) { return w->fmt; }
LXS(int, ANativeWindow_setBuffersGeometry, struct lx_window *w, int width, int height, int fmt) { w->w = width; w->h = height; if (fmt) w->fmt = fmt; return 0; }
LXS(int, ANativeWindow_setBuffersTransform, struct lx_window *w, int t) { (void)w; (void)t; return 0; }
LXS(int, ANativeWindow_setFrameRate, struct lx_window *w, float r, int c) { (void)w; (void)r; (void)c; return 0; }
LXS(int, ANativeWindow_setFrameRateWithChangeStrategy, struct lx_window *w, float r, int c, int s) { (void)w; (void)r; (void)c; (void)s; return 0; }
LXS(int, ANativeWindow_setBuffersDataSpace, struct lx_window *w, int d) { (void)w; (void)d; return 0; }
struct lx_wbuf { int32_t width, height, stride, format; void *bits; uint32_t reserved[6]; };
LXS(int, ANativeWindow_lock, struct lx_window *w, struct lx_wbuf *out, void *dirty) {
  (void)dirty; int ww, hh; buffer_size(w, &ww, &hh);
  if (ww <= 0 || hh <= 0) return -22;
  if (!w->cpu || w->cpu_w != ww || w->cpu_h != hh) { free(w->cpu); w->cpu = calloc((size_t)ww * hh, 4); w->cpu_w = ww; w->cpu_h = hh; }
  out->width = ww; out->height = hh; out->stride = ww; out->format = w->fmt == 4 ? 4 : 1; out->bits = w->cpu;
  return 0;
}
struct post { id_ layer; CGImageRef img; };
static void post_main(void *p) {
  struct post *q = p;
  MSG(void, id_, SEL, void *)(q->layer, SEL_("setContents:"), (void *)q->img);
  CGImageRelease(q->img); free(q);
}
LXS(int, ANativeWindow_unlockAndPost, struct lx_window *w) {
  if (!w->cpu) return -22;
  size_t n = (size_t)w->cpu_w * w->cpu_h * 4;
  CFDataRef d = CFDataCreate(NULL, w->cpu, (CFIndex)n);
  CGDataProviderRef pr = CGDataProviderCreateWithCFData(d);
  CGColorSpaceRef cs = CGColorSpaceCreateDeviceRGB();
  CGImageRef img = CGImageCreate((size_t)w->cpu_w, (size_t)w->cpu_h, 8, 32, (size_t)w->cpu_w * 4, cs,
                                 kCGImageAlphaNoneSkipLast | kCGBitmapByteOrderDefault, pr, NULL, false, kCGRenderingIntentDefault);
  CGColorSpaceRelease(cs); CGDataProviderRelease(pr); CFRelease(d);
  struct post *q = malloc(sizeof *q); q->layer = w->layer; q->img = img;
  dispatch_async_f(dispatch_get_main_queue(), q, post_main);
  return 0;
}

// ---------- EGL ----------
#define EGL_SUCCESS 0x3000
#define EGL_BAD_SURFACE 0x300D
struct cfg { int id, depth, stencil, alpha, samples; };
static struct cfg cfgs[] = { {1, 24, 8, 8, 0}, {2, 16, 0, 8, 0}, {3, 0, 0, 8, 0}, {4, 24, 8, 0, 0} };
struct ctx { id_ eagl; int ver; };
struct surf { struct lx_window *win; int pw, ph; struct cfg *c; unsigned fbo, color, ds; int w, h; id_ eagl; int frames; };
static _Thread_local int egl_err = EGL_SUCCESS;
static _Thread_local struct ctx *cur_ctx;
static _Thread_local struct surf *cur_draw, *cur_read;
static _Thread_local unsigned default_fbo;
static char the_display;
#define OK(v) (egl_err = EGL_SUCCESS, (v))
#define ERR(e, v) (egl_err = (e), (v))

LXS(void *, eglGetDisplay, void *native) { (void)native; pthread_once(&gl_once, open_gles); return &the_display; }
LXS(void *, eglGetPlatformDisplay, unsigned p, void *n, const void *a) { (void)p; (void)n; (void)a; return lxs_eglGetDisplay(NULL); }
LXS(unsigned, eglInitialize, void *d, int *maj, int *min) { (void)d; if (maj) *maj = 1; if (min) *min = 5; return OK(1); }
LXS(unsigned, eglTerminate, void *d) { (void)d; return OK(1); }
LXS(unsigned, eglReleaseThread, void) { return OK(1); }
LXS(int, eglGetError, void) { int e = egl_err; egl_err = EGL_SUCCESS; return e; }
LXS(const char *, eglQueryString, void *d, int name) {
  (void)d;
  switch (name) {
    case 0x3053: return "Apple";   // VENDOR
    case 0x3054: return "1.5 lx";  // VERSION
    case 0x3055: return "EGL_KHR_create_context EGL_KHR_surfaceless_context EGL_KHR_no_config_context EGL_ANDROID_presentation_time";
    case 0x308D: return "OpenGL_ES";
  }
  return ERR(0x300C, (const char *)NULL);
}
// EGL_EXT_device_query / device_enumeration: one device, Apple's GL (engines that look for a GPU device first, then
// fall back to eglGetDisplay, link these; without them the library had unbound imports)
static char the_device;
LXS(unsigned, eglQueryDevicesEXT, int max, void **devs, int *num) {
  if (!num) return ERR(0x300C, 0u);
  if (!devs) { *num = 1; return OK(1u); }
  *num = max > 0 ? 1 : 0; if (max > 0) devs[0] = &the_device; return OK(1u);
}
LXS(const char *, eglQueryDeviceStringEXT, void *dev, int name) {
  if (dev != &the_device) return ERR(0x322B, (const char *)NULL);   // BAD_DEVICE_EXT
  if (name == 0x3055) return OK("");                                  // EXTENSIONS
  return ERR(0x300C, (const char *)NULL);
}
LXS(unsigned, eglQueryDeviceAttribEXT, void *dev, int a, intptr_t *v) {
  (void)a; (void)v;
  if (dev != &the_device) return ERR(0x322B, 0u);
  return ERR(0x3004, 0u);   // BAD_ATTRIBUTE
}
LXS(unsigned, eglQueryDisplayAttribEXT, void *d, int a, intptr_t *v) {
  (void)d;
  if (a == 0x322C && v) { *v = (intptr_t)&the_device; return OK(1u); }   // DEVICE_EXT
  return ERR(0x3004, 0u);
}
LXS(unsigned, eglQueryDisplayAttribKHR, void *d, int a, intptr_t *v) { return lxs_eglQueryDisplayAttribEXT(d, a, v); }
static int attr(const int *a, int key, int dflt) { for (; a && *a != 0x3038; a += 2) if (a[0] == key) return a[1]; return dflt; }
LXS(unsigned, eglGetConfigs, void *d, struct cfg **out, int n, int *num) {
  (void)d; int k = (int)(sizeof cfgs / sizeof *cfgs);
  if (!out) { *num = k; return OK(1); }
  int m = n < k ? n : k; for (int i = 0; i < m; i++) out[i] = &cfgs[i]; *num = m; return OK(1);
}
LXS(unsigned, eglChooseConfig, void *d, const int *a, struct cfg **out, int n, int *num) {
  (void)d; int depth = attr(a, 0x3025, 0), stencil = attr(a, 0x3026, 0), alpha = attr(a, 0x3021, 0), samples = attr(a, 0x3031, 0);
  int m = 0;
  for (size_t i = 0; i < sizeof cfgs / sizeof *cfgs; i++) {
    struct cfg *c = &cfgs[i];
    if (c->depth < depth || c->stencil < stencil || c->alpha < alpha || (samples > 1 && c->samples < samples)) continue;
    if (out && m < n) out[m] = c;
    m++;
  }
  if (out && m > n) m = n;
  *num = m; return OK(1);
}
LXS(unsigned, eglGetConfigAttrib, void *d, struct cfg *c, int a, int *v) {
  (void)d; if (!c) return ERR(0x3005, 0);
  switch (a) {
    case 0x3020: *v = 24 + c->alpha; break;              // BUFFER_SIZE
    case 0x3021: *v = c->alpha; break;                   // ALPHA
    case 0x3022: case 0x3023: case 0x3024: *v = 8; break; // BLUE GREEN RED
    case 0x3025: *v = c->depth; break;
    case 0x3026: *v = c->stencil; break;
    case 0x3028: *v = c->id; break;                      // CONFIG_ID
    case 0x3031: *v = c->samples; break;
    case 0x3032: *v = c->samples ? 1 : 0; break;         // SAMPLE_BUFFERS
    case 0x302E: *v = c->alpha ? 1 : 2; break;           // NATIVE_VISUAL_ID: RGBA_8888 / RGBX_8888
    case 0x3033: *v = 0x0405; break;                     // SURFACE_TYPE: window, pbuffer
    case 0x3040: case 0x3042: *v = 0x45; break;          // RENDERABLE_TYPE, CONFORMANT: ES1, ES2, ES3
    case 0x3027: *v = 0x3038; break;                     // CONFIG_CAVEAT: none
    case 0x302A: case 0x302B: case 0x302C: *v = 4096; break;
    default: *v = 0;
  }
  return OK(1);
}
LXS(unsigned, eglBindAPI, unsigned api) { return api == 0x30A0 ? OK(1) : ERR(0x300C, 0); }
LXS(unsigned, eglQueryAPI, void) { return 0x30A0; }
LXS(struct ctx *, eglCreateContext, void *d, struct cfg *c, struct ctx *share, const int *a) {
  (void)d; (void)c;
  int ver = attr(a, 0x3098, 1);   // CONTEXT_CLIENT_VERSION (= MAJOR_VERSION)
  id_ cls = (id_)objc_getClass("EAGLContext");
  if (!cls) return ERR(0x3001, (struct ctx *)NULL);
  id_ group = share ? MSG(id_, id_, SEL)(share->eagl, SEL_("sharegroup")) : NULL;
  id_ e = NULL;
  for (int v = ver >= 3 ? 3 : ver < 2 ? 1 : 2; v >= 1 && !e; v = v == 3 ? 2 : 0) {
    id_ o = MSG(id_, id_, SEL)(cls, SEL_("alloc"));
    e = MSG(id_, id_, SEL, long, id_)(o, SEL_("initWithAPI:sharegroup:"), v, group);
    if (e) ver = v;
    if (v == 1) break;
  }
  if (!e) return ERR(0x3006, (struct ctx *)NULL);   // BAD_CONFIG
  struct ctx *x = calloc(1, sizeof *x); x->eagl = e; x->ver = ver; return OK(x);
}
LXS(unsigned, eglDestroyContext, void *d, struct ctx *x) {
  (void)d; if (!x) return ERR(0x3006, 0);
  if (cur_ctx == x) { MSG(char, id_, SEL, id_)((id_)objc_getClass("EAGLContext"), SEL_("setCurrentContext:"), NULL); cur_ctx = NULL; }
  MSG(void, id_, SEL)(x->eagl, SEL_("release")); free(x); return OK(1);
}
LXS(unsigned, eglQueryContext, void *d, struct ctx *x, int a, int *v) {
  (void)d; if (!x) return ERR(0x3006, 0);
  *v = a == 0x3098 ? x->ver : a == 0x3028 ? 1 : a == 0x3097 ? 0x30A0 : a == 0x3086 ? 0x3084 : 0; return OK(1);
}
LXS(struct surf *, eglCreateWindowSurface, void *d, struct cfg *c, struct lx_window *w, const int *a) {
  (void)d; (void)a; if (!w || w->magic != 0x5f776e64) return ERR(0x300B, (struct surf *)NULL);   // BAD_NATIVE_WINDOW
  lxs_ANativeWindow_acquire(w);
  struct surf *s = calloc(1, sizeof *s); s->win = w; s->c = c ? c : &cfgs[0]; return OK(s);
}
LXS(struct surf *, eglCreatePlatformWindowSurface, void *d, struct cfg *c, void *w, const intptr_t *a) { (void)a; return lxs_eglCreateWindowSurface(d, c, w, NULL); }
LXS(struct surf *, eglCreatePbufferSurface, void *d, struct cfg *c, const int *a) {
  (void)d; struct surf *s = calloc(1, sizeof *s); s->c = c ? c : &cfgs[0];
  s->pw = attr(a, 0x3057, 1); s->ph = attr(a, 0x3056, 1); return OK(s);
}
static void drop_buffers(struct surf *s) {
  if (s->fbo) glDeleteFramebuffers_get()(1, &s->fbo);
  if (s->color) glDeleteRenderbuffers_get()(1, &s->color);
  if (s->ds) glDeleteRenderbuffers_get()(1, &s->ds);
  s->fbo = s->color = s->ds = 0;
}
// a window's layer feeds one renderbuffer at a time: before a surface's buffers are made again on another context, or
// the surface goes, its old ones are deleted on the context that owns them (Beltz, Unity 2022, Dec 22: a second
// context's renderbufferStorage:fromDrawable failed, and the screen stayed black)
static void release_buffers(struct surf *s) {
  if (!s->eagl || !s->fbo) return;
  if (cur_ctx && cur_ctx->eagl == s->eagl) { drop_buffers(s); return; }
  id_ cls = (id_)objc_getClass("EAGLContext");
  id_ prev = MSG(id_, id_, SEL)(cls, SEL_("currentContext"));
  if (MSG(char, id_, SEL, id_)(cls, SEL_("setCurrentContext:"), s->eagl)) drop_buffers(s);
  else s->fbo = s->color = s->ds = 0;
  MSG(char, id_, SEL, id_)(cls, SEL_("setCurrentContext:"), prev);
}
LXS(unsigned, eglDestroySurface, void *d, struct surf *s) {
  (void)d; if (!s) return ERR(EGL_BAD_SURFACE, 0);
  if (cur_draw == s) cur_draw = NULL;
  if (cur_read == s) cur_read = NULL;
  release_buffers(s);
  if (s->eagl) MSG(void, id_, SEL)(s->eagl, SEL_("release"));
  if (s->win) lxs_ANativeWindow_release(s->win);
  free(s); return OK(1);
}
static int storage(struct surf *s) {   // colour from the layer (or a plain renderbuffer), then depth/stencil to match
  glBindFramebuffer_get()(FB, s->fbo); glBindRenderbuffer_get()(RB, s->color);
  if (s->win) {
    // on the game's own thread this sets the layer's contents, which UIKit only allows on the main thread unless
    // implicit animations are off: so turn them off for this one change (no hop to the main thread, which may be waiting)
    id_ cat = (id_)objc_getClass("CATransaction");
    MSG(void, id_, SEL)(cat, SEL_("begin")); MSG(void, id_, SEL, char)(cat, SEL_("setDisableActions:"), 1);
    char ok = MSG(char, id_, SEL, unsigned long, id_)(cur_ctx->eagl, SEL_("renderbufferStorage:fromDrawable:"), RB, s->win->layer);
    MSG(void, id_, SEL)(cat, SEL_("commit"));
    if (!ok) { lx_log(5, "lx", "EGL: the window's layer gave no colour buffer (renderbufferStorage:fromDrawable failed)"); return 0; }
    glGetRenderbufferParameteriv_get()(RB, RB_W, &s->w); glGetRenderbufferParameteriv_get()(RB, RB_H, &s->h);
  } else { s->w = s->pw; s->h = s->ph; glRenderbufferStorage_get()(RB, RGBA8, s->w, s->h); }
  glFramebufferRenderbuffer_get()(FB, COLOR0, RB, s->color);
  if (s->ds) {
    glBindRenderbuffer_get()(RB, s->ds);
    if (s->c->stencil) {
      glRenderbufferStorage_get()(RB, D24S8, s->w, s->h);
      glFramebufferRenderbuffer_get()(FB, DEPTH_ATT, RB, s->ds); glFramebufferRenderbuffer_get()(FB, STENCIL_ATT, RB, s->ds);
    } else { glRenderbufferStorage_get()(RB, s->c->depth > 16 ? D24 : D16, s->w, s->h); glFramebufferRenderbuffer_get()(FB, DEPTH_ATT, RB, s->ds); }
  }
  glBindRenderbuffer_get()(RB, s->color);
  unsigned st = glCheckFramebufferStatus_get()(FB);
  char b[200]; snprintf(b, sizeof b, "EGL: %s surface %dx%d, framebuffer %s (0x%x)", s->win ? "window" : "offscreen", s->w, s->h,
                        st == 0x8CD5 ? "complete" : "INCOMPLETE", st);
  lx_log(st == 0x8CD5 ? 4 : 5, "lx", b);
  return 1;
}
static int attach(struct surf *s) {
  if (s->eagl != cur_ctx->eagl) {
    release_buffers(s);
    if (s->eagl) MSG(void, id_, SEL)(s->eagl, SEL_("release"));
    s->eagl = MSG(id_, id_, SEL)(cur_ctx->eagl, SEL_("retain")); s->fbo = 0;
  }
  int fresh = 0;
  if (!s->fbo) {
    glGenFramebuffers_get()(1, &s->fbo); glGenRenderbuffers_get()(1, &s->color);
    if (s->c->depth || s->c->stencil) glGenRenderbuffers_get()(1, &s->ds);
    if (!storage(s)) return 0;
    fresh = 1;
  }
  default_fbo = s->fbo;
  glBindFramebuffer_get()(FB, s->fbo);
  if (fresh) glViewport_get()(0, 0, s->w, s->h);   // EGL sets the viewport the first time a surface is made current
  return 1;
}
LXS(unsigned, eglMakeCurrent, void *d, struct surf *draw, struct surf *read, struct ctx *x) {
  (void)d;
  id_ cls = (id_)objc_getClass("EAGLContext");
  if (!x) { if (cls) MSG(char, id_, SEL, id_)(cls, SEL_("setCurrentContext:"), NULL); cur_ctx = NULL; cur_draw = cur_read = NULL; default_fbo = 0; return OK(1); }
  if (!MSG(char, id_, SEL, id_)(cls, SEL_("setCurrentContext:"), x->eagl)) return ERR(0x3002, 0);   // BAD_ACCESS
  cur_ctx = x; cur_draw = draw; cur_read = read; default_fbo = 0;
  if (draw && !attach(draw)) return ERR(EGL_BAD_SURFACE, 0);
  return OK(1);
}
LXS(void *, eglGetCurrentContext, void) { return cur_ctx; }
LXS(void *, eglGetCurrentDisplay, void) { return cur_ctx ? &the_display : NULL; }
LXS(void *, eglGetCurrentSurface, int which) { return which == 0x305A ? (void *)cur_read : (void *)cur_draw; }
LXS(unsigned, eglQuerySurface, void *d, struct surf *s, int a, int *v) {
  (void)d; if (!s) return ERR(EGL_BAD_SURFACE, 0);
  int w = s->w, h = s->h;
  if (!w && s->win) { w = lxs_ANativeWindow_getWidth(s->win); h = lxs_ANativeWindow_getHeight(s->win); }
  if (!w && !s->win) { w = s->pw; h = s->ph; }
  switch (a) {
    case 0x3057: *v = w; break; case 0x3056: *v = h; break;
    case 0x3028: *v = s->c->id; break;
    case 0x3086: *v = 0x3084; break;   // RENDER_BUFFER: BACK
    case 0x3093: *v = 0x3095; break;   // SWAP_BEHAVIOR: DESTROYED
    default: *v = 0;
  }
  return OK(1);
}
LXS(unsigned, eglSurfaceAttrib, void *d, struct surf *s, int a, int v) { (void)d; (void)s; (void)a; (void)v; return OK(1); }
LXS(unsigned, eglSwapInterval, void *d, int n) { (void)d; (void)n; return OK(1); }   // presenting waits for the display anyway
static long shown;   // for the phone check (lab.droid.ios.Health): frames a second
int64_t Java_lab_natives_Lx_frames0(void *env, void *cls) { (void)env; (void)cls; return shown; }
LXS(unsigned, eglSwapBuffers, void *d, struct surf *s) {
  (void)d; if (!s || !cur_ctx) return ERR(EGL_BAD_SURFACE, 0);
  if (!s->win) { glFlush_get()(); return OK(1); }
  shown++;
  if (++s->frames == 1 || s->frames == 30 || s->frames == 300 || s->frames % 3000 == 0) {   // what reaches the screen
    int was = 0; glGetIntegerv_get()(FB_BINDING, &was);
    unsigned char px[4] = {0}; glBindFramebuffer_get()(FB, s->fbo); glReadPixels_get()(s->w / 2, s->h / 2, 1, 1, 0x1908, 0x1401, px);
    glBindFramebuffer_get()(FB, (unsigned)was);
    char b[160]; snprintf(b, sizeof b, "EGL: frame %d shown (%dx%d), middle pixel %d,%d,%d,%d", s->frames, s->w, s->h, px[0], px[1], px[2], px[3]);
    lx_log(4, "lx", b);
  }
  glBindRenderbuffer_get()(RB, s->color);
  MSG(char, id_, SEL, unsigned long)(cur_ctx->eagl, SEL_("presentRenderbuffer:"), RB);
  int lw, lh; drawable_size(s->win->layer, &lw, &lh);   // the view changed size: new buffers, as Android's would be
  if ((lw != s->w || lh != s->h) && lw > 0 && lh > 0 && s->eagl == cur_ctx->eagl) { storage(s); if (default_fbo == s->fbo) glBindFramebuffer_get()(FB, s->fbo); }
  return OK(1);
}
LXS(unsigned, eglSwapBuffersWithDamageKHR, void *d, struct surf *s, const int *r, int n) { (void)r; (void)n; return lxs_eglSwapBuffers(d, s); }
LXS(unsigned, eglPresentationTimeANDROID, void *d, struct surf *s, int64_t t) { (void)d; (void)s; (void)t; return OK(1); }
LXS(unsigned, eglSetDamageRegionKHR, void *d, struct surf *s, const int *r, int n) { (void)d; (void)s; (void)r; (void)n; return OK(1); }
LXS(unsigned, eglWaitClient, void) { glFlush_get()(); return OK(1); }
LXS(unsigned, eglWaitGL, void) { glFlush_get()(); return OK(1); }
LXS(unsigned, eglWaitNative, int e) { (void)e; return OK(1); }
void *lx_shim_sym(const char *n);
LXS(void *, eglGetProcAddress, const char *n) {
  void *p = lx_shim_sym(n);   // our EGL and GL entry points first (the translated code calls these)
  return p ? p : lxg_find(n);
}

// lab.natives.Lx.defaultFbo: the runtime's own EGL (GLSurfaceView, Godot) made a surface current on this thread
void Java_lab_natives_Lx_fbo0(void *env, void *cls, int32_t fbo) {
  (void)env; (void)cls;
  if (fbo && !default_fbo) { static int said; if (!said++) lx_log(4, "lx", "EGL: drawing to a window the app's Java side set up"); }
  default_fbo = (unsigned)fbo;
}
// framebuffer 0 means the current surface's framebuffer; asking which is bound says 0 for it, as on Android
const char *lx_gpu_name(void);   // lx_gpu.c: some engines need a GPU name they know
LXS(const unsigned char *, glGetString, unsigned what) { const char *g = what == 0x1F01 ? lx_gpu_name() : NULL; return g ? (const unsigned char *)g : glGetString_get()(what); }
LXS(void, glBindFramebuffer, unsigned target, unsigned fb) { glBindFramebuffer_get()(target, fb ? fb : default_fbo); }
GLF(void, glBindFramebufferOES, unsigned, unsigned)
LXS(void, glBindFramebufferOES, unsigned target, unsigned fb) { glBindFramebufferOES_get()(target, fb ? fb : default_fbo); }
LXS(void, glGetIntegerv, unsigned what, int *v) {
  glGetIntegerv_get()(what, v);
  if ((what == FB_BINDING || what == 0x8CAA) && default_fbo && (unsigned)*v == default_fbo) *v = 0;   // (DRAW_/READ_)FRAMEBUFFER_BINDING
}
// Arguments past the eighth go on the stack: Android gives each its own 8 bytes, iOS packs 32-bit ones 4 bytes apart.
// So these take the late arguments as 64-bit (read where Android put them) and call iOS's function with the real types
// (Godot 4's 3D texture uploads read their pixels from address 0x1401, GL_UNSIGNED_BYTE, without this).
GLF(void, glTexSubImage3D, unsigned, int, int, int, int, int, int, int, unsigned, unsigned, const void *)
LXS(void, glTexSubImage3D, unsigned t, int l, int x, int y, int z, int w, int h, int d, uint64_t fmt, uint64_t type, const void *px) {
  glTexSubImage3D_get()(t, l, x, y, z, w, h, d, (unsigned)fmt, (unsigned)type, px); }
GLF(void, glCompressedTexSubImage3D, unsigned, int, int, int, int, int, int, int, unsigned, int, const void *)
LXS(void, glCompressedTexSubImage3D, unsigned t, int l, int x, int y, int z, int w, int h, int d, uint64_t fmt, uint64_t size, const void *px) {
  glCompressedTexSubImage3D_get()(t, l, x, y, z, w, h, d, (unsigned)fmt, (int)size, px); }
GLF(void, glBlitFramebuffer, int, int, int, int, int, int, int, int, unsigned, unsigned)
LXS(void, glBlitFramebuffer, int sx0, int sy0, int sx1, int sy1, int dx0, int dy0, int dx1, int dy1, uint64_t mask, uint64_t filter) {
  glBlitFramebuffer_get()(sx0, sy0, sx1, sy1, dx0, dy0, dx1, dy1, (unsigned)mask, (unsigned)filter); }
// EGL images and fences: images wrap Android hardware buffers, which iOS doesn't have, so creating one fails cleanly
// (callers then upload with glTexImage2D). Fences are answered as already signalled, since glFinish-style waits suffice.
LXS(void *, eglCreateImageKHR, void *d, void *c, unsigned target, void *buf, const int *a) { (void)d; (void)c; (void)target; (void)buf; (void)a; return ERR(0x300C, NULL); }   // BAD_PARAMETER
LXS(unsigned, eglDestroyImageKHR, void *d, void *img) { (void)d; (void)img; return OK(1); }
LXS(void, glEGLImageTargetTexture2DOES, unsigned target, void *img) { (void)target; (void)img; }
LXS(void, glEGLImageTargetRenderbufferStorageOES, unsigned target, void *img) { (void)target; (void)img; }
LXS(void *, eglGetNativeClientBufferANDROID, const void *b) { (void)b; return NULL; }
static int fence_token;
LXS(void *, eglCreateSyncKHR, void *d, unsigned type, const int *a) { (void)d; (void)type; (void)a; return OK((void *)&fence_token); }
LXS(unsigned, eglDestroySyncKHR, void *d, void *s) { (void)d; (void)s; return OK(1); }
LXS(unsigned, eglGetSyncAttribKHR, void *d, void *s, int attr, int *v) {   // Swappy (frame pacing) needs it
  (void)d; (void)s;
  if (v) *v = attr == 0x30F1 ? 0x30F2 : attr == 0x30F7 ? 0x30F9 : attr == 0x30F8 ? 0x30F0 : 0;   // signalled fence, prior commands
  return OK(1);
}
LXS(int, eglClientWaitSyncKHR, void *d, void *s, int flags, uint64_t t) { (void)d; (void)s; (void)flags; (void)t; return OK(0x30F6); }   // CONDITION_SATISFIED
LXS(int, eglDupNativeFenceFDANDROID, void *d, void *s) { (void)d; (void)s; return ERR(0x300C, -1); }
// for lx_vulkan.c: the window's CAEAGLLayer, where a Vulkan surface puts its CAMetalLayer
void *lx_window_layer(struct lx_window *w) { return w && w->magic == 0x5f776e64 ? w->layer : NULL; }
