// lx shim, part 5: JNI between the iOS Java runtime (RoboVM) and translated Android libraries.
// Translated code gets a wrapper JNIEnv {table, real env}: most table entries are two-instruction trampolines
// (lx_jni.s) that swap in the real env; the variadic and va_list calls (Call*Method, NewObject...) are rebuilt here as
// their jvalue-array ("A") versions, because Android and iOS pass variable arguments differently. The argument types
// come from the method signature, remembered when the library asked for the method ID.
#include "lx_shim.h"
#include <pthread.h>
#include <stdio.h>
#include <stdatomic.h>
#include <stdlib.h>
#include <string.h>

typedef void *JNIEnvR;   // the runtime's real JNIEnv* (pointer to its function table pointer)
typedef union { uint8_t z; int8_t b; uint16_t c; int16_t s; int32_t i; int64_t j; float f; double d; void *l; } jvalue;
struct wenv { void **table; JNIEnvR real; };
struct wvm { void **table; void *real; };
#define NJNI 235
extern void *lxj_tramp[NJNI];                  // lx_jni.s: entry i swaps the env and jumps to real table entry i
static void *wtable[NJNI];
static void *vmtable[8];
static struct wvm the_vm;
static _Thread_local struct wenv tenv;
static pthread_once_t once = PTHREAD_ONCE_INIT;
static void **realtab(JNIEnvR e) { return *(void ***)e; }

// ---- method ID -> argument signature (hash table, never shrinks: IDs live as long as their class)
struct sig { const void *mid; char *s; struct sig *next; };
static struct sig *sigs[4096];
static pthread_mutex_t siglock = PTHREAD_MUTEX_INITIALIZER;
static void remember(const void *mid, const char *s) {
  if (!mid || !s) return;
  size_t h = ((uintptr_t)mid >> 4) & 4095;
  pthread_mutex_lock(&siglock);
  for (struct sig *p = sigs[h]; p; p = p->next) if (p->mid == mid) { pthread_mutex_unlock(&siglock); return; }
  struct sig *n = malloc(sizeof *n); n->mid = mid; n->s = strdup(s); n->next = sigs[h]; sigs[h] = n;
  pthread_mutex_unlock(&siglock);
}
static const char *lookup(const void *mid) {
  size_t h = ((uintptr_t)mid >> 4) & 4095;
  for (struct sig *p = sigs[h]; p; p = p->next) if (p->mid == mid) return p->s;
  return NULL;
}
// build jvalue[] from an Android va_list, following the signature's parameter list
static int args_from_va(const char *s, struct lx_va *ap, jvalue *out, int max) {
  int n = 0;
  if (!s || *s != '(') return -1;
  for (s++; *s && *s != ')' && n < max; s++) {
    switch (*s) {
      case 'Z': case 'B': case 'C': case 'S': case 'I': out[n++].j = (int64_t)(int32_t)lx_va_gp(ap); break;
      case 'J': out[n++].j = (int64_t)lx_va_gp(ap); break;
      case 'F': { float f = (float)lx_va_fp(ap); out[n].j = 0; out[n++].f = f; break; }
      case 'D': out[n++].d = lx_va_fp(ap); break;
      case 'L': out[n++].l = (void *)lx_va_gp(ap); while (*s && *s != ';') s++; break;
      case '[': while (*s == '[') s++; if (*s == 'L') while (*s && *s != ';') s++; out[n++].l = (void *)lx_va_gp(ap); break;
      default: return -1;
    }
  }
  return n;
}
// a call with no method (the lookup failed and the library didn't check: Swappy without its display helper class,
// Beltz, Dec 22) returns zero instead of crashing inside the Java runtime
#define null_mid(z) (lx_log(5, "lx-jni", "JNI call with a null method ID (a failed lookup): skipped, returns 0"), (z))
static void missing_sig(const void *mid) {
  char b[96]; snprintf(b, sizeof b, "JNI call with a method ID %p this library did not look up itself; arguments dropped", mid);
  lx_log(5, "lx-jni", b);
}

