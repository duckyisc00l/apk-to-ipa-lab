// a32 test set 7 (guest side): system functions: threads, locks, conditions, once, thread keys, files and
// directories, stat, time structs, setjmp/longjmp, qsort with a guest comparison, mmap, strtok_r, getenv.
// No headers here (no NDK on the test machine): the declarations follow bionic's 32-bit types.
typedef unsigned u32; typedef int pthread_t; typedef struct { int v; } mtx; typedef struct { int v; } cnd;
int pthread_create(pthread_t *, const void *, void *(*)(void *), void *); int pthread_join(pthread_t, void **);
int pthread_mutex_lock(mtx *); int pthread_mutex_unlock(mtx *); int pthread_cond_wait(cnd *, mtx *);
int pthread_cond_broadcast(cnd *); int pthread_once(int *, void (*)(void)); int pthread_key_create(u32 *, void (*)(void *));
int pthread_setspecific(u32, const void *); void *pthread_getspecific(u32); pthread_t pthread_self(void);
void *fopen(const char *, const char *); int fclose(void *); int fprintf(void *, const char *, ...); char *fgets(char *, int, void *);
int fputs(const char *, void *); long ftell(void *); int fseek(void *, long, int);
int stat(const char *, void *); void *opendir(const char *); void *readdir(void *); int closedir(void *); int unlink(const char *);
int mkdir(const char *, unsigned); int rmdir(const char *);
struct tm { int sec, min, hour, mday, mon, year, wday, yday, isdst; long gmtoff; const char *zone; };
struct tm *gmtime_r(const long *, struct tm *); long mktime(struct tm *);
int setjmp(int *); void longjmp(int *, int); void qsort(void *, unsigned, unsigned, int (*)(const void *, const void *));
void *mmap(void *, unsigned, int, int, int, long); char *strtok_r(char *, const char *, char **); char *getenv(const char *);
int strcmp(const char *, const char *); unsigned strlen(const char *);
static mtx m; static cnd cv; static int counter, go, once_count;
static void *worker(void *arg) {
    pthread_mutex_lock(&m);
    while (!go) pthread_cond_wait(&cv, &m);
    for (int i = 0; i < 1000; i++) counter += (int)(long)arg;
    pthread_mutex_unlock(&m);
    return (void *)((long)arg * 2);
}
int threads(void) {                                   // 4 threads wait for a broadcast, then add under the lock
    pthread_t t[4];
    for (int i = 0; i < 4; i++) if (pthread_create(&t[i], 0, worker, (void *)(long)(i + 1))) return -1;
    pthread_mutex_lock(&m); go = 1; pthread_cond_broadcast(&cv); pthread_mutex_unlock(&m);
    int sum = 0;
    for (int i = 0; i < 4; i++) { void *r; pthread_join(t[i], &r); sum += (int)(long)r; }
    return counter * 100 + sum;                       // 10000 * 100 + 20
}
static void once_fn(void) { once_count++; }
int once(void) { static int o; pthread_once(&o, once_fn); pthread_once(&o, once_fn); return once_count; }
static u32 key; static int dtor_ran;
static void dtor(void *v) { dtor_ran += (int)(long)v; }
static void *keyw(void *a) { pthread_setspecific(key, a); return pthread_getspecific(key); }
int keys(void) {
    pthread_key_create(&key, dtor);
    pthread_t t; void *r; pthread_create(&t, 0, keyw, (void *)7); pthread_join(t, &r);
    return (int)(long)r * 10 + dtor_ran;              // 77
}
int files(const char *dir) {                          // write, read back, stat, list
    char path[256]; unsigned n = 0; while (dir[n]) { path[n] = dir[n]; n++; }
    const char *nm = "/a32_t7.txt"; for (int i = 0; nm[i]; i++) path[n++] = nm[i]; path[n] = 0;
    void *f = fopen(path, "w"); if (!f) return -1;
    fprintf(f, "line %d %s\n", 42, "ok"); fputs("second\n", f); fclose(f);
    f = fopen(path, "r"); if (!f) return -2;
    char buf[64]; fgets(buf, 64, f); int ok1 = !strcmp(buf, "line 42 ok\n"); fgets(buf, 64, f); int ok2 = !strcmp(buf, "second\n");
    fseek(f, 0, 2); long sz = ftell(f); fclose(f);
    unsigned char st[104]; if (stat(path, st)) return -3;
    long long size; __builtin_memcpy(&size, st + 48, 8);
    int found = 0; void *d = opendir(dir);
    if (d) { void *e; while ((e = readdir(d))) if (!strcmp((char *)e + 19, "a32_t7.txt")) found = 1; closedir(d); }
    unlink(path);
    return ok1 + ok2 * 10 + (sz == 18) * 100 + (size == 18) * 1000 + found * 10000;   // 11111
}
int times(void) {
    long t = 1700000000; struct tm r; gmtime_r(&t, &r);
    return r.year * 10000 + (r.mon + 1) * 100 + r.mday;   // 1231114 (2023-11-14)
}
static int jb[64];
static int deep(int n) { if (n == 0) longjmp(jb, 33); return deep(n - 1) + 1; }
int jumps(void) { int r = setjmp(jb); if (r) return r + 100; deep(5); return -1; }   // 133
static int cmp(const void *a, const void *b) { return *(const int *)a - *(const int *)b; }
int sorts(void) {
    int v[9] = {5, 3, 9, 1, 7, 2, 8, 6, 4}; qsort(v, 9, 4, cmp);
    int r = 0; for (int i = 0; i < 9; i++) r = r * 10 + v[i]; return r;   // 123456789
}
int maps(void) {
    int *p = mmap(0, 100000, 3, 0x22, -1, 0); if ((long)p == -1) return -1;
    int z = 0; for (int i = 0; i < 25000; i++) z |= p[i];
    p[24999] = 5; return z * 1000 + p[24999] + (((u32)p & 4095) == 0) * 10;   // 15
}
int tokens(void) {
    char s[] = "a,bb,,ccc"; char *save; int n = 0, len = 0;
    for (char *t = strtok_r(s, ",", &save); t; t = strtok_r(0, ",", &save)) { n++; len += strlen(t); }
    return n * 10 + len;                                // 36
}
int env(void) { char *h = getenv("A32_TEST_VAR"); return h && !strcmp(h, "yes") ? 1 : 0; }
