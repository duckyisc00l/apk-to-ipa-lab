#include <stdint.h>
// lx shim, part 4: the dynamic linker. Translated libraries are already linked into the app, so dlopen finds one
// by name in ___lx_libs, dlsym looks in its export table (then the shim's own names), and dl_iterate_phdr reports the
// original ELF program headers (still at the start of each library's code image) so an unwinder can find .eh_frame.
#include "lx_shim.h"
#include <stdatomic.h>
#include <string.h>
#include <stdlib.h>
#include <dlfcn.h>
#include <stdio.h>

struct lx_exp { const char *name; void *addr; };
struct lx_lib { const char *name; long ninits; void (**inits)(int, char **, char **); long nexps; struct lx_exp *exps; char *text; char *data; };
extern struct { long n; struct lx_lib *lib[]; } __lx_libs __asm__("___lx_libs");
struct lx_name { const char *name; void *addr; };
extern const struct lx_name lx_names[];
extern const long lx_nnames;
static _Thread_local const char *dl_err;
static atomic_int started;

void lx_start(void) {   // runs every translated library's constructors, dependencies first
  if (atomic_exchange(&started, 1)) return;
  static char *argv[] = { "app", NULL }, *envp[] = { NULL };
  for (long i = 0; i < __lx_libs.n; i++) {
    struct lx_lib *L = __lx_libs.lib[i];
    for (long j = 0; j < L->ninits; j++) L->inits[j](1, argv, envp);
  }
}
static int cmp_name(const void *a, const void *b) { return strcmp(((const struct lx_name *)a)->name, ((const struct lx_name *)b)->name); }
void *lx_shim_sym(const char *n) {
  struct lx_name k = { n, 0 };
  const struct lx_name *r = bsearch(&k, lx_names, lx_nnames, sizeof k, cmp_name);
  return r ? r->addr : NULL;
}
static void *lib_sym(struct lx_lib *L, const char *n) {
  for (long i = 0; i < L->nexps; i++) if (!strcmp(L->exps[i].name, n)) return L->exps[i].addr;
  return NULL;
}
void *lx_sym(const char *lib, const char *n) {   // for the app side (RoboVM): find JNI_OnLoad / Java_* in one library
  for (long i = 0; i < __lx_libs.n; i++) {
    const char *b = strrchr(__lx_libs.lib[i]->name, '/'); b = b ? b + 1 : __lx_libs.lib[i]->name;
    if (!lib || !strcmp(b, lib)) { void *p = lib_sym(__lx_libs.lib[i], n); if (p || lib) return p; }
  }
  return NULL;
}
int lx_has_lib(const char *name) {   // is this one of the app's own libraries? (its file name, "libUnreal.so")
  for (long i = 0; i < __lx_libs.n; i++) { const char *b = strrchr(__lx_libs.lib[i]->name, '/'); if (!strcmp(b ? b + 1 : __lx_libs.lib[i]->name, name)) return 1; } return 0; }
