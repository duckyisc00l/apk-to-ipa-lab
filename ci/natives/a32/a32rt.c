// a32 runtime, C side: set up the guest window (copy each recompiled library's image to its guest address), bind
// imports to host code, look guest symbols up by name, and report faults in the recompiled code.
#include <pthread.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "a32rt.h"

struct a32_libimg { const uint8_t *data; uint64_t guest; uint64_t size; };
extern struct a32_libimg a32_libs[];
extern uint32_t a32_libs_n, a32_imports_n, a32_exports_n;
extern const char *a32_imports[];
extern struct { const char *name; uint64_t addr; } a32_exports[];
extern void *a32_thunk_table[];

extern char a32_rt_idiv[], a32_rt_uidiv[], a32_rt_idivmod[], a32_rt_uidivmod[], a32_rt_ldivmod[], a32_rt_uldivmod[],
    a32_rt_llsl[], a32_rt_llsr[], a32_rt_lasr[], a32_rt_memmove[], a32_rt_aeabi_memset[], a32_rt_aeabi_memclr[];
static const struct { const char *name; void *fn; } natives[] = {
    {"__aeabi_idiv", a32_rt_idiv}, {"__aeabi_uidiv", a32_rt_uidiv}, {"__aeabi_idivmod", a32_rt_idivmod},
    {"__aeabi_uidivmod", a32_rt_uidivmod}, {"__aeabi_ldivmod", a32_rt_ldivmod}, {"__aeabi_uldivmod", a32_rt_uldivmod},
    {"__aeabi_llsl", a32_rt_llsl}, {"__aeabi_llsr", a32_rt_llsr}, {"__aeabi_lasr", a32_rt_lasr},
    {"__aeabi_memset", a32_rt_aeabi_memset}, {"__aeabi_memset4", a32_rt_aeabi_memset}, {"__aeabi_memset8", a32_rt_aeabi_memset},
    {"__aeabi_memclr", a32_rt_aeabi_memclr}, {"__aeabi_memclr4", a32_rt_aeabi_memclr}, {"__aeabi_memclr8", a32_rt_aeabi_memclr},
};

extern a32_handler a32_chandler_table[];
void a32_sys_set_sF(uint32_t g) __attribute__((weak));
uint32_t a32_sles_iid(struct a32ctx *c, const char *name) __attribute__((weak));
uint32_t a32_malloc(struct a32ctx *c, uint32_t n);
struct a32_dataimp { const char *name; uint64_t guest, size; };
extern struct a32_dataimp a32_dataimports[];
extern uint32_t a32_dataimports_n;
static struct { const char *name; a32_handler h; } *bound; static size_t nbound, capbound;
void a32_bind(const char *name, a32_handler h) {
    if (nbound == capbound) { capbound = capbound ? capbound * 2 : 512; bound = realloc(bound, capbound * sizeof *bound); }
    bound[nbound].name = name; bound[nbound].h = h; nbound++;
}
a32_handler a32_bound(const char *name) {   // the handler bound last for name (a wrapper can call the one before it)
    for (size_t i = nbound; i-- > 0;) if (!strcmp(bound[i].name, name)) return bound[i].h;
    return NULL;
}
void a32_libc_bind(void);

