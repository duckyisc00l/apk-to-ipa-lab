// a32 JNI bridge: recompiled 32-bit Android code <-> the host's (64-bit) Java runtime.
//
// The guest sees a JavaVM and a JNIEnv in guest memory whose function tables are thunks (a32_thunk): each runs a C
// handler here that reads the guest's arguments as the 32-bit ARM ABI (softfp) placed them, turns them into host
// values, and calls the host's own JNI function. Host references (64-bit pointers) reach the guest as 32-bit handles:
//   local refs  0x1xxxxxxx  a per-thread table; everything made during a call from Java is dropped when it returns
//   global refs 0x2xxxxxxx  a shared table with a free list (NewGlobalRef / NewWeakGlobalRef)
//   method IDs  0x3xxxxxxx  and field IDs 0x4xxxxxxx: interned, never freed (IDs live as long as their class)
// Strings and arrays the guest asks for (Get*Chars, Get*ArrayElements, ...Critical) are copied into the guest heap
// and copied back on release. Variable arguments (Call*Method, ...V, ...A) are rebuilt as the host's "A" calls
// from the method's signature, remembered when the guest asked for the method ID.
// Natives the guest registers (RegisterNatives, or found by name) get a host stub from a fixed pool (a32jnistubs.S):
// the host runtime calls the stub as an ordinary 64-bit function, and the stub calls the guest code.
#include <pthread.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "a32rt.h"

#define NJNI 235
typedef union { uint8_t z; int8_t b; uint16_t c; int16_t s; int32_t i; int64_t j; float f; double d; void *l; } hjvalue;
static void **hvm;                                  // the host's JavaVM*
static _Thread_local void **henv;                   // this thread's host JNIEnv*
static void *HFN(int i) { return (*(void ***)henv)[i]; }
static uint32_t genv, gvm;                          // guest JNIEnv*, JavaVM* (guest addresses)

static uint32_t shadow_of(struct a32ctx *c, uint8_t *host, uint32_t cap);   // below: copies of Java's direct buffers
static void die(const char *what) { fprintf(stderr, "a32 jni: %s\n", what); abort(); }

// ---------------- handles ----------------
struct ltab { void **v; uint32_t n, cap; };
static _Thread_local struct ltab loc;
static void **glob; static uint32_t nglob, capglob, *gfree, ngfree, capgfree;
static pthread_mutex_t gmu = PTHREAD_MUTEX_INITIALIZER;
static uint32_t local_h(void *o) {
    if (!o) return 0;
    if (loc.n == loc.cap) { loc.cap = loc.cap ? loc.cap * 2 : 256; loc.v = realloc(loc.v, loc.cap * sizeof *loc.v); }
    if (loc.n >= 0x0FFFFFFF) die("too many local references");
    loc.v[loc.n] = o;
    return 0x10000000u | loc.n++;
}
static uint32_t global_h(void *o) {
    if (!o) return 0;
    pthread_mutex_lock(&gmu);
    uint32_t i;
    if (ngfree) i = gfree[--ngfree];
    else {
        if (nglob == capglob) { capglob = capglob ? capglob * 2 : 256; glob = realloc(glob, capglob * sizeof *glob); }
        i = nglob++;
    }
    glob[i] = o;
    pthread_mutex_unlock(&gmu);
    return 0x20000000u | i;
}
static void *H(uint32_t h) {                        // guest handle -> host reference
    if (!h) return NULL;
    uint32_t i = h & 0x0FFFFFFF;
    switch (h >> 28) {
        case 1: return i < loc.n ? loc.v[i] : NULL;
        case 2: { pthread_mutex_lock(&gmu); void *o = i < nglob ? glob[i] : NULL; pthread_mutex_unlock(&gmu); return o; }
    }
    fprintf(stderr, "a32 jni: %#x is not a reference\n", h);
    return NULL;
}
static void drop_global(uint32_t h) {
    if (h >> 28 != 2) return;
    pthread_mutex_lock(&gmu);
    uint32_t i = h & 0x0FFFFFFF;
    if (i < nglob && glob[i]) {
        glob[i] = NULL;
        if (ngfree == capgfree) { capgfree = capgfree ? capgfree * 2 : 64; gfree = realloc(gfree, capgfree * sizeof *gfree); }
        gfree[ngfree++] = i;
    }
    pthread_mutex_unlock(&gmu);
}

// IDs: host pointer <-> small number; methods keep their signature for the variable-argument calls
struct idrec { void *id; char *sig; uint32_t key; struct idrec *next; };
static struct idrec *idhash[8192]; static struct idrec **idlist; static uint32_t nids, capids;
static pthread_mutex_t idmu = PTHREAD_MUTEX_INITIALIZER;
static uint32_t id_h(void *id, const char *sig, uint32_t tag) {
    if (!id) return 0;
    size_t b = ((uintptr_t)id >> 3) & 8191;
    pthread_mutex_lock(&idmu);
    for (struct idrec *p = idhash[b]; p; p = p->next)
        if (p->id == id && (p->key >> 28) == (tag >> 28)) { if (!p->sig && sig) p->sig = strdup(sig); pthread_mutex_unlock(&idmu); return p->key; }
    if (nids == capids) { capids = capids ? capids * 2 : 1024; idlist = realloc(idlist, capids * sizeof *idlist); }
    struct idrec *r = calloc(1, sizeof *r);
    r->id = id; r->sig = sig ? strdup(sig) : NULL; r->key = tag | nids; r->next = idhash[b]; idhash[b] = r;
    idlist[nids++] = r;
    pthread_mutex_unlock(&idmu);
    return r->key;
}
static struct idrec *ID(uint32_t h) {
    uint32_t i = h & 0x0FFFFFFF;
    pthread_mutex_lock(&idmu);
    struct idrec *r = (h && i < nids) ? idlist[i] : NULL;
    pthread_mutex_unlock(&idmu);
    return r;
}
static void *IDP(uint32_t h) { struct idrec *r = ID(h); return r ? r->id : NULL; }

