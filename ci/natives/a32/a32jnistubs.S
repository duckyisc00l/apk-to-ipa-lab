// a32 JNI bridge, host side of guest natives: 2048 stubs the Java runtime calls as ordinary 64-bit functions.
// Stub k puts k in x9 and joins the common part, which hands its argument registers and the caller's stack
// arguments to a32jn_enter (a32jni.c). The result comes back in x0 and, for float and double results, in d0 too.
#ifdef __APPLE__
#define SYM(x) _##x
#else
#define SYM(x) x
#endif
.text
.p2align 3
a32jn_base:
.set k, 0
.rept 2048
    mov x9, #k
    b SYM(a32jn_common)
.set k, k + 1
.endr

.globl SYM(a32jn_common)   // also the entry of a32java.py's Java_* functions
SYM(a32jn_common):
    stp x29, x30, [sp, #-144]!
    mov x29, sp
    stp x0, x1, [sp, #16]
    stp x2, x3, [sp, #32]
    stp x4, x5, [sp, #48]
    stp x6, x7, [sp, #64]
    stp d0, d1, [sp, #80]
    stp d2, d3, [sp, #96]
    stp d4, d5, [sp, #112]
    stp d6, d7, [sp, #128]
    mov x0, x9
    add x1, sp, #16
    add x2, sp, #80
    add x3, sp, #144
    bl SYM(a32jn_enter)
    fmov d0, x0
    ldp x29, x30, [sp], #144
    ret

.data
.p2align 3
.globl SYM(a32jn_stubs)
SYM(a32jn_stubs):
.set k, 0
.rept 2048
    .quad a32jn_base + 8 * k
.set k, k + 1
.endr
