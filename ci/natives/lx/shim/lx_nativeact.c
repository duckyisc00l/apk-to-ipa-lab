// lx shim: NativeActivity, for apps whose activity is written in C/C++ (android_native_app_glue, older Unity, raylib,
// SDL-less NDK games). The runtime's android.app.NativeActivity calls the Java_* functions here; they build the
// ANativeActivity the app's ANativeActivity_onCreate expects, pass on lifecycle, window and focus changes, and feed
// touches and keys into an AInputQueue that the app's thread reads through its ALooper (a pipe it waits on).
#include "lx_shim.h"
#include <fcntl.h>
#include <pthread.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>

struct looper;
typedef int (*lx_cb)(int fd, int events, void *data);
int lxs_ALooper_addFd(struct looper *l, int fd, int ident, int events, lx_cb cb, void *data);
int lxs_ALooper_removeFd(struct looper *l, int fd);
void *lxs_AAssetManager_fromJava(void *env, void *obj);
struct lx_window;
struct lx_window *lx_window_for_layer(void *layer);
void *lxj_wrap_vm(void *real);

// ---------- input ----------
#define MAXP 10
struct lxev {
  int type;   // 1 key, 2 motion (AINPUT_EVENT_TYPE_*)
  int source, action, code, meta, repeat, count, ids[MAXP];
  float xy[2 * MAXP];
  int64_t time, down;
  struct lxev *next;
};
struct lxqueue { pthread_mutex_t mu; struct lxev *head, *tail; int fds[2]; struct looper *looper; };
static struct lxqueue *queue_new(void) {
  struct lxqueue *q = calloc(1, sizeof *q);
  pthread_mutex_init(&q->mu, NULL);
  if (pipe(q->fds)) { q->fds[0] = q->fds[1] = -1; }
  else { fcntl(q->fds[0], F_SETFL, O_NONBLOCK); fcntl(q->fds[1], F_SETFL, O_NONBLOCK); }
  return q;
}
static void queue_push(struct lxqueue *q, struct lxev *e) {
  pthread_mutex_lock(&q->mu);
  if (q->tail) q->tail->next = e; else q->head = e;
  q->tail = e;
  pthread_mutex_unlock(&q->mu);
  static int said; if (!q->looper && !said) { said = 1; lx_log(5, "lx", "input: a touch or key arrived and the app's native code isn't listening to its input queue"); }
  char one = 1; (void)!write(q->fds[1], &one, 1);
}
LXS(void, AInputQueue_attachLooper, struct lxqueue *q, struct looper *l, int ident, lx_cb cb, void *data) {
  q->looper = l; lxs_ALooper_addFd(l, q->fds[0], ident, 1 /* ALOOPER_EVENT_INPUT */, cb, data);
}
LXS(void, AInputQueue_detachLooper, struct lxqueue *q) { if (q->looper) lxs_ALooper_removeFd(q->looper, q->fds[0]); q->looper = NULL; }
LXS(int32_t, AInputQueue_hasEvents, struct lxqueue *q) { pthread_mutex_lock(&q->mu); int r = q->head != NULL; pthread_mutex_unlock(&q->mu); return r; }
LXS(int32_t, AInputQueue_getEvent, struct lxqueue *q, struct lxev **out) {
  char b; (void)!read(q->fds[0], &b, 1);
  pthread_mutex_lock(&q->mu);
  struct lxev *e = q->head;
  if (e) { q->head = e->next; if (!q->head) q->tail = NULL; e->next = NULL; }
  pthread_mutex_unlock(&q->mu);
  static int said; if (e && e->type == 2 && !said) { said = 1; char m[120]; snprintf(m, sizeof m, "input: the app's native code read its first touch (%.0f, %.0f)", e->xy[0], e->xy[1]); lx_log(4, "lx", m); }
  *out = e; return e ? 0 : -11;   // -EAGAIN
}
LXS(int32_t, AInputQueue_preDispatchEvent, struct lxqueue *q, struct lxev *e) { (void)q; (void)e; return 0; }   // no IME in front
LXS(void, AInputQueue_finishEvent, struct lxqueue *q, struct lxev *e, int handled) { (void)q; (void)handled; free(e); }

LXS(int32_t, AInputEvent_getType, const struct lxev *e) { return e->type; }
LXS(int32_t, AInputEvent_getSource, const struct lxev *e) { return e->source; }
// 0, as for the touches Android's own "input tap" makes. Unreal 5.7 throws away touches of a numbered device that Java
// hasn't told it about (Dec 24: it read every tap and did nothing)
LXS(int32_t, AInputEvent_getDeviceId, const struct lxev *e) { (void)e; return 0; }
LXS(void, AInputEvent_release, const struct lxev *e) { (void)e; }

