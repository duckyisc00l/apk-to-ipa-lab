/* kqueue and dispatch, as far as the shim uses them, on Linux */
#include "compat/bench_compat.h"
#include <errno.h>
#include <poll.h>
#include <pthread.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/epoll.h>
#include <sys/eventfd.h>
#include "compat/sys/event.h"
#include "compat/dispatch/dispatch.h"
int bench_main_tid;
void *objc_msgSend(void) { return 0; }
void *objc_msgSend_stret(void) { return 0; }

static struct { int kq, fd; unsigned ev; } want[4096]; static int nw; static pthread_mutex_t mu = PTHREAD_MUTEX_INITIALIZER;
int kqueue(void) { return epoll_create1(EPOLL_CLOEXEC); }
int kevent(int kq, const struct kevent *ch, int nch, struct kevent *ev, int nev, const struct timespec *t) {
  for (int i = 0; i < nch; i++) { pthread_mutex_lock(&mu);
    int k; for (k = 0; k < nw; k++) if (want[k].kq == kq && want[k].fd == (int)ch[i].ident) break;
    if (k == nw) { for (k = 0; k < nw; k++) if (want[k].fd < 0) break; if (k == nw && nw < 4096) nw++; want[k].kq = kq; want[k].fd = (int)ch[i].ident; want[k].ev = 0; }
    unsigned was = want[k].ev, bit = ch[i].filter == EVFILT_READ ? EPOLLIN : EPOLLOUT; want[k].ev = ch[i].flags & EV_ADD ? was | bit : was & ~bit;
    struct epoll_event e = { .events = want[k].ev, .data.fd = (int)ch[i].ident };
    if (want[k].ev != was || want[k].ev) { int r = epoll_ctl(kq, !want[k].ev ? EPOLL_CTL_DEL : was ? EPOLL_CTL_MOD : EPOLL_CTL_ADD, (int)ch[i].ident, &e);
      if (r && errno == ENOENT && want[k].ev) epoll_ctl(kq, EPOLL_CTL_ADD, (int)ch[i].ident, &e); }   // the number was closed and used again
    if (!want[k].ev) want[k].fd = -1;
    pthread_mutex_unlock(&mu); }
  if (!nev) return 0;
  struct epoll_event e[16]; int ms = t ? (int)(t->tv_sec * 1000 + (t->tv_nsec + 999999) / 1000000) : -1;
  int n = epoll_wait(kq, e, nev > 16 ? 16 : nev, ms); if (n <= 0) return n;
  for (int i = 0; i < n; i++) { memset(&ev[i], 0, sizeof ev[i]); ev[i].ident = (uintptr_t)e[i].data.fd; ev[i].filter = e[i].events & (EPOLLIN | EPOLLHUP | EPOLLERR) ? EVFILT_READ : EVFILT_WRITE;
    if (e[i].events & EPOLLHUP) ev[i].flags |= EV_EOF; if (e[i].events & EPOLLERR) ev[i].flags |= EV_ERROR; }
  return n;
}

struct bench_src { int read; int fd; int main; void *ctx; void (*f)(void *); uint64_t at, every; int on, gone; pthread_cond_t cv; pthread_mutex_t mu; };
static uint64_t now_(void) { struct timespec t; clock_gettime(CLOCK_MONOTONIC, &t); return (uint64_t)t.tv_sec * 1000000000ull + (uint64_t)t.tv_nsec; }
void bench_post_main(void (*f)(void *), void *ctx, int wait);   // java.c: runs f on the app's main thread
dispatch_queue_t dispatch_get_main_queue(void) { return (void *)1; }
dispatch_time_t dispatch_time(dispatch_time_t from, int64_t ns) { return (from ? from : now_()) + (uint64_t)ns; }
static void *src_run(void *p) {
  struct bench_src *s = p;
  if (s->read) { for (;;) { struct pollfd q = { s->fd, POLLIN, 0 }; if (poll(&q, 1, -1) > 0 && s->f) bench_post_main(s->f, s->ctx, 1); if (s->gone) return NULL; } }
  pthread_mutex_lock(&s->mu);
  while (!s->gone) {
    if (s->at == DISPATCH_TIME_FOREVER) { pthread_cond_wait(&s->cv, &s->mu); continue; }
    uint64_t n = now_(); if (n < s->at) { struct timespec t = { (time_t)(s->at / 1000000000ull), (long)(s->at % 1000000000ull) }; pthread_cond_timedwait(&s->cv, &s->mu, &t); continue; }
    s->at = s->every && s->every != DISPATCH_TIME_FOREVER ? s->at + s->every : DISPATCH_TIME_FOREVER;
    void (*f)(void *) = s->f; pthread_mutex_unlock(&s->mu); if (f) f(s->ctx); pthread_mutex_lock(&s->mu); }
  pthread_mutex_unlock(&s->mu); return NULL; }
