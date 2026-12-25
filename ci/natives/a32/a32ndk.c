// a32: EGL and the Android NDK pieces Unity uses (window, looper, sensors) for 32-bit code. Each calls the 64-bit
// path's lxs_* version (weak: a build without the shim still links, and the call reports what is missing). Host
// objects (displays, configs, contexts, surfaces, windows, loopers, sensors, queues) reach the guest as handles
// from one table; the same host object always gets the same handle, so the guest can compare them.
#include <pthread.h>
#include <stdint.h>
#include <stdio.h>
#include <time.h>
#include <stdlib.h>
#include <string.h>
#include "a32sys.h"

#define ARG(i) a32_arg(c, i)
#define G(a) ((void *)A32_G(c, a))
#define GP(a) ((a) ? (void *)A32_G(c, a) : NULL)
#define RET(v) (c->r[0] = (uint32_t)(v))

// ---------------- handles for host objects ----------------
static void **objs; static uint32_t nobj, capobj; static pthread_mutex_t omu = PTHREAD_MUTEX_INITIALIZER;
static struct { void *p; uint32_t h; } *ohash; static uint32_t ohcap;
static uint32_t oh_slot(void *p) { uint32_t i = (uint32_t)(((uintptr_t)p >> 4) * 2654435761u) & (ohcap - 1); while (ohash[i].p && ohash[i].p != p) i = (i + 1) & (ohcap - 1); return i; }
uint32_t a32_handle(void *p) {
    if (!p) return 0;
    pthread_mutex_lock(&omu);
    if (ohcap && ohash[oh_slot(p)].p == p) { uint32_t h = ohash[oh_slot(p)].h; pthread_mutex_unlock(&omu); return h; }
    if (nobj + 1 >= capobj) { capobj = capobj ? capobj * 2 : 256; objs = realloc(objs, capobj * sizeof *objs); }
    if (2 * (nobj + 1) >= ohcap) {
        uint32_t oc = ohcap; void *old = ohash;
        ohcap = oc ? oc * 2 : 512; ohash = calloc(ohcap, sizeof *ohash);
        for (uint32_t i = 0; i < oc; i++) { void *q = ((typeof(ohash))old)[i].p; if (q) { uint32_t s = oh_slot(q); ohash[s].p = q; ohash[s].h = ((typeof(ohash))old)[i].h; } }
        free(old);
    }
    uint32_t h = 0x50000000u | ++nobj;
    objs[nobj] = p;
    uint32_t s = oh_slot(p); ohash[s].p = p; ohash[s].h = h;
    pthread_mutex_unlock(&omu);
    return h;
}
void *a32_obj(uint32_t h) {
    if (!h) return NULL;
    pthread_mutex_lock(&omu);
    uint32_t i = h & 0x0FFFFFFF;
    void *p = (h >> 28) == 5 && i <= nobj ? objs[i] : NULL;
    pthread_mutex_unlock(&omu);
    return p;
}
#define O(i) a32_obj(ARG(i))
static void missing(const char *n) { static int k; if (k++ < 20) fprintf(stderr, "a32 ndk: %s has no host function in this build\n", n); }
#define NEED(f) do { if (!lxs_##f) { missing(#f); RET(0); return; } } while (0)
static uint32_t copy_str(struct a32ctx *c, const char *s) {        // strings the host keeps: copied once each
    static struct { const char *h; uint32_t g; } seen[256]; static int n; static pthread_mutex_t mu = PTHREAD_MUTEX_INITIALIZER;
    if (!s) return 0;
    pthread_mutex_lock(&mu);
    for (int i = 0; i < n; i++) if (seen[i].h == s) { uint32_t g = seen[i].g; pthread_mutex_unlock(&mu); return g; }
    uint32_t g = a32_malloc(c, (uint32_t)strlen(s) + 1); strcpy(G(g), s);
    if (n < 256) { seen[n].h = s; seen[n].g = g; n++; }
    pthread_mutex_unlock(&mu);
    return g;
}

