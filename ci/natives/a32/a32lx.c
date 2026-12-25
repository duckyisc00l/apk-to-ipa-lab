// a32 on iPhone: starting the app's 32-bit libraries. The 64-bit path's lab.natives.Lx.start0 (ci/natives/lx/shim/
// lx_dl.c) calls a32_lx_start when this is linked in: it reserves the guest's 4 GB window, copies the libraries in,
// runs their constructors, makes the guest's JavaVM and JNIEnv over the app's real ones, gives the Java_* exports
// their host functions (a32java.py) and calls each library's JNI_OnLoad, as Android's System.loadLibrary would.
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/mman.h>
#include "a32rt.h"

struct a32_libinfo_t { const char *name, *soname; uint32_t lo, hi, exidx, exidx_n, exp_first, exp_end; };
uint32_t a32_nlibs(void);
const struct a32_libinfo_t *a32_lib(uint32_t i);
uint32_t a32_lib_sym(int lib, const char *name);
int32_t a32_jni_init(void *hostvm, void *env);
int32_t a32_jni_onload(uint32_t onload_pc);
void a32j_preset(uint32_t k, uint32_t pc, const char *sig);
extern uint32_t a32_javanat_n;                       // a32java.S (always made, perhaps with no rows)
extern struct { const char *name, *sig; } a32_javanat[];

const int a32_linked = 1;   // tells the 64-bit shim (lx_ndk.c) this is a 32-bit app: its /proc/cpuinfo shows ARMv7
void a32_set_heap_limit(uint32_t hi);
static uint8_t *reserve(void) {
    // the whole 32-bit space; an iPhone without extended addressing may refuse it, so smaller windows are tried
    // (the guest's heap, maps and stacks are placed from the bottom up and fit the window that was given)
    static const uint64_t sizes[] = {1ull << 32, 3ull << 30, 2ull << 30};
    for (size_t i = 0; i < sizeof sizes / sizeof *sizes; i++) {
        void *w = mmap(NULL, sizes[i], PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANON | MAP_NORESERVE, -1, 0);
        if (w != MAP_FAILED) { if (i) a32_set_heap_limit((uint32_t)(sizes[i] - (16u << 20))); if (i) fprintf(stderr, "a32: guest window %llu MB\n", (unsigned long long)(sizes[i] >> 20)); return w; }
    }
    return NULL;
}
int32_t a32_lx_start(void *vm, void *env) {
    static int done; if (done) return 0;
    done = 1;
    uint8_t *w = reserve();
    if (!w) { fprintf(stderr, "a32: could not reserve the guest's memory; the 32-bit libraries stay off\n"); return 0; }
    // the guest's first 64 KB stay unmapped, as on a phone: a null pointer then faults where it is used, instead of
    // reading what an earlier null write left there (Flappy Bird jumped to 0x248 that way, Dec 25)
    mprotect(w, 0x10000, PROT_NONE);
    int miss = a32_init(w);
    { extern void a32_dump_threads_later(void); a32_dump_threads_later(); }
    fprintf(stderr, "a32: %d 32-bit libraries%s\n", a32_nlibs(), miss ? "" : ", every import has host code");
    if (miss) fprintf(stderr, "a32: %d imports without host code (each says its name if called)\n", miss);
    struct a32ctx *c = a32_thread_ctx();
    a32_jni_init(vm, env);
    a32_run_inits(c);
    for (uint32_t k = 0; k < a32_javanat_n; k++) {
        uint32_t pc = a32_lib_sym(-1, a32_javanat[k].name);
        if (pc) { extern const char *a32j_preset_name; a32j_preset_name = a32_javanat[k].name; a32j_preset(k, pc, a32_javanat[k].sig); }
    }
    int32_t n = 0;
    for (int i = 0; i < (int)a32_nlibs(); i++) {
        uint32_t f = a32_lib_sym(i, "JNI_OnLoad");
        if (!f) continue;
        int32_t v = a32_jni_onload(f); n++;
        fprintf(stderr, "a32: JNI_OnLoad %s -> 0x%x\n", a32_lib((uint32_t)i)->name, v);
        void **fn = *(void ***)env;
        if (((uint8_t (*)(void *))fn[228])(env)) {   // ExceptionCheck: say which library, clear it, as the 64-bit path does
            fprintf(stderr, "a32: JNI_OnLoad %s left an exception (cleared):\n", a32_lib((uint32_t)i)->name);
            ((void (*)(void *))fn[16])(env); ((void (*)(void *))fn[17])(env);
        }
    }
    for (int i = 0; i < (int)a32_nlibs(); i++) fprintf(stderr, "a32: %s at guest 0x%x\n", a32_lib((uint32_t)i)->name, a32_lib((uint32_t)i)->lo);
    return n;
}