static int pidx(const struct lxev *e, size_t i) { return i < (size_t)e->count ? (int)i : 0; }
LXS(int32_t, AMotionEvent_getAction, const struct lxev *e) { return e->action; }
LXS(int32_t, AMotionEvent_getFlags, const struct lxev *e) { (void)e; return 0; }
LXS(int32_t, AMotionEvent_getMetaState, const struct lxev *e) { return e->meta; }
LXS(int32_t, AMotionEvent_getButtonState, const struct lxev *e) { (void)e; return 0; }
LXS(int32_t, AMotionEvent_getEdgeFlags, const struct lxev *e) { (void)e; return 0; }
LXS(int64_t, AMotionEvent_getDownTime, const struct lxev *e) { return e->down; }
LXS(int64_t, AMotionEvent_getEventTime, const struct lxev *e) { return e->time; }
LXS(float, AMotionEvent_getXOffset, const struct lxev *e) { (void)e; return 0; }
LXS(float, AMotionEvent_getYOffset, const struct lxev *e) { (void)e; return 0; }
LXS(float, AMotionEvent_getXPrecision, const struct lxev *e) { (void)e; return 1; }
LXS(float, AMotionEvent_getYPrecision, const struct lxev *e) { (void)e; return 1; }
LXS(size_t, AMotionEvent_getPointerCount, const struct lxev *e) { return (size_t)e->count; }
LXS(int32_t, AMotionEvent_getPointerId, const struct lxev *e, size_t i) { return e->ids[pidx(e, i)]; }
LXS(int32_t, AMotionEvent_getToolType, const struct lxev *e, size_t i) { (void)e; (void)i; return 1; }   // finger
LXS(float, AMotionEvent_getX, const struct lxev *e, size_t i) { return e->xy[2 * pidx(e, i)]; }
LXS(float, AMotionEvent_getY, const struct lxev *e, size_t i) { return e->xy[2 * pidx(e, i) + 1]; }
LXS(float, AMotionEvent_getRawX, const struct lxev *e, size_t i) { return e->xy[2 * pidx(e, i)]; }
LXS(float, AMotionEvent_getRawY, const struct lxev *e, size_t i) { return e->xy[2 * pidx(e, i) + 1]; }
LXS(float, AMotionEvent_getPressure, const struct lxev *e, size_t i) { (void)e; (void)i; return 1; }
LXS(float, AMotionEvent_getSize, const struct lxev *e, size_t i) { (void)e; (void)i; return 0.1f; }
LXS(float, AMotionEvent_getTouchMajor, const struct lxev *e, size_t i) { (void)e; (void)i; return 10; }
LXS(float, AMotionEvent_getTouchMinor, const struct lxev *e, size_t i) { (void)e; (void)i; return 10; }
LXS(float, AMotionEvent_getOrientation, const struct lxev *e, size_t i) { (void)e; (void)i; return 0; }
LXS(float, AMotionEvent_getAxisValue, const struct lxev *e, int32_t axis, size_t i) {
  switch (axis) { case 0: return lxs_AMotionEvent_getX(e, i); case 1: return lxs_AMotionEvent_getY(e, i); case 2: return 1; case 3: return 0.1f; default: return 0; }
}
LXS(size_t, AMotionEvent_getHistorySize, const struct lxev *e) { (void)e; return 0; }
LXS(int64_t, AMotionEvent_getHistoricalEventTime, const struct lxev *e, size_t h) { (void)h; return e->time; }
LXS(float, AMotionEvent_getHistoricalX, const struct lxev *e, size_t i, size_t h) { (void)h; return lxs_AMotionEvent_getX(e, i); }
LXS(float, AMotionEvent_getHistoricalY, const struct lxev *e, size_t i, size_t h) { (void)h; return lxs_AMotionEvent_getY(e, i); }
LXS(float, AMotionEvent_getHistoricalAxisValue, const struct lxev *e, int32_t axis, size_t i, size_t h) { (void)h; return lxs_AMotionEvent_getAxisValue(e, axis, i); }

LXS(int32_t, AKeyEvent_getAction, const struct lxev *e) { return e->action; }
LXS(int32_t, AKeyEvent_getFlags, const struct lxev *e) { (void)e; return 0; }
LXS(int32_t, AKeyEvent_getKeyCode, const struct lxev *e) { return e->code; }
LXS(int32_t, AKeyEvent_getScanCode, const struct lxev *e) { return e->code; }
LXS(int32_t, AKeyEvent_getMetaState, const struct lxev *e) { return e->meta; }
LXS(int32_t, AKeyEvent_getRepeatCount, const struct lxev *e) { return e->repeat; }
LXS(int64_t, AKeyEvent_getDownTime, const struct lxev *e) { return e->down; }
LXS(int64_t, AKeyEvent_getEventTime, const struct lxev *e) { return e->time; }