dispatch_source_t dispatch_source_create(void *type, uintptr_t fd, unsigned long m, dispatch_queue_t q) { (void)m;
  struct bench_src *s = calloc(1, sizeof *s); s->read = type == DISPATCH_SOURCE_TYPE_READ; s->fd = (int)fd; s->main = q != NULL; s->at = DISPATCH_TIME_FOREVER;
  pthread_condattr_t a; pthread_condattr_init(&a); pthread_condattr_setclock(&a, CLOCK_MONOTONIC); pthread_cond_init(&s->cv, &a); pthread_mutex_init(&s->mu, NULL); return s; }
void dispatch_set_context(void *s, void *c) { ((struct bench_src *)s)->ctx = c; }
void dispatch_source_set_event_handler_f(dispatch_source_t s, void (*f)(void *)) { s->f = f; }
void dispatch_source_set_timer(dispatch_source_t s, dispatch_time_t at, uint64_t every, uint64_t slack) { (void)slack; pthread_mutex_lock(&s->mu); s->at = at; s->every = every; pthread_cond_signal(&s->cv); pthread_mutex_unlock(&s->mu); }
void dispatch_source_cancel(dispatch_source_t s) { pthread_mutex_lock(&s->mu); s->gone = 1; pthread_cond_signal(&s->cv); pthread_mutex_unlock(&s->mu); }
void dispatch_resume(void *p) { struct bench_src *s = p; if (s->on++) return; pthread_t t; pthread_create(&t, NULL, src_run, s); pthread_detach(t); }

// one thread for all dispatch_after_f calls, a sorted list
struct later { uint64_t at; void *ctx; void (*f)(void *); struct later *next; }; static struct later *lq; static pthread_mutex_t lm = PTHREAD_MUTEX_INITIALIZER; static pthread_cond_t lc; static pthread_once_t lo = PTHREAD_ONCE_INIT;
static void *later_run(void *p) { (void)p; pthread_mutex_lock(&lm);
  for (;;) { if (!lq) { pthread_cond_wait(&lc, &lm); continue; } uint64_t n = now_();
    if (lq->at > n) { struct timespec t = { (time_t)(lq->at / 1000000000ull), (long)(lq->at % 1000000000ull) }; pthread_cond_timedwait(&lc, &lm, &t); continue; }
    struct later *l = lq; lq = l->next; pthread_mutex_unlock(&lm); l->f(l->ctx); free(l); pthread_mutex_lock(&lm); } return NULL; }
static void later_start(void) { pthread_condattr_t a; pthread_condattr_init(&a); pthread_condattr_setclock(&a, CLOCK_MONOTONIC); pthread_cond_init(&lc, &a); pthread_t t; pthread_create(&t, NULL, later_run, NULL); pthread_detach(t); }
void dispatch_after_f(dispatch_time_t at, dispatch_queue_t q, void *ctx, void (*f)(void *)) { (void)q; pthread_once(&lo, later_start);
  struct later *l = calloc(1, sizeof *l); l->at = at; l->ctx = ctx; l->f = f; pthread_mutex_lock(&lm); struct later **p = &lq; while (*p && (*p)->at <= at) p = &(*p)->next; l->next = *p; *p = l; pthread_cond_signal(&lc); pthread_mutex_unlock(&lm); }
