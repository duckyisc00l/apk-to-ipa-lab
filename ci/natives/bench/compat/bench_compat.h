/* put in front of every shim file when it is compiled for the bench (gcc -include) */
#pragma once
#define _GNU_SOURCE 1
#include <pthread.h>
#include <unistd.h>
#include <sched.h>
#include <stdint.h>
#include <string.h>
#include <time.h>
extern int bench_main_tid;
void *pthread_get_stackaddr_np(pthread_t t); size_t pthread_get_stacksize_np(pthread_t t);
int pthread_threadid_np(pthread_t t, uint64_t *id);
int pthread_cond_timedwait_relative_np(pthread_cond_t *c, pthread_mutex_t *m, const struct timespec *r);
static inline int pthread_main_np(void) { return gettid() == bench_main_tid; }
static inline int bench_setname(const char *n) { char b[16]; int i = 0; for (; n && n[i] && i < 15; i++) b[i] = n[i]; b[i] = 0; return pthread_setname_np(pthread_self(), b); }
#ifdef BENCH_APPLE_SETNAME   /* Apple's version names the calling thread: one argument */
#define pthread_setname_np bench_setname
#endif
