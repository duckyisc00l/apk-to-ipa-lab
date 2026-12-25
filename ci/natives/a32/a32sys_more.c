// a32: the rest of the C library the game libraries import: checked variants, zlib streams (32-bit z_stream turned
// into the host's), scanf (own reader: the guest's pointers are 32-bit), locale and wide-character conversion
// (UTF-8 only, as on Android), user and host lookups (a fixed app user; names resolve through the host),
// I/O vectors, select, statvfs, file times, and the things iOS apps cannot do (processes, extended attributes).
#define _GNU_SOURCE
#include <arpa/inet.h>
#include <ctype.h>
#include <fcntl.h>
#include <errno.h>
#include <math.h>
#include <netdb.h>
#include <pthread.h>
#include <stdint.h>
#include <signal.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/select.h>
#include <sys/socket.h>
#include <sys/stat.h>
#include <sys/statvfs.h>
#include <sys/time.h>
#include <sys/uio.h>
#include <syslog.h>
#include <time.h>
#include <unistd.h>
#include <zlib.h>
#include "a32sys.h"

#define ARG(i) a32_arg(c, i)
#define G(a) ((void *)A32_G(c, a))
#define GP(a) ((a) ? (void *)A32_G(c, a) : NULL)
#define RET(v) (c->r[0] = (uint32_t)(v))
static void seterr(struct a32ctx *c, int e) { *(int32_t *)A32_G(c, c->tp + A32_ERRNO_AT) = e; }
static void ret64(struct a32ctx *c, uint64_t v) { c->r[0] = (uint32_t)v; c->r[1] = (uint32_t)(v >> 32); }
static void retd(struct a32ctx *c, double d) { uint64_t b; memcpy(&b, &d, 8); ret64(c, b); }
uint32_t a32_vformat(struct a32ctx *c, char *out, size_t n, uint32_t fmt, int first_arg, uint32_t va);

// ---------------- checked variants and small ones ----------------
static void h_FD_SET_chk(struct a32ctx *c) { uint32_t fd = ARG(0); ((uint32_t *)G(ARG(1)))[fd / 32] |= 1u << (fd % 32); }
static void h_FD_ISSET_chk(struct a32ctx *c) { uint32_t fd = ARG(0); RET((((uint32_t *)G(ARG(1)))[fd / 32] >> (fd % 32)) & 1); }
static void h_assert2(struct a32ctx *c) {
    fprintf(stderr, "a32: assertion failed: %s (%s:%d, %s)\n", (char *)GP(ARG(3)), (char *)GP(ARG(0)), (int)ARG(1), (char *)GP(ARG(2)));
    abort();
}
static void h_sigrtmin(struct a32ctx *c) { RET(34); }
static void h_sigrtmax(struct a32ctx *c) { RET(64); }
static void h_strlcpy_chk(struct a32ctx *c) {
    char *d = G(ARG(0)); const char *s = G(ARG(1)); uint32_t n = ARG(2);
    size_t l = strlen(s);
    if (n) { size_t k = l < n - 1 ? l : n - 1; memcpy(d, s, k); d[k] = 0; }
    RET(l);
}
static void h_vsnprintf_chk(struct a32ctx *c) {   // (buf, maxlen, flags, buflen, fmt, va_list)
    uint32_t buf = ARG(0), n = ARG(1), fmt = ARG(4), va = ARG(5);
    char *tmp = malloc(n ? n : 1);
    uint32_t r = a32_vformat(c, tmp, n ? n : 1, fmt, -1, va);
    if (n) memcpy(G(buf), tmp, strnlen(tmp, n - 1) + 1);
    free(tmp); RET(r);
}
static void h_vsprintf_chk(struct a32ctx *c) {    // (buf, flags, buflen, fmt, va_list)
    uint32_t buf = ARG(0), n = ARG(2), fmt = ARG(3), va = ARG(4);
    char *tmp = malloc(n ? n : 1);
    uint32_t r = a32_vformat(c, tmp, n ? n : 1, fmt, -1, va);
    if (n) memcpy(G(buf), tmp, strnlen(tmp, n - 1) + 1);
    free(tmp); RET(r);
}
static void h_vasprintf(struct a32ctx *c) {       // (char **out, fmt, va_list)
    char tmp[8192];
    uint32_t n = a32_vformat(c, tmp, sizeof tmp, ARG(1), -1, ARG(2));
    uint32_t g = a32_malloc(c, (uint32_t)strlen(tmp) + 1); strcpy(G(g), tmp);
    *(uint32_t *)G(ARG(0)) = g; RET(n);
}
static void h_open_2(struct a32ctx *c) {          // __open_2(path, flags): open without a mode
#ifdef A32_WITH_LX
    int lxs___open_2(const char *, int);
    int fd = lxs___open_2(G(ARG(0)), (int)ARG(1));
#else
    int fd = open(G(ARG(0)), (int)ARG(1));
#endif
    a32_errno_out(c); RET(fd);
}
static void h_property_read(struct a32ctx *c) {   // (const prop_info *, char *name, char *value): none are found
    if (ARG(1)) *(char *)G(ARG(1)) = 0;
    if (ARG(2)) *(char *)G(ARG(2)) = 0;
    RET(0);
}
// __pthread_cleanup_push(struct cleanup *c, routine, arg) / pop(c, execute): bionic's cleanup record is
// {prev, routine, arg}; the chain is per thread
static _Thread_local uint32_t cleanup_top;
static void h_cleanup_push(struct a32ctx *c) { uint32_t *r = G(ARG(0)); r[0] = cleanup_top; r[1] = ARG(1); r[2] = ARG(2); cleanup_top = ARG(0); }
static void h_cleanup_pop(struct a32ctx *c) {
    uint32_t *r = G(ARG(0)); cleanup_top = r[0];
    if (ARG(1)) { uint32_t a = r[2]; a32_callx(c, r[1], &a, 1); }
}
static void h_openlog(struct a32ctx *c) { }
static void h_closelog(struct a32ctx *c) { }
static void h_syslog(struct a32ctx *c) { char b[2048]; a32_vformat(c, b, sizeof b, ARG(1), 2, 0); fprintf(stderr, "syslog: %s\n", b); }
static void h_vsyslog(struct a32ctx *c) { char b[2048]; a32_vformat(c, b, sizeof b, ARG(1), -1, ARG(2)); fprintf(stderr, "syslog: %s\n", b); }
static void h_psignal(struct a32ctx *c) { fprintf(stderr, "%s: signal %d\n", (char *)GP(ARG(1)), (int)ARG(0)); }

// C++ exception support the unwinder asks of the system (normally libgcc / libc++abi helpers)
static void h_cxa_begin_cleanup(struct a32ctx *c) { RET(1); }
static void h_cxa_call_unexpected(struct a32ctx *c) { fprintf(stderr, "a32: unexpected C++ exception\n"); abort(); }
static void h_cxa_type_match(struct a32ctx *c) {  // (exception object, catch type, is_reference, adjusted ptr): same type_info only
    uint32_t ucb = ARG(0), catch_type = ARG(1);
    // the thrown type is recorded by __cxa_throw in the exception header just before the unwind block
    uint32_t thrown = ucb ? *(uint32_t *)G(ucb - 0x58 + 0x0) : 0;   // __cxa_exception.exceptionType (bionic/libc++abi arm32)
    if (catch_type == 0 || thrown == catch_type) { if (ARG(3)) *(uint32_t *)G(ARG(3)) = ucb + 0x58; RET(1); }   // ctm_succeeded
    else RET(0);                                                                                                  // ctm_failed
}