// ---- wrappers for the variadic calls. One C function per (kind, return type).
#define REAL(w) (((struct wenv *)(w))->real)
#define A_FN(idx) (realtab(REAL(env))[idx])
// ClassLoader.findLibrary: Unity asks it of getClass().getClassLoader() (Unity 2021 and 6, "Failed to load Il2CPP").
// Here that loader is the iOS runtime's, whose findLibrary answers null, so a null answer is replaced with the path
// Android would give: the app's nativeLibraryDir, where each library's ELF head is.
static void *findlib_mid;
const char *lx_libdir(void);
static void *post_object(void *env, void *mid, const jvalue *a, void *r) {
  if (r || !mid || mid != findlib_mid || !a || !a[0].l) return r;
  const char *n = ((const char *(*)(JNIEnvR, void *, uint8_t *))A_FN(169))(REAL(env), a[0].l, NULL);
  if (!n) return r;
  char p[1024]; snprintf(p, sizeof p, "%s/lib%s.so", lx_libdir(), n);
  ((void (*)(JNIEnvR, void *, const char *))A_FN(170))(REAL(env), a[0].l, n);
  return ((void *(*)(JNIEnvR, const char *))A_FN(167))(REAL(env), p);
}
#define post_boolean(e, m, a, r) (r)
#define post_byte(e, m, a, r) (r)
#define post_char(e, m, a, r) (r)
#define post_short(e, m, a, r) (r)
#define post_int(e, m, a, r) (r)
#define post_long(e, m, a, r) (r)
#define post_float(e, m, a, r) (r)
#define post_double(e, m, a, r) (r)
#define post_void(e, m, a, r) (r)
#define DEFV(T, tname, base)                                                                                   \
  T lxj_call_##tname##_v(void *env, void *obj, void *mid, struct lx_va *ap) {                                 \
    if (!mid) return null_mid((T)0);                                                                        \
    jvalue a[64]; struct lx_va c = *ap; const char *s = lookup(mid); if (!s) missing_sig(mid);                \
    if (s) args_from_va(s, &c, a, 64);                                                                        \
    return post_##tname(env, mid, a, ((T (*)(JNIEnvR, void *, void *, const jvalue *))A_FN(base + 2))(REAL(env), obj, mid, a)); } \
  T lxv_call_##tname(uint64_t *r, struct lx_va *ap) { return lxj_call_##tname##_v((void *)r[0], (void *)r[1], (void *)r[2], ap); } \
  T lxj_nv_##tname##_v(void *env, void *obj, void *cls, void *mid, struct lx_va *ap) {                       \
    if (!mid) return null_mid((T)0);                                                                        \
    jvalue a[64]; struct lx_va c = *ap; const char *s = lookup(mid); if (!s) missing_sig(mid);                \
    if (s) args_from_va(s, &c, a, 64);                                                                        \
    return ((T (*)(JNIEnvR, void *, void *, void *, const jvalue *))A_FN(base + 32))(REAL(env), obj, cls, mid, a); } \
  T lxv_nv_##tname(uint64_t *r, struct lx_va *ap) { return lxj_nv_##tname##_v((void *)r[0], (void *)r[1], (void *)r[2], (void *)r[3], ap); } \
  T lxj_st_##tname##_v(void *env, void *cls, void *mid, struct lx_va *ap) {                                   \
    if (!mid) return null_mid((T)0);                                                                        \
    jvalue a[64]; struct lx_va c = *ap; const char *s = lookup(mid); if (!s) missing_sig(mid);                \
    if (s) args_from_va(s, &c, a, 64);                                                                        \
    return ((T (*)(JNIEnvR, void *, void *, const jvalue *))A_FN(base + 82))(REAL(env), cls, mid, a); }       \
  T lxv_st_##tname(uint64_t *r, struct lx_va *ap) { return lxj_st_##tname##_v((void *)r[0], (void *)r[1], (void *)r[2], ap); }
// base = index of Call<T>Method; CallNonvirtual<T>Method = base + 30, CallStatic<T>Method = base + 80
DEFV(void *, object, 34)
DEFV(uint8_t, boolean, 37)
DEFV(int8_t, byte, 40)
DEFV(uint16_t, char, 43)
DEFV(int16_t, short, 46)
DEFV(int32_t, int, 49)
DEFV(int64_t, long, 52)
DEFV(float, float, 55)
DEFV(double, double, 58)
DEFV(void, void, 61)
void *lxj_newobject_v(void *env, void *cls, void *mid, struct lx_va *ap) {
  jvalue a[64]; struct lx_va c = *ap; const char *s = lookup(mid); if (!s) missing_sig(mid);
  if (s) args_from_va(s, &c, a, 64);
  return ((void *(*)(JNIEnvR, void *, void *, const jvalue *))A_FN(30))(REAL(env), cls, mid, a);
}
void *lxv_newobject(uint64_t *r, struct lx_va *ap) { return lxj_newobject_v((void *)r[0], (void *)r[1], (void *)r[2], ap); }

