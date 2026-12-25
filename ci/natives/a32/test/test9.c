// a32 test 9: OpenGL ES from 32-bit code, against a fake GL
#include <stdio.h>
#include <stdint.h>
#include <string.h>
#include <sys/mman.h>
#include "../a32rt.h"
static int fails, runs;
static void check(const char *w, long long got, long long want) { runs++; if (got != want) { fails++; printf("FAIL %s: got %lld want %lld\n", w, got, want); } }
static float cc[4], uf[4]; static int ul; static float hostbuf[4]; static int bound; static const void *ptr0, *ptr1; static int synced;
void lxs_glClearColor(float r, float g, float b, float a) { cc[0] = r; cc[1] = g; cc[2] = b; cc[3] = a; }
void lxs_glUniform4f(int l, float a, float b, float c, float d) { ul = l; uf[0] = a; uf[1] = b; uf[2] = c; uf[3] = d; }
const unsigned char *lxs_glGetString(unsigned w) { return w == 0x1F00 ? (const unsigned char *)"Fake GL vendor" : NULL; }
void lxs_glBufferData(unsigned t, long n, const void *d, unsigned u) { if (n == 16 && d) memcpy(hostbuf, d, 16); }
void *lxs_glMapBufferRange(unsigned t, long off, long len, unsigned acc) { return hostbuf; }
unsigned char lxs_glUnmapBuffer(unsigned t) { return 1; }
void *lxs_glFenceSync(unsigned c, unsigned f) { return (void *)0x5ee50000ull; }
unsigned lxs_glClientWaitSync(void *s, unsigned f, int64_t t) { synced = s == (void *)0x5ee50000ull && t == 1000000000; return 0x911A; }
void lxs_glDeleteSync(void *s) { synced += s == (void *)0x5ee50000ull ? 10 : 0; }
void lxs_glBindBuffer(unsigned t, unsigned b) { if (t == 0x8892) bound = (int)b; }
void lxs_glGetIntegerv(unsigned p, void *o) { *(int *)o = p == 0x8894 ? bound : 0; }
void lxs_glVertexAttribPointer(unsigned i, int n, unsigned t, unsigned nz, int st, void *p) { if (i == 0) ptr0 = p; else ptr1 = p; }
static int disp, cfgs[2], ctxv, *current;
void *lxs_eglGetDisplay(void *n) { return &disp; }
unsigned lxs_eglInitialize(void *d, int *a, int *b) { if (d != &disp) return 0; *a = 1; *b = 4; return 1; }
unsigned lxs_eglChooseConfig(void *d, const int *at, void **out, int n, int *num) { if (at[0] != 0x3024 || at[1] != 8) return 0; if (out && n >= 2) { out[0] = &cfgs[0]; out[1] = &cfgs[1]; } *num = 2; return 1; }
void *lxs_eglCreateContext(void *d, void *cfg, void *sh, const int *a) { return cfg == &cfgs[1] ? &ctxv : NULL; }
unsigned lxs_eglMakeCurrent(void *d, void *a, void *b, void *x) { current = x; return 1; }
void *lxs_eglGetCurrentContext(void) { return current; }
int main(void) {
    uint8_t *W = mmap(0, 1ull << 32, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANONYMOUS | MAP_NORESERVE, -1, 0);
    a32_init(W); struct a32ctx *c = a32_thread_ctx();
#define CALL0(f) (int32_t)a32_callx(c, a32_sym(f), NULL, 0)
    CALL0("floats");
    check("float arguments", (long long)(cc[0] * 100 + cc[1] * 1000 + cc[2] * 10000 + cc[3] * 100000), 25 + 500 + 7500 + 100000);
    check("uniform floats", (long long)(ul * 1000000 + uf[0] * 100 + uf[1] * 1000 + uf[2] * 10000 + uf[3] * 100000), 7000000 + 150 - 2000 + 32500 + 800000);
    check("glGetString copied into the guest", CALL0("strings"), 1);
    check("mapped buffer read", CALL0("buffers"), 5);
    check("mapped buffer written back", (long long)hostbuf[1], 20);
    check("sync objects", CALL0("syncs"), 0x911A);
    check("sync handle reached the host", synced, 11);
    CALL0("attribs");
    uint32_t vg = a32_sym("verts");   // not exported (static): check the pointer lands in the window
    check("client array is a host pointer into the window", ptr0 && (uint8_t *)ptr0 >= W && (uint8_t *)ptr0 < W + (1ull << 32), 1);
    check("buffer offset passed as is", (long long)(uintptr_t)ptr1, 24);
    (void)vg;
    cc[0] = 0;
    check("EGL: display, configs, context, current, GL by name", CALL0("egl"), 14);
    check("GL function found through eglGetProcAddress", (long long)(cc[0] * 10), 5);
    printf("a32 test9: %d of %d checks agree\n", runs - fails, runs);
    return fails != 0;
}
