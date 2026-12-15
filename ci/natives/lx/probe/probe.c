// A test library built with Android's NDK, then translated by ci/natives/lx and run on Apple hardware.
// Each check prints one line; lx_probe_run returns how many passed. Uses only compiler headers so it also builds
// without an NDK (for a quick translator check on Linux).
#include <stdarg.h>
#include <stddef.h>
#include <stdint.h>
typedef struct FILE FILE;
extern FILE *stdout __attribute__((weak));
int snprintf(char *, size_t, const char *, ...);
int vsnprintf(char *, size_t, const char *, va_list);
int printf(const char *, ...);
int fprintf(FILE *, const char *, ...);
int sscanf(const char *, const char *, ...);
int strcmp(const char *, const char *);
size_t strlen(const char *);
void *malloc(size_t); void free(void *);
void qsort(void *, size_t, size_t, int (*)(const void *, const void *));
int *__errno(void);
int open(const char *, int, ...);
int close(int);
long write(int, const void *, size_t);
long read(int, void *, size_t);
int unlink(const char *);
typedef long pthread_t;
typedef struct { int32_t s[10]; } pthread_mutex_t;
typedef struct { int32_t s[12]; } pthread_cond_t;
int pthread_create(pthread_t *, const void *, void *(*)(void *), void *);
int pthread_join(pthread_t, void **);
int pthread_mutex_lock(pthread_mutex_t *); int pthread_mutex_unlock(pthread_mutex_t *);
int pthread_cond_wait(pthread_cond_t *, pthread_mutex_t *); int pthread_cond_broadcast(pthread_cond_t *);
int pthread_once(int *, void (*)(void));
int pthread_key_create(int *, void (*)(void *)); int pthread_setspecific(int, const void *); void *pthread_getspecific(int);
struct timespec { long s, ns; };
int clock_gettime(int, struct timespec *);
double sin(double); double pow(double, double);
int __android_log_print(int, const char *, const char *, ...);
long sysconf(int);
int __system_property_get(const char *, char *);
void *dlopen(const char *, int); void *dlsym(void *, const char *);

static char *out; static int outn, outpos, passed, total;
static void say(const char *fmt, ...) {
  va_list ap; va_start(ap, fmt);
  int at = outpos;
  if (outpos < outn) outpos += vsnprintf(out + outpos, outn - outpos, fmt, ap);
  va_end(ap);
  if (outpos > outn) outpos = outn;
  if (outpos > at) write(2, out + at, outpos - at);   // also as it happens, so a crash shows where it stopped
}
#define CHECK(name, cond) do { total++; int ok_ = !!(cond); passed += ok_; say("%s %s\n", ok_ ? "PASS" : "FAIL", name); } while (0)

// globals with pointers (relocations), constructors