// LX_TRACE_DL=1 (a steps file's "# env:" line): every dlopen and the first 400 dlsym calls with what they answered
static int dl_trace(void) { static int t = -1; if (t < 0) t = getenv("LX_TRACE_DL") != NULL; return t; }
static void *dlopen_(const char *name);
static char vk_handle;   // what dlopen("libvulkan.so") hands back
LXS(void *, dlopen, const char *name, int flags) {
  void *h = dlopen_(name);
  if (dl_trace()) fprintf(stderr, "lx: dlopen(%s, 0x%x) -> %p\n", name ? name : "NULL", flags, h);
  return h;
}
static void *dlopen_(const char *name) {
  lx_start();
  if (!name) return (void *)&__lx_libs;
  const char *b = strrchr(name, '/'); b = b ? b + 1 : name;
  for (long i = 0; i < __lx_libs.n; i++) {
    const char *c = strrchr(__lx_libs.lib[i]->name, '/'); c = c ? c + 1 : __lx_libs.lib[i]->name;
    if (!strcmp(b, c)) return __lx_libs.lib[i];
  }
  // a bare name, as Java's loadLibrary takes it (Unity's Mono loader asks for "monobdwgc-2.0")
  for (int form = 0; form < 2 && !strchr(b, '/'); form++) {
    char t[300]; snprintf(t, sizeof t, form ? "%s.so" : "lib%s.so", b);
    for (long i = 0; i < __lx_libs.n; i++) {
      const char *c = strrchr(__lx_libs.lib[i]->name, '/'); c = c ? c + 1 : __lx_libs.lib[i]->name;
      if (!strcmp(t, c)) return __lx_libs.lib[i];
    }
  }
  static const char *sys[] = { "libc.so", "libm.so", "libdl.so", "liblog.so", "libandroid.so", "libGLESv2.so", "libGLESv3.so",
                               "libEGL.so", "libOpenSLES.so", "libaaudio.so", "libvulkan.so", "libz.so", "libjnigraphics.so", "libstdc++.so",
                               "libnativewindow.so", "libmediandk.so", "libcamera2ndk.so", "libsync.so", "libGLESv1_CM.so" };
  // libvulkan.so gets a handle of its own: dlsym on it gives the Vulkan bridge, not a same-named function inside one of
  // the app's libraries (Unreal 5 found a copy in another of its libraries first and reported no Vulkan driver, Dec 22)
  if (!strcmp(b, "libvulkan.so") || !strcmp(b, "libvulkan.so.1")) { lx_log(4, "lx", "Vulkan: the app opened libvulkan.so"); return (void *)&vk_handle; }
  for (size_t i = 0; i < sizeof sys / sizeof *sys; i++) if (!strcmp(b, sys[i])) return (void *)&__lx_libs;
  static int said; if (said++ < 12) fprintf(stderr, "lx: dlopen %s: not a translated library\n", name);
  dl_err = "library not translated into this app"; return NULL;
}
LXS(void *, android_dlopen_ext, const char *name, int flags, const void *info) { (void)info; return lxs_dlopen(name, flags); }
LXS(void *, dlsym, void *h, const char *n) {
  void *p = NULL;
  if (h == (void *)&vk_handle) {
    void *lx_vk_sym(const char *);
    p = lx_shim_sym(n); if (!p) p = lx_vk_sym(n);
    static int said; if (dl_trace() || said++ < 40) fprintf(stderr, "lx: dlsym(libvulkan.so, %s) -> %s\n", n ? n : "?", p ? "found" : "NOT FOUND");
    if (!p) dl_err = "symbol not found";
    return p;
  }
  if (h && h != (void *)&__lx_libs && h != (void *)-1L) p = lib_sym(h, n);
  else { for (long i = 0; i < __lx_libs.n && !p; i++) p = lib_sym(__lx_libs.lib[i], n); }
  if (!p) p = lx_shim_sym(n);
#ifdef __linux__   // ci/natives/bench: the rest of Android's libc and GL is Linux's own
  if (!p && n) { void *lx_sys_sym(const char *); p = lx_sys_sym(n); }
#endif
  if (!p && n && n[0] == 'v' && n[1] == 'k') { void *lx_vk_sym(const char *); p = lx_vk_sym(n); }
  if (dl_trace()) { static int k; if (k++ < 400) fprintf(stderr, "lx: dlsym(%p, %s) -> %p\n", h, n ? n : "?", p); }
  if (!p) { dl_err = "symbol not found"; static int said; if (said++ < 24) fprintf(stderr, "lx: dlsym %s: not found\n", n ? n : "?"); }
  return p;
}
LXS(void *, dlvsym, void *h, const char *n, const char *v) { (void)v; return lxs_dlsym(h, n); }
LXS(int, dlclose, void *h) { (void)h; return 0; }
LXS(char *, dlerror, void) { const char *e = dl_err; dl_err = NULL; return (char *)e; }
struct lx_dl_info { const char *fname; void *fbase; const char *sname; void *saddr; };
// a library's full path, as Android gives it in dladdr and dl_iterate_phdr: engines take its folder, or open the file
// (Unreal 5 opened a bare "libUnreal.so" six times)
static const char *full_name(long i) {
  static char *full[512]; const char *lx_libdir(void); struct lx_lib *L = __lx_libs.lib[i];
  if (i >= 512) return L->name;
  if (!full[i]) { const char *b = strrchr(L->name, '/'); b = b ? b + 1 : L->name; char t[1024];
    snprintf(t, sizeof t, "%s/%s", lx_libdir(), b); full[i] = strdup(t); }
  return full[i];
}
LXS(int, dladdr, const void *a, struct lx_dl_info *o) {
  for (long i = 0; i < __lx_libs.n; i++) {
    struct lx_lib *L = __lx_libs.lib[i];
    if ((char *)a >= L->text && (char *)a < L->data) {
      o->fname = full_name(i); o->fbase = L->text; o->sname = NULL; o->saddr = NULL;
      for (long j = 0; j < L->nexps; j++) if (L->exps[j].addr <= a && (!o->saddr || L->exps[j].addr > o->saddr)) { o->saddr = L->exps[j].addr; o->sname = L->exps[j].name; }
      return 1;
    }
  }
  Dl_info d; if (!dladdr(a, &d)) return 0;
  o->fname = d.dli_fname; o->fbase = d.dli_fbase; o->sname = d.dli_sname; o->saddr = d.dli_saddr; return 1;
}
struct lx_phdr_info { void *addr; const char *name; const void *phdr; uint16_t phnum; uint64_t adds, subs; size_t tls_modid; void *tls_data; };
LXS(int, dl_iterate_phdr, int (*cb)(struct lx_phdr_info *, size_t, void *), void *arg) {
  static int trace = -1; if (trace < 0) trace = getenv("LX_TRACE") != NULL;
  for (long i = 0; i < __lx_libs.n; i++) {
    if (trace) fprintf(stderr, "lx: dl_iterate_phdr -> %s at %p, %u headers\n", __lx_libs.lib[i]->name, (void *)__lx_libs.lib[i]->text, *(uint16_t *)(__lx_libs.lib[i]->text + 56));
    struct lx_lib *L = __lx_libs.lib[i];
    struct lx_phdr_info in = { L->text, full_name(i), L->text + *(uint64_t *)(L->text + 32), *(uint16_t *)(L->text + 56), 1, 0, 0, 0 };
    int r = cb(&in, sizeof in, arg); if (r) return r;
  }
  return 0;
}
// MobiVM side: lab.natives.Lx.start0() runs every library's constructors, then each JNI_OnLoad (dependencies first)
// with the app's real JavaVM behind the wrapper, and says how many there were.
void *lxj_wrap_vm(void *real);
void lx_fault_install(void);
// stands in when the app has no 32-bit libraries; ci/natives/a32's a32lx.c has the real one (a strong definition wins)
// On the Linux bench the 32-bit libraries come in their own library (liba32bench.so, loaded after this one), which
// hands its start function over through lx_set_a32_start.
static int32_t (*a32_start_hook)(void *, void *);
void lx_set_a32_start(int32_t (*f)(void *, void *)) { a32_start_hook = f; }
__attribute__((weak)) int32_t a32_lx_start(void *vm, void *env) { return a32_start_hook ? a32_start_hook(vm, env) : 0; }
int32_t Java_lab_natives_Lx_start0(void *env, void *cls) {
  (void)cls; void *vm = 0;
  lx_fault_install();   // after MobiVM's own handlers, which it passes faults on to
  ((int32_t (*)(void *, void **))((*(void ***)env)[219]))(env, &vm);   // GetJavaVM
  lx_start();
  int32_t n = 0;
  for (long i = 0; i < __lx_libs.n; i++) {
    int32_t (*f)(void *, void *) = (int32_t (*)(void *, void *))lib_sym(__lx_libs.lib[i], "JNI_OnLoad");
    if (!f) continue;
    int32_t v = f(lxj_wrap_vm(vm), NULL); n++;
    fprintf(stderr, "lx: JNI_OnLoad %s -> 0x%x\n", __lx_libs.lib[i]->name, v);
    // a JNI_OnLoad that failed (androidx.graphics.path looks for android.graphics.Path.mNativePath, a Skia pointer
    // this runtime doesn't have; CPU Info, Dec 16) can leave its exception pending: on Android only that library's
    // loadLibrary would fail, so say which and clear it rather than end the whole app at launch
    void **fn = *(void ***)env;
    if (((uint8_t (*)(void *))fn[228])(env)) {   // ExceptionCheck
      fprintf(stderr, "lx: JNI_OnLoad %s left an exception (cleared; that library's Java side may fail when used):\n", __lx_libs.lib[i]->name);
      ((void (*)(void *))fn[16])(env);   // ExceptionDescribe (also clears it)
      ((void (*)(void *))fn[17])(env);   // ExceptionClear
    }
  }
  fprintf(stderr, "lx: %ld translated libraries started\n", __lx_libs.n);
  // the app's 32-bit libraries (armeabi-v7a), recompiled by ci/natives/a32, when the app has them (a32lx.c)
  n += a32_lx_start(vm, env);
  // where each library's code sits, so an address in a thread sample or crash report reads as library + offset
  for (long i = 0; i < __lx_libs.n; i++)
    fprintf(stderr, "lx: %s code at %p, data at %p\n", __lx_libs.lib[i]->name, (void *)__lx_libs.lib[i]->text, (void *)__lx_libs.lib[i]->data);
  return n;
}

// /proc/self/maps as Android would show it for the translated libraries: engines find their own folder (and so their
// other libraries) by looking up their code's address there (Unity 6: "Failed to load Il2CPP" without it, Dec 22)
void lx_write_maps(FILE *f, const char *libdir) {
  for (long i = 0; i < __lx_libs.n; i++) {
    struct lx_lib *L = __lx_libs.lib[i]; uintptr_t lo = (uintptr_t)L->text, hi = (uintptr_t)L->data;
    for (long j = 0; j < __lx_libs.n; j++) { uintptr_t t = (uintptr_t)__lx_libs.lib[j]->text; if (t > lo && t < hi) hi = t; }
    const char *b = strrchr(L->name, '/'); b = b ? b + 1 : L->name;
    fprintf(f, "%012lx-%012lx r-xp 00000000 fd:00 %ld %s/%s\n", (unsigned long)lo, (unsigned long)hi, 1000 + i, libdir, b);
    fprintf(f, "%012lx-%012lx rw-p 00000000 fd:00 %ld %s/%s\n", (unsigned long)L->data, (unsigned long)L->data + 4096, 1000 + i, libdir, b);
  }
}
