// a32 test 10: the rest of the C library, from 32-bit code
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
#define CALL0(f) (int32_t)a32_callx(c, a32_sym(f), NULL, 0)
    check("sscanf", CALL0("scans"), 8111111);
    check("vasprintf", CALL0("prints"), 1);
    check("zlib round trip and crc32", CALL0("zips"), 111);
    check("UTF-8", CALL0("utf8"), 11);
    check("memmem, memrchr, modf, sincos", CALL0("strs"), 1111);
    check("readv and writev", CALL0("vecs"), 11111);
    check("getaddrinfo, statvfs", CALL0("names"), 11);
    check("futex wait and wake", CALL0("futexes"), 111);
    check("/proc/cpuinfo as ARMv7", CALL0("cpuinfo"), 11);
    check("signals between threads", CALL0("sigs"), 11111);
    check("signals in the dispatcher leave the guest's frames alone", CALL0("dispatch_sigs"), 1000);
    printf("a32 test10: %d of %d checks agree\n", runs - fails, runs);
    return fails != 0;
}
