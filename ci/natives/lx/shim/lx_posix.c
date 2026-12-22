// lx shim, POSIX parts whose numbers or structures differ between Android (Linux, bionic) and iOS: sockets and name
// lookup, poll, epoll (on kqueue), signals, unnamed semaphores, uname, statvfs/statfs, locales, long double, process
// calls iOS doesn't allow, and small file calls. iOS's errno keeps iOS numbers; __errno converts (lx_libc.c).
#include "lx_shim.h"
#include <errno.h>
#include <fcntl.h>
#include <locale.h>
#include <netdb.h>
#include <netinet/in.h>
#include <netinet/tcp.h>
#include <arpa/inet.h>
#include <poll.h>
#include <pthread.h>
#include <signal.h>
#include <stdlib.h>
#include <string.h>
#include <sys/event.h>
#include <math.h>
#include <sys/mman.h>
#include <sys/mount.h>
#include <sys/resource.h>
#include <sys/socket.h>
#include <sys/stat.h>
#include <sys/statvfs.h>
#include <sys/time.h>
#include <sys/uio.h>
#include <sys/un.h>
#include <sys/utsname.h>
#include <unistd.h>
#include <wchar.h>
#include <xlocale.h>

// ---------- socket addresses: Linux {u16 family, ...}; iOS {u8 len, u8 family, ...}; AF_INET6 is 10 on Linux, 30 on iOS
static int af_in(int f) { return f == 10 ? AF_INET6 : f; }
static int af_out(int f) { return f == AF_INET6 ? 10 : f; }
static int sa_in(const void *l, socklen_t ln, struct sockaddr_storage *d, socklen_t *dn) {   // Linux -> iOS
  if (!l) { *dn = 0; return 0; }
  if (ln < 2 || ln > sizeof *d) { errno = EINVAL; return -1; }
  memset(d, 0, sizeof *d);
  int fam = af_in(*(const uint16_t *)l);
  if (fam == AF_UNIX) {
    struct sockaddr_un *u = (struct sockaddr_un *)d; const char *path = (const char *)l + 2; size_t n = ln - 2;
    if (n && path[0] == 0) { errno = EAFNOSUPPORT; return -1; }   // Linux abstract socket names: none on iOS
    if (n > sizeof u->sun_path - 1) n = sizeof u->sun_path - 1;
    memcpy(u->sun_path, path, n); u->sun_family = AF_UNIX; u->sun_len = (uint8_t)(2 + strnlen(u->sun_path, n)); *dn = u->sun_len; return 0;
  }
  memcpy((char *)d + 2, (const char *)l + 2, ln - 2);
  d->ss_family = (sa_family_t)fam; d->ss_len = (uint8_t)ln; *dn = ln; return 0;
}
static void sa_out(const struct sockaddr *d, socklen_t dn, void *l, uint32_t *ln) {   // iOS -> Linux
  if (!l || !ln) return;
  unsigned char b[sizeof(struct sockaddr_storage) + 8] = {0};
  size_t n = dn;
  if (d->sa_family == AF_UNIX) n = 2 + strnlen(((const struct sockaddr_un *)d)->sun_path, sizeof ((struct sockaddr_un *)0)->sun_path) + 1;
  if (n > sizeof b) n = sizeof b;
  if (n > 2) memcpy(b + 2, (const char *)d + 2, n - 2);
  *(uint16_t *)b = (uint16_t)af_out(d->sa_family);
  memcpy(l, b, n < *ln ? n : *ln); *ln = (uint32_t)n;
}
static int msg_in(int f) {
  int d = f & (MSG_OOB | MSG_PEEK | MSG_DONTROUTE);
  if (f & 0x40) d |= MSG_DONTWAIT; if (f & 0x80) d |= MSG_EOR; if (f & 0x100) d |= MSG_WAITALL; if (f & 0x20) d |= MSG_TRUNC;
  return d;   // MSG_NOSIGNAL (0x4000): sockets are made with SO_NOSIGPIPE
}
static int msg_out(int d) {
  int f = d & (MSG_OOB | MSG_PEEK | MSG_DONTROUTE);
  if (d & MSG_TRUNC) f |= 0x20; if (d & MSG_CTRUNC) f |= 0x8; if (d & MSG_EOR) f |= 0x80;
  return f;
}
static void nosigpipe(int fd) { int one = 1; setsockopt(fd, SOL_SOCKET, SO_NOSIGPIPE, &one, sizeof one); }
static int type_in(int fd_type, int *nb, int *cx) { *nb = fd_type & 0x800; *cx = fd_type & 0x80000; return fd_type & ~(0x800 | 0x80000); }
static void type_apply(int fd, int nb, int cx) {
  if (nb) fcntl(fd, F_SETFL, fcntl(fd, F_GETFL) | O_NONBLOCK);
  if (cx) fcntl(fd, F_SETFD, FD_CLOEXEC);
}
LXS(int, socket, int dom, int type, int proto) {
  int nb, cx; int fd = socket(af_in(dom), type_in(type, &nb, &cx), proto);
  if (fd >= 0) { type_apply(fd, nb, cx); nosigpipe(fd); }
  return fd;
}
LXS(int, socketpair, int dom, int type, int proto, int sv[2]) {
  int nb, cx; int r = socketpair(af_in(dom), type_in(type, &nb, &cx), proto, sv);
  if (!r) for (int i = 0; i < 2; i++) { type_apply(sv[i], nb, cx); nosigpipe(sv[i]); }
  return r;
}
LXS(int, bind, int fd, const void *a, uint32_t n) { struct sockaddr_storage s; socklen_t sn; if (sa_in(a, n, &s, &sn)) return -1; return bind(fd, (struct sockaddr *)&s, sn); }
LXS(int, connect, int fd, const void *a, uint32_t n) { struct sockaddr_storage s; socklen_t sn; if (sa_in(a, n, &s, &sn)) return -1; return connect(fd, (struct sockaddr *)&s, sn); }
LXS(int, accept4, int fd, void *a, uint32_t *n, int flags) {
  struct sockaddr_storage s; socklen_t sn = sizeof s; int r = accept(fd, (struct sockaddr *)&s, &sn);
  if (r >= 0) { sa_out((struct sockaddr *)&s, sn, a, n); type_apply(r, flags & 0x800, flags & 0x80000); nosigpipe(r); }
  return r;
}
LXS(int, accept, int fd, void *a, uint32_t *n) { return lxs_accept4(fd, a, n, 0); }
LXS(int, getsockname, int fd, void *a, uint32_t *n) { struct sockaddr_storage s; socklen_t sn = sizeof s; int r = getsockname(fd, (struct sockaddr *)&s, &sn); if (!r) sa_out((struct sockaddr *)&s, sn, a, n); return r; }
LXS(int, getpeername, int fd, void *a, uint32_t *n) { struct sockaddr_storage s; socklen_t sn = sizeof s; int r = getpeername(fd, (struct sockaddr *)&s, &sn); if (!r) sa_out((struct sockaddr *)&s, sn, a, n); return r; }
LXS(ssize_t, send, int fd, const void *b, size_t n, int f) { return send(fd, b, n, msg_in(f)); }
LXS(ssize_t, recv, int fd, void *b, size_t n, int f) { return recv(fd, b, n, msg_in(f)); }
LXS(ssize_t, sendto, int fd, const void *b, size_t n, int f, const void *a, uint32_t an) {
  struct sockaddr_storage s; socklen_t sn; if (sa_in(a, an, &s, &sn)) return -1;
  return sendto(fd, b, n, msg_in(f), a ? (struct sockaddr *)&s : NULL, sn);
}
LXS(ssize_t, recvfrom, int fd, void *b, size_t n, int f, void *a, uint32_t *an) {
  struct sockaddr_storage s; socklen_t sn = sizeof s; ssize_t r = recvfrom(fd, b, n, msg_in(f), (struct sockaddr *)&s, &sn);
  if (r >= 0 && a && an) { if (sn) sa_out((struct sockaddr *)&s, sn, a, an); else *an = 0; }
  return r;
}
struct lx_msghdr { void *name; uint32_t namelen; struct iovec *iov; size_t iovlen; void *control; size_t controllen; int flags; };
LXS(ssize_t, sendmsg, int fd, const struct lx_msghdr *m, int f) {
  struct sockaddr_storage s; socklen_t sn; if (sa_in(m->name, m->namelen, &s, &sn)) return -1;
  struct msghdr d = { m->name ? &s : NULL, sn, m->iov, (int)m->iovlen, NULL, 0, 0 };   // ancillary data (fd passing) not carried
  return sendmsg(fd, &d, msg_in(f));
}
LXS(ssize_t, recvmsg, int fd, struct lx_msghdr *m, int f) {
  struct sockaddr_storage s; struct msghdr d = { m->name ? &s : NULL, sizeof s, m->iov, (int)m->iovlen, NULL, 0, 0 };
  ssize_t r = recvmsg(fd, &d, msg_in(f));
  if (r >= 0) { if (m->name) sa_out((struct sockaddr *)&s, d.msg_namelen, m->name, &m->namelen); m->controllen = 0; m->flags = msg_out(d.msg_flags); }
  return r;
}
// socket options: (Linux level, name) -> (iOS level, name)
static int opt_in(int *lv, int *nm) {
  static const int so[][2] = { {2, SO_REUSEADDR}, {3, SO_TYPE}, {4, SO_ERROR}, {5, SO_DONTROUTE}, {6, SO_BROADCAST}, {7, SO_SNDBUF},
    {8, SO_RCVBUF}, {9, SO_KEEPALIVE}, {10, SO_OOBINLINE}, {13, SO_LINGER}, {15, SO_REUSEPORT}, {18, SO_RCVLOWAT}, {19, SO_SNDLOWAT},
    {20, SO_RCVTIMEO}, {21, SO_SNDTIMEO}, {30, SO_ACCEPTCONN} };
  static const int ip[][2] = { {1, IP_TOS}, {2, IP_TTL}, {3, IP_HDRINCL}, {4, IP_OPTIONS}, {32, IP_MULTICAST_IF}, {33, IP_MULTICAST_TTL},
    {34, IP_MULTICAST_LOOP}, {35, IP_ADD_MEMBERSHIP}, {36, IP_DROP_MEMBERSHIP} };
  static const int ip6[][2] = { {16, IPV6_UNICAST_HOPS}, {17, IPV6_MULTICAST_IF}, {18, IPV6_MULTICAST_HOPS}, {19, IPV6_MULTICAST_LOOP},
    {20, IPV6_JOIN_GROUP}, {21, IPV6_LEAVE_GROUP}, {26, IPV6_V6ONLY}, {67, IPV6_TCLASS} };
  static const int tcp[][2] = { {1, TCP_NODELAY}, {2, TCP_MAXSEG}, {4, TCP_KEEPALIVE}, {5, TCP_KEEPINTVL}, {6, TCP_KEEPCNT} };
  const int (*t)[2] = NULL; size_t n = 0;
  if (*lv == 1) { *lv = SOL_SOCKET; t = so; n = sizeof so / sizeof *so; }
  else if (*lv == IPPROTO_IP) { t = ip; n = sizeof ip / sizeof *ip; }
  else if (*lv == IPPROTO_IPV6) { t = ip6; n = sizeof ip6 / sizeof *ip6; }
  else if (*lv == IPPROTO_TCP) { t = tcp; n = sizeof tcp / sizeof *tcp; }
  else return 0;
  for (size_t i = 0; i < n; i++) if (t[i][0] == *nm) { *nm = t[i][1]; return 0; }
  return -1;
}
LXS(int, setsockopt, int fd, int lv, int nm, const void *v, uint32_t n) {
  if (lv == 1 && (nm == 25 || nm == 16 || nm == 1)) return 0;   // SO_BINDTODEVICE, SO_PASSCRED, SO_DEBUG: nothing to do
  if (opt_in(&lv, &nm)) { errno = ENOPROTOOPT; return -1; }
  return setsockopt(fd, lv, nm, v, n);
}
LXS(int, getsockopt, int fd, int lv, int nm, void *v, uint32_t *n) {
  int L = lv, N = nm;
  if (opt_in(&lv, &nm)) { errno = ENOPROTOOPT; return -1; }
  socklen_t sn = *n; int r = getsockopt(fd, lv, nm, v, &sn); *n = sn;
  if (!r && L == 1 && N == 4 && sn >= 4) *(int *)v = lx_errno_from_darwin(*(int *)v);   // SO_ERROR
  if (!r && L == 1 && N == 3 && sn >= 4) {}   // SO_TYPE: same numbers
  return r;
}
LXS(const char *, inet_ntop, int af, const void *s, char *d, uint32_t n) { return inet_ntop(af_in(af), s, d, n); }
LXS(int, inet_pton, int af, const char *s, void *d) { return inet_pton(af_in(af), s, d); }

