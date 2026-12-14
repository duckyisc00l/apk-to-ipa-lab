// AAPCS64 (Android) variadic calls arrive with the variable arguments in registers x<n>..x7 / q0..q7 and then on the
// stack; Apple's arm64 ABI puts every variable argument on the stack. LXVAR builds an Android-style va_list from the
// registers and calls a C function that takes (uint64_t gr[8], struct lx_va *ap).
.text
.macro LXVAR name, impl, ngr, nvr
.globl _lxs_\name
.p2align 2
_lxs_\name:
  stp x29, x30, [sp, #-16]!
  mov x29, sp
  sub sp, sp, #(64+128+32)
  stp x0, x1, [sp, #0]
  stp x2, x3, [sp, #16]
  stp x4, x5, [sp, #32]
  stp x6, x7, [sp, #48]
  stp q0, q1, [sp, #64]
  stp q2, q3, [sp, #96]
  stp q4, q5, [sp, #128]
  stp q6, q7, [sp, #160]
  // lx_va at sp+192: stack, gr_top, vr_top, gr_offs, vr_offs
  add x9, x29, #16
  str x9, [sp, #192]
  add x9, sp, #64
  str x9, [sp, #200]
  add x9, sp, #192
  str x9, [sp, #208]
  mov w9, #(-(8-\ngr)*8)
  str w9, [sp, #216]
  mov w9, #(-(8-\nvr)*16)
  str w9, [sp, #220]
  mov x0, sp
  add x1, sp, #192
  bl _\impl
  mov sp, x29
  ldp x29, x30, [sp], #16
  ret
.endm

LXVAR snprintf, lxv_snprintf, 3, 0
LXVAR sprintf, lxv_sprintf, 2, 0
LXVAR printf, lxv_printf, 1, 0
LXVAR fprintf, lxv_fprintf, 2, 0
LXVAR dprintf, lxv_dprintf, 2, 0
LXVAR asprintf, lxv_asprintf, 2, 0
LXVAR sscanf, lxv_sscanf, 2, 0
LXVAR fscanf, lxv_fscanf, 2, 0
LXVAR swprintf, lxv_swprintf, 3, 0
LXVAR __android_log_print, lxv_android_log_print, 3, 0
LXVAR __android_log_assert, lxv_android_log_assert, 3, 0
LXVAR open, lxv_open, 2, 0
LXVAR openat, lxv_openat, 3, 0
LXVAR open64, lxv_open, 2, 0
LXVAR openat64, lxv_openat, 3, 0
LXVAR fcntl, lxv_fcntl, 2, 0
LXVAR ioctl, lxv_ioctl, 2, 0
LXVAR syslog, lxv_syslog, 2, 0
LXVAR __sprintf_chk, lxv_sprintf_chk, 4, 0
LXVAR __snprintf_chk, lxv_snprintf_chk, 5, 0
LXVAR __vsnprintf_chk_dummy, lxv_snprintf, 3, 0

// a translated library called an Android function the shim does not have: x16 holds its name
.globl _lxs_missing
.p2align 2
_lxs_missing:
  stp x29, x30, [sp, #-16]!
  mov x29, sp
  mov x0, x16
  bl _lxs_missing_c
  mov x0, #0
  ldp x29, x30, [sp], #16
  ret

// JNI variadic calls (named explicitly: these are table entries, not Android symbols)
.macro LXVARN label, impl, ngr
.globl _\label
.p2align 2
_\label:
  stp x29, x30, [sp, #-16]!
  mov x29, sp
  sub sp, sp, #(64+128+32)
  stp x0, x1, [sp, #0]
  stp x2, x3, [sp, #16]
  stp x4, x5, [sp, #32]
  stp x6, x7, [sp, #48]
  stp q0, q1, [sp, #64]
  stp q2, q3, [sp, #96]
  stp q4, q5, [sp, #128]
  stp q6, q7, [sp, #160]
  add x9, x29, #16
  str x9, [sp, #192]
  add x9, sp, #64
  str x9, [sp, #200]
  add x9, sp, #192
  str x9, [sp, #208]
  mov w9, #(-(8-\ngr)*8)
  str w9, [sp, #216]
  mov w9, #-128
  str w9, [sp, #220]
  mov x0, sp
  add x1, sp, #192
  bl _\impl
  mov sp, x29
  ldp x29, x30, [sp], #16
  ret
.endm
.irp t, object, boolean, byte, char, short, int, long, float, double, void
LXVARN lxjv_call_\t, lxv_call_\t, 3
LXVARN lxjv_nv_\t, lxv_nv_\t, 4
LXVARN lxjv_st_\t, lxv_st_\t, 3
.endr
LXVARN lxjv_newobject, lxv_newobject, 3
