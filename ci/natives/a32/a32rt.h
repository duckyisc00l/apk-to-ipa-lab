// a32 runtime interface (see a32rt.S for how guest code uses the context)
#ifndef A32RT_H
#define A32RT_H
#include <stdint.h>
#include <stddef.h>
struct a32ctx {
    uint8_t *window;                 // +0   guest address 0 in host memory (4 GB reserved)
    uint32_t sp, pad;                // +8   guest stack pointer while outside guest code
    uint32_t tp, pad2;               // +16  guest thread pointer (TPIDRURO: bionic's TLS block)
    uint32_t fpscr_flags, fpscr_ctrl;// +24
    uint8_t spare[32];               // +32
    uint32_t r[15], pad3;            // +64  guest r0-r14 while a C handler runs (r[0], r[1] = result)
    uint64_t nzcv, pad4;             // +128
    uint8_t q4_7[64];                // +144
    uint8_t vregs[256];              // +208 guest d0-d31 (host v0-v15) while the interpreter runs (a32interp.c)
    uint32_t stack_lo, stack_size;   // +464 this thread's guest stack (pthread_getattr_np: what a garbage collector scans)
};
uint64_t a32_call(struct a32ctx *c, uint32_t pc, uint32_t r0, uint32_t r1, uint32_t r2, uint32_t r3);
int a32_init(uint8_t *window);
uint32_t a32_sym(const char *name);
// C handlers for imports: void h(struct a32ctx *c), arguments with A32_ARG, result in c->r[0] (and c->r[1])
typedef void (*a32_handler)(struct a32ctx *);
a32_handler a32_bound(const char *name);
#define A32_G(c, a) ((void *)((c)->window + (uint32_t)(a)))          /* guest address -> host pointer */
static inline uint32_t a32_arg(struct a32ctx *c, int i) {
    return i < 4 ? c->r[i] : *(uint32_t *)A32_G(c, c->r[13] + 4u * (uint32_t)(i - 4));
}
void a32_bind(const char *name, a32_handler h);   // before a32_init
uint32_t a32_thunk(a32_handler h);                // a guest address that runs h when the guest calls it
uint64_t a32_callx(struct a32ctx *c, uint32_t pc, const uint32_t *w, int n);   // n argument words, AAPCS layout
void a32_set_window(uint8_t *w);
struct a32ctx *a32_thread_ctx(void);
void a32_run_inits(struct a32ctx *c);               // the libraries' constructors, dependencies first              // this host thread's guest context (made on first use)
// guest heap (inside the window)
uint32_t a32_malloc(struct a32ctx *c, uint32_t n);
void a32_free(struct a32ctx *c, uint32_t p);
#endif
