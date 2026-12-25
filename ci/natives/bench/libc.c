/* Where Android's libc and Linux's differ. The kernel, the file structures and the calling convention are the same on
   both, so nearly every function a library asks for is Linux's own; these are the ones whose data sizes, numbers or
   names are different (thread functions: ../lx/shim/lx_pthread.c, shared with the iPhone). */
#define _GNU_SOURCE
#include <ctype.h>
#include <dirent.h>
#include <dlfcn.h>
#include <errno.h>
#include <fcntl.h>
#include <limits.h>
#include <locale.h>
#include <pthread.h>
#include <netdb.h>
#include <semaphore.h>
#include <signal.h>
#include <stdarg.h>
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <sys/mman.h>
#include <sys/prctl.h>
#include <sys/socket.h>
#include <sys/stat.h>
#include <sys/statfs.h>
#include <sys/statvfs.h>
#include <sys/time.h>
#include <sys/syscall.h>
#include <sys/ucontext.h>
#include <sys/uio.h>
#include <time.h>
#include <unistd.h>
#include <wchar.h>
int __xpg_strerror_r(int, char *, size_t);
#include "../lx/shim/lx_shim.h"
#define V __attribute__((visibility("default")))
#define F(ret, name, ...) V ret lxs_##name(__VA_ARGS__)

// ---------- errors, logging ----------
int lx_errno_from_darwin(int e) { return e; }
int lx_errno_to_darwin(int e) { return e; }
void lx_set_errno(void) {}
F(int *, __errno, void) { return __errno_location(); }
F(int, strerror_r, int e, char *b, size_t n) { return __xpg_strerror_r(e, b, n); }
F(char *, __gnu_strerror_r, int e, char *b, size_t n) { return strerror_r(e, b, n); }
void lx_log(int prio, const char *tag, const char *msg) {
  static const char c[] = "??VDIWEFS"; fprintf(stderr, "%c/%s: %s\n", prio >= 0 && prio < 9 ? c[prio] : '?', tag ? tag : "", msg ? msg : ""); }
F(int, __android_log_write, int p, const char *t, const char *m) { lx_log(p, t, m); return 1; }
F(int, __android_log_buf_write, int b, int p, const char *t, const char *m) { (void)b; lx_log(p, t, m); return 1; }
F(int, __android_log_vprint, int p, const char *t, const char *f, va_list a) { char b[4096]; int n = vsnprintf(b, sizeof b, f, a); lx_log(p, t, b); return n; }
F(int, __android_log_print, int p, const char *t, const char *f, ...) { va_list a; va_start(a, f); int n = lxs___android_log_vprint(p, t, f, a); va_end(a); return n; }
F(int, __android_log_is_loggable, int p, const char *t, int d) { (void)t; (void)d; return p >= 4; }
F(int, __android_log_set_minimum_priority, int p) { return p; }
void bench_backtrace(void *fp, void *pc, const char *what); void *bench_caller(void *fp); const char *bench_where(const void *a, char *o, size_t n);
// the app would be gone here on a phone too. On another thread than the app's main one, only this thread stops for good,
// so the bench can still write its report (NativeBench reads bench_dead and ends the run)
extern int bench_main_tid; char bench_dead[600];
__attribute__((noreturn)) void bench_stop(int code, const char *why) {
  fflush(NULL); if (!bench_dead[0]) snprintf(bench_dead, sizeof bench_dead, "%s", why);
  if (gettid() == bench_main_tid) _exit(code);
  for (;;) pause(); }
static __attribute__((noreturn)) void gone(const char *what) {
  char b[400], m[600]; bench_backtrace(__builtin_frame_address(0), NULL, what); snprintf(m, sizeof m, "%s() called from %s", what, bench_where(bench_caller(__builtin_frame_address(0)), b, sizeof b)); bench_stop(134, m); }
F(void, abort, void) { fprintf(stderr, "lx: abort() was called\n"); gone("abort"); }
F(void, __android_log_assert, const char *c, const char *t, const char *f, ...) {
  char b[2048] = ""; if (f) { va_list a; va_start(a, f); vsnprintf(b, sizeof b, f, a); va_end(a); } else snprintf(b, sizeof b, "Assertion failed: %s", c ? c : "");
  lx_log(7, t, b); lxs_abort(); }
