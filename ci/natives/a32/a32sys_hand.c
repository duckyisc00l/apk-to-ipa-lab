// a32: system functions whose types differ between 32-bit Android and the host, written by hand.
// Threads, locks and semaphores (bionic's are 4-byte words in guest memory: each maps to a host object kept here),
// stat and directories (arm64 layouts converted to arm32 ones), FILE streams (guest handles for host FILE *),
// time structs (32-bit time_t and long), memory maps (inside the guest window), setjmp/longjmp, signals (kept but
// never delivered), environment, and a few more. On an iPhone build (A32_WITH_LX) paths, flags and error numbers
// go through the 64-bit path's shim (lxs_* functions), which already turns Android's into the iPhone's.
#define _GNU_SOURCE
#include <dirent.h>
#include <errno.h>
#include <fcntl.h>
#include <pthread.h>
#include <sched.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/mman.h>
#include <sys/resource.h>
#include <sys/stat.h>
#include <sys/time.h>
#include <sys/utsname.h>
#include <time.h>
#include <unistd.h>
#include "a32sys.h"

#define ARG(i) a32_arg(c, i)
#define G(a) ((void *)A32_G(c, a))
#define GP(a) ((a) ? (char *)A32_G(c, a) : NULL)
#define RET(v) (c->r[0] = (uint32_t)(v))
static void seterr(struct a32ctx *c, int e) { *(int32_t *)A32_G(c, c->tp + A32_ERRNO_AT) = e; }

#ifdef A32_WITH_LX
const char *lx_path(const char *p, char *buf, size_t n);
int lxs_stat(const char *p, void *o); int lxs_lstat(const char *p, void *o); int lxs_fstat(int fd, void *o);
int lxs_fstatat(int d, const char *p, void *o, int f);
void *lxs_opendir(const char *p); void *lxs_readdir(void *d);   // the shim hands back a real DIR: closedir is the host's
void *lxs_fopen(const char *p, const char *m);
long lxs_sysconf(int n);
int lxs_clock_gettime(int clk, struct timespec *t);
int lxs___system_property_get(const char *k, char *v);
char *lxs_strerror(int e);
#define HSTAT(p, o) lxs_stat(p, o)
#define HLSTAT(p, o) lxs_lstat(p, o)
#define HFSTAT(fd, o) lxs_fstat(fd, o)
#define HFSTATAT(d, p, o, f) lxs_fstatat(d, p, o, f)
#define HOPENDIR(p) lxs_opendir(p)
#define HREADDIR(d) lxs_readdir(d)
#define HCLOSEDIR(d) closedir((DIR *)(d))
#define HFOPEN(p, m) ((FILE *)lxs_fopen(p, m))
#define HSYSCONF(n) lxs_sysconf(n)
#define HCLOCK(k, t) lxs_clock_gettime(k, t)
#else
#define HSTAT(p, o) stat(p, (struct stat *)(o))
#define HLSTAT(p, o) lstat(p, (struct stat *)(o))
#define HFSTAT(fd, o) fstat(fd, (struct stat *)(o))
#define HFSTATAT(d, p, o, f) fstatat(d, p, (struct stat *)(o), f)
#define HOPENDIR(p) ((void *)opendir(p))
#define HREADDIR(d) ((void *)readdir((DIR *)(d)))
#define HCLOSEDIR(d) closedir((DIR *)(d))
#define HFOPEN(p, m) fopen(p, m)
#define HSYSCONF(n) sysconf(n)
#define HCLOCK(k, t) clock_gettime(k, t)
#endif

// ---------------- a small map: guest address -> host pointer ----------------
struct gmap { uint32_t *k; void **v; size_t n, cap; pthread_mutex_t mu; };
#define GMAP_INIT {0, 0, 0, 0, PTHREAD_MUTEX_INITIALIZER}
static size_t gm_find(struct gmap *m, uint32_t k) {   // open addressing; cap is a power of two
    size_t i = (k * 2654435761u) & (m->cap - 1);
    while (m->k[i] && m->k[i] != k) i = (i + 1) & (m->cap - 1);
    return i;
}
static void *gm_get(struct gmap *m, uint32_t k) {
    pthread_mutex_lock(&m->mu);
    void *v = NULL;
    if (m->cap) { size_t i = gm_find(m, k); if (m->k[i] == k) v = m->v[i]; }
    pthread_mutex_unlock(&m->mu);
    return v;
}
static void gm_put_locked(struct gmap *m, uint32_t k, void *v) {
    if (2 * (m->n + 1) > m->cap) {
        size_t oc = m->cap; uint32_t *ok = m->k; void **ov = m->v;
        m->cap = oc ? oc * 2 : 256; m->k = calloc(m->cap, 4); m->v = calloc(m->cap, sizeof(void *)); m->n = 0;
        for (size_t i = 0; i < oc; i++) if (ok[i] && ov[i]) { size_t j = gm_find(m, ok[i]); m->k[j] = ok[i]; m->v[j] = ov[i]; m->n++; }
        free(ok); free(ov);
    }
    size_t i = gm_find(m, k);
    if (!m->k[i]) { m->k[i] = k; m->n++; }
    m->v[i] = v;
}
// get or make (atomically): the host object for a guest address
static void *gm_get_or(struct gmap *m, uint32_t k, void *(*make)(uint32_t, void *), void *arg) {
    pthread_mutex_lock(&m->mu);
    void *v = NULL;
    if (m->cap) { size_t i = gm_find(m, k); if (m->k[i] == k) v = m->v[i]; }
    if (!v) { v = make(k, arg); gm_put_locked(m, k, v); }
    pthread_mutex_unlock(&m->mu);
    return v;
}
static void *gm_take(struct gmap *m, uint32_t k) {    // remove (the slot keeps its key with no value)
    pthread_mutex_lock(&m->mu);
    void *v = NULL;
    if (m->cap) { size_t i = gm_find(m, k); if (m->k[i] == k) { v = m->v[i]; m->v[i] = NULL; } }
    pthread_mutex_unlock(&m->mu);
    return v;
}

// ---------------- errno ----------------
static void h_errno(struct a32ctx *c) { RET(c->tp + A32_ERRNO_AT); }

// ---------------- mutexes (bionic 32-bit: a 4-byte word; 0 normal, 0x4000 recursive, 0x8000 error-checking) ----
static struct gmap mutexes = GMAP_INIT;
static void *make_mutex(uint32_t g, void *c_) {
    struct a32ctx *c = c_;
    uint32_t v = *(uint32_t *)G(g);
    pthread_mutexattr_t a; pthread_mutexattr_init(&a);
    if (v & 0x4000) pthread_mutexattr_settype(&a, PTHREAD_MUTEX_RECURSIVE);
    else if (v & 0x8000) pthread_mutexattr_settype(&a, PTHREAD_MUTEX_ERRORCHECK);
    pthread_mutex_t *m = malloc(sizeof *m); pthread_mutex_init(m, &a); pthread_mutexattr_destroy(&a);
    return m;
}
static pthread_mutex_t *MX(struct a32ctx *c, uint32_t g) { return gm_get_or(&mutexes, g, make_mutex, c); }
static void h_mutex_init(struct a32ctx *c) {
    uint32_t g = ARG(0), attr = ARG(1);
    uint32_t type = attr ? *(uint32_t *)G(attr) & 3 : 0;
    *(uint32_t *)G(g) = type == 1 ? 0x4000 : type == 2 ? 0x8000 : 0;
    pthread_mutex_t *old = gm_take(&mutexes, g);
    if (old) { pthread_mutex_destroy(old); free(old); }
    MX(c, g); RET(0);
}
static void h_mutex_destroy(struct a32ctx *c) {
    pthread_mutex_t *m = gm_take(&mutexes, ARG(0));
    if (m) { pthread_mutex_destroy(m); free(m); }
    RET(0);
}
static void h_mutex_lock(struct a32ctx *c) { RET(pthread_mutex_lock(MX(c, ARG(0)))); }
static void h_mutex_trylock(struct a32ctx *c) { int r = pthread_mutex_trylock(MX(c, ARG(0))); RET(r == EBUSY ? 16 : r); }
static void h_mutex_unlock(struct a32ctx *c) { RET(pthread_mutex_unlock(MX(c, ARG(0)))); }
static void h_mutexattr_init(struct a32ctx *c) { *(uint32_t *)G(ARG(0)) = 0; RET(0); }
static void h_mutexattr_destroy(struct a32ctx *c) { RET(0); }
static void h_mutexattr_settype(struct a32ctx *c) { uint32_t *a = G(ARG(0)); *a = (*a & ~3u) | (ARG(1) & 3); RET(0); }

// ---------------- condition variables (4-byte word); waits measure their timeout on the guest's clock ----------
struct hcond { pthread_cond_t cv; int clock; };
static struct gmap conds = GMAP_INIT;
static void *make_cond(uint32_t g, void *c_) { (void)g; (void)c_; struct hcond *k = calloc(1, sizeof *k); pthread_cond_init(&k->cv, NULL); return k; }
static struct hcond *CV(struct a32ctx *c, uint32_t g) { return gm_get_or(&conds, g, make_cond, c); }
static void h_cond_init(struct a32ctx *c) {
    uint32_t g = ARG(0), attr = ARG(1);
    *(uint32_t *)G(g) = 0;
    struct hcond *old = gm_take(&conds, g);
    if (old) { pthread_cond_destroy(&old->cv); free(old); }
    struct hcond *k = CV(c, g);
    k->clock = attr ? (int)(*(uint32_t *)G(attr) >> 1 & 1) : 0;   // our condattr: bit 1 = monotonic clock
    RET(0);
}
static void h_cond_destroy(struct a32ctx *c) { struct hcond *k = gm_take(&conds, ARG(0)); if (k) { pthread_cond_destroy(&k->cv); free(k); } RET(0); }
static void h_cond_signal(struct a32ctx *c) { RET(pthread_cond_signal(&CV(c, ARG(0))->cv)); }
static void h_cond_broadcast(struct a32ctx *c) { RET(pthread_cond_broadcast(&CV(c, ARG(0))->cv)); }
static void h_cond_wait(struct a32ctx *c) { RET(pthread_cond_wait(&CV(c, ARG(0))->cv, MX(c, ARG(1)))); }
static int64_t now_ns(int monotonic) { struct timespec t; clock_gettime(monotonic ? CLOCK_MONOTONIC : CLOCK_REALTIME, &t); return t.tv_sec * 1000000000ll + t.tv_nsec; }
static void h_cond_timedwait(struct a32ctx *c) {
    struct hcond *k = CV(c, ARG(0));
    int32_t *ts = G(ARG(2));
    int64_t left = (int64_t)ts[0] * 1000000000ll + ts[1] - now_ns(k->clock);
    if (left <= 0) { RET(110); return; }                          // ETIMEDOUT (Android's number)
    int64_t at = now_ns(0) + left;
    struct timespec abs_ = {at / 1000000000ll, at % 1000000000ll};
    int r = pthread_cond_timedwait(&k->cv, MX(c, ARG(1)), &abs_);
    RET(r == ETIMEDOUT ? 110 : r);
}
static void h_condattr_init(struct a32ctx *c) { *(uint32_t *)G(ARG(0)) = 0; RET(0); }
static void h_condattr_destroy(struct a32ctx *c) { RET(0); }
static void h_condattr_setclock(struct a32ctx *c) { uint32_t *a = G(ARG(0)); *a = (*a & ~2u) | (ARG(1) == 1 ? 2u : 0u); RET(0); }