// POSIX calls whose numbers or structures differ between Android and iOS (Linux values and layouts below)
struct lsa_in { uint16_t family, port; uint32_t addr; char zero[8]; };
int socket(int, int, int); int bind(int, const void *, uint32_t); int listen(int, int); int connect(int, const void *, uint32_t);
int accept4(int, void *, uint32_t *, int); int getsockname(int, void *, uint32_t *); int setsockopt(int, int, int, const void *, uint32_t);
int getsockopt(int, int, int, void *, uint32_t *); long send(int, const void *, size_t, int); long recv(int, void *, size_t, int);
struct lpollfd { int fd; short events, revents; }; int poll(struct lpollfd *, unsigned long, int);
struct lepev { uint32_t events; uint64_t data; }; int epoll_create1(int); int epoll_ctl(int, int, int, struct lepev *); int epoll_wait(int, struct lepev *, int, int);
struct laddrinfo { int flags, family, socktype, protocol; uint32_t addrlen; void *addr; char *canonname; struct laddrinfo *next; };
int getaddrinfo(const char *, const char *, const struct laddrinfo *, struct laddrinfo **); void freeaddrinfo(struct laddrinfo *);
struct lsigaction { int flags; void *handler; uint64_t mask; void *restorer; };
int sigaction(int, const struct lsigaction *, struct lsigaction *); int raise(int); int sigprocmask(int, const uint64_t *, uint64_t *);
int sem_init(void *, int, unsigned); int sem_post(void *); int sem_wait(void *); int sem_getvalue(void *, int *); int sem_destroy(void *);
char *setlocale(int, const char *); void *newlocale(int, const char *, void *); void freelocale(void *);
long double strtold(const char *, char **);
struct lutsname { char sysname[65], nodename[65], release[65], version[65], machine[65], domainname[65]; }; int uname(struct lutsname *);
int fork(void);
static volatile int got_sig;
static void on_sig(int s) { got_sig = s; }
static int posix_checks(void) {
  int before = passed;
  int ls = socket(2, 1 | 0x80000, 0), one = 1;
  setsockopt(ls, 1, 2, &one, 4);
  struct lsa_in a = { 2, 0, 0x0100007f, {0} };   // 127.0.0.1, any port
  int okb = bind(ls, &a, sizeof a) == 0 && listen(ls, 4) == 0;
  struct lsa_in got = {0}; uint32_t gl = sizeof got; getsockname(ls, &got, &gl);
  CHECK("socket bind/listen/getsockname (Linux address layout)", okb && got.family == 2 && got.port != 0 && gl == 16);
  int c = socket(2, 1, 0); int okc = connect(c, &got, sizeof got) == 0;
  struct lsa_in peer; uint32_t pl = sizeof peer; int s = accept4(ls, &peer, &pl, 0x800);
  int ty = 0; uint32_t tl = 4; getsockopt(c, 1, 3, &ty, &tl);
  long sn = send(c, "hi", 2, 0x4000);
  struct lpollfd pf = { s, 1, 0 }; int pr = poll(&pf, 1, 2000);
  char rb[8] = {0}; long rn = recv(s, rb, sizeof rb, 0);
  CHECK("connect, accept, send, poll, recv over loopback", okc && s >= 0 && peer.family == 2 && ty == 1 && sn == 2 && pr == 1 && (pf.revents & 1) && rn == 2 && rb[0] == 'h');
  int ep = epoll_create1(0x80000);
  struct lepev ev = { 1, 0x1122334455667788ull }; int eok = epoll_ctl(ep, 1, s, &ev) == 0;
  send(c, "x", 1, 0);
  struct lepev out[4] = {{0}}; int en = epoll_wait(ep, out, 4, 2000);
  CHECK("epoll (on kqueue)", eok && en == 1 && out[0].events == 1 && out[0].data == 0x1122334455667788ull);
  close(ep); close(c); close(s); close(ls);
  struct laddrinfo h = { 4, 2, 1, 0, 0, 0, 0, 0 }, *res = 0;   // AI_NUMERICHOST, AF_INET, SOCK_STREAM
  int ge = getaddrinfo("127.0.0.1", "80", &h, &res);
  CHECK("getaddrinfo (Linux addrinfo layout)", ge == 0 && res && res->family == 2 && res->addrlen == 16 &&
        ((struct lsa_in *)res->addr)->family == 2 && ((struct lsa_in *)res->addr)->port == 0x5000);
  if (res) freeaddrinfo(res);
  struct lsigaction sa = { 0, (void *)on_sig, 0, 0 }; int sok = sigaction(10, &sa, 0) == 0;
  raise(10);
  CHECK("sigaction + raise SIGUSR1 (Linux number 10)", sok && got_sig == 10);
  uint64_t blk = 1ull << 11, old = 0, cur = 0; sigprocmask(0, &blk, &old); sigprocmask(0, 0, &cur); sigprocmask(2, &old, 0);
  CHECK("sigprocmask (Linux signal set)", cur & (1ull << 11));
  uint64_t sem[2]; int sv = -1; sem_init(sem, 0, 1); sem_post(sem); sem_wait(sem); sem_getvalue(sem, &sv); sem_destroy(sem);
  CHECK("unnamed semaphore", sv == 1);
  void *lc = newlocale(1, "C.UTF-8", 0);
  CHECK("setlocale and newlocale C.UTF-8", setlocale(6, "C.UTF-8") != 0 && lc != 0); if (lc) freelocale(lc);
  CHECK("strtold (128-bit long double)", (double)strtold("2.75", 0) == 2.75);
  struct lutsname u; uname(&u);
  CHECK("uname says Linux aarch64", !strcmp(u.sysname, "Linux") && !strcmp(u.machine, "aarch64"));
  CHECK("fork refused with ENOSYS (38)", fork() == -1 && *__errno() == 38);
  return passed - before;
}