F(void, __assert2, const char *f, int l, const char *fn, const char *e) { fprintf(stderr, "lx: assertion \"%s\" failed: %s:%d %s\n", e, f, l, fn); lxs_abort(); }
F(void, __assert, const char *f, int l, const char *e) { lxs___assert2(f, l, "", e); }
F(void, __stack_chk_fail, void) { fprintf(stderr, "lx: stack guard changed\n"); lxs_abort(); }
V uint64_t lxs___stack_chk_guard = 0x5ADC0FFEE15CA7E5ull;
F(void, android_set_abort_message, const char *m) { fprintf(stderr, "lx: abort message: %s\n", m ? m : ""); }
F(void, exit, int c) { fprintf(stderr, "lx: exit(%d) was called\n", c); gone("exit"); }
F(void, _exit, int c) { fprintf(stderr, "lx: _exit(%d) was called\n", c); gone("_exit"); }

// ---------- faults: the JVM uses SIGSEGV itself, so only a fault in (or called from) the app's own code is reported ----------
const char *bench_where(const void *a, char *o, size_t n); int bench_ours(const void *a);
// the 32-bit translator (liba32bench.so) says where a thread in 32-bit code is
static int (*a32_describe)(const void *, const unsigned long long *, char *, size_t);
void bench_set_a32_describe(int (*f)(const void *, const unsigned long long *, char *, size_t)) { a32_describe = f; }
// asked of the kernel, so a guard page (mapped, but not to be read) says no too
static int readable(const void *p) { uint64_t v; struct iovec l = { &v, 8 }, r = { (void *)p, 8 }; return !((uintptr_t)p & 7) && (uintptr_t)p > 4096 && process_vm_readv(getpid(), &l, 1, &r, 1, 0) == 8; }
// who called whom. Many Android libraries are built without frame pointers, so instead of following them the stack is read
// upward for addresses that sit right after a call instruction in an app library (a few may be left over from earlier calls)
void bench_backtrace(void *fp, void *pc, const char *what) {
  char b[400]; if (pc) fprintf(stderr, "lx:   at %s\n", bench_where(pc, b, sizeof b));
  int n = 0; void *last = NULL;
  for (void **p = (void **)((uintptr_t)fp & ~7UL), **s0 = p; n < 48 && p < s0 + 4096 && ((p != s0 && ((uintptr_t)p & 4095)) || readable(p)); p++) {
    uint32_t *v = *p; if (v == last || !bench_ours(v) || ((uintptr_t)v & 3) || !readable((void *)(((uintptr_t)v - 4) & ~7UL))) continue;
    uint32_t i = v[-1]; if ((i & 0xfc000000) != 0x94000000 && (i & 0xfffffc1f) != 0xd63f0000) continue;
    last = v; n++; fprintf(stderr, "lx:   from %s\n", bench_where(v - 1, b, sizeof b)); }
  if (!n) { void **f = fp; for (int i = 0; i < 40 && readable(f) && readable(f + 1); i++) { void *lr = f[1]; if (!lr) break; fprintf(stderr, "lx:   from %s\n", bench_where((char *)lr - 4, b, sizeof b)); void **up = f[0]; if (up <= f) break; f = up; } }
  (void)what;
}
void *bench_caller(void *fp) {   // the nearest call in an app library up the stack
  for (void **p = (void **)((uintptr_t)fp & ~7UL), **s0 = p; p < s0 + 4096 && ((p != s0 && ((uintptr_t)p & 4095)) || readable(p)); p++) { uint32_t *v = *p; if (!bench_ours(v) || ((uintptr_t)v & 3) || !readable((void *)(((uintptr_t)v - 4) & ~7UL))) continue;
    uint32_t i = v[-1]; if ((i & 0xfc000000) == 0x94000000 || (i & 0xfffffc1f) == 0xd63f0000) return v - 1; } return NULL; }
// every thread that is inside the app's libraries, and where: each is interrupted in turn and writes its own list
static volatile int dumped; static int dump_sig;
static int in_app(void *sp) { for (void **p = (void **)((uintptr_t)sp & ~7UL), **s0 = p; p < s0 + 4096 && ((p != s0 && ((uintptr_t)p & 4095)) || readable(p)); p++) { uint32_t *v = *p; if (bench_ours(v) && !((uintptr_t)v & 3) && readable((void *)(((uintptr_t)v - 4) & ~7UL)) && ((v[-1] & 0xfc000000) == 0x94000000 || (v[-1] & 0xfffffc1f) == 0xd63f0000)) return 1; } return 0; }
static void on_dump(int s, siginfo_t *i, void *c) { (void)s; (void)i; ucontext_t *u = c; int e = errno; void *sp = (void *)u->uc_mcontext.sp, *pc = (void *)u->uc_mcontext.pc;
  char g32[1024];
  if (a32_describe && a32_describe(pc, (const unsigned long long *)u->uc_mcontext.regs, g32, sizeof g32)) {
    char n[17] = "", b[400]; prctl(PR_GET_NAME, n, 0, 0, 0); fprintf(stderr, "lx: thread %d \"%s\" %s (host %s)\n", gettid(), n, g32, bench_where(pc, b, sizeof b)); }
  else if (bench_ours(pc) || in_app(sp)) { char n[17] = "", b[400]; prctl(PR_GET_NAME, n, 0, 0, 0); fprintf(stderr, "lx: thread %d \"%s\" is at %s\n", gettid(), n, bench_where(pc, b, sizeof b)); bench_backtrace(sp, NULL, ""); }
  errno = e; dumped = 1; }
