// a32: the C library for 32-bit guest code. Each handler takes the guest's arguments (32-bit values, pointers as
// window offsets), does the work on the host, and leaves the result in c->r[0] (and c->r[1] for 64-bit results).
// Memory the guest gets (malloc and friends) comes from a heap inside the window, so its addresses fit in 32 bits.
#include <errno.h>
#include <pthread.h>
#include <stdarg.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include "a32rt.h"

#define ARG(i) a32_arg(c, i)
#define P(a) ((char *)A32_G(c, a))
#define RET(v) (c->r[0] = (uint32_t)(v))
#define RET64(v) do { uint64_t v_ = (uint64_t)(v); c->r[0] = (uint32_t)v_; c->r[1] = (uint32_t)(v_ >> 32); } while (0)

// ---------- heap: size classes of 16..2048 bytes on free lists; bigger blocks from a list of free runs ----------
// Guest addresses HEAP_LO..HEAP_HI. Each block has an 8-byte header before it: size (bytes, incl. header) and a tag.
#define HEAP_LO 0x40000000u
#define HEAP_HI 0xC0000000u
static pthread_mutex_t heap_mu = PTHREAD_MUTEX_INITIALIZER;
static uint32_t heap_top = HEAP_LO, heap_hi = HEAP_HI;
void a32_set_heap_limit(uint32_t hi) { if (hi > HEAP_LO && hi < heap_hi) heap_hi = hi; }   // a window smaller than 4 GB
static uint32_t freelist[8];          // classes: 16 32 64 128 256 512 1024 2048 (payload+header rounded)
struct big { uint32_t at, size; };
static struct big *bigfree; static size_t nbig, capbig;
static int cls(uint32_t n) { int k = 0; uint32_t s = 16; while (s < n) { s <<= 1; k++; } return k; }
static uint32_t bump(uint32_t n, uint32_t align) {
    uint32_t a = (heap_top + 8 + align - 1) & ~(align - 1);
    if ((uint64_t)a + n > heap_hi) return 0;
    heap_top = a + n;
    return a;
}
uint32_t a32_malloc(struct a32ctx *c, uint32_t n) {
    uint32_t total = n + 8, p = 0;
    pthread_mutex_lock(&heap_mu);
    if (total <= 2048) {
        int k = cls(total);
        uint32_t sz = 16u << k;
        if (freelist[k]) { p = freelist[k]; freelist[k] = *(uint32_t *)A32_G(c, p); }
        else { p = bump(sz - 8, 8); }
        if (p) { ((uint32_t *)A32_G(c, p - 8))[0] = sz; ((uint32_t *)A32_G(c, p - 8))[1] = 0xA32A32u; }
    } else {
        uint32_t sz = (total + 4095) & ~4095u;
        for (size_t i = 0; i < nbig; i++) if (bigfree[i].size >= sz) {   // first fit; split the rest off
            p = bigfree[i].at + 8;
            if (bigfree[i].size - sz >= 4096) { bigfree[i].at += sz; bigfree[i].size -= sz; }
            else { sz = bigfree[i].size; bigfree[i] = bigfree[--nbig]; }
            break;
        }
        if (!p) { p = bump(sz - 8, 4096); }
        if (p) { ((uint32_t *)A32_G(c, p - 8))[0] = sz; ((uint32_t *)A32_G(c, p - 8))[1] = 0xA32A32u; }
    }
    pthread_mutex_unlock(&heap_mu);
    if (!p) { static int said; if (said++ < 8) fprintf(stderr, "a32: the guest heap couldn't give %u bytes (%u MB of %u used)\n",
                                                     n, (heap_top - HEAP_LO) >> 20, (heap_hi - HEAP_LO) >> 20); }
    return p;
}
static uint32_t blocksize(struct a32ctx *c, uint32_t p) { return ((uint32_t *)A32_G(c, p - 8))[0]; }
void a32_free(struct a32ctx *c, uint32_t p) {
    if (!p) return;
    uint32_t *h = (uint32_t *)A32_G(c, p - 8);
    if (h[1] == 0xA32A31u) return;                                // an aligned block from memalign: kept (see h_memalign)
    if (h[1] != 0xA32A32u) { fprintf(stderr, "a32: free of a block the guest heap didn't give (%#x)\n", p); return; }
    uint32_t sz = h[0];
    pthread_mutex_lock(&heap_mu);
    if (sz <= 2048) { int k = cls(sz); *(uint32_t *)A32_G(c, p) = freelist[k]; freelist[k] = p; }
    else {
        if (nbig == capbig) { capbig = capbig ? capbig * 2 : 256; bigfree = realloc(bigfree, capbig * sizeof *bigfree); }
        bigfree[nbig++] = (struct big){p - 8, sz};
    }
    pthread_mutex_unlock(&heap_mu);
}
static void h_malloc(struct a32ctx *c) { RET(a32_malloc(c, ARG(0))); }
static void h_free(struct a32ctx *c) { a32_free(c, ARG(0)); }
static void h_calloc(struct a32ctx *c) {
    uint64_t n = (uint64_t)ARG(0) * ARG(1); uint32_t p = n >> 32 ? 0 : a32_malloc(c, (uint32_t)n);
    if (p) memset(P(p), 0, (size_t)n);
    RET(p);
}
static void h_realloc(struct a32ctx *c) {
    uint32_t old = ARG(0), n = ARG(1);
    if (!old) { RET(a32_malloc(c, n)); return; }
    if (!n) { a32_free(c, old); RET(0); return; }
    uint32_t have = blocksize(c, old) - 8;
    if (n <= have) { RET(old); return; }
    uint32_t p = a32_malloc(c, n);
    if (p) { memcpy(P(p), P(old), have); a32_free(c, old); }
    RET(p);
}
static void h_memalign(struct a32ctx *c) {   // memalign(align, n): over-allocate; the block's header stays valid
    uint32_t al = ARG(0), n = ARG(1);
    if (al <= 8) { RET(a32_malloc(c, n)); return; }
    uint32_t p = a32_malloc(c, n + al + 16);
    if (!p) { RET(0); return; }
    if (!(p & (al - 1))) { RET(p); return; }                      // already aligned: the block as it is
    uint32_t q = (p + 8 + al - 1) & ~(al - 1);
    // a fake header before q that frees nothing (the real block stays allocated: small leak, aligned memory is rare)
    ((uint32_t *)A32_G(c, q - 8))[0] = blocksize(c, p) - (q - p); ((uint32_t *)A32_G(c, q - 8))[1] = 0xA32A31u;
    RET(q);
}
static void h_posix_memalign(struct a32ctx *c) {
    struct a32ctx t = *c; t.r[0] = ARG(1); t.r[1] = ARG(2); h_memalign(&t);
    *(uint32_t *)P(ARG(0)) = t.r[0]; RET(t.r[0] ? 0 : ENOMEM);
}
static void h_malloc_usable_size(struct a32ctx *c) { RET(ARG(0) ? blocksize(c, ARG(0)) - 8 : 0); }