// ---------------- reading guest arguments (AAPCS, softfp) ----------------
struct cur { struct a32ctx *c; int ncrn; uint32_t nsaa; int mem; uint32_t p; };   // registers then stack, or memory
static struct cur cur_regs(struct a32ctx *c, int first) { struct cur k = {c, first, c->r[13], 0, 0}; return k; }
static struct cur cur_mem(struct a32ctx *c, uint32_t p) { struct cur k = {c, 4, 0, 1, p}; return k; }
static uint32_t cur_w(struct cur *k) {
    if (k->mem) { uint32_t v = *(uint32_t *)A32_G(k->c, k->p); k->p += 4; return v; }
    if (k->ncrn < 4) return k->c->r[k->ncrn++];
    uint32_t v = *(uint32_t *)A32_G(k->c, k->nsaa); k->nsaa += 4; return v;
}
static uint64_t cur_d(struct cur *k) {           // a 64-bit value: an even register pair, or 8-aligned memory
    if (k->mem) { k->p = (k->p + 7) & ~7u; uint64_t v; memcpy(&v, A32_G(k->c, k->p), 8); k->p += 8; return v; }
    if (k->ncrn < 4) {
        k->ncrn = (k->ncrn + 1) & ~1;
        if (k->ncrn < 4) { uint64_t v = k->c->r[k->ncrn] | (uint64_t)k->c->r[k->ncrn + 1] << 32; k->ncrn += 2; return v; }
    }
    k->nsaa = (k->nsaa + 7) & ~7u;
    uint64_t v; memcpy(&v, A32_G(k->c, k->nsaa), 8); k->nsaa += 8; return v;
}

// one JNI signature character's value from a cursor; variadic: floats arrive promoted to double
static const char *sig_next(const char *s) {
    while (*s == '[') s++;
    if (*s == 'L') { while (*s && *s != ';') s++; }
    return *s ? s + 1 : s;
}
static hjvalue read_val(struct cur *k, char t, int variadic) {
    hjvalue v; v.j = 0;
    switch (t) {
        case 'Z': v.z = (uint8_t)cur_w(k); break;
        case 'B': v.b = (int8_t)cur_w(k); break;
        case 'C': v.c = (uint16_t)cur_w(k); break;
        case 'S': v.s = (int16_t)cur_w(k); break;
        case 'I': v.i = (int32_t)cur_w(k); break;
        case 'J': v.j = (int64_t)cur_d(k); break;
        case 'F': if (variadic) { uint64_t b = cur_d(k); double d; memcpy(&d, &b, 8); v.f = (float)d; }
                  else { uint32_t b = cur_w(k); memcpy(&v.f, &b, 4); } break;
        case 'D': { uint64_t b = cur_d(k); memcpy(&v.d, &b, 8); break; }
        default: v.l = H(cur_w(k)); break;          // L or [
    }
    return v;
}
// all of a method's arguments, as host jvalues; from a guest jvalue array when ja != 0
static int method_args(struct a32ctx *c, uint32_t mid, struct cur *k, uint32_t ja, int variadic, hjvalue *out, int max) {
    struct idrec *r = ID(mid);
    if (!r || !r->sig) { fprintf(stderr, "a32 jni: call through a method ID with no signature known (%#x)\n", mid); return -1; }
    int n = 0;
    for (const char *s = r->sig + 1; *s && *s != ')' && n < max; s = sig_next(s)) {
        if (ja) {
            uint8_t *e = A32_G(c, ja + 8u * (uint32_t)n);
            hjvalue v; memcpy(&v, e, 8);
            if (*s == 'L' || *s == '[') { uint32_t h; memcpy(&h, e, 4); v.l = H(h); }
            out[n++] = v;
        } else out[n++] = read_val(k, *s, variadic);
    }
    return n;
}
// ---------------- calling host JNI functions generically ----------------
// AAPCS64 puts integer arguments in x0-x7 and floating-point ones in d0-d7, each in order, so one call shape with
// 8 of each covers every JNI function (none has more than 8 of either kind).
typedef uint64_t (*callI)(uint64_t, uint64_t, uint64_t, uint64_t, uint64_t, uint64_t, uint64_t, uint64_t,
                          double, double, double, double, double, double, double, double);
typedef double (*callD)(uint64_t, uint64_t, uint64_t, uint64_t, uint64_t, uint64_t, uint64_t, uint64_t,
                        double, double, double, double, double, double, double, double);
typedef float (*callF)(uint64_t, uint64_t, uint64_t, uint64_t, uint64_t, uint64_t, uint64_t, uint64_t,
                       double, double, double, double, double, double, double, double);