void bench_threads(const char *why) {
  static pthread_mutex_t one = PTHREAD_MUTEX_INITIALIZER; if (pthread_mutex_trylock(&one)) return;
  if (!dump_sig) { dump_sig = SIGRTMIN + 6; struct sigaction a = { 0 }; a.sa_sigaction = on_dump; a.sa_flags = SA_SIGINFO | SA_RESTART; sigfillset(&a.sa_mask); sigaction(dump_sig, &a, NULL); }
  fprintf(stderr, "lx: %s; the threads inside the app's libraries:\n", why); DIR *d = opendir("/proc/self/task"); struct dirent *t;
  while (d && (t = readdir(d))) { int id = atoi(t->d_name); if (id <= 0 || id == gettid()) continue; dumped = 0; if (syscall(SYS_tgkill, getpid(), id, dump_sig)) continue; for (int k = 0; k < 200 && !dumped; k++) usleep(1000); }
  if (d) closedir(d); fflush(stderr); pthread_mutex_unlock(&one); }
static struct sigaction old_[65];
static int touches_us(ucontext_t *u) {
  char g32[8]; int in32 = a32_describe ? a32_describe((void *)u->uc_mcontext.pc, (const unsigned long long *)u->uc_mcontext.regs, g32, sizeof g32) : 0;
  if (in32 == 2) return 1;   // recompiled 32-bit code
  if (in32 == 1) {           // the C library, called from 32-bit code (a memcpy from a guest null pointer, say)
    Dl_info di; if (dladdr((void *)u->uc_mcontext.pc, &di) && di.dli_fname && (strstr(di.dli_fname, "libc.so") || strstr(di.dli_fname, "libm.so"))) return 1; }
  Dl_info d; if (!bench_ours((void *)u->uc_mcontext.pc) && !dladdr((void *)u->uc_mcontext.pc, &d)) return 0;   // code the JVM made: it uses faults for its own null checks
  if (bench_ours((void *)u->uc_mcontext.pc) || bench_ours((void *)u->uc_mcontext.regs[30])) return 1;
  void **f = (void **)u->uc_mcontext.regs[29]; for (int i = 0; i < 6 && readable(f) && readable(f + 1); i++) { if (bench_ours(f[1])) return 1; void **up = f[0]; if (up <= f) break; f = up; }
  return 0; }
static struct { void (*h)(int, siginfo_t *, void *); int flags; } app_[65];   // handlers the app's libraries set
static void on_fault(int s, siginfo_t *i, void *c) {
  ucontext_t *u = c;
  if (touches_us(u) && app_[s].h && (void *)app_[s].h != (void *)SIG_IGN) { static __thread int in; if (!in) { in = 1; unsigned long long pc = u->uc_mcontext.pc; app_[s].h(s, i, c); in = 0; if (u->uc_mcontext.pc != pc) return; } }   // a handler that moved on (Mono's null checks) goes on
  if (touches_us(u) || !(old_[s].sa_flags & SA_SIGINFO)) {
    char b[400], m[600]; snprintf(m, sizeof m, "signal %d at %s, address %p", s, bench_where((void *)u->uc_mcontext.pc, b, sizeof b), i->si_addr); fprintf(stderr, "lx: %s, thread %d\n", m, gettid());
    { char g32[1024]; if (a32_describe && a32_describe((void *)u->uc_mcontext.pc, (const unsigned long long *)u->uc_mcontext.regs, g32, sizeof g32))
        fprintf(stderr, "lx: %s\n", g32); }
    for (int r = 0; r < 31; r += 4) { for (int k = r; k < r + 4 && k < 31; k++) fprintf(stderr, " x%d=%llx", k, (unsigned long long)u->uc_mcontext.regs[k]); fprintf(stderr, "\n"); }
    fprintf(stderr, "lx:   called from %s\n", bench_where((void *)(u->uc_mcontext.regs[30] - 4), b, sizeof b));
    bench_backtrace((void *)u->uc_mcontext.sp, NULL, "signal"); bench_stop(139, m); }
  old_[s].sa_sigaction(s, i, c);
}
void lx_fault_install(void) {
  int l[] = { SIGSEGV, SIGBUS, SIGILL, SIGFPE, SIGTRAP };
  for (int k = 0; k < 5; k++) { struct sigaction a = { 0 }; a.sa_sigaction = on_fault; a.sa_flags = SA_SIGINFO | SA_ONSTACK | SA_RESTART; sigemptyset(&a.sa_mask);
    struct sigaction o; sigaction(l[k], NULL, &o); if (o.sa_sigaction == on_fault) continue; old_[l[k]] = o; sigaction(l[k], &a, NULL); }
}
struct bsa { int flags; int pad; void *handler; uint64_t mask; void (*restorer)(void); };   // bionic's struct sigaction on arm64
F(int, sigaction, int s, const struct bsa *n, struct bsa *o) {
  if (s < 1 || s > 64) { errno = EINVAL; return -1; }
  int fault = s == SIGSEGV || s == SIGBUS || s == SIGILL || s == SIGFPE || s == SIGTRAP || s == SIGABRT || s == SIGQUIT;
  if (o) { memset(o, 0, sizeof *o); o->handler = (void *)app_[s].h; o->flags = app_[s].flags; }
  if (!n) return 0;
  if (fault) { app_[s].h = n->handler; app_[s].flags = n->flags; return 0; }   // the JVM's own handlers stay; on_fault passes ours on
  struct sigaction a = { 0 }; a.sa_sigaction = n->handler; a.sa_flags = n->flags & ~0x04000000; memcpy(&a.sa_mask, &n->mask, 8);
  app_[s].h = n->handler; app_[s].flags = n->flags;
  return sigaction(s, &a, NULL); }
