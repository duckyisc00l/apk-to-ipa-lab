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

int a32_init(uint8_t *window) {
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