struct hcall { uint64_t x[8]; double d[8]; int nx, nd; };
static void hx(struct hcall *h, uint64_t v) { if (h->nx < 8) h->x[h->nx++] = v; }
static void hd(struct hcall *h, double v) { if (h->nd < 8) h->d[h->nd++] = v; }
static void hf(struct hcall *h, float f) { double d = 0; memcpy(&d, &f, 4); hd(h, d); }   // a float in s<n>
static uint64_t hcallI(void *fn, struct hcall *h) {
    return ((callI)fn)(h->x[0], h->x[1], h->x[2], h->x[3], h->x[4], h->x[5], h->x[6], h->x[7],
                       h->d[0], h->d[1], h->d[2], h->d[3], h->d[4], h->d[5], h->d[6], h->d[7]);
}
static double hcallD(void *fn, struct hcall *h) {
    return ((callD)fn)(h->x[0], h->x[1], h->x[2], h->x[3], h->x[4], h->x[5], h->x[6], h->x[7],
                       h->d[0], h->d[1], h->d[2], h->d[3], h->d[4], h->d[5], h->d[6], h->d[7]);
}
static float hcallF(void *fn, struct hcall *h) {
    return ((callF)fn)(h->x[0], h->x[1], h->x[2], h->x[3], h->x[4], h->x[5], h->x[6], h->x[7],
                       h->d[0], h->d[1], h->d[2], h->d[3], h->d[4], h->d[5], h->d[6], h->d[7]);
}

// result of type t (JNI letter, or 'L' 'M' 'F'(field) 'P'(pointer) 'V') back to the guest
static void set_ret(struct a32ctx *c, char t, uint64_t x, double d, float f) {
    switch (t) {
        case 'V': return;
        case 'Z': c->r[0] = (uint8_t)x; return;
        case 'B': c->r[0] = (uint32_t)(int32_t)(int8_t)x; return;
        case 'C': c->r[0] = (uint16_t)x; return;
        case 'S': c->r[0] = (uint32_t)(int32_t)(int16_t)x; return;
        case 'I': c->r[0] = (uint32_t)x; return;
        case 'J': c->r[0] = (uint32_t)x; c->r[1] = (uint32_t)(x >> 32); return;
        case 'F': { uint32_t b; memcpy(&b, &f, 4); c->r[0] = b; return; }
        case 'D': { uint64_t b; memcpy(&b, &d, 8); c->r[0] = (uint32_t)b; c->r[1] = (uint32_t)(b >> 32); return; }
        case 'L': case '[': c->r[0] = local_h((void *)x); return;
    }
}

// ---------------- the table: what each JNI function takes ----------------
// Per entry: result letter, then parameter letters (after env). L ref, M method ID, f field ID, I int (also
// boolean/byte/char/short/size), J long, F float, D double, S guest C string, P guest pointer, . variadic method
// arguments, A va_list, V jvalue array. Entries with special handling have NULL here.
static const char *const T[NJNI] = {
    [4] = "I", [5] = "LSLPI", [6] = "LS", [7] = "ML", [8] = "fL", [9] = "LLMI", [10] = "LL", [11] = "ILL",
    [12] = "LLfI", [13] = "IL", [14] = "ILS", [15] = "L", [16] = "V", [17] = "V", [18] = "VS", [19] = "II",
    [24] = "ILL", [25] = "LL", [26] = "II", [27] = "LL", [31] = "LL", [32] = "ILL",
    [94] = "fLSS", [144] = "fLSS",
    [95] = "LLf", [96] = "ZLf", [97] = "BLf", [98] = "CLf", [99] = "SLf", [100] = "ILf", [101] = "JLf", [102] = "FLf", [103] = "DLf",
    [104] = "VLfL", [105] = "VLfI", [106] = "VLfI", [107] = "VLfI", [108] = "VLfI", [109] = "VLfI", [110] = "VLfJ", [111] = "VLfF", [112] = "VLfD",
    [145] = "LLf", [146] = "ZLf", [147] = "BLf", [148] = "CLf", [149] = "SLf", [150] = "ILf", [151] = "JLf", [152] = "FLf", [153] = "DLf",
    [154] = "VLfL", [155] = "VLfI", [156] = "VLfI", [157] = "VLfI", [158] = "VLfI", [159] = "VLfI", [160] = "VLfJ", [161] = "VLfF", [162] = "VLfD",
    [163] = "LPI", [164] = "IL", [167] = "LS", [168] = "IL", [171] = "IL", [172] = "LILL", [173] = "LLI", [174] = "VLIL",
    [175] = "LI", [176] = "LI", [177] = "LI", [178] = "LI", [179] = "LI", [180] = "LI", [181] = "LI", [182] = "LI",
    [199] = "VLIIP", [200] = "VLIIP", [201] = "VLIIP", [202] = "VLIIP", [203] = "VLIIP", [204] = "VLIIP", [205] = "VLIIP", [206] = "VLIIP",
    [207] = "VLIIP", [208] = "VLIIP", [209] = "VLIIP", [210] = "VLIIP", [211] = "VLIIP", [212] = "VLIIP", [213] = "VLIIP", [214] = "VLIIP",
    [216] = "IL", [217] = "IL", [218] = "IL", [220] = "VLIIP", [221] = "VLIIP", [228] = "I", [229] = "LPJ", [231] = "JL",
    [232] = "IL", [233] = "LL", [234] = "IL",
};
static const char *const NAMES_CALL = "LZBCSIJFDV";    // Call<T>Method order: Object Boolean Byte Char Short Int Long Float Double Void