// ---------------- processes and extended attributes: not on iOS ----------------
static void h_nosys(struct a32ctx *c) { seterr(c, 38); RET(-1); }    // ENOSYS
static void h_notsup(struct a32ctx *c) { seterr(c, 95); RET(-1); }   // EOPNOTSUPP
static void h_system(struct a32ctx *c) { RET(ARG(0) ? -1 : 0); }     // "is there a shell?": no
static void h_settimeofday(struct a32ctx *c) { seterr(c, 1); RET(-1); }   // EPERM

// ---------------- zlib: guest z_stream (14 words) <-> a host z_stream kept per guest stream ----------------
struct gz { uint32_t next_in, avail_in, total_in, next_out, avail_out, total_out, msg, state, zalloc, zfree, opaque, data_type, adler, reserved; };
struct zmap { uint32_t g; z_stream *h; struct zmap *next; };
static struct zmap *zs; static pthread_mutex_t zmu = PTHREAD_MUTEX_INITIALIZER;
static z_stream *zh(uint32_t g, int make) {
    pthread_mutex_lock(&zmu);
    for (struct zmap *m = zs; m; m = m->next) if (m->g == g) { pthread_mutex_unlock(&zmu); return m->h; }
    z_stream *h = NULL;
    if (make) { struct zmap *m = calloc(1, sizeof *m); m->g = g; m->h = h = calloc(1, sizeof *h); m->next = zs; zs = m; }
    pthread_mutex_unlock(&zmu);
    return h;
}
static void zdrop(uint32_t g) {
    pthread_mutex_lock(&zmu);
    for (struct zmap **p = &zs; *p; p = &(*p)->next) if ((*p)->g == g) { struct zmap *m = *p; *p = m->next; free(m->h); free(m); break; }
    pthread_mutex_unlock(&zmu);
}
static void zin(struct a32ctx *c, uint32_t g, z_stream *h) {          // guest -> host before a call
    struct gz *s = G(g);
    h->next_in = s->next_in ? (Bytef *)G(s->next_in) : Z_NULL; h->avail_in = s->avail_in;
    h->next_out = s->next_out ? (Bytef *)G(s->next_out) : Z_NULL; h->avail_out = s->avail_out;
}
static void zout(struct a32ctx *c, uint32_t g, z_stream *h) {         // host -> guest after
    struct gz *s = G(g);
    s->next_in = h->next_in ? (uint32_t)((uint8_t *)h->next_in - c->window) : 0; s->avail_in = h->avail_in; s->total_in = (uint32_t)h->total_in;
    s->next_out = h->next_out ? (uint32_t)((uint8_t *)h->next_out - c->window) : 0; s->avail_out = h->avail_out; s->total_out = (uint32_t)h->total_out;
    s->data_type = (uint32_t)h->data_type; s->adler = (uint32_t)h->adler; s->msg = 0;
}
static void h_inflateInit2_(struct a32ctx *c) { uint32_t g = ARG(0); z_stream *h = zh(g, 1); memset(h, 0, sizeof *h); zin(c, g, h); int r = inflateInit2(h, (int)ARG(1)); zout(c, g, h); RET(r); }
static void h_inflate(struct a32ctx *c) { uint32_t g = ARG(0); z_stream *h = zh(g, 0); if (!h) { RET(Z_STREAM_ERROR); return; } zin(c, g, h); int r = inflate(h, (int)ARG(1)); zout(c, g, h); RET(r); }
static void h_inflateEnd(struct a32ctx *c) { uint32_t g = ARG(0); z_stream *h = zh(g, 0); int r = h ? inflateEnd(h) : Z_STREAM_ERROR; zdrop(g); RET(r); }
static void h_deflateInit2_(struct a32ctx *c) {   // (strm, level, method, windowBits, memLevel, strategy, version, size)
    uint32_t g = ARG(0); z_stream *h = zh(g, 1); memset(h, 0, sizeof *h); zin(c, g, h);
    int r = deflateInit2(h, (int)ARG(1), (int)ARG(2), (int)ARG(3), (int)ARG(4), (int)ARG(5)); zout(c, g, h); RET(r);
}
static void h_deflate(struct a32ctx *c) { uint32_t g = ARG(0); z_stream *h = zh(g, 0); if (!h) { RET(Z_STREAM_ERROR); return; } zin(c, g, h); int r = deflate(h, (int)ARG(1)); zout(c, g, h); RET(r); }
static void h_deflateEnd(struct a32ctx *c) { uint32_t g = ARG(0); z_stream *h = zh(g, 0); int r = h ? deflateEnd(h) : Z_STREAM_ERROR; zdrop(g); RET(r); }
static void h_crc32(struct a32ctx *c) { RET(crc32(ARG(0), GP(ARG(1)), ARG(2))); }
static void h_get_crc_table(struct a32ctx *c) {   // a guest copy of the table
    static uint32_t g; if (!g) { g = a32_malloc(c, 1024); const z_crc_t *t = get_crc_table(); for (int i = 0; i < 256; i++) ((uint32_t *)G(g))[i] = (uint32_t)t[i]; }
    RET(g);
}

