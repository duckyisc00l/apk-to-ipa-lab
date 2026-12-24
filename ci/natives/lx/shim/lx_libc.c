// lx shim, part 1: the pieces of Android's C library (bionic) whose layout or numbers differ from iOS.
// Functions with the same layout on both go straight to iOS (passthrough.txt); everything here is named lxs_<name>
// and the translator binds the Android name to it. Data objects use LXD so mknames.sh finds them too.
#include "lx_shim.h"
#include <ctype.h>
#include <errno.h>
#include <mach/mach.h>
#include <malloc/malloc.h>
#include <fcntl.h>
#include <pthread.h>
#include <sched.h>
#include <stdatomic.h>
#include <stdlib.h>
#include <string.h>
#include <sys/mman.h>
#include <sys/stat.h>
#include <sys/sysctl.h>
#include <sys/time.h>
#include <sys/ioctl.h>
#include <dirent.h>
#include <time.h>
#include <unistd.h>
#include <dlfcn.h>
#include <syslog.h>
#include <os/log.h>
#include <math.h>
#define LXD(type, name) type lxs_##name

// ---------- errno: iOS's own errno slot always holds iOS numbers (shims and passthrough functions alike). __errno hands
// Android code a per-thread slot holding the Linux number; a value Android code wrote there is copied back to iOS's
// slot the next time __errno is called, unless an iOS call has set errno since (then that newer value wins). ----------
static const short d2l[] = {
  [EAGAIN]=11, [EDEADLK]=35, [ENAMETOOLONG]=36, [ENOLCK]=37, [ENOSYS]=38, [ENOTEMPTY]=39, [ELOOP]=40,
  [ENOMSG]=42, [EIDRM]=43, [ENOSTR]=60, [ENODATA]=61, [ETIME]=62, [ENOSR]=63, [ENOLINK]=67, [EPROTO]=71,
  [EMULTIHOP]=72, [EBADMSG]=74, [EOVERFLOW]=75, [EILSEQ]=84, [EUSERS]=87, [ENOTSOCK]=88, [EDESTADDRREQ]=89,
  [EMSGSIZE]=90, [EPROTOTYPE]=91, [ENOPROTOOPT]=92, [EPROTONOSUPPORT]=93, [ESOCKTNOSUPPORT]=94, [EOPNOTSUPP]=95,
  [ENOTSUP]=95, [EPFNOSUPPORT]=96, [EAFNOSUPPORT]=97, [EADDRINUSE]=98, [EADDRNOTAVAIL]=99, [ENETDOWN]=100,
  [ENETUNREACH]=101, [ENETRESET]=102, [ECONNABORTED]=103, [ECONNRESET]=104, [ENOBUFS]=105, [EISCONN]=106,
  [ENOTCONN]=107, [ESHUTDOWN]=108, [ETOOMANYREFS]=109, [ETIMEDOUT]=110, [ECONNREFUSED]=111, [EHOSTDOWN]=112,
  [EHOSTUNREACH]=113, [EALREADY]=114, [EINPROGRESS]=115, [ESTALE]=116, [EDQUOT]=122, [ECANCELED]=125,
  [EOWNERDEAD]=130, [ENOTRECOVERABLE]=131,
};
int lx_errno_from_darwin(int e) { return (e > 0 && e < (int)(sizeof d2l / sizeof *d2l) && d2l[e]) ? d2l[e] : e; }
int lx_errno_to_darwin(int e) {
  if (e <= 34 && e != 11) return e;
  for (int i = 1; i < (int)(sizeof d2l / sizeof *d2l); i++) if (d2l[i] == e) return i;
  return e;
}
void lx_set_errno(void) {}
static _Thread_local int e_slot, e_given, e_given_darwin;
LXS(int *, __errno, void) {
  int d = errno;
  if (e_slot != e_given && d == e_given_darwin) d = errno = lx_errno_to_darwin(e_slot);   // Android code wrote it last
  e_slot = e_given = lx_errno_from_darwin(d); e_given_darwin = d;
  return &e_slot;
}
#define FAILS(r) do { if ((r) == -1) lx_set_errno(); } while (0)
// the first files the translated code fails to open, so a game that stops starting shows what it looked for
void lx_open_miss(const char *p, int e) {
  static atomic_int n; if (!p || atomic_fetch_add(&n, 1) >= 40) return;
  fprintf(stderr, "lx: open %s: %s\n", p, strerror(e));
}
// the first paths that stat, access or realpath find missing (engines check a file is there before they load it)
void lx_stat_miss(const char *what, const char *p, int e) {
  static atomic_int n; if (!p || atomic_fetch_add(&n, 1) >= 40) return;
  fprintf(stderr, "lx: %s %s: %s\n", what, p, strerror(e));
}
#define OPENFAIL(fd, p) do { if ((fd) == -1) { int e_ = errno; lx_open_miss(p, e_); errno = e_; lx_set_errno(); } } while (0)
#define W(ret, name, params, args) ret lxs_##name params { ret r = name args; FAILS(r); return r; }
#define pread64 pread
#define pwrite64 pwrite
#define lseek64 lseek
#define ftruncate64 ftruncate
LXS(char *, strerror, int e) { return strerror(lx_errno_to_darwin(e)); }
LXS(int, strerror_r, int e, char *b, size_t n) { return strerror_r(lx_errno_to_darwin(e), b, n); }
LXS(void, perror, const char *s) { perror(s); }