// ---------------- EGL ----------------
#define W __attribute__((weak))
void *lxs_eglGetDisplay(void *) W; unsigned lxs_eglInitialize(void *, int *, int *) W; unsigned lxs_eglTerminate(void *) W;
unsigned lxs_eglReleaseThread(void) W; int lxs_eglGetError(void) W; const char *lxs_eglQueryString(void *, int) W;
unsigned lxs_eglGetConfigs(void *, void **, int, int *) W; unsigned lxs_eglChooseConfig(void *, const int *, void **, int, int *) W;
unsigned lxs_eglGetConfigAttrib(void *, void *, int, int *) W; unsigned lxs_eglBindAPI(unsigned) W;
void *lxs_eglCreateContext(void *, void *, void *, const int *) W; unsigned lxs_eglDestroyContext(void *, void *) W;
unsigned lxs_eglQueryContext(void *, void *, int, int *) W; void *lxs_eglCreateWindowSurface(void *, void *, void *, const int *) W;
void *lxs_eglCreatePbufferSurface(void *, void *, const int *) W; unsigned lxs_eglDestroySurface(void *, void *) W;
unsigned lxs_eglMakeCurrent(void *, void *, void *, void *) W; void *lxs_eglGetCurrentContext(void) W;
void *lxs_eglGetCurrentSurface(int) W; unsigned lxs_eglQuerySurface(void *, void *, int, int *) W;
unsigned lxs_eglSurfaceAttrib(void *, void *, int, int) W; unsigned lxs_eglSwapInterval(void *, int) W;
unsigned lxs_eglSwapBuffers(void *, void *) W;
static void e_GetDisplay(struct a32ctx *c) { NEED(eglGetDisplay); RET(a32_handle(lxs_eglGetDisplay((void *)(uintptr_t)ARG(0)))); }
static void e_Initialize(struct a32ctx *c) { NEED(eglInitialize); RET(lxs_eglInitialize(O(0), GP(ARG(1)), GP(ARG(2)))); }
static void e_Terminate(struct a32ctx *c) { NEED(eglTerminate); RET(lxs_eglTerminate(O(0))); }
static void e_ReleaseThread(struct a32ctx *c) { NEED(eglReleaseThread); RET(lxs_eglReleaseThread()); }
static void e_GetError(struct a32ctx *c) { if (!lxs_eglGetError) { RET(0x3000); return; } RET(lxs_eglGetError()); }
static void e_QueryString(struct a32ctx *c) { NEED(eglQueryString); RET(copy_str(c, lxs_eglQueryString(O(0), (int)ARG(1)))); }
static void configs_out(struct a32ctx *c, void **hc, uint32_t out, int got) { if (out) for (int i = 0; i < got; i++) ((uint32_t *)G(out))[i] = a32_handle(hc[i]); }
static void e_GetConfigs(struct a32ctx *c) {
    NEED(eglGetConfigs);
    int n = (int)ARG(2), num = 0; void **hc = ARG(1) && n > 0 ? calloc((size_t)n, sizeof *hc) : NULL;
    unsigned r = lxs_eglGetConfigs(O(0), hc, hc ? n : 0, &num);
    configs_out(c, hc, ARG(1), num < n ? num : n); free(hc);
    if (ARG(3)) *(int32_t *)G(ARG(3)) = num;
    RET(r);
}
static void e_ChooseConfig(struct a32ctx *c) {
    NEED(eglChooseConfig);
    int n = (int)ARG(3), num = 0; void **hc = ARG(2) && n > 0 ? calloc((size_t)n, sizeof *hc) : NULL;
    unsigned r = lxs_eglChooseConfig(O(0), GP(ARG(1)), hc, hc ? n : 0, &num);
    configs_out(c, hc, ARG(2), num < n ? num : n); free(hc);
    if (ARG(4)) *(int32_t *)G(ARG(4)) = num;
    RET(r);
}
static void e_GetConfigAttrib(struct a32ctx *c) { NEED(eglGetConfigAttrib); RET(lxs_eglGetConfigAttrib(O(0), O(1), (int)ARG(2), GP(ARG(3)))); }
static void e_BindAPI(struct a32ctx *c) { NEED(eglBindAPI); RET(lxs_eglBindAPI(ARG(0))); }
static void e_CreateContext(struct a32ctx *c) { NEED(eglCreateContext); RET(a32_handle(lxs_eglCreateContext(O(0), O(1), O(2), GP(ARG(3))))); }
static void e_DestroyContext(struct a32ctx *c) { NEED(eglDestroyContext); RET(lxs_eglDestroyContext(O(0), O(1))); }
static void e_QueryContext(struct a32ctx *c) { NEED(eglQueryContext); RET(lxs_eglQueryContext(O(0), O(1), (int)ARG(2), GP(ARG(3)))); }
static void e_CreateWindowSurface(struct a32ctx *c) { NEED(eglCreateWindowSurface); RET(a32_handle(lxs_eglCreateWindowSurface(O(0), O(1), O(2), GP(ARG(3))))); }
static void e_CreatePbufferSurface(struct a32ctx *c) { NEED(eglCreatePbufferSurface); RET(a32_handle(lxs_eglCreatePbufferSurface(O(0), O(1), GP(ARG(2))))); }
static void e_DestroySurface(struct a32ctx *c) { NEED(eglDestroySurface); RET(lxs_eglDestroySurface(O(0), O(1))); }
static void e_MakeCurrent(struct a32ctx *c) { NEED(eglMakeCurrent); RET(lxs_eglMakeCurrent(O(0), O(1), O(2), O(3))); }
static void e_GetCurrentContext(struct a32ctx *c) { NEED(eglGetCurrentContext); RET(a32_handle(lxs_eglGetCurrentContext())); }
static void e_GetCurrentSurface(struct a32ctx *c) { NEED(eglGetCurrentSurface); RET(a32_handle(lxs_eglGetCurrentSurface((int)ARG(0)))); }
static void e_QuerySurface(struct a32ctx *c) { NEED(eglQuerySurface); RET(lxs_eglQuerySurface(O(0), O(1), (int)ARG(2), GP(ARG(3)))); }
static void e_SurfaceAttrib(struct a32ctx *c) { NEED(eglSurfaceAttrib); RET(lxs_eglSurfaceAttrib(O(0), O(1), (int)ARG(2), (int)ARG(3))); }
static void e_SwapInterval(struct a32ctx *c) { NEED(eglSwapInterval); RET(lxs_eglSwapInterval(O(0), (int)ARG(1))); }
// the lab's Simulator runs (LAB_THREADS): every 5 seconds, frames shown, draw calls, vertices and the longest frame
// (Flappy Bird's picture stopped moving in the Simulator, whose OpenGL ES draws in software)
unsigned long a32gl_draws; uint64_t a32gl_verts;
static void frame_report(void) {
    static int on = -1; static struct timespec t0, last; static unsigned long frames, d0; static uint64_t v0; static double longest;
    if (on < 0) on = getenv("LAB_THREADS") || getenv("A32_FRAME_REPORT");
    if (!on) return;
    struct timespec now; clock_gettime(CLOCK_MONOTONIC, &now);
    if (!t0.tv_sec) { t0 = last = now; d0 = a32gl_draws; v0 = a32gl_verts; return; }
    double ms = (now.tv_sec - last.tv_sec) * 1e3 + (now.tv_nsec - last.tv_nsec) / 1e6; if (ms > longest) longest = ms;
    last = now; frames++;
    double span = (now.tv_sec - t0.tv_sec) + (now.tv_nsec - t0.tv_nsec) / 1e9;
    if (span >= 5.0) {
        fprintf(stderr, "a32 frames: %lu in %.1f s, %lu draw calls, %llu vertices, longest frame %.0f ms\n", frames, span,
                a32gl_draws - d0, (unsigned long long)(a32gl_verts - v0), longest);
        t0 = now; frames = 0; d0 = a32gl_draws; v0 = a32gl_verts; longest = 0;
    }
}
static void e_SwapBuffers(struct a32ctx *c) { NEED(eglSwapBuffers); RET(lxs_eglSwapBuffers(O(0), O(1))); frame_report(); }
// the EGL extensions Android's frame pacing (Swappy, in Unity) needs before it will draw: without them its EGL
// helper is never made and the first swap reads through a null pointer (Flappy Bird, Dec 25)
unsigned lxs_eglPresentationTimeANDROID(void *, void *, int64_t) W; void *lxs_eglCreateSyncKHR(void *, unsigned, const int *) W;
unsigned lxs_eglDestroySyncKHR(void *, void *) W; int lxs_eglClientWaitSyncKHR(void *, void *, int, uint64_t) W;
unsigned lxs_eglGetSyncAttribKHR(void *, void *, int, int *) W; unsigned lxs_eglSwapBuffersWithDamageKHR(void *, void *, const int *, int) W;
unsigned lxs_eglSetDamageRegionKHR(void *, void *, const int *, int) W; unsigned lxs_eglWaitClient(void) W; unsigned lxs_eglWaitGL(void) W;
unsigned lxs_eglWaitNative(int) W; void *lxs_eglCreateImageKHR(void *, void *, unsigned, void *, const int *) W;
unsigned lxs_eglDestroyImageKHR(void *, void *) W; int lxs_eglDupNativeFenceFDANDROID(void *, void *) W;
static void e_PresentationTime(struct a32ctx *c) { NEED(eglPresentationTimeANDROID); RET(lxs_eglPresentationTimeANDROID(O(0), O(1), (int64_t)((uint64_t)ARG(2) | (uint64_t)ARG(3) << 32))); }
static void e_CreateSync(struct a32ctx *c) { NEED(eglCreateSyncKHR); RET(a32_handle(lxs_eglCreateSyncKHR(O(0), ARG(1), GP(ARG(2))))); }
static void e_DestroySync(struct a32ctx *c) { NEED(eglDestroySyncKHR); RET(lxs_eglDestroySyncKHR(O(0), O(1))); }
static void e_ClientWaitSync(struct a32ctx *c) {   // the 64-bit timeout goes on the stack: r3 is skipped for alignment
    NEED(eglClientWaitSyncKHR); RET((uint32_t)lxs_eglClientWaitSyncKHR(O(0), O(1), (int)ARG(2), (uint64_t)ARG(4) | (uint64_t)ARG(5) << 32)); }