// ---------- strings and memory ----------
static void h_memcpy(struct a32ctx *c) { memmove(P(ARG(0)), P(ARG(1)), ARG(2)); RET(ARG(0)); }
static void h_memset(struct a32ctx *c) { memset(P(ARG(0)), (int)ARG(1), ARG(2)); RET(ARG(0)); }
static void h_memcmp(struct a32ctx *c) { RET(memcmp(P(ARG(0)), P(ARG(1)), ARG(2))); }
static void h_memchr(struct a32ctx *c) { char *r = memchr(P(ARG(0)), (int)ARG(1), ARG(2)); RET(r ? (uint32_t)(r - (char *)c->window) : 0); }
static void h_strlen(struct a32ctx *c) { RET(strlen(P(ARG(0)))); }
static void h_strnlen(struct a32ctx *c) { RET(strnlen(P(ARG(0)), ARG(1))); }
static void h_strcmp(struct a32ctx *c) { RET(strcmp(P(ARG(0)), P(ARG(1)))); }
static void h_strncmp(struct a32ctx *c) { RET(strncmp(P(ARG(0)), P(ARG(1)), ARG(2))); }
static void h_strcasecmp(struct a32ctx *c) { RET(strcasecmp(P(ARG(0)), P(ARG(1)))); }
static void h_strncasecmp(struct a32ctx *c) { RET(strncasecmp(P(ARG(0)), P(ARG(1)), ARG(2))); }
static void h_strcpy(struct a32ctx *c) { strcpy(P(ARG(0)), P(ARG(1))); RET(ARG(0)); }
static void h_strncpy(struct a32ctx *c) { strncpy(P(ARG(0)), P(ARG(1)), ARG(2)); RET(ARG(0)); }
static void h_strcat(struct a32ctx *c) { strcat(P(ARG(0)), P(ARG(1))); RET(ARG(0)); }
static void h_strncat(struct a32ctx *c) { strncat(P(ARG(0)), P(ARG(1)), ARG(2)); RET(ARG(0)); }
#define GPTR(r) ((r) ? (uint32_t)((char *)(r) - (char *)c->window) : 0u)
static void h_strchr(struct a32ctx *c) { RET(GPTR(strchr(P(ARG(0)), (int)ARG(1)))); }
static void h_strrchr(struct a32ctx *c) { RET(GPTR(strrchr(P(ARG(0)), (int)ARG(1)))); }
static void h_strstr(struct a32ctx *c) { RET(GPTR(strstr(P(ARG(0)), P(ARG(1))))); }
static void h_strpbrk(struct a32ctx *c) { RET(GPTR(strpbrk(P(ARG(0)), P(ARG(1))))); }
static void h_strspn(struct a32ctx *c) { RET(strspn(P(ARG(0)), P(ARG(1)))); }
static void h_strcspn(struct a32ctx *c) { RET(strcspn(P(ARG(0)), P(ARG(1)))); }
static void h_strdup(struct a32ctx *c) {
    size_t n = strlen(P(ARG(0))) + 1; uint32_t p = a32_malloc(c, (uint32_t)n);
    if (p) memcpy(P(p), P(ARG(0)), n);
    RET(p);
}
static void h_strtol(struct a32ctx *c) {
    char *end; long v = strtol(P(ARG(0)), &end, (int)ARG(2));
    if (ARG(1)) *(uint32_t *)P(ARG(1)) = GPTR(end);
    if (v > 0x7FFFFFFFL) v = 0x7FFFFFFFL; else if (v < -0x80000000L) v = -0x80000000L;   // 32-bit long
    RET(v);
}
static void h_strtoul(struct a32ctx *c) {
    char *end; unsigned long v = strtoul(P(ARG(0)), &end, (int)ARG(2));
    if (ARG(1)) *(uint32_t *)P(ARG(1)) = GPTR(end);
    RET(v > 0xFFFFFFFFul ? 0xFFFFFFFFul : v);
}
static void h_strtoll(struct a32ctx *c) {
    char *end; long long v = strtoll(P(ARG(0)), &end, (int)ARG(2));
    if (ARG(1)) *(uint32_t *)P(ARG(1)) = GPTR(end);
    RET64(v);
}
static void h_strtoull(struct a32ctx *c) {
    char *end; unsigned long long v = strtoull(P(ARG(0)), &end, (int)ARG(2));
    if (ARG(1)) *(uint32_t *)P(ARG(1)) = GPTR(end);
    RET64(v);
}
static void h_strtod(struct a32ctx *c) {
    char *end; double v = strtod(P(ARG(0)), &end);
    if (ARG(1)) *(uint32_t *)P(ARG(1)) = GPTR(end);
    uint64_t u; memcpy(&u, &v, 8); RET64(u);
}
static void h_strtof(struct a32ctx *c) {
    char *end; float v = strtof(P(ARG(0)), &end);
    if (ARG(1)) *(uint32_t *)P(ARG(1)) = GPTR(end);
    uint32_t u; memcpy(&u, &v, 4); RET(u);
}
static void h_atoi(struct a32ctx *c) { RET(atoi(P(ARG(0)))); }
int a32_describe_thread(const void *pc, const unsigned long long *regs, char *out, size_t n);
static void h_abort(struct a32ctx *c) {   // with where the guest was: its return addresses on the guest stack
    char w[1024]; unsigned long long none[32] = {0}; (void)c;
    if (a32_describe_thread(NULL, none, w, sizeof w)) fprintf(stderr, "a32: guest called abort (%s)\n", w);
    else fprintf(stderr, "a32: guest called abort\n");
    abort();
}
static void h_stack_chk_fail(struct a32ctx *c) { (void)c; fprintf(stderr, "a32: guest stack check failed\n"); abort(); }

