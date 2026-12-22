// lx shim, part 2: printf/scanf with Android's calling convention, and stdio's FILE.
// Android passes variable arguments in registers then on the stack (AAPCS64); iOS puts them all on the stack.
// The trampolines in lx_va.s hand us an Android va_list; we read the format to know each argument's type,
// lay the values out the way iOS expects (one 8-byte slot each) and call iOS's own v*printf.
#include "lx_shim.h"
#include <errno.h>
#include <stdlib.h>
#include <string.h>
#include <wchar.h>
#include <unistd.h>

uint64_t lx_va_gp(struct lx_va *ap) {
  if (ap->gr_offs < 0) { uint64_t v = *(uint64_t *)(ap->gr_top + ap->gr_offs); ap->gr_offs += 8; return v; }
  uint64_t v = *(uint64_t *)ap->stack; ap->stack += 8; return v;
}
double lx_va_fp(struct lx_va *ap) {
  if (ap->vr_offs < 0) { double v = *(double *)(ap->vr_top + ap->vr_offs); ap->vr_offs += 16; return v; }
  double v = *(double *)ap->stack; ap->stack += 8; return v;
}
static long double lx_va_ld(struct lx_va *ap) {   // Android long double is IEEE quad; iOS long double is double
  unsigned char q[16];
  if (ap->vr_offs < 0) { memcpy(q, ap->vr_top + ap->vr_offs, 16); ap->vr_offs += 16; }
  else { ap->stack = (char *)(((uintptr_t)ap->stack + 15) & ~(uintptr_t)15); memcpy(q, ap->stack, 16); ap->stack += 16; }
  uint64_t lo, hi; memcpy(&lo, q, 8); memcpy(&hi, q + 8, 8);
  int sign = hi >> 63, ex = (hi >> 48) & 0x7fff; uint64_t man = (hi << 16) | (lo >> 48);
  uint64_t d;
  if (ex == 0) d = 0; else if (ex == 0x7fff) d = 0x7ffULL << 52 | (man >> 12);
  else { int e = ex - 16383 + 1023; d = e <= 0 ? 0 : e >= 0x7ff ? 0x7ffULL << 52 : ((uint64_t)e << 52) | (man >> 12); }
  d |= (uint64_t)sign << 63; double r; memcpy(&r, &d, 8); return r;
}

// Rewrite fmt into out_fmt (dropping %m, which becomes the text of errno) and fill slots with the arguments.
static int collect(const char *fmt, struct lx_va *ap, char *of, size_t ofn, uint64_t *slots, int maxslots, int scan) {
  int n = 0; size_t o = 0;
  #define PUT(c) do { if (o + 1 < ofn) of[o++] = (c); } while (0)
  for (const char *p = fmt; *p; p++) {
    if (*p != '%') { PUT(*p); continue; }
    if (p[1] == '%') { PUT('%'); PUT('%'); p++; continue; }
    if (p[1] == 'm') { const char *s = strerror(lx_errno_to_darwin(errno)); for (; *s; s++) { if (*s == '%') PUT('%'); PUT(*s); } p++; continue; }
    PUT('%'); p++;
    int suppress = 0, lng = 0, quad = 0;
    if (scan && *p == '*') { suppress = 1; PUT(*p++); }
    for (; *p && strchr("-+ #0'", *p); p++) PUT(*p);
    while (*p == '*' || (*p >= '0' && *p <= '9') || *p == '.') {
      if (*p == '*' && !scan && n < maxslots) slots[n++] = (uint64_t)(int64_t)(int)lx_va_gp(ap);
      PUT(*p++);
    }
    for (;; p++) {
      if (*p == 'l' || *p == 'z' || *p == 't' || *p == 'j' || *p == 'q') { lng++; PUT(*p); }
      else if (*p == 'h') PUT(*p);
      else if (*p == 'L') { quad = 1; }   // iOS long double == double: drop L, pass a double
      else break;
    }
    char c = *p; if (!c) break;
    if (scan && c == '[') { PUT(c); p++; if (*p == '^') PUT(*p++); if (*p == ']') PUT(*p++); while (*p && *p != ']') PUT(*p++); c = *p; }
    PUT(c);
    if (suppress) continue;
    if (n >= maxslots) break;
    if (scan || c == 's' || c == 'p' || c == 'n' || c == 'S') slots[n++] = lx_va_gp(ap);
    else if (strchr("feEgGaAF", c)) { double d = quad ? (double)lx_va_ld(ap) : lx_va_fp(ap); memcpy(&slots[n++], &d, 8); }
    else if (strchr("di", c)) slots[n++] = lng ? lx_va_gp(ap) : (uint64_t)(int64_t)(int)lx_va_gp(ap);
    else slots[n++] = lng ? lx_va_gp(ap) : (uint64_t)(uint32_t)lx_va_gp(ap);
  }
  of[o] = 0;
  return n;
  #undef PUT
}
#define PREP(fmt, ap, scan) char of[2048]; uint64_t slots[64]; collect(fmt, ap, of, sizeof of, slots, 64, scan)
int lx_vformat(char *out, size_t n, const char *fmt, struct lx_va *ap) {
  struct lx_va c = *ap; PREP(fmt, &c, 0); return vsnprintf(out, n, of, (va_list)slots);
}