// ---------------- semaphores (4-byte word): a count under a mutex ----------------
struct hsem { pthread_mutex_t mu; pthread_cond_t cv; uint32_t n; };
static struct gmap sems = GMAP_INIT;
static void *make_sem(uint32_t g, void *c_) { (void)g; (void)c_; struct hsem *s = calloc(1, sizeof *s); pthread_mutex_init(&s->mu, NULL); pthread_cond_init(&s->cv, NULL); return s; }
static struct hsem *SEM(struct a32ctx *c, uint32_t g) { return gm_get_or(&sems, g, make_sem, c); }
static void h_sem_init(struct a32ctx *c) { struct hsem *s = SEM(c, ARG(0)); pthread_mutex_lock(&s->mu); s->n = ARG(2); pthread_mutex_unlock(&s->mu); RET(0); }
static void h_sem_destroy(struct a32ctx *c) { struct hsem *s = gm_take(&sems, ARG(0)); if (s) { pthread_mutex_destroy(&s->mu); pthread_cond_destroy(&s->cv); free(s); } RET(0); }
static void h_sem_post(struct a32ctx *c) { struct hsem *s = SEM(c, ARG(0)); pthread_mutex_lock(&s->mu); s->n++; pthread_cond_signal(&s->cv); pthread_mutex_unlock(&s->mu); RET(0); }
static void h_sem_wait(struct a32ctx *c) { struct hsem *s = SEM(c, ARG(0)); pthread_mutex_lock(&s->mu); while (!s->n) pthread_cond_wait(&s->cv, &s->mu); s->n--; pthread_mutex_unlock(&s->mu); RET(0); }
static void h_sem_trywait(struct a32ctx *c) {
    struct hsem *s = SEM(c, ARG(0)); pthread_mutex_lock(&s->mu); int ok = s->n > 0; if (ok) s->n--; pthread_mutex_unlock(&s->mu);
    if (ok) RET(0); else { seterr(c, 11); RET(-1); }              // EAGAIN
}
static void h_sem_timedwait(struct a32ctx *c) {
    struct hsem *s = SEM(c, ARG(0)); int32_t *ts = G(ARG(1));
    int64_t at = (int64_t)ts[0] * 1000000000ll + ts[1];
    struct timespec abs_ = {at / 1000000000ll, at % 1000000000ll};
    pthread_mutex_lock(&s->mu);
    int r = 0;
    while (!s->n && r != ETIMEDOUT) r = pthread_cond_timedwait(&s->cv, &s->mu, &abs_);
    int ok = s->n > 0; if (ok) s->n--;
    pthread_mutex_unlock(&s->mu);
    if (ok) RET(0); else { seterr(c, 110); RET(-1); }
}
static void h_sem_getvalue(struct a32ctx *c) { struct hsem *s = SEM(c, ARG(0)); *(int32_t *)G(ARG(1)) = (int32_t)s->n; RET(0); }

// ---------------- threads ----------------
// guest pthread_t: a small number (index in thr[]). pthread_attr_t (bionic 32-bit, 24 bytes):
// flags, stack_base, stack_size, guard_size, sched_policy, sched_priority
struct gthr { pthread_t h; uint32_t start, arg, ret, stack_size; int used, detached; };
static struct gthr thr[4096]; static uint32_t nthr = 1; static pthread_mutex_t thrmu = PTHREAD_MUTEX_INITIALIZER;
static _Thread_local uint32_t my_tid;
static uint32_t self_id(void) {
    if (!my_tid) {
        pthread_mutex_lock(&thrmu);
        my_tid = nthr < 4096 ? nthr++ : 4095;
        thr[my_tid].h = pthread_self(); thr[my_tid].used = 1;
        pthread_mutex_unlock(&thrmu);
    }
    return my_tid;
}
// thread-specific data: per host thread, guest values by key; destructors run when a guest thread ends
#define NKEYS 1024
static uint32_t key_dtor[NKEYS]; static uint8_t key_used[NKEYS]; static pthread_mutex_t keymu = PTHREAD_MUTEX_INITIALIZER;
static _Thread_local uint32_t key_val[NKEYS];
static void run_key_dtors(struct a32ctx *c) {
    for (int pass = 0; pass < 4; pass++) {
        int any = 0;
        for (int k = 0; k < NKEYS; k++) if (key_used[k] && key_dtor[k] && key_val[k]) {
            uint32_t v = key_val[k]; key_val[k] = 0; any = 1;
            a32_callx(c, key_dtor[k], &v, 1);
        }
        if (!any) break;
    }
}
static void *thread_main(void *p) {
    uint32_t id = (uint32_t)(uintptr_t)p;
    my_tid = id;
    struct a32ctx *c = a32_thread_ctx();
    uint32_t arg = thr[id].arg;
    thr[id].ret = (uint32_t)a32_callx(c, thr[id].start, &arg, 1);
    run_key_dtors(c);
    return NULL;
}
static void h_pthread_create(struct a32ctx *c) {
    uint32_t out = ARG(0), attr = ARG(1), start = ARG(2), arg = ARG(3);
    pthread_mutex_lock(&thrmu);
    uint32_t id = nthr < 4096 ? nthr++ : 0;
    pthread_mutex_unlock(&thrmu);
    if (!id) { RET(11); return; }
    thr[id].start = start; thr[id].arg = arg; thr[id].used = 1;
    uint32_t *a = attr ? G(attr) : NULL;
    thr[id].detached = a ? (int)(a[0] & 1) : 0;
    pthread_attr_t ha; pthread_attr_init(&ha);
    pthread_attr_setstacksize(&ha, 512 * 1024);                   // host frames only: the guest has its own stack
    if (thr[id].detached) pthread_attr_setdetachstate(&ha, PTHREAD_CREATE_DETACHED);
    int r = pthread_create(&thr[id].h, &ha, thread_main, (void *)(uintptr_t)id);
    pthread_attr_destroy(&ha);
    if (r) { RET(11); return; }
    *(uint32_t *)G(out) = id;
    RET(0);
}
static void h_pthread_join(struct a32ctx *c) {
    uint32_t id = ARG(0), out = ARG(1);
    if (id >= 4096 || !thr[id].used) { RET(3); return; }          // ESRCH
    int r = pthread_join(thr[id].h, NULL);
    if (!r && out) *(uint32_t *)G(out) = thr[id].ret;
    RET(r);
}
static void h_pthread_detach(struct a32ctx *c) { uint32_t id = ARG(0); if (id < 4096 && thr[id].used) { thr[id].detached = 1; RET(pthread_detach(thr[id].h)); } else RET(3); }
static void h_pthread_self(struct a32ctx *c) { RET(self_id()); }
static void h_pthread_equal(struct a32ctx *c) { RET(ARG(0) == ARG(1)); }
static void h_pthread_exit(struct a32ctx *c) { uint32_t id = self_id(); thr[id].ret = ARG(0); run_key_dtors(c); pthread_exit(NULL); }
static int send_sig(uint32_t id, uint32_t s);
static void h_pthread_kill(struct a32ctx *c) { RET((uint32_t)send_sig(ARG(0), ARG(1))); }
static void h_pthread_setname_np(struct a32ctx *c) { RET(0); }
static void h_pthread_getschedparam(struct a32ctx *c) { if (ARG(1)) *(uint32_t *)G(ARG(1)) = 0; if (ARG(2)) *(uint32_t *)G(ARG(2)) = 0; RET(0); }
static void h_pthread_setschedparam(struct a32ctx *c) { RET(0); }
static void h_pthread_sigmask(struct a32ctx *c);
static void h_pthread_attr_init(struct a32ctx *c) { uint32_t *a = G(ARG(0)); memset(a, 0, 24); a[2] = 1u << 20; a[3] = 4096; RET(0); }
static void h_pthread_attr_destroy(struct a32ctx *c) { RET(0); }
static void h_pthread_attr_setdetachstate(struct a32ctx *c) { uint32_t *a = G(ARG(0)); a[0] = (a[0] & ~1u) | (ARG(1) & 1); RET(0); }
static void h_pthread_attr_getdetachstate(struct a32ctx *c) { *(uint32_t *)G(ARG(1)) = ((uint32_t *)G(ARG(0)))[0] & 1; RET(0); }
static void h_pthread_attr_setstacksize(struct a32ctx *c) { ((uint32_t *)G(ARG(0)))[2] = ARG(1); RET(0); }
static void h_pthread_attr_getstacksize(struct a32ctx *c) { *(uint32_t *)G(ARG(1)) = ((uint32_t *)G(ARG(0)))[2]; RET(0); }
static void h_pthread_attr_getstack(struct a32ctx *c) { uint32_t *a = G(ARG(0)); *(uint32_t *)G(ARG(1)) = a[1]; *(uint32_t *)G(ARG(2)) = a[2]; RET(0); }
static void h_pthread_getattr_np(struct a32ctx *c) {          // this thread's guest stack
    uint32_t *a = G(ARG(1)); memset(a, 0, 24);
    // the real block: a guessed span missed the outermost frames, whose objects a collector then freed (Flappy Bird)
    if (c->stack_size) { a[1] = c->stack_lo; a[2] = c->stack_size; }
    else { uint32_t top = (c->sp + 0xFFFFF) & ~0xFFFFFu; a[1] = top - (1u << 20); a[2] = 1u << 20; }
    a[3] = 4096;
    RET(0);
}
static void h_pthread_key_create(struct a32ctx *c) {
    pthread_mutex_lock(&keymu);
    int k = 0;
    while (k < NKEYS && key_used[k]) k++;
    if (k < NKEYS) { key_used[k] = 1; key_dtor[k] = ARG(1); }
    pthread_mutex_unlock(&keymu);
    if (k == NKEYS) { RET(11); return; }
    *(uint32_t *)G(ARG(0)) = (uint32_t)k; RET(0);
}
static void h_pthread_key_delete(struct a32ctx *c) { uint32_t k = ARG(0); if (k < NKEYS) { key_used[k] = 0; key_dtor[k] = 0; } RET(0); }
static void h_pthread_getspecific(struct a32ctx *c) { uint32_t k = ARG(0); RET(k < NKEYS ? key_val[k] : 0); }
static void h_pthread_setspecific(struct a32ctx *c) { uint32_t k = ARG(0); if (k < NKEYS) { key_val[k] = ARG(1); RET(0); } else RET(22); }
// pthread_once: bionic's once word; 0 = not run. One lock for all: init routines are short
static pthread_mutex_t oncemu = PTHREAD_MUTEX_INITIALIZER; static pthread_cond_t oncecv = PTHREAD_COND_INITIALIZER;
static void h_pthread_once(struct a32ctx *c) {
    uint32_t *w = G(ARG(0)), fn = ARG(1);
    pthread_mutex_lock(&oncemu);
    while (*w == 1) pthread_cond_wait(&oncecv, &oncemu);           // 1: running on another thread
    if (*w == 0) {
        *w = 1; pthread_mutex_unlock(&oncemu);
        a32_callx(c, fn, NULL, 0);
        pthread_mutex_lock(&oncemu); *w = 2; pthread_cond_broadcast(&oncecv);
    }
    pthread_mutex_unlock(&oncemu);
    RET(0);
}
static void h_gettid(struct a32ctx *c) { RET(self_id() + 1000); }
static void h_sched_getcpu(struct a32ctx *c) { RET(0); }
static void h_sched_getaffinity(struct a32ctx *c) { uint32_t n = ARG(1); if (ARG(2) && n) { memset(G(ARG(2)), 0, n); *(uint8_t *)G(ARG(2)) = 0xFF; } RET(0); }
static void h_sched_setaffinity(struct a32ctx *c) { RET(0); }
static void h_sched_prio(struct a32ctx *c) { RET(0); }

// ---------------- stat (arm64 layout from the host or the shim -> bionic arm32 layout, 104 bytes) -------------
struct st64 { uint64_t dev, ino; uint32_t mode, nlink, uid, gid; uint64_t rdev, pad1; int64_t size; int32_t blksize, pad2;
              int64_t blocks; int64_t atime, atime_ns, mtime, mtime_ns, ctime_, ctime_ns; uint32_t unused[2]; };