// ---------------- scanf: the format read here, results stored through the guest's 32-bit pointers ----------------
struct sargs { struct a32ctx *c; int i; uint32_t va; };
static uint32_t snext(struct sargs *a) {
    if (a->va) { uint32_t v = *(uint32_t *)A32_G(a->c, a->va); a->va += 4; return v; }
    return a32_arg(a->c, a->i++);
}
// in: the input; get/unget over a string or a FILE
struct sin { const char *s; FILE *f; int pos; };
static int sget(struct sin *in) { int ch = in->f ? fgetc(in->f) : (in->s[in->pos] ? (unsigned char)in->s[in->pos] : EOF); if (ch != EOF) in->pos++; else if (!in->f) {} return ch; }
static void sunget(struct sin *in, int ch) { if (ch == EOF) return; in->pos--; if (in->f) ungetc(ch, in->f); }
static int a32_scan(struct a32ctx *c, struct sin *in, const char *f, struct sargs *a) {
    int n = 0, ch = EOF;
    for (; *f; f++) {
        if (isspace((unsigned char)*f)) { while ((ch = sget(in)) != EOF && isspace(ch)) {} sunget(in, ch); continue; }
        if (*f != '%') { ch = sget(in); if (ch != (unsigned char)*f) { sunget(in, ch); return n; } continue; }
        f++;
        if (*f == '%') { ch = sget(in); if (ch != '%') { sunget(in, ch); return n; } continue; }
        int skip = 0, width = 0, len = 0;             // len: -2 hh, -1 h, 1 l, 2 ll / L / j / q
        if (*f == '*') { skip = 1; f++; }
        while (isdigit((unsigned char)*f)) width = width * 10 + (*f++ - '0');
        for (;; f++) {
            if (*f == 'h') len = len == -1 ? -2 : -1;
            else if (*f == 'l') len = len == 1 ? 2 : 1;
            else if (*f == 'L' || *f == 'j' || *f == 'q') len = 2;
            else if (*f == 'z' || *f == 't') len = 0;
            else break;
        }
        char conv = *f;
        if (conv == 'n') { if (!skip) *(int32_t *)A32_G(c, snext(a)) = in->pos; continue; }
        if (conv != 'c' && conv != '[') { while ((ch = sget(in)) != EOF && isspace(ch)) {} sunget(in, ch); }
        if (!width) width = conv == 'c' ? 1 : 1 << 30;
        char buf[512]; int k = 0;
        if (conv == 'c' || conv == 's' || conv == '[') {
            char set[256] = {0}; int neg = 0;
            if (conv == '[') {
                f++; if (*f == '^') { neg = 1; f++; }
                if (*f == ']') { set[']'] = 1; f++; }
                for (; *f && *f != ']'; f++) {
                    if (f[1] == '-' && f[2] && f[2] != ']') { for (int x = (unsigned char)f[0]; x <= (unsigned char)f[2]; x++) set[x] = 1; f += 2; }
                    else set[(unsigned char)*f] = 1;
                }
            }
            uint32_t dst = skip ? 0 : snext(a); int got = 0;
            while (got < width && (ch = sget(in)) != EOF) {
                if (conv == 's' && isspace(ch)) { sunget(in, ch); break; }
                if (conv == '[' && (set[ch] ? neg : !neg)) { sunget(in, ch); break; }
                if (dst) ((char *)A32_G(c, dst))[got] = (char)ch;
                got++;
            }
            if (!got) return n ? n : (ch == EOF ? -1 : n);
            if (dst && conv != 'c') ((char *)A32_G(c, dst))[got] = 0;
            if (!skip) n++;
            continue;
        }
        // numbers: collect the characters that can belong to one, then convert
        while (k < (int)sizeof buf - 1 && k < width && (ch = sget(in)) != EOF) {
            int ok = isxdigit(ch) || ch == '-' || ch == '+' || ch == 'x' || ch == 'X' || ch == '.' ||
                     ((conv == 'f' || conv == 'e' || conv == 'g' || conv == 'a') && (ch == 'e' || ch == 'E' || ch == 'p' || ch == 'P' || ch == 'n' || ch == 'i' || ch == 'N' || ch == 'I'));
            if (!ok || (k && (ch == '-' || ch == '+') && buf[k - 1] != 'e' && buf[k - 1] != 'E' && buf[k - 1] != 'p' && buf[k - 1] != 'P')) { sunget(in, ch); break; }
            if ((conv == 'd' || conv == 'u') && !isdigit(ch) && !(k == 0 && (ch == '-' || ch == '+'))) { sunget(in, ch); break; }
            buf[k++] = (char)ch;
        }
        buf[k] = 0;
        if (!k) return n ? n : (ch == EOF ? -1 : n);
        char *end;
        if (conv == 'f' || conv == 'e' || conv == 'g' || conv == 'a' || conv == 'E' || conv == 'G') {
            double d = strtod(buf, &end);
            int used = (int)(end - buf); for (int x = k - 1; x >= used; x--) sunget(in, (unsigned char)buf[x]);
            if (!used) return n;
            if (!skip) { uint32_t p = snext(a); if (len >= 1) memcpy(A32_G(c, p), &d, 8); else { float fl = (float)d; memcpy(A32_G(c, p), &fl, 4); } n++; }
            continue;
        }
        int base = conv == 'x' || conv == 'X' || conv == 'p' ? 16 : conv == 'o' ? 8 : conv == 'i' ? 0 : 10;
        long long v = (conv == 'u' || conv == 'x' || conv == 'X' || conv == 'o' || conv == 'p') ? (long long)strtoull(buf, &end, base) : strtoll(buf, &end, base);
        int used = (int)(end - buf); for (int x = k - 1; x >= used; x--) sunget(in, (unsigned char)buf[x]);
        if (!used) return n;
        if (!skip) {
            uint32_t p = snext(a);
            if (len == 2) memcpy(A32_G(c, p), &v, 8);
            else if (len == -1) { int16_t s = (int16_t)v; memcpy(A32_G(c, p), &s, 2); }
            else if (len == -2) { int8_t s = (int8_t)v; memcpy(A32_G(c, p), &s, 1); }
            else { int32_t s = (int32_t)v; memcpy(A32_G(c, p), &s, 4); }   // int, long (32-bit), pointer
            n++;
        }
    }
    return n;
}
static void h_sscanf(struct a32ctx *c) { struct sin in = {G(ARG(0)), NULL, 0}; struct sargs a = {c, 2, 0}; RET(a32_scan(c, &in, G(ARG(1)), &a)); }
static void h_vsscanf(struct a32ctx *c) { struct sin in = {G(ARG(0)), NULL, 0}; struct sargs a = {c, 0, ARG(2)}; RET(a32_scan(c, &in, G(ARG(1)), &a)); }
FILE *a32_file(struct a32ctx *c, uint32_t g);                       // a32sys_hand.c
static void h_fscanf(struct a32ctx *c) { FILE *f = a32_file(c, ARG(0)); if (!f) { RET(-1); return; } struct sin in = {NULL, f, 0}; struct sargs a = {c, 2, 0}; RET(a32_scan(c, &in, G(ARG(1)), &a)); }

// ---------------- numbers and strings ----------------
static void h_strtoimax(struct a32ctx *c) { char *e; long long v = strtoll(G(ARG(0)), &e, (int)ARG(2)); if (ARG(1)) *(uint32_t *)G(ARG(1)) = (uint32_t)((uint8_t *)e - c->window); a32_errno_host(c); ret64(c, (uint64_t)v); }
static void h_strtoll_l(struct a32ctx *c) { h_strtoimax(c); }
static void h_strtoull_l(struct a32ctx *c) { char *e; unsigned long long v = strtoull(G(ARG(0)), &e, (int)ARG(2)); if (ARG(1)) *(uint32_t *)G(ARG(1)) = (uint32_t)((uint8_t *)e - c->window); a32_errno_host(c); ret64(c, v); }
static void h_strtold_l(struct a32ctx *c) { char *e; double v = strtod(G(ARG(0)), &e); if (ARG(1)) *(uint32_t *)G(ARG(1)) = (uint32_t)((uint8_t *)e - c->window); retd(c, v); }   // long double is double on 32-bit ARM
static void h_memmem(struct a32ctx *c) {
    const uint8_t *h = G(ARG(0)), *n = G(ARG(2)); uint32_t hl = ARG(1), nl = ARG(3);
    if (!nl) { RET(ARG(0)); return; }
    for (uint32_t i = 0; i + nl <= hl; i++) if (h[i] == n[0] && !memcmp(h + i, n, nl)) { RET(ARG(0) + i); return; }
    RET(0);
}
static void h_memrchr(struct a32ctx *c) { const uint8_t *s = G(ARG(0)); uint32_t n = ARG(2); uint8_t ch = (uint8_t)ARG(1); while (n--) if (s[n] == ch) { RET(ARG(0) + n); return; } RET(0); }
static void h_modf(struct a32ctx *c) {               // (double x, double *ip): x in r0:r1, ip in r2
    uint64_t b = c->r[0] | (uint64_t)c->r[1] << 32; double x, ip; memcpy(&x, &b, 8);
    double fr = modf(x, &ip); memcpy(G(c->r[2]), &ip, 8); retd(c, fr);
}
static void h_modff(struct a32ctx *c) { float x, ip; memcpy(&x, &c->r[0], 4); float fr = modff(x, &ip); memcpy(G(ARG(1)), &ip, 4); memcpy(&c->r[0], &fr, 4); }
static void h_sincos(struct a32ctx *c) {             // (double x, double *s, double *c)
    uint64_t b = c->r[0] | (uint64_t)c->r[1] << 32; double x; memcpy(&x, &b, 8);
    double s = sin(x), co = cos(x); memcpy(G(c->r[2]), &s, 8); memcpy(G(c->r[3]), &co, 8);
}
static void h_sincosf(struct a32ctx *c) { float x; memcpy(&x, &c->r[0], 4); float s = sinf(x), co = cosf(x); memcpy(G(ARG(1)), &s, 4); memcpy(G(ARG(2)), &co, 4); }

