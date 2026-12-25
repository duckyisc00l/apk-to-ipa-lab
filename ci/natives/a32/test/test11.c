// a32 test 11: OpenSL ES from 32-bit code
#include <stdio.h>
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <sys/mman.h>
#include "../a32rt.h"
const void *SL_IID_ENGINE;   // only for the native reference build of t11.c, which is not run
static int fails, runs;
static void check(const char *w, long long got, long long want) { runs++; if (got != want) { fails++; printf("FAIL %s: got %lld want %lld\n", w, got, want); } }
int main(void) {
    setvbuf(stdout, NULL, _IONBF, 0);
    uint8_t *W = mmap(0, 1ull << 32, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANONYMOUS | MAP_NORESERVE, -1, 0);
    int miss = a32_init(W); if (miss) printf("note: %d imports without host code\n", miss);
    struct a32ctx *c = a32_thread_ctx();
    check("engine, mix, player, buffer queue callbacks", (int32_t)a32_callx(c, a32_sym("sound"), NULL, 0), 9111);
    printf("a32 test11: %d of %d checks agree\n", runs - fails, runs);
    return fails != 0;
}