// ---------- getaddrinfo: Linux struct addrinfo has ai_addr before ai_canonname; iOS the other way round ----------
struct lx_addrinfo { int flags, family, socktype, protocol; uint32_t addrlen; void *addr; char *canonname; struct lx_addrinfo *next; };
LXS(int, getaddrinfo, const char *node, const char *serv, const struct lx_addrinfo *h, struct lx_addrinfo **res) {
  struct addrinfo hd, *r = NULL;
  if (h) {
    memset(&hd, 0, sizeof hd); hd.ai_flags = (h->flags & ~0x8) | ((h->flags & 0x8) ? AI_NUMERICSERV : 0);
    hd.ai_family = af_in(h->family); hd.ai_socktype = h->socktype; hd.ai_protocol = h->protocol;
  }
  int e = getaddrinfo(node, serv, h ? &hd : NULL, &r);
  if (e) return e;
  struct lx_addrinfo *head = NULL, **tail = &head;
  for (struct addrinfo *p = r; p; p = p->ai_next) {
    struct lx_addrinfo *a = calloc(1, sizeof *a + sizeof(struct sockaddr_storage));
    a->flags = p->ai_flags; a->family = af_out(p->ai_family); a->socktype = p->ai_socktype; a->protocol = p->ai_protocol;
    a->addr = a + 1; a->addrlen = sizeof(struct sockaddr_storage);
    sa_out(p->ai_addr, p->ai_addrlen, a->addr, &a->addrlen);
    a->canonname = p->ai_canonname ? strdup(p->ai_canonname) : NULL;
    *tail = a; tail = &a->next;
  }
  freeaddrinfo(r); *res = head; return 0;
}
LXS(void, freeaddrinfo, struct lx_addrinfo *a) { while (a) { struct lx_addrinfo *n = a->next; free(a->canonname); free(a); a = n; } }
LXS(int, getnameinfo, const void *sa, uint32_t sl, char *h, uint32_t hl, char *s, uint32_t svl, int f) {
  struct sockaddr_storage d; socklen_t dn; if (sa_in(sa, sl, &d, &dn)) return EAI_FAMILY;
  return getnameinfo((struct sockaddr *)&d, dn, h, hl, s, svl, f);
}
struct lx_hostent { char *name; char **aliases; int addrtype; int length; char **addr_list; };
static _Thread_local struct lx_hostent he;
static struct lx_hostent *he_out(struct hostent *h) {
  if (!h) return NULL;
  he.name = h->h_name; he.aliases = h->h_aliases; he.addrtype = af_out(h->h_addrtype); he.length = h->h_length; he.addr_list = h->h_addr_list;
  return &he;
}
LXS(struct lx_hostent *, gethostbyname, const char *n) { return he_out(gethostbyname(n)); }
LXS(struct lx_hostent *, gethostbyname2, const char *n, int af) { return he_out(gethostbyname2(n, af_in(af))); }

// ---------- poll: POLLWRNORM/POLLWRBAND/POLLRDHUP differ ----------
struct lx_pollfd { int fd; short events, revents; };
static short pev_in(short e) { short d = e & (POLLIN | POLLPRI | POLLOUT | POLLRDNORM | POLLRDBAND); if (e & 0x100) d |= POLLWRNORM; if (e & 0x200) d |= POLLWRBAND; return d; }
static short pev_out(short d, short asked) {
  short e = d & (POLLIN | POLLPRI | POLLOUT | POLLERR | POLLHUP | POLLNVAL | POLLRDNORM | POLLRDBAND);
  if ((asked & 0x100) && (d & POLLWRNORM)) e |= 0x100;
  if (d & POLLWRBAND) e |= 0x200;
  if ((asked & 0x2000) && (d & POLLHUP)) e |= 0x2000;
  return e;
}
LXS(int, poll, struct lx_pollfd *p, unsigned long n, int ms) {
  short asked[64], *a = n <= 64 ? asked : malloc(n * sizeof(short));
  for (unsigned long i = 0; i < n; i++) { a[i] = p[i].events; p[i].events = pev_in(p[i].events); }
  int r = poll((struct pollfd *)p, (nfds_t)n, ms);
  for (unsigned long i = 0; i < n; i++) { p[i].revents = r > 0 ? pev_out(p[i].revents, a[i]) : 0; p[i].events = a[i]; }
  if (a != asked) free(a);
  return r;
}
LXS(int, ppoll, struct lx_pollfd *p, unsigned long n, const struct timespec *t, const void *mask) {
  (void)mask; return lxs_poll(p, n, t ? (int)(t->tv_sec * 1000 + t->tv_nsec / 1000000) : -1);
}