// EGL and OpenGL ES (Android's libEGL/libGLESv2): a GPU context and a drawn pixel where the device has OpenGL ES
void *eglGetDisplay(void *); unsigned eglInitialize(void *, int *, int *); unsigned eglChooseConfig(void *, const int *, void **, int, int *);
unsigned eglGetConfigAttrib(void *, void *, int, int *); void *eglCreateContext(void *, void *, void *, const int *);
void *eglCreatePbufferSurface(void *, void *, const int *); unsigned eglMakeCurrent(void *, void *, void *, void *);
void *eglGetProcAddress(const char *); unsigned eglDestroySurface(void *, void *); unsigned eglDestroyContext(void *, void *);
void glClearColor(float, float, float, float); void glClear(unsigned); void glReadPixels(int, int, int, int, unsigned, unsigned, void *);
void glBindFramebuffer(unsigned, unsigned); void glGetIntegerv(unsigned, int *); const unsigned char *glGetString(unsigned);
static int egl_checks(void) {
  int before = passed;
  void *d = eglGetDisplay(0); int maj = 0, min = 0;
  CHECK("EGL display and version", d && eglInitialize(d, &maj, &min) && maj == 1 && min >= 4);
  static const int want[] = { 0x3040, 4, 0x3025, 24, 0x3026, 8, 0x3038 };   // ES2, depth 24, stencil 8
  void *cfg = 0; int n = 0, depth = 0; eglChooseConfig(d, want, &cfg, 1, &n); eglGetConfigAttrib(d, cfg, 0x3025, &depth);
  CHECK("EGL config with depth and stencil", n == 1 && depth >= 24);
  CHECK("eglGetProcAddress finds GL functions", eglGetProcAddress("glClear") != 0 && eglGetProcAddress("eglSwapBuffers") != 0);
  static const int es2[] = { 0x3098, 2, 0x3038 }, pb[] = { 0x3057, 4, 0x3056, 4, 0x3038 };
  void *ctx = eglCreateContext(d, cfg, 0, es2);
  if (!ctx) { say("SKIP GL drawing (no OpenGL ES on this machine)\n"); return passed - before; }
  void *s = eglCreatePbufferSurface(d, cfg, pb);
  int cur = eglMakeCurrent(d, s, s, ctx);
  glBindFramebuffer(0x8D40, 0);
  glClearColor(1.0f, 0.0f, 0.0f, 1.0f); glClear(0x4000);
  unsigned char px[4] = {0}; glReadPixels(1, 1, 1, 1, 0x1908, 0x1401, px);
  int fb = -1; glGetIntegerv(0x8CA6, &fb);
  const unsigned char *ver = glGetString(0x1F02);
  if (ver) say("GL: %s\n", (const char *)ver);
  CHECK("OpenGL ES draws into an EGL surface", cur && px[0] == 255 && px[1] == 0 && px[3] == 255 && fb == 0);
  eglMakeCurrent(d, 0, 0, 0); eglDestroySurface(d, s); eglDestroyContext(d, ctx);
  return passed - before;
}