// ---- calls that hand out IDs, envs or VMs, or take small integer arguments iOS expects widened
// lookups the runtime cannot answer: the first ones go to the log, since the library usually just gives up quietly
// (Unity: "Failed to load Il2CPP" when its library-path lookup through Java fails)
static void jmiss(const char *what, const char *n, const char *s) {
  static atomic_int k; if (atomic_fetch_add(&k, 1) < 40) fprintf(stderr, "lx-jni: %s %s%s%s: not found\n", what, n ? n : "?", s ? " " : "", s ? s : "");
}
// a Java exception the library notices (ExceptionCheck / ExceptionOccurred): logged with its message, first 20, then
// thrown again so the library sees exactly what it would have
static void jexc(void *env) {
  static atomic_int k; if (atomic_load(&k) >= 20) return;
  static _Thread_local int busy; if (busy) return; busy = 1;
  void *t = ((void *(*)(JNIEnvR))A_FN(15))(REAL(env));
  if (t) {
    ((void (*)(JNIEnvR))A_FN(17))(REAL(env));
    void *c = ((void *(*)(JNIEnvR, void *))A_FN(31))(REAL(env), t);
    void *m = c ? ((void *(*)(JNIEnvR, void *, const char *, const char *))A_FN(33))(REAL(env), c, "toString", "()Ljava/lang/String;") : NULL;
    void *str = m ? ((void *(*)(JNIEnvR, void *, void *, const jvalue *))A_FN(36))(REAL(env), t, m, NULL) : NULL;
    if (((uint8_t (*)(JNIEnvR))A_FN(228))(REAL(env))) ((void (*)(JNIEnvR))A_FN(17))(REAL(env));
    const char *u = str ? ((const char *(*)(JNIEnvR, void *, uint8_t *))A_FN(169))(REAL(env), str, NULL) : NULL;
    // each different message once (a library may check the same exception many times), 20 in all
    static char seen[20][96]; static int ns; static pthread_mutex_t sm = PTHREAD_MUTEX_INITIALIZER;
    pthread_mutex_lock(&sm);
    int dup = 0; for (int i = 0; i < ns; i++) if (!strncmp(seen[i], u ? u : "?", 95)) { dup = 1; break; }
    if (!dup && ns < 20) { strncpy(seen[ns], u ? u : "?", 95); seen[ns][95] = 0; ns++; atomic_fetch_add(&k, 1);
      fprintf(stderr, "lx-jni: Java exception seen by native code: %s\n", u ? u : "?"); }
    pthread_mutex_unlock(&sm);
    if (u) ((void (*)(JNIEnvR, void *, const char *))A_FN(170))(REAL(env), str, u);
    ((int32_t (*)(JNIEnvR, void *))A_FN(13))(REAL(env), t);
  }
  busy = 0;
}
static uint8_t w_ExceptionCheck(void *env) { uint8_t r = ((uint8_t (*)(JNIEnvR))A_FN(228))(REAL(env)); if (r) jexc(env); return r; }
static void *w_ExceptionOccurred(void *env) { void *t = ((void *(*)(JNIEnvR))A_FN(15))(REAL(env)); if (t) jexc(env); return t; }
// LX_TRACE_JNI=1 (a steps file's "# env:" line): the first 400 lookups, found or not, with the class a method is asked of
static int jtrace(void) { static int t = -1; if (t < 0) t = getenv("LX_TRACE_JNI") != NULL; return t; }
static void jlog(void *env, const char *what, void *cls, const char *n, const char *s, void *r) {
  static atomic_int k; if (!jtrace() || atomic_fetch_add(&k, 1) >= 400) return;
  char cn[160] = "";
  if (cls) {   // the class's name, through Class.getName (pending exceptions are left alone: none while looking up)
    void *cc = ((void *(*)(JNIEnvR, void *))A_FN(31))(REAL(env), cls);
    void *m = cc ? ((void *(*)(JNIEnvR, void *, const char *, const char *))A_FN(33))(REAL(env), cc, "getName", "()Ljava/lang/String;") : NULL;
    void *str = m ? ((void *(*)(JNIEnvR, void *, void *, const jvalue *))A_FN(36))(REAL(env), cls, m, NULL) : NULL;
    const char *u = str ? ((const char *(*)(JNIEnvR, void *, uint8_t *))A_FN(169))(REAL(env), str, NULL) : NULL;
    if (u) { snprintf(cn, sizeof cn, "%s.", u); ((void (*)(JNIEnvR, void *, const char *))A_FN(170))(REAL(env), str, u); }
  }
  fprintf(stderr, "lx-jni: %s %s%s %s -> %s\n", what, cn, n ? n : "?", s ? s : "", r ? "ok" : "NOT FOUND");
}
static void *w_FindClass(void *env, const char *n) {
  void *c = ((void *(*)(JNIEnvR, const char *))A_FN(6))(REAL(env), n); if (!c) jmiss("class", n, NULL); jlog(env, "FindClass", NULL, n, NULL, c); return c; }
static void *w_GetFieldID(void *env, void *cls, const char *n, const char *s) {
  void *f = ((void *(*)(JNIEnvR, void *, const char *, const char *))A_FN(94))(REAL(env), cls, n, s); if (!f) jmiss("field", n, s); return f; }