// ---------- epoll on kqueue. Linux arm64 struct epoll_event is {u32 events; u64 data} (16 bytes, not packed) ----------
struct lx_epoll_event { uint32_t events; uint64_t data; };
struct ep_reg { uint32_t events; uint64_t data; int used; };
struct ep { int kq; int n; struct ep_reg *r; };
static pthread_mutex_t ep_mu = PTHREAD_MUTEX_INITIALIZER;
static struct ep **eps; static int neps;
static struct ep *ep_get(int kq) { return kq >= 0 && kq < neps ? eps[kq] : NULL; }
LXS(int, epoll_create1, int flags) {
  int kq = kqueue(); if (kq < 0) return -1;
  if (flags & 0x80000) fcntl(kq, F_SETFD, FD_CLOEXEC);
  struct ep *e = calloc(1, sizeof *e); e->kq = kq;
  pthread_mutex_lock(&ep_mu);
  if (kq >= neps) { int nn = kq + 64; eps = realloc(eps, nn * sizeof *eps); memset(eps + neps, 0, (nn - neps) * sizeof *eps); neps = nn; }
  free(eps[kq]); eps[kq] = e;
  pthread_mutex_unlock(&ep_mu);
  return kq;
}
LXS(int, epoll_create, int size) { (void)size; return lxs_epoll_create1(0); }
LXS(int, epoll_ctl, int epfd, int op, int fd, struct lx_epoll_event *ev) {
  pthread_mutex_lock(&ep_mu);
  struct ep *e = ep_get(epfd);
  if (!e || fd < 0) { pthread_mutex_unlock(&ep_mu); errno = EBADF; return -1; }
  if (fd >= e->n) { int nn = fd + 64; e->r = realloc(e->r, nn * sizeof *e->r); memset(e->r + e->n, 0, (nn - e->n) * sizeof *e->r); e->n = nn; }
  struct ep_reg *g = &e->r[fd];
  if (op == 1 && g->used) { pthread_mutex_unlock(&ep_mu); errno = EEXIST; return -1; }
  if (op != 1 && !g->used) { pthread_mutex_unlock(&ep_mu); errno = ENOENT; return -1; }
  struct kevent k[2]; int nk = 0;
  uint32_t want = op == 2 ? 0 : ev->events;
  unsigned short fl = (want & (1u << 31)) ? EV_CLEAR : 0;   // EPOLLET
  if (want & (1u << 30)) fl |= EV_ONESHOT;                  // EPOLLONESHOT
  EV_SET(&k[nk++], fd, EVFILT_READ, (want & 0x1) ? EV_ADD | EV_ENABLE | fl : EV_DELETE, 0, 0, (void *)(intptr_t)fd);
  EV_SET(&k[nk++], fd, EVFILT_WRITE, (want & 0x4) ? EV_ADD | EV_ENABLE | fl : EV_DELETE, 0, 0, (void *)(intptr_t)fd);
  if (op == 2) g->used = 0; else { g->used = 1; g->events = want; g->data = ev->data; }
  pthread_mutex_unlock(&ep_mu);
  for (int i = 0; i < nk; i++) {   // one at a time: deleting a filter that isn't there must not stop the other
    int r = kevent(epfd, &k[i], 1, NULL, 0, NULL);
    if (r < 0 && !(k[i].flags & EV_DELETE)) return -1;
  }
  return 0;
}
LXS(int, epoll_wait, int epfd, struct lx_epoll_event *out, int max, int ms) {
  if (max <= 0) { errno = EINVAL; return -1; }
  struct kevent kv[128]; int want = max * 2 < 128 ? max * 2 : 128;
  struct timespec ts = { ms / 1000, (long)(ms % 1000) * 1000000 };
  int r = kevent(epfd, NULL, 0, kv, want, ms < 0 ? NULL : &ts);
  if (r <= 0) return r;
  int n = 0;
  pthread_mutex_lock(&ep_mu);
  struct ep *e = ep_get(epfd);
  for (int i = 0; i < r; i++) {
    int fd = (int)(intptr_t)kv[i].udata;
    if (!e || fd >= e->n || !e->r[fd].used) continue;
    uint32_t ev = 0;
    if (kv[i].filter == EVFILT_READ) ev |= 0x1; else if (kv[i].filter == EVFILT_WRITE) ev |= 0x4;
    if (kv[i].flags & EV_EOF) ev |= 0x10 | (kv[i].filter == EVFILT_READ ? 0x2000 : 0);   // EPOLLHUP, EPOLLRDHUP
    if (kv[i].flags & EV_ERROR) ev |= 0x8;
    ev &= e->r[fd].events | 0x18;
    int j; for (j = 0; j < n; j++) if (out[j].data == e->r[fd].data && (int)out[j].events >= 0) break;
    if (j < n) { out[j].events |= ev; continue; }
    if (n == max) continue;
    out[n].events = ev; out[n].data = e->r[fd].data; n++;
  }
  pthread_mutex_unlock(&ep_mu);
  return n;
}
LXS(int, epoll_pwait, int epfd, struct lx_epoll_event *out, int max, int ms, const void *mask) { (void)mask; return lxs_epoll_wait(epfd, out, max, ms); }

// ---------- signals. Numbers: Linux -> iOS; Linux sigset_t is 64 bits (bit sig-1); bionic LP64 struct sigaction is
// {int flags; handler; sigset_t mask; restorer}. Fatal signals are recorded but not installed: the Java runtime
// (MobiVM) owns SIGSEGV/SIGBUS for its null-pointer checks, and a crash reporter's handler would take that over. ----------
static const signed char l2d[65] = { 0, SIGHUP, SIGINT, SIGQUIT, SIGILL, SIGTRAP, SIGABRT, SIGBUS, SIGFPE, SIGKILL, SIGUSR1, SIGSEGV,
  SIGUSR2, SIGPIPE, SIGALRM, SIGTERM, SIGEMT, SIGCHLD, SIGCONT, SIGSTOP, SIGTSTP, SIGTTIN, SIGTTOU, SIGURG, SIGXCPU, SIGXFSZ, SIGVTALRM,
  SIGPROF, SIGWINCH, SIGIO, SIGINFO, SIGSYS };
// Linux SIGSTKFLT (16) and SIGPWR (30) have no iOS twin, so they borrow iOS's unused SIGEMT and SIGINFO: a Linux-built
// garbage collector (il2cpp's) stops threads with SIGPWR, which must not land on the Java runtime's own signals
int lx_sig_in(int s);
static int sig_in(int s) { return s > 0 && s < 32 ? l2d[s] : 0; }
int lx_sig_in(int s) { return sig_in(s); }
static int sig_out(int d) { for (int s = 1; s < 32; s++) if (l2d[s] == d) return s; return d; }
static sigset_t set_in(const uint64_t *l) { sigset_t d; sigemptyset(&d); if (l) for (int s = 1; s < 32; s++) if ((*l >> (s - 1)) & 1) { int x = sig_in(s); if (x) sigaddset(&d, x); } return d; }
static uint64_t set_out(const sigset_t *d) { uint64_t l = 0; for (int s = 1; s < 32; s++) { int x = sig_in(s); if (x && sigismember(d, x)) l |= 1ull << (s - 1); } return l; }
LXS(int, sigemptyset, uint64_t *s) { *s = 0; return 0; }
LXS(int, sigfillset, uint64_t *s) { *s = ~0ull; return 0; }
LXS(int, sigaddset, uint64_t *s, int n) { if (n < 1 || n > 64) { errno = EINVAL; return -1; } *s |= 1ull << (n - 1); return 0; }
LXS(int, sigdelset, uint64_t *s, int n) { if (n < 1 || n > 64) { errno = EINVAL; return -1; } *s &= ~(1ull << (n - 1)); return 0; }
LXS(int, sigismember, const uint64_t *s, int n) { if (n < 1 || n > 64) { errno = EINVAL; return -1; } return (int)((*s >> (n - 1)) & 1); }
static int how_in(int h) { return h == 0 ? SIG_BLOCK : h == 1 ? SIG_UNBLOCK : SIG_SETMASK; }
LXS(int, pthread_sigmask, int how, const uint64_t *set, uint64_t *old) {
  sigset_t d = set_in(set), o; int r = pthread_sigmask(how_in(how), set ? &d : NULL, &o);
  if (!r && old) *old = set_out(&o);
  return r ? lx_errno_from_darwin(r) : 0;
}
LXS(int, sigprocmask, int how, const uint64_t *set, uint64_t *old) { int r = lxs_pthread_sigmask(how, set, old); if (r) { errno = lx_errno_to_darwin(r); return -1; } return 0; }
struct lx_sigaction { int flags; void *handler; uint64_t mask; void *restorer; };
static struct lx_sigaction acts[65];
static pthread_mutex_t sig_mu = PTHREAD_MUTEX_INITIALIZER;
static void trampoline(int d, siginfo_t *si, void *uc) {
  int s = sig_out(d); struct lx_sigaction a = acts[s];
  if (a.flags & 4) {   // Linux siginfo_t: signo, errno, code, then a union (pid, uid at 16/20; fault address at 16)
    union { int i[32]; void *p[16]; } l; memset(&l, 0, sizeof l);
    l.i[0] = s; l.i[1] = si ? si->si_errno : 0; l.i[2] = si ? si->si_code : 0;
    if (si) { if (s == 4 || s == 7 || s == 8 || s == 11) l.p[2] = si->si_addr; else { l.i[4] = si->si_pid; l.i[5] = (int)si->si_uid; } }
    ((void (*)(int, void *, void *))a.handler)(s, &l, uc);
  }
  else if ((uintptr_t)a.handler > 1) ((void (*)(int))a.handler)(s);
}
static int fatal(int s) { return s == 4 || s == 5 || s == 6 || s == 7 || s == 8 || s == 11 || s == 31; }
LXS(int, sigaction, int s, const struct lx_sigaction *a, struct lx_sigaction *old) {
  if (s < 1 || s > 64 || s == 9 || s == 19) { errno = EINVAL; return -1; }
  pthread_mutex_lock(&sig_mu);
  if (old) *old = acts[s];
  if (a) acts[s] = *a;
  pthread_mutex_unlock(&sig_mu);
  int d = sig_in(s);
  if (!a || !d || fatal(s)) return 0;
  struct sigaction da; memset(&da, 0, sizeof da);
  da.sa_mask = set_in(&a->mask);
  if ((uintptr_t)a->handler <= 1) da.sa_handler = (void (*)(int))a->handler;   // SIG_DFL, SIG_IGN
  else { da.sa_sigaction = trampoline; da.sa_flags |= SA_SIGINFO; }
  if (a->flags & 0x10000000) da.sa_flags |= SA_RESTART;
  if (a->flags & 0x08000000) da.sa_flags |= SA_ONSTACK;
  if (a->flags & 0x40000000) da.sa_flags |= SA_NODEFER;
  if (a->flags & 0x80000000) da.sa_flags |= SA_RESETHAND;
  if (a->flags & 1) da.sa_flags |= SA_NOCLDSTOP;
  return sigaction(d, &da, NULL);
}
LXS(void *, signal, int s, void *h) {
  struct lx_sigaction a = { 0x10000000, h, 0, NULL }, o;
  return lxs_sigaction(s, &a, &o) ? (void *)-1 : o.handler;
}
LXS(void *, bsd_signal, int s, void *h) { return lxs_signal(s, h); }
LXS(int, raise, int s) { int d = sig_in(s); if (!d) { errno = EINVAL; return -1; } return raise(d); }
LXS(int, kill, int pid, int s) { int d = s ? sig_in(s) : 0; if (s && !d) { errno = EINVAL; return -1; } return kill(pid, d); }
struct lx_stack { void *sp; int flags; size_t size; };
LXS(int, sigaltstack, const struct lx_stack *n, struct lx_stack *o) {
  stack_t dn, dold;
  if (n) { dn.ss_sp = n->sp; dn.ss_size = n->size; dn.ss_flags = (n->flags & 2) ? SS_DISABLE : 0; }
  int r = sigaltstack(n ? &dn : NULL, &dold);
  if (!r && o) { o->sp = dold.ss_sp; o->size = dold.ss_size; o->flags = ((dold.ss_flags & SS_ONSTACK) ? 1 : 0) | ((dold.ss_flags & SS_DISABLE) ? 2 : 0); }
  return r;
}

