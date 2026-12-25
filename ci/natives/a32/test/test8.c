#include <stdlib.h>
// a32 test 8: loading between libraries
#include <stdio.h>
#include <stdint.h>
#include <sys/mman.h>
#include "../a32rt.h"
static int fails, runs;
static void check(const char *w, long long got, long long want) { runs++; if (got != want) { fails++; printf("FAIL %s: got %lld want %lld\n", w, got, want); } }
int main(void) {
    uint8_t *W = mmap(0, 1ull << 32, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANONYMOUS | MAP_NORESERVE, -1, 0);
    a32_init(W); struct a32ctx *c = a32_thread_ctx(); a32_run_inits(c);
#define CALL0(f) (int32_t)a32_callx(c, a32_sym(f), NULL, 0)
    check("dlopen/dlsym another recompiled library", CALL0("other_lib"), 115);
    check("dlsym into a system library", CALL0("system_lib"), 121);
    check("dlopen of a missing library", CALL0("missing_lib"), 1);
    check("dladdr", CALL0("addr_info"), 11);
    check("dl_iterate_phdr", CALL0("phdrs"), 22);
    check("constructors, in order", CALL0("inits"), 3);
    setenv("A32_MONO_INTERP", "1", 1);   // the interpreter switch is off unless asked for (Mono's JIT is the default)
    check("Mono started in its interpreter when asked", CALL0("mono_start"), 111);
    printf("a32 test8: %d of %d checks agree\n", runs - fails, runs);
    return fails != 0;
}