// ---------------- locale and wide characters: "C" with UTF-8, as bionic ----------------
static void h_setlocale(struct a32ctx *c) { static uint32_t g; if (!g) { g = a32_malloc(c, 8); strcpy(G(g), "C.UTF-8"); } RET(g); }
static void h_newlocale(struct a32ctx *c) { RET(0x10c0); }        // one locale, a non-zero handle
static void h_freelocale(struct a32ctx *c) { }
static void h_uselocale(struct a32ctx *c) { RET(0x10c0); }
static int utf8_dec(const uint8_t *s, size_t n, uint32_t *wc) {    // bytes used, 0 for NUL, -1 bad, -2 incomplete
    if (!n) return -2;
    uint8_t b = s[0];
    if (b < 0x80) { *wc = b; return b ? 1 : 0; }
    int k = b >= 0xF0 ? 4 : b >= 0xE0 ? 3 : b >= 0xC0 ? 2 : -1;
    if (k < 0 || b >= 0xF8) return -1;
    if ((size_t)k > n) return -2;
    uint32_t v = b & (0x7F >> k);
    for (int i = 1; i < k; i++) { if ((s[i] & 0xC0) != 0x80) return -1; v = v << 6 | (s[i] & 0x3F); }
    *wc = v; return k;
}
static int utf8_enc(uint32_t wc, uint8_t *o) {
    if (wc < 0x80) { o[0] = (uint8_t)wc; return 1; }
    if (wc < 0x800) { o[0] = 0xC0 | wc >> 6; o[1] = 0x80 | (wc & 0x3F); return 2; }
    if (wc < 0x10000) { o[0] = 0xE0 | wc >> 12; o[1] = 0x80 | (wc >> 6 & 0x3F); o[2] = 0x80 | (wc & 0x3F); return 3; }
    if (wc < 0x110000) { o[0] = 0xF0 | wc >> 18; o[1] = 0x80 | (wc >> 12 & 0x3F); o[2] = 0x80 | (wc >> 6 & 0x3F); o[3] = 0x80 | (wc & 0x3F); return 4; }
    return -1;
}
static void h_mbrtowc(struct a32ctx *c) {             // (wchar_t *, const char *, size_t, mbstate_t *)
    if (!ARG(1)) { RET(0); return; }
    uint32_t wc; int k = utf8_dec(G(ARG(1)), ARG(2), &wc);
    if (k == -1) { seterr(c, 84); RET(0xFFFFFFFFu); return; }      // EILSEQ
    if (k == -2) { RET(0xFFFFFFFEu); return; }
    if (ARG(0)) *(uint32_t *)G(ARG(0)) = wc;
    RET(k);
}
static void h_mbrlen(struct a32ctx *c) { uint32_t wc; int k = utf8_dec(G(ARG(0)), ARG(1), &wc); RET(k == -1 ? 0xFFFFFFFFu : k == -2 ? 0xFFFFFFFEu : (uint32_t)k); }
static void h_mbtowc(struct a32ctx *c) {
    if (!ARG(1)) { RET(0); return; }
    uint32_t wc; int k = utf8_dec(G(ARG(1)), ARG(2), &wc);
    if (k < 0) { seterr(c, 84); RET(-1); return; }
    if (ARG(0)) *(uint32_t *)G(ARG(0)) = wc;
    RET(k);
}
static void h_wcrtomb(struct a32ctx *c) { uint8_t b[4]; if (!ARG(0)) { RET(1); return; } int k = utf8_enc(ARG(1), b); if (k < 0) { seterr(c, 84); RET(0xFFFFFFFFu); return; } memcpy(G(ARG(0)), b, (size_t)k); RET(k); }
static void h_mbsrtowcs_n(struct a32ctx *c, uint32_t dst, uint32_t srcp, uint32_t nms, uint32_t len) {
    uint32_t src = *(uint32_t *)G(srcp), n = 0;
    const uint8_t *s = G(src); size_t used = 0;
    while (n < len || !dst) {
        uint32_t wc; int k = utf8_dec(s + used, nms - used, &wc);
        if (k == -1) { seterr(c, 84); RET(0xFFFFFFFFu); return; }
        if (k == -2) break;
        if (k == 0) { if (dst) { ((uint32_t *)G(dst))[n] = 0; *(uint32_t *)G(srcp) = 0; } RET(n); return; }
        if (dst) ((uint32_t *)G(dst))[n] = wc;
        used += (size_t)k; n++;
    }
    if (dst) *(uint32_t *)G(srcp) = src + (uint32_t)used;
    RET(n);
}
static void h_mbsrtowcs(struct a32ctx *c) { h_mbsrtowcs_n(c, ARG(0), ARG(1), 0xFFFFFFFFu, ARG(2)); }
static void h_mbsnrtowcs(struct a32ctx *c) { h_mbsrtowcs_n(c, ARG(0), ARG(1), ARG(2), ARG(3)); }
static void h_wcsnrtombs(struct a32ctx *c) {          // (char *dst, const wchar_t **src, size_t nwc, size_t len, mbstate_t *)
    uint32_t dst = ARG(0), srcp = ARG(1), nwc = ARG(2), len = ARG(3);
    uint32_t src = *(uint32_t *)G(srcp), n = 0, i;
    for (i = 0; i < nwc; i++) {
        uint32_t wc = ((uint32_t *)G(src))[i]; uint8_t b[4];
        if (!wc) { if (dst) { if (n < len) ((uint8_t *)G(dst))[n] = 0; *(uint32_t *)G(srcp) = 0; } RET(n); return; }
        int k = utf8_enc(wc, b);
        if (k < 0) { seterr(c, 84); RET(0xFFFFFFFFu); return; }
        if (dst && n + (uint32_t)k > len) break;
        if (dst) memcpy((uint8_t *)G(dst) + n, b, (size_t)k);
        n += (uint32_t)k;
    }
    if (dst) *(uint32_t *)G(srcp) = src + 4 * i;
    RET(n);
}