// ---------- unnamed semaphores: iOS has none (sem_init fails). bionic sem_t is 16 bytes; it holds a pointer here ----------
struct lx_sem { pthread_mutex_t m; pthread_cond_t c; unsigned v; };
static struct lx_sem *semp(void *s) { return *(struct lx_sem **)s; }
LXS(int, sem_init, void *s, int pshared, unsigned v) {
  (void)pshared; struct lx_sem *x = calloc(1, sizeof *x); pthread_mutex_init(&x->m, NULL); pthread_cond_init(&x->c, NULL); x->v = v;
  *(struct lx_sem **)s = x; return 0;
}
LXS(int, sem_destroy, void *s) { struct lx_sem *x = semp(s); if (x) { pthread_mutex_destroy(&x->m); pthread_cond_destroy(&x->c); free(x); *(void **)s = NULL; } return 0; }
LXS(int, sem_post, void *s) { struct lx_sem *x = semp(s); pthread_mutex_lock(&x->m); x->v++; pthread_cond_signal(&x->c); pthread_mutex_unlock(&x->m); return 0; }
LXS(int, sem_wait, void *s) { struct lx_sem *x = semp(s); pthread_mutex_lock(&x->m); while (!x->v) pthread_cond_wait(&x->c, &x->m); x->v--; pthread_mutex_unlock(&x->m); return 0; }
LXS(int, sem_trywait, void *s) { struct lx_sem *x = semp(s); int r = 0; pthread_mutex_lock(&x->m); if (x->v) x->v--; else { r = -1; errno = EAGAIN; } pthread_mutex_unlock(&x->m); return r; }
LXS(int, sem_timedwait, void *s, const struct timespec *t) {
  struct lx_sem *x = semp(s); int r = 0; pthread_mutex_lock(&x->m);
  while (!x->v && r == 0) r = pthread_cond_timedwait(&x->c, &x->m, t);
  if (x->v) { x->v--; r = 0; } else { errno = ETIMEDOUT; r = -1; }
  pthread_mutex_unlock(&x->m); return r;
}
LXS(int, sem_getvalue, void *s, int *v) { struct lx_sem *x = semp(s); pthread_mutex_lock(&x->m); *v = (int)x->v; pthread_mutex_unlock(&x->m); return 0; }

// ---------- uname, statvfs, statfs ----------
struct lx_utsname { char sysname[65], nodename[65], release[65], version[65], machine[65], domainname[65]; };
LXS(int, uname, struct lx_utsname *u) {
  struct utsname d; uname(&d); memset(u, 0, sizeof *u);
  strcpy(u->sysname, "Linux"); strlcpy(u->nodename, d.nodename, 65); strcpy(u->release, "6.1.0-android14");
  strcpy(u->version, "#1 SMP PREEMPT"); strcpy(u->machine, "aarch64"); strcpy(u->domainname, "localdomain");
  return 0;
}
struct lx_statvfs { unsigned long bsize, frsize; uint64_t blocks, bfree, bavail, files, ffree, favail; unsigned long fsid, flag, namemax; uint32_t res[6]; };
static void svfs_out(const struct statfs *d, struct lx_statvfs *l) {
  memset(l, 0, sizeof *l); l->bsize = d->f_iosize; l->frsize = d->f_bsize; l->blocks = d->f_blocks; l->bfree = d->f_bfree; l->bavail = d->f_bavail;
  l->files = d->f_files; l->ffree = d->f_ffree; l->favail = d->f_ffree; l->fsid = (unsigned long)d->f_fsid.val[0]; l->namemax = 255;
  if (d->f_flags & MNT_RDONLY) l->flag |= 1; if (d->f_flags & MNT_NOSUID) l->flag |= 2;
}
LXS(int, statvfs, const char *p, struct lx_statvfs *l) { struct statfs d; if (statfs(p, &d)) return -1; svfs_out(&d, l); return 0; }
LXS(int, fstatvfs, int fd, struct lx_statvfs *l) { struct statfs d; if (fstatfs(fd, &d)) return -1; svfs_out(&d, l); return 0; }
struct lx_statfs { uint64_t type, bsize, blocks, bfree, bavail, files, ffree; int fsid[2]; uint64_t namelen, frsize, flags, spare[4]; };
static void sfs_out(const struct statfs *d, struct lx_statfs *l) {
  memset(l, 0, sizeof *l); l->type = 0xEF53; l->bsize = d->f_bsize; l->blocks = d->f_blocks; l->bfree = d->f_bfree; l->bavail = d->f_bavail;
  l->files = d->f_files; l->ffree = d->f_ffree; l->fsid[0] = d->f_fsid.val[0]; l->fsid[1] = d->f_fsid.val[1]; l->namelen = 255; l->frsize = d->f_bsize;
}
LXS(int, statfs, const char *p, struct lx_statfs *l) { struct statfs d; if (statfs(p, &d)) return -1; sfs_out(&d, l); return 0; }
LXS(int, fstatfs, int fd, struct lx_statfs *l) { struct statfs d; if (fstatfs(fd, &d)) return -1; sfs_out(&d, l); return 0; }
LXS(int, statfs64, const char *p, struct lx_statfs *l) { return lxs_statfs(p, l); }
LXS(int, fstatfs64, int fd, struct lx_statfs *l) { return lxs_fstatfs(fd, l); }
LXS(long, pathconf, const char *p, int n) { return pathconf(p, n >= 0 && n <= 8 ? n + 1 : n); }
LXS(long, fpathconf, int fd, int n) { return fpathconf(fd, n >= 0 && n <= 8 ? n + 1 : n); }

// ---------- locales: category numbers and masks differ; Android's "C.UTF-8" is iOS's "UTF-8" for character types ----------
static const int cat_l2d[] = { LC_CTYPE, LC_NUMERIC, LC_TIME, LC_COLLATE, LC_MONETARY, LC_MESSAGES, LC_ALL };
static const char *loc_name(const char *n) {
  if (!n) return NULL;
  if (!*n || !strcmp(n, "C.UTF-8") || !strcmp(n, "en_US.UTF-8") || !strcmp(n, "C.utf8")) return "en_US.UTF-8";
  return n;
}
LXS(char *, setlocale, int c, const char *n) {
  if (c < 0 || c > 6) { errno = EINVAL; return NULL; }
  char *r = setlocale(cat_l2d[c], loc_name(n));
  if (!r && n) r = setlocale(cat_l2d[c], "C");
  return r;
}
LXS(locale_t, newlocale, int mask, const char *n, locale_t base) {
  int d = 0;
  if (mask & 1) d |= LC_CTYPE_MASK; if (mask & 2) d |= LC_NUMERIC_MASK; if (mask & 4) d |= LC_TIME_MASK;
  if (mask & 8) d |= LC_COLLATE_MASK; if (mask & 0x10) d |= LC_MONETARY_MASK; if (mask & 0x20) d |= LC_MESSAGES_MASK;
  locale_t r = newlocale(d, loc_name(n), base);
  if (!r) r = newlocale(d, "C", base);
  return r;
}