// ---------- the activity ----------
struct anact;
struct callbacks {
  void (*onStart)(struct anact *);
  void (*onResume)(struct anact *);
  void *(*onSaveInstanceState)(struct anact *, size_t *);
  void (*onPause)(struct anact *);
  void (*onStop)(struct anact *);
  void (*onDestroy)(struct anact *);
  void (*onWindowFocusChanged)(struct anact *, int);
  void (*onNativeWindowCreated)(struct anact *, struct lx_window *);
  void (*onNativeWindowResized)(struct anact *, struct lx_window *);
  void (*onNativeWindowRedrawNeeded)(struct anact *, struct lx_window *);
  void (*onNativeWindowDestroyed)(struct anact *, struct lx_window *);
  void (*onInputQueueCreated)(struct anact *, struct lxqueue *);
  void (*onInputQueueDestroyed)(struct anact *, struct lxqueue *);
  void (*onContentRectChanged)(struct anact *, const void *);
  void (*onConfigurationChanged)(struct anact *);
  void (*onLowMemory)(struct anact *);
};
struct anact {   // ANativeActivity, field for field
  struct callbacks *callbacks;
  void *vm, *env, *clazz;
  const char *internalDataPath, *externalDataPath;
  int32_t sdkVersion;
  void *instance, *assetManager;
  const char *obbPath;
};
struct handle { struct anact a; struct callbacks cb; struct lxqueue *q; struct lx_window *win; void *real_vm; };

typedef void **jtab;
#define T(env) (*(jtab *)(env))
static char *jstr(void *env, void *s) {
  if (!s) return NULL;
  const char *c = ((const char *(*)(void *, void *, void *))T(env)[169])(env, s, NULL);
  char *r = c ? strdup(c) : NULL;
  if (c) ((void (*)(void *, void *, const char *))T(env)[170])(env, s, c);
  return r;
}
void *lxj_wrap_env(void *real);
int64_t Java_android_app_NativeActivity_nativeCreate(void *env, void *cls, void *act, void *lib, void *func, void *internal,
                                                     void *external, int32_t sdk, void *assets) {
  (void)cls; lx_start();
  char *l = jstr(env, lib), *f = jstr(env, func), so[256];
  snprintf(so, sizeof so, "lib%s.so", l ? l : "main");
  void (*on_create)(struct anact *, void *, size_t) = (void (*)(struct anact *, void *, size_t))lx_sym(so, f ? f : "ANativeActivity_onCreate");
  if (!on_create) on_create = (void (*)(struct anact *, void *, size_t))lx_sym(NULL, f ? f : "ANativeActivity_onCreate");
  if (!on_create) { lx_log(6, "lx", "NativeActivity: the app's onCreate isn't in the translated libraries"); free(l); free(f); return 0; }
  struct handle *h = calloc(1, sizeof *h);
  void *vm = 0; ((int32_t (*)(void *, void **))T(env)[219])(env, &vm);   // GetJavaVM
  h->real_vm = vm;
  h->a.callbacks = &h->cb;
  h->a.vm = lxj_wrap_vm(vm);
  h->a.env = lxj_wrap_env(env);
  h->a.clazz = ((void *(*)(void *, void *))T(env)[21])(env, act);   // NewGlobalRef
  h->a.internalDataPath = jstr(env, internal);
  h->a.externalDataPath = jstr(env, external);
  h->a.obbPath = h->a.externalDataPath;
  h->a.sdkVersion = sdk;
  h->a.assetManager = lxs_AAssetManager_fromJava(h->a.env, assets);
  h->q = queue_new();
  if (getenv("LX_TRACE")) fprintf(stderr, "lx: NativeActivity %s in %s\n", f ? f : "ANativeActivity_onCreate", so);
  free(l); free(f);
  on_create(&h->a, NULL, 0);
  return (int64_t)(intptr_t)h;
}
void Java_android_app_NativeActivity_nativeEvent(void *env, void *cls, int64_t hv, int32_t what, int64_t arg) {
  (void)cls; struct handle *h = (struct handle *)(intptr_t)hv; if (!h) return;
  struct callbacks *c = &h->cb; struct anact *a = &h->a;
  a->env = lxj_wrap_env(env);
  switch (what) {
    case 1: if (c->onStart) c->onStart(a); break;
    case 2: if (c->onResume) c->onResume(a); break;
    case 3: if (c->onSaveInstanceState) { size_t n = 0; void *s = c->onSaveInstanceState(a, &n); free(s); }
            if (c->onPause) c->onPause(a); break;
    case 4: if (c->onStop) c->onStop(a); break;
    case 5: if (c->onDestroy) c->onDestroy(a); break;
    case 6: if (c->onWindowFocusChanged) c->onWindowFocusChanged(a, arg != 0); break;
    case 7: if (c->onLowMemory) c->onLowMemory(a); break;
    case 8: if (c->onConfigurationChanged) c->onConfigurationChanged(a); break;
    case 10: if (h->win && c->onNativeWindowDestroyed) c->onNativeWindowDestroyed(a, h->win);
             h->win = lx_window_for_layer((void *)(intptr_t)arg);
             if (h->win && c->onNativeWindowCreated) c->onNativeWindowCreated(a, h->win); break;
    case 11: if (h->win && c->onNativeWindowResized) c->onNativeWindowResized(a, h->win); break;
    case 12: if (h->win && c->onNativeWindowRedrawNeeded) c->onNativeWindowRedrawNeeded(a, h->win); break;
    case 13: if (h->win && c->onNativeWindowDestroyed) c->onNativeWindowDestroyed(a, h->win); h->win = NULL; break;
    case 20: if (c->onInputQueueCreated) c->onInputQueueCreated(a, h->q); break;
    case 21: if (c->onInputQueueDestroyed) c->onInputQueueDestroyed(a, h->q); break;
  }
}
void Java_android_app_NativeActivity_nativeMotion(void *env, void *cls, int64_t hv, int32_t action, int32_t index, int32_t count,
                                                  void *ids, void *xy, int64_t time, int64_t down) {
  (void)cls; struct handle *h = (struct handle *)(intptr_t)hv; if (!h) return;
  struct lxev *e = calloc(1, sizeof *e);
  e->type = 2; e->source = 0x1002;   // AINPUT_SOURCE_TOUCHSCREEN
  e->count = count > MAXP ? MAXP : count;
  e->action = (action == 5 || action == 6) ? action | (index << 8) : action;   // POINTER_DOWN/UP carry the pointer index
  ((void (*)(void *, void *, int, int, int32_t *))T(env)[203])(env, ids, 0, e->count, e->ids);       // GetIntArrayRegion
  ((void (*)(void *, void *, int, int, float *))T(env)[205])(env, xy, 0, 2 * e->count, e->xy);       // GetFloatArrayRegion
  e->time = time; e->down = down;
  queue_push(h->q, e);
}
void Java_android_app_NativeActivity_nativeKey(void *env, void *cls, int64_t hv, int32_t action, int32_t code, int32_t meta,
                                               int32_t repeat, int64_t time) {
  (void)env; (void)cls; struct handle *h = (struct handle *)(intptr_t)hv; if (!h) return;
  struct lxev *e = calloc(1, sizeof *e);
  e->type = 1; e->source = 0x101;   // AINPUT_SOURCE_KEYBOARD
  e->action = action; e->code = code; e->meta = meta; e->repeat = repeat; e->time = e->down = time;
  queue_push(h->q, e);
}

