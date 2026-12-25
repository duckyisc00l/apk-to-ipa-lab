// a32 test set 3: calls into the C library (heap, strings, printf), as a 32-bit Android library makes them
typedef unsigned u32; typedef unsigned long size_t; typedef __builtin_va_list va_list;
void *malloc(size_t); void free(void *); void *realloc(void *, size_t); void *calloc(size_t, size_t);
size_t strlen(const char *); int strcmp(const char *, const char *); char *strcpy(char *, const char *);
char *strchr(const char *, int); void *memcpy(void *, const void *, size_t); void *memset(void *, int, size_t);
int snprintf(char *, size_t, const char *, ...); int vsnprintf(char *, size_t, const char *, va_list);
long strtol(const char *, char **, int); double strtod(const char *, char **);
struct node { int v; struct node *next; };
int list(int n) {   // build a list on the heap, sum it, free it
  struct node *h = 0; for (int i = 0; i < n; i++) { struct node *x = malloc(sizeof *x); x->v = i * i; x->next = h; h = x; }
  int s = 0; while (h) { struct node *x = h; s += x->v; h = x->next; free(x); } return s; }
int fmt(char *out, int a, long long b, double d, const char *s) { return snprintf(out, 200, "a=%d b=%lld d=%.3f s=%s hex=%08x c=%c|%5s|%-4d|", a, b, d, s, a, 'Z', s, a); }
static int vf(char *out, const char *f, ...) { va_list ap; __builtin_va_start(ap, f); int n = vsnprintf(out, 100, f, ap); __builtin_va_end(ap); return n; }
int fmt2(char *out, unsigned x) { return vf(out, "%u %x %lu %.2e %s", x, x, (unsigned long)(x / 3), x * 0.5, "end"); }
int grow(int n) {   // realloc a growing buffer
  char *p = 0; int len = 0; for (int i = 0; i < n; i++) { p = realloc(p, len + 3); p[len++] = 'a' + i % 26; p[len] = 0; }
  int r = strlen(p) * 1000 + (strchr(p, 'q') ? (int)(strchr(p, 'q') - p) : -1); free(p); return r; }
int parse(const char *s) { char *e; long v = strtol(s, &e, 0); double d = strtod(e, &e); return (int)v + (int)(d * 100) + (int)strlen(e); }
int zeroes(int n) { int *a = calloc(n, sizeof *a); int s = 0; for (int i = 0; i < n; i++) s += a[i] + 1; free(a); return s; }
