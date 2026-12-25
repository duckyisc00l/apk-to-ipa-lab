// a32 test 7: system functions from 32-bit code
#include <stdio.h>
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <sys/mman.h>
#include "../a32rt.h"
static int fails, runs;
static void check(const char *w, long long got, long long want) { runs++; if (got != want) { fails++; printf("FAIL %s: got %lld want %lld\n", w, got, want); } }
int main(void) {
    uint8_t *W = mmap(0, 1ull << 32, PROT_READ | PROT_WRITE, MAP_PRIVATE | MAP_ANONYMOUS | MAP_NORESERVE, -1, 0);
    int miss = a32_init(W); if (miss) printf("note: %d imports without host code\n", miss);
    struct a32ctx *c = a32_thread_ctx();
    setenv("A32_TEST_VAR", "yes", 1);
    uint32_t d = a32_malloc(c, 64); strcpy((char *)W + d, "/tmp");
#define CALL0(f) (int32_t)a32_callx(c, a32_sym(f), NULL, 0)
    check("threads, mutex, condition", CALL0("threads"), 1000020);
    check("pthread_once", CALL0("once"), 1);
    check("thread keys and destructor", CALL0("keys"), 77);
    check("files, stat, directory", (int32_t)a32_callx(c, a32_sym("files"), &d, 1), 11111);
    check("gmtime_r", CALL0("times"), 1231114);
    check("setjmp/longjmp", CALL0("jumps"), 133);
    check("qsort calling guest code", CALL0("sorts"), 123456789);
    check("mmap", CALL0("maps"), 15);
    check("strtok_r", CALL0("tokens"), 36);
    check("getenv", CALL0("env"), 1);
    printf("a32 test7: %d of %d checks agree\n", runs - fails, runs);
    return fails != 0;
}