F(void *, signal, int s, void *h) { struct bsa n = { 0, 0, h, 0, 0 }, o; lxs_sigaction(s, &n, &o); return o.handler; }
F(void *, bsd_signal, int s, void *h) { return lxs_signal(s, h); }
F(int, sigemptyset, uint64_t *m) { *m = 0; return 0; }
F(int, sigfillset, uint64_t *m) { *m = ~0ull; return 0; }
F(int, sigaddset, uint64_t *m, int s) { *m |= 1ull << (s - 1); return 0; }
F(int, sigdelset, uint64_t *m, int s) { *m &= ~(1ull << (s - 1)); return 0; }
F(int, sigismember, const uint64_t *m, int s) { return (*m >> (s - 1)) & 1; }
static int mask_(int how, const uint64_t *n, uint64_t *o, int (*f)(int, const sigset_t *, sigset_t *)) {
  sigset_t a, b; sigemptyset(&a); if (n) memcpy(&a, n, 8);
  sigdelset(&a, SIGSEGV); sigdelset(&a, SIGBUS); int r = f(how, n ? &a : NULL, &b); if (o) memcpy(o, &b, 8); return r; }
F(int, pthread_sigmask, int h, const uint64_t *n, uint64_t *o) { return mask_(h, n, o, pthread_sigmask); }
F(int, sigprocmask, int h, const uint64_t *n, uint64_t *o) { return mask_(h, n, o, pthread_sigmask); }
F(int, sigsuspend, const uint64_t *m) { sigset_t a; sigemptyset(&a); memcpy(&a, m, 8); return sigsuspend(&a); }
F(int, sigwait, const uint64_t *m, int *s) { sigset_t a; sigemptyset(&a); memcpy(&a, m, 8); return sigwait(&a, s); }
F(int, sigaltstack, const void *n, void *o) { (void)n; if (o) memset(o, 0, 24); return 0; }

// ---------- semaphores: 16 bytes on Android, 32 here ----------
static sem_t *sem_(void *s) { return *(sem_t **)s; }
F(int, sem_init, void *s, int p, unsigned v) { sem_t *r = malloc(sizeof *r); *(sem_t **)s = r; return sem_init(r, p, v); }
F(int, sem_destroy, void *s) { sem_t *r = sem_(s); if (r) { sem_destroy(r); free(r); *(sem_t **)s = NULL; } return 0; }
F(int, sem_post, void *s) { return sem_post(sem_(s)); }
F(int, sem_wait, void *s) { return sem_wait(sem_(s)); }
F(int, sem_trywait, void *s) { return sem_trywait(sem_(s)); }
F(int, sem_timedwait, void *s, const struct timespec *t) { return sem_timedwait(sem_(s), t); }
F(int, sem_getvalue, void *s, int *v) { return sem_getvalue(sem_(s), v); }