// ---------------- users, groups, hosts ----------------
// one app user. passwd (bionic 32-bit): name, passwd, uid, gid, dir, shell; group: name, passwd, gid, mem
static uint32_t gstr(struct a32ctx *c, const char *s) { uint32_t g = a32_malloc(c, (uint32_t)strlen(s) + 1); strcpy(G(g), s); return g; }
static void fill_pw(struct a32ctx *c, uint32_t *o) { o[0] = gstr(c, "u0_a100"); o[1] = gstr(c, ""); o[2] = 10100; o[3] = 10100; o[4] = gstr(c, "/data"); o[5] = gstr(c, "/system/bin/sh"); }
static void h_getpwuid(struct a32ctx *c) { static uint32_t g; if (!g) { g = a32_malloc(c, 24); fill_pw(c, G(g)); } RET(g); }
static void h_getpwuid_r(struct a32ctx *c) {          // (uid, struct passwd *, char *buf, size_t, struct passwd **result)
    uint32_t pw = ARG(1); h_getpwuid(c); memcpy(G(pw), G(c->r[0]), 24); *(uint32_t *)G(ARG(4)) = pw; RET(0);
}
static void h_getgrgid(struct a32ctx *c) { static uint32_t g; if (!g) { g = a32_malloc(c, 16); uint32_t *o = G(g); o[0] = gstr(c, "u0_a100"); o[1] = gstr(c, ""); o[2] = 10100; o[3] = 0; } RET(g); }
static void h_getresuid(struct a32ctx *c) { for (int i = 0; i < 3; i++) if (ARG(i)) *(uint32_t *)G(ARG(i)) = 10100; RET(0); }
static void h_setid(struct a32ctx *c) { seterr(c, 1); RET(-1); }
static void h_getprotobyname(struct a32ctx *c) { RET(0); }
// getaddrinfo: the host resolves; the answer is rebuilt as bionic's 32-bit addrinfo:
// flags, family, socktype, protocol, addrlen, canonname, addr, next (32 bytes)
static void h_getaddrinfo(struct a32ctx *c) {
    struct addrinfo hints, *res = NULL, *hp = NULL;
    if (ARG(2)) { int32_t *h = G(ARG(2)); memset(&hints, 0, sizeof hints); hints.ai_flags = (h[0] & 0x7) | (h[0] & 0x8 ? AI_NUMERICSERV : 0) | (h[0] & 0x400 ? AI_ADDRCONFIG : 0); hints.ai_family = h[1] == 10 ? AF_INET6 : h[1]; hints.ai_socktype = h[2]; hints.ai_protocol = h[3]; hp = &hints; }
    int r = getaddrinfo(GP(ARG(0)), GP(ARG(1)), hp, &res);
    if (r) { RET(r == EAI_NONAME ? 8 : 4); return; }                // Android's EAI_NONAME / EAI_FAIL
    uint32_t first = 0, *prevnext = &first;
    for (struct addrinfo *a = res; a; a = a->ai_next) {
        uint32_t g = a32_malloc(c, 32 + 28); uint32_t *o = G(g); memset(o, 0, 32 + 28);
        o[0] = (uint32_t)a->ai_flags; o[1] = a->ai_family == AF_INET6 ? 10 : (uint32_t)a->ai_family; o[2] = (uint32_t)a->ai_socktype;
        o[3] = (uint32_t)a->ai_protocol; o[4] = (uint32_t)a->ai_addrlen;
        uint8_t *sa = (uint8_t *)o + 32; memcpy(sa, a->ai_addr, a->ai_addrlen < 28 ? a->ai_addrlen : 28);
#ifdef __APPLE__
        sa[0] = (uint8_t)o[1]; sa[1] = 0;                            // BSD sockaddr: len, family -> Linux: family (16-bit)
#endif
        o[6] = g + 32;
        *prevnext = g; prevnext = &o[7];
    }
    freeaddrinfo(res);
    *(uint32_t *)G(ARG(3)) = first;
    RET(0);
}
static void h_freeaddrinfo(struct a32ctx *c) { uint32_t g = ARG(0); while (g) { uint32_t n = ((uint32_t *)G(g))[7]; a32_free(c, g); g = n; } }
static void h_gai_strerror(struct a32ctx *c) { static uint32_t g; if (!g) { g = a32_malloc(c, 32); strcpy(G(g), "name lookup failed"); } RET(g); }
static void h_gethostbyname(struct a32ctx *c) { seterr(c, 2); RET(0); }   // callers fall back to getaddrinfo
static void h_getnameinfo(struct a32ctx *c) {         // numeric only: enough for logging and local addresses
    uint8_t *sa = G(ARG(0)); uint32_t hb = ARG(2), hl = ARG(3), sb = ARG(4), sl = ARG(5);
    uint16_t fam; memcpy(&fam, sa, 2);
    char h[64] = "", s[16] = "";
    if (fam == 2) { snprintf(h, sizeof h, "%u.%u.%u.%u", sa[4], sa[5], sa[6], sa[7]); snprintf(s, sizeof s, "%u", sa[2] << 8 | sa[3]); }
    else if (fam == 10) { struct in6_addr a; memcpy(&a, sa + 8, 16); inet_ntop(AF_INET6, &a, h, sizeof h); snprintf(s, sizeof s, "%u", sa[2] << 8 | sa[3]); }
    else { RET(6); return; }                                         // EAI_FAMILY
    if (hb && hl) snprintf(G(hb), hl, "%s", h);
    if (sb && sl) snprintf(G(sb), sl, "%s", s);
    RET(0);
}
static void h_inet_ntop(struct a32ctx *c) {           // (af, src, dst, size): Android's AF_INET6 is 10
    int af = (int)ARG(0) == 10 ? AF_INET6 : (int)ARG(0);
    const char *r = inet_ntop(af, G(ARG(1)), G(ARG(2)), ARG(3));
    RET(r ? ARG(2) : 0);
}