// ---------- FILE: bionic's stdin/stdout/stderr are &__sF[0..2] (152 bytes each) or the stdin/stdout/stderr variables ----------
char lxs___sF[3 * 152];
FILE *lxs_stdin, *lxs_stdout, *lxs_stderr;
__attribute__((constructor)) static void init_std(void) { lxs_stdin = stdin; lxs_stdout = stdout; lxs_stderr = stderr; }
FILE *lx_file(void *f) {
  if ((char *)f >= lxs___sF && (char *)f < lxs___sF + sizeof lxs___sF) {
    int i = (int)(((char *)f - lxs___sF) / 152); return i == 0 ? stdin : i == 1 ? stdout : stderr; }
  return f;
}
#define F(x) lx_file(x)
LXS(int, vsnprintf, char *b, size_t n, const char *fmt, struct lx_va *ap) { PREP(fmt, ap, 0); return vsnprintf(b, n, of, (va_list)slots); }
LXS(int, vsprintf, char *b, const char *fmt, struct lx_va *ap) { PREP(fmt, ap, 0); return vsprintf(b, of, (va_list)slots); }
LXS(int, vfprintf, void *f, const char *fmt, struct lx_va *ap) { PREP(fmt, ap, 0); return vfprintf(F(f), of, (va_list)slots); }
LXS(int, vprintf, const char *fmt, struct lx_va *ap) { PREP(fmt, ap, 0); return vprintf(of, (va_list)slots); }
LXS(int, vdprintf, int fd, const char *fmt, struct lx_va *ap) { PREP(fmt, ap, 0); return vdprintf(fd, of, (va_list)slots); }
LXS(int, vasprintf, char **s, const char *fmt, struct lx_va *ap) { PREP(fmt, ap, 0); return vasprintf(s, of, (va_list)slots); }
LXS(int, vsscanf, const char *s, const char *fmt, struct lx_va *ap) { PREP(fmt, ap, 1); return vsscanf(s, of, (va_list)slots); }
LXS(int, vfscanf, void *f, const char *fmt, struct lx_va *ap) { PREP(fmt, ap, 1); return vfscanf(F(f), of, (va_list)slots); }
LXS(int, __vsnprintf_chk, char *b, size_t n, int fl, size_t bn, const char *fmt, struct lx_va *ap) { (void)fl; (void)bn; return lxs_vsnprintf(b, n, fmt, ap); }
LXS(int, __vsprintf_chk, char *b, int fl, size_t bn, const char *fmt, struct lx_va *ap) { (void)fl; return lxs_vsnprintf(b, bn, fmt, ap); }
int lxv_snprintf(uint64_t *r, struct lx_va *ap) { return lxs_vsnprintf((char *)r[0], r[1], (const char *)r[2], ap); }
int lxv_sprintf(uint64_t *r, struct lx_va *ap) { return lxs_vsprintf((char *)r[0], (const char *)r[1], ap); }
int lxv_printf(uint64_t *r, struct lx_va *ap) { return lxs_vprintf((const char *)r[0], ap); }
int lxv_fprintf(uint64_t *r, struct lx_va *ap) { return lxs_vfprintf((void *)r[0], (const char *)r[1], ap); }
int lxv_dprintf(uint64_t *r, struct lx_va *ap) { return lxs_vdprintf((int)r[0], (const char *)r[1], ap); }
int lxv_asprintf(uint64_t *r, struct lx_va *ap) { return lxs_vasprintf((char **)r[0], (const char *)r[1], ap); }
int lxv_sscanf(uint64_t *r, struct lx_va *ap) { return lxs_vsscanf((const char *)r[0], (const char *)r[1], ap); }
int lxv_fscanf(uint64_t *r, struct lx_va *ap) { return lxs_vfscanf((void *)r[0], (const char *)r[1], ap); }
// wide printf: Android's wchar_t is 4 bytes like iOS's; format through the narrow path, then widen
LXS(int, vswprintf, wchar_t *out, size_t n, const wchar_t *fmt, struct lx_va *ap) {
  char f[1024], b[4096]; if (wcstombs(f, fmt, sizeof f) == (size_t)-1) return -1;
  lx_vformat(b, sizeof b, f, ap);
  size_t k = mbstowcs(out, b, n); if (k == (size_t)-1) return -1;
  if (k >= n) { if (n) out[n - 1] = 0; return -1; }
  return (int)k;
}
int lxv_swprintf(uint64_t *r, struct lx_va *ap) { return lxs_vswprintf((wchar_t *)r[0], r[1], (const wchar_t *)r[2], ap); }
int lxv_sprintf_chk(uint64_t *r, struct lx_va *ap) { return lxs_vsnprintf((char *)r[0], r[2], (const char *)r[3], ap); }
int lxv_snprintf_chk(uint64_t *r, struct lx_va *ap) { return lxs_vsnprintf((char *)r[0], r[1], (const char *)r[4], ap); }

