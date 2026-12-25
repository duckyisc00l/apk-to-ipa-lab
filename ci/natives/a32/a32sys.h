// a32: helpers shared by the system-function handlers (a32sys.c, made by gen_sys.py, and a32sys_hand.c)
#include <errno.h>
#include <string.h>
#include "a32rt.h"
struct a32cur { struct a32ctx *c; int ncrn; uint32_t nsaa; };   // the guest's arguments: r0-r3, then its stack
static inline struct a32cur a32cur_regs(struct a32ctx *c) { struct a32cur k = {c, 0, c->r[13]}; return k; }
static inline uint32_t a32cur_w(struct a32cur *k) {
    if (k->ncrn < 4) return k->c->r[k->ncrn++];
    uint32_t v = *(uint32_t *)A32_G(k->c, k->nsaa); k->nsaa += 4; return v;
}
static inline uint64_t a32cur_q(struct a32cur *k) {   // 64-bit: an even register pair, or 8 aligned on the stack
    if (k->ncrn < 4) {
        k->ncrn = (k->ncrn + 1) & ~1;
        if (k->ncrn < 4) { uint64_t v = k->c->r[k->ncrn] | (uint64_t)k->c->r[k->ncrn + 1] << 32; k->ncrn += 2; return v; }
    }
    k->nsaa = (k->nsaa + 7) & ~7u;
    uint64_t v; memcpy(&v, A32_G(k->c, k->nsaa), 8); k->nsaa += 8; return v;
}
#define A32_ERRNO_AT 2048          // the guest's errno: in its thread's TLS block (what __errno() returns)
#ifdef A32_WITH_LX                 // the shim keeps Android's error number for the code it serves
int *lxs___errno(void);
static inline void a32_errno_out(struct a32ctx *c) { *(int32_t *)A32_G(c, c->tp + A32_ERRNO_AT) = *lxs___errno(); }
#else
static inline void a32_errno_out(struct a32ctx *c) { *(int32_t *)A32_G(c, c->tp + A32_ERRNO_AT) = errno; }
#endif
// after a call straight to the host's own function: its errno, as Android's number
#ifdef A32_WITH_LX
int lx_errno_from_darwin(int e);
static inline void a32_errno_host(struct a32ctx *c) { *(int32_t *)A32_G(c, c->tp + A32_ERRNO_AT) = lx_errno_from_darwin(errno); }
const char *lx_path(const char *p, char *buf, size_t n);  // an Android path (/data/..., /sdcard/...) as the app's own on iOS
#define A32_PATH(c, g, buf) lx_path((const char *)A32_G(c, g), buf, sizeof buf)
#else
static inline void a32_errno_host(struct a32ctx *c) { *(int32_t *)A32_G(c, c->tp + A32_ERRNO_AT) = errno; }
#define A32_PATH(c, g, buf) ((void)(buf), (const char *)A32_G(c, g))
#endif
static inline uint32_t a32_guest_ptr(struct a32ctx *c, void *p) {   // a host pointer the guest may hold (or 0)
    uint8_t *q = p;
    return (q >= c->window && q < c->window + 0x100000000ull) ? (uint32_t)(q - c->window) : 0;
}
void a32_sys_gen_bind(void);
// the Linux bench reports paths the guest failed to open (a game that stops on a missing file says which); iPhone builds don't
#ifndef A32_WITH_LX
#include <stdio.h>
#define A32_TRACE_PATH(fn, path, failed) do { static int n_; if ((failed) && (path) && n_++ < 60) \
    fprintf(stderr, "a32: %s(%s) failed\n", fn, (const char *)(path)); } while (0)
#else
#define A32_TRACE_PATH(fn, path, failed) do { } while (0)
#endif
