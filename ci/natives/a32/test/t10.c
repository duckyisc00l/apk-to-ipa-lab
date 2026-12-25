// a32 test set 10 (guest side): the rest of the C library: sscanf, vasprintf, zlib round trip, crc32,
// UTF-8 conversion, memmem/memrchr, modf/sincos, readv/writev through a pipe, getaddrinfo on a number, statvfs.
typedef unsigned u32; typedef __builtin_va_list va_list;
int sscanf(const char *, const char *, ...); int vasprintf(char **, const char *, va_list); void free(void *);
int strcmp(const char *, const char *); unsigned strlen(const char *); void *memset(void *, int, unsigned);
void *memmem(const void *, unsigned, const void *, unsigned); void *memrchr(const void *, int, unsigned);
double modf(double, double *); void sincos(double, double *, double *);
unsigned long crc32(unsigned long, const unsigned char *, unsigned);
typedef struct { const unsigned char *next_in; u32 avail_in; u32 total_in; unsigned char *next_out; u32 avail_out; u32 total_out;
                 const char *msg; void *state; void *za, *zf, *op; int data_type; u32 adler, reserved; } z_stream;
int deflateInit2_(z_stream *, int, int, int, int, int, const char *, int); int deflate(z_stream *, int); int deflateEnd(z_stream *);
int inflateInit2_(z_stream *, int, const char *, int); int inflate(z_stream *, int); int inflateEnd(z_stream *);
unsigned mbrtowc(int *, const char *, unsigned, void *); unsigned wcrtomb(char *, int, void *);
struct iovec { void *base; u32 len; }; int pipe(int *); int writev(int, const struct iovec *, int); int readv(int, const struct iovec *, int);
int close(int);
struct addrinfo { int flags, family, socktype, protocol; u32 addrlen; char *canon; unsigned char *addr; struct addrinfo *next; };
int getaddrinfo(const char *, const char *, const struct addrinfo *, struct addrinfo **); void freeaddrinfo(struct addrinfo *);
int statvfs(const char *, void *);

