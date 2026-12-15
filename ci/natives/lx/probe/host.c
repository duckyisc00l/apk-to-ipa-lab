// Runs the translated probe on macOS (Apple silicon) or in the iOS simulator: starts the translated libraries
// (their constructors), then calls the probe's exported functions through the shim's symbol lookup.
#include <stdio.h>
#include <string.h>
#include <pthread.h>
#include <signal.h>
#include <execinfo.h>
#include <unistd.h>
#include <stdlib.h>
extern char lx0_t[] __asm__("lx0_t"), lx0_d[] __asm__("lx0_d");
static void on_abort(int sig) {   // where did it stop? print the stack, with translated frames as ELF offsets
  void *f[64]; int n = backtrace(f, 64);
  fprintf(stderr, "signal %d; translated code at %p, data at %p\n", sig, (void *)lx0_t, (void *)lx0_d);
  for (int i = 0; i < n; i++) {
    char *a = f[i];
    if (a >= lx0_t && a < lx0_d) fprintf(stderr, "  #%d libprobe.so+0x%lx\n", i, (long)(a - lx0_t));
    else { char **s = backtrace_symbols(&f[i], 1); fprintf(stderr, "  #%d %s\n", i, s ? s[0] : "?"); }
  }
  _exit(128 + sig);
}
void lx_start(void);
void *lx_sym(const char *lib, const char *name);
static void *tp_check(void *a) { (void)a; return NULL; }

// ---- a fake Java runtime: just enough of a JNIEnv and JavaVM to check how translated code calls them
#include <stdint.h>
#include <stdarg.h>
typedef union { uint8_t z; int8_t b; uint16_t c; int16_t s; int32_t i; int64_t j; float f; double d; void *l; } jvalue;
static void *envtab[235], *vmtab[8];
static void **fenv = envtab, **fvm = vmtab;
static void *registered; static int static_ok;
static int GetVersion(void *e) { return e == &fenv ? 0x10006 : -1; }
static void *FindClass(void *e, const char *n) { (void)e; return (void *)n; }
static void *GetMethodID(void *e, void *c, const char *n, const char *s) { (void)e; (void)c; (void)s; return (void *)n; }
static int CallIntMethodA(void *e, void *o, void *m, const jvalue *a) {
  (void)o; return e == &fenv && !strcmp(m, "mix") && a[0].i == 7 && a[1].f == 1.5f && a[2].j == (1LL << 40) && a[3].d == 2.25
    && !strcmp(a[4].l, "s") && a[5].z == 1 && a[6].b == -3 ? 77 : -1; }
static double CallDoubleMethodA(void *e, void *o, void *m, const jvalue *a) { (void)e; (void)o; (void)m; return a[0].d / 2; }
static void CallStaticVoidMethodA(void *e, void *c, void *m, const jvalue *a) { (void)e; (void)c; (void)m; static_ok = !strcmp(a[0].l, "hi") && a[1].i == 9; }
static void *NewObjectA(void *e, void *c, void *m, const jvalue *a) { (void)e; (void)c; (void)m; return (void *)(intptr_t)a[0].j; }
struct native { const char *name, *sig; void *fn; };
static int RegisterNatives(void *e, void *c, const struct native *m, int n) { (void)e; (void)c; registered = n == 1 ? m[0].fn : NULL; return 0; }
static int GetJavaVM(void *e, void **vm) { (void)e; *vm = &fvm; return 0; }
static int VMGetEnv(void *vm, void **e, int v) { (void)vm; (void)v; *e = &fenv; return 0; }
int32_t lx_jni_onload(const char *lib, void *real_vm);
int Java_lab_Probe_run(void *env, void *thiz, char *o, int n);
int main(void) {
  signal(SIGABRT, on_abort); signal(SIGSEGV, on_abort); signal(SIGBUS, on_abort); signal(SIGILL, on_abort); signal(SIGTRAP, on_abort);
  lx_start();
  int (*run)(char *, int) = lx_sym("libprobe.so", "lx_probe_run");
  int (*cxx)(char *, int) = lx_sym("libprobe.so", "lx_probe_cxx");
  int (*stb)(char *, int) = lx_sym("libprobe.so", "lx_probe_stb");
  if (!run) { printf("FAIL lx_probe_run not exported\n"); return 2; }
  static char out[16384];
  int r = run(out, sizeof out); fputs(out, stdout);
  int p = r / 1000, t = r % 1000;
  if (cxx) { fflush(stdout); r = cxx(out, sizeof out); fputs(out, stdout); p += r / 1000; t += r % 1000; }
  if (stb) { fflush(stdout); r = stb(out, sizeof out); fputs(out, stdout); p += r / 1000; t += r % 1000; }
  else { printf("FAIL lx_probe_stb not exported\n"); t++; }
  pthread_t th; pthread_create(&th, NULL, tp_check, NULL); pthread_join(th, NULL);
  envtab[4] = GetVersion; envtab[6] = FindClass; envtab[33] = GetMethodID; envtab[113] = GetMethodID; envtab[51] = CallIntMethodA;
  envtab[60] = CallDoubleMethodA; envtab[143] = CallStaticVoidMethodA; envtab[30] = NewObjectA; envtab[215] = RegisterNatives;
  envtab[219] = GetJavaVM; vmtab[6] = VMGetEnv;
  int v = lx_jni_onload("libprobe.so", &fvm);
  printf("%s JNI_OnLoad through the wrapped VM\n", v == 0x10006 ? "PASS" : "FAIL"); p += v == 0x10006; t++;
  int (*add)(void *, void *, int, int) = registered;
  int sum = add ? add(&fenv, NULL, 2, 3) : 0;
  printf("%s registered native called by the runtime (thunk swaps the env)\n", sum == 1005 ? "PASS" : "FAIL"); p += sum == 1005; t++;
  r = Java_lab_Probe_run(&fenv, (void *)"thiz", out, sizeof out); fputs(out, stdout); p += r / 1000; t += r % 1000;
  printf("%s CallStaticVoidMethod arguments\n", static_ok ? "PASS" : "FAIL"); p += static_ok; t++;
  printf("TOTAL %d of %d\n", p, t);
  return p == t ? 0 : 1;
}