static void st_out(struct a32ctx *c, const struct st64 *s, uint32_t g) {
    uint8_t *o = G(g); memset(o, 0, 104);
#define PUT(off, T, v) do { T v_ = (T)(v); memcpy(o + (off), &v_, sizeof v_); } while (0)
    PUT(0, uint64_t, s->dev); PUT(12, uint32_t, s->ino); PUT(16, uint32_t, s->mode); PUT(20, uint32_t, s->nlink);
    PUT(24, uint32_t, s->uid); PUT(28, uint32_t, s->gid); PUT(32, uint64_t, s->rdev); PUT(48, int64_t, s->size);
    PUT(56, uint32_t, s->blksize); PUT(64, uint64_t, s->blocks); PUT(72, int32_t, s->atime); PUT(76, int32_t, s->atime_ns);
    PUT(80, int32_t, s->mtime); PUT(84, int32_t, s->mtime_ns); PUT(88, int32_t, s->ctime_); PUT(92, int32_t, s->ctime_ns);
    PUT(96, uint64_t, s->ino);
#undef PUT
}
#ifdef A32_WITH_LX
#define STAT_BUF struct st64 s
#define STAT_PTR (&s)
#else
#define STAT_BUF struct stat hs; struct st64 s
#define STAT_PTR (&hs)
static void st_from_host(const struct stat *h, struct st64 *s) {
    memset(s, 0, sizeof *s);
    s->dev = h->st_dev; s->ino = h->st_ino; s->mode = h->st_mode; s->nlink = (uint32_t)h->st_nlink; s->uid = h->st_uid;
    s->gid = h->st_gid; s->rdev = h->st_rdev; s->size = h->st_size; s->blksize = (int32_t)h->st_blksize;
    s->blocks = h->st_blocks; s->atime = h->st_atim.tv_sec; s->atime_ns = h->st_atim.tv_nsec;
    s->mtime = h->st_mtim.tv_sec; s->mtime_ns = h->st_mtim.tv_nsec; s->ctime_ = h->st_ctim.tv_sec; s->ctime_ns = h->st_ctim.tv_nsec;
}
#endif
#ifdef A32_WITH_LX
#define STAT_DONE
#else
#define STAT_DONE st_from_host(&hs, &s)
#endif
static void h_stat(struct a32ctx *c) { STAT_BUF; int r = HSTAT(GP(ARG(0)), STAT_PTR); a32_errno_out(c); A32_TRACE_PATH("stat", GP(ARG(0)), r < 0); if (!r) { STAT_DONE; st_out(c, &s, ARG(1)); } RET(r); }
static void h_lstat(struct a32ctx *c) { STAT_BUF; int r = HLSTAT(GP(ARG(0)), STAT_PTR); a32_errno_out(c); if (!r) { STAT_DONE; st_out(c, &s, ARG(1)); } RET(r); }
static void h_fstat(struct a32ctx *c) { STAT_BUF; int r = HFSTAT((int)ARG(0), STAT_PTR); a32_errno_out(c); if (!r) { STAT_DONE; st_out(c, &s, ARG(1)); } RET(r); }
static void h_fstatat(struct a32ctx *c) {
    STAT_BUF;
#ifdef A32_WITH_LX
    int r = HFSTATAT((int)ARG(0), GP(ARG(1)), STAT_PTR, (int)ARG(3));   // the shim turns Android's AT_ values
#else
    int r = HFSTATAT((int)ARG(0), GP(ARG(1)), STAT_PTR, (int)ARG(3));
#endif
    a32_errno_out(c); if (!r) { STAT_DONE; st_out(c, &s, ARG(2)); } RET(r);
}

// ---------------- directories: guest DIR handle -> host DIR; entries copied into a per-handle guest buffer ------
static struct gmap dirs = GMAP_INIT;
static void h_opendir(struct a32ctx *c) {
    void *d = HOPENDIR(GP(ARG(0)));
    a32_errno_out(c);
    if (!d) { RET(0); return; }
    uint32_t g = a32_malloc(c, 280);                              // handle + room for one struct dirent (bionic)
    pthread_mutex_lock(&dirs.mu); gm_put_locked(&dirs, g, d); pthread_mutex_unlock(&dirs.mu);
    RET(g);
}
static void h_readdir(struct a32ctx *c) {
    uint32_t g = ARG(0); void *d = gm_get(&dirs, g);
    if (!d) { seterr(c, 9); RET(0); return; }
    uint8_t *e = HREADDIR(d);
    if (!e) { RET(0); return; }
    // bionic's struct dirent is the same on 32 and 64 bits: ino u64, off s64, reclen u16, type u8, name[256]
    uint8_t *o = G(g + 8);
#ifdef A32_WITH_LX
    memcpy(o, e, 19); strncpy((char *)o + 19, (char *)e + 19, 255); o[19 + 255] = 0;
#else
    struct dirent *h = (struct dirent *)e;
    uint64_t ino = h->d_ino; int64_t off = h->d_off; uint16_t rl = 280; uint8_t ty = h->d_type;
    memcpy(o, &ino, 8); memcpy(o + 8, &off, 8); memcpy(o + 16, &rl, 2); o[18] = ty;
    strncpy((char *)o + 19, h->d_name, 255); o[19 + 255] = 0;
#endif
    RET(g + 8);
}
static void h_readdir_r(struct a32ctx *c) {
    uint32_t g = ARG(0), ent = ARG(1), res = ARG(2);
    uint32_t saved = c->r[0];
    h_readdir(c);
    uint32_t e = c->r[0];
    if (e) { memcpy(G(ent), G(e), 275); *(uint32_t *)G(res) = ent; } else *(uint32_t *)G(res) = 0;
    (void)saved; (void)g;
    RET(0);
}
static void h_closedir(struct a32ctx *c) { void *d = gm_take(&dirs, ARG(0)); int r = d ? HCLOSEDIR(d) : -1; if (d) a32_free(c, ARG(0)); RET(r); }
static void h_rewinddir(struct a32ctx *c) {
#ifndef A32_WITH_LX
    void *d = gm_get(&dirs, ARG(0)); if (d) rewinddir((DIR *)d);
#endif
}

// ---------------- FILE streams: guest handle (16 bytes in the guest heap) -> host FILE * ----------------
static struct gmap files = GMAP_INIT;
static uint32_t sF;                                               // the guest's __sF (stdin, stdout, stderr; 84 bytes each)
void a32_sys_set_sF(uint32_t g) { sF = g; }
static FILE *FP(struct a32ctx *c, uint32_t g) {
    if (sF && g >= sF && g < sF + 3 * 84) { uint32_t i = (g - sF) / 84; return i == 0 ? stdin : i == 1 ? stdout : stderr; }
    FILE *f = gm_get(&files, g);
    (void)c;
    return f;
}
FILE *a32_file(struct a32ctx *c, uint32_t g) { return FP(c, g); }
static uint32_t new_handle(struct a32ctx *c, FILE *f) {
    if (!f) return 0;
    uint32_t g = a32_malloc(c, 16); memset(G(g), 0, 16);
    pthread_mutex_lock(&files.mu); gm_put_locked(&files, g, f); pthread_mutex_unlock(&files.mu);
    return g;
}
static void h_fopen(struct a32ctx *c) { FILE *f = HFOPEN(GP(ARG(0)), GP(ARG(1))); a32_errno_out(c); A32_TRACE_PATH("fopen", GP(ARG(0)), !f); RET(new_handle(c, f)); }
static void h_fdopen(struct a32ctx *c) { FILE *f = fdopen((int)ARG(0), GP(ARG(1))); a32_errno_out(c); RET(new_handle(c, f)); }
static void h_tmpfile(struct a32ctx *c) { FILE *f = tmpfile(); a32_errno_out(c); RET(new_handle(c, f)); }
static void h_freopen(struct a32ctx *c) {
    FILE *f = FP(c, ARG(2));
    FILE *n = f ? freopen(GP(ARG(0)), GP(ARG(1)), f) : NULL;
    a32_errno_out(c);
    if (n && !(sF && ARG(2) >= sF && ARG(2) < sF + 252)) { pthread_mutex_lock(&files.mu); gm_put_locked(&files, ARG(2), n); pthread_mutex_unlock(&files.mu); }
    RET(n ? ARG(2) : 0);
}
static void h_fclose(struct a32ctx *c) {
    uint32_t g = ARG(0); FILE *f = FP(c, g);
    if (!f) { RET(-1); return; }
    if (!(sF && g >= sF && g < sF + 252)) { gm_take(&files, g); a32_free(c, g); }
    RET(fclose(f));
}
static void h_fread(struct a32ctx *c) { FILE *f = FP(c, ARG(3)); RET(f ? fread(GP(ARG(0)), ARG(1), ARG(2), f) : 0); a32_errno_out(c); }
static void h_fwrite(struct a32ctx *c) { FILE *f = FP(c, ARG(3)); RET(f ? fwrite(GP(ARG(0)), ARG(1), ARG(2), f) : 0); a32_errno_out(c); }
static void h_fgets(struct a32ctx *c) { FILE *f = FP(c, ARG(2)); RET(f && fgets(GP(ARG(0)), (int)ARG(1), f) ? ARG(0) : 0); }
static void h_fputs(struct a32ctx *c) { FILE *f = FP(c, ARG(1)); RET(f ? fputs(GP(ARG(0)), f) : -1); }
static void h_puts(struct a32ctx *c) { RET(puts(GP(ARG(0)))); }
static void h_fgetc(struct a32ctx *c) { FILE *f = FP(c, ARG(0)); RET(f ? fgetc(f) : -1); }
static void h_fputc(struct a32ctx *c) { FILE *f = FP(c, ARG(1)); RET(f ? fputc((int)ARG(0), f) : -1); }
static void h_ungetc(struct a32ctx *c) { FILE *f = FP(c, ARG(1)); RET(f ? ungetc((int)ARG(0), f) : -1); }
static void h_fflush(struct a32ctx *c) { RET(ARG(0) ? (FP(c, ARG(0)) ? fflush(FP(c, ARG(0))) : -1) : fflush(NULL)); }
static void h_fseek(struct a32ctx *c) { FILE *f = FP(c, ARG(0)); RET(f ? fseek(f, (long)(int32_t)ARG(1), (int)ARG(2)) : -1); a32_errno_out(c); }
static void h_ftell(struct a32ctx *c) { FILE *f = FP(c, ARG(0)); RET(f ? (int32_t)ftell(f) : -1); }
static void h_rewind(struct a32ctx *c) { FILE *f = FP(c, ARG(0)); if (f) rewind(f); }
static void h_feof(struct a32ctx *c) { FILE *f = FP(c, ARG(0)); RET(f ? feof(f) : 1); }
static void h_ferror(struct a32ctx *c) { FILE *f = FP(c, ARG(0)); RET(f ? ferror(f) : 1); }
static void h_clearerr(struct a32ctx *c) { FILE *f = FP(c, ARG(0)); if (f) clearerr(f); }
static void h_setvbuf(struct a32ctx *c) { RET(0); }               // the host keeps its own buffers
static void h_setbuf(struct a32ctx *c) { }
static void h_fgetpos(struct a32ctx *c) { FILE *f = FP(c, ARG(0)); long p = f ? ftell(f) : -1; *(int32_t *)G(ARG(1)) = (int32_t)p; RET(p < 0 ? -1 : 0); }
static void h_fsetpos(struct a32ctx *c) { FILE *f = FP(c, ARG(0)); RET(f ? fseek(f, *(int32_t *)G(ARG(1)), SEEK_SET) : -1); }
static void h_fileno(struct a32ctx *c) { FILE *f = FP(c, ARG(0)); RET(f ? fileno(f) : -1); }
uint32_t a32_vformat(struct a32ctx *c, char *out, size_t n, uint32_t fmt, int first_arg, uint32_t va);   // a32libc.c
static void h_fprintf(struct a32ctx *c) {
    FILE *f = FP(c, ARG(0)); char buf[4096];
    uint32_t n = a32_vformat(c, buf, sizeof buf, ARG(1), 2, 0);
    if (f) fputs(buf, f);
    RET(n);
}
static void h_vfprintf(struct a32ctx *c) { FILE *f = FP(c, ARG(0)); char buf[4096]; uint32_t n = a32_vformat(c, buf, sizeof buf, ARG(1), -1, ARG(2)); if (f) fputs(buf, f); RET(n); }
static void h_vprintf(struct a32ctx *c) { char buf[4096]; uint32_t n = a32_vformat(c, buf, sizeof buf, ARG(0), -1, ARG(1)); fputs(buf, stdout); RET(n); }
static void h_perror(struct a32ctx *c) { int e = *(int32_t *)A32_G(c, c->tp + A32_ERRNO_AT); fprintf(stderr, "%s: error %d\n", ARG(0) ? GP(ARG(0)) : "", e); }
static void h_popen(struct a32ctx *c) { seterr(c, 38); RET(0); }   // no other processes on iOS (ENOSYS)
static void h_pclose(struct a32ctx *c) { RET(-1); }

