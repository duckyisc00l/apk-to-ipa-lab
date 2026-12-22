// lx shim, part 3: threads. bionic's pthread objects are smaller than iOS's (mutex 40 bytes vs 64, attr 56 vs 64,
// rwlock 56 vs 200, once 4 vs 16, key int vs long), so each Android object holds a pointer to an iOS object that is
// made the first time it is used (Android's static initialisers are all zeros, plus a type word for recursive ones).
#include "lx_shim.h"
#include <errno.h>
#include <pthread.h>
#include <stdatomic.h>
#include <stdlib.h>
#include <string.h>
#include <sched.h>
#include <signal.h>
#include <time.h>
#include <unistd.h>

static int err(int e) { return e ? lx_errno_from_darwin(e) : 0; }

// bionic's mutex, cond and rwlock are arrays of int32, so apps (miniaudio's ma_event, a std::mutex inside a struct)
// may put them on a 4-byte boundary. The iOS object's pointer is read with 8-byte atomics, which fault (a bus error)
// when not 8-aligned, so it lives at the first 8-aligned spot in the object: for a mutex after the state word (offset
// 8 or 4), for a cond or rwlock at offset 0 or 4. An 8-aligned object keeps the old layout.
#define LX_SLOT(T, x, from) ((_Atomic(T *) *)(((uintptr_t)(x) + (from) + 7) & ~(uintptr_t)7))
#define mslot(x) LX_SLOT(pthread_mutex_t, x, 4)
#define cslot(x) LX_SLOT(pthread_cond_t, x, 0)
#define lslot(x) LX_SLOT(pthread_rwlock_t, x, 0)
// ---- mutex: word 0 = bionic "state" (type bits for static initialisers), words 1..2 = pointer to the iOS mutex
struct lx_mutex { int32_t state; int32_t pad; _Atomic(pthread_mutex_t *) m; char rest[24]; };
struct lx_mutexattr { int type; };
static pthread_mutex_t *mtx(struct lx_mutex *x) {
  pthread_mutex_t *m = atomic_load_explicit(mslot(x), memory_order_acquire);
  if (m) return m;
  m = malloc(sizeof *m);
  pthread_mutexattr_t a; pthread_mutexattr_init(&a);
  int t = (x->state >> 14) & 3;          // bionic: MUTEX_TYPE_RECURSIVE 0x4000, ERRORCHECK 0x8000
  pthread_mutexattr_settype(&a, t == 1 ? PTHREAD_MUTEX_RECURSIVE : t == 2 ? PTHREAD_MUTEX_ERRORCHECK : PTHREAD_MUTEX_NORMAL);
  pthread_mutex_init(m, &a); pthread_mutexattr_destroy(&a);
  pthread_mutex_t *want = NULL;
  if (!atomic_compare_exchange_strong(mslot(x), &want, m)) { pthread_mutex_destroy(m); free(m); m = want; }
  return m;
}
LXS(int, pthread_mutexattr_init, struct lx_mutexattr *a) { a->type = 0; return 0; }
LXS(int, pthread_mutexattr_destroy, struct lx_mutexattr *a) { (void)a; return 0; }
LXS(int, pthread_mutexattr_settype, struct lx_mutexattr *a, int t) { if (t < 0 || t > 2) return 22; a->type = t; return 0; }
LXS(int, pthread_mutexattr_gettype, const struct lx_mutexattr *a, int *t) { *t = a->type; return 0; }
LXS(int, pthread_mutexattr_setpshared, struct lx_mutexattr *a, int s) { (void)a; (void)s; return 0; }
LXS(int, pthread_mutexattr_setprotocol, struct lx_mutexattr *a, int s) { (void)a; (void)s; return 0; }
LXS(int, pthread_mutex_init, struct lx_mutex *x, const struct lx_mutexattr *a) {
  memset(x, 0, sizeof *x); x->state = a ? (a->type == 1 ? 0x4000 : a->type == 2 ? 0x8000 : 0) : 0; mtx(x); return 0; }
LXS(int, pthread_mutex_destroy, struct lx_mutex *x) {
  pthread_mutex_t *m = atomic_exchange(mslot(x), NULL); if (m) { pthread_mutex_destroy(m); free(m); } return 0; }
LXS(int, pthread_mutex_lock, struct lx_mutex *x) { return err(pthread_mutex_lock(mtx(x))); }
LXS(int, pthread_mutex_trylock, struct lx_mutex *x) { int r = pthread_mutex_trylock(mtx(x)); return r == EBUSY ? 16 : err(r); }
LXS(int, pthread_mutex_unlock, struct lx_mutex *x) { return err(pthread_mutex_unlock(mtx(x))); }
LXS(int, pthread_mutex_timedlock, struct lx_mutex *x, const struct timespec *t) {
  for (;;) { int r = pthread_mutex_trylock(mtx(x)); if (r != EBUSY) return err(r);
    struct timespec now; clock_gettime(CLOCK_REALTIME, &now);
    if (now.tv_sec > t->tv_sec || (now.tv_sec == t->tv_sec && now.tv_nsec >= t->tv_nsec)) return 110;
    usleep(200); } }