static void e_GetSyncAttrib(struct a32ctx *c) { NEED(eglGetSyncAttribKHR); RET(lxs_eglGetSyncAttribKHR(O(0), O(1), (int)ARG(2), GP(ARG(3)))); }
static void e_SwapDamage(struct a32ctx *c) { NEED(eglSwapBuffersWithDamageKHR); RET(lxs_eglSwapBuffersWithDamageKHR(O(0), O(1), GP(ARG(2)), (int)ARG(3))); }
static void e_SetDamage(struct a32ctx *c) { NEED(eglSetDamageRegionKHR); RET(lxs_eglSetDamageRegionKHR(O(0), O(1), GP(ARG(2)), (int)ARG(3))); }
static void e_WaitClient(struct a32ctx *c) { NEED(eglWaitClient); RET(lxs_eglWaitClient()); }
static void e_WaitGL(struct a32ctx *c) { NEED(eglWaitGL); RET(lxs_eglWaitGL()); }
static void e_WaitNative(struct a32ctx *c) { NEED(eglWaitNative); RET(lxs_eglWaitNative((int)ARG(0))); }
static void e_CreateImage(struct a32ctx *c) { NEED(eglCreateImageKHR); RET(a32_handle(lxs_eglCreateImageKHR(O(0), O(1), ARG(2), NULL, GP(ARG(4))))); }
static void e_DestroyImage(struct a32ctx *c) { NEED(eglDestroyImageKHR); RET(lxs_eglDestroyImageKHR(O(0), O(1))); }
static void e_DupFence(struct a32ctx *c) { NEED(eglDupNativeFenceFDANDROID); RET((uint32_t)lxs_eglDupNativeFenceFDANDROID(O(0), O(1))); }
uint32_t a32_host_sym(const char *name);
static void e_GetProcAddress(struct a32ctx *c) { RET(ARG(0) ? a32_host_sym(G(ARG(0))) : 0); }   // GL functions by name