static void *w_GetStaticFieldID(void *env, void *cls, const char *n, const char *s) {
  void *f = ((void *(*)(JNIEnvR, void *, const char *, const char *))A_FN(144))(REAL(env), cls, n, s); if (!f) jmiss("static field", n, s); return f; }
static void *w_GetMethodID(void *env, void *cls, const char *n, const char *s) {
  void *m = ((void *(*)(JNIEnvR, void *, const char *, const char *))A_FN(33))(REAL(env), cls, n, s); if (!m) jmiss("method", n, s); else jlog(env, "GetMethodID", cls, n, s, m);
  if (m && n && s && !strcmp(n, "findLibrary") && !strcmp(s, "(Ljava/lang/String;)Ljava/lang/String;")) findlib_mid = m;
  remember(m, s); return m; }
static void *w_CallObjectMethodA(void *env, void *obj, void *mid, const jvalue *a) {
  return post_object(env, mid, a, ((void *(*)(JNIEnvR, void *, void *, const jvalue *))A_FN(36))(REAL(env), obj, mid, a)); }
// java.lang.System's load and loadLibrary, asked for by native code (Unity 2021 loads lib_burst_generated.so by its path):
// the runtime's lab.natives.Natives has both, and knows the app's libraries are in the app already
static void *natives_loader(void *env, void *cls, const char *n, const char *s) {
  if (!cls || !n || !s || strcmp(s, "(Ljava/lang/String;)V") || (strcmp(n, "load") && strcmp(n, "loadLibrary"))) return NULL;
  void *(*find)(JNIEnvR, const char *) = (void *(*)(JNIEnvR, const char *))A_FN(6); void (*clear)(JNIEnvR) = (void (*)(JNIEnvR))A_FN(17), (*unref)(JNIEnvR, void *) = (void (*)(JNIEnvR, void *))A_FN(23);
  void *sys = find(REAL(env), "java/lang/System"), *m = NULL; int same = sys && ((uint8_t (*)(JNIEnvR, void *, void *))A_FN(24))(REAL(env), sys, cls); if (sys) unref(REAL(env), sys);
  if (!same) return NULL;
  void *nat = find(REAL(env), "lab/natives/Natives"); if (nat) { m = ((void *(*)(JNIEnvR, void *, const char *, const char *))A_FN(113))(REAL(env), nat, n, s); unref(REAL(env), nat); }
  if (!m) clear(REAL(env));
  return m; }
static void *w_GetStaticMethodID(void *env, void *cls, const char *n, const char *s) {
  void *l = natives_loader(env, cls, n, s); if (l) { remember(l, s); return l; }
  void *m = ((void *(*)(JNIEnvR, void *, const char *, const char *))A_FN(113))(REAL(env), cls, n, s); if (!m) jmiss("static method", n, s); else jlog(env, "GetStaticMethodID", cls, n, s, m); remember(m, s); return m; }
static void *w_FromReflectedMethod(void *env, void *meth) {
  return ((void *(*)(JNIEnvR, void *))A_FN(7))(REAL(env), meth); }   // no signature known: calls through it log once
static int32_t w_GetJavaVM(void *env, void **vm) { (void)env; *vm = &the_vm; return 0; }
static void w_SetBooleanField(void *env, void *o, void *f, uint32_t v) { ((void (*)(JNIEnvR, void *, void *, uint8_t))A_FN(105))(REAL(env), o, f, (uint8_t)v); }
static void w_SetByteField(void *env, void *o, void *f, uint32_t v) { ((void (*)(JNIEnvR, void *, void *, int8_t))A_FN(106))(REAL(env), o, f, (int8_t)v); }
static void w_SetCharField(void *env, void *o, void *f, uint32_t v) { ((void (*)(JNIEnvR, void *, void *, uint16_t))A_FN(107))(REAL(env), o, f, (uint16_t)v); }
static void w_SetShortField(void *env, void *o, void *f, uint32_t v) { ((void (*)(JNIEnvR, void *, void *, int16_t))A_FN(108))(REAL(env), o, f, (int16_t)v); }
static void w_SetStaticBooleanField(void *env, void *o, void *f, uint32_t v) { ((void (*)(JNIEnvR, void *, void *, uint8_t))A_FN(155))(REAL(env), o, f, (uint8_t)v); }
static void w_SetStaticByteField(void *env, void *o, void *f, uint32_t v) { ((void (*)(JNIEnvR, void *, void *, int8_t))A_FN(156))(REAL(env), o, f, (int8_t)v); }
static void w_SetStaticCharField(void *env, void *o, void *f, uint32_t v) { ((void (*)(JNIEnvR, void *, void *, uint16_t))A_FN(157))(REAL(env), o, f, (uint16_t)v); }
static void w_SetStaticShortField(void *env, void *o, void *f, uint32_t v) { ((void (*)(JNIEnvR, void *, void *, int16_t))A_FN(158))(REAL(env), o, f, (int16_t)v); }