// ---------- long double: Android's is IEEE binary128 (returned in q0), iOS's is double ----------
typedef unsigned char lx_q __attribute__((vector_size(16)));
static lx_q q_from_d(double d) {
  uint64_t b; memcpy(&b, &d, 8);
  uint64_t sign = b >> 63, ex = (b >> 52) & 0x7ff, man = b & ((1ull << 52) - 1), hi, lo;
  if (ex == 0 && man == 0) { hi = sign << 63; lo = 0; }
  else if (ex == 0x7ff) { hi = (sign << 63) | (0x7fffull << 48) | (man >> 4); lo = man << 60; }
  else {
    int e = (int)ex - 1023;
    if (ex == 0) { while (!(man & (1ull << 52))) { man <<= 1; e--; } e++; man &= (1ull << 52) - 1; e -= 1; }
    hi = (sign << 63) | ((uint64_t)(e + 16383) << 48) | (man >> 4); lo = man << 60;
  }
  lx_q q; memcpy(&q, &lo, 8); memcpy((char *)&q + 8, &hi, 8); return q;
}
LXS(lx_q, strtold, const char *s, char **e) { return q_from_d(strtod(s, e)); }
LXS(lx_q, strtold_l, const char *s, char **e, locale_t l) { return q_from_d(strtod_l(s, e, l)); }
LXS(lx_q, wcstold, const wchar_t *s, wchar_t **e) { return q_from_d(wcstod(s, e)); }

// ---------- processes: iOS apps can't start programs ----------
LXS(int, fork, void) { errno = ENOSYS; return -1; }
LXS(int, vfork, void) { errno = ENOSYS; return -1; }
LXS(int, execv, const char *p, char *const a[]) { (void)p; (void)a; errno = ENOSYS; return -1; }
LXS(int, execvp, const char *p, char *const a[]) { (void)p; (void)a; errno = ENOSYS; return -1; }
LXS(int, execve, const char *p, char *const a[], char *const e[]) { (void)p; (void)a; (void)e; errno = ENOSYS; return -1; }
LXS(int, execl, const char *p, ...) { (void)p; errno = ENOSYS; return -1; }
LXS(int, execlp, const char *p, ...) { (void)p; errno = ENOSYS; return -1; }
LXS(int, system, const char *c) { return c ? -1 : 0; }
LXS(int, waitpid, int pid, int *st, int o) { (void)pid; (void)st; (void)o; errno = ECHILD; return -1; }
LXS(int, wait, int *st) { (void)st; errno = ECHILD; return -1; }
LXS(int, posix_spawn, int *pid, const char *p, const void *fa, const void *at, char *const a[], char *const e[]) { (void)pid; (void)p; (void)fa; (void)at; (void)a; (void)e; return 38; }
LXS(int, posix_spawnp, int *pid, const char *p, const void *fa, const void *at, char *const a[], char *const e[]) { (void)pid; (void)p; (void)fa; (void)at; (void)a; (void)e; return 38; }

// ---------- small file calls ----------
LXS(ssize_t, sendfile, int out, int in, off_t *off, size_t n) {
  char b[65536]; size_t done = 0;
  while (done < n) {
    size_t c = n - done < sizeof b ? n - done : sizeof b;
    ssize_t r = off ? pread(in, b, c, *off + (off_t)done) : read(in, b, c);
    if (r <= 0) { if (r < 0 && !done) return -1; break; }
    ssize_t w = write(out, b, (size_t)r);
    if (w < 0) { if (!done) return -1; break; }
    done += (size_t)w; if (w < r) break;
  }
  if (off) *off += (off_t)done;
  return (ssize_t)done;
}
LXS(ssize_t, sendfile64, int out, int in, off_t *off, size_t n) { return lxs_sendfile(out, in, off, n); }
static void ts_in(const struct timespec *l, struct timespec *d) {
  for (int i = 0; i < 2; i++) {
    d[i] = l[i];
    if (l[i].tv_nsec == (1l << 30) - 1) d[i].tv_nsec = UTIME_NOW; else if (l[i].tv_nsec == (1l << 30) - 2) d[i].tv_nsec = UTIME_OMIT;
  }
}
LXS(int, utimensat, int dfd, const char *p, const struct timespec *t, int f) {
  struct timespec d[2]; if (t) ts_in(t, d);
  return utimensat(dfd == -100 ? AT_FDCWD : dfd, p, t ? d : NULL, (f & 0x100) ? AT_SYMLINK_NOFOLLOW : 0);
}
LXS(int, futimens, int fd, const struct timespec *t) { struct timespec d[2]; if (t) ts_in(t, d); return futimens(fd, t ? d : NULL); }
LXS(int, fchownat, int dfd, const char *p, uid_t u, gid_t g, int f) { return fchownat(dfd == -100 ? AT_FDCWD : dfd, p, u, g, (f & 0x100) ? AT_SYMLINK_NOFOLLOW : 0); }
LXS(int, fchmodat, int dfd, const char *p, mode_t m, int f) { return fchmodat(dfd == -100 ? AT_FDCWD : dfd, p, m, (f & 0x100) ? AT_SYMLINK_NOFOLLOW : 0); }
LXS(ssize_t, readlinkat, int dfd, const char *p, char *b, size_t n) { return readlinkat(dfd == -100 ? AT_FDCWD : dfd, p, b, n); }
LXS(int, symlinkat, const char *t, int dfd, const char *p) { return symlinkat(t, dfd == -100 ? AT_FDCWD : dfd, p); }
LXS(int, linkat, int a, const char *p, int b, const char *q, int f) { return linkat(a == -100 ? AT_FDCWD : a, p, b == -100 ? AT_FDCWD : b, q, (f & 0x400) ? AT_SYMLINK_FOLLOW : 0); }
LXS(int, renameat2, int a, const char *p, int b, const char *q, unsigned f) { (void)f; return renameat(a == -100 ? AT_FDCWD : a, p, b == -100 ? AT_FDCWD : b, q); }
LXS(int, dup3, int a, int b, int f) { int r = dup2(a, b); if (r >= 0 && (f & 0x80000)) fcntl(r, F_SETFD, FD_CLOEXEC); return r; }
LXS(void, android_set_abort_message, const char *m) { if (m) lx_log(6, "abort", m); }
LXS(int, posix_fadvise, int fd, off_t o, off_t n, int a) { (void)fd; (void)o; (void)n; (void)a; return 0; }
LXS(int, posix_fallocate, int fd, off_t o, off_t n) { fstore_t s = { F_ALLOCATEALL, F_PEOFPOSMODE, 0, o + n, 0 }; fcntl(fd, F_PREALLOCATE, &s); return ftruncate(fd, o + n) ? errno : 0; }
LXS(int, fallocate, int fd, int mode, off_t o, off_t n) { (void)mode; return lxs_posix_fallocate(fd, o, n) ? -1 : 0; }
LXS(int, prlimit, int pid, int r, const void *n, void *o) { (void)pid; (void)r; (void)n; (void)o; errno = ENOSYS; return -1; }
LXS(int, inotify_init, void) { errno = ENOSYS; return -1; }
LXS(int, inotify_init1, int f) { (void)f; errno = ENOSYS; return -1; }