int scans(void) {                                   // 10 numbers and strings read from one line
    int a, n; unsigned x; long long ll; float f; double d; char w[16], s[16]; short h;
    int got = sscanf("42 0x1f -9000000000 2.5 -1e3 hello [ab]c 7 12", "%d %x %lld %f %lf %15s [%[a-z]]%*c %hd%n", &a, &x, &ll, &f, &d, w, s, &h, &n);
    return got * 1000000 + (a == 42) * 100000 + (x == 31) * 10000 + (ll == -9000000000LL) * 1000 + (f == 2.5f) * 100
         + (d == -1000.0) * 10 + (!strcmp(w, "hello") && !strcmp(s, "ab") && h == 7 && n == 42);
}
static int va(char **o, const char *f, ...) { va_list v; __builtin_va_start(v, f); int r = vasprintf(o, f, v); __builtin_va_end(v); return r; }
int prints(void) { char *o; int n = va(&o, "%s-%d-%lld", "x", 5, 123456789012LL); int ok = n == 16 && !strcmp(o, "x-5-123456789012"); free(o); return ok; }
static unsigned char src[4000], packed[4000], back[4000];
int zips(void) {
    for (int i = 0; i < 4000; i++) src[i] = (unsigned char)("abcabcabdd"[i % 10] + i / 400);
    z_stream z; memset(&z, 0, sizeof z);
    if (deflateInit2_(&z, 6, 8, 15, 8, 0, "1.2.13", sizeof z)) return -1;
    z.next_in = src; z.avail_in = 4000; z.next_out = packed; z.avail_out = 4000;
    if (deflate(&z, 4) != 1) return -2;
    u32 plen = z.total_out; deflateEnd(&z);
    memset(&z, 0, sizeof z);
    if (inflateInit2_(&z, 15, "1.2.13", sizeof z)) return -3;
    z.next_in = packed; z.avail_in = plen; z.next_out = back; z.avail_out = 4000;
    if (inflate(&z, 4) != 1) return -4;
    u32 n = z.total_out; inflateEnd(&z);
    for (int i = 0; i < 4000; i++) if (back[i] != src[i]) return -5;
    return (n == 4000) + (plen < 400) * 10 + (crc32(0, (const unsigned char *)"hello", 5) == 0x3610a686) * 100;
}
int utf8(void) {
    int wc; unsigned k = mbrtowc(&wc, "\xe2\x82\xac!", 4, 0);
    char b[4]; unsigned m = wcrtomb(b, 0x1F600, 0);
    return (k == 3 && wc == 0x20AC) + (m == 4 && (unsigned char)b[0] == 0xF0 && (unsigned char)b[3] == 0x80) * 10;
}
int strs(void) {
    const char *h = "find the needle in the haystack";
    const char *p = memmem(h, strlen(h), "needle", 6), *q = memrchr(h, 'e', strlen(h));
    double ip, s, c; double fr = modf(3.75, &ip); sincos(0.0, &s, &c);
    return (p == h + 9) + (q == h + 21) * 10 + (fr == 0.75 && ip == 3.0) * 100 + (s == 0.0 && c == 1.0) * 1000;
}
int vecs(void) {
    int fd[2]; if (pipe(fd)) return -1;
    char a[] = "hello ", b[] = "world", r1[4], r2[8];
    struct iovec w[2] = {{a, 6}, {b, 5}}, r[2] = {{r1, 4}, {r2, 7}};
    int n = writev(fd[1], w, 2); int m = readv(fd[0], r, 2);
    close(fd[0]); close(fd[1]);
    return n * 100 + m + (r1[0] == 'h' && r2[0] == 'o' && r2[6] == 'd') * 10000;
}
int names(void) {
    struct addrinfo hints, *res; memset(&hints, 0, sizeof hints); hints.flags = 4; hints.family = 2; hints.socktype = 1;   // numeric host
    if (getaddrinfo("127.0.0.1", "80", &hints, &res)) return -1;
    int ok = res->family == 2 && res->addrlen == 16 && res->addr[0] == 2 && res->addr[2] == 0 && res->addr[3] == 80 && res->addr[4] == 127;
    freeaddrinfo(res);
    unsigned char v[96]; int r = statvfs("/", v);
    return ok + (r == 0 && (v[0] | v[1] << 8) != 0) * 10;
}
// futex through syscall(240): a wrong value gives EAGAIN, a short wait times out, a wake with nobody waiting wakes 0
#ifdef __arm__
long syscall(long, ...); int *__errno(void);
int futexes(void) {
    static int w = 5; struct { int s, ns; } t = { 0, 20000000 };
    long a = syscall(240, &w, 0x80, 4, 0); int ea = *__errno();
    long b = syscall(240, &w, 0x80, 5, &t); int eb = *__errno();
    long c = syscall(240, &w, 0x81, 1);
    return (a == -1 && ea == 11) * 100 + (b == -1 && eb == 110) * 10 + (c == 0);
}
#else
int futexes(void) { return 111; }   // the reference: what bionic on a phone gives
#endif
// /proc/cpuinfo reads as a 32-bit ARM's: Unity's CPU check (and FMOD after it) looks for "neon" there
#ifdef __arm__
int open(const char *, int, ...); int read(int, void *, unsigned); char *strstr(const char *, const char *);
int cpuinfo(void) { static char b[4096]; int fd = open("/proc/cpuinfo", 0); if (fd < 0) return -1; int n = read(fd, b, sizeof b - 1); close(fd);
    if (n <= 0) return -2; b[n] = 0; return (strstr(b, " neon") != 0) * 10 + (strstr(b, "CPU architecture: 7") != 0); }
