/* The bench's Java side (lab.droid.headless.NativeBench) meets the native side here. */
#define _GNU_SOURCE
#include <jni.h>
#include <pthread.h>
#include <semaphore.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include "../lx/shim/lx_shim.h"
struct lx_exp { const char *name; void *addr; };
struct lx_lib { const char *name; long ninits; void (**inits)(int, char **, char **); long nexps; struct lx_exp *exps; char *text; char *data; };
extern struct { long n; struct lx_lib *lib[]; } libs __asm__("___lx_libs");
int bench_load(const char **files, int n); extern int bench_main_tid;
struct lx_window *bench_window(struct lx_window *w, int lw, int lh); long bench_window_read(struct lx_window *w, int *size, uint32_t *out, int cap);
static JavaVM *vm; static jclass me; static jmethodID post;
#define J(ret, name, ...) JNIEXPORT ret JNICALL Java_lab_droid_headless_NativeBench_##name(JNIEnv *e, jclass c, ##__VA_ARGS__)

J(jint, load0, jobjectArray files) {
  (*e)->GetJavaVM(e, &vm); me = (*e)->NewGlobalRef(e, c); post = (*e)->GetStaticMethodID(e, c, "post", "(JJ)V"); bench_main_tid = gettid();
  long (*off)(void) = (long (*)(void))lx_sym("libbenchtls", "x"); (void)off;
  int n = (*e)->GetArrayLength(e, files); const char **f = calloc((size_t)n + 1, sizeof *f);
  for (int i = 0; i < n; i++) { jstring s = (*e)->GetObjectArrayElement(e, files, i); f[i] = (*e)->GetStringUTFChars(e, s, NULL); }
  return bench_load(f, n); }
J(jobjectArray, javaExports0) {   // every Java_... function the app's libraries have
  long n = 0; for (long i = 0; i < libs.n; i++) for (long j = 0; j < libs.lib[i]->nexps; j++) n += !strncmp(libs.lib[i]->exps[j].name, "Java_", 5);
  jobjectArray a = (*e)->NewObjectArray(e, (jsize)n, (*e)->FindClass(e, "java/lang/String"), NULL); long k = 0;
  for (long i = 0; i < libs.n; i++) for (long j = 0; j < libs.lib[i]->nexps; j++) if (!strncmp(libs.lib[i]->exps[j].name, "Java_", 5)) { jstring s = (*e)->NewStringUTF(e, libs.lib[i]->exps[j].name); (*e)->SetObjectArrayElement(e, a, (jsize)k++, s); (*e)->DeleteLocalRef(e, s); }
  return a; }
J(jboolean, bind0, jclass target, jstring name, jstring sig, jstring sym) {   // through the shim's RegisterNatives, so the function gets the shim's JNI table as on iPhone
  const char *n = (*e)->GetStringUTFChars(e, name, NULL), *s = (*e)->GetStringUTFChars(e, sig, NULL), *y = (*e)->GetStringUTFChars(e, sym, NULL);
  void *f = lx_sym(NULL, y); jboolean ok = 0;
  if (f) { struct { const char *n, *s; void *f; } m = { strdup(n), strdup(s), f }; void **w = lxj_wrap_env(e); void **t = *(void ***)w; ok = ((int32_t (*)(void *, void *, const void *, int32_t))t[215])(w, target, &m, 1) == 0; if ((*e)->ExceptionCheck(e)) { (*e)->ExceptionDescribe(e); (*e)->ExceptionClear(e); ok = 0; } }
  (*e)->ReleaseStringUTFChars(e, name, n); (*e)->ReleaseStringUTFChars(e, sig, s); (*e)->ReleaseStringUTFChars(e, sym, y); return ok; }
J(jlong, window0, jlong w, jint lw, jint lh) { return (jlong)(intptr_t)bench_window((struct lx_window *)(intptr_t)w, lw, lh); }
J(jlong, read0, jlong w, jintArray size, jintArray out) { int z[2]; jint *p = out ? (*e)->GetIntArrayElements(e, out, NULL) : NULL; long f = bench_window_read((struct lx_window *)(intptr_t)w, z, (uint32_t *)p, out ? (*e)->GetArrayLength(e, out) : 0);
  if (p) (*e)->ReleaseIntArrayElements(e, out, p, 0); (*e)->SetIntArrayRegion(e, size, 0, 2, z); return f; }

// work for the app's main thread (its ALooper's callbacks), posted to the bench's Java loop
struct job { void (*f)(void *); void *ctx; sem_t done; };
void bench_post_main(void (*f)(void *), void *ctx, int wait) {
  (void)wait; JNIEnv *e = NULL; if (!vm) return; if ((*vm)->GetEnv(vm, (void **)&e, JNI_VERSION_1_6) != JNI_OK) (*vm)->AttachCurrentThreadAsDaemon(vm, (void **)&e, NULL); if (!e) return;
  struct job *j = calloc(1, sizeof *j); j->f = f; j->ctx = ctx; sem_init(&j->done, 0, 0);
  (*e)->CallStaticVoidMethod(e, me, post, (jlong)(intptr_t)j, (jlong)0); if ((*e)->ExceptionCheck(e)) { (*e)->ExceptionClear(e); return; }
  sem_wait(&j->done); sem_destroy(&j->done); free(j); }
J(void, run0, jlong p) { struct job *j = (struct job *)(intptr_t)p; j->f(j->ctx); sem_post(&j->done); }
uint64_t lxs_missing_c(const char *n) { fprintf(stderr, "lx: call to missing Android function %s\n", n); return 0; }
JNIEXPORT void JNICALL Java_lab_natives_Lx_fbo0(JNIEnv *e, jclass c, jint fbo) { (void)e; (void)c; (void)fbo; }   // framebuffer 0 is a real one here
JNIEXPORT jlong JNICALL Java_lab_natives_Lx_frames0(JNIEnv *e, jclass c) { (void)e; (void)c; return 0; }
extern char bench_dead[];
J(jstring, dead0) { return bench_dead[0] ? (*e)->NewStringUTF(e, bench_dead) : NULL; }
void bench_threads(const char *why);
J(void, threads0, jstring why) { const char *w = (*e)->GetStringUTFChars(e, why, NULL); bench_threads(w); (*e)->ReleaseStringUTFChars(e, why, w); }
void *bench_ctx(int version, void *share); void *bench_surf(struct lx_window *w, int W, int H); int bench_cur(void *s, void *c); void bench_swap(void *s); void bench_free(void *s, void *c);
J(jlong, ctx0, jint version, jlong share) { return (jlong)(intptr_t)bench_ctx(version, (void *)(intptr_t)share); }
J(jlong, surf0, jlong window, jint w, jint h) { return (jlong)(intptr_t)bench_surf((struct lx_window *)(intptr_t)window, w, h); }
J(jboolean, cur0, jlong sf, jlong cx) { return bench_cur((void *)(intptr_t)sf, (void *)(intptr_t)cx) != 0; }
J(void, swap0, jlong s) { bench_swap((void *)(intptr_t)s); }
J(void, free0, jlong sf, jlong cx) { bench_free((void *)(intptr_t)sf, (void *)(intptr_t)cx); }