// stdio calls that take a FILE*: map bionic's __sF entries to iOS's streams
LXS(int, fputs, const char *s, void *f) { return fputs(s, F(f)); }
LXS(int, fputc, int c, void *f) { return fputc(c, F(f)); }
LXS(int, putc, int c, void *f) { return putc(c, F(f)); }
LXS(int, fgetc, void *f) { return fgetc(F(f)); }
LXS(int, getc, void *f) { return getc(F(f)); }
LXS(int, ungetc, int c, void *f) { return ungetc(c, F(f)); }
LXS(wint_t, getwc, void *f) { return getwc(F(f)); }
LXS(wint_t, fgetwc, void *f) { return fgetwc(F(f)); }
LXS(wint_t, ungetwc, wint_t c, void *f) { return ungetwc(c, F(f)); }
LXS(wint_t, putwc, wchar_t c, void *f) { return putwc(c, F(f)); }
LXS(char *, fgets, char *s, int n, void *f) { return fgets(s, n, F(f)); }
LXS(size_t, fwrite, const void *p, size_t a, size_t b, void *f) { return fwrite(p, a, b, F(f)); }
LXS(size_t, fread, void *p, size_t a, size_t b, void *f) { return fread(p, a, b, F(f)); }
LXS(int, fflush, void *f) { return fflush(f ? F(f) : NULL); }
LXS(int, fclose, void *f) { return fclose(F(f)); }
LXS(int, fseek, void *f, long o, int w) { return fseek(F(f), o, w); }
LXS(int, fseeko, void *f, off_t o, int w) { return fseeko(F(f), o, w); }
LXS(int, fseeko64, void *f, off_t o, int w) { return fseeko(F(f), o, w); }
LXS(long, ftell, void *f) { return ftell(F(f)); }
LXS(off_t, ftello, void *f) { return ftello(F(f)); }
LXS(off_t, ftello64, void *f) { return ftello(F(f)); }
LXS(void, rewind, void *f) { rewind(F(f)); }
LXS(int, feof, void *f) { return feof(F(f)); }
LXS(int, ferror, void *f) { return ferror(F(f)); }
LXS(void, clearerr, void *f) { clearerr(F(f)); }
LXS(int, fileno, void *f) { return fileno(F(f)); }
LXS(int, setvbuf, void *f, char *b, int m, size_t n) { return setvbuf(F(f), b, m == 0 ? _IOFBF : m == 1 ? _IOLBF : _IONBF, n); }
LXS(void, setbuf, void *f, char *b) { setbuf(F(f), b); }
LXS(int, fputws, const wchar_t *s, void *f) { return fputws(s, F(f)); }
LXS(wint_t, fputwc, wchar_t c, void *f) { return fputwc(c, F(f)); }
LXS(void, flockfile, void *f) { flockfile(F(f)); }
LXS(void, funlockfile, void *f) { funlockfile(F(f)); }
LXS(ssize_t, getline, char **l, size_t *n, void *f) { return getline(l, n, F(f)); }
LXS(ssize_t, getdelim, char **l, size_t *n, int d, void *f) { return getdelim(l, n, d, F(f)); }
LXS(FILE *, fopen, const char *p, const char *m) {
  char mm[8]; size_t j = 0; for (; *m && j < 7; m++) if (*m != 'e') mm[j++] = *m; mm[j] = 0;   // glibc/bionic "e" = O_CLOEXEC
  char b[1024]; FILE *f = fopen(lx_path(p, b, sizeof b), mm); if (!f) { int e = errno; void lx_open_miss(const char *, int); lx_open_miss(p, e); errno = e; lx_set_errno(); } return f; }
LXS(FILE *, fopen64, const char *p, const char *m) { return lxs_fopen(p, m); }
LXS(FILE *, fdopen, int fd, const char *m) { FILE *f = fdopen(fd, m); if (!f) lx_set_errno(); return f; }
LXS(FILE *, freopen, const char *p, const char *m, void *f) { return freopen(p, m, F(f)); }
LXS(FILE *, tmpfile, void) { return tmpfile(); }
LXS(FILE *, popen, const char *c, const char *m) { (void)c; (void)m; errno = ENOSYS; return NULL; }
