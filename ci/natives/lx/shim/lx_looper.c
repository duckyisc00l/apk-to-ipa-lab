// lx shim: ALooper (Android's per-thread event loop, used by Flutter, Unity and NativeActivity) on kqueue, and the
// Linux-only file descriptors loops wait on: timerfd and eventfd (a pipe that a timer or a write makes readable).
#include "lx_shim.h"
#include <dispatch/dispatch.h>
#include <errno.h>
#include <fcntl.h>
#include <pthread.h>
#include <stdlib.h>
#include <string.h>
#include <sys/event.h>
#include <time.h>
#include <unistd.h>

#ifndef F_SETNOSIGPIPE
#define F_SETNOSIGPIPE 73
#endif
static int lx_pipe(int fds[2], int flags) {   // flags: Linux O_NONBLOCK 0x800, O_CLOEXEC 0x80000
  if (pipe(fds)) return -1;
  for (int i = 0; i < 2; i++) {
    if (flags & 0x800 || i == 1) fcntl(fds[i], F_SETFL, fcntl(fds[i], F_GETFL) | O_NONBLOCK);   // the writer never blocks
    if (flags & 0x80000) fcntl(fds[i], F_SETFD, FD_CLOEXEC);
  }
  fcntl(fds[1], F_SETNOSIGPIPE, 1);
  return 0;
}

// ---------- eventfd: a counter that is readable while non-zero ----------
struct efd { int w; };
static struct efd *efds; static int nefds; static pthread_mutex_t fd_mu = PTHREAD_MUTEX_INITIALIZER;
static void efd_set(int r, int w) {
  pthread_mutex_lock(&fd_mu);
  if (r >= nefds) { int n = r + 64; efds = realloc(efds, n * sizeof *efds); memset(efds + nefds, 0, (n - nefds) * sizeof *efds); nefds = n; }
  efds[r].w = w + 1;
  pthread_mutex_unlock(&fd_mu);
}
static int efd_w(int r) { return r >= 0 && r < nefds ? efds[r].w - 1 : -1; }
int lx_efd_w(int r) { return efd_w(r); }   // lx_libc: a plain write() to an eventfd goes to its pipe's writing end
LXS(int, eventfd, unsigned init, int flags) {
  int p[2]; if (lx_pipe(p, flags)) return -1;
  efd_set(p[0], p[1]);
  if (init) { uint64_t v = init; (void)!write(p[1], &v, 8); }
  return p[0];
}
LXS(int, eventfd_write, int fd, uint64_t v) { int w = efd_w(fd); if (w < 0) { errno = EBADF; return -1; } return write(w, &v, 8) == 8 ? 0 : -1; }
LXS(int, eventfd_read, int fd, uint64_t *v) {
  uint64_t t = 0, x; ssize_t r;
  int fl = fcntl(fd, F_GETFL); fcntl(fd, F_SETFL, fl | O_NONBLOCK);
  if ((r = read(fd, &x, 8)) == 8) { t += x; while (read(fd, &x, 8) == 8) t += x; }   // a counter: all writes so far
  fcntl(fd, F_SETFL, fl);
  if (!t) { if (!(fl & O_NONBLOCK)) { if (read(fd, &x, 8) != 8) return -1; t = x; } else { errno = EAGAIN; return -1; } }
  *v = t; return 0;
}