// Android's event loop and the descriptors it waits on (Flutter's message loop is built from these)
void *ALooper_prepare(int); int ALooper_addFd(void *, int, int, int, int (*)(int, int, void *), void *);
int ALooper_pollOnce(int, int *, int *, void **); void ALooper_wake(void *);
int timerfd_create(int, int); struct lits { struct timespec iv, v; }; int timerfd_settime(int, int, const struct lits *, struct lits *);
int eventfd(unsigned, int); int eventfd_write(int, uint64_t); int eventfd_read(int, uint64_t *);
unsigned long crc32(unsigned long, const unsigned char *, unsigned);
void *mmap(void *, size_t, int, int, int, long); void *mremap(void *, size_t, size_t, int, ...);
void *AConfiguration_new(void); void AConfiguration_fromAssetManager(void *, void *); int AConfiguration_getDensity(void *);
void AConfiguration_getLanguage(void *, char *); int AConfiguration_getScreenWidthDp(void *); void AConfiguration_delete(void *);
static int cb_hits, cb_fd;
static int on_ready(int fd, int ev, void *data) { (void)ev; cb_hits += (int)(long)data; cb_fd = fd; uint64_t v; long n = read(fd, &v, 8); (void)n; return 1; }
static int loop_checks(void) {
  int before = passed;
  void *l = ALooper_prepare(0);
  int tf = timerfd_create(1, 0x800 | 0x80000);
  struct lits its = { {0, 0}, {0, 20000000} };   // fires once after 20 ms
  int ok = l && tf >= 0 && timerfd_settime(tf, 0, &its, 0) == 0 && ALooper_addFd(l, tf, 0, 1, on_ready, (void *)1L) == 1;
  struct timespec a, b; clock_gettime(1, &a);
  int r = ALooper_pollOnce(2000, 0, 0, 0); clock_gettime(1, &b);
  long ms = (b.s - a.s) * 1000 + (b.ns - a.ns) / 1000000;
  CHECK("ALooper wakes for a timerfd (20 ms timer)", ok && r == -2 && cb_hits == 1 && cb_fd == tf && ms >= 15 && ms < 500);
  say("timerfd fired after %ld ms\n", ms);
  int ef = eventfd(0, 0x800); uint64_t got = 0;
  int id = 0, oev = 0; ALooper_addFd(l, ef, 7, 1, 0, 0); eventfd_write(ef, 3); eventfd_write(ef, 4);
  int r2 = ALooper_pollOnce(1000, &id, &oev, 0); eventfd_read(ef, &got);
  CHECK("eventfd counter through ALooper (ident 7)", r2 == 7 && id == ef && (oev & 1) && got == 7);
  ALooper_wake(l); CHECK("ALooper_wake", ALooper_pollOnce(1000, 0, 0, 0) == -1);
  CHECK("zlib crc32", crc32(0, (const unsigned char *)"hello", 5) == 0x3610a686);
  char *m = mmap(0, 16384, 3, 0x22, -1, 0); m[100] = 42;
  char *m2 = mremap(m, 16384, 65536, 1); CHECK("mremap grows a mapping", m2 != (void *)-1 && m2[100] == 42);
  return passed - before;
}

// OpenSL ES (Android's C audio API, used by Godot, Unity and SDL): an engine, an output mix and a PCM player fed
// through a buffer queue, as games set it up. Two 10 ms buffers of silence must come back through the callback.
extern const void *SL_IID_ENGINE, *SL_IID_PLAY, *SL_IID_ANDROIDSIMPLEBUFFERQUEUE, *SL_IID_VOLUME;
int slCreateEngine(void ***, unsigned, const void *, unsigned, const void *const *, const unsigned *);
#define SLM(itf, i, T) ((T)(*(void *const **)(itf))[i])
typedef int (*sl_realize)(void *, int); typedef int (*sl_getitf)(void *, const void *, void *); typedef void (*sl_destroy)(void *);
int nanosleep(const struct timespec *, struct timespec *);
static volatile int sl_done;
static void sl_cb(void *bq, void *ctx) { (void)bq; (void)ctx; sl_done++; }
static int sles_checks(void) {
  int before = passed;
  void **eng = 0, **eitf = 0, **mix = 0, **pl = 0, **play = 0, **bq = 0, **vol = 0;
  int r = slCreateEngine(&eng, 0, 0, 0, 0, 0);
  int ok = r == 0 && SLM(eng, 0, sl_realize)(eng, 0) == 0 && SLM(eng, 3, sl_getitf)(eng, SL_IID_ENGINE, &eitf) == 0;
  ok = ok && SLM(eitf, 7, int (*)(void *, void ***, unsigned, const void *, const unsigned *))(eitf, &mix, 0, 0, 0) == 0 && SLM(mix, 0, sl_realize)(mix, 0) == 0;
  CHECK("OpenSL ES engine and output mix", ok);
  unsigned loc[2] = { 0x800007BD, 2 };                        // Android simple buffer queue, 2 buffers
  unsigned pcm[7] = { 2, 2, 44100000, 16, 16, 3, 2 };          // PCM, stereo, 44.1 kHz, 16-bit, little-endian
  const void *src[2] = { loc, pcm }; struct { unsigned type; void *mix; } outloc = { 4, mix }; const void *snk[2] = { &outloc, 0 };
  const void *ids[2] = { SL_IID_ANDROIDSIMPLEBUFFERQUEUE, SL_IID_VOLUME }; const unsigned req[2] = { 1, 1 };
  int pr = ok ? SLM(eitf, 2, int (*)(void *, void ***, const void *const *, const void *const *, unsigned, const void *const *, const unsigned *))(eitf, &pl, src, snk, 2, ids, req) : -1;
  int rr = pr == 0 ? SLM(pl, 0, sl_realize)(pl, 0) : -1;
  if (rr == 4) { say("SKIP OpenSL ES playback (no audio output on this machine)\n"); return passed - before; }
  ok = pr == 0 && rr == 0 && SLM(pl, 3, sl_getitf)(pl, SL_IID_PLAY, &play) == 0 && SLM(pl, 3, sl_getitf)(pl, SL_IID_ANDROIDSIMPLEBUFFERQUEUE, &bq) == 0 &&
       SLM(pl, 3, sl_getitf)(pl, SL_IID_VOLUME, &vol) == 0;
  ok = ok && SLM(bq, 3, int (*)(void *, void (*)(void *, void *), void *))(bq, sl_cb, 0) == 0 && SLM(vol, 0, int (*)(void *, short))(vol, -600) == 0;
  static short silence[2][882];
  ok = ok && SLM(play, 0, int (*)(void *, unsigned))(play, 3) == 0;
  for (int i = 0; ok && i < 2; i++) ok = SLM(bq, 0, int (*)(void *, const void *, unsigned))(bq, silence[i], sizeof silence[i]) == 0;
  struct timespec a, b; clock_gettime(1, &a);
  for (int i = 0; i < 200 && sl_done < 2; i++) { struct timespec t = { 0, 5000000 }; nanosleep(&t, 0); }
  clock_gettime(1, &b);
  long ms = (b.s - a.s) * 1000 + (b.ns - a.ns) / 1000000;
  say("OpenSL ES: %d buffers played in %ld ms\n", sl_done, ms);
  CHECK("OpenSL ES player plays queued PCM and calls back", ok && sl_done >= 2);
  SLM(play, 0, int (*)(void *, unsigned))(play, 1);
  SLM(pl, 6, sl_destroy)(pl); SLM(mix, 6, sl_destroy)(mix); SLM(eng, 6, sl_destroy)(eng);
  return passed - before;
}

