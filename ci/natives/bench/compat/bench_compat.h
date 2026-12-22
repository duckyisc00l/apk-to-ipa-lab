/* put in front of every shim file when it is compiled for the bench (gcc -include) */
#pragma once
#define _GNU_SOURCE 1
#include <pthread.h>
#include <unistd.h>
#include <sched.h>
extern int bench_main_tid;
static inline int pthread_main_np(void) { return gettid() == bench_main_tid; }
static inline int bench_setname(const char *n) { char b[16]; int i = 0; for (; n && n[i] && i < 15; i++) b[i] = n[i]; b[i] = 0; return pthread_setname_np(pthread_self(), b); }
#ifdef BENCH_APPLE_SETNAME   /* Apple's version names the calling thread: one argument */
#define pthread_setname_np bench_setname
#endif