// ---------------- time ----------------
static void h_nanosleep(struct a32ctx *c) {
    int32_t *t = G(ARG(0));
    struct timespec ts = {t[0], t[1]}, rem = {0, 0};
    int r = nanosleep(&ts, &rem);
    if (r && ARG(1)) { int32_t *o = G(ARG(1)); o[0] = (int32_t)rem.tv_sec; o[1] = (int32_t)rem.tv_nsec; }
    if (r) a32_errno_out(c);
    RET(r);
}
static void h_clock_getres(struct a32ctx *c) { if (ARG(1)) { int32_t *o = G(ARG(1)); o[0] = 0; o[1] = 1; } RET(0); }
static void h_clock_nanosleep(struct a32ctx *c) {
    int32_t *t = G(ARG(2)); int64_t ns = (int64_t)t[0] * 1000000000ll + t[1];
    if (ARG(1) & 1) {                                             // TIMER_ABSTIME on the guest's clock
        struct timespec now; HCLOCK((int)ARG(0), &now);
        ns -= now.tv_sec * 1000000000ll + now.tv_nsec;
    }
    if (ns > 0) { struct timespec ts = {ns / 1000000000ll, ns % 1000000000ll}; nanosleep(&ts, NULL); }
    RET(0);
}
static void h_clock(struct a32ctx *c) { RET((uint32_t)clock()); }
static void h_difftime(struct a32ctx *c) { double d = (double)(int32_t)ARG(0) - (double)(int32_t)ARG(1); uint64_t b; memcpy(&b, &d, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32); }
// struct tm in the guest: 9 ints, long tm_gmtoff, char *tm_zone (44 bytes)
static uint32_t zone_str(struct a32ctx *c, const char *z) {      // time zone names, copied once into the guest
    static struct { char name[16]; uint32_t g; } zs[16]; static int nz; static pthread_mutex_t zm = PTHREAD_MUTEX_INITIALIZER;
    if (!z) return 0;
    pthread_mutex_lock(&zm);
    for (int i = 0; i < nz; i++) if (!strcmp(zs[i].name, z)) { pthread_mutex_unlock(&zm); return zs[i].g; }
    uint32_t g = 0;
    if (nz < 16) { strncpy(zs[nz].name, z, 15); g = a32_malloc(c, 16); strncpy(G(g), z, 15); ((char *)G(g))[15] = 0; zs[nz++].g = g; }
    pthread_mutex_unlock(&zm);
    return g;
}
static void tm_out(struct a32ctx *c, const struct tm *t, uint32_t g) {
    int32_t *o = G(g);
    o[0] = t->tm_sec; o[1] = t->tm_min; o[2] = t->tm_hour; o[3] = t->tm_mday; o[4] = t->tm_mon; o[5] = t->tm_year;
    o[6] = t->tm_wday; o[7] = t->tm_yday; o[8] = t->tm_isdst; o[9] = (int32_t)t->tm_gmtoff; o[10] = (int32_t)zone_str(c, t->tm_zone);
}
static void tm_in(struct a32ctx *c, uint32_t g, struct tm *t) {
    int32_t *o = G(g); memset(t, 0, sizeof *t);
    t->tm_sec = o[0]; t->tm_min = o[1]; t->tm_hour = o[2]; t->tm_mday = o[3]; t->tm_mon = o[4]; t->tm_year = o[5];
    t->tm_wday = o[6]; t->tm_yday = o[7]; t->tm_isdst = o[8]; t->tm_gmtoff = o[9];
}
static void h_localtime_r(struct a32ctx *c) { time_t t = *(int32_t *)G(ARG(0)); struct tm r; localtime_r(&t, &r); tm_out(c, &r, ARG(1)); RET(ARG(1)); }
static void h_gmtime_r(struct a32ctx *c) { time_t t = *(int32_t *)G(ARG(0)); struct tm r; gmtime_r(&t, &r); tm_out(c, &r, ARG(1)); RET(ARG(1)); }
static uint32_t tm_static(struct a32ctx *c) { static _Thread_local uint32_t g; if (!g) g = a32_malloc(c, 44); return g; }
static void h_localtime(struct a32ctx *c) { time_t t = *(int32_t *)G(ARG(0)); struct tm r; localtime_r(&t, &r); uint32_t g = tm_static(c); tm_out(c, &r, g); RET(g); }
static void h_gmtime(struct a32ctx *c) { time_t t = *(int32_t *)G(ARG(0)); struct tm r; gmtime_r(&t, &r); uint32_t g = tm_static(c); tm_out(c, &r, g); RET(g); }
static void h_mktime(struct a32ctx *c) { struct tm t; tm_in(c, ARG(0), &t); time_t r = mktime(&t); tm_out(c, &t, ARG(0)); RET((int32_t)r); }
static void h_strftime(struct a32ctx *c) { struct tm t; tm_in(c, ARG(3), &t); RET(strftime(GP(ARG(0)), ARG(1), GP(ARG(2)), &t)); }

// ---------------- memory maps: inside the guest window ----------------
// Anonymous maps come from the guest heap (page aligned, zeroed); file maps are read into such a block (private
// copies; shared writes are not written back). Fixed addresses are honoured inside the window.
static struct gmap maps = GMAP_INIT;                              // guest address -> size | 1 if the block is ours
// fresh zero pages for a guest range: big ranges are mapped anew on the host (no memory is touched, and what the range
// held is given back), small ones cleared. Unity's heap reserves half a gigabyte at a time and only uses part of it
// Only whole host pages are mapped anew, and the ends cleared: an iPhone's and a Mac's pages are 16 KB, so a guest
// range in 4 KB pages mapped as it stood took up to 12 KB past its end with it (Unity trims an aligned reservation
// with munmap; the memory after the trimmed piece, a thread's guest stack, came back zeroed: Flappy Bird's bus error
// in the Simulator, Dec 25)
static void fresh_pages(struct a32ctx *c, uint32_t g, uint32_t sz) {
    static uintptr_t hp; if (!hp) hp = (uintptr_t)sysconf(_SC_PAGESIZE);
    if ((uint64_t)g + sz > 0x100000000ull) sz = (uint32_t)(0x100000000ull - g);   // never past the guest window
    uintptr_t lo = (uintptr_t)G(g), hi = lo + sz, a = (lo + hp - 1) & ~(hp - 1), b = hi & ~(hp - 1);
    if (sz >= 65536 && b > a && b - a >= 65536) {
        void *p = mmap((void *)a, b - a, PROT_READ | PROT_WRITE, MAP_FIXED | MAP_PRIVATE | MAP_ANON | MAP_NORESERVE, -1, 0);
        if (p != MAP_FAILED) { memset((void *)lo, 0, a - lo); memset((void *)b, 0, hi - b); return; }
    }
    memset(G(g), 0, sz);
}
static void h_mmap(struct a32ctx *c) {
    uint32_t addr = ARG(0), len = ARG(1); int prot = (int)ARG(2), flags = (int)ARG(3), fd = (int)ARG(4); int64_t off = (int32_t)ARG(5);
    (void)prot;
    if (!len) { seterr(c, 22); RET(0xFFFFFFFFu); return; }
    uint32_t sz = (len + 4095) & ~4095u, g, ours = 0;
    if ((flags & 0x10) && addr) g = addr;                         // MAP_FIXED
    else {
        g = a32_malloc(c, sz);                                    // blocks over 2 KB come page-aligned
        if (!g) {
            static int said; if (said++ < 8) fprintf(stderr, "a32: mmap of %u KB failed: the guest heap is full\n", sz >> 10);
            seterr(c, 12); RET(0xFFFFFFFFu); return;
        }
        ours = 1;
    }
    fresh_pages(c, g, sz);
    if (!(flags & 0x20) && fd >= 0) {                             // a file map: read the bytes in
        uint32_t got = 0;
        while (got < len) { ssize_t r = pread(fd, (char *)G(g) + got, len - got, off + got); if (r <= 0) break; got += (uint32_t)r; }
    }
    pthread_mutex_lock(&maps.mu); gm_put_locked(&maps, g, (void *)(uintptr_t)(sz | ours)); pthread_mutex_unlock(&maps.mu);
    RET(g);
}
static void h_mmap2(struct a32ctx *c) {                           // offset in 4096-byte pages
    uint32_t keep = c->r[13]; (void)keep;
    int64_t pg = (int32_t)ARG(5);
    uint32_t w[6] = {ARG(0), ARG(1), ARG(2), ARG(3), ARG(4), (uint32_t)(pg * 4096)};
    uint32_t sp = c->r[13];
    // reuse h_mmap with the byte offset in place of the page number
    *(uint32_t *)G(sp + 4) = w[5];
    h_mmap(c);
    *(uint32_t *)G(sp + 4) = (uint32_t)pg;
}
// a whole map we gave is handed back to the heap, its memory to the host; part of one (or a fixed map) only loses its
// contents' memory
static void h_munmap(struct a32ctx *c) {
    uint32_t g = ARG(0), sz = (ARG(1) + 4095) & ~4095u;
    if (!ARG(1) || (uint64_t)g + ((uint64_t)ARG(1) + 4095) > 0x100000000ull) {   // past the 32-bit space: Linux refuses it
        static int said; if (said++ < 4) fprintf(stderr, "a32: munmap(%#x, %#x) refused: past the end of 32-bit memory\n", g, ARG(1));
        seterr(c, 22); RET(0xFFFFFFFFu); return;
    }
    uintptr_t v = (uintptr_t)gm_take(&maps, g);
    if (v && (v & ~(uintptr_t)1) == sz && (v & 1)) { fresh_pages(c, g, sz); a32_free(c, g); RET(0); return; }
    if (v) { pthread_mutex_lock(&maps.mu); gm_put_locked(&maps, g, (void *)v); pthread_mutex_unlock(&maps.mu); }
    if (g >= 0x40000000u && sz >= 65536) fresh_pages(c, g, sz);   // inside the heap only, never over a library
    RET(0);
}
static void h_mprotect(struct a32ctx *c) { RET(0); }
// Linux's MADV_DONTNEED (4) on private memory: the pages read as zeros from then on, which allocators count on (a
// block given back this way isn't cleared again when it's handed out). The rest is only advice
static void h_madvise(struct a32ctx *c) {
    uint32_t g = ARG(0), n = ARG(1);
    if ((int)ARG(2) == 4 && n && g >= 0x10000u && (uint64_t)g + n <= 0xFFFFF000ull) {
        uint32_t lo = g & ~4095u, sz = ((g + n + 4095) & ~4095u) - lo;
        if (lo >= 0x40000000u) fresh_pages(c, lo, sz);            // the heap and maps, never a library's own pages
    }
    RET(0);
}
static void h_msync(struct a32ctx *c) { RET(0); }
static void h_mlock(struct a32ctx *c) { RET(0); }
static void h_mremap(struct a32ctx *c) {
    uint32_t old = ARG(0), olen = ARG(1), nlen = ARG(2);
    uint32_t g = a32_malloc(c, ((nlen + 4095) & ~4095u) + 4096);
    if (!g) { seterr(c, 12); RET(0xFFFFFFFFu); return; }
    g = (g + 4095) & ~4095u;
    memset(G(g), 0, nlen); memcpy(G(g), G(old), olen < nlen ? olen : nlen);
    RET(g);
}
static void h_mincore(struct a32ctx *c) { uint32_t n = (ARG(1) + 4095) / 4096; memset(G(ARG(2)), 1, n); RET(0); }