// ---------- stdio: Android's old "stderr" is an array inside libc ----------
V char lxs___sF[3 * 152];
FILE *lx_file(void *f) { if ((char *)f >= lxs___sF && (char *)f < lxs___sF + sizeof lxs___sF) { long i = ((char *)f - lxs___sF) / 152; return i == 0 ? stdin : i == 1 ? stdout : stderr; } return f; }
F(int, fprintf, void *f, const char *m, ...) { va_list a; va_start(a, m); int r = vfprintf(lx_file(f), m, a); va_end(a); return r; }
F(int, vfprintf, void *f, const char *m, va_list a) { return vfprintf(lx_file(f), m, a); }
F(int, fputs, const char *s, void *f) { return fputs(s, lx_file(f)); }
F(int, fputc, int c, void *f) { return fputc(c, lx_file(f)); }
F(int, putc, int c, void *f) { return fputc(c, lx_file(f)); }
F(size_t, fwrite, const void *b, size_t s, size_t n, void *f) { return fwrite(b, s, n, lx_file(f)); }
F(int, fflush, void *f) { return fflush(f ? lx_file(f) : NULL); }
F(int, fclose, void *f) { f = lx_file(f); return f == stdout || f == stderr || f == stdin ? 0 : fclose(f); }
F(int, fileno, void *f) { return fileno(lx_file(f)); }
F(int, setvbuf, void *f, char *b, int m, size_t n) { return setvbuf(lx_file(f), b, m, n); }
F(void, setbuf, void *f, char *b) { setbuf(lx_file(f), b); }
F(int, ferror, void *f) { return ferror(lx_file(f)); }
F(int, vfscanf, void *f, const char *m, va_list a) { return vfscanf(lx_file(f), m, a); }
F(int, fgetc, void *f) { return fgetc(lx_file(f)); }
F(char *, fgets, char *b, int n, void *f) { return fgets(b, n, lx_file(f)); }

// ---------- files: Android's system paths, and paths inside the app's own APK, through the shim's table ----------
#define P(p) char b_[PATH_MAX]; const char *q_ = lx_path(p, b_, sizeof b_)
F(int, open, const char *p, int fl, ...) { va_list a; va_start(a, fl); int m = va_arg(a, int); va_end(a); P(p); return open(q_, fl, m); }
F(int, open64, const char *p, int fl, ...) { va_list a; va_start(a, fl); int m = va_arg(a, int); va_end(a); P(p); return open(q_, fl, m); }
F(int, openat, int d, const char *p, int fl, ...) { va_list a; va_start(a, fl); int m = va_arg(a, int); va_end(a); P(p); return openat(d, q_, fl, m); }
F(int, __open_2, const char *p, int fl) { P(p); return open(q_, fl); }
F(int, __openat_2, int d, const char *p, int fl) { P(p); return openat(d, q_, fl); }
F(FILE *, fopen, const char *p, const char *m) { P(p); return fopen(q_, m); }
F(FILE *, fopen64, const char *p, const char *m) { P(p); return fopen(q_, m); }
F(int, access, const char *p, int m) { P(p); return access(q_, m); }
F(int, faccessat, int d, const char *p, int m, int fl) { P(p); return faccessat(d, q_, m, fl); }
F(int, stat, const char *p, struct stat *s) { P(p); return stat(q_, s); }
F(int, stat64, const char *p, struct stat *s) { P(p); return stat(q_, s); }
F(int, lstat, const char *p, struct stat *s) { P(p); return lstat(q_, s); }
F(int, lstat64, const char *p, struct stat *s) { P(p); return lstat(q_, s); }
F(int, fstatat, int d, const char *p, struct stat *s, int fl) { P(p); return fstatat(d, q_, s, fl); }
F(int, fstatat64, int d, const char *p, struct stat *s, int fl) { P(p); return fstatat(d, q_, s, fl); }
F(DIR *, opendir, const char *p) { P(p); return opendir(q_); }
F(char *, realpath, const char *p, char *o) { P(p); char *r = realpath(q_, o); return r; }

// Android's kernel lets a program reserve far more addresses than it uses (Unreal 5's allocator asks for 48 GB at once,
// Unity takes 256 MB for each of its heaps). An iPhone gives an app about 50 GB from iPhone 12 on, and before that about 7,
// under 5 of them in one piece; the Simulator, a Mac program, has no such limit, so a game can pass there and close on a
// phone. Here a phone's answer is given: BENCH_VA_GB is how much in all (50; 7 = an older iPhone; 0 = no limit)
static struct { char *p; size_t n; } big[512]; static size_t big_sum; static pthread_mutex_t bigm = PTHREAD_MUTEX_INITIALIZER;
static int va_ok(size_t n) {
  static double most = -1; if (most < 0) { const char *e = getenv("BENCH_VA_GB"); most = (e && *e ? atof(e) : 50) * (1 << 30); }
  static int old; if (!old && (n > 4.8 * (1 << 30) || n + big_sum > 6.8 * (1 << 30))) { old = 1; char m[200]; snprintf(m, sizeof m, "mmap: %.1f GB of addresses in one piece, %.1f GB in all: more than iPhones before the 12 give an app", (double)n / (1 << 30), (double)(n + big_sum) / (1 << 30)); lx_log(5, "lx", m); }
  if (!most || (n + big_sum <= most && (most > 20.0 * (1 << 30) || n <= most * 0.7))) return 1;
  static int said; if (said++ < 8) { char m[200]; snprintf(m, sizeof m, "mmap: %.2f GB of addresses in one piece refused, %.1f GB are reserved already: an iPhone would refuse it too", (double)n / (1 << 30), (double)big_sum / (1 << 30)); lx_log(6, "lx", m); }
  return 0; }
