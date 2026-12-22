// the few pieces of the bench that must be assembly
.text
.hidden bench_missing_c
.hidden bench_tlsdesc_c
// a function no library here has: x16 = its name; says so once and answers 0
.globl bench_missing_asm
.hidden bench_missing_asm
.p2align 2
bench_missing_asm:
  stp x29, x30, [sp, #-16]!
  mov x29, sp
  mov x0, x16
  bl bench_missing_c
  mov x0, #0
  ldp x29, x30, [sp], #16
  ret
// BENCH_TRACE: x16 = {name, function}; says the call with its first four values, then makes it
.hidden bench_trace_c
.globl bench_trace_asm
.hidden bench_trace_asm
.p2align 2
bench_trace_asm:
  sub sp, sp, #224
  stp x0, x1, [sp, #0]
  stp x2, x3, [sp, #16]
  stp x4, x5, [sp, #32]
  stp x6, x7, [sp, #48]
  stp x8, x30, [sp, #64]
  stp x16, x29, [sp, #80]
  stp q0, q1, [sp, #96]
  stp q2, q3, [sp, #128]
  stp q4, q5, [sp, #160]
  stp q6, q7, [sp, #192]
  add x29, sp, #80
  mov x0, x16
  mov x1, sp
  mov x2, x30
  bl bench_trace_c
  ldp q0, q1, [sp, #96]
  ldp q2, q3, [sp, #128]
  ldp q4, q5, [sp, #160]
  ldp q6, q7, [sp, #192]
  ldp x16, x29, [sp, #80]
  ldp x8, x30, [sp, #64]
  ldp x6, x7, [sp, #48]
  ldp x4, x5, [sp, #32]
  ldp x2, x3, [sp, #16]
  ldp x0, x1, [sp, #0]
  add sp, sp, #224
  ldr x17, [x16, #8]
  br x17
// thread-local access through a descriptor: x0 = descriptor in, offset from the thread pointer out, and no other
// register may change
.globl bench_tlsdesc_asm
.hidden bench_tlsdesc_asm
.p2align 2
bench_tlsdesc_asm:
  sub sp, sp, #(31*8+8 + 32*16 + 32)
  stp x1, x2, [sp, #0]
  stp x3, x4, [sp, #16]
  stp x5, x6, [sp, #32]
  stp x7, x8, [sp, #48]
  stp x9, x10, [sp, #64]
  stp x11, x12, [sp, #80]
  stp x13, x14, [sp, #96]
  stp x15, x16, [sp, #112]
  stp x17, x18, [sp, #128]
  stp x29, x30, [sp, #144]
  mrs x1, nzcv
  mrs x2, fpcr
  mrs x3, fpsr
  stp x1, x2, [sp, #160]
  str x3, [sp, #176]
  stp q0, q1, [sp, #192]
  stp q2, q3, [sp, #224]
  stp q4, q5, [sp, #256]
  stp q6, q7, [sp, #288]
  stp q16, q17, [sp, #320]
  stp q18, q19, [sp, #352]
  stp q20, q21, [sp, #384]
  stp q22, q23, [sp, #416]
  stp q24, q25, [sp, #448]
  stp q26, q27, [sp, #480]
  stp q28, q29, [sp, #512]
  stp q30, q31, [sp, #544]
  add x29, sp, #144
  ldr x0, [x0, #8]
  bl bench_tlsdesc_c
  ldp q0, q1, [sp, #192]
  ldp q2, q3, [sp, #224]
  ldp q4, q5, [sp, #256]
  ldp q6, q7, [sp, #288]
  ldp q16, q17, [sp, #320]
  ldp q18, q19, [sp, #352]
  ldp q20, q21, [sp, #384]
  ldp q22, q23, [sp, #416]
  ldp q24, q25, [sp, #448]
  ldp q26, q27, [sp, #480]
  ldp q28, q29, [sp, #512]
  ldp q30, q31, [sp, #544]
  ldp x1, x2, [sp, #160]
  ldr x3, [sp, #176]
  msr nzcv, x1
  msr fpcr, x2
  msr fpsr, x3
  ldp x1, x2, [sp, #0]
  ldp x3, x4, [sp, #16]
  ldp x5, x6, [sp, #32]
  ldp x7, x8, [sp, #48]
  ldp x9, x10, [sp, #64]
  ldp x11, x12, [sp, #80]
  ldp x13, x14, [sp, #96]
  ldp x15, x16, [sp, #112]
  ldp x17, x18, [sp, #128]
  ldp x29, x30, [sp, #144]
  add sp, sp, #(31*8+8 + 32*16 + 32)
  ret
// Android's jmp_buf is 256 bytes, Linux's own needs 312: these keep to the registers a call must keep (176 bytes)
.macro ALIAS n
.globl \n
.type \n, %function
\n:
.endm
.p2align 2
ALIAS lxs_setjmp
ALIAS lxs__setjmp
ALIAS lxs_sigsetjmp
  stp x19, x20, [x0, #0]
  stp x21, x22, [x0, #16]
  stp x23, x24, [x0, #32]
  stp x25, x26, [x0, #48]
  stp x27, x28, [x0, #64]
  stp x29, x30, [x0, #80]
  mov x2, sp
  str x2, [x0, #96]
  stp d8, d9, [x0, #112]
  stp d10, d11, [x0, #128]
  stp d12, d13, [x0, #144]
  stp d14, d15, [x0, #160]
  mov w0, #0
  ret
.p2align 2
ALIAS lxs_longjmp
ALIAS lxs__longjmp
ALIAS lxs_siglongjmp
  ldp x19, x20, [x0, #0]
  ldp x21, x22, [x0, #16]
  ldp x23, x24, [x0, #32]
  ldp x25, x26, [x0, #48]
  ldp x27, x28, [x0, #64]
  ldp x29, x30, [x0, #80]
  ldr x2, [x0, #96]
  mov sp, x2
  ldp d8, d9, [x0, #112]
  ldp d10, d11, [x0, #128]
  ldp d12, d13, [x0, #144]
  ldp d14, d15, [x0, #160]
  cmp w1, #0
  csinc w0, w1, wzr, ne
  ret
.section .note.GNU-stack,"",%progbits