// ---------------- setjmp / longjmp: the guest's callee-saved registers, sp and return address ----------------
// jmp_buf: r4-r11, sp, lr, then d8-d15 (which live in host v4-v7 while guest code runs)
static void h_setjmp(struct a32ctx *c) {
    uint32_t *b = G(ARG(0));
    for (int i = 0; i < 8; i++) b[i] = c->r[4 + i];
    b[8] = c->r[13]; b[9] = c->r[14];
    memcpy(b + 10, c->q4_7, 64);
    RET(0);
}
static void h_longjmp(struct a32ctx *c) {
    uint32_t *b = G(ARG(0)); uint32_t v = ARG(1);
    for (int i = 0; i < 8; i++) c->r[4 + i] = b[i];
    c->r[13] = b[8]; c->r[14] = b[9];
    memcpy(c->q4_7, b + 10, 64);
    RET(v ? v : 1);                                               // returns from the setjmp call again
}

// ---------------- signals between 32-bit threads ----------------
// pthread_kill/tkill from 32-bit code marks the signal pending on the target guest thread and sends that host thread
// one host signal; its host handler runs the guest's handler there, on the guest's own stack below where it was
// stopped, with a guest siginfo and ucontext that hold the registers it interrupted. Mono's garbage collector stops
// every thread this way (it waits for each to answer, then scans their stacks): without it Flappy Bird's Unity froze
// after 26 frames (Dec 25). sigsuspend and the signal masks are kept per thread for the same reason.
#if defined(__APPLE__)
#define A32_HOSTSIG SIGEMT
#else
#define A32_HOSTSIG (SIGRTMIN + 4)
#endif
#include <signal.h>
#include <dlfcn.h>
#if !defined(__APPLE__)
#include <ucontext.h>   // Apple's <ucontext.h> wants _XOPEN_SOURCE; <signal.h> already gives a handler's ucontext_t there
#endif
static uint32_t sig_handlers[65][4];      // bionic's 32-bit struct sigaction: handler, mask, flags, restorer
static uint64_t sig_pending[4096], sig_blocked[4096]; static int sig_waiting[4096];
int a32_describe_thread(const void *pc, const unsigned long long *regs, char *out, size_t n);
uint32_t a32_guest_of_host(const void *pc); struct a32ctx *a32_thread_ctx_if_any(void);
int a32_interp_state(uint32_t *gr, uint32_t *gpc);
static void run_guest_handler(struct a32ctx *c, uint32_t id, int s, const uint32_t *gr, uint32_t gpc) {
    uint32_t h = sig_handlers[s][0], mask = sig_handlers[s][1], fl = sig_handlers[s][2];
    if (h <= 1) return;                                           // SIG_DFL, SIG_IGN: nothing runs
    if (fl & 0x80000000u) sig_handlers[s][0] = 0;                 // SA_RESETHAND
    uint64_t keepb = sig_blocked[id];
    sig_blocked[id] |= (uint64_t)mask | ((fl & 0x40000000u) ? 0 : 1ull << (s - 1));   // unless SA_NODEFER
    const uint32_t *R = gr ? gr : c->r;
    uint32_t keep_sp = c->sp, sp0 = gr ? gr[13] : (c->r[13] && c->r[13] < c->sp ? c->r[13] : c->sp);
    uint32_t f = (sp0 - 512 - 128 - 1024) & ~15u;                 // siginfo (128 bytes), then the ucontext, well below
                                                                  // what a translated push may store before moving sp
    uint8_t *si = A32_G(c, f), *uc = si + 128;
    memset(si, 0, 128 + 1024);
    ((int32_t *)si)[0] = s; ((int32_t *)si)[2] = -6; ((int32_t *)si)[3] = (int32_t)getpid();   // SI_TKILL
    uint32_t *mc = (uint32_t *)(uc + 20);   // sigcontext: trap_no, error_code, oldmask, r0-r10, fp, ip, sp, lr, pc, cpsr
    for (int k = 0; k < 13; k++) mc[3 + k] = R[k];
    mc[2] = (uint32_t)keepb; mc[16] = sp0; mc[17] = R[14]; mc[18] = gpc & ~1u; mc[19] = 0x10 | ((gpc & 1) ? 0x20 : 0);
    *(uint32_t *)(uc + 104) = (uint32_t)keepb;                    // uc_sigmask
    int32_t gerr = *(int32_t *)A32_G(c, c->tp + A32_ERRNO_AT);
    c->sp = f;
    uint32_t w[3] = { (uint32_t)s, f, f + 128 };
    a32_callx(c, h, w, (fl & 4) ? 3 : 1);                         // SA_SIGINFO: (sig, info, ucontext)
    c->sp = keep_sp;
    *(int32_t *)A32_G(c, c->tp + A32_ERRNO_AT) = gerr;
    sig_blocked[id] = keepb;
}
static void deliver_pending(struct a32ctx *c, uint32_t id, const uint32_t *gr, uint32_t gpc) {
    for (;;) {
        uint64_t p = __atomic_load_n(&sig_pending[id], __ATOMIC_ACQUIRE) & ~sig_blocked[id];
        if (!p) return;
        int s = __builtin_ctzll(p) + 1;
        __atomic_and_fetch(&sig_pending[id], ~(1ull << (s - 1)), __ATOMIC_ACQ_REL);
        run_guest_handler(c, id, s, gr, gpc);
    }
}
// a32rt.S's code where the guest's registers are in host w0-w14 (from the dispatcher to its end), less the windows after
// a call into C where only the context holds them: a GC signal that landed in the dispatcher took the context's sp,
// left there by the last call into C and often far above the guest's frames now, and the handler's frame went over
// them (Flappy Bird's Simulator runs: a bus error writing through a pointer read back as 0 from libunity's stack)
extern char a32_rt_live_lo[], a32_rt_live_hi[], a32_cw1_lo[], a32_cw1_hi[], a32_cw2_lo[], a32_cw2_hi[], a32_cw3_lo[], a32_cw3_hi[],
            a32_cw4_lo[], a32_cw4_hi[];
static int rt_live(uintptr_t p) {
    if (p < (uintptr_t)a32_rt_live_lo || p >= (uintptr_t)a32_rt_live_hi) return 0;
    if ((p >= (uintptr_t)a32_cw1_lo && p < (uintptr_t)a32_cw1_hi) || (p >= (uintptr_t)a32_cw2_lo && p < (uintptr_t)a32_cw2_hi) ||
        (p >= (uintptr_t)a32_cw3_lo && p < (uintptr_t)a32_cw3_hi) || (p >= (uintptr_t)a32_cw4_lo && p < (uintptr_t)a32_cw4_hi)) return 0;
    return 1;
}
static volatile int dump_req[4096], dump_req_kind[4096];
static void host_sig(int hs, siginfo_t *si, void *ucv) {
    (void)hs; (void)si;
    uint32_t id = my_tid; struct a32ctx *c = a32_thread_ctx_if_any();
    if (id && id < 4096 && dump_req[id]) {                        // a32_dump_threads: where this thread is now
        dump_req[id] = 0;
        ucontext_t *u0 = ucv; char d[1100];
#if defined(__APPLE__)
        const void *pc0 = (const void *)u0->uc_mcontext->__ss.__pc; const unsigned long long *rg0 = (const unsigned long long *)u0->uc_mcontext->__ss.__x;
#else
        const void *pc0 = (const void *)u0->uc_mcontext.pc; const unsigned long long *rg0 = (const unsigned long long *)u0->uc_mcontext.regs;
#endif
        int w = c ? a32_describe_thread(pc0, rg0, d, sizeof d) : 0;
        if (w == 1 && rt_live((uintptr_t)pc0)) snprintf(d + strlen(d), sizeof d - strlen(d), " (in the dispatcher: next %#x)", (uint32_t)rg0[16]);
        char hn[900] = ""; Dl_info di; memset(&di, 0, sizeof di);   // the host function it is in, when not guest code
        if (w == 1 && dladdr(pc0, &di) && di.dli_sname)
            snprintf(hn, sizeof hn, " [host %s+%#lx, host lr %p]", di.dli_sname, (unsigned long)((uintptr_t)pc0 - (uintptr_t)di.dli_saddr),
#if defined(__APPLE__)
                     (void *)u0->uc_mcontext->__ss.__lr);
#else
                     (void *)u0->uc_mcontext.regs[30]);
#endif
        if (w == 1 && !di.dli_sname && dladdr(pc0, &di) && di.dli_fname) { const char *b = strrchr(di.dli_fname, '/');
            snprintf(hn, sizeof hn, " [host %s+%#lx]", b ? b + 1 : di.dli_fname, (unsigned long)((uintptr_t)pc0 - (uintptr_t)di.dli_fbase)); }
        if (w == 1 && dump_req_kind[id] == 2) {                    // a busy thread in host code: the host calls under it
#if defined(__APPLE__)
            uintptr_t fp = (uintptr_t)u0->uc_mcontext->__ss.__fp;
#else
            uintptr_t fp = (uintptr_t)u0->uc_mcontext.regs[29];
#endif
            size_t k = strlen(hn);
            for (int f = 0; f < 10 && fp && !(fp & 7) && k + 80 < sizeof hn; f++) {
                uintptr_t next = ((uintptr_t *)fp)[0], ret = ((uintptr_t *)fp)[1] & 0x0000000fffffffffULL;
                Dl_info fi; memset(&fi, 0, sizeof fi);
                if (ret && dladdr((void *)ret, &fi)) {
                    const char *b = fi.dli_fname ? strrchr(fi.dli_fname, '/') : NULL;
                    k += (size_t)snprintf(hn + k, sizeof hn - k, " < %s:%s", b ? b + 1 : "?", fi.dli_sname ? fi.dli_sname : "?");
                }
                if (next <= fp) break; fp = next;
            }
        }
        int waiting = w == 1 && di.dli_sname && (strstr(di.dli_sname, "wait") || strstr(di.dli_sname, "kevent") || strstr(di.dli_sname, "nanosleep"));
        if (dump_req_kind[id] == 1 || !waiting)                   // the repeats: only threads that are busy, as they move
            fprintf(stderr, "a32 thread %u%s: %s%s\n", id, dump_req_kind[id] == 1 ? "" : " (again)", w ? d : "not in 32-bit code", hn);
    }
    if (!id || !c || __atomic_load_n(&sig_waiting[id], __ATOMIC_ACQUIRE)) return;   // sigsuspend delivers for itself
    int e = errno;
    ucontext_t *u = ucv;
#if defined(__APPLE__)
    const void *pc = (const void *)u->uc_mcontext->__ss.__pc; const unsigned long long *regs = (const unsigned long long *)u->uc_mcontext->__ss.__x;
#else
    const void *pc = (const void *)u->uc_mcontext.pc; const unsigned long long *regs = (const unsigned long long *)u->uc_mcontext.regs;