F(void *, mmap, void *a, size_t n, int p, int f, int fd, off_t o) {
  int large = n >= (size_t)32 << 20 && !(f & MAP_FIXED);
  if (large) { pthread_mutex_lock(&bigm); if (!va_ok(n)) { pthread_mutex_unlock(&bigm); errno = ENOMEM; return MAP_FAILED; } }
  void *r = mmap(a, n, p, (f & MAP_ANONYMOUS) ? f | MAP_NORESERVE : f, fd, o);
  if (large) { if (r != MAP_FAILED) for (int i = 0; i < 512; i++) if (!big[i].n) { big[i].p = r; big[i].n = n; big_sum += n; break; }
    if (n >= (size_t)256 << 20 && r != MAP_FAILED) { char m[400], w[200]; snprintf(m, sizeof m, "mmap: %.2f GB of addresses reserved in one piece (protection %d, flags 0x%x, near %p) by %s; %.2f GB in all", (double)n / (1 << 30), p, f, a, bench_where(__builtin_return_address(0), w, sizeof w), (double)big_sum / (1 << 30)); lx_log(4, "lx", m); }
    pthread_mutex_unlock(&bigm); }
  return r; }
F(int, munmap, void *a, size_t n) {
  char *s = a, *e = s + n;
  if (n >= 1 << 16) { pthread_mutex_lock(&bigm); for (int i = 0; i < 512; i++) if (big[i].n && s < big[i].p + big[i].n && e > big[i].p) {   // often the ends, trimmed off for alignment
      char *x = s > big[i].p ? s : big[i].p, *y = e < big[i].p + big[i].n ? e : big[i].p + big[i].n; size_t k = (size_t)(y - x);
      if (x == big[i].p) big[i].p = y; big[i].n -= k; big_sum -= k; } pthread_mutex_unlock(&bigm); }
  return munmap(a, n); }
F(void *, mmap64, void *a, size_t n, int p, int f, int fd, off_t o) { return lxs_mmap(a, n, p, f, fd, o); }

// ---------- numbers with other names ----------
F(long, sysconf, int n) {   // Android's _SC_ numbers, answered as ../lx/shim/lx_libc.c does on iPhone
  switch (n) {
    case 0x00: return 4096 * 32; case 0x05: return 1024; case 0x06: return 100; case 0x0a: return sysconf(_SC_NGROUPS_MAX); case 0x0b: return sysconf(_SC_OPEN_MAX);
    case 0x1b: return 16; case 0x26: return 1024; case 0x27: case 0x28: return 4096; case 0x47: case 0x48: return 1024; case 0x49: return 256; case 0x4b: return 1024;
    case 0x4c: return 16384; case 0x4d: return -1; case 0x60: return sysconf(_SC_NPROCESSORS_CONF); case 0x61: return sysconf(_SC_NPROCESSORS_ONLN);
    case 0x62: return sysconf(_SC_PHYS_PAGES); case 0x63: return sysconf(_SC_PHYS_PAGES) / 2; case 0x64: return 200809L; case 0x6f: return 255;
    case 0x92: return 65536; case 0x8f: return 131072; case 0x91: case 0x94: case 0x97: return 64; case 0x95: return 4194304; case 0x90: case 0x93: case 0x96: return 8; }
  errno = EINVAL; return -1; }
F(int, __system_property_get, const char *n, char *v) {
  static const char *kv[][2] = { { "ro.build.version.sdk", "34" }, { "ro.build.version.release", "14" }, { "ro.product.manufacturer", "Apple" }, { "ro.product.model", "iPhone" }, { "ro.product.brand", "Apple" },
    { "ro.product.cpu.abi", "arm64-v8a" }, { "ro.product.cpu.abilist", "arm64-v8a" }, { "ro.product.cpu.abilist64", "arm64-v8a" }, { "ro.hardware", "iphone" }, { "ro.board.platform", "apple" }, { "ro.product.device", "iphone" }, { "ro.debuggable", "0" }, { "ro.build.type", "user" }, { "ro.build.tags", "release-keys" } };
  for (size_t i = 0; i < sizeof kv / sizeof *kv; i++) if (!strcmp(n, kv[i][0])) { strcpy(v, kv[i][1]); return (int)strlen(v); }
  v[0] = 0; return 0; }