// RegisterNatives: each function the library registers is called by the runtime with the real env, so it is
// registered through a thunk (lx_jni.s pool) that swaps in the wrapper env first.
struct native { const char *name, *sig; void *fn; };
extern void *lxj_pool_target[];                // lx_jni.s: thunk i jumps to lxj_pool_target[i] with x0 = wrapper env
extern char lxj_pool[];                        // thunk i is at lxj_pool + 16 * i
#define POOL 8192
extern void *lxj_pool_plan[];                  // lx_jni.s: non-NULL = repack stack arguments (struct lxj_plan)
static atomic_int pool_next;
static pthread_mutex_t pool_lock = PTHREAD_MUTEX_INITIALIZER;

// Arguments past x7 / v7 go on the stack. Android gives each one an 8-byte slot; Apple packs them by size, and the
// runtime calls the function the Apple way. A plan lists the stack arguments so ___lxj_native_repack can move them.
struct lxj_plan { uint8_t ret; uint8_t n; uint16_t bytes; char t[]; };
static const char *sig_skip(const char *p) {     // past one type in a JNI signature
  while (*p == '[') p++;
  if (*p == 'L') { while (*p && *p != ';') p++; if (*p) p++; } else if (*p) p++;
  return p;
}
static struct lxj_plan *plan_for(const char *sig) {
#ifdef __linux__   // ci/natives/bench: caller and library use the same argument layout, nothing to repack
  (void)sig; return NULL;
#endif
  if (!sig || *sig != '(') return NULL;
  char t[256]; int n = 0, ngr = 2, nfp = 0, small = 0;   // x0 = env, x1 = this or class
  const char *p = sig + 1;
  while (*p && *p != ')') {
    char c = *p == '[' || *p == 'L' ? 'L' : *p;
    p = sig_skip(p);
    int fp = c == 'F' || c == 'D';
    if (fp ? nfp < 8 : ngr < 8) { if (fp) nfp++; else ngr++; continue; }
    if (n < (int)sizeof t) t[n++] = c;
    if (c != 'J' && c != 'D' && c != 'L') small = 1;
  }
  char r = *p == ')' ? p[1] : 'V';
  int wide = r == 'Z' || r == 'B' || r == 'C' || r == 'S';
  if (!small && !wide) return NULL;
  struct lxj_plan *pl = calloc(1, sizeof *pl + n);
  pl->ret = (uint8_t)r; pl->n = (uint8_t)n; pl->bytes = (uint16_t)((8 * n + 15) & ~15);
  memcpy(pl->t, t, n);
  return pl;
}
// a = the stack arguments as the runtime laid them out, o = 8-byte slots for the Android function
void lxj_repack(const struct lxj_plan *pl, const uint8_t *a, uint64_t *o) {
  size_t off = 0;
  for (int i = 0; i < pl->n; i++) {
    switch (pl->t[i]) {
      case 'Z': o[i] = a[off]; off += 1; break;
      case 'B': o[i] = (uint64_t)(int64_t)(int8_t)a[off]; off += 1; break;
      case 'C': { uint16_t v; off = (off + 1) & ~(size_t)1; memcpy(&v, a + off, 2); o[i] = v; off += 2; break; }
      case 'S': { int16_t v; off = (off + 1) & ~(size_t)1; memcpy(&v, a + off, 2); o[i] = (uint64_t)(int64_t)v; off += 2; break; }
      case 'I': { int32_t v; off = (off + 3) & ~(size_t)3; memcpy(&v, a + off, 4); o[i] = (uint64_t)(int64_t)v; off += 4; break; }
      case 'F': { uint32_t v; off = (off + 3) & ~(size_t)3; memcpy(&v, a + off, 4); o[i] = v; off += 4; break; }
      default: { off = (off + 7) & ~(size_t)7; memcpy(&o[i], a + off, 8); off += 8; break; }
    }
  }
}
uint8_t lxj_pool_seen[POOL];                    // lx_jni.s: 0 = thunk i not called yet (log its name once)
static const char *pool_name[POOL];
static atomic_int first_logged;
void lxj_first_call(long i) {
  if (i < 0 || i >= POOL || lxj_pool_seen[i]) return;
  lxj_pool_seen[i] = 1;
  if (atomic_fetch_add(&first_logged, 1) >= 400) return;
  char b[320]; snprintf(b, sizeof b, "native first called: %.300s", pool_name[i] ? pool_name[i] : "?"); lx_log(4, "lx-jni", b);
}
// LX_ARGS="NAMEPART:3b,4i,5i" logs the arguments of the first call of each Java_ native whose name holds NAMEPART:
// register xN as an int (i), a long or pointer (x) or a Java byte[] (b: its length, a hash and its first bytes, read
// through the caller's own JNIEnv in x0). To see what an app really hands its native code.
static void args_log(const char *name, const uint64_t *r) {
  static const char *spec; static int got;
  if (!got) { spec = getenv("LX_ARGS"); got = 1; }
  if (!spec || !name) return;
  const char *colon = strchr(spec, ':');
  size_t n = colon ? (size_t)(colon - spec) : strlen(spec);
  char part[128]; if (n >= sizeof part) return; memcpy(part, spec, n); part[n] = 0;
  if (!n || !strstr(name, part)) return;
  char b[1024]; int o = snprintf(b, sizeof b, "args %.200s:", name);
  for (const char *p = colon ? colon + 1 : ""; *p && o < (int)sizeof b - 120; ) {
    int reg = *p - '0'; char t = p[1];
    if (reg < 0 || reg > 7 || !t) break;
    uint64_t v = r[reg];
    if (t == 'i') o += snprintf(b + o, sizeof b - o, " x%d=%d", reg, (int)v);
    else if (t == 'x') o += snprintf(b + o, sizeof b - o, " x%d=0x%llx", reg, (unsigned long long)v);
    else if (t == 'b' && v) {
      void **env = (void **)r[0]; void **tab = *(void ***)env;
      int (*len_of)(void *, void *) = (int (*)(void *, void *))tab[171];
      void *(*crit)(void *, void *, uint8_t *) = (void *(*)(void *, void *, uint8_t *))tab[222];
      void (*uncrit)(void *, void *, void *, int) = (void (*)(void *, void *, void *, int))tab[223];
      int L = len_of(env, (void *)v); const unsigned char *d = crit(env, (void *)v, NULL);
      unsigned h = 2166136261u; for (int i = 0; d && i < L; i++) h = (h ^ d[i]) * 16777619u;
      o += snprintf(b + o, sizeof b - o, " x%d=byte[%d] hash %08x first", reg, L, h);
      for (int i = 0; d && i < L && i < 16; i++) o += snprintf(b + o, sizeof b - o, " %02x", d[i]);
      if (d && L > 16) { o += snprintf(b + o, sizeof b - o, " last"); for (int i = L - 8; i < L; i++) o += snprintf(b + o, sizeof b - o, " %02x", d[i]); }
      if (d) uncrit(env, (void *)v, (void *)d, 2);
    }
    p += 2; if (*p == ',') p++;
  }
  lx_log(4, "lx-jni", b);
}
void lxj_java_first(uint8_t *flag, const char *name, const uint64_t *regs) {
  if (*flag) return;
  *flag = 1;
  args_log(name, regs);
  if (atomic_fetch_add(&first_logged, 1) >= 400) return;
  char b[320]; snprintf(b, sizeof b, "native first called: %.300s", name ? name : "?"); lx_log(4, "lx-jni", b);
}
static void *thunk_for(void *fn, const char *name, const char *sig) {
  struct lxj_plan *pl = plan_for(sig);
  pthread_mutex_lock(&pool_lock);
  int n = atomic_load(&pool_next);
  for (int i = 0; i < n; i++) {
    struct lxj_plan *q = lxj_pool_plan[i];
    if (lxj_pool_target[i] == fn && (q == pl || (q && pl && q->bytes == pl->bytes && q->ret == pl->ret && q->n == pl->n &&
                                                  !memcmp(q->t, pl->t, pl->n)))) {
      pthread_mutex_unlock(&pool_lock); free(pl); return lxj_pool + 16 * i;
    }
  }
  if (n >= POOL) { pthread_mutex_unlock(&pool_lock); lx_log(6, "lx-jni", "out of native-method thunks"); free(pl); return fn; }
  lxj_pool_plan[n] = pl; lxj_pool_target[n] = fn;
  { size_t ln = strlen(name ? name : "?") + strlen(sig ? sig : "") + 1; char *nm = malloc(ln); if (nm) snprintf(nm, ln, "%s%s", name ? name : "?", sig ? sig : ""); pool_name[n] = nm; }
  atomic_store(&pool_next, n + 1);
  pthread_mutex_unlock(&pool_lock);
  if (pl && pl->n) { char b[320]; snprintf(b, sizeof b, "native %.256s: %d stack arguments moved into 8-byte slots", sig, pl->n); lx_log(4, "lx-jni", b); }
  return lxj_pool + 16 * n;
}
static int32_t w_RegisterNatives(void *env, void *cls, const struct native *m, int32_t n) {
  struct native *c = malloc(sizeof *c * (n > 0 ? n : 1));
  for (int i = 0; i < n; i++) { c[i] = m[i]; c[i].fn = thunk_for(m[i].fn, m[i].name, m[i].sig); }
  int32_t (*reg)(JNIEnvR, void *, const struct native *, int32_t) = (int32_t (*)(JNIEnvR, void *, const struct native *, int32_t))A_FN(215);
  int32_t r = reg(REAL(env), cls, c, n);
  if (r != 0 && n > 1) {
    // one method the runtime's class lacks fails the whole call, and engines abort on that (Unity 2021, Dec 22, on a
    // stand-in class): register what fits one by one, name the rest, and report success
    ((void (*)(JNIEnvR))A_FN(17))(REAL(env));   // ExceptionClear
    r = 0;
    for (int i = 0; i < n; i++) if (reg(REAL(env), cls, &c[i], 1) != 0) {
      ((void (*)(JNIEnvR))A_FN(17))(REAL(env));
      char b[300]; snprintf(b, sizeof b, "RegisterNatives: %.120s%.160s isn't in the runtime's class; left out", c[i].name, c[i].sig); lx_log(5, "lx-jni", b);
    }
  } else if (r != 0 && n == 1) {
    ((void (*)(JNIEnvR))A_FN(17))(REAL(env));
    char b[300]; snprintf(b, sizeof b, "RegisterNatives: %.120s%.160s isn't in the runtime's class; left out", c[0].name, c[0].sig); lx_log(5, "lx-jni", b);
    r = 0;
  }
  free(c); return r;
}