// ---- condition variable (bionic 48 bytes): pointer to an iOS cond
struct lx_cond { _Atomic(pthread_cond_t *) c; char rest[40]; };
struct lx_condattr { int clock; };
static pthread_cond_t *cnd(struct lx_cond *x) {
  pthread_cond_t *c = atomic_load_explicit(cslot(x), memory_order_acquire);
  if (c) return c;
  c = malloc(sizeof *c); pthread_cond_init(c, NULL);
  pthread_cond_t *want = NULL;
  if (!atomic_compare_exchange_strong(cslot(x), &want, c)) { pthread_cond_destroy(c); free(c); c = want; }
  return c;
}
LXS(int, pthread_condattr_init, struct lx_condattr *a) { a->clock = 0; return 0; }
LXS(int, pthread_condattr_destroy, struct lx_condattr *a) { (void)a; return 0; }
LXS(int, pthread_condattr_setclock, struct lx_condattr *a, int c) { a->clock = c; return 0; }
LXS(int, pthread_condattr_setpshared, struct lx_condattr *a, int s) { (void)a; (void)s; return 0; }
LXS(int, pthread_cond_init, struct lx_cond *x, const struct lx_condattr *a) { (void)a; memset(x, 0, sizeof *x); cnd(x); return 0; }
LXS(int, pthread_cond_destroy, struct lx_cond *x) { pthread_cond_t *c = atomic_exchange(cslot(x), NULL); if (c) { pthread_cond_destroy(c); free(c); } return 0; }
LXS(int, pthread_cond_signal, struct lx_cond *x) { return err(pthread_cond_signal(cnd(x))); }
LXS(int, pthread_cond_broadcast, struct lx_cond *x) { return err(pthread_cond_broadcast(cnd(x))); }
// a wait over 10 s is told once for each place that waits, with its calls (a game that stops starting shows where);
// the wait then returns as a spurious wake-up, which POSIX allows: the caller checks its condition and waits again
void lx_backtrace(const char *why);
LXS(int, pthread_cond_wait, struct lx_cond *x, struct lx_mutex *m) {
  struct timespec rel = { 10, 0 };
  int r = pthread_cond_timedwait_relative_np(cnd(x), mtx(m), &rel);
  if (r == ETIMEDOUT) {
    static uintptr_t told[64]; static int nt; uintptr_t at = (uintptr_t)__builtin_return_address(0); int seen = 0;
    for (int i = 0; i < nt; i++) if (told[i] == at) seen = 1;
    if (!seen && nt < 64) { told[nt++] = at; lx_backtrace("a condition wait has lasted 10 s"); }
    return 0;
  }
  return err(r);
}
static int timedwait_rel(struct lx_cond *x, struct lx_mutex *m, const struct timespec *t, int monotonic) {
  struct timespec now, rel;
  clock_gettime(monotonic ? CLOCK_MONOTONIC : CLOCK_REALTIME, &now);
  rel.tv_sec = t->tv_sec - now.tv_sec; rel.tv_nsec = t->tv_nsec - now.tv_nsec;
  if (rel.tv_nsec < 0) { rel.tv_nsec += 1000000000; rel.tv_sec--; }
  if (rel.tv_sec < 0) rel.tv_sec = rel.tv_nsec = 0;
  int r = pthread_cond_timedwait_relative_np(cnd(x), mtx(m), &rel);
  return r == ETIMEDOUT ? 110 : err(r);
}
LXS(int, pthread_cond_timedwait, struct lx_cond *x, struct lx_mutex *m, const struct timespec *t) { return timedwait_rel(x, m, t, 0); }
LXS(int, pthread_cond_timedwait_monotonic_np, struct lx_cond *x, struct lx_mutex *m, const struct timespec *t) { return timedwait_rel(x, m, t, 1); }
LXS(int, pthread_cond_clockwait, struct lx_cond *x, struct lx_mutex *m, int clock, const struct timespec *t) { return timedwait_rel(x, m, t, clock != 0); }
LXS(int, pthread_cond_timedwait_relative_np, struct lx_cond *x, struct lx_mutex *m, const struct timespec *rel) {
  int r = pthread_cond_timedwait_relative_np(cnd(x), mtx(m), rel); return r == ETIMEDOUT ? 110 : err(r); }