#endif
    char tmp[64]; uint32_t gr[15];
    int where = a32_describe_thread(pc, regs, tmp, sizeof tmp);
    if (where == 2) {                                             // in recompiled code: guest r0-r14 are host w0-w14
        for (int k = 0; k < 15; k++) gr[k] = (uint32_t)regs[k];
        deliver_pending(c, id, gr, a32_guest_of_host(pc));
    } else if (where == 1) {                                      // in host code called from guest code
        uint32_t gpc;
        if (rt_live((uintptr_t)pc)) {                              // the dispatcher or a run-time helper (a32rt.S): the
            for (int k = 0; k < 15; k++) gr[k] = (uint32_t)regs[k];   // guest's registers are the host's, and the
            deliver_pending(c, id, gr, gr[14]);                    // context's copy can be from long ago
        } else if (a32_interp_state(gr, &gpc)) deliver_pending(c, id, gr, gpc);   // the interpreter: its own registers
        else {                                                     // C code: the context's copy, as the call left it;
            memcpy(gr, c->r, sizeof gr);                           // its sp is also kept no higher than the host's w13
            uint32_t w13 = (uint32_t)regs[13];                     // where that lies in this thread's guest stack
            if (c->stack_size && w13 >= c->stack_lo && w13 - c->stack_lo < c->stack_size && w13 < gr[13]) gr[13] = w13;
            deliver_pending(c, id, gr, c->r[14]);
        }
    }
    errno = e;
}
static pthread_once_t sig_once = PTHREAD_ONCE_INIT;
static void sig_install(void) {
    struct sigaction sa; memset(&sa, 0, sizeof sa);
    sa.sa_sigaction = host_sig; sa.sa_flags = SA_SIGINFO | SA_RESTART; sigemptyset(&sa.sa_mask);
    sigaction(A32_HOSTSIG, &sa, NULL);
}
// every 32-bit thread says where it is (a game that stops changing its picture: which thread spins or waits, where).
// The lab's Simulator runs turn it on (LAB_THREADS), 25 and 50 seconds after the 32-bit libraries start
void a32_dump_threads(void) {
    pthread_once(&sig_once, sig_install);
    uint32_t n = nthr;
    for (uint32_t id = 1; id < n && id < 4096; id++)
        if (thr[id].used && thr[id].h) { dump_req_kind[id] = 1; dump_req[id] = 1; pthread_kill(thr[id].h, A32_HOSTSIG); usleep(20000); }
    for (int round = 0; round < 12; round++)                      // then the busy ones again, to catch them in 32-bit code
        for (uint32_t id = 1; id < n && id < 4096; id++)
            if (thr[id].used && thr[id].h) { dump_req_kind[id] = 2; dump_req[id] = 1; pthread_kill(thr[id].h, A32_HOSTSIG); usleep(3000); }
}
static void *dump_watch(void *a) { (void)a; sleep(25); a32_dump_threads(); sleep(25); a32_dump_threads(); return NULL; }
void a32_dump_threads_later(void) { if (!getenv("LAB_THREADS") && !getenv("A32_DUMP_THREADS")) return; pthread_t t; if (!pthread_create(&t, NULL, dump_watch, NULL)) pthread_detach(t); }
static int send_sig(uint32_t id, uint32_t s) {                    // 0 or an errno
    if (id == 0 || id >= 4096 || !thr[id].used) return 3;         // ESRCH
    if (s == 0) return 0;
    if (s > 64) return 22;
    pthread_once(&sig_once, sig_install);
    if (sig_handlers[s][0] <= 1) return 0;                        // no guest handler: nothing to run
    __atomic_or_fetch(&sig_pending[id], 1ull << (s - 1), __ATOMIC_ACQ_REL);
    return pthread_kill(thr[id].h, A32_HOSTSIG);
}
static void h_sigaction(struct a32ctx *c) {
    uint32_t s = ARG(0), act = ARG(1), old = ARG(2);
    if (s >= 65) { seterr(c, 22); RET(-1); return; }
    if (old) memcpy(G(old), sig_handlers[s], 16);
    if (act) memcpy(sig_handlers[s], G(act), 16);
    RET(0);
}
static void h_signal(struct a32ctx *c) { uint32_t s = ARG(0); if (s >= 65) { RET(0xFFFFFFFFu); return; } uint32_t o = sig_handlers[s][0]; sig_handlers[s][0] = ARG(1); RET(o); }
static void h_sigemptyset(struct a32ctx *c) { *(uint32_t *)G(ARG(0)) = 0; RET(0); }
static int mask_op(struct a32ctx *c, uint32_t how, uint32_t set, uint32_t old) {   // the guest's sigset_t is 32 bits
    uint32_t id = self_id(); uint64_t b = sig_blocked[id];
    if (old) *(uint32_t *)G(old) = (uint32_t)b;
    if (set) {
        uint64_t m = *(uint32_t *)G(set);
        if (how == 0) b |= m; else if (how == 1) b &= ~m; else if (how == 2) b = (b & ~0xFFFFFFFFull) | m; else return 22;
        sig_blocked[id] = b;
        deliver_pending(c, id, NULL, c->r[14]);                   // anything just unblocked runs now
    }
    return 0;
}
static void h_sigprocmask(struct a32ctx *c) { int e = mask_op(c, ARG(0), ARG(1), ARG(2)); if (e) { seterr(c, e); RET(-1); } else RET(0); }
static void h_pthread_sigmask(struct a32ctx *c) { RET((uint32_t)mask_op(c, ARG(0), ARG(1), ARG(2))); }
static void h_sigaltstack(struct a32ctx *c) { if (ARG(1)) memset(G(ARG(1)), 0, 12); RET(0); }
static void h_sigsuspend(struct a32ctx *c) {                       // waits for a signal the mask lets through, runs it
    uint32_t id = self_id(); uint64_t keep = sig_blocked[id];
    pthread_once(&sig_once, sig_install);
    sigset_t hb, old; sigemptyset(&hb); sigaddset(&hb, A32_HOSTSIG);
    pthread_sigmask(SIG_BLOCK, &hb, &old);                        // no wake-up lost between the check and the wait
    sig_blocked[id] = (keep & ~0xFFFFFFFFull) | (ARG(0) ? *(uint32_t *)G(ARG(0)) : 0);
    __atomic_store_n(&sig_waiting[id], 1, __ATOMIC_RELEASE);
    sigset_t w = old; sigdelset(&w, A32_HOSTSIG);
    while (!(__atomic_load_n(&sig_pending[id], __ATOMIC_ACQUIRE) & ~sig_blocked[id])) sigsuspend(&w);
    __atomic_store_n(&sig_waiting[id], 0, __ATOMIC_RELEASE);
    pthread_sigmask(SIG_SETMASK, &old, NULL);
    deliver_pending(c, id, NULL, c->r[14]);
    sig_blocked[id] = keep;
    deliver_pending(c, id, NULL, c->r[14]);
    seterr(c, 4); RET(-1);                                        // EINTR, as always
}