// ---------- timerfd: a dispatch timer writes one tick into a pipe each time it fires ----------
struct tfd { dispatch_source_t src; int w; struct timespec value, interval; };
static struct tfd **tfds; static int ntfds;
static void tick(void *p) { struct tfd *t = p; uint64_t one = 1; (void)!write(t->w, &one, 8); }
LXS(int, timerfd_create, int clock, int flags) {
  (void)clock; int p[2]; if (lx_pipe(p, flags)) return -1;
  struct tfd *t = calloc(1, sizeof *t); t->w = p[1];
  t->src = dispatch_source_create(DISPATCH_SOURCE_TYPE_TIMER, 0, 0, dispatch_get_global_queue(QOS_CLASS_USER_INTERACTIVE, 0));
  dispatch_set_context(t->src, t); dispatch_source_set_event_handler_f(t->src, tick);
  dispatch_source_set_timer(t->src, DISPATCH_TIME_FOREVER, DISPATCH_TIME_FOREVER, 0);
  dispatch_resume(t->src);
  pthread_mutex_lock(&fd_mu);
  if (p[0] >= ntfds) { int n = p[0] + 64; tfds = realloc(tfds, n * sizeof *tfds); memset(tfds + ntfds, 0, (n - ntfds) * sizeof *tfds); ntfds = n; }
  tfds[p[0]] = t;
  pthread_mutex_unlock(&fd_mu);
  return p[0];
}
struct lx_its { struct timespec interval, value; };
int lxs_clock_gettime(int c, struct timespec *t);
LXS(int, timerfd_settime, int fd, int flags, const struct lx_its *n, struct lx_its *old) {
  struct tfd *t = fd >= 0 && fd < ntfds ? tfds[fd] : NULL;
  if (!t) { errno = EINVAL; return -1; }
  if (old) { old->interval = t->interval; old->value = t->value; }
  t->interval = n->interval; t->value = n->value;
  int64_t v = (int64_t)n->value.tv_sec * 1000000000 + n->value.tv_nsec, iv = (int64_t)n->interval.tv_sec * 1000000000 + n->interval.tv_nsec;
  int fl = fcntl(fd, F_GETFL); char junk[64]; fcntl(fd, F_SETFL, fl | O_NONBLOCK);   // re-arming clears old ticks
  while (read(fd, junk, sizeof junk) > 0) {}
  fcntl(fd, F_SETFL, fl);
  if (!v) { dispatch_source_set_timer(t->src, DISPATCH_TIME_FOREVER, DISPATCH_TIME_FOREVER, 0); return 0; }
  if (flags & 1) {   // TFD_TIMER_ABSTIME: the value is a time on the timer's clock
    struct timespec now; lxs_clock_gettime(1, &now);
    v -= (int64_t)now.tv_sec * 1000000000 + now.tv_nsec; if (v < 0) v = 0;
  }
  dispatch_source_set_timer(t->src, dispatch_time(DISPATCH_TIME_NOW, v), iv ? (uint64_t)iv : DISPATCH_TIME_FOREVER, 0);
  return 0;
}
LXS(int, timerfd_gettime, int fd, struct lx_its *cur) {
  struct tfd *t = fd >= 0 && fd < ntfds ? tfds[fd] : NULL;
  if (!t) { errno = EINVAL; return -1; }
  cur->interval = t->interval; cur->value = t->value; return 0;
}

