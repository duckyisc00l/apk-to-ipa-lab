// a32 test 6: the JNI bridge, against a small fake Java runtime on the host.
#include <stdio.h>
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <sys/mman.h>
#include "../a32rt.h"
int32_t a32_jni_init(void *hostvm, void *env); int32_t a32_jni_onload(uint32_t pc);
struct obj { int kind; char *str; int *arr; int n; };            // kind: 1 class, 2 string, 3 int array, 4 object
typedef union { uint8_t z; int32_t i; int64_t j; float f; double d; void *l; } jv;
static void *tab[235], *vmtab[8], *env = tab, *vm = vmtab; static void **envp = (void **)&env, **vmp = (void **)&vm;
static struct obj testcls = {1, "lab/Test", 0, 0}, thisobj = {4, 0, 0, 0};
static struct { char name[32], sig[64]; void *fn; } natv[16]; static int nnat;
static int fails, runs;
static void check(const char *w, long long got, long long want) { runs++; if (got != want) { fails++; printf("FAIL %s: got %lld want %lld\n", w, got, want); } }
static struct obj *newstr(const char *s) { struct obj *o = calloc(1, sizeof *o); o->kind = 2; o->str = strdup(s); return o; }
static void *FindClass(void *e, const char *n) { return strcmp(n, "lab/Test") ? NULL : &testcls; }
static void *GetObjectClass(void *e, struct obj *o) { return &testcls; }
static void *GetMethodID(void *e, void *c, const char *n, const char *s) { return !strcmp(n, "twice") ? (void *)0x1234560 : NULL; }
static void *GetStaticMethodID(void *e, void *c, const char *n, const char *s) { return !strcmp(n, "stat") ? (void *)0x7654320 : NULL; }
static int32_t CallIntMethodA(void *e, struct obj *o, void *m, jv *a) {   // twice(IJDF)I

    if (o != &thisobj || m != (void *)0x1234560) return -1;
    return 2 * a[0].i + (int)(a[1].j >> 33) + (int)(a[2].d * 4) + (int)(a[3].f * 4);
}
static int32_t CallStaticIntMethodA(void *e, void *c, void *m, jv *a) { return c == &testcls && m == (void *)0x7654320 ? a[0].i * a[1].i : -1; }
static void *NewStringUTF(void *e, const char *s) { return newstr(s); }
static const char *GetStringUTFChars(void *e, struct obj *s, uint8_t *c) { return s->str; }
static void ReleaseStringUTFChars(void *e, struct obj *s, const char *p) {}
static int32_t GetArrayLength(void *e, struct obj *a) { return a->n; }
static void GetIntArrayRegion(void *e, struct obj *a, int32_t st, int32_t n, int32_t *buf) { memcpy(buf, a->arr + st, 4 * (size_t)n); }
static void SetIntArrayRegion(void *e, struct obj *a, int32_t st, int32_t n, const int32_t *buf) { memcpy(a->arr + st, buf, 4 * (size_t)n); }
static void *NewGlobalRef(void *e, void *o) { return o; }
static void DeleteLocalRef(void *e, void *o) {}
static int32_t RegisterNatives(void *e, void *c, struct { const char *name, *sig; void *fn; } *m, int32_t n) {
    for (int i = 0; i < n; i++) { strcpy(natv[nnat].name, m[i].name); strcpy(natv[nnat].sig, m[i].sig); natv[nnat++].fn = m[i].fn; }
    return 0;
}
static int32_t GetEnv(void *v, void **pe, int32_t ver) { *pe = envp; return 0; }
static void *nat(const char *n) { for (int i = 0; i < nnat; i++) if (!strcmp(natv[i].name, n)) return natv[i].fn; printf("no native %s\n", n); exit(1); }
int main(void) {
    uint8_t *W = mmap(0, 1ull << 32, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANONYMOUS | MAP_NORESERVE, -1, 0);
    a32_init(W);
    tab[6] = FindClass; tab[21] = NewGlobalRef; tab[23] = DeleteLocalRef; tab[31] = GetObjectClass; tab[33] = GetMethodID;
    tab[51] = CallIntMethodA; tab[113] = GetStaticMethodID; tab[131] = CallStaticIntMethodA; tab[167] = NewStringUTF;
    tab[169] = GetStringUTFChars; tab[170] = ReleaseStringUTFChars; tab[171] = GetArrayLength; tab[203] = GetIntArrayRegion;
    tab[211] = SetIntArrayRegion; tab[215] = RegisterNatives; vmtab[6] = GetEnv;
    a32_jni_init(vmp, envp);
    check("JNI_OnLoad", a32_jni_onload(a32_sym("JNI_OnLoad")), 0x10006);
    check("natives registered", nnat, 7);
    int32_t (*add)(void *, void *, int32_t, int32_t) = nat("add");
    check("add", add(envp, &testcls, 2, 3), 5);
    check("add -7 40", add(envp, &testcls, -7, 40), 33);
    double (*mix)(void *, void *, int32_t, double, float, int64_t, int32_t, int32_t, int32_t, int32_t, int32_t, int32_t, double, float) = nat("mix");
    double m = mix(envp, &testcls, 1, 2.5, 0.5f, 5ll << 20, 2, 3, 4, 5, 6, 7, 0.25, 0.125f);
    check("mix (stack args)", (long long)(m * 1000), (long long)((1 + 5 + 1.5 + 5 + 20 + 300 + 4000 + 50000 + 6 + 7 + 0.25 + 0.125) * 1000));
    float (*half)(void *, void *, float) = nat("half");
    check("half", (long long)(half(envp, &testcls, 7.0f) * 100), 350);
    int64_t (*lng)(void *, void *, int32_t, int64_t) = nat("lng");
    check("lng", lng(envp, &testcls, 4, 0x123456789ll), 0x123456789ll * 3 + 4);
    void *(*greet)(void *, void *, void *) = nat("greet");
    struct obj *r = greet(envp, &testcls, newstr("iPhone"));
    check("greet", r && r->kind == 2 && !strcmp(r->str, "Hello, iPhone!"), 1);
    int32_t (*cb)(void *, void *, int32_t) = nat("callback");
    check("callback (variadic and jvalue calls back to Java)", cb(envp, &thisobj, 5), (10 + 5 + 6 + 9) * 1000 + 35);
    int32_t (*sum)(void *, void *, void *) = nat("sumarr");
    int vals[] = {1, 2, 3, 4, 5}; struct obj arr = {3, 0, vals, 5};
    check("sumarr", sum(envp, &testcls, &arr), 15);
    check("array written back", vals[0], 99);
    printf("a32 test6: %d of %d checks agree\n", runs - fails, runs);
    return fails != 0;
}
