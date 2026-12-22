/* the little of Apple's kqueue the shim uses, on Linux's epoll (compat.c) */
#pragma once
#include <stdint.h>
#include <time.h>
struct kevent { uintptr_t ident; int16_t filter; uint16_t flags; uint32_t fflags; intptr_t data; void *udata; };
#define EVFILT_READ (-1)
#define EVFILT_WRITE (-2)
#define EV_ADD 1
#define EV_DELETE 2
#define EV_EOF 0x8000
#define EV_ERROR 0x4000
#define EV_SET(k, i, f, fl, ff, d, u) do { (k)->ident = (uintptr_t)(i); (k)->filter = (f); (k)->flags = (fl); (k)->fflags = (ff); (k)->data = (d); (k)->udata = (u); } while (0)
int kqueue(void);
int kevent(int kq, const struct kevent *ch, int nch, struct kevent *ev, int nev, const struct timespec *t);