// ---------- ALooper ----------
typedef int (*lx_cb)(int fd, int events, void *data);   // translated code: a plain call, same on both systems
struct reg { int fd, ident, events; lx_cb cb; void *data; };
struct looper { int kq, wr, ww, refs; pthread_mutex_t mu; struct reg *r; int n, cap; };
static pthread_key_t lkey; static pthread_once_t lonce = PTHREAD_ONCE_INIT;
static void lkey_make(void) { pthread_key_create(&lkey, NULL); }
LXS(struct looper *, ALooper_prepare, int opts);
// on Android the main thread always has one (its Java Looper's): Unity 2022 and GameActivity look it up and stop
// without it ("Couldn't retrieve native ALooper for UI thread", then a crash in ALooper_release, Dec 22)
LXS(struct looper *, ALooper_forThread, void) {
  pthread_once(&lonce, lkey_make); struct looper *l = pthread_getspecific(lkey);
  return l || !pthread_main_np() ? l : lxs_ALooper_prepare(0);
}
// On Android the main thread's Java Looper also serves its ALooper's fds (Flutter's platform tasks, Unity, NativeActivity).
// Here the main thread runs iOS's run loop, so the main thread's ALooper is drained from the main queue whenever its
// kqueue has something ready (a timer, a wake, an added fd).
static int lxs_ALooper_pollOnce_(int ms, int *ofd, int *oev, void **odata);
static void main_drain(void *ctx) {
  (void)ctx;
  for (int i = 0; i < 256; i++) { int r = lxs_ALooper_pollOnce_(0, NULL, NULL, NULL); if (r == -3 || r == -4) break; }
}
static void main_pump(struct looper *l) {
  dispatch_source_t s = dispatch_source_create(DISPATCH_SOURCE_TYPE_READ, (uintptr_t)l->kq, 0, dispatch_get_main_queue());
  if (!s) { lx_log(5, "lx", "ALooper: the main thread's loop could not be tied to the iOS main queue"); return; }
  dispatch_source_set_event_handler_f(s, main_drain);
  dispatch_resume(s);
  lx_log(4, "lx", "ALooper: main thread loop runs on the iOS main queue");
}
LXS(struct looper *, ALooper_prepare, int opts) {
  (void)opts; pthread_once(&lonce, lkey_make); struct looper *l = pthread_getspecific(lkey);
  if (l) return l;
  l = calloc(1, sizeof *l); l->kq = kqueue(); l->refs = 1; pthread_mutex_init(&l->mu, NULL);
  int p[2]; lx_pipe(p, 0x800 | 0x80000); l->wr = p[0]; l->ww = p[1];
  struct kevent k; EV_SET(&k, l->wr, EVFILT_READ, EV_ADD, 0, 0, NULL); kevent(l->kq, &k, 1, NULL, 0, NULL);
  pthread_setspecific(lkey, l);
  if (pthread_main_np()) main_pump(l);
  return l;
}
LXS(void, ALooper_acquire, struct looper *l) { if (!l) return; pthread_mutex_lock(&l->mu); l->refs++; pthread_mutex_unlock(&l->mu); }
LXS(void, ALooper_release, struct looper *l) { if (!l) return; pthread_mutex_lock(&l->mu); l->refs--; pthread_mutex_unlock(&l->mu); }   // kept: callbacks may still name it
LXS(void, ALooper_wake, struct looper *l) { if (!l) return; char c = 1; (void)!write(l->ww, &c, 1); }
static void filters(struct looper *l, int fd, int events, int add) {
  struct kevent k[2];
  EV_SET(&k[0], fd, EVFILT_READ, add && (events & 1) ? EV_ADD : EV_DELETE, 0, 0, NULL);
  EV_SET(&k[1], fd, EVFILT_WRITE, add && (events & 2) ? EV_ADD : EV_DELETE, 0, 0, NULL);
  for (int i = 0; i < 2; i++) kevent(l->kq, &k[i], 1, NULL, 0, NULL);
}
LXS(int, ALooper_addFd, struct looper *l, int fd, int ident, int events, lx_cb cb, void *data) {
  if (!l || fd < 0) return -1;
  pthread_mutex_lock(&l->mu);
  int i; for (i = 0; i < l->n; i++) if (l->r[i].fd == fd) break;
  if (i == l->n) { if (l->n == l->cap) { l->cap = l->cap ? l->cap * 2 : 16; l->r = realloc(l->r, l->cap * sizeof *l->r); } l->n++; }
  l->r[i] = (struct reg){ fd, cb ? -2 : ident, events, cb, data };
  pthread_mutex_unlock(&l->mu);
  filters(l, fd, events, 1);
  return 1;
}
LXS(int, ALooper_removeFd, struct looper *l, int fd) {
  pthread_mutex_lock(&l->mu);
  int i; for (i = 0; i < l->n; i++) if (l->r[i].fd == fd) break;
  int found = i < l->n;
  if (found) l->r[i] = l->r[--l->n];
  pthread_mutex_unlock(&l->mu);
  if (found) filters(l, fd, 0, 0);
  return found;
}
LXS(int, ALooper_pollOnce, int ms, int *ofd, int *oev, void **odata) { return lxs_ALooper_pollOnce_(ms, ofd, oev, odata); }
static int lxs_ALooper_pollOnce_(int ms, int *ofd, int *oev, void **odata) {
  struct looper *l = lxs_ALooper_forThread();
  if (!l) return -4;   // ALOOPER_POLL_ERROR
  struct kevent ev[16]; struct timespec ts = { ms / 1000, (long)(ms % 1000) * 1000000 };
  int n = kevent(l->kq, NULL, 0, ev, 16, ms < 0 ? NULL : &ts);
  if (n < 0) return errno == EINTR ? -1 : -4;
  if (n == 0) return -3;   // TIMEOUT
  int result = -1, called = 0;   // WAKE
  for (int i = 0; i < n; i++) {
    int fd = (int)ev[i].ident;
    if (fd == l->wr) { char b[64]; while (read(l->wr, b, sizeof b) > 0) {} continue; }
    int e = ev[i].filter == EVFILT_READ ? 1 : 2;
    if (ev[i].flags & EV_EOF) e |= 8;
    if (ev[i].flags & EV_ERROR) e |= 4;
    pthread_mutex_lock(&l->mu);
    struct reg r = { -1, 0, 0, NULL, NULL };
    for (int j = 0; j < l->n; j++) if (l->r[j].fd == fd) { r = l->r[j]; break; }
    pthread_mutex_unlock(&l->mu);
    if (r.fd < 0) continue;
    if (r.cb) { called = 1; if (!r.cb(fd, e, r.data)) lxs_ALooper_removeFd(l, fd); }
    else if (result == -1) { result = r.ident; if (ofd) *ofd = fd; if (oev) *oev = e; if (odata) *odata = r.data; }
  }
  if (result >= 0) return result;
  return called ? -2 : -1;   // CALLBACK, WAKE
}
LXS(int, ALooper_pollAll, int ms, int *ofd, int *oev, void **odata) {
  for (;;) { int r = lxs_ALooper_pollOnce(ms, ofd, oev, odata); if (r != -2) return r; }
}