// ---------- more Linux-only or differently numbered calls (from the scout's list of what apps import) ----------
#define LXD(type, name) type lxs_##name
extern char **environ;
LXD(char **, environ);
LXD(char *, tzname)[2];
LXD(int, daylight);
LXD(long, timezone);
__attribute__((constructor)) static void posix_data(void) {
  tzset(); lxs_environ = environ; lxs_tzname[0] = tzname[0]; lxs_tzname[1] = tzname[1]; lxs_daylight = daylight; lxs_timezone = timezone;
}
LXS(char *, __strncpy_chk2, char *d, const char *s, size_t n, size_t dl, size_t sl) { (void)dl; (void)sl; return strncpy(d, s, n); }
LXS(ssize_t, __write_chk, int fd, const void *b, size_t n, size_t bl) { (void)bl; return write(fd, b, n); }
LXS(char *, __gnu_strerror_r, int e, char *b, size_t n) { strlcpy(b, strerror(lx_errno_to_darwin(e)), n); return b; }
LXS(char *, strsignal, int s) { int d = sig_in(s); return strsignal(d ? d : s); }
LXS(int, __libc_current_sigrtmin, void) { return 34; }
LXS(int, __libc_current_sigrtmax, void) { return 64; }
LXS(int, sigpending, uint64_t *s) { sigset_t d; int r = sigpending(&d); if (!r) *s = set_out(&d); return r; }
LXS(int, sigwait, const uint64_t *s, int *sig) { sigset_t d = set_in(s); int x = 0, r = sigwait(&d, &x); if (!r) *sig = sig_out(x); return r ? lx_errno_from_darwin(r) : 0; }
LXS(int, siginterrupt, int s, int flag) { int d = sig_in(s); return d ? siginterrupt(d, flag) : 0; }
LXS(int, killpg, int pg, int s) { int d = s ? sig_in(s) : 0; return killpg(pg, d); }
// mremap: Linux grows or moves a mapping; here a new mapping gets a copy (MREMAP_MAYMOVE), else it fails
LXS(void *, mremap, void *old, size_t on, size_t nn, int flags, ...) {
  if (nn <= on) { if (nn < on) munmap((char *)old + ((nn + 16383) & ~(size_t)16383), on - ((nn + 16383) & ~(size_t)16383)); return old; }
  if (!(flags & 1)) { errno = ENOMEM; return (void *)-1; }
  void *n = mmap(NULL, nn, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANON, -1, 0);
  if (n == MAP_FAILED) return n;
  memcpy(n, old, on); munmap(old, on); return n;
}
// scheduling policies: Linux OTHER 0, FIFO 1, RR 2; iOS OTHER 1, FIFO 4, RR 2
static int pol_in(int p) { p &= ~0x40000000; return p == 1 ? SCHED_FIFO : p == 2 ? SCHED_RR : SCHED_OTHER; }
LXS(int, sched_get_priority_max, int p) { return sched_get_priority_max(pol_in(p)); }
LXS(int, sched_get_priority_min, int p) { return sched_get_priority_min(pol_in(p)); }
LXS(int, sched_getscheduler, int pid) { (void)pid; return 0; }
LXS(int, sched_setscheduler, int pid, int p, const void *sp) { (void)pid; (void)p; (void)sp; return 0; }
LXS(int, sched_getparam, int pid, int *sp) { (void)pid; *sp = 0; return 0; }
LXS(int, sched_setparam, int pid, const int *sp) { (void)pid; (void)sp; return 0; }
LXS(int, sched_rr_get_interval, int pid, struct timespec *t) { (void)pid; t->tv_sec = 0; t->tv_nsec = 10000000; return 0; }
LXS(int, __sched_cpucount, size_t n, const unsigned long *set) { int c = 0; for (size_t i = 0; i < n / sizeof *set; i++) c += __builtin_popcountl(set[i]); return c; }
LXS(void *, __sched_cpualloc, size_t count) { return calloc(1, (count + 63) / 64 * 8); }
LXS(void, __sched_cpufree, void *p) { free(p); }
LXS(int, pthread_getcpuclockid, pthread_t t, int *c) { (void)t; *c = 3; return 0; }   // CLOCK_THREAD_CPUTIME_ID
// resource limits: Linux numbers 0..15 differ from iOS's after RLIMIT_CORE
static int rl_in(int r) { static const int m[] = { RLIMIT_CPU, RLIMIT_FSIZE, RLIMIT_DATA, RLIMIT_STACK, RLIMIT_CORE, RLIMIT_RSS, RLIMIT_NPROC, RLIMIT_NOFILE, RLIMIT_MEMLOCK, RLIMIT_AS }; return r >= 0 && r < 10 ? m[r] : -1; }
LXS(int, getrlimit, int r, struct rlimit *l) {
  int d = rl_in(r); if (d < 0) { l->rlim_cur = l->rlim_max = RLIM_INFINITY; return 0; }
  int x = getrlimit(d, l); if (!x && l->rlim_cur > (rlim_t)1 << 62) l->rlim_cur = RLIM_INFINITY; return x;
}
LXS(int, setrlimit, int r, const struct rlimit *l) { int d = rl_in(r); return d < 0 ? 0 : setrlimit(d, l); }
LXS(int, getrlimit64, int r, struct rlimit *l) { return lxs_getrlimit(r, l); }
LXS(int, setrlimit64, int r, const struct rlimit *l) { return lxs_setrlimit(r, l); }
LXS(int, prlimit64, int pid, int r, const struct rlimit *n, struct rlimit *o) { (void)pid; if (o && lxs_getrlimit(r, o)) return -1; return n ? lxs_setrlimit(r, n) : 0; }
// passwd entries: bionic's struct is {name, passwd, uid, gid, gecos, dir, shell}
struct lx_passwd { char *name, *passwd; uid_t uid; gid_t gid; char *gecos, *dir, *shell; };
#include <pwd.h>
static _Thread_local struct lx_passwd pw_one; static _Thread_local char pw_buf[1024];
static int pw_out(struct passwd *p, struct lx_passwd *o, char *buf, size_t n) {
  size_t used = 0;
  #define CP(f, s) do { size_t k = strlen(s ? s : "") + 1; if (used + k > n) return ERANGE; memcpy(buf + used, s ? s : "", k); o->f = buf + used; used += k; } while (0)
  CP(name, p->pw_name); CP(passwd, p->pw_passwd); CP(gecos, p->pw_gecos); CP(dir, p->pw_dir); CP(shell, p->pw_shell);
  #undef CP
  o->uid = p->pw_uid; o->gid = p->pw_gid; return 0;
}
static int pw_r(struct passwd *p, struct lx_passwd *o, char *b, size_t n, struct lx_passwd **res) {
  *res = NULL; if (!p) return 0; int e = pw_out(p, o, b, n); if (!e) *res = o; return e ? 34 : 0;
}
LXS(int, getpwuid_r, uid_t u, struct lx_passwd *o, char *b, size_t n, struct lx_passwd **res) { return pw_r(getpwuid(u), o, b, n, res); }
LXS(int, getpwnam_r, const char *nm, struct lx_passwd *o, char *b, size_t n, struct lx_passwd **res) { return pw_r(getpwnam(nm), o, b, n, res); }
LXS(struct lx_passwd *, getpwuid, uid_t u) { struct lx_passwd *r; return pw_r(getpwuid(u), &pw_one, pw_buf, sizeof pw_buf, &r) ? NULL : r; }
LXS(struct lx_passwd *, getpwnam, const char *nm) { struct lx_passwd *r; return pw_r(getpwnam(nm), &pw_one, pw_buf, sizeof pw_buf, &r) ? NULL : r; }
LXS(int, pclose, void *f) { (void)f; errno = ECHILD; return -1; }
LXS(int, tcgetattr, int fd, void *t) { (void)fd; (void)t; errno = ENOTTY; return -1; }
LXS(int, tcsetattr, int fd, int a, const void *t) { (void)fd; (void)a; (void)t; errno = ENOTTY; return -1; }
LXS(int, inotify_add_watch, int fd, const char *p, uint32_t m) { (void)fd; (void)p; (void)m; errno = ENOSYS; return -1; }
LXS(int, inotify_rm_watch, int fd, int w) { (void)fd; (void)w; errno = EINVAL; return -1; }
LXS(int, ptrace, int r, ...) { (void)r; errno = EPERM; return -1; }
LXS(int, wait4, int pid, int *st, int o, void *ru) { (void)pid; (void)st; (void)o; (void)ru; errno = ECHILD; return -1; }
LXS(int, waitid, int t, int id, void *i, int o) { (void)t; (void)id; (void)i; (void)o; errno = ECHILD; return -1; }
LXS(int, forkpty, int *m, char *n, const void *t, const void *w) { (void)m; (void)n; (void)t; (void)w; errno = ENOSYS; return -1; }
LXS(int, openpty, int *m, int *s, char *n, const void *t, const void *w) { (void)m; (void)s; (void)n; (void)t; (void)w; errno = ENOSYS; return -1; }
LXS(int, getresuid, uid_t *r, uid_t *e, uid_t *s) { *r = getuid(); *e = *s = geteuid(); return 0; }
LXS(int, getresgid, gid_t *r, gid_t *e, gid_t *s) { *r = getgid(); *e = *s = getegid(); return 0; }
LXS(int, setresuid, uid_t r, uid_t e, uid_t s) { (void)r; (void)e; (void)s; return 0; }
LXS(int, setresgid, gid_t r, gid_t e, gid_t s) { (void)r; (void)e; (void)s; return 0; }
LXS(int, __get_h_errno_val, void) { return h_errno; }
LXS(int *, __get_h_errno, void) { static _Thread_local int h; h = h_errno; return &h; }
// Linux struct cmsghdr is {size_t len; int level; int type}, data 8-byte aligned
struct lx_cmsg { size_t len; int level, type; };
LXS(struct lx_cmsg *, __cmsg_nxthdr, struct lx_msghdr *m, struct lx_cmsg *c) {
  char *next = (char *)c + ((c->len + 7) & ~(size_t)7), *end = (char *)m->control + m->controllen;
  if (next + sizeof(struct lx_cmsg) > end || next + ((((struct lx_cmsg *)next)->len + 7) & ~(size_t)7) > end) return NULL;
  return (struct lx_cmsg *)next;
}
// long double (binary128) math: computed in double, which is all iOS has
static double d_from_q(lx_q q) {
  uint64_t lo, hi; memcpy(&lo, &q, 8); memcpy(&hi, (char *)&q + 8, 8);
  int sign = (int)(hi >> 63), e = (int)((hi >> 48) & 0x7fff); uint64_t man = ((hi & ((1ull << 48) - 1)) << 4) | (lo >> 60);
  double d;
  if (e == 0 && man == 0) d = 0; else if (e == 0x7fff) d = man ? __builtin_nan("") : __builtin_inf();
  else { int de = e - 16383 + 1023; if (de >= 0x7ff) d = __builtin_inf(); else if (de <= 0) d = 0; else { uint64_t b = ((uint64_t)de << 52) | man; memcpy(&d, &b, 8); } }
  return sign ? -d : d;
}
LXS(lx_q, ldexpl, lx_q x, int e) { return q_from_d(ldexp(d_from_q(x), e)); }
LXS(lx_q, log10l, lx_q x) { return q_from_d(log10(d_from_q(x))); }
LXS(lx_q, logl, lx_q x) { return q_from_d(log(d_from_q(x))); }
LXS(lx_q, expl, lx_q x) { return q_from_d(exp(d_from_q(x))); }
LXS(lx_q, powl, lx_q x, lx_q y) { return q_from_d(pow(d_from_q(x), d_from_q(y))); }
LXS(lx_q, sqrtl, lx_q x) { return q_from_d(sqrt(d_from_q(x))); }
LXS(lx_q, fabsl, lx_q x) { return q_from_d(fabs(d_from_q(x))); }
LXS(lx_q, floorl, lx_q x) { return q_from_d(floor(d_from_q(x))); }
LXS(lx_q, ceill, lx_q x) { return q_from_d(ceil(d_from_q(x))); }
LXS(lx_q, frexpl, lx_q x, int *e) { return q_from_d(frexp(d_from_q(x), e)); }
LXS(lx_q, modfl, lx_q x, lx_q *ip) { double i; double f = modf(d_from_q(x), &i); *ip = q_from_d(i); return q_from_d(f); }
// fpos_t is a plain 64-bit offset on Android
LXS(int, fgetpos, void *f, int64_t *p) { off_t o = ftello(lx_file(f)); if (o < 0) return -1; *p = o; return 0; }
LXS(int, fsetpos, void *f, const int64_t *p) { return fseeko(lx_file(f), *p, SEEK_SET); }
LXS(int, getc_unlocked, void *f) { return getc_unlocked(lx_file(f)); }
LXS(int, putc_unlocked, int c, void *f) { return putc_unlocked(c, lx_file(f)); }
// extended attributes: Linux has no position or options arguments
#include <sys/xattr.h>
LXS(ssize_t, getxattr, const char *p, const char *n, void *v, size_t s) { return getxattr(p, n, v, s, 0, 0); }
LXS(ssize_t, lgetxattr, const char *p, const char *n, void *v, size_t s) { return getxattr(p, n, v, s, 0, XATTR_NOFOLLOW); }
LXS(ssize_t, fgetxattr, int fd, const char *n, void *v, size_t s) { return fgetxattr(fd, n, v, s, 0, 0); }
LXS(int, setxattr, const char *p, const char *n, const void *v, size_t s, int f) { return setxattr(p, n, v, s, 0, f & 3 ? (f == 1 ? XATTR_CREATE : XATTR_REPLACE) : 0); }
LXS(int, fsetxattr, int fd, const char *n, const void *v, size_t s, int f) { return fsetxattr(fd, n, v, s, 0, f & 3 ? (f == 1 ? XATTR_CREATE : XATTR_REPLACE) : 0); }
LXS(ssize_t, listxattr, const char *p, char *l, size_t s) { return listxattr(p, l, s, 0); }
LXS(ssize_t, flistxattr, int fd, char *l, size_t s) { return flistxattr(fd, l, s, 0); }
LXS(int, removexattr, const char *p, const char *n) { return removexattr(p, n, 0); }
LXS(int, fremovexattr, int fd, const char *n) { return fremovexattr(fd, n, 0); }
LXD(struct in6_addr, in6addr_any);
LXD(struct in6_addr, in6addr_loopback) = { .s6_addr = { 0,0,0,0, 0,0,0,0, 0,0,0,0, 0,0,0,1 } };
LXS(int, mkostemp, char *t, int flags) { int fd = mkstemp(t); if (fd >= 0 && (flags & 0x80000)) fcntl(fd, F_SETFD, FD_CLOEXEC); return fd; }
LXS(int, mkfifoat, int dfd, const char *p, mode_t m) { return mkfifoat(dfd == -100 ? AT_FDCWD : dfd, p, m); }
LXS(int, mknodat, int dfd, const char *p, mode_t m, dev_t d) { return mknodat(dfd == -100 ? AT_FDCWD : dfd, p, m, d); }
LXS(int, clock_settime, int c, const struct timespec *t) { (void)c; (void)t; errno = EPERM; return -1; }
LXS(int, chroot, const char *p) { (void)p; errno = EPERM; return -1; }