// ---- the JavaVM wrapper
struct attach_args { int32_t version; const char *name; void *group; };
static int sane_name(const char *n) {   // a short printable string; anything else is left out rather than handed to the VM
  if (!n) return 1;
  for (int i = 0; i < 64; i++) { unsigned char c = (unsigned char)n[i]; if (!c) return 1; if (c < 0x20 || c > 0x7e) return 0; }
  return 0;
}
static int32_t vm_attach(struct wvm *vm, void **penv, void *args, int idx) {
  void *e = NULL;
  struct attach_args a, *ap = args;
  if (ap) { a = *ap; if (!sane_name(a.name)) a.name = NULL; ap = &a; }
  int32_t (*f)(void *, void **, void *) = (int32_t (*)(void *, void **, void *))(*(void ***)vm->real)[idx];
  int32_t r = f(vm->real, &e, ap);
  if (r != 0 && ap && ap->name) { a.name = NULL; e = NULL; r = f(vm->real, &e, &a); }   // once more without a name
  *penv = r == 0 ? lxj_wrap_env(e) : NULL;
  if (r != 0 || !e) { static atomic_int said; if (atomic_fetch_add(&said, 1) < 8) { char b[160]; snprintf(b, sizeof b, "JavaVM: attaching a native thread failed (%d, env %s)", r, e ? "set" : "none"); lx_log(5, "lx-jni", b); } }
  return r;
}
static int32_t vm_AttachCurrentThread(struct wvm *vm, void **p, void *a) { return vm_attach(vm, p, a, 4); }
static int32_t vm_AttachCurrentThreadAsDaemon(struct wvm *vm, void **p, void *a) { return vm_attach(vm, p, a, 7); }
static int32_t vm_GetEnv(struct wvm *vm, void **p, int32_t ver) {
  void *e = NULL;
  int32_t r = ((int32_t (*)(void *, void **, int32_t))(*(void ***)vm->real)[6])(vm->real, &e, ver);
  *p = r == 0 ? lxj_wrap_env(e) : NULL;
  if ((r != 0 && r != -2) || (r == 0 && !e)) { static atomic_int said; if (atomic_fetch_add(&said, 1) < 8) { char b[160]; snprintf(b, sizeof b, "JavaVM: GetEnv(0x%x) gave %d, env %s", (unsigned)ver, r, e ? "set" : "none"); lx_log(5, "lx-jni", b); } }
  return r;
}
static int32_t vm_DetachCurrentThread(struct wvm *vm) { return ((int32_t (*)(void *))(*(void ***)vm->real)[5])(vm->real); }
static int32_t vm_DestroyJavaVM(struct wvm *vm) { (void)vm; return 0; }