// ---------------- ANativeWindow ----------------
void *lxs_ANativeWindow_fromSurface(void *, void *) W; void lxs_ANativeWindow_acquire(void *) W; void lxs_ANativeWindow_release(void *) W;
int lxs_ANativeWindow_getWidth(void *) W; int lxs_ANativeWindow_getHeight(void *) W; int lxs_ANativeWindow_getFormat(void *) W;
int lxs_ANativeWindow_setBuffersGeometry(void *, int, int, int) W; int lxs_ANativeWindow_setFrameRate(void *, float, int) W;
void *a32j_host_env(void); void *a32j_host_ref(uint32_t h);          // a32jni.c
static void w_fromSurface(struct a32ctx *c) {
    NEED(ANativeWindow_fromSurface);
    struct { void **table; void *real; } wenv = {NULL, a32j_host_env()};   // the shim reads only the real env
    RET(a32_handle(lxs_ANativeWindow_fromSurface(&wenv, a32j_host_ref(ARG(1)))));
}
static void w_acquire(struct a32ctx *c) { if (lxs_ANativeWindow_acquire) lxs_ANativeWindow_acquire(O(0)); }
static void w_release(struct a32ctx *c) { if (lxs_ANativeWindow_release) lxs_ANativeWindow_release(O(0)); }
static void w_getWidth(struct a32ctx *c) { NEED(ANativeWindow_getWidth); RET(lxs_ANativeWindow_getWidth(O(0))); }
static void w_getHeight(struct a32ctx *c) { NEED(ANativeWindow_getHeight); RET(lxs_ANativeWindow_getHeight(O(0))); }
static void w_getFormat(struct a32ctx *c) { NEED(ANativeWindow_getFormat); RET(lxs_ANativeWindow_getFormat(O(0))); }
static void w_setBuffersGeometry(struct a32ctx *c) { NEED(ANativeWindow_setBuffersGeometry); RET(lxs_ANativeWindow_setBuffersGeometry(O(0), (int)ARG(1), (int)ARG(2), (int)ARG(3))); }
static void w_setFrameRate(struct a32ctx *c) { NEED(ANativeWindow_setFrameRate); float f; uint32_t b = ARG(1); memcpy(&f, &b, 4); RET(lxs_ANativeWindow_setFrameRate(O(0), f, (int)ARG(2))); }