static void generic(struct a32ctx *c, int idx) {
    const char *t = T[idx];
    struct cur k = cur_regs(c, 1);
    struct hcall h = {{0}, {0}, 0, 0};
    hx(&h, (uint64_t)(uintptr_t)henv);
    for (const char *p = t + 1; *p; p++) {
        switch (*p) {
            case 'L': hx(&h, (uint64_t)(uintptr_t)H(cur_w(&k))); break;
            case 'M': case 'f': hx(&h, (uint64_t)(uintptr_t)IDP(cur_w(&k))); break;
            case 'I': hx(&h, (uint64_t)(int64_t)(int32_t)cur_w(&k)); break;
            case 'J': hx(&h, cur_d(&k)); break;
            case 'F': { uint32_t b = cur_w(&k); float f; memcpy(&f, &b, 4); hf(&h, f); break; }
            case 'D': { uint64_t b = cur_d(&k); double d; memcpy(&d, &b, 8); hd(&h, d); break; }
            case 'S': case 'P': { uint32_t g = cur_w(&k); hx(&h, g ? (uint64_t)(uintptr_t)A32_G(c, g) : 0); break; }
        }
    }
    char r = t[0];
    if (r == 'F') { float f = hcallF(HFN(idx), &h); set_ret(c, 'F', 0, 0, f); return; }
    if (r == 'D') { double d = hcallD(HFN(idx), &h); set_ret(c, 'D', 0, d, 0); return; }
    uint64_t x = hcallI(HFN(idx), &h);
    if (r == 'M') { c->r[0] = id_h((void *)x, NULL, 0x30000000u); return; }
    if (r == 'f') { c->r[0] = id_h((void *)x, NULL, 0x40000000u); return; }
    set_ret(c, r, x, 0, 0);
}

// Call<T>Method (and V, A), CallNonvirtual..., CallStatic..., NewObject...: rebuilt as the host's A form
static void call_method(struct a32ctx *c, int idx) {
    int base, nonvirt = 0, newobj = 0;
    if (idx >= 28 && idx <= 30) { base = 28; newobj = 1; }
    else if (idx >= 34 && idx <= 63) base = 34;
    else if (idx >= 64 && idx <= 93) { base = 64; nonvirt = 1; }
    else base = 114;
    int form = (idx - base) % 3;                    // 0 variadic, 1 va_list, 2 jvalue array
    char rt = newobj ? 'L' : NAMES_CALL[(idx - base) / 3];
    uint32_t obj = c->r[1], cls = 0, mid; int first;
    if (nonvirt) { cls = c->r[2]; mid = c->r[3]; first = 4; } else { mid = c->r[2]; first = 3; }
    struct cur k = cur_regs(c, first);
    hjvalue args[64];
    int n;
    if (form == 0) n = method_args(c, mid, &k, 0, 1, args, 64);
    else if (form == 1) { struct cur m = cur_mem(c, cur_w(&k)); n = method_args(c, mid, &m, 0, 1, args, 64); }
    else n = method_args(c, mid, &k, cur_w(&k), 0, args, 64);
    if (n < 0) { set_ret(c, rt == 'L' ? 'I' : rt, 0, 0, 0); return; }
    int a_idx = idx - form + 2;                     // the host's A form
    struct hcall h = {{0}, {0}, 0, 0};
    hx(&h, (uint64_t)(uintptr_t)henv); hx(&h, (uint64_t)(uintptr_t)H(obj));
    if (nonvirt) hx(&h, (uint64_t)(uintptr_t)H(cls));
    hx(&h, (uint64_t)(uintptr_t)IDP(mid)); hx(&h, (uint64_t)(uintptr_t)args);
    if (rt == 'F') { float f = hcallF(HFN(a_idx), &h); set_ret(c, 'F', 0, 0, f); return; }
    if (rt == 'D') { double d = hcallD(HFN(a_idx), &h); set_ret(c, 'D', 0, d, 0); return; }
    uint64_t x = hcallI(HFN(a_idx), &h);
    set_ret(c, rt, x, 0, 0);
}