// AChoreographer (Android's frame clock, Unreal 4.26+, Swappy, Flutter): a frame callback runs on the thread's ALooper
// about one display frame after it is posted, with the frame time in CLOCK_MONOTONIC nanoseconds
struct choreo { struct looper *l; };
struct fcb { struct looper *l; int r, w; void (*cb)(long, void *); void (*cb64)(int64_t, void *); void *data; };
static int choreo_fire(int fd, int events, void *data) {
  (void)events; struct fcb *f = data; char c; (void)!read(fd, &c, 1);
  struct timespec t; clock_gettime(CLOCK_MONOTONIC, &t); int64_t ns = (int64_t)t.tv_sec * 1000000000 + t.tv_nsec;
  lxs_ALooper_removeFd(f->l, f->r); close(f->r); close(f->w);   // removed here, before the fd number can be reused
  if (f->cb64) f->cb64(ns, f->data); else if (f->cb) f->cb((long)ns, f->data);
  free(f); return 1;
}
static void choreo_wake(void *p) { struct fcb *f = p; char c = 1; (void)!write(f->w, &c, 1); }
LXS(struct choreo *, AChoreographer_getInstance, void) {
  struct looper *l = lxs_ALooper_forThread(); if (!l) return NULL;
  static __thread struct choreo *me; if (!me) { me = calloc(1, sizeof *me); me->l = l; }
  return me;
}
static void choreo_post(struct choreo *c, void (*cb)(long, void *), void (*cb64)(int64_t, void *), void *data, long ms) {
  if (!c) return;
  struct fcb *f = calloc(1, sizeof *f); int p[2]; if (lx_pipe(p, 0x800 | 0x80000)) { free(f); return; }
  f->l = c->l; f->r = p[0]; f->w = p[1]; f->cb = cb; f->cb64 = cb64; f->data = data;
  lxs_ALooper_addFd(c->l, f->r, -2, 1, choreo_fire, f);
  int64_t ns = (ms > 0 ? ms : 0) * 1000000 + 16666667;
  dispatch_after_f(dispatch_time(DISPATCH_TIME_NOW, ns), dispatch_get_global_queue(QOS_CLASS_USER_INTERACTIVE, 0), f, choreo_wake);
}
LXS(void, AChoreographer_postFrameCallback, struct choreo *c, void (*cb)(long, void *), void *data) { choreo_post(c, cb, NULL, data, 0); }
LXS(void, AChoreographer_postFrameCallbackDelayed, struct choreo *c, void (*cb)(long, void *), void *data, long ms) { choreo_post(c, cb, NULL, data, ms); }
LXS(void, AChoreographer_postFrameCallback64, struct choreo *c, void (*cb)(int64_t, void *), void *data) { choreo_post(c, NULL, cb, data, 0); }
LXS(void, AChoreographer_postFrameCallbackDelayed64, struct choreo *c, void (*cb)(int64_t, void *), void *data, uint32_t ms) { choreo_post(c, NULL, cb, data, ms); }
LXS(void, AChoreographer_registerRefreshRateCallback, struct choreo *c, void *cb, void *data) { (void)c; (void)cb; (void)data; }
LXS(void, AChoreographer_unregisterRefreshRateCallback, struct choreo *c, void *cb, void *data) { (void)c; (void)cb; (void)data; }