// ---------------- ALooper ----------------
void *lxs_ALooper_prepare(int) W; void *lxs_ALooper_forThread(void) W; void lxs_ALooper_acquire(void *) W; void lxs_ALooper_release(void *) W;
void lxs_ALooper_wake(void *) W; int lxs_ALooper_pollAll(int, int *, int *, void **) W; int lxs_ALooper_pollOnce(int, int *, int *, void **) W;
static void l_prepare(struct a32ctx *c) { NEED(ALooper_prepare); RET(a32_handle(lxs_ALooper_prepare((int)ARG(0)))); }
static void l_forThread(struct a32ctx *c) { NEED(ALooper_forThread); RET(a32_handle(lxs_ALooper_forThread())); }
static void l_acquire(struct a32ctx *c) { if (lxs_ALooper_acquire) lxs_ALooper_acquire(O(0)); }
static void l_release(struct a32ctx *c) { if (lxs_ALooper_release) lxs_ALooper_release(O(0)); }
static void l_wake(struct a32ctx *c) { if (lxs_ALooper_wake) lxs_ALooper_wake(O(0)); }
static void l_poll(struct a32ctx *c, int once) {                    // the data the guest gave comes back as its 32-bit value
    int (*f)(int, int *, int *, void **) = once ? lxs_ALooper_pollOnce : lxs_ALooper_pollAll;
    if (!f) { RET(-4); return; }                                    // ALOOPER_POLL_ERROR
    void *data = NULL;
    int r = f((int)ARG(0), GP(ARG(1)), GP(ARG(2)), &data);
    if (ARG(3)) *(uint32_t *)G(ARG(3)) = (uint32_t)(uintptr_t)data;
    RET(r);
}
// AChoreographer (Android's frame clock): Swappy, in Unity, times frames with it; without it a 32-bit Unity's frame
// pacing had a refresh period of 0 and two threads spun forever (Flappy Bird, Dec 25). The frame callback runs the
// guest's function on the thread that polls its looper; the 32-bit API's frame time is a 32-bit long
void *lxs_AChoreographer_getInstance(void) W;
void lxs_AChoreographer_postFrameCallbackDelayed(void *, void (*)(long, void *), void *, long) W;
void lxs_AChoreographer_postFrameCallbackDelayed64(void *, void (*)(int64_t, void *), void *, uint32_t) W;
struct gframe { uint32_t fn, data; int wide; };
static void ch_fire(int64_t ns, struct gframe *g) {
    struct a32ctx *c = a32_thread_ctx(); uint32_t w[3]; int n;
    if (g->wide) { w[0] = (uint32_t)ns; w[1] = (uint32_t)((uint64_t)ns >> 32); w[2] = g->data; n = 3; }
    else { w[0] = (uint32_t)ns; w[1] = g->data; n = 2; }
    uint32_t fn = g->fn; free(g);
    a32_callx(c, fn, w, n);
}
static void ch_fire32(long ns, void *p) { ch_fire((int64_t)ns, p); }
static void ch_fire64(int64_t ns, void *p) { ch_fire(ns, p); }
static void ch_post(struct a32ctx *c, int wide, uint32_t ms) {
    struct gframe *g = calloc(1, sizeof *g); if (!g) return;
    g->fn = ARG(1); g->data = ARG(2); g->wide = wide;
    if (lxs_AChoreographer_postFrameCallbackDelayed64) lxs_AChoreographer_postFrameCallbackDelayed64(O(0), ch_fire64, g, ms);
    else if (lxs_AChoreographer_postFrameCallbackDelayed) lxs_AChoreographer_postFrameCallbackDelayed(O(0), ch_fire32, g, (long)ms);
    else free(g);
}
static void ch_getInstance(struct a32ctx *c) { NEED(AChoreographer_getInstance); RET(a32_handle(lxs_AChoreographer_getInstance())); }
static void ch_postFrame(struct a32ctx *c) { ch_post(c, 0, 0); }
static void ch_postFrameDelayed(struct a32ctx *c) { ch_post(c, 0, ARG(3)); }
static void ch_postFrame64(struct a32ctx *c) { ch_post(c, 1, 0); }
static void ch_postFrameDelayed64(struct a32ctx *c) { ch_post(c, 1, ARG(3)); }
static void ch_refreshCb(struct a32ctx *c) { (void)c; }           // the refresh rate never changes here
static void l_pollAll(struct a32ctx *c) { l_poll(c, 0); }
static void l_pollOnce(struct a32ctx *c) { l_poll(c, 1); }