// ---------------- the special ones ----------------
static uint64_t H2(int idx, uint64_t a, uint64_t b, uint64_t c3, uint64_t d) {
    struct hcall h = {{(uint64_t)(uintptr_t)henv, a, b, c3, d}, {0}, 5, 0};
    return hcallI(HFN(idx), &h);
}
static void method_id(struct a32ctx *c, int idx, uint32_t tag) {   // Get(Static)MethodID: remember the signature
    const char *sig = c->r[3] ? (const char *)A32_G(c, c->r[3]) : NULL;
    void *m = (void *)H2(idx, (uint64_t)(uintptr_t)H(c->r[1]), (uint64_t)(uintptr_t)A32_G(c, c->r[2]), (uint64_t)(uintptr_t)sig, 0);
    c->r[0] = id_h(m, sig, tag);
}
static void put_iscopy(struct a32ctx *c, uint32_t p) { if (p) *(uint8_t *)A32_G(c, p) = 1; }
static const int ESZ[8] = {1, 1, 2, 2, 4, 8, 4, 8};  // boolean byte char short int long float double
static void j_special(struct a32ctx *c, int idx) {
    uint32_t a1 = c->r[1], a2 = c->r[2], a3 = c->r[3];
    switch (idx) {
        case 20: { uint32_t res = a1; void *o = H(res); void *r = (void *)H2(20, (uint64_t)(uintptr_t)o, 0, 0, 0); c->r[0] = local_h(r); return; }
        case 21: case 226: c->r[0] = global_h((void *)H2(idx, (uint64_t)(uintptr_t)H(a1), 0, 0, 0)); return;
        case 22: case 227: { void *o = H(a1); if (o) H2(idx, (uint64_t)(uintptr_t)o, 0, 0, 0); drop_global(a1); return; }
        case 23: { if (a1 >> 28 == 1) { void *o = H(a1); if (o) H2(23, (uint64_t)(uintptr_t)o, 0, 0, 0); loc.v[a1 & 0x0FFFFFFF] = NULL; } return; }
        case 33: method_id(c, 33, 0x30000000u); return;
        case 113: method_id(c, 113, 0x30000000u); return;
        case 165: case 224: {                         // GetStringChars / GetStringCritical: UTF-16 into the guest heap
            void *s = H(a1); int32_t n = (int32_t)H2(164, (uint64_t)(uintptr_t)s, 0, 0, 0);
            uint32_t g = a32_malloc(c, 2u * (uint32_t)(n > 0 ? n : 0) + 2);
            if (n > 0) H2(220, (uint64_t)(uintptr_t)s, 0, (uint64_t)n, (uint64_t)(uintptr_t)A32_G(c, g));
            ((uint16_t *)A32_G(c, g))[n > 0 ? n : 0] = 0;
            put_iscopy(c, a2); c->r[0] = g; return;
        }
        case 166: case 225: a32_free(c, a2); return;
        case 169: {                                   // GetStringUTFChars: modified UTF-8 into the guest heap
            void *s = H(a1);
            const char *p = (const char *)H2(169, (uint64_t)(uintptr_t)s, 0, 0, 0);
            size_t n = p ? strlen(p) : 0;
            uint32_t g = a32_malloc(c, (uint32_t)n + 1);
            if (p) { memcpy(A32_G(c, g), p, n + 1); H2(170, (uint64_t)(uintptr_t)s, (uint64_t)(uintptr_t)p, 0, 0); }
            else *(char *)A32_G(c, g) = 0;
            put_iscopy(c, a2); c->r[0] = g; return;
        }
        case 170: a32_free(c, a2); return;
        case 222: {                                   // GetPrimitiveArrayCritical: the element size isn't known; bytes
            void *arr = H(a1); int32_t n = (int32_t)H2(171, (uint64_t)(uintptr_t)arr, 0, 0, 0);
            uint8_t *p = (uint8_t *)H2(222, (uint64_t)(uintptr_t)arr, 0, 0, 0);
            // the host gives a pointer; its size needs the element size: ask the host for the class name? Copy using
            // the largest element size the array could have is unsafe, so keep the host's pointer and size together
            uint32_t sz = 0;
            if (p) {
                void *cls = (void *)H2(31, (uint64_t)(uintptr_t)arr, 0, 0, 0);
                // probe the element size through the host's region call on a 1-element copy is not possible
                // without the type; Unity uses this for byte, int and float arrays: find the type by class name
                void *ccls = (void *)H2(31, (uint64_t)(uintptr_t)cls, 0, 0, 0);
                void *mid = (void *)H2(33, (uint64_t)(uintptr_t)ccls, (uint64_t)(uintptr_t)"getName", (uint64_t)(uintptr_t)"()Ljava/lang/String;", 0);
                void *nm = mid ? (void *)H2(34 + 2, (uint64_t)(uintptr_t)cls, (uint64_t)(uintptr_t)mid, 0, 0) : NULL;
                const char *cn = nm ? (const char *)H2(169, (uint64_t)(uintptr_t)nm, 0, 0, 0) : NULL;
                int es = 1;
                if (cn && cn[0] == '[') { const char *k = "ZBCSIJFD"; const char *q = strchr(k, cn[1]); if (q) es = ESZ[q - k]; }
                if (cn) H2(170, (uint64_t)(uintptr_t)nm, (uint64_t)(uintptr_t)cn, 0, 0);
                sz = (uint32_t)(n > 0 ? n : 0) * (uint32_t)es;
            }
            uint32_t g = a32_malloc(c, sz + 8);
            ((uint32_t *)A32_G(c, g))[0] = sz;        // the size, just before the copy
            if (p) memcpy(A32_G(c, g + 8), p, sz);
            // the host pointer goes in a side table keyed by the copy's guest address
            extern void a32j_crit_keep(uint32_t g, void *arr, void *p);
            a32j_crit_keep(g + 8, arr, p);
            put_iscopy(c, a2); c->r[0] = g + 8; return;
        }
        case 223: {
            extern int a32j_crit_take(uint32_t g, void **arr, void **p);
            void *arr, *p;
            if (a32j_crit_take(a2, &arr, &p)) {
                uint32_t sz = ((uint32_t *)A32_G(c, a2 - 8))[0];
                if (p && (int32_t)a3 != 2) memcpy(p, A32_G(c, a2), sz);             // JNI_ABORT = 2: no copy back
                if (p) H2(223, (uint64_t)(uintptr_t)arr, (uint64_t)(uintptr_t)p, 0, 0);
                if ((int32_t)a3 != 1) a32_free(c, a2 - 8);                          // JNI_COMMIT = 1: keep the copy
            }
            return;
        }
        case 215: {                                   // RegisterNatives(cls, methods, n)
            extern int32_t a32j_register(struct a32ctx *c, void *cls, uint32_t methods, int32_t n);
            c->r[0] = (uint32_t)a32j_register(c, H(a1), a2, (int32_t)a3); return;
        }
        case 219: *(uint32_t *)A32_G(c, a1) = gvm; c->r[0] = 0; return;   // GetJavaVM
        case 230: {                                   // GetDirectBufferAddress
            uint8_t *p = (uint8_t *)H2(230, (uint64_t)(uintptr_t)H(a1), 0, 0, 0);
            if (p >= c->window && p < c->window + 0x100000000ull) { c->r[0] = (uint32_t)(p - c->window); return; }
            if (!p) { c->r[0] = 0; return; }
            int64_t cap = (int64_t)H2(231, (uint64_t)(uintptr_t)H(a1), 0, 0, 0);
            c->r[0] = shadow_of(c, p, cap > 0 && cap < (1 << 26) ? (uint32_t)cap : 0);
            return;
        }
    }
    if (idx >= 183 && idx <= 190) {                   // Get<T>ArrayElements
        int t = idx - 183; void *arr = H(a1);
        int32_t n = (int32_t)H2(171, (uint64_t)(uintptr_t)arr, 0, 0, 0);
        uint32_t sz = (uint32_t)(n > 0 ? n : 0) * (uint32_t)ESZ[t];
        uint32_t g = a32_malloc(c, sz ? sz : 1);
        if (sz) H2(199 + t, (uint64_t)(uintptr_t)arr, 0, (uint64_t)n, (uint64_t)(uintptr_t)A32_G(c, g));
        put_iscopy(c, a2); c->r[0] = g; return;
    }
    if (idx >= 191 && idx <= 198) {                   // Release<T>ArrayElements(arr, elems, mode)
        int t = idx - 191; void *arr = H(a1);
        if ((int32_t)a3 != 2) {
            int32_t n = (int32_t)H2(171, (uint64_t)(uintptr_t)arr, 0, 0, 0);
            if (n > 0) H2(207 + t, (uint64_t)(uintptr_t)arr, 0, (uint64_t)n, (uint64_t)(uintptr_t)A32_G(c, a2));
        }
        if ((int32_t)a3 != 1) a32_free(c, a2);
        return;
    }
    die("JNI function without host code");
}