// ---------------- environment, system information ----------------
static void h_getenv(struct a32ctx *c) {                         // copies, kept per name
    const char *n = GP(ARG(0)); const char *v = n ? getenv(n) : NULL;
    if (!v) { RET(0); return; }
    static struct gmap envs = GMAP_INIT;
    uint32_t h = 5381; for (const char *p = n; *p; p++) h = h * 33 + (uint8_t)*p;
    char *old = gm_get(&envs, h | 1);
    if (old && !strcmp(old, v)) { RET((uint32_t)(uintptr_t)gm_get(&envs, h & ~1u)); return; }
    uint32_t g = a32_malloc(c, (uint32_t)strlen(v) + 1); strcpy(G(g), v);
    pthread_mutex_lock(&envs.mu); gm_put_locked(&envs, h | 1, strdup(v)); gm_put_locked(&envs, h & ~1u, (void *)(uintptr_t)g); pthread_mutex_unlock(&envs.mu);
    RET(g);
}
// the guest's page is 4 KB, as on an armv7 phone, because its maps are made in 4 KB steps here: the host's 16 KB
// (iPhone, Mac) made Unity reserve size + alignment - 16 KB, find its 4 KB-aligned block short, and unmap a tail of
// "minus 12 KB", the whole rest of memory (Flappy Bird in the Simulator, Dec 25)
static void h_sysconf(struct a32ctx *c) { int n = (int)ARG(0); RET(n == 0x27 || n == 0x28 ? 4096 : (int32_t)HSYSCONF(n)); }
static void h_getpagesize(struct a32ctx *c) { RET(4096); }
static void h_strerror(struct a32ctx *c) {
    static _Thread_local uint32_t g;
    if (!g) g = a32_malloc(c, 128);
    snprintf(G(g), 128, "error %d", (int)ARG(0));
    RET(g);
}
static void h_strerror_r(struct a32ctx *c) { snprintf(GP(ARG(1)), ARG(2), "error %d", (int)ARG(0)); RET(0); }
static void h_uname(struct a32ctx *c) {                          // bionic: 6 fields of 65 bytes
    char *o = G(ARG(0)); memset(o, 0, 6 * 65);
    strcpy(o, "Linux"); strcpy(o + 65, "localhost"); strcpy(o + 130, "4.19.0"); strcpy(o + 195, "#1"); strcpy(o + 260, "armv7l");
    RET(0);
}
static void h_getrlimit(struct a32ctx *c) { uint32_t *o = G(ARG(1)); o[0] = o[1] = ARG(0) == 3 ? 8u << 20 : 0xFFFFFFFFu; RET(0); }   // RLIMIT_STACK 8 MB, else none
static void h_getrusage(struct a32ctx *c) { memset(G(ARG(1)), 0, 72); RET(0); }
static void h_property_get(struct a32ctx *c) {
    char *v = G(ARG(1)); v[0] = 0;
#ifdef A32_WITH_LX
    {   // the shim answers for a 64-bit app; a 32-bit one reads the 32-bit ABI, as Linux's own path below gives it
        // (Unity in the Simulator called its CPU "ARM64 FP ASIMD AES", where Linux showed "ARMv7 VFPv3 NEON", Dec 25)
        const char *k = GP(ARG(0)), *a = NULL;
        if (!strcmp(k, "ro.product.cpu.abi")) a = "armeabi-v7a";
        else if (!strcmp(k, "ro.product.cpu.abilist") || !strcmp(k, "ro.product.cpu.abilist32")) a = "armeabi-v7a,armeabi";
        if (a) { strcpy(v, a); RET((uint32_t)strlen(a)); return; }
    }
    RET(lxs___system_property_get(GP(ARG(0)), v));
#else
    const char *k = GP(ARG(0));
    if (!strcmp(k, "ro.build.version.sdk")) strcpy(v, "30");
    else if (!strcmp(k, "ro.product.cpu.abi")) strcpy(v, "armeabi-v7a");
    RET(strlen(v));
#endif
}
static void h_property_find(struct a32ctx *c) { RET(0); }
static void h_prctl(struct a32ctx *c) { RET(0); }
// futex (ARM's 240) on guest words. The timeout is the guest's 32-bit timespec; for the requeue and wake-op forms the
// fourth argument is a count, not a pointer. Unity's job threads wait on it: answering 0 at once (as before Dec 25) left
// three of Flappy Bird's threads spinning and its main thread never drew
#ifdef A32_WITH_LX
long lxs_syscall(long n, long a, long b, long c, long d, long e, long f);
#else
#include <sys/syscall.h>
#endif
static void a32_futex(struct a32ctx *c) {
    uint32_t ua = ARG(1), op = ARG(2), val = ARG(3), t = ARG(4), ua2 = ARG(5), val3 = ARG(6);
    int cmd = (int)(op & 127);
    struct timespec ts, *tp = NULL;
    long four = (long)t;
    if ((cmd == 0 || cmd == 9) && t) {
        int32_t *g = G(t); ts.tv_sec = g[0]; ts.tv_nsec = g[1]; tp = &ts; four = (long)(intptr_t)tp;
    } else if (cmd == 0 || cmd == 9) four = 0;
    long r;
#ifdef A32_WITH_LX
    r = lxs_syscall(98, (long)(intptr_t)G(ua), (long)op, (long)(int32_t)val, four, ua2 ? (long)(intptr_t)G(ua2) : 0, (long)(int32_t)val3);
#else
    r = syscall(SYS_futex, G(ua), (int)op, (int)val, (void *)four, ua2 ? G(ua2) : NULL, (int)val3);
#endif
    if (r < 0) a32_errno_out(c);
    RET((uint32_t)r);
}
static void h_syscall(struct a32ctx *c);
static void say_exit(const char *what, int code);
// svc #0 in recompiled code (a32rt.S's a32_svc_entry): the number is in r7, the arguments in r0-r6, the result goes to
// r0 as a negative errno, as the kernel gives it. Returns the guest address to go on from
uint32_t a32_svc(struct a32ctx *c, uint32_t next) {
    uint32_t n = c->r[7];
    if (n == 0xF0002) { c->r[0] = 0; return next; }              // cacheflush: the interpreter reads guest memory as it is
    if (n == 0xF0005) { c->tp = c->r[0]; c->r[0] = 0; return next; }   // set_tls
    // anything else goes through syscall(): shift the arguments up one and put the number first
    uint32_t keep[7]; memcpy(keep, c->r, sizeof keep);
    uint32_t sp = c->r[13];
    c->r[13] -= 16;                                               // syscall()'s arguments past r3 go on the stack
    uint32_t *st = A32_G(c, c->r[13]);
    c->r[0] = n; c->r[1] = keep[0]; c->r[2] = keep[1]; c->r[3] = keep[2];
    st[0] = keep[3]; st[1] = keep[4]; st[2] = keep[5]; st[3] = keep[6];
    h_syscall(c);
    int32_t r = (int32_t)c->r[0];
    c->r[13] = sp;
    if (r == -1) r = -*(int32_t *)A32_G(c, c->tp + A32_ERRNO_AT);
    memcpy(c->r + 1, keep + 1, sizeof keep - 4);
    c->r[0] = (uint32_t)r;
    return next;
}
static void h_syscall(struct a32ctx *c) {                         // the few Unity and Mono make directly (ARM numbers)
    switch (ARG(0)) {
        case 224: RET(self_id() + 1000); return;                   // gettid
        case 238: { int e = send_sig(ARG(1) - 1000, ARG(2)); if (e) { seterr(c, e); RET(-1); } else RET(0); return; }   // tkill
        case 268: { int e = send_sig(ARG(2) - 1000, ARG(3)); if (e) { seterr(c, e); RET(-1); } else RET(0); return; }   // tgkill
        case 240: a32_futex(c); return;                            // futex
        case 158: sched_yield(); RET(0); return;                   // sched_yield
        case 20: RET((uint32_t)getpid()); return;                  // getpid
        case 241: RET(0); return;                                  // sched_setaffinity: the host picks cores
        case 242: {                                                // sched_getaffinity: the first four cores
            uint32_t n = ARG(2) < 128 ? ARG(2) : 128;
            if (ARG(3) && n) { memset(G(ARG(3)), 0, n); *(uint8_t *)G(ARG(3)) = 0x0F; }
            RET(n); return;
        }
        case 1: case 248: say_exit(ARG(0) == 1 ? "exit syscall" : "exit_group syscall", (int)ARG(1)); fflush(NULL); _exit((int)ARG(1));
        case 37: if ((int32_t)ARG(1) == (int32_t)getpid() || ARG(1) == 0) say_exit("kill self, signal", (int)ARG(2));   // kill
                 { int e = kill((pid_t)(int32_t)ARG(1), (int)ARG(2)) ? errno : 0; if (e) { seterr(c, e); RET(-1); } else RET(0); } return;
        case 384: {                                                // getrandom
            uint8_t *p = G(ARG(1)); uint32_t n = ARG(2);
            for (uint32_t k = 0; k < n; k++) p[k] = (uint8_t)(rand() >> 7);
#if defined(__APPLE__)
            arc4random_buf(p, n);
#endif
            RET(n); return;
        }
        default: seterr(c, 38); RET(-1);
    }
}
static void h_cxa_atexit(struct a32ctx *c) { RET(0); }            // the process never unloads guest libraries
static void h_cxa_finalize(struct a32ctx *c) { }
// a 32-bit game that quits on purpose leaves no crash report: say who called it and from where (Flappy Bird's quiet
// end in the Simulator, Dec 25)
static void say_exit(const char *what, int code) {
    char b[1024]; unsigned long long none[16] = {0};
    if (a32_describe_thread(NULL, none, b, sizeof b)) fprintf(stderr, "a32: %s(%d) %s\n", what, code, b);
    else fprintf(stderr, "a32: %s(%d)\n", what, code);
    fflush(stderr);
}
static void h_exit(struct a32ctx *c) { say_exit("exit", (int)ARG(0)); fflush(NULL); exit((int)ARG(0)); }
static void h_uexit(struct a32ctx *c) { say_exit("_exit", (int)ARG(0)); _exit((int)ARG(0)); }
static void h_getauxval(struct a32ctx *c) { RET(ARG(0) == 16 ? 0x7FFFFF : ARG(0) == 6 ? 4096 : 0); }   // AT_HWCAP: VFP, NEON, ...; AT_PAGESZ
static void h_realpath(struct a32ctx *c) {
    char buf[4096]; const char *p = GP(ARG(0));
#ifdef A32_WITH_LX
    char t[1024]; p = lx_path(p, t, sizeof t);
#endif
    char *r = realpath(p, buf);
    a32_errno_out(c);
    if (!r) { RET(0); return; }
    uint32_t out = ARG(1) ? ARG(1) : a32_malloc(c, (uint32_t)strlen(buf) + 1);
    strcpy(G(out), buf);
    RET(out);
}
static void h_basename(struct a32ctx *c) {                       // a pointer into the argument, as bionic gives
    const char *p = GP(ARG(0));
    if (!p || !*p) { RET(0); return; }
    const char *s = strrchr(p, '/');
    RET(s && s[1] ? ARG(0) + (uint32_t)(s + 1 - p) : ARG(0));
}
static void h_strtok_r(struct a32ctx *c) {                       // the save pointer holds guest addresses
    uint32_t s = ARG(0), d = ARG(1), save = ARG(2);
    if (!s) s = *(uint32_t *)G(save);
    if (!s) { RET(0); return; }
    const char *delim = G(d);
    char *p = G(s);
    p += strspn(p, delim);
    if (!*p) { *(uint32_t *)G(save) = 0; RET(0); return; }
    char *e = p + strcspn(p, delim);
    uint32_t tok = (uint32_t)(p - (char *)c->window);
    if (*e) { *e = 0; *(uint32_t *)G(save) = (uint32_t)(e + 1 - (char *)c->window); } else *(uint32_t *)G(save) = 0;
    RET(tok);
}
static void h_div(struct a32ctx *c) {                            // div_t is returned in memory: r0 points at it
    int32_t *o = G(ARG(0)); int32_t a = (int32_t)ARG(1), b = (int32_t)ARG(2);
    o[0] = b ? a / b : 0; o[1] = b ? a % b : 0;
}
static void h_lldiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); uint32_t out = a32cur_w(&k);
    int64_t a = (int64_t)a32cur_q(&k), b = (int64_t)a32cur_q(&k);
    int64_t q = b ? a / b : 0, r = b ? a % b : 0;
    memcpy(G(out), &q, 8); memcpy((char *)G(out) + 8, &r, 8);
}
// qsort with a guest comparison function: a simple merge sort over guest memory, calling the guest per compare
static void h_qsort(struct a32ctx *c) {
    uint32_t base = ARG(0), n = ARG(1), sz = ARG(2), cmp = ARG(3);
    if (n < 2 || !sz) return;
    uint32_t tmp = a32_malloc(c, n * sz);
    for (uint32_t w = 1; w < n; w *= 2) {
        for (uint32_t lo = 0; lo < n; lo += 2 * w) {
            uint32_t mid = lo + w < n ? lo + w : n, hi = lo + 2 * w < n ? lo + 2 * w : n, i = lo, j = mid, k = lo;
            while (i < mid && j < hi) {
                uint32_t a[2] = {base + i * sz, base + j * sz};
                int32_t r = (int32_t)a32_callx(c, cmp, a, 2);
                if (r <= 0) { memcpy(G(tmp + k * sz), G(base + i * sz), sz); i++; }
                else { memcpy(G(tmp + k * sz), G(base + j * sz), sz); j++; }
                k++;
            }
            while (i < mid) { memcpy(G(tmp + k * sz), G(base + i * sz), sz); i++; k++; }
            while (j < hi) { memcpy(G(tmp + k * sz), G(base + j * sz), sz); j++; k++; }
        }
        memcpy(G(base), G(tmp), n * sz);
    }
    a32_free(c, tmp);
}

// ---------------- dlopen / dlsym between the recompiled libraries, and system libraries' symbols ----------------
struct a32_libinfo_t { const char *name, *soname; uint32_t lo, hi, exidx, exidx_n, exp_first, exp_end; };
uint32_t a32_nlibs(void); const struct a32_libinfo_t *a32_lib(uint32_t i); int a32_lib_by_name(const char *path);
int a32_lib_of(uint32_t addr); uint32_t a32_lib_sym(int lib, const char *name); uint32_t a32_host_sym(const char *name);
const char *a32_export_name(uint32_t k, uint32_t *addr);
#define DL_LIB 0x1000u                                            // handles: 0x1000 + library, system, everything
#define DL_SYS 0x2000u
#define DL_ALL 0x3000u
static const char *const syslibs[] = {"libc.so", "libm.so", "libdl.so", "liblog.so", "libGLESv1_CM.so", "libGLESv2.so",
    "libGLESv3.so", "libEGL.so", "libandroid.so", "libOpenSLES.so", "libz.so", "libjnigraphics.so", "libstdc++.so",
    "libvulkan.so", "libmediandk.so", "libaaudio.so", "libc++_shared.so", NULL};