// AAudio (Android 8+ audio, and Oboe's first choice): an output stream whose data callback the system calls for frames
#define W_ __attribute__((weak))   // libaaudio exists from Android 8 (API 26); the API 24 build leaves these unbound
W_ int AAudio_createStreamBuilder(void **); W_ void AAudioStreamBuilder_setFormat(void *, int); W_ void AAudioStreamBuilder_setChannelCount(void *, int);
W_ void AAudioStreamBuilder_setSampleRate(void *, int); W_ void AAudioStreamBuilder_setPerformanceMode(void *, int);
W_ void AAudioStreamBuilder_setDataCallback(void *, int (*)(void *, void *, void *, int), void *); W_ int AAudioStreamBuilder_openStream(void *, void **);
W_ int AAudioStreamBuilder_delete(void *); W_ int AAudioStream_requestStart(void *); W_ int AAudioStream_requestStop(void *); W_ int AAudioStream_close(void *);
W_ int AAudioStream_getFramesPerBurst(void *); W_ long long AAudioStream_getFramesRead(void *);
static volatile int aa_calls, aa_frames;
static int aa_cb(void *st, void *u, void *data, int n) { (void)st; (void)u; float *f = data; for (int i = 0; i < n * 2; i++) f[i] = 0; aa_calls++; aa_frames += n; return 0; }
static int aaudio_checks(void) {
  int before = passed;
  void *b = 0, *st = 0;
  if (!AAudio_createStreamBuilder) { say("SKIP AAudio (not in this Android version)\n"); return 0; }
  int ok = AAudio_createStreamBuilder(&b) == 0;
  AAudioStreamBuilder_setFormat(b, 2); AAudioStreamBuilder_setChannelCount(b, 2); AAudioStreamBuilder_setSampleRate(b, 48000);
  AAudioStreamBuilder_setPerformanceMode(b, 12); AAudioStreamBuilder_setDataCallback(b, aa_cb, 0);
  int r = ok ? AAudioStreamBuilder_openStream(b, &st) : -1; AAudioStreamBuilder_delete(b);
  if (r == -889) { say("SKIP AAudio playback (no audio output on this machine)\n"); return passed - before; }
  CHECK("AAudio low-latency output stream opens", r == 0 && st && AAudioStream_getFramesPerBurst(st) > 0);
  if (r) return passed - before;
  int sr = AAudioStream_requestStart(st);
  for (int i = 0; i < 200 && aa_calls < 6; i++) { struct timespec t = { 0, 5000000 }; nanosleep(&t, 0); }
  say("AAudio: %d callbacks, %d frames, burst %d frames\n", aa_calls, aa_frames, AAudioStream_getFramesPerBurst(st));
  CHECK("AAudio data callback keeps asking for frames", sr == 0 && aa_calls >= 6);
  AAudioStream_requestStop(st); AAudioStream_close(st);
  return passed - before;
}