// ---------- stack protector, aborts ----------
LXD(uintptr_t, __stack_chk_guard) = 0x5ADC0FFEE15CA7E5;
LXS(void, __stack_chk_fail, void) { lx_log(7, "lx", "stack corruption detected in translated code"); abort(); }
LXS(void, __assert2, const char *f, int l, const char *fn, const char *e) {
  char b[512]; snprintf(b, sizeof b, "%s:%d: %s: assertion \"%s\" failed", f, l, fn, e); lx_log(7, "lx", b); abort(); }
LXS(void, __assert, const char *f, int l, const char *e) { lxs___assert2(f, l, "?", e); }

// ---------- open / file descriptors ----------
static int oflags(int f) {
  int d = f & 3;
  if (f & 0x40) d |= O_CREAT;     if (f & 0x80) d |= O_EXCL;      if (f & 0x100) d |= O_NOCTTY;
  if (f & 0x200) d |= O_TRUNC;    if (f & 0x400) d |= O_APPEND;   if (f & 0x800) d |= O_NONBLOCK;
  if (f & 0x4000) d |= O_DIRECTORY; if (f & 0x8000) d |= O_NOFOLLOW; if (f & 0x80000) d |= O_CLOEXEC;
  if (f & 0x101000) d |= O_SYNC;
  return d;
}
static int oflags_back(int d) {
  int f = d & 3;
  if (d & O_NONBLOCK) f |= 0x800; if (d & O_APPEND) f |= 0x400; if (d & O_CREAT) f |= 0x40;
  if (d & O_TRUNC) f |= 0x200;    if (d & O_EXCL) f |= 0x80;     return f;
}
int lxv_open(uint64_t *r, struct lx_va *ap) { (void)ap; char b[1024]; int fd = open(lx_path((const char *)r[0], b, sizeof b), oflags((int)r[1]), (int)r[2]); OPENFAIL(fd, (const char *)r[0]); return fd; }
int lxv_openat(uint64_t *r, struct lx_va *ap) {
  (void)ap; int dfd = (int)r[0] == -100 ? AT_FDCWD : (int)r[0];
  char b[1024]; int fd = openat(dfd, lx_path((const char *)r[1], b, sizeof b), oflags((int)r[2]), (int)r[3]); OPENFAIL(fd, (const char *)r[1]); return fd; }
