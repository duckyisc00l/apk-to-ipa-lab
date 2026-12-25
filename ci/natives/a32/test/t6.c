// a32 test set 6 (guest side): JNI from 32-bit code. JNI_OnLoad finds a class and registers natives; the natives
// take ints, longs, floats, doubles (some on the stack), strings and arrays, and call back into "Java".
typedef void *jobject; typedef unsigned jmid; typedef long long i64;
#define FN(e, i, T) ((T)((*(void ***)(e))[i]))
#define VMFN(v, i, T) ((T)((*(void ***)(v))[i]))
static void *gcls;
static int add(void *env, void *cls, int a, int b) { return a + b + (cls == 0 ? 1000 : 0); }
static double mix(void *env, void *cls, int a, double d, float f, i64 j, int b, int c, int e, int g, int h, int k, double d2, float f2) {
    return a + d * 2 + f * 3 + (double)(j >> 20) + b * 10 + c * 100 + e * 1000 + g * 10000 + h + k + d2 + f2;
}
static float half(void *env, void *cls, float x) { return x * 0.5f; }
static i64 lng(void *env, void *cls, int a, i64 b) { return b * 3 + a; }
static void *greet(void *env, void *cls, void *s) {
    const char *p = FN(env, 169, const char *(*)(void *, void *, unsigned char *))(env, s, 0);
    char buf[64] = "Hello, "; int n = 7;
    for (const char *q = p; *q && n < 60; q++) buf[n++] = *q;
    buf[n++] = '!'; buf[n] = 0;
    FN(env, 170, void (*)(void *, void *, const char *))(env, s, p);
    return FN(env, 167, void *(*)(void *, const char *))(env, buf);
}
static int callback(void *env, void *obj, int x) {
    void *cls = FN(env, 31, void *(*)(void *, void *))(env, obj);
    jmid m = FN(env, 33, jmid (*)(void *, void *, const char *, const char *))(env, cls, "twice", "(IJDF)I");
    int a = FN(env, 49, int (*)(void *, void *, jmid, ...))(env, obj, m, x, (i64)x << 33, 1.5, 2.25f);   // variadic
    jmid sm = FN(env, 113, jmid (*)(void *, void *, const char *, const char *))(env, gcls, "stat", "(II)I");
    union { int i; i64 j; double d; void *l; } av[2]; av[0].j = 0; av[1].j = 0; av[0].i = x; av[1].i = 7;
    int b = FN(env, 131, int (*)(void *, void *, jmid, void *))(env, gcls, sm, av);                     // jvalue array
    return a * 1000 + b;
}
static int sumarr(void *env, void *cls, void *arr) {
    int n = FN(env, 171, int (*)(void *, void *))(env, arr);
    int *e = FN(env, 187, int *(*)(void *, void *, unsigned char *))(env, arr, 0);
    int s = 0;
    for (int i = 0; i < n; i++) s += e[i];
    e[0] = 99;
    FN(env, 195, void (*)(void *, void *, int *, int))(env, arr, e, 0);
    return s;
}
static struct { const char *name, *sig; void *fn; } methods[] = {
    {"add", "(II)I", add}, {"mix", "(IDFJIIIIIIDF)D", mix}, {"half", "(F)F", half}, {"lng", "(IJ)J", lng},
    {"greet", "(Ljava/lang/String;)Ljava/lang/String;", greet}, {"callback", "(I)I", callback}, {"sumarr", "([I)I", sumarr},
};
int JNI_OnLoad(void *vm, void *reserved) {
    void *env = 0;
    if (VMFN(vm, 6, int (*)(void *, void **, int))(vm, &env, 0x10006)) return -1;
    void *cls = FN(env, 6, void *(*)(void *, const char *))(env, "lab/Test");
    gcls = FN(env, 21, void *(*)(void *, void *))(env, cls);                 // global ref, kept past this call
    if (FN(env, 215, int (*)(void *, void *, void *, int))(env, cls, methods, 7)) return -2;
    return 0x10006;
}