// Sensors (android/sensor.h) on CoreMotion: the list, a queue on an ALooper and turning the accelerometer on.
// Macs and the simulator have no motion hardware, so this checks the plumbing, not readings.
int ASensorManager_getSensorList(void *, const void *const **); void *ASensorManager_getInstance(void);
const void *ASensorManager_getDefaultSensor(void *, int); const char *ASensor_getName(const void *); int ASensor_getType(const void *);
void *ASensorManager_createEventQueue(void *, void *, int, void *, void *); int ASensorEventQueue_enableSensor(void *, const void *);
int ASensorEventQueue_setEventRate(void *, const void *, int); int ASensorEventQueue_disableSensor(void *, const void *);
long ASensorEventQueue_getEvents(void *, void *, unsigned long); int ASensorManager_destroyEventQueue(void *, void *);
static int sensor_checks(void) {
  int before = passed;
  void *m = ASensorManager_getInstance(); const void *const *l = 0; int n = ASensorManager_getSensorList(m, &l);
  const void *acc = ASensorManager_getDefaultSensor(m, 1);
  CHECK("sensor list has accelerometer, gyroscope, rotation vector", n >= 3 && acc && ASensor_getType(acc) == 1 && ASensorManager_getDefaultSensor(m, 4) && ASensorManager_getDefaultSensor(m, 11));
  void *q = ASensorManager_createEventQueue(m, ALooper_prepare(0), 3, 0, 0);
  int en = q ? ASensorEventQueue_enableSensor(q, acc) : -1, rt = q ? ASensorEventQueue_setEventRate(q, acc, 20000) : -1;
  struct timespec t = { 0, 100000000 }; nanosleep(&t, 0);
  char ev[104 * 8]; long got = q ? ASensorEventQueue_getEvents(q, ev, 8) : -1;
  say("sensors: %d listed, %ld accelerometer events in 100 ms (none expected without motion hardware)\n", n, got);
  CHECK("sensor event queue on an ALooper, accelerometer on at 50 Hz", q && en == 0 && rt == 0 && got >= 0);
  if (q) { ASensorEventQueue_disableSensor(q, acc); ASensorManager_destroyEventQueue(m, q); }
  return passed - before;
}

static const char *names[] = { "alpha", "beta", "gamma" };
static int ctor_ran;
__attribute__((constructor)) static void ctor(void) { ctor_ran = 41; ctor_ran++; }
static int (*fnptr)(int) ;
static int twice(int x) { return 2 * x; }
static int big_bss[100000];

// thread-local storage (emutls on old API levels, ELF TLS on 29+)
static __thread int tls_counter = 7;
static __thread char tls_buf[64];

static pthread_mutex_t mu; static pthread_cond_t cv; static int ready, sum;
static void *worker(void *arg) {
  int id = (int)(intptr_t)arg;
  tls_counter += id;                     // each thread has its own copy (starts at 7)
  int mine = tls_counter;
  pthread_mutex_lock(&mu);
  while (!ready) pthread_cond_wait(&cv, &mu);
  sum += mine;
  pthread_mutex_unlock(&mu);
  return (void *)(intptr_t)mine;
}
static int once_hits; static int once_flag;
static void once_fn(void) { once_hits++; }
static int cmp_int(const void *a, const void *b) { return *(const int *)a - *(const int *)b; }
static int deep(int n) { char pad[48]; pad[n % 48] = (char)n; return n ? deep(n - 1) + pad[n % 48] - (char)n : 0; }