LXS(int, __open_2, const char *p, int f) { char b[1024]; int fd = open(lx_path(p, b, sizeof b), oflags(f)); OPENFAIL(fd, p); return fd; }
LXS(int, __openat_2, int dfd, const char *p, int f) { char b[1024]; int fd = openat(dfd == -100 ? AT_FDCWD : dfd, lx_path(p, b, sizeof b), oflags(f)); FAILS(fd); return fd; }
LXS(int, creat, const char *p, mode_t m) { int fd = creat(p, m); FAILS(fd); return fd; }
int lxv_fcntl(uint64_t *r, struct lx_va *ap) {
  (void)ap; int fd = (int)r[0], cmd = (int)r[1]; long a = (long)r[2], res;
  switch (cmd) {
    case 0: res = fcntl(fd, F_DUPFD, (int)a); break;
    case 1: res = fcntl(fd, F_GETFD); break;
    case 2: res = fcntl(fd, F_SETFD, (int)a); break;
    case 3: res = fcntl(fd, F_GETFL); if (res != -1) res = oflags_back((int)res); break;
    case 4: res = fcntl(fd, F_SETFL, oflags((int)a)); break;
    case 1030: res = fcntl(fd, F_DUPFD_CLOEXEC, (int)a); break;
    default: errno = EINVAL; res = -1;
  }
  FAILS(res); return (int)res;
}
int lxv_ioctl(uint64_t *r, struct lx_va *ap) {
  (void)ap; int fd = (int)r[0]; unsigned long req = r[1]; long res;
  if (req == 0x541B) res = ioctl(fd, FIONREAD, (void *)r[2]);          // FIONREAD
  else if (req == 0x5421) res = ioctl(fd, FIONBIO, (void *)r[2]);     // FIONBIO
  else { errno = ENOTTY; res = -1; }
  FAILS(res); return (int)res;
}
W(ssize_t, read, (int fd, void *b, size_t n), (fd, b, n))
// an eventfd here is a pipe whose reading end the app holds: a plain write() to it (libcurl's wake-up, Unreal 5 Dec 22:
// "Wakeup is unavailable or failed") goes to the writing end
int lx_efd_w(int r);
LXS(ssize_t, write, int fd, const void *b, size_t n) { int w = lx_efd_w(fd); ssize_t r = write(w >= 0 ? w : fd, b, n); FAILS(r); return r; }
W(ssize_t, pread64, (int fd, void *b, size_t n, off_t o), (fd, b, n, o))
W(ssize_t, pwrite64, (int fd, const void *b, size_t n, off_t o), (fd, b, n, o))
W(ssize_t, pread, (int fd, void *b, size_t n, off_t o), (fd, b, n, o))
W(ssize_t, pwrite, (int fd, const void *b, size_t n, off_t o), (fd, b, n, o))
W(int, close, (int fd), (fd))
W(off_t, lseek, (int fd, off_t o, int w), (fd, o, w))
W(off_t, lseek64, (int fd, off_t o, int w), (fd, o, w))
W(int, dup, (int fd), (fd))
W(int, dup2, (int a, int b), (a, b))
W(int, pipe, (int *p), (p))
LXS(int, pipe2, int *p, int fl) {
  if (pipe(p)) { lx_set_errno(); return -1; }
  for (int i = 0; i < 2; i++) { if (fl & 0x80000) fcntl(p[i], F_SETFD, FD_CLOEXEC); if (fl & 0x800) fcntl(p[i], F_SETFL, O_NONBLOCK); }
  return 0;
}
W(int, fsync, (int fd), (fd))
LXS(int, fdatasync, int fd) { return lxs_fsync(fd); }
W(int, ftruncate, (int fd, off_t l), (fd, l))
W(int, ftruncate64, (int fd, off_t l), (fd, l))
LXS(int, truncate, const char *p, off_t l) { char t[1024]; int r = truncate(lx_path(p, t, sizeof t), l); if (r) { int e_ = errno; lx_stat_miss("truncate", p, e_); errno = e_; } FAILS(r); return r; }
LXS(int, unlink, const char *p) { char t[1024]; int r = unlink(lx_path(p, t, sizeof t)); if (r && errno != ENOENT) { int e_ = errno; lx_stat_miss("unlink", p, e_); errno = e_; } FAILS(r); return r; }
LXS(int, rmdir, const char *p) { char t[1024]; int r = rmdir(lx_path(p, t, sizeof t)); if (r) { int e_ = errno; lx_stat_miss("rmdir", p, e_); errno = e_; } FAILS(r); return r; }
LXS(int, mkdir, const char *p, mode_t m) { char t[1024]; int r = mkdir(lx_path(p, t, sizeof t), m); if (r && errno != EEXIST) { int e_ = errno; lx_stat_miss("mkdir", p, e_); errno = e_; } FAILS(r); return r; }
LXS(int, rename, const char *a, const char *b) { int r = rename(a, b); if (r) { int e_ = errno; lx_stat_miss("rename", a, e_); errno = e_; } FAILS(r); return r; }
W(int, link, (const char *a, const char *b), (a, b))
W(int, symlink, (const char *a, const char *b), (a, b))
LXS(ssize_t, readlink, const char *p, char *b, size_t n) { char t[1024]; ssize_t r = readlink(lx_path(p, t, sizeof t), b, n); FAILS(r); return r; }
W(int, chdir, (const char *p), (p))
LXS(int, chmod, const char *p, mode_t m) { char t[1024]; int r = chmod(lx_path(p, t, sizeof t), m); if (r) { int e_ = errno; lx_stat_miss("chmod", p, e_); errno = e_; } FAILS(r); return r; }
W(int, fchmod, (int fd, mode_t m), (fd, m))
LXS(int, access, const char *p, int m) { char t[1024]; int r = access(lx_path(p, t, sizeof t), m); if (r) { int e_ = errno; lx_stat_miss("access", p, e_); errno = e_; } FAILS(r); return r; }
LXS(int, faccessat, int d, const char *p, int m, int f) { char t[1024]; p = lx_path(p, t, sizeof t); int r = faccessat(d == -100 ? AT_FDCWD : d, p, m, f ? AT_EACCESS : 0); if (r) { int e_ = errno; lx_stat_miss("faccessat", p, e_); errno = e_; } FAILS(r); return r; }
LXS(int, unlinkat, int d, const char *p, int f) { int r = unlinkat(d == -100 ? AT_FDCWD : d, p, (f & 0x200) ? AT_REMOVEDIR : 0); FAILS(r); return r; }
LXS(int, mkdirat, int d, const char *p, mode_t m) { int r = mkdirat(d == -100 ? AT_FDCWD : d, p, m); FAILS(r); return r; }
LXS(int, renameat, int a, const char *p, int b, const char *q) { int r = renameat(a == -100 ? AT_FDCWD : a, p, b == -100 ? AT_FDCWD : b, q); FAILS(r); return r; }
LXS(char *, getcwd, char *b, size_t n) { char *r = getcwd(b, n); if (!r) lx_set_errno(); return r; }
LXS(char *, realpath, const char *p, char *b) { char *r = (p && (!strncmp(p, "/proc/", 6) || !strncmp(p, "/sys/", 5))) ? (b ? strcpy(b, p) : strdup(p)) : realpath(p, b); if (!r) { int e_ = errno; lx_stat_miss("realpath", p, e_); errno = e_; lx_set_errno(); } return r; }

// ---------- struct stat (bionic arm64: 128 bytes) ----------
struct lx_stat { uint64_t dev, ino; uint32_t mode, nlink, uid, gid; uint64_t rdev, pad1; int64_t size; int32_t blksize, pad2;
                 int64_t blocks; struct timespec atim, mtim, ctim; uint32_t unused[2]; };