// ---------- printf family: the format is read on the host, the arguments from the guest's argument list ----------
// next guest argument (32-bit) and 64-bit (aligned to an even slot), from registers r[first..3] then the stack
struct gargs { struct a32ctx *c; int i; uint32_t va; };   // va != 0: a va_list (guest address of the next argument)
static uint32_t ga32(struct gargs *g) {
    if (g->va) { uint32_t v = *(uint32_t *)A32_G(g->c, g->va); g->va += 4; return v; }
    return a32_arg(g->c, g->i++);
}
static uint64_t ga64(struct gargs *g) {
    if (g->va) { g->va = (g->va + 7) & ~7u; uint64_t v = *(uint64_t *)A32_G(g->c, g->va); g->va += 8; return v; }
    if (g->i & 1) g->i++;
    if (g->i == 3) g->i = 4;   // a 64-bit argument never straddles r3 and the stack
    uint64_t lo = a32_arg(g->c, g->i), hi = a32_arg(g->c, g->i + 1);
    g->i += 2;
    return lo | hi << 32;
}
static int gformat(struct a32ctx *c, char *out, size_t cap, const char *f, struct gargs *g) {
    size_t n = 0;
    char spec[64], tmp[512];
    #define PUT(s, len) do { size_t l_ = (len); if (n + l_ < cap) memcpy(out + n, s, l_); else if (n < cap) memcpy(out + n, s, cap - n - (cap > n ? 1 : 0)); n += l_; } while (0)
    while (*f) {
        if (*f != '%') { PUT(f, 1); f++; continue; }
        const char *st = f++;
        if (*f == '%') { PUT("%", 1); f++; continue; }
        while (strchr("-+ #0", *f)) f++;
        int star_w = 0, star_p = 0;
        if (*f == '*') { star_w = 1; f++; } else while (*f >= '0' && *f <= '9') f++;
        if (*f == '.') { f++; if (*f == '*') { star_p = 1; f++; } else while (*f >= '0' && *f <= '9') f++; }
        int ll = 0, h = 0, l = 0, z = 0, j = 0, L = 0;
        for (;;) {
            if (*f == 'l') { if (l) ll = 1; l = 1; f++; }
            else if (*f == 'h') { h++; f++; }
            else if (*f == 'z' || *f == 't') { z = 1; f++; }
            else if (*f == 'j' || *f == 'q') { j = 1; f++; }
            else if (*f == 'L') { L = 1; f++; }
            else break;
        }
        char conv = *f ? *f++ : 0;
        size_t sl = (size_t)(f - st); if (sl >= sizeof spec - 4) sl = sizeof spec - 4;
        // rebuild the spec without length modifiers, then add the host's
        char base[64]; size_t bl = 0;
        for (const char *p = st; p < f - 1 && bl < sizeof base - 4; p++) if (!strchr("lhztjqL", *p)) base[bl++] = *p;
        base[bl] = 0;
        int wv = star_w ? (int)ga32(g) : 0, pv = star_p ? (int)ga32(g) : 0;
        int len = 0;
        switch (conv) {
        case 'd': case 'i': case 'u': case 'x': case 'X': case 'o': case 'c': {
            uint64_t v = (ll || j) ? ga64(g) : ga32(g);
            if (!(ll || j)) {   // 32-bit int/long: widen as the guest meant it
                if (conv == 'd' || conv == 'i') v = (uint64_t)(int64_t)(int32_t)(uint32_t)v;
                if (h == 1) v = (conv == 'd' || conv == 'i') ? (uint64_t)(int64_t)(int16_t)v : (uint16_t)v;
                if (h >= 2) v = (conv == 'd' || conv == 'i') ? (uint64_t)(int64_t)(int8_t)v : (uint8_t)v;
            }
            snprintf(spec, sizeof spec, "%sll%c", base, conv);
            if (conv == 'c') { snprintf(spec, sizeof spec, "%sc", base); }
            if (star_w && star_p) len = conv == 'c' ? snprintf(tmp, sizeof tmp, spec, wv, pv, (int)v) : snprintf(tmp, sizeof tmp, spec, wv, pv, (long long)v);
            else if (star_w || star_p) len = conv == 'c' ? snprintf(tmp, sizeof tmp, spec, star_w ? wv : pv, (int)v) : snprintf(tmp, sizeof tmp, spec, star_w ? wv : pv, (long long)v);
            else len = conv == 'c' ? snprintf(tmp, sizeof tmp, spec, (int)v) : snprintf(tmp, sizeof tmp, spec, (long long)v);
            break; }
        case 'p': {
            uint32_t v = ga32(g); len = snprintf(tmp, sizeof tmp, "0x%x", v); break; }
        case 'f': case 'F': case 'e': case 'E': case 'g': case 'G': case 'a': case 'A': {
            uint64_t u = ga64(g); double d; memcpy(&d, &u, 8);   // long double is double on 32-bit ARM
            snprintf(spec, sizeof spec, "%s%c", base, conv);
            if (star_w && star_p) len = snprintf(tmp, sizeof tmp, spec, wv, pv, d);
            else if (star_w || star_p) len = snprintf(tmp, sizeof tmp, spec, star_w ? wv : pv, d);
            else len = snprintf(tmp, sizeof tmp, spec, d);
            break; }
        case 's': {
            uint32_t a = ga32(g); const char *s = a ? P(a) : "(null)";
            snprintf(spec, sizeof spec, "%ss", base);
            if (star_w && star_p) len = snprintf(tmp, sizeof tmp, spec, wv, pv, s);
            else if (star_w || star_p) len = snprintf(tmp, sizeof tmp, spec, star_w ? wv : pv, s);
            else len = snprintf(tmp, sizeof tmp, spec, s);
            if (len >= (int)sizeof tmp) {   // long string: write it straight
                if (!star_w && !star_p && !strcmp(spec, "%s")) { size_t sl2 = strlen(s); PUT(s, sl2); continue; }
                len = sizeof tmp - 1;
            }
            break; }
        case 'n': { uint32_t a = ga32(g); if (a) *(uint32_t *)P(a) = (uint32_t)n; continue; }
        default: PUT(st, (size_t)(f - st)); continue;
        }
        (void)l; (void)z; (void)L;
        if (len > (int)sizeof tmp - 1) len = sizeof tmp - 1;
        PUT(tmp, (size_t)len);
    }
    if (cap) out[n < cap ? n : cap - 1] = 0;
    return (int)n;
}
// for other files: format with the guest's arguments from argument first_arg on, or from a va_list (first_arg < 0)
uint32_t a32_vformat(struct a32ctx *c, char *out, size_t n, uint32_t fmt, int first_arg, uint32_t va) {
    struct gargs g = {c, first_arg < 0 ? 0 : first_arg, first_arg < 0 ? va : 0};
    return (uint32_t)gformat(c, out, n, P(fmt), &g);
}
static void h_snprintf(struct a32ctx *c) {
    struct gargs g = {c, 3, 0};
    RET(gformat(c, ARG(0) ? P(ARG(0)) : NULL, ARG(1), P(ARG(2)), &g));
}
static void h_vsnprintf(struct a32ctx *c) {
    struct gargs g = {c, 0, ARG(3)};
    RET(gformat(c, ARG(0) ? P(ARG(0)) : NULL, ARG(1), P(ARG(2)), &g));
}
static void h_sprintf(struct a32ctx *c) {
    struct gargs g = {c, 2, 0};
    RET(gformat(c, P(ARG(0)), 1u << 30, P(ARG(1)), &g));
}
static void h_vsprintf(struct a32ctx *c) {
    struct gargs g = {c, 0, ARG(2)};
    RET(gformat(c, P(ARG(0)), 1u << 30, P(ARG(1)), &g));
}
static void h_printf(struct a32ctx *c) {
    char buf[4096]; struct gargs g = {c, 1, 0};
    int n = gformat(c, buf, sizeof buf, P(ARG(0)), &g); fputs(buf, stdout); RET(n);
}
// __android_log_print(prio, tag, fmt, ...) and __android_log_write(prio, tag, text)
static void h_android_log_print(struct a32ctx *c) {
    char buf[4096]; struct gargs g = {c, 3, 0};
    gformat(c, buf, sizeof buf, P(ARG(2)), &g);
    fprintf(stderr, "%c/%s: %s\n", "??VDIWEF"[ARG(0) & 7], ARG(1) ? P(ARG(1)) : "", buf); RET(1);
}
static void h_android_log_vprint(struct a32ctx *c) {
    char buf[4096]; struct gargs g = {c, 0, ARG(3)};
    gformat(c, buf, sizeof buf, P(ARG(2)), &g);
    fprintf(stderr, "%c/%s: %s\n", "??VDIWEF"[ARG(0) & 7], ARG(1) ? P(ARG(1)) : "", buf); RET(1);
}
static void h_android_log_write(struct a32ctx *c) {
    fprintf(stderr, "%c/%s: %s\n", "??VDIWEF"[ARG(0) & 7], ARG(1) ? P(ARG(1)) : "", P(ARG(2))); RET(1);
}

