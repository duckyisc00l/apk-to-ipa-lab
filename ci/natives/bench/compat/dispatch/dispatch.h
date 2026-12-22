/* the little of Apple's dispatch library the shim uses, on threads (compat.c) */
#pragma once
#include <stdint.h>
#include <stddef.h>
typedef struct bench_src *dispatch_source_t; typedef void *dispatch_queue_t; typedef uint64_t dispatch_time_t;
#define DISPATCH_SOURCE_TYPE_TIMER ((void *)1)
#define DISPATCH_SOURCE_TYPE_READ ((void *)2)
#define DISPATCH_TIME_NOW 0ull
#define DISPATCH_TIME_FOREVER (~0ull)
#define QOS_CLASS_USER_INTERACTIVE 0
dispatch_queue_t dispatch_get_main_queue(void);
static inline dispatch_queue_t dispatch_get_global_queue(long a, unsigned long b) { (void)a; (void)b; return (void *)0; }
dispatch_source_t dispatch_source_create(void *type, uintptr_t fd, unsigned long m, dispatch_queue_t q);
void dispatch_set_context(void *s, void *c);
void dispatch_source_set_event_handler_f(dispatch_source_t s, void (*f)(void *));
void dispatch_source_set_timer(dispatch_source_t s, dispatch_time_t at, uint64_t every, uint64_t slack);
void dispatch_source_cancel(dispatch_source_t s);
void dispatch_resume(void *s);
dispatch_time_t dispatch_time(dispatch_time_t from, int64_t ns);
void dispatch_after_f(dispatch_time_t at, dispatch_queue_t q, void *ctx, void (*f)(void *));