// ---- batch 3: what the scout still found missing in 2+ apps ----
#include <dirent.h>
#include <fenv.h>
#include <fnmatch.h>
#include <ifaddrs.h>
#include <langinfo.h>
#include <sys/sysctl.h>
#include <sys/xattr.h>
#include <time.h>
#include <utime.h>
// floating-point environment: Linux arm64 keeps {fpcr, fpsr} as two 32-bit words, iOS keeps {fpsr, fpcr} as 64-bit
struct lx_fenv { uint32_t fpcr, fpsr; };
#if defined(__aarch64__)
LXS(int, fegetenv, struct lx_fenv *l) { fenv_t d; int r = fegetenv(&d); l->fpcr = (uint32_t)d.__fpcr; l->fpsr = (uint32_t)d.__fpsr; return r; }
LXS(int, fesetenv, const struct lx_fenv *l) {
  if (l == (const void *)-1) return fesetenv(FE_DFL_ENV);   // Linux FE_DFL_ENV
  fenv_t d; fegetenv(&d); d.__fpcr = l->fpcr; d.__fpsr = l->fpsr; return fesetenv(&d);
}
LXS(int, feholdexcept, struct lx_fenv *l) { lxs_fegetenv(l); fenv_t d; return feholdexcept(&d); }
LXS(int, feupdateenv, const struct lx_fenv *l) { int ex = fetestexcept(FE_ALL_EXCEPT); lxs_fesetenv(l); return feraiseexcept(ex); }
#endif
// bionic's pthread_cleanup_push/pop (a per-thread list); run on pop(1). pthread_exit does not run them here.
struct lx_cleanup { struct lx_cleanup *prev; void (*fn)(void *); void *arg; };
static _Thread_local struct lx_cleanup *cleanups;
LXS(void, __pthread_cleanup_push, struct lx_cleanup *c, void (*fn)(void *), void *arg) { c->prev = cleanups; c->fn = fn; c->arg = arg; cleanups = c; }
LXS(void, __pthread_cleanup_pop, struct lx_cleanup *c, int run) { cleanups = c->prev; if (run && c->fn) c->fn(c->arg); }
// recvmmsg/sendmmsg: one message at a time
struct lx_mmsghdr { struct lx_msghdr hdr; unsigned len; };
LXS(int, recvmmsg, int fd, struct lx_mmsghdr *v, unsigned n, int f, void *timeout) {
  (void)timeout; unsigned i = 0;
  for (; i < n; i++) {
    ssize_t r = lxs_recvmsg(fd, &v[i].hdr, i ? (f | 0x40) : f);   // after the first, MSG_DONTWAIT
    if (r < 0) { if (i) break; return -1; }
    v[i].len = (unsigned)r;
    if (f & 0x10000) f &= ~0x10000;   // MSG_WAITFORONE
  }
  return (int)i;
}
LXS(int, sendmmsg, int fd, struct lx_mmsghdr *v, unsigned n, int f) {
  unsigned i = 0;
  for (; i < n; i++) { ssize_t r = lxs_sendmsg(fd, &v[i].hdr, f); if (r < 0) { if (i) break; return -1; } v[i].len = (unsigned)r; }
  return (int)i;
}
// network interfaces: the same list, with each address in the Linux layout
struct lx_ifaddrs { struct lx_ifaddrs *next; char *name; unsigned flags; void *addr, *netmask, *dstaddr; void *data; };
static void *ifa_sa(const struct sockaddr *s) {
  if (!s || (s->sa_family != AF_INET && s->sa_family != AF_INET6)) return NULL;
  void *l = calloc(1, 32); uint32_t n = 32; sa_out(s, s->sa_len, l, &n); return l;
}
LXS(int, getifaddrs, struct lx_ifaddrs **out) {
  struct ifaddrs *d; if (getifaddrs(&d)) return -1;
  struct lx_ifaddrs *head = NULL, **tail = &head;
  for (struct ifaddrs *i = d; i; i = i->ifa_next) {
    struct lx_ifaddrs *l = calloc(1, sizeof *l);
    l->name = strdup(i->ifa_name); l->flags = i->ifa_flags;
    l->addr = ifa_sa(i->ifa_addr); l->netmask = ifa_sa(i->ifa_netmask); l->dstaddr = ifa_sa(i->ifa_dstaddr);
    *tail = l; tail = &l->next;
  }
  freeifaddrs(d); *out = head; return 0;
}
LXS(void, freeifaddrs, struct lx_ifaddrs *l) { while (l) { struct lx_ifaddrs *n = l->next; free(l->name); free(l->addr); free(l->netmask); free(l->dstaddr); free(l); l = n; } }
// fnmatch: Linux and iOS number the flags differently
LXS(int, fnmatch, const char *p, const char *s, int f) {
  int d = 0; if (f & 1) d |= FNM_PATHNAME; if (f & 2) d |= FNM_NOESCAPE; if (f & 4) d |= FNM_PERIOD; if (f & 8) d |= FNM_LEADING_DIR; if (f & 16) d |= FNM_CASEFOLD;
  return fnmatch(p, s, d) ? 1 : 0;   // FNM_NOMATCH is 1 on Linux
}
// nl_langinfo: bionic numbers the items 1..55 (CODESET 1, D_T_FMT 2 ... CRNCYSTR 55); map each to iOS's item
LXS(char *, nl_langinfo, int item) {
  static const int d[] = { 0, CODESET, D_T_FMT, D_FMT, T_FMT, T_FMT_AMPM, AM_STR, PM_STR,
    DAY_1, DAY_2, DAY_3, DAY_4, DAY_5, DAY_6, DAY_7, ABDAY_1, ABDAY_2, ABDAY_3, ABDAY_4, ABDAY_5, ABDAY_6, ABDAY_7,
    MON_1, MON_2, MON_3, MON_4, MON_5, MON_6, MON_7, MON_8, MON_9, MON_10, MON_11, MON_12,
    ABMON_1, ABMON_2, ABMON_3, ABMON_4, ABMON_5, ABMON_6, ABMON_7, ABMON_8, ABMON_9, ABMON_10, ABMON_11, ABMON_12,
    ERA, ERA_D_FMT, ERA_D_T_FMT, ERA_T_FMT, ALT_DIGITS, RADIXCHAR, THOUSEP, YESEXPR, NOEXPR, CRNCYSTR };
  if (item == 1) return "UTF-8";
  if (item > 0 && item < (int)(sizeof d / sizeof *d)) return nl_langinfo(d[item]);
  return "";
}
// sysinfo: uptime, memory and process count from iOS
struct lx_sysinfo { long uptime; unsigned long loads[3], totalram, freeram, sharedram, bufferram, totalswap, freeswap; unsigned short procs, pad;
                    unsigned long totalhigh, freehigh; unsigned mem_unit; char f[0]; };
