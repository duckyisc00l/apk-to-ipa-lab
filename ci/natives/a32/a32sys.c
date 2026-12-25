// made by gen_sys.py from a32sys.txt: do not edit
#define _GNU_SOURCE
#include <errno.h>
#include <arpa/inet.h>
#include <fnmatch.h>
#include <net/if.h>
#ifdef __linux__
#include <sys/epoll.h>
#endif
#include <math.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <ctype.h>
#include <wctype.h>
#include <wchar.h>
#include <fcntl.h>
#include <unistd.h>
#include <poll.h>
#include <sched.h>
#include <signal.h>
#include <sys/file.h>
#include <sys/ioctl.h>
#include <sys/resource.h>
#include <sys/socket.h>
#include <sys/stat.h>
#include <sys/types.h>
#include "a32rt.h"
#include "a32sys.h"

#define H_acos acos
static void s_acos(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_acos(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_acosf acosf
static void s_acosf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_acosf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_acosh acosh
static void s_acosh(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_acosh(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_acoshf acoshf
static void s_acoshf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_acoshf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_asin asin
static void s_asin(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_asin(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_asinf asinf
static void s_asinf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_asinf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_asinh asinh
static void s_asinh(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_asinh(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_asinhf asinhf
static void s_asinhf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_asinhf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_atan atan
static void s_atan(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_atan(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_atan2 atan2
static void s_atan2(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double a1; { uint64_t b = a32cur_q(&k); memcpy(&a1, &b, 8); }
    double x = H_atan2(a0, a1); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_atan2f atan2f
static void s_atan2f(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float x = H_atan2f(a0, a1); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_atanf atanf
static void s_atanf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_atanf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_atanh atanh
static void s_atanh(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_atanh(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_atanhf atanhf
static void s_atanhf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_atanhf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_cbrt cbrt
static void s_cbrt(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_cbrt(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_cbrtf cbrtf
static void s_cbrtf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_cbrtf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_ceil ceil
static void s_ceil(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_ceil(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_ceilf ceilf
static void s_ceilf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_ceilf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_cos cos
static void s_cos(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_cos(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_cosf cosf
static void s_cosf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_cosf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_cosh cosh
static void s_cosh(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_cosh(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_coshf coshf
static void s_coshf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_coshf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_exp exp
static void s_exp(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_exp(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_exp2f exp2f
static void s_exp2f(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_exp2f(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_expf expf
static void s_expf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_expf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_floor floor
static void s_floor(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_floor(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_floorf floorf
static void s_floorf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_floorf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_fma fma
static void s_fma(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double a1; { uint64_t b = a32cur_q(&k); memcpy(&a1, &b, 8); }
    double a2; { uint64_t b = a32cur_q(&k); memcpy(&a2, &b, 8); }
    double x = H_fma(a0, a1, a2); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_fmaf fmaf
static void s_fmaf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    float x = H_fmaf(a0, a1, a2); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_fmaxf fmaxf
static void s_fmaxf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float x = H_fmaxf(a0, a1); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_fmin fmin
static void s_fmin(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double a1; { uint64_t b = a32cur_q(&k); memcpy(&a1, &b, 8); }
    double x = H_fmin(a0, a1); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_fminf fminf
static void s_fminf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float x = H_fminf(a0, a1); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_fmod fmod
static void s_fmod(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double a1; { uint64_t b = a32cur_q(&k); memcpy(&a1, &b, 8); }
    double x = H_fmod(a0, a1); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_fmodf fmodf
static void s_fmodf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float x = H_fmodf(a0, a1); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_hypot hypot
static void s_hypot(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double a1; { uint64_t b = a32cur_q(&k); memcpy(&a1, &b, 8); }
    double x = H_hypot(a0, a1); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_ilogb ilogb
static void s_ilogb(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    c->r[0] = (uint32_t)H_ilogb(a0);
    a32_errno_out(c);
}
#define H_ilogbf ilogbf
static void s_ilogbf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    c->r[0] = (uint32_t)H_ilogbf(a0);
    a32_errno_out(c);
}
#define H_ldexp ldexp
static void s_ldexp(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    int32_t a1 = (int32_t)a32cur_w(&k);
    double x = H_ldexp(a0, a1); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_ldexpf ldexpf
static void s_ldexpf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    int32_t a1 = (int32_t)a32cur_w(&k);
    float x = H_ldexpf(a0, a1); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_log log
static void s_log(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_log(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_log10 log10
static void s_log10(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_log10(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_log10f log10f
static void s_log10f(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_log10f(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_log2 log2
static void s_log2(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_log2(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_log2f log2f
static void s_log2f(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_log2f(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_logf logf
static void s_logf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_logf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_nearbyintf nearbyintf
static void s_nearbyintf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_nearbyintf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_pow pow
static void s_pow(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double a1; { uint64_t b = a32cur_q(&k); memcpy(&a1, &b, 8); }
    double x = H_pow(a0, a1); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_powf powf
static void s_powf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float x = H_powf(a0, a1); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_rintf rintf
static void s_rintf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_rintf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_roundf roundf
static void s_roundf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_roundf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_scalbn scalbn
static void s_scalbn(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    int32_t a1 = (int32_t)a32cur_w(&k);
    double x = H_scalbn(a0, a1); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_scalbnf scalbnf
static void s_scalbnf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    int32_t a1 = (int32_t)a32cur_w(&k);
    float x = H_scalbnf(a0, a1); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_sin sin
static void s_sin(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_sin(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_sinf sinf
static void s_sinf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_sinf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_sinh sinh
static void s_sinh(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_sinh(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_sinhf sinhf
static void s_sinhf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_sinhf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_sqrt sqrt
static void s_sqrt(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_sqrt(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_sqrtf sqrtf
static void s_sqrtf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_sqrtf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_tan tan
static void s_tan(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_tan(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_tanf tanf
static void s_tanf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_tanf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_tanh tanh
static void s_tanh(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_tanh(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_tanhf tanhf
static void s_tanhf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_tanhf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_trunc trunc
static void s_trunc(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    double a0; { uint64_t b = a32cur_q(&k); memcpy(&a0, &b, 8); }
    double x = H_trunc(a0); uint64_t b; memcpy(&b, &x, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32);
    a32_errno_out(c);
}
#define H_truncf truncf
static void s_truncf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float x = H_truncf(a0); memcpy(&c->r[0], &x, 4);
    a32_errno_out(c);
}
#define H_abs abs
static void s_abs(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_abs(a0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_close(int fd);
#define H_close lxs_close
#else
#define H_close close
#endif
static void s_close(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_close(a0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
ssize_t lxs_read(int fd, void *b, size_t n);
#define H_read lxs_read
#else
#define H_read read
#endif
static void s_read(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_read(a0, a1, a2);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
ssize_t lxs_write(int fd, const void *b, size_t n);
#define H_write lxs_write
#else
#define H_write write
#endif
static void s_write(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_write(a0, a1, a2);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
ssize_t lxs_pread(int fd, void *b, size_t n, off_t o);
#define H_pread lxs_pread
#else
#define H_pread pread
#endif
static void s_pread(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    int64_t a3 = (int64_t)(int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_pread(a0, a1, a2, a3);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
ssize_t lxs_pwrite(int fd, const void *b, size_t n, off_t o);
#define H_pwrite lxs_pwrite
#else
#define H_pwrite pwrite
#endif
static void s_pwrite(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    int64_t a3 = (int64_t)(int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_pwrite(a0, a1, a2, a3);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
ssize_t lxs_pread(int fd, void *b, size_t n, off_t o);
#define H_pread64 lxs_pread
#else
#define H_pread64 pread
#endif
static void s_pread64(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    int64_t a3 = (int64_t)a32cur_q(&k);
    c->r[0] = (uint32_t)H_pread64(a0, a1, a2, a3);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
ssize_t lxs_pwrite(int fd, const void *b, size_t n, off_t o);
#define H_pwrite64 lxs_pwrite
#else
#define H_pwrite64 pwrite
#endif
static void s_pwrite64(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    int64_t a3 = (int64_t)a32cur_q(&k);
    c->r[0] = (uint32_t)H_pwrite64(a0, a1, a2, a3);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
off_t lxs_lseek(int fd, off_t o, int w);
#define H_lseek lxs_lseek
#else
#define H_lseek lseek
#endif
static void s_lseek(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int64_t a1 = (int64_t)(int32_t)a32cur_w(&k);
    int32_t a2 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)(int64_t)H_lseek(a0, a1, a2);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
off_t lxs_lseek(int fd, off_t o, int w);
#define H_lseek64 lxs_lseek
#else
#define H_lseek64 lseek
#endif
static void s_lseek64(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int64_t a1 = (int64_t)a32cur_q(&k);
    int32_t a2 = (int32_t)a32cur_w(&k);
    uint64_t x = (uint64_t)H_lseek64(a0, a1, a2); c->r[0] = (uint32_t)x; c->r[1] = (uint32_t)(x >> 32);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_access(const char *p, int m);
#define H_access lxs_access
#else
#define H_access access
#endif
static void s_access(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    int32_t a1 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_access(a0, a1);
    A32_TRACE_PATH("access", (const char *)a0, (int32_t)c->r[0] < 0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_chdir(const char *p);
#define H_chdir lxs_chdir
#else
#define H_chdir chdir
#endif
static void s_chdir(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    c->r[0] = (uint32_t)H_chdir(a0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_chmod(const char *p, mode_t m);
#define H_chmod lxs_chmod
#else
#define H_chmod chmod
#endif
static void s_chmod(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    unsigned a1 = (unsigned)a32cur_w(&k);
    c->r[0] = (uint32_t)H_chmod(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_fchmod(int fd, mode_t m);
#define H_fchmod lxs_fchmod
#else
#define H_fchmod fchmod
#endif
static void s_fchmod(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    unsigned a1 = (unsigned)a32cur_w(&k);
    c->r[0] = (uint32_t)H_fchmod(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_mkdir(const char *p, mode_t m);
#define H_mkdir lxs_mkdir
#else
#define H_mkdir mkdir
#endif
static void s_mkdir(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    unsigned a1 = (unsigned)a32cur_w(&k);
    c->r[0] = (uint32_t)H_mkdir(a0, a1);
    A32_TRACE_PATH("mkdir", (const char *)a0, (int32_t)c->r[0] < 0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_rmdir(const char *p);
#define H_rmdir lxs_rmdir
#else
#define H_rmdir rmdir
#endif
static void s_rmdir(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    c->r[0] = (uint32_t)H_rmdir(a0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_unlink(const char *p);
#define H_unlink lxs_unlink
#else
#define H_unlink unlink
#endif
static void s_unlink(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    c->r[0] = (uint32_t)H_unlink(a0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_rename(const char *a, const char *b);
#define H_rename lxs_rename
#else
#define H_rename rename
#endif
static void s_rename(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    c->r[0] = (uint32_t)H_rename(a0, a1);
    a32_errno_out(c);
}
#define H_remove remove
static void s_remove(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    c->r[0] = (uint32_t)H_remove(a0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_link(const char *a, const char *b);
#define H_link lxs_link
#else
#define H_link link
#endif
static void s_link(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    c->r[0] = (uint32_t)H_link(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_symlink(const char *a, const char *b);
#define H_symlink lxs_symlink
#else
#define H_symlink symlink
#endif
static void s_symlink(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    c->r[0] = (uint32_t)H_symlink(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
ssize_t lxs_readlink(const char *p, char *b, size_t n);
#define H_readlink lxs_readlink
#else
#define H_readlink readlink
#endif
static void s_readlink(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_readlink(a0, a1, a2);
    A32_TRACE_PATH("readlink", (const char *)a0, (int32_t)c->r[0] < 0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_truncate(const char *p, off_t l);
#define H_truncate lxs_truncate
#else
#define H_truncate truncate
#endif
static void s_truncate(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    int64_t a1 = (int64_t)(int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_truncate(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_ftruncate(int fd, off_t l);
#define H_ftruncate lxs_ftruncate
#else
#define H_ftruncate ftruncate
#endif
static void s_ftruncate(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int64_t a1 = (int64_t)(int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_ftruncate(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_ftruncate(int fd, off_t l);
#define H_ftruncate64 lxs_ftruncate
#else
#define H_ftruncate64 ftruncate
#endif
static void s_ftruncate64(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int64_t a1 = (int64_t)a32cur_q(&k);
    c->r[0] = (uint32_t)H_ftruncate64(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_fsync(int fd);
#define H_fsync lxs_fsync
#else
#define H_fsync fsync
#endif
static void s_fsync(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_fsync(a0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_dup(int fd);
#define H_dup lxs_dup
#else
#define H_dup dup
#endif
static void s_dup(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_dup(a0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_dup2(int a, int b);
#define H_dup2 lxs_dup2
#else
#define H_dup2 dup2
#endif
static void s_dup2(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_dup2(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_pipe(int *p);
#define H_pipe lxs_pipe
#else
#define H_pipe pipe
#endif
static void s_pipe(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    c->r[0] = (uint32_t)H_pipe(a0);
    a32_errno_out(c);
}
#define H_isatty isatty
static void s_isatty(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_isatty(a0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
char * lxs_getcwd(char *b, size_t n);
#define H_getcwd lxs_getcwd
#else
#define H_getcwd getcwd
#endif
static void s_getcwd(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    size_t a1 = (size_t)a32cur_w(&k);
    c->r[0] = H_getcwd(a0, a1) ? g0 : 0;
    a32_errno_out(c);
}
#define H_sync sync
static void s_sync(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    H_sync();
    a32_errno_out(c);
}
#define H_flock flock
static void s_flock(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_flock(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_creat(const char *p, mode_t m);
#define H_creat lxs_creat
#else
#define H_creat creat
#endif
static void s_creat(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    unsigned a1 = (unsigned)a32cur_w(&k);
    c->r[0] = (uint32_t)H_creat(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
struct lx_va; int lxv_open(uint64_t *r, struct lx_va *ap);
#define H_open(...) ({ uint64_t r_[8] = {(uint64_t)(uintptr_t)a0, (uint64_t)(int64_t)a1, (uint64_t)(int64_t)a2}; lxv_open(r_, NULL); })
#else
#define H_open open
#endif
static void s_open(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    int32_t a1 = (int32_t)a32cur_w(&k);
    uint32_t a2 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_open(a0, a1, a2);
    A32_TRACE_PATH("open", (const char *)a0, (int32_t)c->r[0] < 0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
struct lx_va; int lxv_fcntl(uint64_t *r, struct lx_va *ap);
#define H_fcntl(...) ({ uint64_t r_[8] = {(uint64_t)(int64_t)a0, (uint64_t)(int64_t)a1, (uint64_t)(int64_t)a2}; lxv_fcntl(r_, NULL); })
#else
#define H_fcntl fcntl
#endif
static void s_fcntl(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    uint32_t a2 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_fcntl(a0, a1, a2);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
struct lx_va; int lxv_ioctl(uint64_t *r, struct lx_va *ap);
#define H_ioctl(...) ({ uint64_t r_[8] = {(uint64_t)(int64_t)a0, (uint64_t)(int64_t)a1, (uint64_t)(uintptr_t)a2}; lxv_ioctl(r_, NULL); })
#else
#define H_ioctl ioctl
#endif
static void s_ioctl(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t a1 = (uint32_t)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    c->r[0] = (uint32_t)H_ioctl(a0, a1, a2);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_poll(void *p, unsigned long n, int ms);
#define H_poll lxs_poll
#else
#define H_poll poll
#endif
static void s_poll(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    size_t a1 = (size_t)a32cur_w(&k);
    int32_t a2 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_poll(a0, a1, a2);
    a32_errno_out(c);
}
#define H_mkdtemp mkdtemp
static void s_mkdtemp(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    c->r[0] = H_mkdtemp(a0) ? g0 : 0;
    a32_errno_out(c);
}
#define H_mkstemp mkstemp
static void s_mkstemp(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    c->r[0] = (uint32_t)H_mkstemp(a0);
    a32_errno_out(c);
}
#define H_mkstemps mkstemps
static void s_mkstemps(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    int32_t a1 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_mkstemps(a0, a1);
    a32_errno_out(c);
}
#define H_getpid getpid
static void s_getpid(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    c->r[0] = (uint32_t)H_getpid();
    a32_errno_out(c);
}
#define H_getuid getuid
static void s_getuid(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    c->r[0] = (uint32_t)H_getuid();
    a32_errno_out(c);
}
#define H_geteuid geteuid
static void s_geteuid(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    c->r[0] = (uint32_t)H_geteuid();
    a32_errno_out(c);
}
#define H_getegid getegid
static void s_getegid(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    c->r[0] = (uint32_t)H_getegid();
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_kill(int pid, int s);
#define H_kill lxs_kill
#else
#define H_kill kill
#endif
int a32_describe_thread(const void *pc, const unsigned long long *regs, char *out, size_t n);
static void s_kill(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    if (a0 == 0 || a0 == (int32_t)getpid()) {                     // a game killing itself leaves no crash report
        char b[1024]; unsigned long long none[16] = {0};
        if (a32_describe_thread(NULL, none, b, sizeof b)) fprintf(stderr, "a32: kill(self, %d) %s\n", a1, b);
        else fprintf(stderr, "a32: kill(self, %d)\n", a1);
        fflush(stderr);
    }
    c->r[0] = (uint32_t)H_kill(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_raise(int s);
#define H_raise lxs_raise
#else
#define H_raise raise
#endif
static void s_raise(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_raise(a0);
    a32_errno_out(c);
}
#define H_sleep sleep
static void s_sleep(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_sleep(a0);
    a32_errno_out(c);
}
#define H_usleep usleep
static void s_usleep(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_usleep(a0);
    a32_errno_out(c);
}
#define H_getpagesize getpagesize
static void s_getpagesize(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    c->r[0] = (uint32_t)H_getpagesize();
    a32_errno_out(c);
}
#define H_setenv setenv
static void s_setenv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    int32_t a2 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_setenv(a0, a1, a2);
    a32_errno_out(c);
}
#define H_unsetenv unsetenv
static void s_unsetenv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    c->r[0] = (uint32_t)H_unsetenv(a0);
    a32_errno_out(c);
}
#define H_gethostname gethostname
static void s_gethostname(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    size_t a1 = (size_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_gethostname(a0, a1);
    a32_errno_out(c);
}
#define H_sched_yield sched_yield
static void s_sched_yield(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    c->r[0] = (uint32_t)H_sched_yield();
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_getpriority(int w, int who);
#define H_getpriority lxs_getpriority
#else
#define H_getpriority getpriority
#endif
static void s_getpriority(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t a1 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_getpriority(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_setpriority(int w, int who, int p);
#define H_setpriority lxs_setpriority
#else
#define H_setpriority setpriority
#endif
static void s_setpriority(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t a1 = (uint32_t)a32cur_w(&k);
    int32_t a2 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_setpriority(a0, a1, a2);
    a32_errno_out(c);
}
#define H_setpgid setpgid
static void s_setpgid(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_setpgid(a0, a1);
    a32_errno_out(c);
}
#define H_seteuid seteuid
static void s_seteuid(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_seteuid(a0);
    a32_errno_out(c);
}
#define H_isalnum isalnum
static void s_isalnum(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_isalnum(a0);
    a32_errno_out(c);
}
#define H_isalpha isalpha
static void s_isalpha(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_isalpha(a0);
    a32_errno_out(c);
}
#define H_isascii isascii
static void s_isascii(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_isascii(a0);
    a32_errno_out(c);
}
#define H_isdigit isdigit
static void s_isdigit(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_isdigit(a0);
    a32_errno_out(c);
}
#define H_islower islower
static void s_islower(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_islower(a0);
    a32_errno_out(c);
}
#define H_isspace isspace
static void s_isspace(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_isspace(a0);
    a32_errno_out(c);
}
#define H_isupper isupper
static void s_isupper(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_isupper(a0);
    a32_errno_out(c);
}
#define H_isxdigit isxdigit
static void s_isxdigit(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_isxdigit(a0);
    a32_errno_out(c);
}
#define H_tolower tolower
static void s_tolower(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_tolower(a0);
    a32_errno_out(c);
}
#define H_iswlower iswlower
static void s_iswlower(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_iswlower(a0);
    a32_errno_out(c);
}
#define H_wcslen wcslen
static void s_wcslen(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    c->r[0] = (uint32_t)(int64_t)H_wcslen(a0);
    a32_errno_out(c);
}
#define H_wmemcpy wmemcpy
static void s_wmemcpy(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    c->r[0] = H_wmemcpy(a0, a1, a2) ? g0 : 0;
    a32_errno_out(c);
}
#define H_wmemmove wmemmove
static void s_wmemmove(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    c->r[0] = H_wmemmove(a0, a1, a2) ? g0 : 0;
    a32_errno_out(c);
}
#define H_wmemset wmemset
static void s_wmemset(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    int32_t a1 = (int32_t)a32cur_w(&k);
    size_t a2 = (size_t)a32cur_w(&k);
    c->r[0] = H_wmemset(a0, a1, a2) ? g0 : 0;
    a32_errno_out(c);
}
#define H_strlcpy strlcpy
static void s_strlcpy(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    c->r[0] = (uint32_t)(int64_t)H_strlcpy(a0, a1, a2);
    a32_errno_out(c);
}
#define H_atol atol
static void s_atol(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    c->r[0] = (uint32_t)(int64_t)H_atol(a0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_socket(int dom, int type, int proto);
#define H_socket lxs_socket
#else
#define H_socket socket
#endif
static void s_socket(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    int32_t a2 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_socket(a0, a1, a2);
    a32_errno_out(c);
}
#define H_listen listen
static void s_listen(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_listen(a0, a1);
    a32_errno_out(c);
}
#define H_shutdown shutdown
static void s_shutdown(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_shutdown(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
ssize_t lxs_send(int fd, const void *b, size_t n, int f);
#define H_send lxs_send
#else
#define H_send send
#endif
static void s_send(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    int32_t a3 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_send(a0, a1, a2, a3);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
ssize_t lxs_recv(int fd, void *b, size_t n, int f);
#define H_recv lxs_recv
#else
#define H_recv recv
#endif
static void s_recv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    int32_t a3 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_recv(a0, a1, a2, a3);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_socketpair(int dom, int type, int proto, int sv[2]);
#define H_socketpair lxs_socketpair
#else
#define H_socketpair socketpair
#endif
static void s_socketpair(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    int32_t a2 = (int32_t)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    c->r[0] = (uint32_t)H_socketpair(a0, a1, a2, a3);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_bind(int fd, const void *a, uint32_t n);
#define H_bind lxs_bind
#else
#define H_bind bind
#endif
static void s_bind(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    uint32_t a2 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_bind(a0, a1, a2);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_connect(int fd, const void *a, uint32_t n);
#define H_connect lxs_connect
#else
#define H_connect connect
#endif
static void s_connect(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    uint32_t a2 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_connect(a0, a1, a2);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_accept(int fd, void *a, uint32_t *n);
#define H_accept lxs_accept
#else
#define H_accept accept
#endif
static void s_accept(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    c->r[0] = (uint32_t)H_accept(a0, a1, a2);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_getsockname(int fd, void *a, uint32_t *n);
#define H_getsockname lxs_getsockname
#else
#define H_getsockname getsockname
#endif
static void s_getsockname(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    c->r[0] = (uint32_t)H_getsockname(a0, a1, a2);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_getpeername(int fd, void *a, uint32_t *n);
#define H_getpeername lxs_getpeername
#else
#define H_getpeername getpeername
#endif
static void s_getpeername(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    c->r[0] = (uint32_t)H_getpeername(a0, a1, a2);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_getsockopt(int fd, int lv, int nm, void *v, uint32_t *n);
#define H_getsockopt lxs_getsockopt
#else
#define H_getsockopt getsockopt
#endif
static void s_getsockopt(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    int32_t a2 = (int32_t)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    c->r[0] = (uint32_t)H_getsockopt(a0, a1, a2, a3, a4);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_setsockopt(int fd, int lv, int nm, const void *v, uint32_t n);
#define H_setsockopt lxs_setsockopt
#else
#define H_setsockopt setsockopt
#endif
static void s_setsockopt(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    int32_t a2 = (int32_t)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    uint32_t a4 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_setsockopt(a0, a1, a2, a3, a4);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
ssize_t lxs_recvfrom(int fd, void *b, size_t n, int f, void *a, uint32_t *an);
#define H_recvfrom lxs_recvfrom
#else
#define H_recvfrom recvfrom
#endif
static void s_recvfrom(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    int32_t a3 = (int32_t)a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    uint32_t g5 = a32cur_w(&k); void *a5 = g5 ? A32_G(c, g5) : NULL;
    c->r[0] = (uint32_t)H_recvfrom(a0, a1, a2, a3, a4, a5);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
ssize_t lxs_sendto(int fd, const void *b, size_t n, int f, const void *a, uint32_t an);
#define H_sendto lxs_sendto
#else
#define H_sendto sendto
#endif
static void s_sendto(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    int32_t a3 = (int32_t)a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    uint32_t a5 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_sendto(a0, a1, a2, a3, a4, a5);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_inet_pton(int af, const char *s, void *d);
#define H_inet_pton lxs_inet_pton
#else
#define H_inet_pton inet_pton
#endif
static void s_inet_pton(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    c->r[0] = (uint32_t)H_inet_pton(a0, a1, a2);
    a32_errno_out(c);
}
#define H_inet_addr inet_addr
static void s_inet_addr(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    c->r[0] = (uint32_t)H_inet_addr(a0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_pipe2(int *p, int fl);
#define H_pipe2 lxs_pipe2
#else
#define H_pipe2 pipe2
#endif
static void s_pipe2(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    int32_t a1 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_pipe2(a0, a1);
    a32_errno_out(c);
}
#define H_mknod mknod
static void s_mknod(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    unsigned a1 = (unsigned)a32cur_w(&k);
    int64_t a2 = (int64_t)a32cur_q(&k);
    c->r[0] = (uint32_t)H_mknod(a0, a1, a2);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_epoll_create(int size);
#define H_epoll_create lxs_epoll_create
#else
#define H_epoll_create epoll_create
#endif
static void s_epoll_create(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_epoll_create(a0);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_epoll_ctl(int epfd, int op, int fd, void *ev);
#define H_epoll_ctl lxs_epoll_ctl
#else
#define H_epoll_ctl epoll_ctl
#endif
static void s_epoll_ctl(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    int32_t a2 = (int32_t)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    c->r[0] = (uint32_t)H_epoll_ctl(a0, a1, a2, a3);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_epoll_wait(int epfd, void *out, int max, int ms);
#define H_epoll_wait lxs_epoll_wait
#else
#define H_epoll_wait epoll_wait
#endif
static void s_epoll_wait(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    int32_t a2 = (int32_t)a32cur_w(&k);
    int32_t a3 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_epoll_wait(a0, a1, a2, a3);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
int lxs_fnmatch(const char *p, const char *s, int f);
#define H_fnmatch lxs_fnmatch
#else
#define H_fnmatch fnmatch
#endif
static void s_fnmatch(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    int32_t a2 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_fnmatch(a0, a1, a2);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
long lxs_pathconf(const char *p, int n);
#define H_pathconf lxs_pathconf
#else
#define H_pathconf pathconf
#endif
static void s_pathconf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    int32_t a1 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)(int64_t)H_pathconf(a0, a1);
    a32_errno_out(c);
}
#ifdef A32_WITH_LX
long lxs_fpathconf(int fd, int n);
#define H_fpathconf lxs_fpathconf
#else
#define H_fpathconf fpathconf
#endif
static void s_fpathconf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    int32_t a1 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)(int64_t)H_fpathconf(a0, a1);
    a32_errno_out(c);
}
#define H_if_nametoindex if_nametoindex
static void s_if_nametoindex(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    c->r[0] = (uint32_t)H_if_nametoindex(a0);
    a32_errno_out(c);
}
#define H_lrand48 lrand48
static void s_lrand48(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    c->r[0] = (uint32_t)(int64_t)H_lrand48();
    a32_errno_out(c);
}
#define H_srand48 srand48
static void s_srand48(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    long a0 = (long)(int32_t)a32cur_w(&k);
    H_srand48(a0);
    a32_errno_out(c);
}
#define H_isblank isblank
static void s_isblank(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_isblank(a0);
    a32_errno_out(c);
}
#define H_toupper toupper
static void s_toupper(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_toupper(a0);
    a32_errno_out(c);
}
#define H_towlower towlower
static void s_towlower(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_towlower(a0);
    a32_errno_out(c);
}
#define H_towupper towupper
static void s_towupper(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_towupper(a0);
    a32_errno_out(c);
}
#define H_iswalpha iswalpha
static void s_iswalpha(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_iswalpha(a0);
    a32_errno_out(c);
}
#define H_iswcntrl iswcntrl
static void s_iswcntrl(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_iswcntrl(a0);
    a32_errno_out(c);
}
#define H_iswdigit iswdigit
static void s_iswdigit(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_iswdigit(a0);
    a32_errno_out(c);
}
#define H_iswprint iswprint
static void s_iswprint(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_iswprint(a0);
    a32_errno_out(c);
}
#define H_iswpunct iswpunct
static void s_iswpunct(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_iswpunct(a0);
    a32_errno_out(c);
}
#define H_iswspace iswspace
static void s_iswspace(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_iswspace(a0);
    a32_errno_out(c);
}
#define H_iswupper iswupper
static void s_iswupper(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_iswupper(a0);
    a32_errno_out(c);
}
#define H_iswxdigit iswxdigit
static void s_iswxdigit(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_iswxdigit(a0);
    a32_errno_out(c);
}
#define H_wctob wctob
static void s_wctob(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t a0 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_wctob(a0);
    a32_errno_out(c);
}
#define H_btowc btowc
static void s_btowc(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_btowc(a0);
    a32_errno_out(c);
}
#define H_putchar putchar
static void s_putchar(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_putchar(a0);
    a32_errno_out(c);
}
#define H_rand rand
static void s_rand(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    c->r[0] = (uint32_t)H_rand();
    a32_errno_out(c);
}
#define H_fchown fchown
static void s_fchown(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int32_t a0 = (int32_t)a32cur_w(&k);
    uint32_t a1 = (uint32_t)a32cur_w(&k);
    uint32_t a2 = (uint32_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_fchown(a0, a1, a2);
    a32_errno_out(c);
}
#define H_strcoll strcoll
static void s_strcoll(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    c->r[0] = (uint32_t)H_strcoll(a0, a1);
    a32_errno_out(c);
}
#define H_strxfrm strxfrm
static void s_strxfrm(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    c->r[0] = (uint32_t)(int64_t)H_strxfrm(a0, a1, a2);
    a32_errno_out(c);
}
#define H_wcscoll wcscoll
static void s_wcscoll(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    c->r[0] = (uint32_t)H_wcscoll(a0, a1);
    a32_errno_out(c);
}
#define H_wcsxfrm wcsxfrm
static void s_wcsxfrm(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    c->r[0] = (uint32_t)(int64_t)H_wcsxfrm(a0, a1, a2);
    a32_errno_out(c);
}
#define H_wmemcmp wmemcmp
static void s_wmemcmp(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    size_t a2 = (size_t)a32cur_w(&k);
    c->r[0] = (uint32_t)H_wmemcmp(a0, a1, a2);
    a32_errno_out(c);
}
#define H_wmemchr wmemchr
static void s_wmemchr(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    uint32_t a1 = (uint32_t)a32cur_w(&k);
    size_t a2 = (size_t)a32cur_w(&k);
    c->r[0] = H_wmemchr(a0, a1, a2) ? g0 : 0;
    a32_errno_out(c);
}
void a32_sys_gen_bind(void) {
    static const struct { const char *n; a32_handler h; } t[] = {
        {"acos", s_acos},
        {"acosf", s_acosf},
        {"acosh", s_acosh},
        {"acoshf", s_acoshf},
        {"asin", s_asin},
        {"asinf", s_asinf},
        {"asinh", s_asinh},
        {"asinhf", s_asinhf},
        {"atan", s_atan},
        {"atan2", s_atan2},
        {"atan2f", s_atan2f},
        {"atanf", s_atanf},
        {"atanh", s_atanh},
        {"atanhf", s_atanhf},
        {"cbrt", s_cbrt},
        {"cbrtf", s_cbrtf},
        {"ceil", s_ceil},
        {"ceilf", s_ceilf},
        {"cos", s_cos},
        {"cosf", s_cosf},
        {"cosh", s_cosh},
        {"coshf", s_coshf},
        {"exp", s_exp},
        {"exp2f", s_exp2f},
        {"expf", s_expf},
        {"floor", s_floor},
        {"floorf", s_floorf},
        {"fma", s_fma},
        {"fmaf", s_fmaf},
        {"fmaxf", s_fmaxf},
        {"fmin", s_fmin},
        {"fminf", s_fminf},
        {"fmod", s_fmod},
        {"fmodf", s_fmodf},
        {"hypot", s_hypot},
        {"ilogb", s_ilogb},
        {"ilogbf", s_ilogbf},
        {"ldexp", s_ldexp},
        {"ldexpf", s_ldexpf},
        {"log", s_log},
        {"log10", s_log10},
        {"log10f", s_log10f},
        {"log2", s_log2},
        {"log2f", s_log2f},
        {"logf", s_logf},
        {"nearbyintf", s_nearbyintf},
        {"pow", s_pow},
        {"powf", s_powf},
        {"rintf", s_rintf},
        {"roundf", s_roundf},
        {"scalbn", s_scalbn},
        {"scalbnf", s_scalbnf},
        {"sin", s_sin},
        {"sinf", s_sinf},
        {"sinh", s_sinh},
        {"sinhf", s_sinhf},
        {"sqrt", s_sqrt},
        {"sqrtf", s_sqrtf},
        {"tan", s_tan},
        {"tanf", s_tanf},
        {"tanh", s_tanh},
        {"tanhf", s_tanhf},
        {"trunc", s_trunc},
        {"truncf", s_truncf},
        {"abs", s_abs},
        {"close", s_close},
        {"read", s_read},
        {"write", s_write},
        {"pread", s_pread},
        {"pwrite", s_pwrite},
        {"pread64", s_pread64},
        {"pwrite64", s_pwrite64},
        {"lseek", s_lseek},
        {"lseek64", s_lseek64},
        {"access", s_access},
        {"chdir", s_chdir},
        {"chmod", s_chmod},
        {"fchmod", s_fchmod},
        {"mkdir", s_mkdir},
        {"rmdir", s_rmdir},
        {"unlink", s_unlink},
        {"rename", s_rename},
        {"remove", s_remove},
        {"link", s_link},
        {"symlink", s_symlink},
        {"readlink", s_readlink},
        {"truncate", s_truncate},
        {"ftruncate", s_ftruncate},
        {"ftruncate64", s_ftruncate64},
        {"fsync", s_fsync},
        {"dup", s_dup},
        {"dup2", s_dup2},
        {"pipe", s_pipe},
        {"isatty", s_isatty},
        {"getcwd", s_getcwd},
        {"sync", s_sync},
        {"flock", s_flock},
        {"creat", s_creat},
        {"open", s_open},
        {"fcntl", s_fcntl},
        {"ioctl", s_ioctl},
        {"poll", s_poll},
        {"mkdtemp", s_mkdtemp},
        {"mkstemp", s_mkstemp},
        {"mkstemps", s_mkstemps},
        {"getpid", s_getpid},
        {"getuid", s_getuid},
        {"geteuid", s_geteuid},
        {"getegid", s_getegid},
        {"kill", s_kill},
        {"raise", s_raise},
        {"sleep", s_sleep},
        {"usleep", s_usleep},
        {"getpagesize", s_getpagesize},
        {"setenv", s_setenv},
        {"unsetenv", s_unsetenv},
        {"gethostname", s_gethostname},
        {"sched_yield", s_sched_yield},
        {"getpriority", s_getpriority},
        {"setpriority", s_setpriority},
        {"setpgid", s_setpgid},
        {"seteuid", s_seteuid},
        {"isalnum", s_isalnum},
        {"isalpha", s_isalpha},
        {"isascii", s_isascii},
        {"isdigit", s_isdigit},
        {"islower", s_islower},
        {"isspace", s_isspace},
        {"isupper", s_isupper},
        {"isxdigit", s_isxdigit},
        {"tolower", s_tolower},
        {"iswlower", s_iswlower},
        {"wcslen", s_wcslen},
        {"wmemcpy", s_wmemcpy},
        {"wmemmove", s_wmemmove},
        {"wmemset", s_wmemset},
        {"strlcpy", s_strlcpy},
        {"atol", s_atol},
        {"socket", s_socket},
        {"listen", s_listen},
        {"shutdown", s_shutdown},
        {"send", s_send},
        {"recv", s_recv},
        {"socketpair", s_socketpair},
        {"bind", s_bind},
        {"connect", s_connect},
        {"accept", s_accept},
        {"getsockname", s_getsockname},
        {"getpeername", s_getpeername},
        {"getsockopt", s_getsockopt},
        {"setsockopt", s_setsockopt},
        {"recvfrom", s_recvfrom},
        {"sendto", s_sendto},
        {"inet_pton", s_inet_pton},
        {"inet_addr", s_inet_addr},
        {"pipe2", s_pipe2},
        {"mknod", s_mknod},
        {"epoll_create", s_epoll_create},
        {"epoll_ctl", s_epoll_ctl},
        {"epoll_wait", s_epoll_wait},
        {"fnmatch", s_fnmatch},
        {"pathconf", s_pathconf},
        {"fpathconf", s_fpathconf},
        {"if_nametoindex", s_if_nametoindex},
        {"lrand48", s_lrand48},
        {"srand48", s_srand48},
        {"isblank", s_isblank},
        {"toupper", s_toupper},
        {"towlower", s_towlower},
        {"towupper", s_towupper},
        {"iswalpha", s_iswalpha},
        {"iswcntrl", s_iswcntrl},
        {"iswdigit", s_iswdigit},
        {"iswprint", s_iswprint},
        {"iswpunct", s_iswpunct},
        {"iswspace", s_iswspace},
        {"iswupper", s_iswupper},
        {"iswxdigit", s_iswxdigit},
        {"wctob", s_wctob},
        {"btowc", s_btowc},
        {"putchar", s_putchar},
        {"rand", s_rand},
        {"fchown", s_fchown},
        {"strcoll", s_strcoll},
        {"strxfrm", s_strxfrm},
        {"wcscoll", s_wcscoll},
        {"wcsxfrm", s_wcsxfrm},
        {"wmemcmp", s_wmemcmp},
        {"wmemchr", s_wmemchr},
    };
    for (size_t i = 0; i < sizeof t / sizeof *t; i++) a32_bind(t[i].n, t[i].h);
}