// ---------- time ----------
static void h_time(struct a32ctx *c) { uint32_t t = (uint32_t)time(NULL); if (ARG(0)) *(uint32_t *)P(ARG(0)) = t; RET(t); }
static clockid_t linux_clock(uint32_t c) {   // Linux's clock numbers: Apple's differ (its CLOCK_MONOTONIC is 6)
    switch (c) {
        case 0: case 5: case 8: case 11: return CLOCK_REALTIME;           // realtime, its coarse and alarm forms, TAI
        case 2: return CLOCK_PROCESS_CPUTIME_ID;
        case 3: return CLOCK_THREAD_CPUTIME_ID;
        case 4: return CLOCK_MONOTONIC_RAW;
        default: return CLOCK_MONOTONIC;                                  // monotonic, coarse, boottime, alarm
    }
}
static void h_clock_gettime(struct a32ctx *c) {   // struct timespec on 32-bit ARM: two 32-bit fields
    // Mono stopped on CLOCK_MONOTONIC (1) in the Simulator: on Apple 1 is no clock at all (Flappy Bird, Dec 25)
    struct timespec ts; int r = clock_gettime(linux_clock(ARG(0)), &ts);
    if (r) { *(int32_t *)A32_G(c, c->tp + 2048) = 22; RET(0xFFFFFFFFu); return; }   // errno: A32_ERRNO_AT (a32sys.h)
    uint32_t *o = (uint32_t *)P(ARG(1)); o[0] = (uint32_t)ts.tv_sec; o[1] = (uint32_t)ts.tv_nsec; RET(0);
}
static void h_gettimeofday(struct a32ctx *c) {
    struct timespec ts; clock_gettime(CLOCK_REALTIME, &ts);
    if (ARG(0)) { uint32_t *o = (uint32_t *)P(ARG(0)); o[0] = (uint32_t)ts.tv_sec; o[1] = (uint32_t)(ts.tv_nsec / 1000); }
    RET(0);
}