static void cvt_stat(const struct stat *s, struct lx_stat *o) {
  memset(o, 0, sizeof *o);
  o->dev = s->st_dev; o->ino = s->st_ino; o->mode = s->st_mode; o->nlink = s->st_nlink; o->uid = s->st_uid; o->gid = s->st_gid;
  o->rdev = s->st_rdev; o->size = s->st_size; o->blksize = s->st_blksize; o->blocks = s->st_blocks;
  o->atim = s->st_atimespec; o->mtim = s->st_mtimespec; o->ctim = s->st_ctimespec;
}
#define STATW(name, params, call) int lxs_##name params { struct stat s; char t[1024]; (void)t; int r = call; if (r) { lx_set_errno(); return r; } cvt_stat(&s, o); return 0; }
#define STATP(name, call) int lxs_##name(const char *p, struct lx_stat *o) { struct stat s; char t[1024]; int r = call; \
  if (r) { int e_ = errno; lx_stat_miss(#name, p, e_); errno = e_; lx_set_errno(); return r; } cvt_stat(&s, o); return 0; }
STATP(stat, stat(lx_path(p, t, sizeof t), &s))
STATP(stat64, stat(lx_path(p, t, sizeof t), &s))
STATP(lstat, lstat(lx_path(p, t, sizeof t), &s))
STATP(lstat64, lstat(lx_path(p, t, sizeof t), &s))
STATW(fstat, (int fd, struct lx_stat *o), fstat(fd, &s))
STATW(fstat64, (int fd, struct lx_stat *o), fstat(fd, &s))
STATW(fstatat, (int d, const char *p, struct lx_stat *o, int f), fstatat(d == -100 ? AT_FDCWD : d, lx_path(p, t, sizeof t), &s, (f & 0x100) ? AT_SYMLINK_NOFOLLOW : 0))
STATW(fstatat64, (int d, const char *p, struct lx_stat *o, int f), fstatat(d == -100 ? AT_FDCWD : d, lx_path(p, t, sizeof t), &s, (f & 0x100) ? AT_SYMLINK_NOFOLLOW : 0))

// ---------- directories (bionic struct dirent: ino, off, reclen, type, name[256]) ----------
struct lx_dirent { uint64_t ino; int64_t off; uint16_t reclen; uint8_t type; char name[256]; };
static _Thread_local struct lx_dirent dent;
LXS(DIR *, opendir, const char *p) { char t[1024]; DIR *d = opendir(lx_path(p, t, sizeof t)); if (!d) lx_set_errno(); return d; }
LXS(struct lx_dirent *, readdir, DIR *d) {
  struct dirent *e = readdir(d);
  if (!e) return NULL;
  dent.ino = e->d_ino; dent.off = 0; dent.reclen = sizeof dent; dent.type = e->d_type;
  strlcpy(dent.name, e->d_name, sizeof dent.name);
  return &dent;
}
LXS(struct lx_dirent *, readdir64, DIR *d) { return lxs_readdir(d); }

// ---------- memory ----------
static int mflags(int f) {
  int d = f & 3;
  if (f & 0x10) d |= MAP_FIXED; if (f & 0x20) d |= MAP_ANON; if (f & 0x4000) d |= MAP_NORESERVE;
  return d;
}
LXS(void *, mmap, void *a, size_t n, int p, int f, int fd, off_t o) {
  void *r = mmap(a, n, p, mflags(f), (f & 0x20) ? -1 : fd, o); if (r != MAP_FAILED) return r;
  int e = errno;
  // engines reserve addresses far ahead of use (Unreal 5: 48 GB at once, see unreal.py; Unity: 256 MB for each of its
  // heaps). An iPhone gives an app about 50 GB from iPhone 12 on and a few GB before that. An engine that is refused
  // usually ends right here, and this line is then the only trace of why
  if (n >= (size_t)128 << 20) { char m[220]; snprintf(m, sizeof m, "mmap: %.2f GB of addresses in one piece refused (%s): this iPhone has no more to give the app, unless it's signed with extended-virtual-addressing", (double)n / (1 << 30), strerror(e)); lx_log(6, "lx", m); }
  errno = e; lx_set_errno(); return r; }
LXS(void *, mmap64, void *a, size_t n, int p, int f, int fd, off_t o) { return lxs_mmap(a, n, p, f, fd, o); }
W(int, munmap, (void *a, size_t n), (a, n))
W(int, mprotect, (void *a, size_t n, int p), (a, n, p))
// Linux's madvise. DONTNEED (4) gives pages back at once, and they read as zeros from then on: allocators count on both (a
// "clean" block isn't cleared again). FREE (8) gives them back when memory runs short. A mapped file's pages stay, and so
// does everything else, which is only advice.
static int own_memory(uintptr_t a, uintptr_t *end, int *prot) {   // memory the app made itself, not a file or shared
  vm_address_t at = a; vm_size_t size = 0; vm_region_extended_info_data_t i; mach_msg_type_number_t c = VM_REGION_EXTENDED_INFO_COUNT; mach_port_t obj = MACH_PORT_NULL;
  if (vm_region_64(mach_task_self(), &at, &size, VM_REGION_EXTENDED_INFO, (vm_region_info_t)&i, &c, &obj) != KERN_SUCCESS || at > a) return 0;
  *end = at + size; *prot = i.protection;
  return !i.external_pager && i.share_mode != SM_SHARED && i.share_mode != SM_TRUESHARED && i.share_mode != SM_SHARED_ALIASED;
}
static void clear_part(uintptr_t a, uintptr_t e) { uintptr_t end = 0; int p = 0; if (a < e && own_memory(a, &end, &p) && (p & 3) == 3 && end >= e) memset((void *)a, 0, e - a); }
LXS(int, madvise, void *a, size_t n, int adv) {
  uintptr_t pg = (uintptr_t)getpagesize() - 1, from = (uintptr_t)a, to = from + n, s = (from + pg) & ~pg, e = to & ~pg;
  if (adv == 8) { if (s < e) (void)madvise((void *)s, e - s, MADV_FREE_REUSABLE); return 0; }
  if (adv != 4 || !n) return 0;
  // Android's pages are 4 KB and iPhone's 16: what sticks out of whole pages is cleared by hand
  if (s > e) { clear_part(from, to); return 0; }
  clear_part(from, s); clear_part(e, to);
  while (s < e) {
    uintptr_t end = 0; int p = 0, own = own_memory(s, &end, &p);
    if (end <= s) break;
    if (end > e) end = e;
    if (own) (void)mmap((void *)s, end - s, p, MAP_FIXED | MAP_PRIVATE | MAP_ANON, -1, 0);
    s = end;
  }
  return 0;
}
LXS(void *, memalign, size_t al, size_t n) { void *p = NULL; if (al < sizeof(void *)) al = sizeof(void *); return posix_memalign(&p, al, n) ? NULL : p; }
LXS(void *, pvalloc, size_t n) { return valloc((n + 16383) & ~(size_t)16383); }
LXS(size_t, malloc_usable_size, const void *p) { return malloc_size(p); }

// ---------- time ----------
static clockid_t clk(int c) {
  switch (c) { case 0: case 5: return CLOCK_REALTIME; case 2: return CLOCK_PROCESS_CPUTIME_ID; case 3: return CLOCK_THREAD_CPUTIME_ID;
               case 4: return CLOCK_MONOTONIC_RAW; case 1: case 6: case 7: case 9: default: return CLOCK_MONOTONIC; }
}
LXS(int, clock_gettime, int c, struct timespec *t) { int r = clock_gettime(clk(c), t); FAILS(r); return r; }
LXS(int, clock_getres, int c, struct timespec *t) { int r = clock_getres(clk(c), t); FAILS(r); return r; }
LXS(int, clock_nanosleep, int c, int f, const struct timespec *t, struct timespec *rem) {
  struct timespec now, d = *t;
  if (f & 1) { clock_gettime(clk(c), &now); d.tv_sec -= now.tv_sec; d.tv_nsec -= now.tv_nsec;
    if (d.tv_nsec < 0) { d.tv_nsec += 1000000000; d.tv_sec--; } if (d.tv_sec < 0) return 0; }
  return nanosleep(&d, rem) ? lx_errno_from_darwin(errno) : 0;
}
W(int, nanosleep, (const struct timespec *a, struct timespec *b), (a, b))

// ---------- system info ----------
// numbers are bionic's (libc/include/sys/sysconf.h), not glibc's: the code calling this was built against bionic.
// Godot asked for the processor count with 0x61 and, read as glibc's numbering, got an error, so it started no
// worker threads and its physics stopped on an empty thread list.
LXS(long, sysconf, int n) {
  switch (n) {
    case 0x00: return 4096 * 32;                                // _SC_ARG_MAX
    case 0x05: return 1024;                                     // _SC_CHILD_MAX
    case 0x06: return 100;                                      // _SC_CLK_TCK
    case 0x0a: return sysconf(_SC_NGROUPS_MAX);
    case 0x0b: return sysconf(_SC_OPEN_MAX);
    case 0x1b: return sysconf(_SC_STREAM_MAX);
    case 0x26: return sysconf(_SC_IOV_MAX);
    case 0x27: case 0x28: return getpagesize();                 // _SC_PAGESIZE / _SC_PAGE_SIZE
    case 0x47: case 0x48: return 1024;                          // _SC_GETGR_R_SIZE_MAX / _SC_GETPW_R_SIZE_MAX
    case 0x49: return 256;                                      // _SC_LOGIN_NAME_MAX
    case 0x4b: return 1024;                                     // _SC_THREAD_KEYS_MAX
    case 0x4c: return 16384;                                    // _SC_THREAD_STACK_MIN
    case 0x4d: return -1;                                       // _SC_THREAD_THREADS_MAX: no limit
    case 0x60: return sysconf(_SC_NPROCESSORS_CONF);
    case 0x61: return sysconf(_SC_NPROCESSORS_ONLN);
    case 0x62: return sysconf(_SC_PHYS_PAGES);
    case 0x63: return sysconf(_SC_PHYS_PAGES) / 2;              // _SC_AVPHYS_PAGES
    case 0x64: return 200809L;                                  // _SC_MONOTONIC_CLOCK
    case 0x6f: return 255;                                      // _SC_HOST_NAME_MAX
    case 0x92: return 64 * 1024;                                // _SC_LEVEL1_DCACHE_SIZE
    case 0x8f: return 128 * 1024;                               // _SC_LEVEL1_ICACHE_SIZE
    case 0x91: case 0x94: case 0x97: return 64;                 // cache line sizes
    case 0x95: return 4 * 1024 * 1024;                          // _SC_LEVEL2_CACHE_SIZE
    case 0x90: case 0x93: case 0x96: return 8;                  // cache ways
  }
  errno = EINVAL; return -1;
}
LXS(int, get_nprocs, void) { return (int)sysconf(_SC_NPROCESSORS_ONLN); }
LXS(int, get_nprocs_conf, void) { return (int)sysconf(_SC_NPROCESSORS_CONF); }
LXS(unsigned long, getauxval, unsigned long t) {
  if (t == 16) return (1<<0)|(1<<1)|(1<<3)|(1<<4)|(1<<5)|(1<<6)|(1<<7)|(1<<8)|(1<<9)|(1<<10)|(1<<12)|(1<<13)|(1<<14)|(1<<15)|(1<<16)|(1<<20);
  if (t == 6) return getpagesize();
  if (t == 26) return 0;   // AT_HWCAP2
  errno = ENOENT; return 0;
}
LXS(int, android_get_device_api_level, void) { return 33; }
LXS(int, android_get_application_target_sdk_version, void) { return 33; }
LXS(int, __system_property_get, const char *k, char *v) {
  static const char *kv[][2] = { {"ro.build.version.sdk", "33"}, {"ro.build.version.release", "13"}, {"ro.product.manufacturer", "Apple"},
    {"ro.product.brand", "Apple"}, {"ro.product.model", "iPhone"}, {"ro.product.cpu.abi", "arm64-v8a"}, {"ro.hardware", "apple"},
    {"ro.build.characteristics", "default"}, {"ro.kernel.qemu", "0"}, {"ro.debuggable", "0"} };
  for (size_t i = 0; i < sizeof kv / sizeof *kv; i++) if (!strcmp(k, kv[i][0])) { strcpy(v, kv[i][1]); return (int)strlen(v); }
  v[0] = 0; return 0;
}
LXS(const void *, __system_property_find, const char *k) { (void)k; return NULL; }
LXS(pid_t, gettid, void) { uint64_t t; pthread_threadid_np(NULL, &t); return (pid_t)t; }
LXS(int, sched_getcpu, void) { return 0; }
// ---------- futex: Linux's wait-on-an-address. Unity's threads wait with it and spun at full speed when it failed
// (Dec 22). Waiters sleep on one of 256 condition variables picked by address; a wake wakes that whole group, and
// each waiter checks its word again, as futex callers always do ----------
static struct { pthread_mutex_t m; pthread_cond_t c; int waiters; } fx[256];
static pthread_once_t fx_once = PTHREAD_ONCE_INIT;
static void fx_init(void) { for (int i = 0; i < 256; i++) { pthread_mutex_init(&fx[i].m, NULL); pthread_cond_init(&fx[i].c, NULL); } }
static int fx_wake(int *u, int n) {
  int k = (int)(((uintptr_t)u >> 2) & 255), w;
  pthread_mutex_lock(&fx[k].m); w = fx[k].waiters < n ? fx[k].waiters : n; if (fx[k].waiters) pthread_cond_broadcast(&fx[k].c);
  pthread_mutex_unlock(&fx[k].m); return w;
}
static long lx_futex(int *u, int op, int val, const struct timespec *ts, int *u2, int val3) {
  pthread_once(&fx_once, fx_init);
  int cmd = op & 127;
  if (cmd == 0 || cmd == 9) {   // FUTEX_WAIT, FUTEX_WAIT_BITSET (absolute time, CLOCK_REALTIME if flag 256)
    int k = (int)(((uintptr_t)u >> 2) & 255), r = 0;
    struct timespec abs;
    if (ts) {
      struct timespec now; clock_gettime(CLOCK_REALTIME, &now);
      if (cmd == 0) { abs.tv_sec = now.tv_sec + ts->tv_sec; abs.tv_nsec = now.tv_nsec + ts->tv_nsec; }
      else if (op & 256) abs = *ts;
      else { struct timespec m; clock_gettime(CLOCK_MONOTONIC, &m);
             abs.tv_sec = now.tv_sec + (ts->tv_sec - m.tv_sec); abs.tv_nsec = now.tv_nsec + (ts->tv_nsec - m.tv_nsec); }
      while (abs.tv_nsec >= 1000000000) { abs.tv_nsec -= 1000000000; abs.tv_sec++; }
      while (abs.tv_nsec < 0) { abs.tv_nsec += 1000000000; abs.tv_sec--; }
    }
    pthread_mutex_lock(&fx[k].m);
    if (__atomic_load_n(u, __ATOMIC_SEQ_CST) != val) { pthread_mutex_unlock(&fx[k].m); errno = EAGAIN; return -1; }
    fx[k].waiters++;
    r = ts ? pthread_cond_timedwait(&fx[k].c, &fx[k].m, &abs) : pthread_cond_wait(&fx[k].c, &fx[k].m);
    fx[k].waiters--;
    pthread_mutex_unlock(&fx[k].m);
    if (r == ETIMEDOUT) { errno = ETIMEDOUT; return -1; }
    return 0;
  }
  if (cmd == 1 || cmd == 10) return fx_wake(u, val);   // FUTEX_WAKE, FUTEX_WAKE_BITSET
  if (cmd == 3 || cmd == 4) {   // FUTEX_REQUEUE, FUTEX_CMP_REQUEUE: wake everyone on both words instead
    if (cmd == 4 && __atomic_load_n(u, __ATOMIC_SEQ_CST) != val3) { errno = EAGAIN; return -1; }
    return fx_wake(u, 0x7fffffff) + fx_wake(u2, 0x7fffffff);
  }
  if (cmd == 5) {   // FUTEX_WAKE_OP
    int oparg = (val3 >> 12) & 0xfff, cmparg = val3 & 0xfff, opn = (val3 >> 28) & 7, cmp = (val3 >> 24) & 15, old;
    if (val3 & (8 << 28)) oparg = 1 << oparg;
    switch (opn) {
      case 0: old = __atomic_exchange_n(u2, oparg, __ATOMIC_SEQ_CST); break;
      case 1: old = __atomic_fetch_add(u2, oparg, __ATOMIC_SEQ_CST); break;
      case 2: old = __atomic_fetch_or(u2, oparg, __ATOMIC_SEQ_CST); break;
      case 3: old = __atomic_fetch_and(u2, ~oparg, __ATOMIC_SEQ_CST); break;
      default: old = __atomic_fetch_xor(u2, oparg, __ATOMIC_SEQ_CST); break;
    }
    int w = fx_wake(u, val), c = cmp == 0 ? old == cmparg : cmp == 1 ? old != cmparg : cmp == 2 ? old < cmparg :
                                 cmp == 3 ? old <= cmparg : cmp == 4 ? old > cmparg : old >= cmparg;
    if (c) w += fx_wake(u2, (int)(intptr_t)ts);
    return w;
  }
  errno = ENOSYS; return -1;
}
LXS(long, syscall, long n, long a, long b, long c, long d, long e, long f) {
  if (n == 178) return lxs_gettid();                          // __NR_gettid
  if (n == 278) { arc4random_buf((void *)a, (size_t)b); return b; }   // __NR_getrandom
  if (n == 98) return lx_futex((int *)a, (int)b, (int)c, (const struct timespec *)d, (int *)e, (int)f);   // __NR_futex
  if (n == 123) { int lxs_sched_getaffinity(pid_t, size_t, void *); lxs_sched_getaffinity((pid_t)a, (size_t)b, (void *)c); return b < 128 ? b : 128; }   // __NR_sched_getaffinity
  if (n == 122) return 0;                                     // __NR_sched_setaffinity
  if (n == 124) { sched_yield(); return 0; }                  // __NR_sched_yield
  if (n == 168) { if (a) *(unsigned *)a = 0; if (b) *(unsigned *)b = 0; return 0; }   // __NR_getcpu
  errno = ENOSYS; return -1;
}
LXS(ssize_t, getrandom, void *b, size_t n, unsigned f) { (void)f; arc4random_buf(b, n); return (ssize_t)n; }
LXS(int, prctl, int op, unsigned long a) {
  if (op == 15) pthread_setname_np((const char *)a);   // PR_SET_NAME
  else if (op == 16 && a) {   // PR_GET_NAME: up to 16 bytes with the NUL (callers pass the name on, e.g. to JNI's AttachCurrentThread)
    char *b = (char *)a; b[0] = 0;
    if (pthread_getname_np(pthread_self(), b, 16)) b[0] = 0;
    b[15] = 0;
  }
  return 0;
}

// ---------- ctype table (bionic's _ctype_: one byte of flags per char, offset by one for EOF) ----------
LXD(char, _ctype_)[257];
LXD(const char *, _tolower_tab_);
LXD(const char *, _toupper_tab_);
static short lotab[257], uptab[257];
__attribute__((constructor)) static void init_ctype(void) {
  for (int c = 0; c < 256; c++) {
    char f = 0;
    if (isupper(c)) f |= 01; if (islower(c)) f |= 02; if (isdigit(c)) f |= 04; if (isspace(c)) f |= 010;
    if (ispunct(c)) f |= 020; if (iscntrl(c)) f |= 040; if (isxdigit(c)) f |= 0100; if (c == ' ') f |= 0200;
    lxs__ctype_[c + 1] = c < 128 ? f : 0;
    lotab[c + 1] = tolower(c); uptab[c + 1] = toupper(c);
  }
  lotab[0] = uptab[0] = -1;
  lxs__tolower_tab_ = (const char *)lotab; lxs__toupper_tab_ = (const char *)uptab;
}
LXS(size_t, __ctype_get_mb_cur_max, void) { return MB_CUR_MAX; }

// ---------- atexit ----------
static struct { void (*f)(void *); void *a; } exits[512];
static atomic_int nexit;
LXS(int, __cxa_atexit, void (*f)(void *), void *a, void *dso) {
  (void)dso; int i = atomic_fetch_add(&nexit, 1); if (i >= 512) return 0; exits[i].f = f; exits[i].a = a; return 0; }
LXS(void, __cxa_finalize, void *dso) { (void)dso; }
LXS(int, atexit, void (*f)(void)) { return atexit(f); }
LXS(int, __register_atfork, void (*a)(void), void (*b)(void), void (*c)(void), void *d) { (void)d; return pthread_atfork(a, b, c); }

// ---------- logging ----------
void lx_log(int prio, const char *tag, const char *msg) {
  static const char *p = "??VDIWEF";
  fprintf(stderr, "%c/%s: %s\n", p[prio & 7], tag ? tag : "", msg);
}
LXS(int, __android_log_write, int prio, const char *tag, const char *msg) { lx_log(prio, tag, msg); return 1; }
LXS(int, __android_log_buf_write, int buf, int prio, const char *tag, const char *msg) { (void)buf; lx_log(prio, tag, msg); return 1; }
LXS(int, __android_log_vprint, int prio, const char *tag, const char *fmt, struct lx_va *ap) {
  char b[1024]; lx_vformat(b, sizeof b, fmt, ap); lx_log(prio, tag, b); return 1; }
int lxv_android_log_print(uint64_t *r, struct lx_va *ap) { return lxs___android_log_vprint((int)r[0], (const char *)r[1], (const char *)r[2], ap); }
int lxv_android_log_assert(uint64_t *r, struct lx_va *ap) {
  char b[1024]; if (r[2]) lx_vformat(b, sizeof b, (const char *)r[2], ap); else strcpy(b, (const char *)(r[0] ? r[0] : (uint64_t)"assert"));
  lx_log(7, (const char *)r[1], b); abort(); }
LXS(int, __android_log_is_loggable, int prio, const char *tag, int def) { (void)tag; (void)def; return prio >= 3; }
LXS(void, __android_log_set_minimum_priority, int p) { (void)p; }
int lxv_syslog(uint64_t *r, struct lx_va *ap) { char b[1024]; lx_vformat(b, sizeof b, (const char *)r[1], ap); lx_log(4, "syslog", b); return 0; }

// ---------- missing imports ----------
void lxs_missing_c(const char *name) {
  static char seen[64][64]; static atomic_int n;
  for (int i = 0; i < n && i < 64; i++) if (!strcmp(seen[i], name)) return;
  int i = atomic_fetch_add(&n, 1); if (i < 64) strlcpy(seen[i], name, 64);
  char b[160]; snprintf(b, sizeof b, "called %s, which the iOS stand-in for Android does not have yet (returned 0)", name);
  lx_log(5, "lx", b);
}

// ---------- small functions iOS does not have ----------
LXS(void *, memrchr, const void *s, int c, size_t n) { const unsigned char *p = (const unsigned char *)s + n; while (n--) if (*--p == (unsigned char)c) return (void *)p; return NULL; }
LXS(void, sincos, double x, double *s, double *c) { *s = sin(x); *c = cos(x); }
LXS(void, sincosf, float x, float *s, float *c) { *s = sinf(x); *c = cosf(x); }
LXS(size_t, __strlen_chk, const char *s, size_t n) { (void)n; return strlen(s); }
LXS(char *, __strchr_chk, const char *s, int c, size_t n) { (void)n; return strchr(s, c); }
LXS(char *, __strrchr_chk, const char *s, int c, size_t n) { (void)n; return strrchr(s, c); }
LXS(size_t, __strlcpy_chk, char *d, const char *s, size_t n, size_t dn) { (void)dn; return strlcpy(d, s, n); }
LXS(size_t, __strlcat_chk, char *d, const char *s, size_t n, size_t dn) { (void)dn; return strlcat(d, s, n); }
LXS(ssize_t, __read_chk, int fd, void *b, size_t n, size_t bn) { (void)bn; return lxs_read(fd, b, n); }
LXS(char *, __fgets_chk, char *s, size_t bn, int n, FILE *f) { (void)bn; return fgets(s, n, lx_file(f)); }
LXS(void *, __memchr_chk, const void *s, int c, size_t n, size_t bn) { (void)bn; return memchr(s, c, n); }
LXS(void, __FD_SET_chk, int fd, void *set, size_t n) { (void)n; ((unsigned long *)set)[fd / 64] |= 1UL << (fd % 64); }
LXS(void, __FD_CLR_chk, int fd, void *set, size_t n) { (void)n; ((unsigned long *)set)[fd / 64] &= ~(1UL << (fd % 64)); }
LXS(int, __FD_ISSET_chk, int fd, const void *set, size_t n) { (void)n; return (((const unsigned long *)set)[fd / 64] >> (fd % 64)) & 1; }