// ---- rwlock (bionic 56 bytes)
struct lx_rwlock { _Atomic(pthread_rwlock_t *) l; char rest[48]; };
static pthread_rwlock_t *rwl(struct lx_rwlock *x) {
  pthread_rwlock_t *l = atomic_load_explicit(lslot(x), memory_order_acquire);
  if (l) return l;
  l = malloc(sizeof *l); pthread_rwlock_init(l, NULL);
  pthread_rwlock_t *want = NULL;
  if (!atomic_compare_exchange_strong(lslot(x), &want, l)) { pthread_rwlock_destroy(l); free(l); l = want; }
  return l;
}
LXS(int, pthread_rwlock_init, struct lx_rwlock *x, const void *a) { (void)a; memset(x, 0, sizeof *x); rwl(x); return 0; }
LXS(int, pthread_rwlock_destroy, struct lx_rwlock *x) { pthread_rwlock_t *l = atomic_exchange(lslot(x), NULL); if (l) { pthread_rwlock_destroy(l); free(l); } return 0; }
LXS(int, pthread_rwlock_rdlock, struct lx_rwlock *x) { return err(pthread_rwlock_rdlock(rwl(x))); }
LXS(int, pthread_rwlock_wrlock, struct lx_rwlock *x) { return err(pthread_rwlock_wrlock(rwl(x))); }
LXS(int, pthread_rwlock_tryrdlock, struct lx_rwlock *x) { int r = pthread_rwlock_tryrdlock(rwl(x)); return r == EBUSY ? 16 : err(r); }
LXS(int, pthread_rwlock_trywrlock, struct lx_rwlock *x) { int r = pthread_rwlock_trywrlock(rwl(x)); return r == EBUSY ? 16 : err(r); }
LXS(int, pthread_rwlock_unlock, struct lx_rwlock *x) { return err(pthread_rwlock_unlock(rwl(x))); }
LXS(int, pthread_rwlockattr_init, void *a) { memset(a, 0, 8); return 0; }
LXS(int, pthread_rwlockattr_destroy, void *a) { (void)a; return 0; }
LXS(int, pthread_rwlockattr_setpshared, void *a, int s) { (void)a; (void)s; return 0; }
LXS(int, pthread_rwlockattr_setkind_np, void *a, int s) { (void)a; (void)s; return 0; }

// ---- once (bionic: int)
LXS(int, pthread_once, _Atomic int *o, void (*f)(void)) {
  int v = atomic_load_explicit(o, memory_order_acquire);
  if (v == 2) return 0;
  v = 0;
  if (atomic_compare_exchange_strong(o, &v, 1)) { f(); atomic_store_explicit(o, 2, memory_order_release); return 0; }
  while (atomic_load_explicit(o, memory_order_acquire) != 2) sched_yield();
  return 0;
}

// ---- thread-specific keys (bionic: int)
LXS(int, pthread_key_create, int *k, void (*d)(void *)) { pthread_key_t key; int r = pthread_key_create(&key, d); if (!r) *k = (int)key; return err(r); }
LXS(int, pthread_key_delete, int k) { return err(pthread_key_delete((pthread_key_t)k)); }
LXS(void *, pthread_getspecific, int k) { return pthread_getspecific((pthread_key_t)k); }
LXS(int, pthread_setspecific, int k, const void *v) { return err(pthread_setspecific((pthread_key_t)k, v)); }