void a32_set_window(uint8_t *w);
int a32_init(uint8_t *window) {
    a32_set_window(window);
    for (uint32_t i = 0; i < a32_libs_n; i++) memcpy(window + a32_libs[i].guest, a32_libs[i].data, a32_libs[i].size);
    if (!nbound) a32_libc_bind();
    int missing = 0;
    for (uint32_t i = 0; i < a32_imports_n; i++) {
        a32_thunk_table[i] = 0; a32_chandler_table[i] = 0;
        for (size_t k = 0; k < sizeof natives / sizeof *natives; k++)
            if (!strcmp(a32_imports[i], natives[k].name)) a32_thunk_table[i] = natives[k].fn;
        for (size_t k = nbound; k-- > 0;)
            if (!a32_thunk_table[i] && !strcmp(a32_imports[i], bound[k].name)) { a32_chandler_table[i] = bound[k].h; break; }
        if (!a32_thunk_table[i] && !a32_chandler_table[i]) missing++;
    }
    // data the guest imports (variables of the C library): fixed values
    for (uint32_t i = 0; i < a32_dataimports_n; i++) {
        uint8_t *p = window + a32_dataimports[i].guest;
        const char *nm = a32_dataimports[i].name; uint32_t ga = (uint32_t)a32_dataimports[i].guest;
        if (!strcmp(nm, "__stack_chk_guard")) { uint32_t g = 0x5ADC0FEEu; memcpy(p, &g, 4); }
        else if (!strcmp(nm, "optind") || !strcmp(nm, "opterr")) { uint32_t one = 1; memcpy(p, &one, 4); }
        else if (!strcmp(nm, "__sF") && a32_sys_set_sF) a32_sys_set_sF(ga);              // stdin, stdout, stderr: 3 FILEs of 84 bytes
        else if (!strcmp(nm, "environ")) {                              // char **environ: a small guest copy
            struct a32ctx t = {0}; t.window = window;
            static const char *keep[] = {"PATH=/system/bin", "ANDROID_DATA=/data", "ANDROID_ROOT=/system", "TMPDIR=/data/local/tmp"};
            uint32_t arr = a32_malloc(&t, 4 * 5);
            for (int k = 0; k < 4; k++) { uint32_t sg = a32_malloc(&t, (uint32_t)strlen(keep[k]) + 1); strcpy((char *)window + sg, keep[k]); ((uint32_t *)(window + arr))[k] = sg; }
            ((uint32_t *)(window + arr))[4] = 0;
            memcpy(p, &arr, 4);
        } else if (!strncmp(nm, "SL_IID_", 7) && a32_sles_iid) {     // OpenSL ES ids imported directly
            struct a32ctx t = {0}; t.window = window; uint32_t v = a32_sles_iid(&t, nm); memcpy(p, &v, 4);
        } else if (!strcmp(nm, "sys_signame") || !strcmp(nm, "sys_siglist")) {   // 65 names, numbered as Linux's
            static const char *n[] = {0, "HUP", "INT", "QUIT", "ILL", "TRAP", "ABRT", "BUS", "FPE", "KILL", "USR1", "SEGV", "USR2", "PIPE",
                                      "ALRM", "TERM", "STKFLT", "CHLD", "CONT", "STOP", "TSTP", "TTIN", "TTOU", "URG", "XCPU", "XFSZ",
                                      "VTALRM", "PROF", "WINCH", "IO", "PWR", "SYS"};
            struct a32ctx t = {0}; t.window = window;
            uint32_t cnt = (uint32_t)(a32_dataimports[i].size / 4); if (cnt > 65) cnt = 65;
            for (uint32_t k = 0; k < cnt; k++) {
                const char *s = k < sizeof n / sizeof *n && n[k] ? n[k] : "";
                uint32_t sg = a32_malloc(&t, (uint32_t)strlen(s) + 1); strcpy((char *)window + sg, s); memcpy(p + 4 * k, &sg, 4);
            }
        }
    }
    return missing;
}

// the libraries' constructors (DT_INIT, .init_array), dependencies first: what the Android linker runs at dlopen
extern uint32_t a32_inits_n, a32_inits[];
void a32_run_inits(struct a32ctx *c) {
    for (uint32_t i = 0; i < a32_inits_n; i++) a32_callx(c, a32_inits[i], NULL, 0);
}

uint32_t a32_sym(const char *name) {
    for (uint32_t i = 0; i < a32_exports_n; i++) if (!strcmp(a32_exports[i].name, name)) return (uint32_t)a32_exports[i].addr;
    return 0;
}

void a32_fault_missing(struct a32ctx *c, uint32_t a) { (void)c; fprintf(stderr, "a32: no recompiled code at guest %#x\n", a); abort(); }
void a32_fault_untranslated(struct a32ctx *c, uint32_t a) { (void)c; fprintf(stderr, "a32: guest instruction at %#x was not recompiled\n", a); abort(); }
void a32_fault_trap(struct a32ctx *c, uint32_t a) { (void)c; fprintf(stderr, "a32: guest trap at %#x\n", a); abort(); }
void a32_fault_import(struct a32ctx *c, uint32_t ix) {
    (void)c; fprintf(stderr, "a32: guest called import %s, which has no host code yet\n", ix < a32_imports_n ? a32_imports[ix] : "?"); abort();
}

