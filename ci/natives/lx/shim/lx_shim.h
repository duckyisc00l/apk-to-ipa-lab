// lx shim: Android (bionic) libc and NDK functions on iOS for libraries translated by ci/natives/lx.
#pragma once
#include <stdint.h>
#include <stddef.h>
#include <stdio.h>
#include <stdarg.h>
// LXS(ret, name, args): a shim function the translator binds Android's `name` to (listed by mknames.sh).
#define LXS(ret, name, ...) ret lxs_##name(__VA_ARGS__)
struct lx_va { char *stack; char *gr_top; char *vr_top; int gr_offs; int vr_offs; };
uint64_t lx_va_gp(struct lx_va *ap);
double lx_va_fp(struct lx_va *ap);
int lx_vformat(char *out, size_t n, const char *fmt, struct lx_va *ap);   // Android printf format + Android va_list
int lx_errno_from_darwin(int e);
int lx_errno_to_darwin(int e);
void lx_set_errno(void);   // copy iOS errno into the Android errno after a failed call
FILE *lx_file(void *f);    // Android FILE* (incl. &__sF[0..2]) -> iOS FILE*
void lx_log(int prio, const char *tag, const char *msg);
void lx_start(void);
void *lx_sym(const char *lib, const char *name);
void *lxj_wrap_env(void *real);
// Android system paths the app may open (fonts), mapped to iOS files; other paths come back as they were
const char *lx_path(const char *p, char *buf, size_t n);