// critical-region side table
struct crit { uint32_t g; void *arr, *p; struct crit *next; };
static struct crit *crits; static pthread_mutex_t critmu = PTHREAD_MUTEX_INITIALIZER;
void a32j_crit_keep(uint32_t g, void *arr, void *p) {
    struct crit *k = malloc(sizeof *k); k->g = g; k->arr = arr; k->p = p;
    pthread_mutex_lock(&critmu); k->next = crits; crits = k; pthread_mutex_unlock(&critmu);
}
int a32j_crit_take(uint32_t g, void **arr, void **p) {
    pthread_mutex_lock(&critmu);
    for (struct crit **q = &crits; *q; q = &(*q)->next)
        if ((*q)->g == g) { struct crit *k = *q; *q = k->next; pthread_mutex_unlock(&critmu); *arr = k->arr; *p = k->p; free(k); return 1; }
    pthread_mutex_unlock(&critmu);
    return 0;
}

// one handler per table index (the handler has to know its index)
#define HD(i) static void jh##i(struct a32ctx *c) { if (!henv) die("JNI call on a thread with no Java env"); \
    if ((i >= 28 && i <= 30) || (i >= 34 && i <= 93) || (i >= 114 && i <= 143)) call_method(c, i); \
    else if (T[i]) generic(c, i); else j_special(c, i); }
#define HD10(a) HD(a##0) HD(a##1) HD(a##2) HD(a##3) HD(a##4) HD(a##5) HD(a##6) HD(a##7) HD(a##8) HD(a##9)
HD(4) HD(5) HD(6) HD(7) HD(8) HD(9) HD10(1) HD10(2) HD10(3) HD10(4) HD10(5) HD10(6) HD10(7) HD10(8) HD10(9)
HD10(10) HD10(11) HD10(12) HD10(13) HD10(14) HD10(15) HD10(16) HD10(17) HD10(18) HD10(19) HD10(20) HD10(21) HD10(22)
HD(230) HD(231) HD(232) HD(233) HD(234)
#define R(i) jh##i
#define R10(a) R(a##0), R(a##1), R(a##2), R(a##3), R(a##4), R(a##5), R(a##6), R(a##7), R(a##8), R(a##9)
static const a32_handler JH[NJNI] = {0, 0, 0, 0, R(4), R(5), R(6), R(7), R(8), R(9), R10(1), R10(2), R10(3), R10(4),
    R10(5), R10(6), R10(7), R10(8), R10(9), R10(10), R10(11), R10(12), R10(13), R10(14), R10(15), R10(16), R10(17),
    R10(18), R10(19), R10(20), R10(21), R10(22), R(230), R(231), R(232), R(233), R(234)};