// ---- thunks made at run time (tables of function pointers the guest calls through, like JNI's) ----
static uint32_t nthunk_extra;
uint32_t a32_thunk(a32_handler h) {
    uint32_t i = a32_imports_n + __atomic_fetch_add(&nthunk_extra, 1, __ATOMIC_RELAXED);
    if (i >= 4096) { fprintf(stderr, "a32: out of thunks\n"); abort(); }
    a32_thunk_table[i] = 0; a32_chandler_table[i] = h;
    return 0xFFFE0000u + 16u * i;
}

// ---- calls into the guest from host code: any number of arguments, from a handler too ----
// Arguments are 32-bit words laid out as the AAPCS lays them (the caller pairs 64-bit values up): the first four go
// in r0-r3, the rest on the guest stack. A handler's saved guest registers are kept across the call, since the
// guest code it runs may reach handlers of its own.
uint64_t a32_callx(struct a32ctx *c, uint32_t pc, const uint32_t *w, int n) {
    uint32_t keep_r[15], keep_sp = c->sp; uint64_t keep_nzcv = c->nzcv; uint8_t keep_q[64];
    memcpy(keep_r, c->r, sizeof keep_r); memcpy(keep_q, c->q4_7, sizeof keep_q);
    uint32_t sp = (c->sp - 64) & ~7u;                  // below anything a handler's guest frame left there
    int nst = n > 4 ? n - 4 : 0;
    sp = (sp - 4u * (uint32_t)nst) & ~7u;
    for (int k = 0; k < nst; k++) *(uint32_t *)A32_G(c, sp + 4u * (uint32_t)k) = w[4 + k];
    c->sp = sp;
    uint64_t r = a32_call(c, pc, n > 0 ? w[0] : 0, n > 1 ? w[1] : 0, n > 2 ? w[2] : 0, n > 3 ? w[3] : 0);
    c->sp = keep_sp; c->nzcv = keep_nzcv;
    memcpy(c->r, keep_r, sizeof keep_r); memcpy(c->q4_7, keep_q, sizeof keep_q);
    return r;
}

// ---- one guest context per host thread: its own guest stack and TLS block ----
static uint8_t *the_window;
static _Thread_local struct a32ctx *tctx;
void a32_set_window(uint8_t *w) { the_window = w; }
uint8_t *a32_window_base(void) { return the_window; }   // for the iPhone crash reporter (lx_fault.c)
struct a32ctx *a32_thread_ctx_if_any(void) { return tctx; }   // for reports: no new context
struct a32ctx *a32_thread_ctx(void) {
    if (tctx) return tctx;
    struct a32ctx *c = calloc(1, sizeof *c);
    c->window = the_window;
    uint32_t stack = a32_malloc(c, 1u << 20);          // 1 MB guest stack
    uint32_t tls = a32_malloc(c, 4096);
    memset(A32_G(c, tls), 0, 4096);
    c->sp = (stack + (1u << 20) - 16) & ~15u;
    c->stack_lo = stack; c->stack_size = 1u << 20;
    c->tp = tls;
    tctx = c;
    return c;
}

