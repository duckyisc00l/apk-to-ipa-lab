/* Loaded first (LD_PRELOAD), so its thread-local block is the first one after glibc's 16-byte thread header. Android
   code reads its stack-guard word straight from "thread pointer + 0x28" (bionic's slot 5) and may use the slots around
   it; with this block in that place every thread has a constant guard there and nobody else's data. The rest is room
   for libraries that use fixed-offset thread-locals (loader.c hands it out). */
#include <stdint.h>
#include <stdio.h>
__attribute__((aligned(16), visibility("default"), tls_model("initial-exec"))) _Thread_local uint64_t bench_slots[512] =
  { 0, 0, 0, 0x5ADC0FFEE15CA7E5ull };
__attribute__((visibility("default"))) long bench_slots_offset(void) { return (char *)bench_slots - (char *)__builtin_thread_pointer(); }