static const struct { const char *name; a32_handler h; } libc[] = {
    {"malloc", h_malloc}, {"free", h_free}, {"calloc", h_calloc}, {"realloc", h_realloc}, {"memalign", h_memalign},
    {"posix_memalign", h_posix_memalign}, {"malloc_usable_size", h_malloc_usable_size},
    {"memcpy", h_memcpy}, {"memmove", h_memcpy}, {"memset", h_memset}, {"memcmp", h_memcmp}, {"memchr", h_memchr},
    {"__aeabi_memcpy", h_memcpy}, {"__aeabi_memcpy4", h_memcpy}, {"__aeabi_memcpy8", h_memcpy},
    {"__aeabi_memmove", h_memcpy}, {"__aeabi_memmove4", h_memcpy}, {"__aeabi_memmove8", h_memcpy},
    {"__memcpy_chk", h_memcpy}, {"__memmove_chk", h_memcpy}, {"__memset_chk", h_memset},
    {"strlen", h_strlen}, {"strnlen", h_strnlen}, {"__strlen_chk", h_strlen}, {"strcmp", h_strcmp}, {"strncmp", h_strncmp},
    {"strcasecmp", h_strcasecmp}, {"strncasecmp", h_strncasecmp}, {"strcpy", h_strcpy}, {"__strcpy_chk", h_strcpy},
    {"strncpy", h_strncpy}, {"__strncpy_chk", h_strncpy}, {"strcat", h_strcat}, {"__strcat_chk", h_strcat},
    {"strncat", h_strncat}, {"strchr", h_strchr}, {"__strchr_chk", h_strchr}, {"strrchr", h_strrchr},
    {"__strrchr_chk", h_strrchr}, {"strstr", h_strstr}, {"strpbrk", h_strpbrk}, {"strspn", h_strspn},
    {"strcspn", h_strcspn}, {"strdup", h_strdup}, {"strtol", h_strtol}, {"strtoul", h_strtoul}, {"strtoll", h_strtoll},
    {"strtoull", h_strtoull}, {"strtod", h_strtod}, {"strtof", h_strtof}, {"atoi", h_atoi}, {"abort", h_abort},
    {"__stack_chk_fail", h_stack_chk_fail},
    {"snprintf", h_snprintf}, {"vsnprintf", h_vsnprintf}, {"sprintf", h_sprintf}, {"vsprintf", h_vsprintf},
    {"printf", h_printf}, {"__android_log_print", h_android_log_print}, {"__android_log_vprint", h_android_log_vprint},
    {"__android_log_write", h_android_log_write},
    {"time", h_time}, {"clock_gettime", h_clock_gettime}, {"gettimeofday", h_gettimeofday},
};