// ---------------- I/O vectors, select, statvfs, file times ----------------
static struct iovec *iov_in(struct a32ctx *c, uint32_t g, int n) {
    struct iovec *v = calloc((size_t)(n > 0 ? n : 1), sizeof *v);
    for (int i = 0; i < n; i++) { uint32_t *e = G(g + 8u * (uint32_t)i); v[i].iov_base = e[0] ? G(e[0]) : NULL; v[i].iov_len = e[1]; }
    return v;
}
static void h_readv(struct a32ctx *c) { int n = (int)ARG(2); struct iovec *v = iov_in(c, ARG(1), n); long r = readv((int)ARG(0), v, n); free(v); a32_errno_host(c); RET(r); }
static void h_writev(struct a32ctx *c) { int n = (int)ARG(2); struct iovec *v = iov_in(c, ARG(1), n); long r = writev((int)ARG(0), v, n); free(v); a32_errno_host(c); RET(r); }
// msghdr (bionic 32-bit): name, namelen, iov, iovlen, control, controllen, flags
static void msg_io(struct a32ctx *c, int send) {   // the name, if any, is an Android sockaddr: turned into the host's
    uint32_t *m = G(ARG(1));
    struct msghdr h; memset(&h, 0, sizeof h);
    uint8_t sa[128]; uint32_t sl = m[1] < sizeof sa ? m[1] : sizeof sa;
    if (m[0]) { memcpy(sa, G(m[0]), sl);
#ifdef __APPLE__
        uint16_t fam; memcpy(&fam, sa, 2); sa[0] = (uint8_t)sl; sa[1] = fam == 10 ? AF_INET6 : (uint8_t)fam;
#endif
    }
    h.msg_name = m[0] ? sa : NULL; h.msg_namelen = sl; h.msg_iov = iov_in(c, m[2], (int)m[3]); h.msg_iovlen = (int)m[3];
    long r = send ? sendmsg((int)ARG(0), &h, (int)ARG(2)) : recvmsg((int)ARG(0), &h, (int)ARG(2));   // no control data
    free(h.msg_iov);
    if (!send && r >= 0) {
        if (m[0]) {
#ifdef __APPLE__
            uint16_t fam = sa[1] == AF_INET6 ? 10 : sa[1]; memcpy(sa, &fam, 2);
#endif
            memcpy(G(m[0]), sa, h.msg_namelen < m[1] ? h.msg_namelen : m[1]);
        }
        m[1] = h.msg_namelen; m[5] = 0; m[6] = (uint32_t)h.msg_flags;
    }
    a32_errno_host(c); RET(r);
}
static void h_sendmsg(struct a32ctx *c) { msg_io(c, 1); }
static void h_recvmsg(struct a32ctx *c) { msg_io(c, 0); }
static void h_select(struct a32ctx *c) {              // fd_set is 128 bytes in both; timeval: two 32-bit fields in the guest
    struct timeval tv, *tp = NULL;
    if (ARG(4)) { int32_t *t = G(ARG(4)); tv.tv_sec = t[0]; tv.tv_usec = t[1]; tp = &tv; }
    int r = select((int)ARG(0), GP(ARG(1)), GP(ARG(2)), GP(ARG(3)), tp);
    if (tp) { int32_t *t = G(ARG(4)); t[0] = (int32_t)tv.tv_sec; t[1] = (int32_t)tv.tv_usec; }
    a32_errno_host(c); RET(r);
}
static void h_sendfile(struct a32ctx *c) {            // (out, in, off_t *offset, count): copied through a buffer
    int out = (int)ARG(0), in = (int)ARG(1); uint32_t offp = ARG(2), n = ARG(3);
    char buf[65536]; uint32_t done = 0;
    int64_t off = offp ? *(int32_t *)G(offp) : -1;
    while (done < n) {
        size_t want = n - done < sizeof buf ? n - done : sizeof buf;
        ssize_t r = off >= 0 ? pread(in, buf, want, off + done) : read(in, buf, want);
        if (r <= 0) break;
        ssize_t w = write(out, buf, (size_t)r);
        if (w <= 0) break;
        done += (uint32_t)w;
    }
    if (offp) *(int32_t *)G(offp) = (int32_t)(off + done);
    RET(done);
}
// statvfs (bionic 32-bit): bsize, frsize, blocks(u64), bfree(u64), bavail(u64), files(u64), ffree(u64), favail(u64),
// fsid, flag, namemax (+ spare): 72 bytes
static void vfs_out(struct a32ctx *c, const struct statvfs *s, uint32_t g) {
    uint8_t *o = G(g); memset(o, 0, 96);
    uint32_t w[2] = {(uint32_t)s->f_bsize, (uint32_t)s->f_frsize}; memcpy(o, w, 8);
    uint64_t q[6] = {s->f_blocks, s->f_bfree, s->f_bavail, s->f_files, s->f_ffree, s->f_favail}; memcpy(o + 8, q, 48);
    uint32_t t[3] = {(uint32_t)s->f_fsid, (uint32_t)s->f_flag, (uint32_t)s->f_namemax}; memcpy(o + 56, t, 12);
}
static void h_statvfs(struct a32ctx *c) { struct statvfs s; char pb[1024]; int r = statvfs(A32_PATH(c, ARG(0), pb), &s); a32_errno_host(c); if (!r) vfs_out(c, &s, ARG(1)); RET(r); }
static void h_fstatvfs(struct a32ctx *c) { struct statvfs s; int r = fstatvfs((int)ARG(0), &s); a32_errno_host(c); if (!r) vfs_out(c, &s, ARG(1)); RET(r); }
static void h_statfs(struct a32ctx *c) {              // statfs (bionic 32-bit, 84 bytes): type, bsize, blocks(u64)...
    char pb[1024]; struct statvfs s; int r = statvfs(A32_PATH(c, ARG(0), pb), &s); a32_errno_host(c);
    if (!r) {
        uint8_t *o = G(ARG(1)); memset(o, 0, 84);
        uint32_t w[2] = {0xEF53, (uint32_t)s.f_bsize}; memcpy(o, w, 8);
        uint64_t q[5] = {s.f_blocks, s.f_bfree, s.f_bavail, s.f_files, s.f_ffree}; memcpy(o + 8, q, 40);
        uint32_t t[3] = {(uint32_t)s.f_fsid, 0, (uint32_t)s.f_namemax}; memcpy(o + 48, t, 12);
    }
    RET(r);
}
static void ts_in(struct a32ctx *c, uint32_t g, struct timespec *t) { int32_t *v = G(g); t[0].tv_sec = v[0]; t[0].tv_nsec = v[1]; t[1].tv_sec = v[2]; t[1].tv_nsec = v[3]; }
static void h_utimensat(struct a32ctx *c) { struct timespec t[2]; if (ARG(2)) ts_in(c, ARG(2), t); char pb[1024]; int r = utimensat((int)ARG(0) == -100 ? AT_FDCWD : (int)ARG(0), A32_PATH(c, ARG(1), pb), ARG(2) ? t : NULL, 0); a32_errno_host(c); RET(r); }
static void h_futimens(struct a32ctx *c) { struct timespec t[2]; if (ARG(1)) ts_in(c, ARG(1), t); int r = futimens((int)ARG(0), ARG(1) ? t : NULL); a32_errno_host(c); RET(r); }
static void h_utimes(struct a32ctx *c) { struct timeval t[2]; if (ARG(1)) { int32_t *v = G(ARG(1)); t[0].tv_sec = v[0]; t[0].tv_usec = v[1]; t[1].tv_sec = v[2]; t[1].tv_usec = v[3]; } char pb[1024]; int r = utimes(A32_PATH(c, ARG(0), pb), ARG(1) ? t : NULL); a32_errno_host(c); RET(r); }
static void h_utime(struct a32ctx *c) { struct timeval t[2]; if (ARG(1)) { int32_t *v = G(ARG(1)); t[0].tv_sec = v[0]; t[0].tv_usec = 0; t[1].tv_sec = v[1]; t[1].tv_usec = 0; } char pb[1024]; int r = utimes(A32_PATH(c, ARG(0), pb), ARG(1) ? t : NULL); a32_errno_host(c); RET(r); }
static void h_ttyname_r(struct a32ctx *c) { RET(25); }              // ENOTTY