LXS(int, sysinfo, struct lx_sysinfo *s) {
  memset(s, 0, sizeof *s);
  struct timeval bt; size_t n = sizeof bt; int mib[2] = { CTL_KERN, KERN_BOOTTIME };
  if (!sysctl(mib, 2, &bt, &n, NULL, 0)) s->uptime = (long)(time(NULL) - bt.tv_sec);
  uint64_t mem = 0; n = sizeof mem; sysctlbyname("hw.memsize", &mem, &n, NULL, 0);
  s->totalram = mem; s->freeram = mem / 4; s->procs = 1; s->mem_unit = 1;
  double l[3]; if (getloadavg(l, 3) == 3) for (int i = 0; i < 3; i++) s->loads[i] = (unsigned long)(l[i] * 65536);
  return 0;
}
LXS(int, sigsuspend, const uint64_t *l) { sigset_t d = set_in(l); return sigsuspend(&d); }
LXS(mode_t, __umask_chk, mode_t m) { return umask(m); }
LXS(ssize_t, __readlink_chk, const char *p, char *b, size_t n, size_t bn) { (void)bn; return readlink(p, b, n); }
LXS(ssize_t, __pread_chk, int fd, void *b, size_t n, off_t o, size_t bn) { (void)bn; return pread(fd, b, n, o); }
LXS(size_t, __fwrite_chk, const void *p, size_t s, size_t n, FILE *f, size_t bn) { (void)bn; return fwrite(p, s, n, f); }
LXS(int, __poll_chk, struct lx_pollfd *fds, unsigned long n, int t, size_t bn) { (void)bn; return lxs_poll(fds, n, t); }
struct lx_dirent;
struct lx_dirent *lxs_readdir(DIR *);
pid_t lxs_gettid(void);
LXS(int, readdir_r, DIR *d, struct lx_dirent *e, struct lx_dirent **res) {
  int save = errno; errno = 0; struct lx_dirent *x = lxs_readdir(d);
  if (!x) { *res = NULL; int r = errno; errno = save; return r ? lx_errno_from_darwin(r) : 0; }
  memcpy(e, x, 19 + strlen((char *)x + 19) + 1); *res = e; return 0;
}
LXS(int, mkstemp64, char *t) { return mkstemp(t); }
LXS(int, clearenv, void) { while (environ && environ[0]) { char n[256]; const char *eq = strchr(environ[0], '='); size_t k = eq ? (size_t)(eq - environ[0]) : strlen(environ[0]); if (k >= sizeof n) k = sizeof n - 1; memcpy(n, environ[0], k); n[k] = 0; if (unsetenv(n)) break; } lxs_environ = environ; return 0; }
LXS(int, daemon, int nochdir, int noclose) { (void)nochdir; (void)noclose; errno = ENOSYS; return -1; }   // no background processes on iOS
LXS(int, tgkill, int tgid, int tid, int sig) { (void)tgid; if (tid == (int)lxs_gettid() || tid == getpid()) return lxs_raise(sig); errno = ESRCH; return -1; }
LXS(ssize_t, llistxattr, const char *p, char *l, size_t n) { return listxattr(p, l, n, XATTR_NOFOLLOW); }
LXS(ssize_t, splice, int a, void *ao, int b, void *bo, size_t n, unsigned f) { (void)a; (void)ao; (void)b; (void)bo; (void)n; (void)f; errno = EINVAL; return -1; }
LXS(ssize_t, vmsplice, int fd, const void *iov, unsigned long n, unsigned f) { (void)fd; (void)iov; (void)n; (void)f; errno = ENOSYS; return -1; }
LXS(void *, setmntent, const char *p, const char *m) { (void)p; (void)m; errno = ENOENT; return NULL; }   // no mount table on iOS
LXS(void *, getmntent_r, void *f, void *e, char *b, int n) { (void)f; (void)e; (void)b; (void)n; return NULL; }
LXS(int, endmntent, void *f) { (void)f; return 1; }
// batch 4: the scout's last cheap gaps
#include <termios.h>
struct lx_tnode { void *key; struct lx_tnode *left, *right; };   // iOS's tsearch node: key, left, right
static void tfree(struct lx_tnode *n, void (*f)(void *)) { if (!n) return; tfree(n->left, f); tfree(n->right, f); if (f) f(n->key); free(n); }
LXS(void, tdestroy, void *root, void (*f)(void *)) { tfree(root, f); }
LXS(int, posix_openpt, int f) { int d = O_RDWR & f ? O_RDWR : O_RDONLY; if (f & 0x100) d |= O_NOCTTY; if (f & 0x80000) d |= O_CLOEXEC; return posix_openpt(d); }
LXS(int, tcflush, int fd, int q) { return tcflush(fd, q == 0 ? TCIFLUSH : q == 1 ? TCOFLUSH : TCIOFLUSH); }
LXS(char *, __getcwd_chk, char *b, size_t n, size_t bn) { (void)bn; return getcwd(b, n); }
LXS(ssize_t, __pwrite_chk, int fd, const void *b, size_t n, off_t o, size_t bn) { (void)bn; return pwrite(fd, b, n, o); }
// the 64-bit-offset names of the same checks (Unreal 5 reads its own APK with __pread64_chk; without it the zip read 0
// bytes and the game found no data, Dec 22)
LXS(ssize_t, __pread64_chk, int fd, void *b, size_t n, off_t o, size_t bn) { return lxs___pread_chk(fd, b, n, o, bn); }
LXS(ssize_t, __pwrite64_chk, int fd, const void *b, size_t n, off_t o, size_t bn) { return lxs___pwrite_chk(fd, b, n, o, bn); }
LXS(int, sem_close, void *s) { (void)s; return 0; }
LXS(int, fstatvfs64, int fd, struct lx_statvfs *l) { return lxs_fstatvfs(fd, l); }
LXS(ssize_t, lsetxattr, const char *p, const char *n, const void *v, size_t s, int f) { return setxattr(p, n, v, s, 0, (f & 3) | XATTR_NOFOLLOW); }
LXS(int, lremovexattr, const char *p, const char *n) { return removexattr(p, n, XATTR_NOFOLLOW); }
LXS(int, setns, int fd, int t) { (void)fd; (void)t; errno = EPERM; return -1; }
LXS(int, unshare, int f) { (void)f; errno = EPERM; return -1; }
LXS(int, sigwaitinfo, const uint64_t *set, void *info) { sigset_t d = set_in(set); int s; if (sigwait(&d, &s)) return -1; if (info) memset(info, 0, 128), ((int *)info)[0] = sig_out(s); return sig_out(s); }
LXS(int, sigtimedwait, const uint64_t *set, void *info, const struct timespec *t) { (void)t; return lxs_sigwaitinfo(set, info); }   // waits without the timeout

// ---------- struct timeval: bionic's tv_usec is a long, Apple's an int, so a call that writes one through to iOS left
// the top half of tv_usec as stack garbage (Unreal's FDateTime::Now saw a millisecond out of range and stopped, Dec 22) ----------
struct lx_tv { int64_t sec, usec; };
static void tv_out(const struct timeval *t, struct lx_tv *o) { o->sec = t->tv_sec; o->usec = t->tv_usec; }
LXS(int, gettimeofday, struct lx_tv *o, void *tz) {
  struct timeval t; int r = gettimeofday(&t, tz); if (r) { lx_set_errno(); return r; } if (o) tv_out(&t, o); return 0; }
struct lx_rusage { struct lx_tv utime, stime; long rest[14]; };
LXS(int, getrusage, int who, struct lx_rusage *o) {
  struct rusage u; int r = getrusage(who == -1 ? RUSAGE_CHILDREN : RUSAGE_SELF, &u); if (r) { lx_set_errno(); return r; }
  tv_out(&u.ru_utime, &o->utime); tv_out(&u.ru_stime, &o->stime);
  long *src = &u.ru_maxrss; for (int i = 0; i < 14; i++) o->rest[i] = src[i];
  o->rest[0] = u.ru_maxrss / 1024;   // Linux counts maxrss in KB, Apple in bytes
  return 0;
}
struct lx_itv { struct lx_tv interval, value; };
LXS(int, getitimer, int which, struct lx_itv *o) {
  struct itimerval v; int r = getitimer(which, &v); if (r) { lx_set_errno(); return r; }
  tv_out(&v.it_interval, &o->interval); tv_out(&v.it_value, &o->value); return 0; }