struct pi { char n[128]; };
F(const void *, __system_property_find, const char *n) { char v[92]; if (!lxs___system_property_get(n, v)) return NULL; struct pi *p = calloc(1, sizeof *p); snprintf(p->n, sizeof p->n, "%s", n); return p; }
F(int, __system_property_read, const struct pi *p, char *n, char *v) { if (n) snprintf(n, 32, "%s", p->n); return lxs___system_property_get(p->n, v); }
F(void, __system_property_read_callback, const struct pi *p, void (*cb)(void *, const char *, const char *, uint32_t), void *c) { char v[92]; lxs___system_property_get(p->n, v); cb(c, p->n, v, 1); }
F(int, __system_property_set, const char *n, const char *v) { (void)n; (void)v; return -1; }
F(int, android_get_device_api_level, void) { return 34; }
F(int, android_get_application_target_sdk_version, void) { return 34; }
F(int, get_nprocs, void) { return (int)sysconf(_SC_NPROCESSORS_ONLN); }
F(int, get_nprocs_conf, void) { return (int)sysconf(_SC_NPROCESSORS_CONF); }
F(const char *, getprogname, void) { return "app"; }
F(void, android_fdsan_close_with_tag, int fd, uint64_t t) { (void)t; close(fd); }
F(uint64_t, android_fdsan_create_owner_tag, int t, uint64_t v) { return ((uint64_t)t << 56) | (v & 0xffffffffffffffull); }
F(void, android_fdsan_exchange_owner_tag, int fd, uint64_t a, uint64_t b) { (void)fd; (void)a; (void)b; }
F(int, ASharedMemory_create, const char *n, size_t s) { int fd = memfd_create(n ? n : "shm", MFD_CLOEXEC); if (fd >= 0) (void)!ftruncate(fd, (off_t)s); return fd; }
F(size_t, ASharedMemory_getSize, int fd) { struct stat s; return fstat(fd, &s) ? 0 : (size_t)s.st_size; }
F(int, ASharedMemory_setProt, int fd, int p) { (void)fd; (void)p; return 0; }
F(int, __cxa_atexit, void (*f)(void *), void *a, void *d) { (void)f; (void)a; (void)d; return 0; }   // the app never exits by itself: nothing to clean up
F(void, __cxa_finalize, void *d) { (void)d; }
F(int, atexit, void (*f)(void)) { (void)f; return 0; }
F(int, __cxa_thread_atexit_impl, void (*f)(void *), void *a, void *d) { (void)d; extern int __cxa_thread_atexit_impl(void (*)(void *), void *, void *); static char dso; return __cxa_thread_atexit_impl(f, a, &dso); }
F(int, pthread_atfork, void (*a)(void), void (*b)(void), void (*c)(void)) { (void)a; (void)b; (void)c; return 0; }
F(int, __register_atfork, void (*a)(void), void (*b)(void), void (*c)(void), void *d) { (void)a; (void)b; (void)c; (void)d; return 0; }
F(int, fork, void) { errno = ENOSYS; return -1; }   // an iPhone app can't start processes
F(int, vfork, void) { errno = ENOSYS; return -1; }
F(int, system, const char *c) { (void)c; errno = ENOSYS; return -1; }
F(void *, popen, const char *c, const char *m) { (void)c; (void)m; errno = ENOSYS; return NULL; }

// ---------- checked versions of string functions ----------
F(size_t, __strlen_chk, const char *s, size_t n) { (void)n; return strlen(s); }
F(char *, __strchr_chk, const char *s, int c, size_t n) { (void)n; return strchr(s, c); }
F(char *, __strrchr_chk, const char *s, int c, size_t n) { (void)n; return strrchr(s, c); }
F(void *, __memchr_chk, const void *s, int c, size_t n, size_t b) { (void)b; return memchr(s, c, n); }
F(void *, __memrchr_chk, const void *s, int c, size_t n, size_t b) { (void)b; return memrchr(s, c, n); }
F(char *, __strncpy_chk2, char *d, const char *s, size_t n, size_t dn, size_t sn) { (void)dn; (void)sn; return strncpy(d, s, n); }
F(size_t, __strlcpy_chk, char *d, const char *s, size_t n, size_t b) { (void)b; return strlcpy(d, s, n); }
F(size_t, __strlcat_chk, char *d, const char *s, size_t n, size_t b) { (void)b; return strlcat(d, s, n); }
F(ssize_t, __write_chk, int fd, const void *p, size_t n, size_t b) { (void)b; return write(fd, p, n); }
F(ssize_t, __pwrite64_chk, int fd, const void *p, size_t n, off_t o, size_t b) { (void)b; return pwrite(fd, p, n, o); }
F(mode_t, __umask_chk, mode_t m) { return umask(m); }
F(size_t, __fwrite_chk, const void *p, size_t s, size_t n, void *f, size_t b) { (void)b; return fwrite(p, s, n, lx_file(f)); }
F(void, __FD_SET_chk, int fd, unsigned long *s, size_t n) { (void)n; s[fd / 64] |= 1ul << (fd % 64); }
F(void, __FD_CLR_chk, int fd, unsigned long *s, size_t n) { (void)n; s[fd / 64] &= ~(1ul << (fd % 64)); }
F(int, __FD_ISSET_chk, int fd, const unsigned long *s, size_t n) { (void)n; return (s[fd / 64] >> (fd % 64)) & 1; }
F(char *, __readlink_chk, const char *p, char *b, size_t n, size_t c) { (void)c; return (char *)readlink(p, b, n); }