static _Thread_local char dl_err[160]; static _Thread_local int dl_err_set;
static void h_dlopen(struct a32ctx *c) {
    const char *p = GP(ARG(0));
    if (!p) { RET(DL_ALL); return; }
    int i = a32_lib_by_name(p);
    if (i >= 0) { RET(DL_LIB + (uint32_t)i); return; }
    const char *b = strrchr(p, '/'); b = b ? b + 1 : p;
    for (int k = 0; syslibs[k]; k++) if (!strncmp(b, syslibs[k], strlen(syslibs[k]))) { RET(DL_SYS); return; }
    snprintf(dl_err, sizeof dl_err, "dlopen failed: library \"%s\" not found", p); dl_err_set = 1;
    fprintf(stderr, "a32: dlopen(%s): not among the 32-bit libraries\n", p);
    RET(0);
}
uint32_t a32_sles_data(struct a32ctx *c, const char *name) __attribute__((weak));
// Mono (Unity's older scripting) runs as on a phone, with its JIT: the ARM code it writes as the game runs goes through
// a32interp.c. Its interpreter can be had with A32_MONO_INTERP=1 (the wrapper then sets Mono's exported
// mono_use_interpreter, which mini_init reads; Unity's Mono takes no --interp option), but Unity never uses that mode
// on phones and it stops in interp_runtime_invoke on a method with no class, while the JIT plays (Flappy Bird, Dec 25:
// 1,080 frames in the Linux trial). Unity looks Mono's functions up with dlsym, so mono_jit_init(_version) is wrapped.
static uint32_t mono_parse, mono_init, mono_initv;
static void mono_interp_first(struct a32ctx *c) {
    static int done;
    if (done || !getenv("A32_MONO_INTERP")) return;
    done = 1;
    uint32_t flag = a32_lib_sym(-1, "mono_use_interpreter");
    if (!flag) { fprintf(stderr, "a32: this Mono has no interpreter switch; its JIT's code will be interpreted\n"); return; }
    *(int32_t *)G(flag) = 1;
    fprintf(stderr, "a32: Mono runs the game's C# in its interpreter (its JIT's code could not be recompiled ahead of time)\n");
}
static void h_mono_init(struct a32ctx *c) { uint32_t w[1] = {ARG(0)}; mono_interp_first(c); RET((uint32_t)a32_callx(c, mono_init, w, 1)); }
static void h_mono_initv(struct a32ctx *c) { uint32_t w[2] = {ARG(0), ARG(1)}; mono_interp_first(c); RET((uint32_t)a32_callx(c, mono_initv, w, 2)); }
static uint32_t mono_wrap(const char *n, uint32_t a) {
    static uint32_t ti, tiv;
    if (!a) return a;
    if (!strcmp(n, "mono_jit_init")) { mono_init = a; if (!mono_parse) mono_parse = a32_lib_sym(-1, "mono_jit_parse_options"); if (!ti) ti = a32_thunk(h_mono_init); return ti; }
    if (!strcmp(n, "mono_jit_init_version")) { mono_initv = a; if (!mono_parse) mono_parse = a32_lib_sym(-1, "mono_jit_parse_options"); if (!tiv) tiv = a32_thunk(h_mono_initv); return tiv; }
    return a;
}
static void h_dlsym(struct a32ctx *c) {
    uint32_t h = ARG(0); const char *n = GP(ARG(1));
    uint32_t a = 0;
    if (!n) { RET(0); return; }
    if (h >= DL_LIB && h < DL_LIB + a32_nlibs()) a = a32_lib_sym((int)(h - DL_LIB), n);
    if (!a && h != DL_SYS) a = a32_lib_sym(-1, n);                // RTLD_DEFAULT / RTLD_NEXT and the global handle too
    if (a && !strncmp(n, "mono_jit_init", 13)) a = mono_wrap(n, a);
    if (!a && a32_sles_data) a = a32_sles_data(c, n);           // OpenSL ES's SL_IID_* variables
    if (!a) a = a32_host_sym(n);
    if (!a) {
        static int said;
        snprintf(dl_err, sizeof dl_err, "undefined symbol: %s", n); dl_err_set = 1;
        if (said++ < 200) fprintf(stderr, "a32: dlsym(%s): not found\n", n);
    }
    RET(a);
}
static void h_dlclose(struct a32ctx *c) { RET(0); }
static void h_dlerror(struct a32ctx *c) {
    static _Thread_local uint32_t g;
    if (!dl_err_set) { RET(0); return; }
    if (!g) g = a32_malloc(c, 160);
    strcpy(G(g), dl_err); dl_err_set = 0;
    RET(g);
}
static uint32_t lib_name_g(struct a32ctx *c, int i) {           // library names, copied once into the guest
    static uint32_t names[64];
    if (i < 0 || i >= 64) return 0;
    if (!names[i]) { const char *n = a32_lib((uint32_t)i)->name; names[i] = a32_malloc(c, (uint32_t)strlen(n) + 1); strcpy(G(names[i]), n); }
    return names[i];
}
static void h_dladdr(struct a32ctx *c) {                         // Dl_info: fname, fbase, sname, saddr
    uint32_t a = ARG(0), *o = G(ARG(1));
    int i = a32_lib_of(a);
    if (i < 0) { RET(0); return; }
    const struct a32_libinfo_t *L = a32_lib((uint32_t)i);
    o[0] = lib_name_g(c, i); o[1] = L->lo; o[2] = 0; o[3] = 0;
    uint32_t best = 0, ba; const char *bn = NULL;
    for (uint32_t k = L->exp_first; k < L->exp_end; k++) { uint32_t ea; const char *en = a32_export_name(k, &ea); ea &= ~1u; if (ea <= a && ea >= best) { best = ea; bn = en; ba = ea; } }
    if (bn) { static struct gmap sn = GMAP_INIT; uint32_t h = best; uint32_t g = (uint32_t)(uintptr_t)gm_get(&sn, h);
              if (!g) { g = a32_malloc(c, (uint32_t)strlen(bn) + 1); strcpy(G(g), bn); pthread_mutex_lock(&sn.mu); gm_put_locked(&sn, h, (void *)(uintptr_t)g); pthread_mutex_unlock(&sn.mu); }
              o[2] = g; o[3] = ba; }
    RET(1);
}
static void h_find_exidx(struct a32ctx *c) {                     // __gnu_Unwind_Find_exidx(pc, int *count)
    int i = a32_lib_of(ARG(0));
    if (i < 0) { *(int32_t *)G(ARG(1)) = 0; RET(0); return; }
    const struct a32_libinfo_t *L = a32_lib((uint32_t)i);
    *(int32_t *)G(ARG(1)) = (int32_t)L->exidx_n;
    RET(L->exidx);
}
static void h_dl_iterate_phdr(struct a32ctx *c) {               // dl_phdr_info: addr, name, phdr, phnum (+ counters)
    uint32_t cb = ARG(0), data = ARG(1), info = a32_malloc(c, 32);
    int32_t r = 0;
    for (uint32_t i = 0; i < a32_nlibs() && !r; i++) {
        const struct a32_libinfo_t *L = a32_lib(i);
        uint32_t *o = G(info); memset(o, 0, 32);
        uint8_t *eh = G(L->lo);
        uint32_t phoff; uint16_t phnum; memcpy(&phoff, eh + 28, 4); memcpy(&phnum, eh + 44, 2);
        uint32_t base = L->lo;                                       // the image starts at the library's lowest address
        o[0] = base; o[1] = lib_name_g(c, (int)i); o[2] = base + phoff; ((uint16_t *)o)[6] = phnum;
        uint32_t w[3] = {info, 16, data};
        r = (int32_t)a32_callx(c, cb, w, 3);
    }
    a32_free(c, info);
    RET(r);
}

void a32_sys_hand_bind(void) {
    static const struct { const char *n; a32_handler h; } t[] = {
        {"__errno", h_errno},
        {"pthread_mutex_init", h_mutex_init}, {"pthread_mutex_destroy", h_mutex_destroy}, {"pthread_mutex_lock", h_mutex_lock},
        {"pthread_mutex_trylock", h_mutex_trylock}, {"pthread_mutex_unlock", h_mutex_unlock},
        {"pthread_mutexattr_init", h_mutexattr_init}, {"pthread_mutexattr_destroy", h_mutexattr_destroy},
        {"pthread_mutexattr_settype", h_mutexattr_settype},
        {"pthread_cond_init", h_cond_init}, {"pthread_cond_destroy", h_cond_destroy}, {"pthread_cond_signal", h_cond_signal},
        {"pthread_cond_broadcast", h_cond_broadcast}, {"pthread_cond_wait", h_cond_wait}, {"pthread_cond_timedwait", h_cond_timedwait},
        {"pthread_condattr_init", h_condattr_init}, {"pthread_condattr_destroy", h_condattr_destroy},
        {"pthread_condattr_setclock", h_condattr_setclock},
        {"sem_init", h_sem_init}, {"sem_destroy", h_sem_destroy}, {"sem_post", h_sem_post}, {"sem_wait", h_sem_wait},
        {"sem_trywait", h_sem_trywait}, {"sem_timedwait", h_sem_timedwait}, {"sem_getvalue", h_sem_getvalue},
        {"pthread_create", h_pthread_create}, {"pthread_join", h_pthread_join}, {"pthread_detach", h_pthread_detach},
        {"pthread_self", h_pthread_self}, {"pthread_equal", h_pthread_equal}, {"pthread_exit", h_pthread_exit},
        {"pthread_kill", h_pthread_kill}, {"pthread_setname_np", h_pthread_setname_np},
        {"pthread_getschedparam", h_pthread_getschedparam}, {"pthread_setschedparam", h_pthread_setschedparam},
        {"pthread_sigmask", h_pthread_sigmask}, {"pthread_attr_init", h_pthread_attr_init},
        {"pthread_attr_destroy", h_pthread_attr_destroy}, {"pthread_attr_setdetachstate", h_pthread_attr_setdetachstate},
        {"pthread_attr_getdetachstate", h_pthread_attr_getdetachstate}, {"pthread_attr_setstacksize", h_pthread_attr_setstacksize},
        {"pthread_attr_getstacksize", h_pthread_attr_getstacksize}, {"pthread_attr_getstack", h_pthread_attr_getstack},
        {"pthread_getattr_np", h_pthread_getattr_np}, {"pthread_key_create", h_pthread_key_create},
        {"pthread_key_delete", h_pthread_key_delete}, {"pthread_getspecific", h_pthread_getspecific},
        {"pthread_setspecific", h_pthread_setspecific}, {"pthread_once", h_pthread_once},
        {"gettid", h_gettid}, {"sched_getcpu", h_sched_getcpu}, {"sched_getaffinity", h_sched_getaffinity},
        {"sched_setaffinity", h_sched_setaffinity}, {"sched_get_priority_max", h_sched_prio}, {"sched_get_priority_min", h_sched_prio},
        {"stat", h_stat}, {"lstat", h_lstat}, {"fstat", h_fstat}, {"fstatat", h_fstatat}, {"stat64", h_stat}, {"lstat64", h_lstat},
        {"fstat64", h_fstat}, {"fstatat64", h_fstatat},
        {"opendir", h_opendir}, {"readdir", h_readdir}, {"readdir_r", h_readdir_r}, {"closedir", h_closedir}, {"rewinddir", h_rewinddir},
        {"fopen", h_fopen}, {"fdopen", h_fdopen}, {"tmpfile", h_tmpfile}, {"freopen", h_freopen}, {"fclose", h_fclose},
        {"fread", h_fread}, {"fwrite", h_fwrite}, {"fgets", h_fgets}, {"fputs", h_fputs}, {"puts", h_puts}, {"fgetc", h_fgetc},
        {"getc", h_fgetc}, {"fputc", h_fputc}, {"putc", h_fputc}, {"ungetc", h_ungetc}, {"fflush", h_fflush}, {"fseek", h_fseek},
        {"fseeko", h_fseek}, {"ftell", h_ftell}, {"ftello", h_ftell}, {"rewind", h_rewind}, {"feof", h_feof}, {"ferror", h_ferror},
        {"clearerr", h_clearerr}, {"setvbuf", h_setvbuf}, {"setbuf", h_setbuf}, {"fgetpos", h_fgetpos}, {"fsetpos", h_fsetpos},
        {"fileno", h_fileno}, {"fprintf", h_fprintf}, {"vfprintf", h_vfprintf}, {"vprintf", h_vprintf}, {"perror", h_perror},
        {"popen", h_popen}, {"pclose", h_pclose},
        {"nanosleep", h_nanosleep}, {"clock_getres", h_clock_getres}, {"clock_nanosleep", h_clock_nanosleep}, {"clock", h_clock},
        {"difftime", h_difftime}, {"localtime_r", h_localtime_r}, {"gmtime_r", h_gmtime_r}, {"localtime", h_localtime},
        {"gmtime", h_gmtime}, {"mktime", h_mktime}, {"strftime", h_strftime},
        {"mmap", h_mmap}, {"mmap64", h_mmap}, {"__mmap2", h_mmap2}, {"munmap", h_munmap}, {"mprotect", h_mprotect},
        {"madvise", h_madvise}, {"msync", h_msync}, {"mlock", h_mlock}, {"munlock", h_mlock}, {"mremap", h_mremap},
        {"mincore", h_mincore},
        {"setjmp", h_setjmp}, {"_setjmp", h_setjmp}, {"sigsetjmp", h_setjmp}, {"longjmp", h_longjmp}, {"_longjmp", h_longjmp},
        {"siglongjmp", h_longjmp},
        {"sigaction", h_sigaction}, {"signal", h_signal}, {"bsd_signal", h_signal}, {"sigemptyset", h_sigemptyset},
        {"sigprocmask", h_sigprocmask}, {"sigaltstack", h_sigaltstack}, {"sigsuspend", h_sigsuspend},
        {"getenv", h_getenv}, {"sysconf", h_sysconf}, {"strerror", h_strerror}, {"strerror_r", h_strerror_r}, {"uname", h_uname},
        {"getrlimit", h_getrlimit}, {"getrusage", h_getrusage}, {"__system_property_get", h_property_get},
        {"__system_property_find", h_property_find}, {"prctl", h_prctl}, {"syscall", h_syscall},
        {"__cxa_atexit", h_cxa_atexit}, {"__cxa_finalize", h_cxa_finalize}, {"exit", h_exit}, {"_exit", h_uexit},
        {"getauxval", h_getauxval}, {"getpagesize", h_getpagesize}, {"realpath", h_realpath}, {"basename", h_basename}, {"strtok_r", h_strtok_r},
        {"div", h_div}, {"lldiv", h_lldiv}, {"qsort", h_qsort},
        {"dlopen", h_dlopen}, {"android_dlopen_ext", h_dlopen}, {"dlsym", h_dlsym}, {"dlvsym", h_dlsym}, {"dlclose", h_dlclose},
        {"dlerror", h_dlerror}, {"dladdr", h_dladdr}, {"__gnu_Unwind_Find_exidx", h_find_exidx},
        {"dl_iterate_phdr", h_dl_iterate_phdr},
    };
    for (size_t i = 0; i < sizeof t / sizeof *t; i++) a32_bind(t[i].n, t[i].h);
}