// ---- attributes (bionic 56 bytes): flags, stack base, stack size, guard size, policy, priority
struct lx_attr { uint32_t flags; void *stack_base; size_t stack_size, guard_size; int32_t policy, prio; char rest[16]; };
LXS(int, pthread_attr_init, struct lx_attr *a) { memset(a, 0, sizeof *a); a->stack_size = 1024 * 1024; a->guard_size = 16384; return 0; }
LXS(int, pthread_attr_destroy, struct lx_attr *a) { (void)a; return 0; }
LXS(int, pthread_attr_setdetachstate, struct lx_attr *a, int d) { a->flags = d ? (a->flags | 1) : (a->flags & ~1u); return 0; }
LXS(int, pthread_attr_getdetachstate, const struct lx_attr *a, int *d) { *d = a->flags & 1; return 0; }
LXS(int, pthread_attr_setstacksize, struct lx_attr *a, size_t s) { if (s < 16384) return 22; a->stack_size = s; return 0; }
LXS(int, pthread_attr_getstacksize, const struct lx_attr *a, size_t *s) { *s = a->stack_size; return 0; }
LXS(int, pthread_attr_setstack, struct lx_attr *a, void *b, size_t s) { a->stack_base = b; a->stack_size = s; return 0; }
LXS(int, pthread_attr_getstack, const struct lx_attr *a, void **b, size_t *s) { *b = a->stack_base; *s = a->stack_size; return 0; }
LXS(int, pthread_attr_setguardsize, struct lx_attr *a, size_t s) { a->guard_size = s; return 0; }
LXS(int, pthread_attr_getguardsize, const struct lx_attr *a, size_t *s) { *s = a->guard_size; return 0; }
LXS(int, pthread_attr_setschedpolicy, struct lx_attr *a, int p) { a->policy = p; return 0; }
LXS(int, pthread_attr_getschedpolicy, const struct lx_attr *a, int *p) { *p = a->policy; return 0; }
LXS(int, pthread_attr_setschedparam, struct lx_attr *a, const struct sched_param *p) { a->prio = p->sched_priority; return 0; }
LXS(int, pthread_attr_getschedparam, const struct lx_attr *a, struct sched_param *p) { p->sched_priority = a->prio; return 0; }
LXS(int, pthread_attr_setscope, struct lx_attr *a, int s) { (void)a; (void)s; return 0; }
LXS(int, pthread_attr_setinheritsched, struct lx_attr *a, int s) { (void)a; (void)s; return 0; }
LXS(int, pthread_getattr_np, pthread_t t, struct lx_attr *a) {
  lxs_pthread_attr_init(a); size_t s = pthread_get_stacksize_np(t); char *top = pthread_get_stackaddr_np(t);
  a->stack_size = s; a->stack_base = top - s; return 0; }
LXS(int, pthread_create, pthread_t *t, const struct lx_attr *la, void *(*f)(void *), void *arg) {
  pthread_attr_t a; pthread_attr_init(&a);
  if (la) {
    if (la->flags & 1) pthread_attr_setdetachstate(&a, PTHREAD_CREATE_DETACHED);
    if (la->stack_base) pthread_attr_setstack(&a, la->stack_base, la->stack_size);
    else if (la->stack_size) pthread_attr_setstacksize(&a, (la->stack_size + 16383) & ~(size_t)16383);
  }
  int r = pthread_create(t, &a, f, arg); pthread_attr_destroy(&a); return err(r);
}
LXS(int, pthread_join, pthread_t t, void **v) { return err(pthread_join(t, v)); }
LXS(int, pthread_detach, pthread_t t) { return err(pthread_detach(t)); }
LXS(int, pthread_setname_np, pthread_t t, const char *n) { if (pthread_equal(t, pthread_self())) pthread_setname_np(n); return 0; }
LXS(int, pthread_getname_np, pthread_t t, char *n, size_t len) { return err(pthread_getname_np(t, n, len)); }
int lx_sig_in(int s);   // signal numbers are Linux's: 30 (SIGPWR) unmapped was iOS's SIGUSR1, a Java runtime signal
LXS(int, pthread_kill, pthread_t t, int s) { int d = s ? lx_sig_in(s) : 0; if (s && !d) return 22; return err(pthread_kill(t, d)); }
LXS(pid_t, pthread_gettid_np, pthread_t t) { uint64_t id; pthread_threadid_np(t, &id); return (pid_t)id; }
LXS(int, pthread_setschedparam, pthread_t t, int p, const struct sched_param *s) { (void)t; (void)p; (void)s; return 0; }
LXS(int, pthread_getschedparam, pthread_t t, int *p, struct sched_param *s) { (void)t; *p = 0; s->sched_priority = 0; return 0; }
LXS(int, sched_setaffinity, pid_t p, size_t n, const void *m) { (void)p; (void)n; (void)m; return 0; }
LXS(int, sched_getaffinity, pid_t p, size_t n, void *m) { (void)p; memset(m, 0, n); int c = (int)sysconf(_SC_NPROCESSORS_ONLN);
  for (int i = 0; i < c && i < (int)n * 8; i++) ((unsigned char *)m)[i / 8] |= 1 << (i % 8); return 0; }
LXS(int, setpriority, int w, int who, int p) { (void)w; (void)who; (void)p; return 0; }
LXS(int, getpriority, int w, int who) { (void)w; (void)who; return 0; }

// x18 is the platform register on Apple and the kernel clears it when a thread is switched out; old Android code
// (built with GCC) used it as a scratch register, so the translator moves each such instruction to a stub that keeps
// the value in this per-thread slot instead. The stubs read the slot straight from the thread's TSD array
// (tpidrro_el0 + key * 8), the same place pthread_getspecific reads.
uint64_t __lx_x18off;
__attribute__((constructor)) static void x18_slot(void) {
  pthread_key_t k;
  if (pthread_key_create(&k, NULL) == 0) __lx_x18off = (uint64_t)k * 8;
}