// ---------------- the recompiled libraries, for dlopen/dlsym/dladdr and the C++ unwinder ----------------
struct a32_libinfo_t { const char *name, *soname; uint32_t lo, hi, exidx, exidx_n, exp_first, exp_end; };
extern struct a32_libinfo_t a32_libinfo[];
uint32_t a32_nlibs(void) { return a32_libs_n; }
const struct a32_libinfo_t *a32_lib(uint32_t i) { return i < a32_libs_n ? &a32_libinfo[i] : NULL; }
int a32_lib_by_name(const char *path) {                    // by file name or soname, ignoring any directory
    const char *b = strrchr(path, '/'); b = b ? b + 1 : path;
    for (uint32_t i = 0; i < a32_libs_n; i++)
        if (!strcmp(b, a32_libinfo[i].name) || !strcmp(b, a32_libinfo[i].soname)) return (int)i;
    // a bare name, as Java's loadLibrary takes it: Unity's Mono loader asks for "monobdwgc-2.0" (Flappy Bird, Dec 25)
    char t[300];
    for (int form = 0; form < 2; form++) {
        snprintf(t, sizeof t, form ? "%s.so" : "lib%s.so", b);
        for (uint32_t i = 0; i < a32_libs_n; i++)
            if (!strcmp(t, a32_libinfo[i].name) || !strcmp(t, a32_libinfo[i].soname)) return (int)i;
    }
    return -1;
}
int a32_lib_of(uint32_t addr) {
    for (uint32_t i = 0; i < a32_libs_n; i++) if (addr >= a32_libinfo[i].lo && addr < a32_libinfo[i].hi) return (int)i;
    return -1;
}
uint32_t a32_lib_sym(int lib, const char *name) {          // lib < 0: every library
    for (uint32_t i = 0; i < a32_libs_n; i++) {
        if (lib >= 0 && (uint32_t)lib != i) continue;
        for (uint32_t k = a32_libinfo[i].exp_first; k < a32_libinfo[i].exp_end; k++)
            if (!strcmp(a32_exports[k].name, name)) return (uint32_t)a32_exports[k].addr;
    }
    return 0;
}
const char *a32_export_name(uint32_t k, uint32_t *addr) { if (k >= a32_exports_n) return NULL; *addr = (uint32_t)a32_exports[k].addr; return a32_exports[k].name; }
// a host function the guest can call by name (as a system library's symbol): a thunk to its bound handler
uint32_t a32_host_sym(const char *name) {
    static struct { const char *n; uint32_t g; } *cache; static size_t nc; static pthread_mutex_t mu = PTHREAD_MUTEX_INITIALIZER;
    pthread_mutex_lock(&mu);
    for (size_t i = 0; i < nc; i++) if (!strcmp(cache[i].n, name)) { uint32_t g = cache[i].g; pthread_mutex_unlock(&mu); return g; }
    a32_handler h = NULL;
    for (size_t k = nbound; k-- > 0;) if (!strcmp(name, bound[k].name)) { h = bound[k].h; break; }
    uint32_t g = h ? a32_thunk(h) : 0;
    if (g) { cache = realloc(cache, (nc + 1) * sizeof *cache); cache[nc].n = strdup(name); cache[nc].g = g; nc++; }
    pthread_mutex_unlock(&mu);
    return g;
}

// bench only (A32_PROBES at recompile time, a32.py): the guest's registers at a chosen place, the first 12 times each
void a32_probe(struct a32ctx *c, uint32_t at) {
    static struct { uint32_t at; int n; } seen[64]; static int ns; static pthread_mutex_t mu = PTHREAD_MUTEX_INITIALIZER;
    int k, n = 0;
    pthread_mutex_lock(&mu);
    for (k = 0; k < ns && seen[k].at != at; k++) ;
    if (k == ns && ns < 64) { seen[ns].at = at; ns++; }
    if (k < 64) n = ++seen[k].n;
    pthread_mutex_unlock(&mu);
    if (n > 12) return;
    const uint32_t *r = c->r;
    char m[160] = "";   // and the first words r0 points at, when it points into the guest's data (a struct's fields)
    if (r[0] >= 0x10000u && r[0] <= 0xFFFFFFE0u) { const uint32_t *w = A32_G(c, r[0]);
        snprintf(m, sizeof m, " [r0]=%x %x %x %x %x %x %x %x", w[0], w[1], w[2], w[3], w[4], w[5], w[6], w[7]); }
    fprintf(stderr, "a32 probe %#x #%d (thread %lx): r0=%x r1=%x r2=%x r3=%x r4=%x r5=%x r6=%x r7=%x r8=%x r11=%x sp=%x lr=%x%s\n", at & ~1u, n, (unsigned long)(uintptr_t)pthread_self() & 0xFFFFFFul,
            r[0], r[1], r[2], r[3], r[4], r[5], r[6], r[7], r[8], r[11], r[13], r[14], m);
}