// ---------------- sensors ----------------
void *lxs_ASensorManager_getInstance(void) W; void *lxs_ASensorManager_getInstanceForPackage(const char *) W;
int lxs_ASensorManager_getSensorList(void *, void *const **) W; void *lxs_ASensorManager_getDefaultSensor(void *, int) W;
const char *lxs_ASensor_getName(const void *) W; const char *lxs_ASensor_getVendor(const void *) W; int lxs_ASensor_getType(const void *) W;
float lxs_ASensor_getResolution(const void *) W; int lxs_ASensor_getMinDelay(const void *) W;
void *lxs_ASensorManager_createEventQueue(void *, void *, int, void *, void *) W; int lxs_ASensorManager_destroyEventQueue(void *, void *) W;
int lxs_ASensorEventQueue_enableSensor(void *, const void *) W; int lxs_ASensorEventQueue_disableSensor(void *, const void *) W;
int lxs_ASensorEventQueue_setEventRate(void *, const void *, int32_t) W; int lxs_ASensorEventQueue_hasEvents(void *) W;
long lxs_ASensorEventQueue_getEvents(void *, void *, size_t) W;
static void s_getInstance(struct a32ctx *c) { NEED(ASensorManager_getInstance); RET(a32_handle(lxs_ASensorManager_getInstance())); }
static void s_getInstanceForPackage(struct a32ctx *c) { NEED(ASensorManager_getInstanceForPackage); RET(a32_handle(lxs_ASensorManager_getInstanceForPackage(GP(ARG(0))))); }
static void s_getSensorList(struct a32ctx *c) {                     // a guest array of handles, made once per manager
    NEED(ASensorManager_getSensorList);
    void *const *list = NULL;
    int n = lxs_ASensorManager_getSensorList(O(0), &list);
    static uint32_t g; static int gn;
    if (!g || gn != n) { g = a32_malloc(c, 4u * (uint32_t)(n > 0 ? n : 1)); gn = n; }
    for (int i = 0; i < n; i++) ((uint32_t *)G(g))[i] = a32_handle(list[i]);
    if (ARG(1)) *(uint32_t *)G(ARG(1)) = g;
    RET(n);
}
static void s_getDefaultSensor(struct a32ctx *c) { NEED(ASensorManager_getDefaultSensor); RET(a32_handle(lxs_ASensorManager_getDefaultSensor(O(0), (int)ARG(1)))); }
static void s_getName(struct a32ctx *c) { NEED(ASensor_getName); RET(copy_str(c, lxs_ASensor_getName(O(0)))); }
static void s_getVendor(struct a32ctx *c) { NEED(ASensor_getVendor); RET(copy_str(c, lxs_ASensor_getVendor(O(0)))); }
static void s_getType(struct a32ctx *c) { NEED(ASensor_getType); RET(lxs_ASensor_getType(O(0))); }
static void s_getResolution(struct a32ctx *c) { NEED(ASensor_getResolution); float f = lxs_ASensor_getResolution(O(0)); memcpy(&c->r[0], &f, 4); }
static void s_getMinDelay(struct a32ctx *c) { NEED(ASensor_getMinDelay); RET(lxs_ASensor_getMinDelay(O(0))); }
static void s_createEventQueue(struct a32ctx *c) {
    NEED(ASensorManager_createEventQueue);
    if (ARG(3)) fprintf(stderr, "a32 ndk: sensor queue callbacks from 32-bit code are not run; Unity polls instead\n");
    RET(a32_handle(lxs_ASensorManager_createEventQueue(O(0), O(1), (int)ARG(2), NULL, (void *)(uintptr_t)ARG(4))));
}
static void s_destroyEventQueue(struct a32ctx *c) { NEED(ASensorManager_destroyEventQueue); RET(lxs_ASensorManager_destroyEventQueue(O(0), O(1))); }
static void s_enable(struct a32ctx *c) { NEED(ASensorEventQueue_enableSensor); RET(lxs_ASensorEventQueue_enableSensor(O(0), O(1))); }
static void s_disable(struct a32ctx *c) { NEED(ASensorEventQueue_disableSensor); RET(lxs_ASensorEventQueue_disableSensor(O(0), O(1))); }
static void s_setRate(struct a32ctx *c) { NEED(ASensorEventQueue_setEventRate); RET(lxs_ASensorEventQueue_setEventRate(O(0), O(1), (int32_t)ARG(2))); }
static void s_hasEvents(struct a32ctx *c) { NEED(ASensorEventQueue_hasEvents); RET(lxs_ASensorEventQueue_hasEvents(O(0))); }
// ASensorEvent is 104 bytes with the same layout on 32 and 64 bits (its 64-bit timestamp is 8-aligned in both)
static void s_getEvents(struct a32ctx *c) { NEED(ASensorEventQueue_getEvents); RET((int32_t)lxs_ASensorEventQueue_getEvents(O(0), GP(ARG(1)), ARG(2))); }