#else
int cpuinfo(void) { return 11; }
#endif
// signals between threads, as Mono's garbage collector stops threads: pthread_kill reaches a thread spinning in its
// own code (the handler sees SA_SIGINFO's signal number and the ucontext's sp), and one waiting in sigsuspend
#ifdef __arm__
typedef unsigned long pthread_t;
int pthread_create(pthread_t *, const void *, void *(*)(void *), void *); int pthread_join(pthread_t, void **);
int pthread_kill(pthread_t, int); pthread_t pthread_self(void); int sched_yield(void);
struct sigact { void (*h)(int, void *, void *); unsigned long mask; int flags; void (*restorer)(void); };
int sigaction(int, const struct sigact *, struct sigact *); int sigsuspend(const unsigned long *);
int pthread_sigmask(int, const unsigned long *, unsigned long *);
static volatile int stop_spin, got30, got31, ready, sp_ok, si_ok;
static void on30(int s, void *info, void *uc) {
    unsigned sp = ((unsigned *)uc)[5 + 16]; volatile int here;
    sp_ok = sp > (unsigned)&here; si_ok = ((int *)info)[0] == s; got30++; stop_spin = 1; }
static void on31(int s, void *info, void *uc) { (void)info; (void)uc; got31 += s == 31; }
static void *spinner(void *a) { (void)a; ready = 1; unsigned long n = 0; while (!stop_spin) n++; return (void *)n; }
static void *waiter(void *a) {
    (void)a; unsigned long all = 0xFFFFFFFFul & ~(1ul << 30), keep;   // 31 (bit 30) let through while waiting
    unsigned long b31 = 1ul << 30; pthread_sigmask(0, &b31, &keep);    // blocked until the wait
    ready = 2; int r = sigsuspend(&all); return (void *)(long)(r == -1 && *__errno() == 4);
}
int sigs(void) {
    struct sigact a = { on30, 0, 4, 0 }, b = { on31, 0, 4, 0 };
    sigaction(30, &a, 0); sigaction(31, &b, 0);
    pthread_t t; void *r1 = 0, *r2 = 0;
    pthread_create(&t, 0, spinner, 0); while (ready != 1) sched_yield();
    for (int k = 0; k < 200 && !got30; k++) { if (k % 50 == 0) pthread_kill(t, 30); sched_yield(); }
    pthread_join(t, &r1);
    pthread_create(&t, 0, waiter, 0); while (ready != 2) sched_yield();
    for (volatile int k = 0; k < 100000; k++) ;
    pthread_kill(t, 31); pthread_join(t, &r2);
    return (got30 >= 1) * 10000 + sp_ok * 1000 + si_ok * 100 + (got31 == 1) * 10 + (r2 == (void *)1);
}
// signals that land in the dispatcher (every return and pointer call goes through it): the handler's frame must go
// below the guest's frames now, not below the sp the last call into C left in the context
static volatile int dstop, dready, dgot;
static void ond(int s, void *info, void *uc) { (void)s; (void)info; (void)uc; volatile char big[1024]; for (int k = 0; k < 1024; k++) big[k] = 0x66; dgot++; }
static int __attribute__((noinline)) leaf(int x) { return x * 3 + 1; }
static int (*volatile leafp)(int) = leaf;
static int __attribute__((noinline)) deep(void) {   // a 2 KB frame of canaries, kept while it calls through a pointer
    volatile unsigned can[512]; for (int k = 0; k < 512; k++) can[k] = 0xC0DE0000u + k;
    int acc = 0; while (!dstop) for (int k = 0; k < 1000; k++) acc += leafp(k);
    int bad = 0; for (int k = 0; k < 512; k++) bad += can[k] != 0xC0DE0000u + k;
    return bad + (acc & 0);
}
static void *dthread(void *a) { (void)a; sched_yield(); dready = 1; return (void *)(long)deep(); }   // C called from up here
int dispatch_sigs(void) {
    struct sigact a = { ond, 0, 4, 0 }; sigaction(29, &a, 0);
    pthread_t t; void *r = 0;
    pthread_create(&t, 0, dthread, 0); while (!dready) sched_yield();
    for (int k = 0; k < 400; k++) { pthread_kill(t, 29); for (volatile int j = 0; j < 20000; j++) ; }
    dstop = 1; pthread_join(t, &r);
    return (dgot > 0) * 1000 + (int)(long)r;   // 1000: signals ran, and no canary changed
}
#else
int sigs(void) { return 11111; }
int dispatch_sigs(void) { return 1000; }
#endif