void a32_sys_more2_bind(void);
// raise() of a fault signal says where in the 32-bit code it came from before the signal goes (Flappy Bird raised SIGFPE,
// libgcc's division-by-zero hook, from deep inside Unity, Dec 25)
int a32_describe_thread(const void *pc, const unsigned long long *regs, char *out, size_t n);
static void h_raise(struct a32ctx *c) {
    int sig = (int)ARG(0);
    if (sig == 4 || sig == 6 || sig == 7 || sig == 8 || sig == 11) {
        char b[1024]; unsigned long long none[16] = {0};
        if (a32_describe_thread(NULL, none, b, sizeof b)) fprintf(stderr, "a32: raise(%d) %s\n", sig, b);
        fflush(stderr);
    }
    RET((uint32_t)raise(sig));
}
// what a 32-bit process reads about its CPU. An arm64 kernel shows a 32-bit process the 32-bit feature names (vfp, neon,
// ...); the host (or the 64-bit shim) shows arm64's (fp, asimd), and Unity's CPU check, which FMOD relies on, then found
// no NEON and FMOD stopped (Flappy Bird, Dec 25). Opens of /proc/cpuinfo go to a file written once with ARMv7's view
static char fake_cpuinfo[512];
static pthread_once_t cpuinfo_once = PTHREAD_ONCE_INIT;
static void write_cpuinfo(void) {
    const char *tmp = getenv("TMPDIR"); char p[480];
    snprintf(p, sizeof p, "%s/a32-cpuinfo-%d", tmp && *tmp ? tmp : "/tmp", (int)getpid());
    FILE *f = fopen(p, "w"); if (!f) return;
    long n = sysconf(_SC_NPROCESSORS_ONLN); if (n < 1) n = 1; if (n > 8) n = 8;
    for (long k = 0; k < n; k++)
        fprintf(f, "processor\t: %ld\nBogoMIPS\t: 38.40\nFeatures\t: half thumb fastmult vfp edsp neon vfpv3 tls vfpv4 idiva idivt "
                   "lpae evtstrm aes pmull sha1 sha2 crc32\nCPU implementer\t: 0x41\nCPU architecture: 7\nCPU variant\t: 0x0\n"
                   "CPU part\t: 0xd05\nCPU revision\t: 0\n\n", k);
    fprintf(f, "Hardware\t: Apple\nRevision\t: 0000\nSerial\t\t: 0000000000000000\n");
    fclose(f); snprintf(fake_cpuinfo, sizeof fake_cpuinfo, "%s", p);
}
static uint32_t cpuinfo_guest(struct a32ctx *c) {   // the file's path, copied once into the guest
    static uint32_t g;
    pthread_once(&cpuinfo_once, write_cpuinfo);
    if (!g && fake_cpuinfo[0]) { uint32_t n = (uint32_t)strlen(fake_cpuinfo) + 1, t = a32_malloc(c, n); if (t) { memcpy(A32_G(c, t), fake_cpuinfo, n); g = t; } }
    return g;
}
static a32_handler o_open, o_open2, o_fopen, o_openat;
static int is_cpuinfo(struct a32ctx *c, uint32_t p) {
    if (!p) return 0;
    const char *s = (const char *)A32_G(c, p);
    if (strstr(s, "cpuinfo") && !strstr(s, "cpufreq")) {   // once: what was asked for, and what it was sent to
        static int told; if (told++ < 3) fprintf(stderr, "a32: open of %s -> %s\n", s, !strcmp(s, "/proc/cpuinfo") && fake_cpuinfo[0] ? fake_cpuinfo : "(as asked)");
    }
    return !strcmp(s, "/proc/cpuinfo");
}
static void w_open(struct a32ctx *c) { uint32_t g; if (is_cpuinfo(c, c->r[0]) && (g = cpuinfo_guest(c))) c->r[0] = g; o_open(c); }
static void w_open2(struct a32ctx *c) { uint32_t g; if (is_cpuinfo(c, c->r[0]) && (g = cpuinfo_guest(c))) c->r[0] = g; o_open2(c); }
static void w_fopen(struct a32ctx *c) { uint32_t g; if (is_cpuinfo(c, c->r[0]) && (g = cpuinfo_guest(c))) c->r[0] = g; o_fopen(c); }
static void w_openat(struct a32ctx *c) { uint32_t g; if (is_cpuinfo(c, c->r[1]) && (g = cpuinfo_guest(c))) c->r[1] = g; o_openat(c); }
void a32_bind_cpuinfo(void) {   // last of all binds (a32libc.c): it wraps whatever open/fopen ended up bound

    pthread_once(&cpuinfo_once, write_cpuinfo);   // written now, so is_cpuinfo can name it
    if ((o_open = a32_bound("open"))) a32_bind("open", w_open);
    if ((o_open2 = a32_bound("__open_2"))) a32_bind("__open_2", w_open2);
    if ((o_fopen = a32_bound("fopen"))) a32_bind("fopen", w_fopen);
    if ((o_openat = a32_bound("openat"))) a32_bind("openat", w_openat);
}
void a32_sys_more_bind(void) {
    a32_bind("raise", h_raise);
    a32_sys_more2_bind();
    static const struct { const char *n; a32_handler h; } t[] = {
        {"__FD_SET_chk", h_FD_SET_chk}, {"__FD_ISSET_chk", h_FD_ISSET_chk}, {"__assert2", h_assert2},
        {"__libc_current_sigrtmin", h_sigrtmin}, {"__libc_current_sigrtmax", h_sigrtmax}, {"__strlcpy_chk", h_strlcpy_chk},
        {"__vsnprintf_chk", h_vsnprintf_chk}, {"__vsprintf_chk", h_vsprintf_chk}, {"vasprintf", h_vasprintf},
        {"__open_2", h_open_2}, {"__system_property_read", h_property_read},
        {"__pthread_cleanup_push", h_cleanup_push}, {"__pthread_cleanup_pop", h_cleanup_pop},
        {"openlog", h_openlog}, {"closelog", h_closelog}, {"syslog", h_syslog}, {"vsyslog", h_vsyslog}, {"psignal", h_psignal},
        {"__cxa_begin_cleanup", h_cxa_begin_cleanup}, {"__cxa_call_unexpected", h_cxa_call_unexpected},
        {"__cxa_type_match", h_cxa_type_match},
        {"fork", h_nosys}, {"execl", h_nosys}, {"execv", h_nosys}, {"execve", h_nosys}, {"execvp", h_nosys}, {"waitpid", h_nosys},
        {"system", h_system}, {"inotify_init", h_nosys}, {"inotify_add_watch", h_nosys}, {"inotify_rm_watch", h_nosys},
        {"getxattr", h_notsup}, {"lgetxattr", h_notsup}, {"fgetxattr", h_notsup}, {"setxattr", h_notsup}, {"lsetxattr", h_notsup},
        {"fsetxattr", h_notsup}, {"listxattr", h_notsup}, {"llistxattr", h_notsup}, {"flistxattr", h_notsup},
        {"removexattr", h_notsup}, {"lremovexattr", h_notsup}, {"fremovexattr", h_notsup}, {"settimeofday", h_settimeofday},
        {"inflateInit2_", h_inflateInit2_}, {"inflate", h_inflate}, {"inflateEnd", h_inflateEnd},
        {"deflateInit2_", h_deflateInit2_}, {"deflate", h_deflate}, {"deflateEnd", h_deflateEnd},
        {"crc32", h_crc32}, {"get_crc_table", h_get_crc_table},
        {"sscanf", h_sscanf}, {"vsscanf", h_vsscanf}, {"fscanf", h_fscanf},
        {"strtoimax", h_strtoimax}, {"strtoll_l", h_strtoll_l}, {"strtoull_l", h_strtoull_l}, {"strtold_l", h_strtold_l},
        {"memmem", h_memmem}, {"memrchr", h_memrchr}, {"modf", h_modf}, {"modff", h_modff}, {"sincos", h_sincos}, {"sincosf", h_sincosf},
        {"setlocale", h_setlocale}, {"newlocale", h_newlocale}, {"freelocale", h_freelocale}, {"uselocale", h_uselocale},
        {"mbrtowc", h_mbrtowc}, {"mbrlen", h_mbrlen}, {"mbtowc", h_mbtowc}, {"wcrtomb", h_wcrtomb}, {"mbsrtowcs", h_mbsrtowcs},
        {"mbsnrtowcs", h_mbsnrtowcs}, {"wcsnrtombs", h_wcsnrtombs},
        {"getpwuid", h_getpwuid}, {"getpwnam", h_getpwuid}, {"getpwuid_r", h_getpwuid_r}, {"getgrgid", h_getgrgid},
        {"getgrnam", h_getgrgid}, {"getresuid", h_getresuid}, {"setresuid", h_setid}, {"setgroups", h_setid},
        {"getprotobyname", h_getprotobyname}, {"getaddrinfo", h_getaddrinfo}, {"freeaddrinfo", h_freeaddrinfo},
        {"gai_strerror", h_gai_strerror}, {"gethostbyname", h_gethostbyname}, {"gethostbyaddr", h_gethostbyname},
        {"getnameinfo", h_getnameinfo}, {"inet_ntop", h_inet_ntop},
        {"readv", h_readv}, {"writev", h_writev}, {"sendmsg", h_sendmsg}, {"recvmsg", h_recvmsg}, {"select", h_select},
        {"sendfile", h_sendfile}, {"statvfs", h_statvfs}, {"fstatvfs", h_fstatvfs}, {"statfs", h_statfs},
        {"utimensat", h_utimensat}, {"futimens", h_futimens}, {"utimes", h_utimes}, {"utime", h_utime}, {"ttyname_r", h_ttyname_r},
    };
    for (size_t i = 0; i < sizeof t / sizeof *t; i++) a32_bind(t[i].n, t[i].h);
}