// ARM run-time ABI: 64-bit integer <-> floating point (softfp: doubles in r0:r1, floats in r0)
static uint64_t A64(struct a32ctx *c) { return c->r[0] | (uint64_t)c->r[1] << 32; }
static double AD(struct a32ctx *c) { uint64_t b = A64(c); double d; memcpy(&d, &b, 8); return d; }
static float AF(struct a32ctx *c) { float f; memcpy(&f, &c->r[0], 4); return f; }
static void RD(struct a32ctx *c, double d) { uint64_t b; memcpy(&b, &d, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32); }
static void RF(struct a32ctx *c, float f) { memcpy(&c->r[0], &f, 4); }
static void h_l2d(struct a32ctx *c) { RD(c, (double)(int64_t)A64(c)); }
static void h_ul2d(struct a32ctx *c) { RD(c, (double)A64(c)); }
static void h_l2f(struct a32ctx *c) { RF(c, (float)(int64_t)A64(c)); }
static void h_ul2f(struct a32ctx *c) { RF(c, (float)A64(c)); }
static int64_t sat_d2l(double d) { return d != d ? 0 : d >= 9.2233720368547758e18 ? INT64_MAX : d <= -9.2233720368547758e18 ? INT64_MIN : (int64_t)d; }
static uint64_t sat_d2ul(double d) { return d != d || d <= 0 ? 0 : d >= 1.8446744073709552e19 ? UINT64_MAX : (uint64_t)d; }
static void h_d2lz(struct a32ctx *c) { RET64(sat_d2l(AD(c))); }
static void h_d2ulz(struct a32ctx *c) { RET64(sat_d2ul(AD(c))); }
static void h_f2lz(struct a32ctx *c) { RET64(sat_d2l(AF(c))); }
static void h_f2ulz(struct a32ctx *c) { RET64(sat_d2ul(AF(c))); }
static const struct { const char *name; a32_handler h; } rtabi[] = {
    {"__aeabi_l2d", h_l2d}, {"__aeabi_ul2d", h_ul2d}, {"__aeabi_l2f", h_l2f}, {"__aeabi_ul2f", h_ul2f},
    {"__aeabi_d2lz", h_d2lz}, {"__aeabi_d2ulz", h_d2ulz}, {"__aeabi_f2lz", h_f2lz}, {"__aeabi_f2ulz", h_f2ulz},
};

void a32_sys_gen_bind(void); void a32_sys_hand_bind(void); void a32_gl_hand_bind(void); void a32_ndk_bind(void); void a32_sys_more_bind(void); void a32_sles_bind(void);
void a32_libc_bind(void) {
    a32_sys_gen_bind();                 // generated system functions first, then the hand-written ones over them
    a32_sys_hand_bind();
    a32_gl_hand_bind();
    a32_ndk_bind();
    a32_sys_more_bind();
    a32_sles_bind();
    for (size_t i = 0; i < sizeof rtabi / sizeof *rtabi; i++) a32_bind(rtabi[i].name, rtabi[i].h);
    for (size_t i = 0; i < sizeof libc / sizeof *libc; i++) a32_bind(libc[i].name, libc[i].h);
    extern void a32_bind_cpuinfo(void);
    a32_bind_cpuinfo();   // over the final open, __open_2, fopen and openat (__open_2 above had replaced its wrapper)
}