// ---------------- JavaVM ----------------
static void *HVM(int i) { return (*(void ***)hvm)[i]; }
static void vm_destroy(struct a32ctx *c) { c->r[0] = 0; }
static void vm_attach(struct a32ctx *c) {             // AttachCurrentThread(vm, JNIEnv **penv, args), daemon too
    if (!henv) {
        void *e = NULL;
        int32_t r = ((int32_t (*)(void *, void **, void *))HVM(4))(hvm, &e, NULL);
        if (r) { c->r[0] = (uint32_t)r; return; }
        henv = e;
    }
    if (c->r[1]) *(uint32_t *)A32_G(c, c->r[1]) = genv;
    c->r[0] = 0;
}
static void vm_detach(struct a32ctx *c) { c->r[0] = (uint32_t)((int32_t (*)(void *))HVM(5))(hvm); henv = NULL; }
static void vm_getenv(struct a32ctx *c) {             // GetEnv(vm, void **penv, version)
    if (!henv) {
        void *e = NULL;
        int32_t r = ((int32_t (*)(void *, void **, int32_t))HVM(6))(hvm, &e, (int32_t)c->r[2]);
        if (r) { if (c->r[1]) *(uint32_t *)A32_G(c, c->r[1]) = 0; c->r[0] = (uint32_t)r; return; }
        henv = e;
    }
    if (c->r[1]) *(uint32_t *)A32_G(c, c->r[1]) = genv;
    c->r[0] = 0;
}

// ---------------- direct buffers Java made (outside the guest window): guest copies ----------------
// FMOD's Java audio output hands its native side a ByteBuffer from allocateDirect each time it wants sound; the guest
// gets a copy in its own memory, filled from Java's when asked for, and written back to Java's each time a call from
// Java into 32-bit code returns (Flappy Bird's sound, Dec 25)
static struct { uint8_t *host; uint32_t guest, cap; } shadows[64]; static int nshadow; static pthread_mutex_t shmu = PTHREAD_MUTEX_INITIALIZER;
static uint32_t shadow_of(struct a32ctx *c, uint8_t *host, uint32_t cap) {
    if (!cap) { fprintf(stderr, "a32 jni: direct buffer outside the guest window, size unknown\n"); return 0; }
    uint32_t g = 0;
    pthread_mutex_lock(&shmu);
    for (int k = 0; k < nshadow; k++) if (shadows[k].host == host && shadows[k].cap >= cap) { g = shadows[k].guest; break; }
    if (!g && nshadow < 64 && (g = a32_malloc(c, cap))) { shadows[nshadow].host = host; shadows[nshadow].guest = g; shadows[nshadow].cap = cap; nshadow++; }
    pthread_mutex_unlock(&shmu);
    if (!g) { fprintf(stderr, "a32 jni: no room for a copy of a direct buffer\n"); return 0; }
    memcpy(A32_G(c, g), host, cap);
    return g;
}
static void shadows_back(struct a32ctx *c) {
    if (!__atomic_load_n(&nshadow, __ATOMIC_RELAXED)) return;
    pthread_mutex_lock(&shmu);
    for (int k = 0; k < nshadow; k++) memcpy(shadows[k].host, A32_G(c, shadows[k].guest), shadows[k].cap);
    pthread_mutex_unlock(&shmu);
}