// ---------------- the last ones Mono and Unity's 32-bit libraries import ----------------
static void h_log_buf_write(struct a32ctx *c) {       // (buffer id, priority, tag, text)
    fprintf(stderr, "%s: %s\n", ARG(2) ? (char *)G(ARG(2)) : "", ARG(3) ? (char *)G(ARG(3)) : ""); RET(1);
}
static void h_property_set(struct a32ctx *c) { RET(-1); }   // apps can't set system properties
static void h_asctime(struct a32ctx *c) {             // struct tm (bionic 32-bit: 9 ints first) -> the guest's static buffer
    static const char *wd[] = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"}, *mo[] = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    static uint32_t g; if (!g) g = a32_malloc(c, 80);
    int32_t *t = G(ARG(0));
    snprintf(G(g), 80, "%.3s %.3s%3d %.2d:%.2d:%.2d %d\n", wd[(unsigned)t[6] % 7], mo[(unsigned)t[4] % 12], t[3], t[2], t[1], t[0], 1900 + t[5]);
    RET(g);
}
static void h_atof(struct a32ctx *c) { retd(c, atof(G(ARG(0)))); }
static void h_frexp(struct a32ctx *c) {               // (double, int *)
    uint64_t b = c->r[0] | (uint64_t)c->r[1] << 32; double x; memcpy(&x, &b, 8);
    int e; double m = frexp(x, &e); *(int32_t *)G(c->r[2]) = e; retd(c, m);
}
static void h_dirname(struct a32ctx *c) {             // a copy in a per-thread guest buffer, as bionic
    static _Thread_local uint32_t g; if (!g) g = a32_malloc(c, 4096);
    char *o = G(g); const char *p = ARG(0) ? (const char *)G(ARG(0)) : "";
    size_t n = strlen(p);
    while (n > 1 && p[n - 1] == '/') n--;
    while (n && p[n - 1] != '/') n--;
    while (n > 1 && p[n - 1] == '/') n--;
    if (!n) strcpy(o, p[0] == '/' ? "/" : ".");
    else { if (n > 4095) n = 4095; memcpy(o, p, n); o[n] = 0; }
    RET(g);
}
static void h_capset(struct a32ctx *c) { seterr(c, 1); RET(-1); }
static void h_inet_aton(struct a32ctx *c) { struct in_addr a; int r = inet_aton(G(ARG(0)), &a); if (r && ARG(1)) memcpy(G(ARG(1)), &a, 4); RET(r); }
static void h_inet_ntoa(struct a32ctx *c) {           // the address comes by value (one word)
    static _Thread_local uint32_t g; if (!g) g = a32_malloc(c, 16);
    uint8_t *b = (uint8_t *)&c->r[0]; snprintf(G(g), 16, "%u.%u.%u.%u", b[0], b[1], b[2], b[3]); RET(g);
}
static void h_localeconv(struct a32ctx *c) {          // bionic's struct lconv: 10 strings, then 14 chars of CHAR_MAX
    static uint32_t g;
    if (!g) {
        g = a32_malloc(c, 64); uint32_t dot = gstr(c, "."), none = gstr(c, "");
        uint32_t *w = G(g); w[0] = dot; for (int i = 1; i < 10; i++) w[i] = none;
        memset((uint8_t *)G(g) + 40, 127, 14);
    }
    RET(g);
}
static void h_nftw(struct a32ctx *c) { seterr(c, 38); RET(-1); }
static void h_cpuclock(struct a32ctx *c) { RET(2); }     // ENOENT: no per-thread CPU clock
static void h_ptrace(struct a32ctx *c) { seterr(c, 1); RET(-1); }
static void h_sem_open(struct a32ctx *c) { seterr(c, 38); RET(0); }   // SEM_FAILED (named semaphores are not for apps here)
// wide strings: the guest's wchar_t is 32-bit, like the host's
static size_t wnarrow(struct a32ctx *c, uint32_t g, char *o, size_t cap) {   // the ASCII start of a wide string, for number parsing
    const uint32_t *w = G(g); size_t i = 0;
    while (i + 1 < cap && w[i] && w[i] < 128) { o[i] = (char)w[i]; i++; }
    o[i] = 0; return i;
}
static void wend(struct a32ctx *c, uint32_t endp, uint32_t s, const char *b, const char *e) { if (endp) *(uint32_t *)G(endp) = s + 4u * (uint32_t)(e - b); }
static void h_wcstod(struct a32ctx *c) { char b[128], *e; wnarrow(c, ARG(0), b, sizeof b); double d = strtod(b, &e); wend(c, ARG(1), ARG(0), b, e); retd(c, d); }
static void h_wcstof(struct a32ctx *c) { char b[128], *e; wnarrow(c, ARG(0), b, sizeof b); float f = strtof(b, &e); wend(c, ARG(1), ARG(0), b, e); memcpy(&c->r[0], &f, 4); }
static void h_wcstol(struct a32ctx *c) { char b[128], *e; wnarrow(c, ARG(0), b, sizeof b); long long v = strtoll(b, &e, (int)ARG(2)); if (v > INT32_MAX) v = INT32_MAX; if (v < INT32_MIN) v = INT32_MIN; wend(c, ARG(1), ARG(0), b, e); RET(v); }
static void h_wcstoul(struct a32ctx *c) { char b[128], *e; wnarrow(c, ARG(0), b, sizeof b); unsigned long long v = strtoull(b, &e, (int)ARG(2)); if (v > UINT32_MAX) v = UINT32_MAX; wend(c, ARG(1), ARG(0), b, e); RET(v); }
static void h_wcstoll(struct a32ctx *c) { char b[128], *e; wnarrow(c, ARG(0), b, sizeof b); long long v = strtoll(b, &e, (int)ARG(2)); wend(c, ARG(1), ARG(0), b, e); ret64(c, (uint64_t)v); }
static void h_wcstoull(struct a32ctx *c) { char b[128], *e; wnarrow(c, ARG(0), b, sizeof b); unsigned long long v = strtoull(b, &e, (int)ARG(2)); wend(c, ARG(1), ARG(0), b, e); ret64(c, v); }
static void h_swprintf(struct a32ctx *c) {            // (wchar_t *out, size_t n, const wchar_t *fmt, ...): formatted narrow, widened
    uint32_t n = ARG(1); const uint32_t *wf = G(ARG(2));
    size_t fl = 0; while (wf[fl]) fl++;
    uint32_t nf = a32_malloc(c, (uint32_t)fl + 1); char *f = G(nf);
    for (size_t i = 0; i <= fl; i++) f[i] = wf[i] < 128 ? (char)wf[i] : '?';
    char tmp[4096]; uint32_t r = a32_vformat(c, tmp, sizeof tmp, nf, 3, 0);
    a32_free(c, nf);
    uint32_t *o = G(ARG(0)); size_t i = 0;
    for (; i + 1 < n && tmp[i]; i++) o[i] = (unsigned char)tmp[i];
    if (n) o[i] = 0;
    RET(r >= n ? -1 : (int)r);
}
static void h_nothing(struct a32ctx *c) { RET(0); }

void a32_sys_more2_bind(void) {
    static const struct { const char *n; a32_handler h; } t[] = {
        {"__android_log_buf_write", h_log_buf_write}, {"__system_property_set", h_property_set}, {"asctime", h_asctime},
        {"atof", h_atof}, {"frexp", h_frexp}, {"dirname", h_dirname}, {"capset", h_capset}, {"inet_aton", h_inet_aton},
        {"inet_ntoa", h_inet_ntoa}, {"localeconv", h_localeconv}, {"nftw", h_nftw}, {"pthread_getcpuclockid", h_cpuclock},
        {"ptrace", h_ptrace}, {"sem_open", h_sem_open}, {"wcstod", h_wcstod}, {"wcstof", h_wcstof}, {"wcstol", h_wcstol},
        {"wcstoul", h_wcstoul}, {"wcstoll", h_wcstoll}, {"wcstoull", h_wcstoull}, {"swprintf", h_swprintf},
        {"__end__", h_nothing},
    };
    for (size_t i = 0; i < sizeof t / sizeof *t; i++) a32_bind(t[i].n, t[i].h);
}