int lx_probe_run(char *o, int n) {
  out = o; outn = n; outpos = passed = total = 0;
  char b[256];
  CHECK("constructor ran", ctor_ran == 42);
  CHECK("pointer table (relocations)", !strcmp(names[1], "beta") && strlen(names[2]) == 5);
  fnptr = twice; CHECK("function pointer", fnptr(21) == 42);
  big_bss[99999] = 5; CHECK("large zeroed data", big_bss[12345] == 0 && big_bss[99999] == 5);
  snprintf(b, sizeof b, "%d %s %.2f %lld %x %c %5.1f|%-4d|%%", -3, "str", 3.14159, 1234567890123LL, 255, 'Z', 2.5, 7);
  CHECK("printf mixed arguments", !strcmp(b, "-3 str 3.14 1234567890123 ff Z   2.5|7   |%"));
  snprintf(b, sizeof b, "%d %d %d %d %d %d %d %d %d %d %f %f %f %f %f %f %f %f %f %s", 1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
           1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0, 8.0, 9.5, "end");
  CHECK("printf many arguments (stack)", !strcmp(b, "1 2 3 4 5 6 7 8 9 10 1.000000 2.000000 3.000000 4.000000 5.000000 6.000000 7.000000 8.000000 9.500000 end"));
  snprintf(b, sizeof b, "%*d|%.*s", 5, 42, 3, "abcdef");
  CHECK("printf star width", !strcmp(b, "   42|abc"));
  int x = 0, y = 0; char w[16];
  int got = sscanf("12 abc 34", "%d %15s %d", &x, w, &y);
  CHECK("sscanf", got == 3 && x == 12 && y == 34 && !strcmp(w, "abc"));
  CHECK("stack protector (deep calls)", deep(40) == 0);
  CHECK("thread-local initial value", tls_counter == 7);
  tls_counter = 100; tls_buf[3] = 'q';
  pthread_t t[4];
  for (int i = 0; i < 4; i++) pthread_create(&t[i], 0, worker, (void *)(intptr_t)(i + 1));
  pthread_mutex_lock(&mu); ready = 1; pthread_cond_broadcast(&cv); pthread_mutex_unlock(&mu);
  int rsum = 0; for (int i = 0; i < 4; i++) { void *r; pthread_join(t[i], &r); rsum += (int)(intptr_t)r; }
  CHECK("threads, mutex, condition variable", sum == 8 + 9 + 10 + 11 && rsum == sum);
  CHECK("thread-local stays per thread", tls_counter == 100 && tls_buf[3] == 'q');
  pthread_once(&once_flag, once_fn); pthread_once(&once_flag, once_fn);
  CHECK("pthread_once", once_hits == 1);
  int key; pthread_key_create(&key, 0); pthread_setspecific(key, (void *)0x1234);
  CHECK("thread-specific key", pthread_getspecific(key) == (void *)0x1234);
  int arr[] = { 5, 3, 9, 1, 7 }; qsort(arr, 5, sizeof *arr, cmp_int);
  CHECK("qsort calls back into translated code", arr[0] == 1 && arr[4] == 9);
  int fd = open("/nonexistent/lx", 0);
  CHECK("errno after failed open (ENOENT = 2)", fd == -1 && *__errno() == 2);
  fd = open("/tmp/lx_probe.txt", 0x40 | 0x200 | 2, 0644);   // O_CREAT|O_TRUNC|O_RDWR in Android numbers
  int okw = fd >= 0 && write(fd, "hello", 5) == 5; close(fd);
  fd = open("/tmp/lx_probe.txt", 0); char rb[8] = {0}; int okr = read(fd, rb, 8) == 5; close(fd); unlink("/tmp/lx_probe.txt");
  CHECK("file write and read back", okw && okr && !strcmp(rb, "hello"));
  struct timespec a, c; clock_gettime(1, &a); for (volatile int i = 0; i < 100000; i++) {} clock_gettime(1, &c);
  CHECK("monotonic clock", a.s > 0 && (c.s > a.s || (c.s == a.s && c.ns >= a.ns)));
  CHECK("math library", sin(0.0) == 0.0 && pow(2.0, 10.0) == 1024.0);
  char *m = malloc(1 << 20); m[(1 << 20) - 1] = 9; CHECK("malloc 1 MB", m[(1 << 20) - 1] == 9); free(m);
  CHECK("sysconf page size", sysconf(0x27) >= 4096);  // bionic numbers _SC_PAGESIZE 0x27
  char pv[92]; __system_property_get("ro.build.version.sdk", pv);
  CHECK("system property", !strcmp(pv, "33"));
  void *self = dlopen("libprobe.so", 0);
  int (*fn)(char *, int) = (int (*)(char *, int))dlsym(self, "lx_probe_run");
  CHECK("dlopen + dlsym of own export", fn == lx_probe_run);
  posix_checks();
  egl_checks();
  loop_checks();
  sles_checks();
  aaudio_checks();
  sensor_checks();
  __android_log_print(4, "probe", "log with args %d %s", 42, "ok");
  say("probe: %d of %d passed\n", passed, total);
  return passed * 1000 + total;
}