// ---------- calls the app makes back into its activity ----------
static void call_void(struct anact *a, const char *name, const char *sig, const int64_t *args) {
  struct handle *h = (struct handle *)a; void *env = 0;
  void **vt = *(void ***)h->real_vm;
  if (((int32_t (*)(void *, void **, int32_t))vt[6])(h->real_vm, &env, 0x00010006) != 0)   // GetEnv
    ((int32_t (*)(void *, void **, void *))vt[4])(h->real_vm, &env, NULL);                  // AttachCurrentThread
  void *cls = ((void *(*)(void *, void *))T(env)[31])(env, a->clazz);
  void *mid = ((void *(*)(void *, void *, const char *, const char *))T(env)[33])(env, cls, name, sig);
  if (!mid) { ((void (*)(void *))T(env)[17])(env); return; }
  ((void (*)(void *, void *, void *, const int64_t *))T(env)[63])(env, a->clazz, mid, args);   // CallVoidMethodA
  ((void (*)(void *))T(env)[17])(env);   // an exception in Java mustn't leak into the app's C code
}
LXS(void, ANativeActivity_finish, struct anact *a) { call_void(a, "finish", "()V", NULL); }
LXS(void, ANativeActivity_setWindowFormat, struct anact *a, int32_t f) { int64_t v[1] = { f }; call_void(a, "setWindowFormat", "(I)V", v); }
LXS(void, ANativeActivity_setWindowFlags, struct anact *a, uint32_t add, uint32_t rm) { int64_t v[2] = { (int32_t)add, (int32_t)rm }; call_void(a, "setWindowFlags", "(II)V", v); }
LXS(void, ANativeActivity_showSoftInput, struct anact *a, uint32_t f) { int64_t v[1] = { (int32_t)f }; call_void(a, "showIme", "(I)V", v); }
LXS(void, ANativeActivity_hideSoftInput, struct anact *a, uint32_t f) { int64_t v[1] = { (int32_t)f }; call_void(a, "hideIme", "(I)V", v); }
