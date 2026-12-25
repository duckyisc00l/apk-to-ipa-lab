// a32 runtime: entering and leaving recompiled 32-bit code, the dispatcher (guest address -> host code), and the
// ARM run-time ABI helpers the guest calls (division, memcpy...), which work on the guest's own registers.
// Register use while guest code runs: w0-w12 guest r0-r12, w13 sp, w14 lr, x27 context, x28 window base;
// x15-x17 and x19-x26 scratch. Context (struct a32ctx): +0 window base, +8 guest sp, +16 guest thread pointer.
#ifdef __APPLE__
#define SYM(x) _##x
#define PAGEOFF(x) x@PAGEOFF
#define PAGE(x) x@PAGE
#else
#define SYM(x) x
#define PAGEOFF(x) :lo12:x
#define PAGE(x) x
#endif
#define THUNK_BASE 0xFFFE0000
#define EXIT_MARK 0xFFFFFFF0

.text
.p2align 2

// uint64_t a32_call(struct a32ctx *c, uint32_t pc, uint32_t r0, uint32_t r1, uint32_t r2, uint32_t r3)
// runs guest code from pc until it returns; gives r0 | r1 << 32
.globl SYM(a32_call)
SYM(a32_call):
    stp x29, x30, [sp, #-160]!
    mov x29, sp
    stp x19, x20, [sp, #16]
    stp x21, x22, [sp, #32]
    stp x23, x24, [sp, #48]
    stp x25, x26, [sp, #64]
    stp x27, x28, [sp, #80]
    stp d8, d9, [sp, #96]
    stp d10, d11, [sp, #112]
    stp d12, d13, [sp, #128]
    stp d14, d15, [sp, #144]
    mov x27, x0
    ldr x28, [x27]
    mov w16, w1
    mov w0, w2
    mov w1, w3
    mov w2, w4
    mov w3, w5
    ldr w13, [x27, #8]
    mov w14, #EXIT_MARK
    b SYM(a32_dispatch)

a32_exit:
    str w13, [x27, #8]
    mov w0, w0
    orr x0, x0, x1, lsl #32
    ldp x19, x20, [sp, #16]
    ldp x21, x22, [sp, #32]
    ldp x23, x24, [sp, #48]
    ldp x25, x26, [sp, #64]
    ldp x27, x28, [sp, #80]
    ldp d8, d9, [sp, #96]
    ldp d10, d11, [sp, #112]
    ldp d12, d13, [sp, #128]
    ldp d14, d15, [sp, #144]
    ldp x29, x30, [sp], #160
    ret

// from here to a32_rt_live_hi the guest's registers are in host w0-w14 (the host_sig rule in a32sys_hand.c), but
// for the windows a32_cwN_lo..hi after a call into C, where the context holds them
.globl SYM(a32_rt_live_lo)
SYM(a32_rt_live_lo):
// w16 = guest address to continue at. Keeps the flags (a conditional return still needs none, but a guest may
// branch through a pointer between a compare and its use).
.globl SYM(a32_dispatch)
.globl a32_dispatch
SYM(a32_dispatch):
a32_dispatch:
    mov w17, #(THUNK_BASE & 0xFFFF)
    movk w17, #(THUNK_BASE >> 16), lsl #16
    cmp w16, w17
    b.hs a32_special_flags
    mov w26, w16                  // the address as given (bit 0: Thumb), for the interpreter
    and w16, w16, #0xFFFFFFFE
    // cache: 64K entries of (guest << 32 | host offset), index = (addr >> 1) & 0xFFFF
    adrp x17, PAGE(a32_cache)
    add x17, x17, PAGEOFF(a32_cache)
    ubfx x15, x16, #1, #16
    ldr x15, [x17, x15, lsl #3]
    lsr x19, x15, #32
    cmp w19, w16
    b.ne a32_miss
    cbz x15, a32_miss
    adrp x17, PAGE(SYM(a32_code_base))
    add x17, x17, PAGEOFF(SYM(a32_code_base))
    add x17, x17, w15, uxtw
    br x17
// NOTE: the cmps above clobber the guest's flags. Guests branch through pointers at returns and calls, where
// compilers keep no flags alive, so this is accepted for now (see a32.py notes).

a32_miss:   // binary search in a32_table (pairs of u32: guest, host offset), then fill the cache
    adrp x17, PAGE(SYM(a32_table))
    add x17, x17, PAGEOFF(SYM(a32_table))
    adrp x19, PAGE(SYM(a32_table_n))
    ldr w19, [x19, PAGEOFF(SYM(a32_table_n))]
    mov w20, #0                   // lo
    mov w21, w19                  // hi (exclusive)
1:  cmp w20, w21
    b.hs a32_not_found
    add w22, w20, w21
    lsr w22, w22, #1
    add x23, x17, x22, lsl #3
    ldr w23, [x23]
    cmp w23, w16
    b.eq 2f
    b.lo 3f
    mov w21, w22
    b 1b
3:  add w20, w22, #1
    b 1b
2:  add x23, x17, x22, lsl #3
    ldr w24, [x23, #4]            // host offset
    // cache it
    adrp x17, PAGE(a32_cache)
    add x17, x17, PAGEOFF(a32_cache)
    ubfx x15, x16, #1, #16
    mov w25, w16
    lsl x25, x25, #32
    orr x25, x25, x24
    str x25, [x17, x15, lsl #3]
    adrp x17, PAGE(SYM(a32_code_base))
    add x17, x17, PAGEOFF(SYM(a32_code_base))
    add x17, x17, w24, uxtw
    br x17

a32_not_found:
    // w16 = guest address with no recompiled code: code made at run time (a JIT's). The guest's registers go to the
    // context, a32_interp (a32interp.c) runs the code until it reaches recompiled code, an import or the exit, and the
    // dispatcher goes on from the address it gives back.
    stp w0, w1, [x27, #64]
    stp w2, w3, [x27, #72]
    stp w4, w5, [x27, #80]
    stp w6, w7, [x27, #88]
    stp w8, w9, [x27, #96]
    stp w10, w11, [x27, #104]
    stp w12, w13, [x27, #112]
    str w14, [x27, #120]
    str w13, [x27, #8]
    mrs x15, nzcv
    str x15, [x27, #128]
    add x17, x27, #208
    st1 {v0.16b, v1.16b, v2.16b, v3.16b}, [x17], #64
    st1 {v4.16b, v5.16b, v6.16b, v7.16b}, [x17], #64
    st1 {v8.16b, v9.16b, v10.16b, v11.16b}, [x17], #64
    st1 {v12.16b, v13.16b, v14.16b, v15.16b}, [x17]
    mov w1, w26
    mov x0, x27
    bl SYM(a32_interp)
.globl SYM(a32_cw2_lo)
SYM(a32_cw2_lo):
    mov w16, w0
    add x17, x27, #208
    ld1 {v0.16b, v1.16b, v2.16b, v3.16b}, [x17], #64
    ld1 {v4.16b, v5.16b, v6.16b, v7.16b}, [x17], #64
    ld1 {v8.16b, v9.16b, v10.16b, v11.16b}, [x17], #64
    ld1 {v12.16b, v13.16b, v14.16b, v15.16b}, [x17]
    ldr x15, [x27, #128]
    msr nzcv, x15
    ldp w0, w1, [x27, #64]
    ldp w2, w3, [x27, #72]
    ldp w4, w5, [x27, #80]
    ldp w6, w7, [x27, #88]
    ldp w8, w9, [x27, #96]
    ldp w10, w11, [x27, #104]
    ldp w12, w13, [x27, #112]
    ldr w14, [x27, #120]
.globl SYM(a32_cw2_hi)
SYM(a32_cw2_hi):
    b a32_dispatch

.globl a32_svc_entry
a32_svc_entry:
    // a raw system call: w16 = the guest address after the svc. The guest's registers go to the context as for
    // a32_not_found, a32_svc (a32sys_hand.c) does the call by r7 and gives back where to go on
    stp w0, w1, [x27, #64]
    stp w2, w3, [x27, #72]
    stp w4, w5, [x27, #80]
    stp w6, w7, [x27, #88]
    stp w8, w9, [x27, #96]
    stp w10, w11, [x27, #104]
    stp w12, w13, [x27, #112]
    str w14, [x27, #120]
    str w13, [x27, #8]
    mrs x15, nzcv
    str x15, [x27, #128]
    mov w1, w16
    mov x0, x27
    bl SYM(a32_svc)
.globl SYM(a32_cw3_lo)
SYM(a32_cw3_lo):
    mov w16, w0
    ldr x15, [x27, #128]
    msr nzcv, x15
    ldp w0, w1, [x27, #64]
    ldp w2, w3, [x27, #72]
    ldp w4, w5, [x27, #80]
    ldp w6, w7, [x27, #88]
    ldp w8, w9, [x27, #96]
    ldp w10, w11, [x27, #104]
    ldp w12, w13, [x27, #112]
    ldr w14, [x27, #120]
.globl SYM(a32_cw3_hi)
SYM(a32_cw3_hi):
    b a32_dispatch

.globl a32_probe_entry
a32_probe_entry:
    // bench only (A32_PROBES): w17 = the guest address; everything the guest can see is kept, then back to x30
    str x30, [x27, #32]
    str x15, [x27, #40]
    stp w0, w1, [x27, #64]
    stp w2, w3, [x27, #72]
    stp w4, w5, [x27, #80]
    stp w6, w7, [x27, #88]
    stp w8, w9, [x27, #96]
    stp w10, w11, [x27, #104]
    stp w12, w13, [x27, #112]
    str w14, [x27, #120]
    mrs x15, nzcv
    str x15, [x27, #128]
    add x15, x27, #208
    st1 {v0.2d, v1.2d, v2.2d, v3.2d}, [x15], #64
    st1 {v4.2d, v5.2d, v6.2d, v7.2d}, [x15], #64
    st1 {v8.2d, v9.2d, v10.2d, v11.2d}, [x15], #64
    st1 {v12.2d, v13.2d, v14.2d, v15.2d}, [x15]
    mov w1, w17
    mov x0, x27
    bl SYM(a32_probe)
.globl SYM(a32_cw4_lo)
SYM(a32_cw4_lo):
    add x15, x27, #208
    ld1 {v0.2d, v1.2d, v2.2d, v3.2d}, [x15], #64
    ld1 {v4.2d, v5.2d, v6.2d, v7.2d}, [x15], #64
    ld1 {v8.2d, v9.2d, v10.2d, v11.2d}, [x15], #64
    ld1 {v12.2d, v13.2d, v14.2d, v15.2d}, [x15]
    ldr x15, [x27, #128]
    msr nzcv, x15
    ldp w0, w1, [x27, #64]
    ldp w2, w3, [x27, #72]
    ldp w4, w5, [x27, #80]
    ldp w6, w7, [x27, #88]
    ldp w8, w9, [x27, #96]
    ldp w10, w11, [x27, #104]
    ldp w12, w13, [x27, #112]
    ldr w14, [x27, #120]
.globl SYM(a32_cw4_hi)
SYM(a32_cw4_hi):
    ldr x15, [x27, #40]
    ldr x30, [x27, #32]
    ret

.globl a32_untranslated
a32_untranslated:
    mov w1, w16
    mov x0, x27
    bl SYM(a32_fault_untranslated)
    brk #2

.globl a32_trap
a32_trap:
    mov w1, w16
    mov x0, x27
    bl SYM(a32_fault_trap)
    brk #3

a32_special_flags:
    mov w17, #EXIT_MARK
    cmp w16, w17
    b.eq a32_exit
    // an import: THUNK_BASE + 16 * index -> a32_thunk_table[index]
    mov w17, #(THUNK_BASE & 0xFFFF)
    movk w17, #(THUNK_BASE >> 16), lsl #16
    sub w16, w16, w17
    lsr w16, w16, #4
    adrp x17, PAGE(SYM(a32_thunk_table))
    add x17, x17, PAGEOFF(SYM(a32_thunk_table))
    ldr x17, [x17, x16, lsl #3]
    cbz x17, a32_try_c
    br x17
a32_try_c:            // a C handler for this import: save the guest's registers, call handler(ctx), restore
    adrp x17, PAGE(SYM(a32_chandler_table))
    add x17, x17, PAGEOFF(SYM(a32_chandler_table))
    ldr x17, [x17, x16, lsl #3]
    cbz x17, a32_no_thunk
    stp w0, w1, [x27, #64]
    stp w2, w3, [x27, #72]
    stp w4, w5, [x27, #80]
    stp w6, w7, [x27, #88]
    stp w8, w9, [x27, #96]
    stp w10, w11, [x27, #104]
    stp w12, w13, [x27, #112]
    str w14, [x27, #120]
    str w13, [x27, #8]            // guest sp, for a callback into the guest from the handler
    mrs x15, nzcv
    str x15, [x27, #128]
    stp q4, q5, [x27, #144]       // guest d8-d15 (callee-saved there) live in v4-v7, which C may change
    stp q6, q7, [x27, #176]
    mov x0, x27
    blr x17
.globl SYM(a32_cw1_lo)
SYM(a32_cw1_lo):
    ldp q4, q5, [x27, #144]
    ldp q6, q7, [x27, #176]
    ldr x15, [x27, #128]
    msr nzcv, x15
    ldp w0, w1, [x27, #64]
    ldp w2, w3, [x27, #72]
    ldp w4, w5, [x27, #80]
    ldp w6, w7, [x27, #88]
    ldp w8, w9, [x27, #96]
    ldp w10, w11, [x27, #104]
    ldp w12, w13, [x27, #112]
    ldr w14, [x27, #120]
.globl SYM(a32_cw1_hi)
SYM(a32_cw1_hi):
    mov w16, w14
    b a32_dispatch
a32_no_thunk:
    mov w1, w16
    mov x0, x27
    bl SYM(a32_fault_import)
    brk #4

// ---- ARM run-time ABI helpers, on guest registers; return with "mov w16, w14; b a32_dispatch" ----
.macro RET
    mov w16, w14
    b a32_dispatch
.endm
.globl SYM(a32_rt_idiv)
.globl a32_rt_idiv
SYM(a32_rt_idiv):
a32_rt_idiv:          // r0 = r0 / r1 (signed)
    cbz w1, 1f
    sdiv w0, w0, w1
    RET
1:  mov w0, #0
    RET
.globl SYM(a32_rt_uidiv)
.globl a32_rt_uidiv
SYM(a32_rt_uidiv):
a32_rt_uidiv:
    cbz w1, 1f
    udiv w0, w0, w1
    RET
1:  mov w0, #0
    RET
.globl SYM(a32_rt_idivmod)
.globl a32_rt_idivmod
SYM(a32_rt_idivmod):
a32_rt_idivmod:       // r0 = q, r1 = r
    cbz w1, 1f
    sdiv w15, w0, w1
    msub w1, w15, w1, w0
    mov w0, w15
    RET
1:  mov w1, w0
    mov w0, #0
    RET
.globl SYM(a32_rt_uidivmod)
.globl a32_rt_uidivmod
SYM(a32_rt_uidivmod):
a32_rt_uidivmod:
    cbz w1, 1f
    udiv w15, w0, w1
    msub w1, w15, w1, w0
    mov w0, w15
    RET
1:  mov w1, w0
    mov w0, #0
    RET
.globl SYM(a32_rt_ldivmod)
.globl a32_rt_ldivmod
SYM(a32_rt_ldivmod):
a32_rt_ldivmod:       // {r0,r1} / {r2,r3}: q in r0:r1, rem in r2:r3 (signed)
    mov w15, w0
    bfi x15, x1, #32, #32
    mov w17, w2
    bfi x17, x3, #32, #32
    cbz x17, 1f
    sdiv x19, x15, x17
    msub x20, x19, x17, x15
    b 2f
1:  mov x19, #0
    mov x20, x15
2:  mov w0, w19
    lsr x19, x19, #32
    mov w1, w19
    mov w2, w20
    lsr x20, x20, #32
    mov w3, w20
    RET
.globl SYM(a32_rt_uldivmod)
.globl a32_rt_uldivmod
SYM(a32_rt_uldivmod):
a32_rt_uldivmod:
    mov w15, w0
    bfi x15, x1, #32, #32
    mov w17, w2
    bfi x17, x3, #32, #32
    cbz x17, 1f
    udiv x19, x15, x17
    msub x20, x19, x17, x15
    b 2f
1:  mov x19, #0
    mov x20, x15
2:  mov w0, w19
    lsr x19, x19, #32
    mov w1, w19
    mov w2, w20
    lsr x20, x20, #32
    mov w3, w20
    RET
.globl SYM(a32_rt_llsl)
.globl a32_rt_llsl
SYM(a32_rt_llsl):
a32_rt_llsl:          // {r0,r1} << r2
    mov w15, w0
    bfi x15, x1, #32, #32
    and w2, w2, #0xff
    cmp w2, #63
    b.hi 1f
    lsl x15, x15, x2
    b 2f
1:  mov x15, #0
2:  mov w0, w15
    lsr x15, x15, #32
    mov w1, w15
    RET
.globl SYM(a32_rt_llsr)
.globl a32_rt_llsr
SYM(a32_rt_llsr):
a32_rt_llsr:
    mov w15, w0
    bfi x15, x1, #32, #32
    and w2, w2, #0xff
    cmp w2, #63
    b.hi 1f
    lsr x15, x15, x2
    b 2f
1:  mov x15, #0
2:  mov w0, w15
    lsr x15, x15, #32
    mov w1, w15
    RET
.globl SYM(a32_rt_lasr)
.globl a32_rt_lasr
SYM(a32_rt_lasr):
a32_rt_lasr:
    mov w15, w0
    bfi x15, x1, #32, #32
    and w2, w2, #0xff
    cmp w2, #63
    mov w17, #63
    csel w2, w2, w17, ls
    asr x15, x15, x2
    mov w0, w15
    lsr x15, x15, #32
    mov w1, w15
    RET
// memcpy/memmove/memset family (r0 dst, r1 src or value, r2 n; __aeabi_memset is (dst, n, value))
.globl SYM(a32_rt_memmove)
.globl a32_rt_memmove
SYM(a32_rt_memmove):
a32_rt_memmove:       // copies r2 bytes from r1 to r0, overlap-safe (byte loop; good enough for now)
    cbz w2, 3f
    cmp w0, w1
    b.hi 2f
    mov w15, #0
1:  add w17, w1, w15
    ldrb w19, [x28, w17, uxtw]
    add w17, w0, w15
    strb w19, [x28, w17, uxtw]
    add w15, w15, #1
    cmp w15, w2
    b.lo 1b
    RET
2:  mov w15, w2
4:  sub w15, w15, #1
    add w17, w1, w15
    ldrb w19, [x28, w17, uxtw]
    add w17, w0, w15
    strb w19, [x28, w17, uxtw]
    cbnz w15, 4b
3:  RET
.globl SYM(a32_rt_aeabi_memset)
.globl a32_rt_aeabi_memset
SYM(a32_rt_aeabi_memset):
a32_rt_aeabi_memset:  // (dst, n, value)
    cbz w1, 2f
    mov w15, #0
1:  add w17, w0, w15
    strb w2, [x28, w17, uxtw]
    add w15, w15, #1
    cmp w15, w1
    b.lo 1b
2:  RET
.globl SYM(a32_rt_aeabi_memclr)
.globl a32_rt_aeabi_memclr
SYM(a32_rt_aeabi_memclr):
a32_rt_aeabi_memclr:  // (dst, n)
    mov w2, #0
    b a32_rt_aeabi_memset

.globl SYM(a32_rt_live_hi)
SYM(a32_rt_live_hi):

.data
.p2align 3
.globl SYM(a32_thunk_table)
SYM(a32_thunk_table):
    .space 8 * 4096
.globl SYM(a32_chandler_table)
SYM(a32_chandler_table):
    .space 8 * 4096
.bss
.p2align 4
a32_cache:
    .space 8 * 65536