// ---------- JNI: the library calls the Java runtime (here a fake one in host.c) through its JNIEnv ----------
#define JF(env, i, T) ((T)((*(void ***)(env))[i]))
static int native_add(void *env, void *thiz, int a, int b) {    // registered with RegisterNatives
  (void)thiz; int v = JF(env, 4, int (*)(void *))(env);          // GetVersion through the env it was given
  return a + b + (v == 0x10006 ? 1000 : 0);
}
int JNI_OnLoad(void *vm, void *reserved) {
  (void)reserved; void *env = 0;
  if (((int (*)(void *, void **, int))((*(void ***)vm)[6]))(vm, &env, 0x10006)) return -1;   // GetEnv
  void *cls = JF(env, 6, void *(*)(void *, const char *))(env, "lab/Probe");                // FindClass
  struct { const char *n, *s; void *f; } m[] = { { "add", "(II)I", (void *)native_add } };
  if (JF(env, 215, int (*)(void *, void *, void *, int))(env, cls, m, 1)) return -1;        // RegisterNatives
  return 0x10006;
}
static double call_double_v(void *env, void *obj, void *mid, ...) {   // the library's own varargs -> CallDoubleMethodV
  va_list ap; va_start(ap, mid); double d = JF(env, 59, double (*)(void *, void *, void *, va_list))(env, obj, mid, ap); va_end(ap); return d;
}
int Java_lab_Probe_run(void *env, void *thiz, char *o, int n) {
  out = o; outn = n; outpos = passed = total = 0;
  void *cls = JF(env, 6, void *(*)(void *, const char *))(env, "lab/Probe");
  void *mix = JF(env, 33, void *(*)(void *, void *, const char *, const char *))(env, cls, "mix", "(IFJDLjava/lang/String;ZB)I");
  int r = JF(env, 49, int (*)(void *, void *, void *, ...))(env, thiz, mix, 7, 1.5f, 1LL << 40, 2.25, "s", 1, -3);   // CallIntMethod
  CHECK("JNI CallIntMethod with mixed arguments", r == 77);
  void *half = JF(env, 33, void *(*)(void *, void *, const char *, const char *))(env, cls, "half", "(D)D");
  CHECK("JNI CallDoubleMethodV (va_list)", call_double_v(env, thiz, half, 5.0) == 2.5);
  void *st = JF(env, 113, void *(*)(void *, void *, const char *, const char *))(env, cls, "note", "(Ljava/lang/String;I)V");
  JF(env, 141, void (*)(void *, void *, void *, ...))(env, cls, st, "hi", 9);                                     // CallStaticVoidMethod
  void *ctor = JF(env, 33, void *(*)(void *, void *, const char *, const char *))(env, cls, "<init>", "(J)V");
  void *obj = JF(env, 28, void *(*)(void *, void *, void *, ...))(env, cls, ctor, 123456789012LL);                // NewObject
  CHECK("JNI NewObject with a long", obj == (void *)(intptr_t)123456789012LL);
  void *vm = 0; JF(env, 219, int (*)(void *, void **))(env, &vm);                                                // GetJavaVM
  void *env2 = 0; ((int (*)(void *, void **, int))((*(void ***)vm)[6]))(vm, &env2, 0x10006);
  CHECK("JNI GetJavaVM -> GetEnv gives the same env", env2 == env);
  say("probe jni: %d of %d passed\n", passed, total);
  return passed * 1000 + total;
}