void a32_ndk_bind(void) {
    static const struct { const char *n; a32_handler h; } t[] = {
        {"eglGetDisplay", e_GetDisplay}, {"eglInitialize", e_Initialize}, {"eglTerminate", e_Terminate},
        {"eglReleaseThread", e_ReleaseThread}, {"eglGetError", e_GetError}, {"eglQueryString", e_QueryString},
        {"eglGetConfigs", e_GetConfigs}, {"eglChooseConfig", e_ChooseConfig}, {"eglGetConfigAttrib", e_GetConfigAttrib},
        {"eglBindAPI", e_BindAPI}, {"eglCreateContext", e_CreateContext}, {"eglDestroyContext", e_DestroyContext},
        {"eglQueryContext", e_QueryContext}, {"eglCreateWindowSurface", e_CreateWindowSurface},
        {"eglCreatePbufferSurface", e_CreatePbufferSurface}, {"eglDestroySurface", e_DestroySurface},
        {"eglMakeCurrent", e_MakeCurrent}, {"eglGetCurrentContext", e_GetCurrentContext},
        {"eglGetCurrentSurface", e_GetCurrentSurface}, {"eglQuerySurface", e_QuerySurface},
        {"eglSurfaceAttrib", e_SurfaceAttrib}, {"eglSwapInterval", e_SwapInterval}, {"eglSwapBuffers", e_SwapBuffers},
        {"eglGetProcAddress", e_GetProcAddress},
        {"eglPresentationTimeANDROID", e_PresentationTime}, {"eglCreateSyncKHR", e_CreateSync}, {"eglDestroySyncKHR", e_DestroySync},
        {"eglClientWaitSyncKHR", e_ClientWaitSync}, {"eglGetSyncAttribKHR", e_GetSyncAttrib},
        {"eglSwapBuffersWithDamageKHR", e_SwapDamage}, {"eglSetDamageRegionKHR", e_SetDamage}, {"eglWaitClient", e_WaitClient},
        {"eglWaitGL", e_WaitGL}, {"eglWaitNative", e_WaitNative}, {"eglCreateImageKHR", e_CreateImage},
        {"eglDestroyImageKHR", e_DestroyImage}, {"eglDupNativeFenceFDANDROID", e_DupFence},
        {"ANativeWindow_fromSurface", w_fromSurface}, {"ANativeWindow_acquire", w_acquire}, {"ANativeWindow_release", w_release},
        {"ANativeWindow_getWidth", w_getWidth}, {"ANativeWindow_getHeight", w_getHeight}, {"ANativeWindow_getFormat", w_getFormat},
        {"ANativeWindow_setBuffersGeometry", w_setBuffersGeometry}, {"ANativeWindow_setFrameRate", w_setFrameRate},
        {"AChoreographer_getInstance", ch_getInstance}, {"AChoreographer_postFrameCallback", ch_postFrame},
        {"AChoreographer_postFrameCallbackDelayed", ch_postFrameDelayed}, {"AChoreographer_postFrameCallback64", ch_postFrame64},
        {"AChoreographer_postFrameCallbackDelayed64", ch_postFrameDelayed64},
        {"AChoreographer_registerRefreshRateCallback", ch_refreshCb}, {"AChoreographer_unregisterRefreshRateCallback", ch_refreshCb},
        {"ALooper_prepare", l_prepare}, {"ALooper_forThread", l_forThread}, {"ALooper_acquire", l_acquire},
        {"ALooper_release", l_release}, {"ALooper_wake", l_wake}, {"ALooper_pollAll", l_pollAll}, {"ALooper_pollOnce", l_pollOnce},
        {"ASensorManager_getInstance", s_getInstance}, {"ASensorManager_getInstanceForPackage", s_getInstanceForPackage},
        {"ASensorManager_getSensorList", s_getSensorList}, {"ASensorManager_getDefaultSensor", s_getDefaultSensor},
        {"ASensor_getName", s_getName}, {"ASensor_getVendor", s_getVendor}, {"ASensor_getType", s_getType},
        {"ASensor_getResolution", s_getResolution}, {"ASensor_getMinDelay", s_getMinDelay},
        {"ASensorManager_createEventQueue", s_createEventQueue}, {"ASensorManager_destroyEventQueue", s_destroyEventQueue},
        {"ASensorEventQueue_enableSensor", s_enable}, {"ASensorEventQueue_disableSensor", s_disable},
        {"ASensorEventQueue_setEventRate", s_setRate}, {"ASensorEventQueue_hasEvents", s_hasEvents},
        {"ASensorEventQueue_getEvents", s_getEvents},
    };
    for (size_t i = 0; i < sizeof t / sizeof *t; i++) a32_bind(t[i].n, t[i].h);
}