extern void lxjv_call_object(void), lxjv_call_boolean(void), lxjv_call_byte(void), lxjv_call_char(void), lxjv_call_short(void),
  lxjv_call_int(void), lxjv_call_long(void), lxjv_call_float(void), lxjv_call_double(void), lxjv_call_void(void),
  lxjv_nv_object(void), lxjv_nv_boolean(void), lxjv_nv_byte(void), lxjv_nv_char(void), lxjv_nv_short(void),
  lxjv_nv_int(void), lxjv_nv_long(void), lxjv_nv_float(void), lxjv_nv_double(void), lxjv_nv_void(void),
  lxjv_st_object(void), lxjv_st_boolean(void), lxjv_st_byte(void), lxjv_st_char(void), lxjv_st_short(void),
  lxjv_st_int(void), lxjv_st_long(void), lxjv_st_float(void), lxjv_st_double(void), lxjv_st_void(void), lxjv_newobject(void);
static void build(void) {
  for (int i = 0; i < NJNI; i++) wtable[i] = lxj_tramp[i];
  void *v[] = { lxjv_call_object, lxjv_call_boolean, lxjv_call_byte, lxjv_call_char, lxjv_call_short,
                lxjv_call_int, lxjv_call_long, lxjv_call_float, lxjv_call_double, lxjv_call_void };
  void *nv[] = { lxjv_nv_object, lxjv_nv_boolean, lxjv_nv_byte, lxjv_nv_char, lxjv_nv_short,
                 lxjv_nv_int, lxjv_nv_long, lxjv_nv_float, lxjv_nv_double, lxjv_nv_void };
  void *st[] = { lxjv_st_object, lxjv_st_boolean, lxjv_st_byte, lxjv_st_char, lxjv_st_short,
                 lxjv_st_int, lxjv_st_long, lxjv_st_float, lxjv_st_double, lxjv_st_void };
  void *vv[] = { lxj_call_object_v, lxj_call_boolean_v, lxj_call_byte_v, lxj_call_char_v, lxj_call_short_v,
                 lxj_call_int_v, lxj_call_long_v, lxj_call_float_v, lxj_call_double_v, lxj_call_void_v };
  void *nvv[] = { lxj_nv_object_v, lxj_nv_boolean_v, lxj_nv_byte_v, lxj_nv_char_v, lxj_nv_short_v,
                  lxj_nv_int_v, lxj_nv_long_v, lxj_nv_float_v, lxj_nv_double_v, lxj_nv_void_v };
  void *stv[] = { lxj_st_object_v, lxj_st_boolean_v, lxj_st_byte_v, lxj_st_char_v, lxj_st_short_v,
                  lxj_st_int_v, lxj_st_long_v, lxj_st_float_v, lxj_st_double_v, lxj_st_void_v };
  for (int t = 0; t < 10; t++) {
    wtable[34 + 3 * t] = v[t];  wtable[35 + 3 * t] = vv[t];
    wtable[64 + 3 * t] = nv[t]; wtable[65 + 3 * t] = nvv[t];
    wtable[114 + 3 * t] = st[t]; wtable[115 + 3 * t] = stv[t];
  }
  wtable[28] = lxjv_newobject; wtable[29] = lxj_newobject_v;
  wtable[7] = w_FromReflectedMethod; wtable[33] = w_GetMethodID; wtable[113] = w_GetStaticMethodID;
  wtable[6] = w_FindClass; wtable[94] = w_GetFieldID; wtable[144] = w_GetStaticFieldID;
  wtable[228] = w_ExceptionCheck; wtable[15] = w_ExceptionOccurred; wtable[36] = w_CallObjectMethodA;
  wtable[105] = w_SetBooleanField; wtable[106] = w_SetByteField; wtable[107] = w_SetCharField; wtable[108] = w_SetShortField;
  wtable[155] = w_SetStaticBooleanField; wtable[156] = w_SetStaticByteField; wtable[157] = w_SetStaticCharField; wtable[158] = w_SetStaticShortField;
  wtable[215] = w_RegisterNatives; wtable[219] = w_GetJavaVM;
  vmtable[3] = vm_DestroyJavaVM; vmtable[4] = vm_AttachCurrentThread; vmtable[5] = vm_DetachCurrentThread;
  vmtable[6] = vm_GetEnv; vmtable[7] = vm_AttachCurrentThreadAsDaemon;
  the_vm.table = vmtable;
}
// called by the thunks (and by the runtime side before JNI_OnLoad): the wrapper for this thread's real env
void *lxj_wrap_env(void *real) {
  if (!real) return NULL;
  if (tenv.real == real) return &tenv;
  pthread_once(&once, build);
  if (!the_vm.real) { void *vm = NULL; ((int32_t (*)(JNIEnvR, void **))realtab(real)[219])(real, &vm); the_vm.real = vm; }
  tenv.table = wtable; tenv.real = real;
  return &tenv;
}
void *lxj_wrap_vm(void *real_vm) { pthread_once(&once, build); the_vm.real = real_vm; return &the_vm; }
// For the runtime: run a translated library's JNI_OnLoad with the wrapped VM. Returns its JNI version, or -1.
int32_t lx_jni_onload(const char *lib, void *real_vm) {
  lx_start();
  int32_t (*f)(void *, void *) = (int32_t (*)(void *, void *))lx_sym(lib, "JNI_OnLoad");
  if (!f) return -1;
  return f(lxj_wrap_vm(real_vm), NULL);
}