// ---------- the network: Android's addrinfo has its last pointers in another order; the bench is a phone with no network ----------
F(int, getaddrinfo, const char *n, const char *s, const void *h, void **o) { (void)n; (void)s; (void)h; *o = NULL; return 8 /* EAI_NONAME */; }
F(void, freeaddrinfo, void *a) { (void)a; }
F(const char *, gai_strerror, int e) { (void)e; return "no network on the test bench"; }
F(int, prctl, int op, unsigned long a, unsigned long b, unsigned long c, unsigned long d) { if (op == 0x53564d41) return 0; return prctl(op, a, b, c, d); }

// ---------- everything else: Linux's own ----------
void *bench_sys(const char *n) {
  static void *z, *gcc, *m; if (!z) { z = dlopen("libz.so.1", RTLD_NOW | RTLD_GLOBAL); gcc = dlopen("libgcc_s.so.1", RTLD_NOW | RTLD_GLOBAL); m = dlopen("libm.so.6", RTLD_NOW | RTLD_GLOBAL); }
  static void *c; if (!c) c = dlopen("libc.so.6", RTLD_NOW);
  void *p = c ? dlsym(c, n) : NULL; if (!p && m) p = dlsym(m, n); if (!p && z) p = dlsym(z, n); if (!p && gcc) p = dlsym(gcc, n); return p; }

// ---------- what the shared shim files ask of Apple's libc or of shim files the bench replaces ----------
uint64_t lx_va_gp(struct lx_va *a) { uint64_t v; if (a->gr_offs < 0) { v = *(uint64_t *)(a->gr_top + a->gr_offs); a->gr_offs += 8; } else { v = *(uint64_t *)a->stack; a->stack += 8; } return v; }
double lx_va_fp(struct lx_va *a) { double v; if (a->vr_offs < 0) { v = *(double *)(a->vr_top + a->vr_offs); a->vr_offs += 16; } else { v = *(double *)a->stack; a->stack += 8; } return v; }
#include <pthread.h>
int pthread_cond_timedwait_relative_np(pthread_cond_t *c, pthread_mutex_t *m, const struct timespec *r) {
  struct timespec t; clock_gettime(CLOCK_MONOTONIC, &t); t.tv_sec += r->tv_sec; t.tv_nsec += r->tv_nsec; if (t.tv_nsec >= 1000000000) { t.tv_nsec -= 1000000000; t.tv_sec++; }
  return pthread_cond_clockwait(c, m, CLOCK_MONOTONIC, &t); }
int pthread_threadid_np(pthread_t t, uint64_t *id) { (void)t; *id = (uint64_t)gettid(); return 0; }
static void *stack_(pthread_t t, size_t *n) { pthread_attr_t a; void *b = NULL; *n = 0; if (!pthread_getattr_np(t, &a)) { pthread_attr_getstack(&a, &b, n); pthread_attr_destroy(&a); } return b; }
void *pthread_get_stackaddr_np(pthread_t t) { size_t n; char *b = stack_(t, &n); return b + n; }
size_t pthread_get_stacksize_np(pthread_t t) { size_t n; stack_(t, &n); return n; }
int lx_sig_in(int s) { return s; }
void lx_backtrace(const char *why) { char n[17] = ""; prctl(PR_GET_NAME, n, 0, 0, 0); fprintf(stderr, "lx: %s (thread %d \"%s\")\n", why ? why : "", gettid(), n); bench_backtrace(__builtin_frame_address(0), NULL, ""); }
F(int, clock_gettime, int c, struct timespec *t) { return clock_gettime(c, t); }
F(ssize_t, recvfrom, int s, void *b, size_t n, int f, void *a, void *l) { return recvfrom(s, b, n, f, a, l); }
