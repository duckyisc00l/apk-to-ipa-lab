// a32 runtime, C side: set up the guest window (copy each recompiled library's image to its guest address), bind
// imports to host code, look guest symbols up by name, and report faults in the recompiled code.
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
struct a32_dataimp { const char *name; uint64_t guest, size; };
extern struct a32_dataimp a32_dataimports[];
extern uint32_t a32_dataimports_n;
static struct { const char *name; a32_handler h; } *bound; static size_t nbound, capbound;
void a32_bind(const char *name, a32_handler h) {
    if (nbound == capbound) { capbound = capbound ? capbound * 2 : 512; bound = realloc(bound, capbound * sizeof *bound); }
    bound[nbound].name = name; bound[nbound].h = h; nbound++;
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
        if (!strcmp(a32_dataimports[i].name, "__stack_chk_guard")) { uint32_t g = 0x5ADC0FEEu; memcpy(p, &g, 4); }
    }
    return missing;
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
struct a32ctx *a32_thread_ctx(void) {
    if (tctx) return tctx;
    struct a32ctx *c = calloc(1, sizeof *c);
    c->window = the_window;
    uint32_t stack = a32_malloc(c, 1u << 20);          // 1 MB guest stack
    uint32_t tls = a32_malloc(c, 4096);
    memset(A32_G(c, tls), 0, 4096);
    c->sp = (stack + (1u << 20) - 16) & ~15u;
    c->tp = tls;
    tctx = c;
    return c;
}
