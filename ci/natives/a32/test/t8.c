// a32 test set 8: dlopen/dlsym between recompiled libraries and into system libraries, dladdr, dl_iterate_phdr
void *dlopen(const char *, int); void *dlsym(void *, const char *); const char *dlerror(void); int dlclose(void *);
typedef struct { const char *fname; void *fbase; const char *sname; void *saddr; } Dl_info; int dladdr(const void *, Dl_info *);
struct phi { unsigned addr; const char *name; const void *phdr; unsigned short phnum; };
int dl_iterate_phdr(int (*)(struct phi *, unsigned, void *), void *);
int strcmp(const char *, const char *);
int other_lib(void) {
    void *h = dlopen("libt8b.so", 0); if (!h) return -1;
    int (*f)(int) = (int (*)(int))dlsym(h, "b_func"); int *v = (int *)dlsym(h, "b_value");
    if (!f || !v) return -2;
    *v = 100; return f(5);                                // 115
}
int system_lib(void) {
    void *h = dlopen("libm.so", 0); if (!h) return -1;
    double (*sq)(double) = (double (*)(double))dlsym(h, "sqrt"); if (!sq) return -2;
    int r = (int)sq(144.0);
    int bad = dlsym(h, "no_such_function") == 0 && dlerror() != 0;
    return r * 10 + bad;                                  // 121
}
int missing_lib(void) { return dlopen("libnothere.so", 0) == 0 && dlerror() != 0; }
int addr_info(void) {
    Dl_info i; if (!dladdr((void *)other_lib, &i)) return -1;
    const char *n = i.fname; int ok = 0; for (const char *p = n; *p; p++) if (!strcmp(p, "libt8.so")) ok = 1;
    return ok * 10 + (i.sname && !strcmp(i.sname, "other_lib"));   // 11
}
static int count_cb(struct phi *i, unsigned sz, void *d) { (*(int *)d) += 1 + (i->phnum > 2) * 10; return 0; }
int phdrs(void) { int n = 0; dl_iterate_phdr(count_cb, &n); return n; }   // 22: two libraries with their headers
// constructors (.init_array), run by a32_run_inits as the Android linker would
static int a_inits;
__attribute__((constructor)) static void a_init1(void) { a_inits += 2; }
__attribute__((constructor(101))) static void a_init0(void) { a_inits *= 5; a_inits += 1; }
int inits(void) { return a_inits; }
int mono_start(void) {
    void *h = dlopen("libt8b.so", 0); if (!h) return -1;
    int (*init)(const char *, const char *) = (int (*)(const char *, const char *))dlsym(h, "mono_jit_init_version");
    return init ? init("Unity Root Domain", "v4.0.30319") : -2;
}