// ---------------- natives the guest provides: host stubs ----------------
#define NSTUB 2048
extern void *a32jn_stubs[NSTUB];
struct nat { uint32_t pc; char *sig; const char *name; int seen; };
static struct nat nats[NSTUB]; static uint32_t nnat; static pthread_mutex_t natmu = PTHREAD_MUTEX_INITIALIZER;
void *a32j_native_stub(uint32_t pc, const char *sig) {   // a host function the Java runtime can call
    pthread_mutex_lock(&natmu);
    for (uint32_t i = 0; i < nnat; i++) if (nats[i].pc == pc && !strcmp(nats[i].sig, sig)) { pthread_mutex_unlock(&natmu); return a32jn_stubs[i]; }
    if (nnat == NSTUB) { pthread_mutex_unlock(&natmu); die("out of native stubs"); }
    nats[nnat].pc = pc; nats[nnat].sig = strdup(sig);
    void *s = a32jn_stubs[nnat++];
    pthread_mutex_unlock(&natmu);
    return s;
}
// the Java_* functions a32java.py wrote: host function k is stub k, so slot k is theirs from the start
const char *a32j_preset_name;   // the export's name, set by the caller for the log
void a32j_preset(uint32_t k, uint32_t pc, const char *sig) {
    pthread_mutex_lock(&natmu);
    if (k < NSTUB) { nats[k].pc = pc; nats[k].sig = strdup(sig); nats[k].name = a32j_preset_name; if (nnat <= k) nnat = k + 1; }
    pthread_mutex_unlock(&natmu);
}
int32_t a32j_register(struct a32ctx *c, void *cls, uint32_t methods, int32_t n) {
    struct { const char *name, *sig; void *fn; } *hm = calloc((size_t)(n > 0 ? n : 1), sizeof *hm);
    for (int32_t i = 0; i < n; i++) {
        uint32_t *e = A32_G(c, methods + 12u * (uint32_t)i);
        hm[i].name = A32_G(c, e[0]); hm[i].sig = A32_G(c, e[1]);
        hm[i].fn = a32j_native_stub(e[2], hm[i].sig);
        pthread_mutex_lock(&natmu);
        for (uint32_t k = 0; k < nnat; k++) if (a32jn_stubs[k] == hm[i].fn && !nats[k].name) nats[k].name = strdup(hm[i].name);
        pthread_mutex_unlock(&natmu);
    }
    int32_t r = (int32_t)H2(215, (uint64_t)(uintptr_t)cls, (uint64_t)(uintptr_t)hm, (uint64_t)n, 0);
    free(hm);
    return r;
}
// called by stub k with the host's argument registers and its stack arguments
uint64_t a32jn_enter(uint64_t k, const uint64_t *x, const double *d, const uint8_t *stk) {
    struct nat *nt = &nats[k];
    if (!__atomic_exchange_n(&nt->seen, 1, __ATOMIC_RELAXED))   // which Java calls reach 32-bit code, once each
        fprintf(stderr, "a32 jni: native first called: %s%s\n", nt->name ? nt->name : "(a Java_ export)", nt->sig ? nt->sig : "");
    void **saved_env = henv;
    henv = (void **)x[0];
    struct a32ctx *c = a32_thread_ctx();
    uint32_t mark = loc.n;
    uint32_t w[80]; int n = 0, xi = 2, di = 0; size_t so = 0;
    w[n++] = genv; w[n++] = local_h((void *)x[1]);
#ifdef __APPLE__
#define STK(sz) (so = (so + (sz) - 1) & ~(size_t)((sz) - 1), so += (sz), stk + so - (sz))
#else
#define STK(sz) (so += 8, stk + so - 8)
#endif
    for (const char *s = nt->sig + 1; *s && *s != ')' && n < 76; s = sig_next(s)) {
        char t = *s;
        if (t == 'F' || t == 'D') {
            uint64_t bits;
            if (di < 8) { double v = d[di++]; memcpy(&bits, &v, 8); }
            else { const uint8_t *p = STK(t == 'F' ? 4 : 8); bits = 0; memcpy(&bits, p, t == 'F' ? 4 : 8); }
            if (t == 'F') w[n++] = (uint32_t)bits;
            else { if (n < 4 && (n & 1)) n++; else if (n >= 4 && (n & 1)) n++;   // even register pair / 8-aligned slot
                   w[n++] = (uint32_t)bits; w[n++] = (uint32_t)(bits >> 32); }
            continue;
        }
        uint64_t v;
        int sz = (t == 'J' || t == 'L' || t == '[') ? 8 : (t == 'Z' || t == 'B') ? 1 : (t == 'C' || t == 'S') ? 2 : 4;
        if (xi < 8) v = x[xi++];
        else { const uint8_t *p = STK(sz); v = 0; memcpy(&v, p, (size_t)sz); }
        switch (t) {
            case 'Z': w[n++] = (uint8_t)v; break;
            case 'B': w[n++] = (uint32_t)(int32_t)(int8_t)v; break;
            case 'C': w[n++] = (uint16_t)v; break;
            case 'S': w[n++] = (uint32_t)(int32_t)(int16_t)v; break;
            case 'I': w[n++] = (uint32_t)v; break;
            case 'J': if (n & 1) n++; w[n++] = (uint32_t)v; w[n++] = (uint32_t)(v >> 32); break;
            default: w[n++] = local_h((void *)v); break;
        }
    }
    // the guest stack's 64-bit slots are 8-aligned from the first stack word (w[4]), which a32_callx places 8-aligned
    uint64_t r = a32_callx(c, nt->pc, w, n);
    shadows_back(c);
    const char *rt = strchr(nt->sig, ')'); char t = rt ? rt[1] : 'V';
    uint64_t out = 0;
    switch (t) {
        case 'Z': out = (uint8_t)r; break;
        case 'B': out = (uint64_t)(int64_t)(int8_t)r; break;
        case 'C': out = (uint16_t)r; break;
        case 'S': out = (uint64_t)(int64_t)(int16_t)r; break;
        case 'I': out = (uint64_t)(int64_t)(int32_t)r; break;
        case 'J': case 'D': out = r; break;
        case 'F': out = (uint32_t)r; break;
        case 'V': break;
        default: out = (uint64_t)(uintptr_t)H((uint32_t)r); break;
    }
    loc.n = mark;
    henv = saved_env;
    return out;
}

// ---------------- set up ----------------
// Make the guest's JavaVM and JNIEnv, and call the guest library's JNI_OnLoad (if it has one) as the host's
// System.loadLibrary would. hostvm: the host's JavaVM*; env: this thread's host JNIEnv*.
int32_t a32_jni_init(void *hostvm, void *env) {
    hvm = hostvm; henv = env;
    struct a32ctx *c = a32_thread_ctx();
    if (!genv) {
        uint32_t tab = a32_malloc(c, 4 * NJNI), vtab = a32_malloc(c, 4 * 8);
        uint32_t *t = A32_G(c, tab);
        for (int i = 0; i < NJNI; i++) t[i] = JH[i] ? a32_thunk(JH[i]) : 0;
        uint32_t *v = A32_G(c, vtab);
        memset(v, 0, 32);
        v[3] = a32_thunk(vm_destroy); v[4] = a32_thunk(vm_attach); v[5] = a32_thunk(vm_detach);
        v[6] = a32_thunk(vm_getenv); v[7] = v[4];
        genv = a32_malloc(c, 8); ((uint32_t *)A32_G(c, genv))[0] = tab;
        gvm = a32_malloc(c, 8); ((uint32_t *)A32_G(c, gvm))[0] = vtab;
    }
    return 0;
}
int32_t a32_jni_onload(uint32_t onload_pc) {
    struct a32ctx *c = a32_thread_ctx();
    uint32_t w[2] = {gvm, 0};
    uint32_t mark = loc.n;
    int32_t r = (int32_t)a32_callx(c, onload_pc, w, 2);
    loc.n = mark;
    return r;
}
uint32_t a32_jni_env(void) { return genv; }
uint32_t a32_jni_vm(void) { return gvm; }
// for the NDK bridge: this thread's host JNIEnv, and a guest reference's host object
void *a32j_host_env(void) { return henv; }
void *a32j_host_ref(uint32_t h) { return H(h); }
