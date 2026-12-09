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
  if (outpos < outn) outpos += vsnprintf(out + outpos, outn - outpos, fmt, ap);
  va_end(ap);
}
#define CHECK(name, cond) do { total++; int ok_ = (cond); passed += ok_; say("%s %s\n", ok_ ? "PASS" : "FAIL", name); } while (0)

// globals with pointers (relocations), constructors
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
  CHECK("sysconf page size", sysconf(30) >= 4096);
  char pv[92]; __system_property_get("ro.build.version.sdk", pv);
  CHECK("system property", !strcmp(pv, "33"));
  void *self = dlopen("libprobe.so", 0);
  int (*fn)(char *, int) = (int (*)(char *, int))dlsym(self, "lx_probe_run");
  CHECK("dlopen + dlsym of own export", fn == lx_probe_run);
  __android_log_print(4, "probe", "log with args %d %s", 42, "ok");
  say("probe: %d of %d passed\n", passed, total);
  return passed * 1000 + total;
}
