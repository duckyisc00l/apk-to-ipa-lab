// made by gen_gl.py from a32gl.txt: do not edit
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "a32sys.h"
#include "a32gl.h"
void lxs_glGetIntegerv(unsigned, void *) __attribute__((weak));   // which buffers are bound (pointer or offset)
extern unsigned long a32gl_draws; extern uint64_t a32gl_verts;   // a32ndk.c's frame report

void lxs_glActiveTexture(unsigned) __attribute__((weak));
static void g_glActiveTexture(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glActiveTexture) { a32gl_missing("glActiveTexture"); return; }
    lxs_glActiveTexture(a0);
}
void lxs_glAttachShader(unsigned, unsigned) __attribute__((weak));
static void g_glAttachShader(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glAttachShader) { a32gl_missing("glAttachShader"); return; }
    lxs_glAttachShader(a0, a1);
}
void lxs_glBeginQuery(unsigned, unsigned) __attribute__((weak));
static void g_glBeginQuery(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glBeginQuery) { a32gl_missing("glBeginQuery"); return; }
    lxs_glBeginQuery(a0, a1);
}
void lxs_glBeginTransformFeedback(unsigned) __attribute__((weak));
static void g_glBeginTransformFeedback(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glBeginTransformFeedback) { a32gl_missing("glBeginTransformFeedback"); return; }
    lxs_glBeginTransformFeedback(a0);
}
void lxs_glBindAttribLocation(unsigned, unsigned, void *) __attribute__((weak));
static void g_glBindAttribLocation(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glBindAttribLocation) { a32gl_missing("glBindAttribLocation"); return; }
    lxs_glBindAttribLocation(a0, a1, a2);
}
void lxs_glBindBuffer(unsigned, unsigned) __attribute__((weak));
static void g_glBindBuffer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glBindBuffer) { a32gl_missing("glBindBuffer"); return; }
    lxs_glBindBuffer(a0, a1);
}
void lxs_glBindBufferBase(unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glBindBufferBase(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    if (!lxs_glBindBufferBase) { a32gl_missing("glBindBufferBase"); return; }
    lxs_glBindBufferBase(a0, a1, a2);
}
void lxs_glBindBufferRange(unsigned, unsigned, unsigned, long, long) __attribute__((weak));
static void g_glBindBufferRange(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    long a3 = (long)(int32_t)a32cur_w(&k);
    long a4 = (long)(int32_t)a32cur_w(&k);
    if (!lxs_glBindBufferRange) { a32gl_missing("glBindBufferRange"); return; }
    lxs_glBindBufferRange(a0, a1, a2, a3, a4);
}
void lxs_glBindRenderbuffer(unsigned, unsigned) __attribute__((weak));
static void g_glBindRenderbuffer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glBindRenderbuffer) { a32gl_missing("glBindRenderbuffer"); return; }
    lxs_glBindRenderbuffer(a0, a1);
}
void lxs_glBindSampler(unsigned, unsigned) __attribute__((weak));
static void g_glBindSampler(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glBindSampler) { a32gl_missing("glBindSampler"); return; }
    lxs_glBindSampler(a0, a1);
}
void lxs_glBindTexture(unsigned, unsigned) __attribute__((weak));
static void g_glBindTexture(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glBindTexture) { a32gl_missing("glBindTexture"); return; }
    lxs_glBindTexture(a0, a1);
}
void lxs_glBindTransformFeedback(unsigned, unsigned) __attribute__((weak));
static void g_glBindTransformFeedback(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glBindTransformFeedback) { a32gl_missing("glBindTransformFeedback"); return; }
    lxs_glBindTransformFeedback(a0, a1);
}
void lxs_glBindVertexArray(unsigned) __attribute__((weak));
static void g_glBindVertexArray(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glBindVertexArray) { a32gl_missing("glBindVertexArray"); return; }
    lxs_glBindVertexArray(a0);
}
void lxs_glBlendColor(float, float, float, float) __attribute__((weak));
static void g_glBlendColor(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    float a3; { uint32_t b = a32cur_w(&k); memcpy(&a3, &b, 4); }
    if (!lxs_glBlendColor) { a32gl_missing("glBlendColor"); return; }
    lxs_glBlendColor(a0, a1, a2, a3);
}
void lxs_glBlendEquation(unsigned) __attribute__((weak));
static void g_glBlendEquation(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glBlendEquation) { a32gl_missing("glBlendEquation"); return; }
    lxs_glBlendEquation(a0);
}
void lxs_glBlendEquationSeparate(unsigned, unsigned) __attribute__((weak));
static void g_glBlendEquationSeparate(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glBlendEquationSeparate) { a32gl_missing("glBlendEquationSeparate"); return; }
    lxs_glBlendEquationSeparate(a0, a1);
}
void lxs_glBlendFunc(unsigned, unsigned) __attribute__((weak));
static void g_glBlendFunc(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glBlendFunc) { a32gl_missing("glBlendFunc"); return; }
    lxs_glBlendFunc(a0, a1);
}
void lxs_glBlendFuncSeparate(unsigned, unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glBlendFuncSeparate(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    if (!lxs_glBlendFuncSeparate) { a32gl_missing("glBlendFuncSeparate"); return; }
    lxs_glBlendFuncSeparate(a0, a1, a2, a3);
}
void lxs_glBufferData(unsigned, long, void *, unsigned) __attribute__((weak));
static void g_glBufferData(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    long a1 = (long)(int32_t)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    unsigned a3 = a32cur_w(&k);
    if (!lxs_glBufferData) { a32gl_missing("glBufferData"); return; }
    lxs_glBufferData(a0, a1, a2, a3);
}
void lxs_glBufferSubData(unsigned, long, long, void *) __attribute__((weak));
static void g_glBufferSubData(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    long a1 = (long)(int32_t)a32cur_w(&k);
    long a2 = (long)(int32_t)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glBufferSubData) { a32gl_missing("glBufferSubData"); return; }
    lxs_glBufferSubData(a0, a1, a2, a3);
}
unsigned lxs_glCheckFramebufferStatus(unsigned) __attribute__((weak));
static void g_glCheckFramebufferStatus(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glCheckFramebufferStatus) { a32gl_missing("glCheckFramebufferStatus"); return; }
    c->r[0] = (uint32_t)lxs_glCheckFramebufferStatus(a0);
}
void lxs_glClear(unsigned) __attribute__((weak));
static void g_glClear(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glClear) { a32gl_missing("glClear"); return; }
    lxs_glClear(a0);
}
void lxs_glClearBufferfi(unsigned, int, float, int) __attribute__((weak));
static void g_glClearBufferfi(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    int a3 = (int)a32cur_w(&k);
    if (!lxs_glClearBufferfi) { a32gl_missing("glClearBufferfi"); return; }
    lxs_glClearBufferfi(a0, a1, a2, a3);
}
void lxs_glClearBufferfv(unsigned, int, void *) __attribute__((weak));
static void g_glClearBufferfv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glClearBufferfv) { a32gl_missing("glClearBufferfv"); return; }
    lxs_glClearBufferfv(a0, a1, a2);
}
void lxs_glClearBufferiv(unsigned, int, void *) __attribute__((weak));
static void g_glClearBufferiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glClearBufferiv) { a32gl_missing("glClearBufferiv"); return; }
    lxs_glClearBufferiv(a0, a1, a2);
}
void lxs_glClearBufferuiv(unsigned, int, void *) __attribute__((weak));
static void g_glClearBufferuiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glClearBufferuiv) { a32gl_missing("glClearBufferuiv"); return; }
    lxs_glClearBufferuiv(a0, a1, a2);
}
void lxs_glClearColor(float, float, float, float) __attribute__((weak));
static void g_glClearColor(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    float a3; { uint32_t b = a32cur_w(&k); memcpy(&a3, &b, 4); }
    if (!lxs_glClearColor) { a32gl_missing("glClearColor"); return; }
    lxs_glClearColor(a0, a1, a2, a3);
}
void lxs_glClearDepthf(float) __attribute__((weak));
static void g_glClearDepthf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    if (!lxs_glClearDepthf) { a32gl_missing("glClearDepthf"); return; }
    lxs_glClearDepthf(a0);
}
void lxs_glClearStencil(int) __attribute__((weak));
static void g_glClearStencil(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    if (!lxs_glClearStencil) { a32gl_missing("glClearStencil"); return; }
    lxs_glClearStencil(a0);
}
unsigned lxs_glClientWaitSync(void *, unsigned, int64_t) __attribute__((weak));
static void g_glClientWaitSync(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    void *a0 = a32gl_sync_host(a32cur_w(&k));
    unsigned a1 = a32cur_w(&k);
    int64_t a2 = (int64_t)a32cur_q(&k);
    if (!lxs_glClientWaitSync) { a32gl_missing("glClientWaitSync"); return; }
    c->r[0] = (uint32_t)lxs_glClientWaitSync(a0, a1, a2);
}
void lxs_glColorMask(unsigned, unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glColorMask(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    if (!lxs_glColorMask) { a32gl_missing("glColorMask"); return; }
    lxs_glColorMask(a0, a1, a2, a3);
}
void lxs_glCompileShader(unsigned) __attribute__((weak));
static void g_glCompileShader(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glCompileShader) { a32gl_missing("glCompileShader"); return; }
    lxs_glCompileShader(a0);
}
void lxs_glCompressedTexImage2D(unsigned, int, unsigned, int, int, int, int, void *) __attribute__((weak));
static void g_glCompressedTexImage2D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    int a6 = (int)a32cur_w(&k);
    uint32_t g7 = a32cur_w(&k); void *a7 = g7 ? A32_G(c, g7) : NULL;
    if (!lxs_glCompressedTexImage2D) { a32gl_missing("glCompressedTexImage2D"); return; }
    lxs_glCompressedTexImage2D(a0, a1, a2, a3, a4, a5, a6, a7);
}
void lxs_glCompressedTexImage3D(unsigned, int, unsigned, int, int, int, int, int, void *) __attribute__((weak));
static void g_glCompressedTexImage3D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    int a6 = (int)a32cur_w(&k);
    int a7 = (int)a32cur_w(&k);
    uint32_t g8 = a32cur_w(&k); void *a8 = g8 ? A32_G(c, g8) : NULL;
    if (!lxs_glCompressedTexImage3D) { a32gl_missing("glCompressedTexImage3D"); return; }
    lxs_glCompressedTexImage3D(a0, a1, a2, a3, a4, a5, a6, a7, a8);
}
void lxs_glCompressedTexSubImage2D(unsigned, int, int, int, int, int, unsigned, int, void *) __attribute__((weak));
static void g_glCompressedTexSubImage2D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    unsigned a6 = a32cur_w(&k);
    int a7 = (int)a32cur_w(&k);
    uint32_t g8 = a32cur_w(&k); void *a8 = g8 ? A32_G(c, g8) : NULL;
    if (!lxs_glCompressedTexSubImage2D) { a32gl_missing("glCompressedTexSubImage2D"); return; }
    lxs_glCompressedTexSubImage2D(a0, a1, a2, a3, a4, a5, a6, a7, a8);
}
void lxs_glCopyBufferSubData(unsigned, unsigned, long, long, long) __attribute__((weak));
static void g_glCopyBufferSubData(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    long a2 = (long)(int32_t)a32cur_w(&k);
    long a3 = (long)(int32_t)a32cur_w(&k);
    long a4 = (long)(int32_t)a32cur_w(&k);
    if (!lxs_glCopyBufferSubData) { a32gl_missing("glCopyBufferSubData"); return; }
    lxs_glCopyBufferSubData(a0, a1, a2, a3, a4);
}
void lxs_glCopyTexImage2D(unsigned, int, unsigned, int, int, int, int, int) __attribute__((weak));
static void g_glCopyTexImage2D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    int a6 = (int)a32cur_w(&k);
    int a7 = (int)a32cur_w(&k);
    if (!lxs_glCopyTexImage2D) { a32gl_missing("glCopyTexImage2D"); return; }
    lxs_glCopyTexImage2D(a0, a1, a2, a3, a4, a5, a6, a7);
}
void lxs_glCopyTexSubImage2D(unsigned, int, int, int, int, int, int, int) __attribute__((weak));
static void g_glCopyTexSubImage2D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    int a6 = (int)a32cur_w(&k);
    int a7 = (int)a32cur_w(&k);
    if (!lxs_glCopyTexSubImage2D) { a32gl_missing("glCopyTexSubImage2D"); return; }
    lxs_glCopyTexSubImage2D(a0, a1, a2, a3, a4, a5, a6, a7);
}
void lxs_glCopyTexSubImage3D(unsigned, int, int, int, int, int, int, int, int) __attribute__((weak));
static void g_glCopyTexSubImage3D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    int a6 = (int)a32cur_w(&k);
    int a7 = (int)a32cur_w(&k);
    int a8 = (int)a32cur_w(&k);
    if (!lxs_glCopyTexSubImage3D) { a32gl_missing("glCopyTexSubImage3D"); return; }
    lxs_glCopyTexSubImage3D(a0, a1, a2, a3, a4, a5, a6, a7, a8);
}
unsigned lxs_glCreateProgram(void *) __attribute__((weak));
static void g_glCreateProgram(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    if (!lxs_glCreateProgram) { a32gl_missing("glCreateProgram"); return; }
    c->r[0] = (uint32_t)lxs_glCreateProgram(a0);
}
unsigned lxs_glCreateShader(unsigned) __attribute__((weak));
static void g_glCreateShader(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glCreateShader) { a32gl_missing("glCreateShader"); return; }
    c->r[0] = (uint32_t)lxs_glCreateShader(a0);
}
void lxs_glCullFace(unsigned) __attribute__((weak));
static void g_glCullFace(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glCullFace) { a32gl_missing("glCullFace"); return; }
    lxs_glCullFace(a0);
}
void lxs_glDeleteBuffers(int, void *) __attribute__((weak));
static void g_glDeleteBuffers(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glDeleteBuffers) { a32gl_missing("glDeleteBuffers"); return; }
    lxs_glDeleteBuffers(a0, a1);
}
void lxs_glDeleteFramebuffers(int, void *) __attribute__((weak));
static void g_glDeleteFramebuffers(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glDeleteFramebuffers) { a32gl_missing("glDeleteFramebuffers"); return; }
    lxs_glDeleteFramebuffers(a0, a1);
}
void lxs_glDeleteProgram(unsigned) __attribute__((weak));
static void g_glDeleteProgram(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glDeleteProgram) { a32gl_missing("glDeleteProgram"); return; }
    lxs_glDeleteProgram(a0);
}
void lxs_glDeleteQueries(int, void *) __attribute__((weak));
static void g_glDeleteQueries(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glDeleteQueries) { a32gl_missing("glDeleteQueries"); return; }
    lxs_glDeleteQueries(a0, a1);
}
void lxs_glDeleteRenderbuffers(int, void *) __attribute__((weak));
static void g_glDeleteRenderbuffers(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glDeleteRenderbuffers) { a32gl_missing("glDeleteRenderbuffers"); return; }
    lxs_glDeleteRenderbuffers(a0, a1);
}
void lxs_glDeleteSamplers(int, void *) __attribute__((weak));
static void g_glDeleteSamplers(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glDeleteSamplers) { a32gl_missing("glDeleteSamplers"); return; }
    lxs_glDeleteSamplers(a0, a1);
}
void lxs_glDeleteShader(unsigned) __attribute__((weak));
static void g_glDeleteShader(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glDeleteShader) { a32gl_missing("glDeleteShader"); return; }
    lxs_glDeleteShader(a0);
}
void lxs_glDeleteSync(void *) __attribute__((weak));
static void g_glDeleteSync(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    void *a0 = a32gl_sync_host(a32cur_w(&k));
    if (!lxs_glDeleteSync) { a32gl_missing("glDeleteSync"); return; }
    lxs_glDeleteSync(a0);
}
void lxs_glDeleteTextures(int, void *) __attribute__((weak));
static void g_glDeleteTextures(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glDeleteTextures) { a32gl_missing("glDeleteTextures"); return; }
    lxs_glDeleteTextures(a0, a1);
}
void lxs_glDeleteTransformFeedbacks(int, void *) __attribute__((weak));
static void g_glDeleteTransformFeedbacks(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glDeleteTransformFeedbacks) { a32gl_missing("glDeleteTransformFeedbacks"); return; }
    lxs_glDeleteTransformFeedbacks(a0, a1);
}
void lxs_glDeleteVertexArrays(int, void *) __attribute__((weak));
static void g_glDeleteVertexArrays(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glDeleteVertexArrays) { a32gl_missing("glDeleteVertexArrays"); return; }
    lxs_glDeleteVertexArrays(a0, a1);
}
void lxs_glDepthFunc(unsigned) __attribute__((weak));
static void g_glDepthFunc(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glDepthFunc) { a32gl_missing("glDepthFunc"); return; }
    lxs_glDepthFunc(a0);
}
void lxs_glDepthMask(unsigned) __attribute__((weak));
static void g_glDepthMask(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glDepthMask) { a32gl_missing("glDepthMask"); return; }
    lxs_glDepthMask(a0);
}
void lxs_glDepthRangef(float, float) __attribute__((weak));
static void g_glDepthRangef(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    if (!lxs_glDepthRangef) { a32gl_missing("glDepthRangef"); return; }
    lxs_glDepthRangef(a0, a1);
}
void lxs_glDetachShader(unsigned, unsigned) __attribute__((weak));
static void g_glDetachShader(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glDetachShader) { a32gl_missing("glDetachShader"); return; }
    lxs_glDetachShader(a0, a1);
}
void lxs_glDisable(unsigned) __attribute__((weak));
static void g_glDisable(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glDisable) { a32gl_missing("glDisable"); return; }
    lxs_glDisable(a0);
}
void lxs_glDisableVertexAttribArray(unsigned) __attribute__((weak));
static void g_glDisableVertexAttribArray(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glDisableVertexAttribArray) { a32gl_missing("glDisableVertexAttribArray"); return; }
    lxs_glDisableVertexAttribArray(a0);
}
void lxs_glDrawArrays(unsigned, int, int) __attribute__((weak));
static void g_glDrawArrays(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    a32gl_draws++; a32gl_verts += (uint64_t)(a2 > 0 ? a2 : 0);
    if (!lxs_glDrawArrays) { a32gl_missing("glDrawArrays"); return; }
    lxs_glDrawArrays(a0, a1, a2);
}
void lxs_glDrawArraysInstanced(unsigned, int, int, int) __attribute__((weak));
static void g_glDrawArraysInstanced(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    a32gl_draws++; a32gl_verts += (uint64_t)(a2 > 0 ? a2 : 0);
    if (!lxs_glDrawArraysInstanced) { a32gl_missing("glDrawArraysInstanced"); return; }
    lxs_glDrawArraysInstanced(a0, a1, a2, a3);
}
void lxs_glDrawBuffers(int, void *) __attribute__((weak));
static void g_glDrawBuffers(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glDrawBuffers) { a32gl_missing("glDrawBuffers"); return; }
    lxs_glDrawBuffers(a0, a1);
}
void lxs_glDrawElements(unsigned, int, unsigned, void *) __attribute__((weak));
static void g_glDrawElements(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    a32gl_draws++; a32gl_verts += (uint64_t)(a1 > 0 ? a1 : 0);
    { int bound = 0; if (lxs_glGetIntegerv) lxs_glGetIntegerv(0x8895, &bound); if (bound) a3 = (void *)(uintptr_t)g3; }
    if (!lxs_glDrawElements) { a32gl_missing("glDrawElements"); return; }
    lxs_glDrawElements(a0, a1, a2, a3);
}
void lxs_glDrawElementsInstanced(unsigned, int, unsigned, void *, int) __attribute__((weak));
static void g_glDrawElementsInstanced(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    int a4 = (int)a32cur_w(&k);
    a32gl_draws++; a32gl_verts += (uint64_t)(a1 > 0 ? a1 : 0);
    { int bound = 0; if (lxs_glGetIntegerv) lxs_glGetIntegerv(0x8895, &bound); if (bound) a3 = (void *)(uintptr_t)g3; }
    if (!lxs_glDrawElementsInstanced) { a32gl_missing("glDrawElementsInstanced"); return; }
    lxs_glDrawElementsInstanced(a0, a1, a2, a3, a4);
}
void lxs_glDrawRangeElements(unsigned, unsigned, unsigned, int, unsigned, void *) __attribute__((weak));
static void g_glDrawRangeElements(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    unsigned a4 = a32cur_w(&k);
    uint32_t g5 = a32cur_w(&k); void *a5 = g5 ? A32_G(c, g5) : NULL;
    a32gl_draws++; a32gl_verts += (uint64_t)(a3 > 0 ? a3 : 0);
    { int bound = 0; if (lxs_glGetIntegerv) lxs_glGetIntegerv(0x8895, &bound); if (bound) a5 = (void *)(uintptr_t)g5; }
    if (!lxs_glDrawRangeElements) { a32gl_missing("glDrawRangeElements"); return; }
    lxs_glDrawRangeElements(a0, a1, a2, a3, a4, a5);
}
void lxs_glEnable(unsigned) __attribute__((weak));
static void g_glEnable(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glEnable) { a32gl_missing("glEnable"); return; }
    lxs_glEnable(a0);
}
void lxs_glEnableVertexAttribArray(unsigned) __attribute__((weak));
static void g_glEnableVertexAttribArray(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glEnableVertexAttribArray) { a32gl_missing("glEnableVertexAttribArray"); return; }
    lxs_glEnableVertexAttribArray(a0);
}
void lxs_glEndQuery(unsigned) __attribute__((weak));
static void g_glEndQuery(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glEndQuery) { a32gl_missing("glEndQuery"); return; }
    lxs_glEndQuery(a0);
}
void lxs_glEndTransformFeedback(void *) __attribute__((weak));
static void g_glEndTransformFeedback(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    if (!lxs_glEndTransformFeedback) { a32gl_missing("glEndTransformFeedback"); return; }
    lxs_glEndTransformFeedback(a0);
}
void * lxs_glFenceSync(unsigned, unsigned) __attribute__((weak));
static void g_glFenceSync(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glFenceSync) { a32gl_missing("glFenceSync"); return; }
    c->r[0] = a32gl_sync_guest(lxs_glFenceSync(a0, a1));
}
void lxs_glFinish(void *) __attribute__((weak));
static void g_glFinish(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    if (!lxs_glFinish) { a32gl_missing("glFinish"); return; }
    lxs_glFinish(a0);
}
void lxs_glFlush(void *) __attribute__((weak));
static void g_glFlush(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    if (!lxs_glFlush) { a32gl_missing("glFlush"); return; }
    lxs_glFlush(a0);
}
void lxs_glFlushMappedBufferRange(unsigned, long, long) __attribute__((weak));
static void g_glFlushMappedBufferRange(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    long a1 = (long)(int32_t)a32cur_w(&k);
    long a2 = (long)(int32_t)a32cur_w(&k);
    if (!lxs_glFlushMappedBufferRange) { a32gl_missing("glFlushMappedBufferRange"); return; }
    lxs_glFlushMappedBufferRange(a0, a1, a2);
}
void lxs_glFramebufferRenderbuffer(unsigned, unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glFramebufferRenderbuffer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    if (!lxs_glFramebufferRenderbuffer) { a32gl_missing("glFramebufferRenderbuffer"); return; }
    lxs_glFramebufferRenderbuffer(a0, a1, a2, a3);
}
void lxs_glFramebufferTexture2D(unsigned, unsigned, unsigned, unsigned, int) __attribute__((weak));
static void g_glFramebufferTexture2D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    if (!lxs_glFramebufferTexture2D) { a32gl_missing("glFramebufferTexture2D"); return; }
    lxs_glFramebufferTexture2D(a0, a1, a2, a3, a4);
}
void lxs_glFramebufferTextureLayer(unsigned, unsigned, unsigned, int, int) __attribute__((weak));
static void g_glFramebufferTextureLayer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    if (!lxs_glFramebufferTextureLayer) { a32gl_missing("glFramebufferTextureLayer"); return; }
    lxs_glFramebufferTextureLayer(a0, a1, a2, a3, a4);
}
void lxs_glFrontFace(unsigned) __attribute__((weak));
static void g_glFrontFace(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glFrontFace) { a32gl_missing("glFrontFace"); return; }
    lxs_glFrontFace(a0);
}
void lxs_glGenBuffers(int, void *) __attribute__((weak));
static void g_glGenBuffers(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGenBuffers) { a32gl_missing("glGenBuffers"); return; }
    lxs_glGenBuffers(a0, a1);
}
void lxs_glGenFramebuffers(int, void *) __attribute__((weak));
static void g_glGenFramebuffers(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGenFramebuffers) { a32gl_missing("glGenFramebuffers"); return; }
    lxs_glGenFramebuffers(a0, a1);
}
void lxs_glGenQueries(int, void *) __attribute__((weak));
static void g_glGenQueries(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGenQueries) { a32gl_missing("glGenQueries"); return; }
    lxs_glGenQueries(a0, a1);
}
void lxs_glGenRenderbuffers(int, void *) __attribute__((weak));
static void g_glGenRenderbuffers(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGenRenderbuffers) { a32gl_missing("glGenRenderbuffers"); return; }
    lxs_glGenRenderbuffers(a0, a1);
}
void lxs_glGenSamplers(int, void *) __attribute__((weak));
static void g_glGenSamplers(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGenSamplers) { a32gl_missing("glGenSamplers"); return; }
    lxs_glGenSamplers(a0, a1);
}
void lxs_glGenTextures(int, void *) __attribute__((weak));
static void g_glGenTextures(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGenTextures) { a32gl_missing("glGenTextures"); return; }
    lxs_glGenTextures(a0, a1);
}
void lxs_glGenTransformFeedbacks(int, void *) __attribute__((weak));
static void g_glGenTransformFeedbacks(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGenTransformFeedbacks) { a32gl_missing("glGenTransformFeedbacks"); return; }
    lxs_glGenTransformFeedbacks(a0, a1);
}
void lxs_glGenVertexArrays(int, void *) __attribute__((weak));
static void g_glGenVertexArrays(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGenVertexArrays) { a32gl_missing("glGenVertexArrays"); return; }
    lxs_glGenVertexArrays(a0, a1);
}
void lxs_glGenerateMipmap(unsigned) __attribute__((weak));
static void g_glGenerateMipmap(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glGenerateMipmap) { a32gl_missing("glGenerateMipmap"); return; }
    lxs_glGenerateMipmap(a0);
}
void lxs_glGetActiveAttrib(unsigned, unsigned, int, void *, void *, void *, void *) __attribute__((weak));
static void g_glGetActiveAttrib(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    uint32_t g5 = a32cur_w(&k); void *a5 = g5 ? A32_G(c, g5) : NULL;
    uint32_t g6 = a32cur_w(&k); void *a6 = g6 ? A32_G(c, g6) : NULL;
    if (!lxs_glGetActiveAttrib) { a32gl_missing("glGetActiveAttrib"); return; }
    lxs_glGetActiveAttrib(a0, a1, a2, a3, a4, a5, a6);
}
void lxs_glGetActiveUniform(unsigned, unsigned, int, void *, void *, void *, void *) __attribute__((weak));
static void g_glGetActiveUniform(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    uint32_t g5 = a32cur_w(&k); void *a5 = g5 ? A32_G(c, g5) : NULL;
    uint32_t g6 = a32cur_w(&k); void *a6 = g6 ? A32_G(c, g6) : NULL;
    if (!lxs_glGetActiveUniform) { a32gl_missing("glGetActiveUniform"); return; }
    lxs_glGetActiveUniform(a0, a1, a2, a3, a4, a5, a6);
}
void lxs_glGetActiveUniformBlockName(unsigned, unsigned, int, void *, void *) __attribute__((weak));
static void g_glGetActiveUniformBlockName(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glGetActiveUniformBlockName) { a32gl_missing("glGetActiveUniformBlockName"); return; }
    lxs_glGetActiveUniformBlockName(a0, a1, a2, a3, a4);
}
void lxs_glGetActiveUniformBlockiv(unsigned, unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetActiveUniformBlockiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glGetActiveUniformBlockiv) { a32gl_missing("glGetActiveUniformBlockiv"); return; }
    lxs_glGetActiveUniformBlockiv(a0, a1, a2, a3);
}
void lxs_glGetActiveUniformsiv(unsigned, int, void *, unsigned, void *) __attribute__((weak));
static void g_glGetActiveUniformsiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    unsigned a3 = a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glGetActiveUniformsiv) { a32gl_missing("glGetActiveUniformsiv"); return; }
    lxs_glGetActiveUniformsiv(a0, a1, a2, a3, a4);
}
void lxs_glGetAttachedShaders(unsigned, int, void *, void *) __attribute__((weak));
static void g_glGetAttachedShaders(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glGetAttachedShaders) { a32gl_missing("glGetAttachedShaders"); return; }
    lxs_glGetAttachedShaders(a0, a1, a2, a3);
}
int lxs_glGetAttribLocation(unsigned, void *) __attribute__((weak));
static void g_glGetAttribLocation(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGetAttribLocation) { a32gl_missing("glGetAttribLocation"); return; }
    c->r[0] = (uint32_t)lxs_glGetAttribLocation(a0, a1);
}
void lxs_glGetBooleanv(unsigned, void *) __attribute__((weak));
static void g_glGetBooleanv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGetBooleanv) { a32gl_missing("glGetBooleanv"); return; }
    lxs_glGetBooleanv(a0, a1);
}
void lxs_glGetBufferParameteri64v(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetBufferParameteri64v(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetBufferParameteri64v) { a32gl_missing("glGetBufferParameteri64v"); return; }
    lxs_glGetBufferParameteri64v(a0, a1, a2);
}
void lxs_glGetBufferParameteriv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetBufferParameteriv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetBufferParameteriv) { a32gl_missing("glGetBufferParameteriv"); return; }
    lxs_glGetBufferParameteriv(a0, a1, a2);
}
void lxs_glGetBufferPointerv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetBufferPointerv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetBufferPointerv) { a32gl_missing("glGetBufferPointerv"); return; }
    lxs_glGetBufferPointerv(a0, a1, a2);
}
unsigned lxs_glGetError(void *) __attribute__((weak));
static void g_glGetError(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    if (!lxs_glGetError) { a32gl_missing("glGetError"); return; }
    c->r[0] = (uint32_t)lxs_glGetError(a0);
}
void lxs_glGetFloatv(unsigned, void *) __attribute__((weak));
static void g_glGetFloatv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGetFloatv) { a32gl_missing("glGetFloatv"); return; }
    lxs_glGetFloatv(a0, a1);
}
int lxs_glGetFragDataLocation(unsigned, void *) __attribute__((weak));
static void g_glGetFragDataLocation(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGetFragDataLocation) { a32gl_missing("glGetFragDataLocation"); return; }
    c->r[0] = (uint32_t)lxs_glGetFragDataLocation(a0, a1);
}
void lxs_glGetFramebufferAttachmentParameteriv(unsigned, unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetFramebufferAttachmentParameteriv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glGetFramebufferAttachmentParameteriv) { a32gl_missing("glGetFramebufferAttachmentParameteriv"); return; }
    lxs_glGetFramebufferAttachmentParameteriv(a0, a1, a2, a3);
}
void lxs_glGetInteger64i_v(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetInteger64i_v(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetInteger64i_v) { a32gl_missing("glGetInteger64i_v"); return; }
    lxs_glGetInteger64i_v(a0, a1, a2);
}
void lxs_glGetInteger64v(unsigned, void *) __attribute__((weak));
static void g_glGetInteger64v(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGetInteger64v) { a32gl_missing("glGetInteger64v"); return; }
    lxs_glGetInteger64v(a0, a1);
}
void lxs_glGetIntegeri_v(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetIntegeri_v(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetIntegeri_v) { a32gl_missing("glGetIntegeri_v"); return; }
    lxs_glGetIntegeri_v(a0, a1, a2);
}
void lxs_glGetInternalformativ(unsigned, unsigned, unsigned, int, void *) __attribute__((weak));
static void g_glGetInternalformativ(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glGetInternalformativ) { a32gl_missing("glGetInternalformativ"); return; }
    lxs_glGetInternalformativ(a0, a1, a2, a3, a4);
}
void lxs_glGetProgramBinary(unsigned, int, void *, void *, void *) __attribute__((weak));
static void g_glGetProgramBinary(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glGetProgramBinary) { a32gl_missing("glGetProgramBinary"); return; }
    lxs_glGetProgramBinary(a0, a1, a2, a3, a4);
}
void lxs_glGetProgramInfoLog(unsigned, int, void *, void *) __attribute__((weak));
static void g_glGetProgramInfoLog(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glGetProgramInfoLog) { a32gl_missing("glGetProgramInfoLog"); return; }
    lxs_glGetProgramInfoLog(a0, a1, a2, a3);
}
void lxs_glGetProgramiv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetProgramiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetProgramiv) { a32gl_missing("glGetProgramiv"); return; }
    lxs_glGetProgramiv(a0, a1, a2);
}
void lxs_glGetQueryObjectuiv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetQueryObjectuiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetQueryObjectuiv) { a32gl_missing("glGetQueryObjectuiv"); return; }
    lxs_glGetQueryObjectuiv(a0, a1, a2);
}
void lxs_glGetQueryiv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetQueryiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetQueryiv) { a32gl_missing("glGetQueryiv"); return; }
    lxs_glGetQueryiv(a0, a1, a2);
}
void lxs_glGetRenderbufferParameteriv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetRenderbufferParameteriv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetRenderbufferParameteriv) { a32gl_missing("glGetRenderbufferParameteriv"); return; }
    lxs_glGetRenderbufferParameteriv(a0, a1, a2);
}
void lxs_glGetSamplerParameterfv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetSamplerParameterfv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetSamplerParameterfv) { a32gl_missing("glGetSamplerParameterfv"); return; }
    lxs_glGetSamplerParameterfv(a0, a1, a2);
}
void lxs_glGetSamplerParameteriv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetSamplerParameteriv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetSamplerParameteriv) { a32gl_missing("glGetSamplerParameteriv"); return; }
    lxs_glGetSamplerParameteriv(a0, a1, a2);
}
void lxs_glGetShaderInfoLog(unsigned, int, void *, void *) __attribute__((weak));
static void g_glGetShaderInfoLog(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glGetShaderInfoLog) { a32gl_missing("glGetShaderInfoLog"); return; }
    lxs_glGetShaderInfoLog(a0, a1, a2, a3);
}
void lxs_glGetShaderPrecisionFormat(unsigned, unsigned, void *, void *) __attribute__((weak));
static void g_glGetShaderPrecisionFormat(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glGetShaderPrecisionFormat) { a32gl_missing("glGetShaderPrecisionFormat"); return; }
    lxs_glGetShaderPrecisionFormat(a0, a1, a2, a3);
}
void lxs_glGetShaderSource(unsigned, int, void *, void *) __attribute__((weak));
static void g_glGetShaderSource(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glGetShaderSource) { a32gl_missing("glGetShaderSource"); return; }
    lxs_glGetShaderSource(a0, a1, a2, a3);
}
void lxs_glGetShaderiv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetShaderiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetShaderiv) { a32gl_missing("glGetShaderiv"); return; }
    lxs_glGetShaderiv(a0, a1, a2);
}
const unsigned char * lxs_glGetStringi(unsigned, unsigned) __attribute__((weak));
static void g_glGetStringi(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glGetStringi) { a32gl_missing("glGetStringi"); return; }
    c->r[0] = a32gl_string(c, lxs_glGetStringi(a0, a1));
}
void lxs_glGetSynciv(void *, unsigned, int, void *, void *) __attribute__((weak));
static void g_glGetSynciv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    void *a0 = a32gl_sync_host(a32cur_w(&k));
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glGetSynciv) { a32gl_missing("glGetSynciv"); return; }
    lxs_glGetSynciv(a0, a1, a2, a3, a4);
}
void lxs_glGetTexParameterfv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetTexParameterfv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetTexParameterfv) { a32gl_missing("glGetTexParameterfv"); return; }
    lxs_glGetTexParameterfv(a0, a1, a2);
}
void lxs_glGetTexParameteriv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetTexParameteriv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetTexParameteriv) { a32gl_missing("glGetTexParameteriv"); return; }
    lxs_glGetTexParameteriv(a0, a1, a2);
}
void lxs_glGetTransformFeedbackVarying(unsigned, unsigned, int, void *, void *, void *, void *) __attribute__((weak));
static void g_glGetTransformFeedbackVarying(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    uint32_t g5 = a32cur_w(&k); void *a5 = g5 ? A32_G(c, g5) : NULL;
    uint32_t g6 = a32cur_w(&k); void *a6 = g6 ? A32_G(c, g6) : NULL;
    if (!lxs_glGetTransformFeedbackVarying) { a32gl_missing("glGetTransformFeedbackVarying"); return; }
    lxs_glGetTransformFeedbackVarying(a0, a1, a2, a3, a4, a5, a6);
}
unsigned lxs_glGetUniformBlockIndex(unsigned, void *) __attribute__((weak));
static void g_glGetUniformBlockIndex(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGetUniformBlockIndex) { a32gl_missing("glGetUniformBlockIndex"); return; }
    c->r[0] = (uint32_t)lxs_glGetUniformBlockIndex(a0, a1);
}
void lxs_glGetUniformIndices(unsigned, int, void *, void *) __attribute__((weak));
static void g_glGetUniformIndices(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); const void *t2[64], **h2 = NULL; int n2 = (int)a1;
    if (g2 && n2 > 0) { h2 = n2 <= 64 ? t2 : malloc((size_t)n2 * sizeof *h2);
        for (int e = 0; h2 && e < n2; e++) { uint32_t x = ((uint32_t *)A32_G(c, g2))[e]; h2[e] = x ? A32_G(c, x) : NULL; } }
    void *a2 = (void *)h2;
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glGetUniformIndices) { a32gl_missing("glGetUniformIndices"); return; }
    lxs_glGetUniformIndices(a0, a1, a2, a3);
    if (h2 && h2 != t2) free(h2);
}
int lxs_glGetUniformLocation(unsigned, void *) __attribute__((weak));
static void g_glGetUniformLocation(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGetUniformLocation) { a32gl_missing("glGetUniformLocation"); return; }
    c->r[0] = (uint32_t)lxs_glGetUniformLocation(a0, a1);
}
void lxs_glGetUniformfv(unsigned, int, void *) __attribute__((weak));
static void g_glGetUniformfv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetUniformfv) { a32gl_missing("glGetUniformfv"); return; }
    lxs_glGetUniformfv(a0, a1, a2);
}
void lxs_glGetUniformiv(unsigned, int, void *) __attribute__((weak));
static void g_glGetUniformiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetUniformiv) { a32gl_missing("glGetUniformiv"); return; }
    lxs_glGetUniformiv(a0, a1, a2);
}
void lxs_glGetUniformuiv(unsigned, int, void *) __attribute__((weak));
static void g_glGetUniformuiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetUniformuiv) { a32gl_missing("glGetUniformuiv"); return; }
    lxs_glGetUniformuiv(a0, a1, a2);
}
void lxs_glGetVertexAttribIiv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetVertexAttribIiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetVertexAttribIiv) { a32gl_missing("glGetVertexAttribIiv"); return; }
    lxs_glGetVertexAttribIiv(a0, a1, a2);
}
void lxs_glGetVertexAttribIuiv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetVertexAttribIuiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetVertexAttribIuiv) { a32gl_missing("glGetVertexAttribIuiv"); return; }
    lxs_glGetVertexAttribIuiv(a0, a1, a2);
}
void lxs_glGetVertexAttribPointerv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetVertexAttribPointerv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetVertexAttribPointerv) { a32gl_missing("glGetVertexAttribPointerv"); return; }
    lxs_glGetVertexAttribPointerv(a0, a1, a2);
}
void lxs_glGetVertexAttribfv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetVertexAttribfv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetVertexAttribfv) { a32gl_missing("glGetVertexAttribfv"); return; }
    lxs_glGetVertexAttribfv(a0, a1, a2);
}
void lxs_glGetVertexAttribiv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetVertexAttribiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetVertexAttribiv) { a32gl_missing("glGetVertexAttribiv"); return; }
    lxs_glGetVertexAttribiv(a0, a1, a2);
}
void lxs_glHint(unsigned, unsigned) __attribute__((weak));
static void g_glHint(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glHint) { a32gl_missing("glHint"); return; }
    lxs_glHint(a0, a1);
}
void lxs_glInvalidateFramebuffer(unsigned, int, void *) __attribute__((weak));
static void g_glInvalidateFramebuffer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glInvalidateFramebuffer) { a32gl_missing("glInvalidateFramebuffer"); return; }
    lxs_glInvalidateFramebuffer(a0, a1, a2);
}
void lxs_glInvalidateSubFramebuffer(unsigned, int, void *, int, int, int, int) __attribute__((weak));
static void g_glInvalidateSubFramebuffer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    int a6 = (int)a32cur_w(&k);
    if (!lxs_glInvalidateSubFramebuffer) { a32gl_missing("glInvalidateSubFramebuffer"); return; }
    lxs_glInvalidateSubFramebuffer(a0, a1, a2, a3, a4, a5, a6);
}
unsigned lxs_glIsBuffer(unsigned) __attribute__((weak));
static void g_glIsBuffer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glIsBuffer) { a32gl_missing("glIsBuffer"); return; }
    c->r[0] = (uint32_t)lxs_glIsBuffer(a0);
}
unsigned lxs_glIsEnabled(unsigned) __attribute__((weak));
static void g_glIsEnabled(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glIsEnabled) { a32gl_missing("glIsEnabled"); return; }
    c->r[0] = (uint32_t)lxs_glIsEnabled(a0);
}
unsigned lxs_glIsFramebuffer(unsigned) __attribute__((weak));
static void g_glIsFramebuffer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glIsFramebuffer) { a32gl_missing("glIsFramebuffer"); return; }
    c->r[0] = (uint32_t)lxs_glIsFramebuffer(a0);
}
unsigned lxs_glIsProgram(unsigned) __attribute__((weak));
static void g_glIsProgram(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glIsProgram) { a32gl_missing("glIsProgram"); return; }
    c->r[0] = (uint32_t)lxs_glIsProgram(a0);
}
unsigned lxs_glIsQuery(unsigned) __attribute__((weak));
static void g_glIsQuery(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glIsQuery) { a32gl_missing("glIsQuery"); return; }
    c->r[0] = (uint32_t)lxs_glIsQuery(a0);
}
unsigned lxs_glIsRenderbuffer(unsigned) __attribute__((weak));
static void g_glIsRenderbuffer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glIsRenderbuffer) { a32gl_missing("glIsRenderbuffer"); return; }
    c->r[0] = (uint32_t)lxs_glIsRenderbuffer(a0);
}
unsigned lxs_glIsSampler(unsigned) __attribute__((weak));
static void g_glIsSampler(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glIsSampler) { a32gl_missing("glIsSampler"); return; }
    c->r[0] = (uint32_t)lxs_glIsSampler(a0);
}
unsigned lxs_glIsShader(unsigned) __attribute__((weak));
static void g_glIsShader(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glIsShader) { a32gl_missing("glIsShader"); return; }
    c->r[0] = (uint32_t)lxs_glIsShader(a0);
}
unsigned lxs_glIsSync(void *) __attribute__((weak));
static void g_glIsSync(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    void *a0 = a32gl_sync_host(a32cur_w(&k));
    if (!lxs_glIsSync) { a32gl_missing("glIsSync"); return; }
    c->r[0] = (uint32_t)lxs_glIsSync(a0);
}
unsigned lxs_glIsTexture(unsigned) __attribute__((weak));
static void g_glIsTexture(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glIsTexture) { a32gl_missing("glIsTexture"); return; }
    c->r[0] = (uint32_t)lxs_glIsTexture(a0);
}
unsigned lxs_glIsTransformFeedback(unsigned) __attribute__((weak));
static void g_glIsTransformFeedback(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glIsTransformFeedback) { a32gl_missing("glIsTransformFeedback"); return; }
    c->r[0] = (uint32_t)lxs_glIsTransformFeedback(a0);
}
unsigned lxs_glIsVertexArray(unsigned) __attribute__((weak));
static void g_glIsVertexArray(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glIsVertexArray) { a32gl_missing("glIsVertexArray"); return; }
    c->r[0] = (uint32_t)lxs_glIsVertexArray(a0);
}
void lxs_glLineWidth(float) __attribute__((weak));
static void g_glLineWidth(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    if (!lxs_glLineWidth) { a32gl_missing("glLineWidth"); return; }
    lxs_glLineWidth(a0);
}
void lxs_glLinkProgram(unsigned) __attribute__((weak));
static void g_glLinkProgram(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glLinkProgram) { a32gl_missing("glLinkProgram"); return; }
    lxs_glLinkProgram(a0);
}
void * lxs_glMapBufferRange(unsigned, long, long, unsigned) __attribute__((weak));
static void g_glMapBufferRange(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    long a1 = (long)(int32_t)a32cur_w(&k);
    long a2 = (long)(int32_t)a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    if (!lxs_glMapBufferRange) { a32gl_missing("glMapBufferRange"); return; }
    c->r[0] = a32gl_map(c, a0, a1, a2, a3, lxs_glMapBufferRange(a0, a1, a2, a3));
}
void lxs_glPauseTransformFeedback(void *) __attribute__((weak));
static void g_glPauseTransformFeedback(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    if (!lxs_glPauseTransformFeedback) { a32gl_missing("glPauseTransformFeedback"); return; }
    lxs_glPauseTransformFeedback(a0);
}
void lxs_glPixelStorei(unsigned, int) __attribute__((weak));
static void g_glPixelStorei(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    if (!lxs_glPixelStorei) { a32gl_missing("glPixelStorei"); return; }
    lxs_glPixelStorei(a0, a1);
}
void lxs_glPolygonOffset(float, float) __attribute__((weak));
static void g_glPolygonOffset(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    if (!lxs_glPolygonOffset) { a32gl_missing("glPolygonOffset"); return; }
    lxs_glPolygonOffset(a0, a1);
}
void lxs_glProgramBinary(unsigned, unsigned, void *, int) __attribute__((weak));
static void g_glProgramBinary(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    int a3 = (int)a32cur_w(&k);
    if (!lxs_glProgramBinary) { a32gl_missing("glProgramBinary"); return; }
    lxs_glProgramBinary(a0, a1, a2, a3);
}
void lxs_glProgramParameteri(unsigned, unsigned, int) __attribute__((weak));
static void g_glProgramParameteri(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    if (!lxs_glProgramParameteri) { a32gl_missing("glProgramParameteri"); return; }
    lxs_glProgramParameteri(a0, a1, a2);
}
void lxs_glReadBuffer(unsigned) __attribute__((weak));
static void g_glReadBuffer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glReadBuffer) { a32gl_missing("glReadBuffer"); return; }
    lxs_glReadBuffer(a0);
}
void lxs_glReadPixels(int, int, int, int, unsigned, unsigned, void *) __attribute__((weak));
static void g_glReadPixels(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    unsigned a4 = a32cur_w(&k);
    unsigned a5 = a32cur_w(&k);
    uint32_t g6 = a32cur_w(&k); void *a6 = g6 ? A32_G(c, g6) : NULL;
    if (!lxs_glReadPixels) { a32gl_missing("glReadPixels"); return; }
    lxs_glReadPixels(a0, a1, a2, a3, a4, a5, a6);
}
void lxs_glReleaseShaderCompiler(void *) __attribute__((weak));
static void g_glReleaseShaderCompiler(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    if (!lxs_glReleaseShaderCompiler) { a32gl_missing("glReleaseShaderCompiler"); return; }
    lxs_glReleaseShaderCompiler(a0);
}
void lxs_glRenderbufferStorage(unsigned, unsigned, int, int) __attribute__((weak));
static void g_glRenderbufferStorage(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    if (!lxs_glRenderbufferStorage) { a32gl_missing("glRenderbufferStorage"); return; }
    lxs_glRenderbufferStorage(a0, a1, a2, a3);
}
void lxs_glRenderbufferStorageMultisample(unsigned, int, unsigned, int, int) __attribute__((weak));
static void g_glRenderbufferStorageMultisample(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    if (!lxs_glRenderbufferStorageMultisample) { a32gl_missing("glRenderbufferStorageMultisample"); return; }
    lxs_glRenderbufferStorageMultisample(a0, a1, a2, a3, a4);
}
void lxs_glResumeTransformFeedback(void *) __attribute__((weak));
static void g_glResumeTransformFeedback(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    uint32_t g0 = a32cur_w(&k); void *a0 = g0 ? A32_G(c, g0) : NULL;
    if (!lxs_glResumeTransformFeedback) { a32gl_missing("glResumeTransformFeedback"); return; }
    lxs_glResumeTransformFeedback(a0);
}
void lxs_glSampleCoverage(float, unsigned) __attribute__((weak));
static void g_glSampleCoverage(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    float a0; { uint32_t b = a32cur_w(&k); memcpy(&a0, &b, 4); }
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glSampleCoverage) { a32gl_missing("glSampleCoverage"); return; }
    lxs_glSampleCoverage(a0, a1);
}
void lxs_glSamplerParameterf(unsigned, unsigned, float) __attribute__((weak));
static void g_glSamplerParameterf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    if (!lxs_glSamplerParameterf) { a32gl_missing("glSamplerParameterf"); return; }
    lxs_glSamplerParameterf(a0, a1, a2);
}
void lxs_glSamplerParameterfv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glSamplerParameterfv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glSamplerParameterfv) { a32gl_missing("glSamplerParameterfv"); return; }
    lxs_glSamplerParameterfv(a0, a1, a2);
}
void lxs_glSamplerParameteri(unsigned, unsigned, int) __attribute__((weak));
static void g_glSamplerParameteri(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    if (!lxs_glSamplerParameteri) { a32gl_missing("glSamplerParameteri"); return; }
    lxs_glSamplerParameteri(a0, a1, a2);
}
void lxs_glSamplerParameteriv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glSamplerParameteriv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glSamplerParameteriv) { a32gl_missing("glSamplerParameteriv"); return; }
    lxs_glSamplerParameteriv(a0, a1, a2);
}
void lxs_glScissor(int, int, int, int) __attribute__((weak));
static void g_glScissor(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    if (!lxs_glScissor) { a32gl_missing("glScissor"); return; }
    lxs_glScissor(a0, a1, a2, a3);
}
void lxs_glShaderBinary(int, void *, unsigned, void *, int) __attribute__((weak));
static void g_glShaderBinary(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    int a4 = (int)a32cur_w(&k);
    if (!lxs_glShaderBinary) { a32gl_missing("glShaderBinary"); return; }
    lxs_glShaderBinary(a0, a1, a2, a3, a4);
}
void lxs_glShaderSource(unsigned, int, void *, void *) __attribute__((weak));
static void g_glShaderSource(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); const void *t2[64], **h2 = NULL; int n2 = (int)a1;
    if (g2 && n2 > 0) { h2 = n2 <= 64 ? t2 : malloc((size_t)n2 * sizeof *h2);
        for (int e = 0; h2 && e < n2; e++) { uint32_t x = ((uint32_t *)A32_G(c, g2))[e]; h2[e] = x ? A32_G(c, x) : NULL; } }
    void *a2 = (void *)h2;
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glShaderSource) { a32gl_missing("glShaderSource"); return; }
    lxs_glShaderSource(a0, a1, a2, a3);
    if (h2 && h2 != t2) free(h2);
}
void lxs_glStencilFunc(unsigned, int, unsigned) __attribute__((weak));
static void g_glStencilFunc(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    if (!lxs_glStencilFunc) { a32gl_missing("glStencilFunc"); return; }
    lxs_glStencilFunc(a0, a1, a2);
}
void lxs_glStencilFuncSeparate(unsigned, unsigned, int, unsigned) __attribute__((weak));
static void g_glStencilFuncSeparate(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    if (!lxs_glStencilFuncSeparate) { a32gl_missing("glStencilFuncSeparate"); return; }
    lxs_glStencilFuncSeparate(a0, a1, a2, a3);
}
void lxs_glStencilMask(unsigned) __attribute__((weak));
static void g_glStencilMask(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glStencilMask) { a32gl_missing("glStencilMask"); return; }
    lxs_glStencilMask(a0);
}
void lxs_glStencilMaskSeparate(unsigned, unsigned) __attribute__((weak));
static void g_glStencilMaskSeparate(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glStencilMaskSeparate) { a32gl_missing("glStencilMaskSeparate"); return; }
    lxs_glStencilMaskSeparate(a0, a1);
}
void lxs_glStencilOp(unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glStencilOp(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    if (!lxs_glStencilOp) { a32gl_missing("glStencilOp"); return; }
    lxs_glStencilOp(a0, a1, a2);
}
void lxs_glStencilOpSeparate(unsigned, unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glStencilOpSeparate(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    if (!lxs_glStencilOpSeparate) { a32gl_missing("glStencilOpSeparate"); return; }
    lxs_glStencilOpSeparate(a0, a1, a2, a3);
}
void lxs_glTexImage2D(unsigned, int, int, int, int, int, unsigned, unsigned, void *) __attribute__((weak));
static void g_glTexImage2D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    unsigned a6 = a32cur_w(&k);
    unsigned a7 = a32cur_w(&k);
    uint32_t g8 = a32cur_w(&k); void *a8 = g8 ? A32_G(c, g8) : NULL;
    if (!lxs_glTexImage2D) { a32gl_missing("glTexImage2D"); return; }
    lxs_glTexImage2D(a0, a1, a2, a3, a4, a5, a6, a7, a8);
}
void lxs_glTexImage3D(unsigned, int, int, int, int, int, int, unsigned, unsigned, void *) __attribute__((weak));
static void g_glTexImage3D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    int a6 = (int)a32cur_w(&k);
    unsigned a7 = a32cur_w(&k);
    unsigned a8 = a32cur_w(&k);
    uint32_t g9 = a32cur_w(&k); void *a9 = g9 ? A32_G(c, g9) : NULL;
    if (!lxs_glTexImage3D) { a32gl_missing("glTexImage3D"); return; }
    lxs_glTexImage3D(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9);
}
void lxs_glTexParameterf(unsigned, unsigned, float) __attribute__((weak));
static void g_glTexParameterf(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    if (!lxs_glTexParameterf) { a32gl_missing("glTexParameterf"); return; }
    lxs_glTexParameterf(a0, a1, a2);
}
void lxs_glTexParameterfv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glTexParameterfv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glTexParameterfv) { a32gl_missing("glTexParameterfv"); return; }
    lxs_glTexParameterfv(a0, a1, a2);
}
void lxs_glTexParameteri(unsigned, unsigned, int) __attribute__((weak));
static void g_glTexParameteri(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    if (!lxs_glTexParameteri) { a32gl_missing("glTexParameteri"); return; }
    lxs_glTexParameteri(a0, a1, a2);
}
void lxs_glTexParameteriv(unsigned, unsigned, void *) __attribute__((weak));
static void g_glTexParameteriv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glTexParameteriv) { a32gl_missing("glTexParameteriv"); return; }
    lxs_glTexParameteriv(a0, a1, a2);
}
void lxs_glTexStorage2D(unsigned, int, unsigned, int, int) __attribute__((weak));
static void g_glTexStorage2D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    if (!lxs_glTexStorage2D) { a32gl_missing("glTexStorage2D"); return; }
    lxs_glTexStorage2D(a0, a1, a2, a3, a4);
}
void lxs_glTexStorage3D(unsigned, int, unsigned, int, int, int) __attribute__((weak));
static void g_glTexStorage3D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    if (!lxs_glTexStorage3D) { a32gl_missing("glTexStorage3D"); return; }
    lxs_glTexStorage3D(a0, a1, a2, a3, a4, a5);
}
void lxs_glTexSubImage2D(unsigned, int, int, int, int, int, unsigned, unsigned, void *) __attribute__((weak));
static void g_glTexSubImage2D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    unsigned a6 = a32cur_w(&k);
    unsigned a7 = a32cur_w(&k);
    uint32_t g8 = a32cur_w(&k); void *a8 = g8 ? A32_G(c, g8) : NULL;
    if (!lxs_glTexSubImage2D) { a32gl_missing("glTexSubImage2D"); return; }
    lxs_glTexSubImage2D(a0, a1, a2, a3, a4, a5, a6, a7, a8);
}
void lxs_glTransformFeedbackVaryings(unsigned, int, void *, unsigned) __attribute__((weak));
static void g_glTransformFeedbackVaryings(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); const void *t2[64], **h2 = NULL; int n2 = (int)a1;
    if (g2 && n2 > 0) { h2 = n2 <= 64 ? t2 : malloc((size_t)n2 * sizeof *h2);
        for (int e = 0; h2 && e < n2; e++) { uint32_t x = ((uint32_t *)A32_G(c, g2))[e]; h2[e] = x ? A32_G(c, x) : NULL; } }
    void *a2 = (void *)h2;
    unsigned a3 = a32cur_w(&k);
    if (!lxs_glTransformFeedbackVaryings) { a32gl_missing("glTransformFeedbackVaryings"); return; }
    lxs_glTransformFeedbackVaryings(a0, a1, a2, a3);
    if (h2 && h2 != t2) free(h2);
}
void lxs_glUniform1f(int, float) __attribute__((weak));
static void g_glUniform1f(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    if (!lxs_glUniform1f) { a32gl_missing("glUniform1f"); return; }
    lxs_glUniform1f(a0, a1);
}
void lxs_glUniform1fv(int, int, void *) __attribute__((weak));
static void g_glUniform1fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glUniform1fv) { a32gl_missing("glUniform1fv"); return; }
    lxs_glUniform1fv(a0, a1, a2);
}
void lxs_glUniform1i(int, int) __attribute__((weak));
static void g_glUniform1i(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    if (!lxs_glUniform1i) { a32gl_missing("glUniform1i"); return; }
    lxs_glUniform1i(a0, a1);
}
void lxs_glUniform1iv(int, int, void *) __attribute__((weak));
static void g_glUniform1iv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glUniform1iv) { a32gl_missing("glUniform1iv"); return; }
    lxs_glUniform1iv(a0, a1, a2);
}
void lxs_glUniform1ui(int, unsigned) __attribute__((weak));
static void g_glUniform1ui(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glUniform1ui) { a32gl_missing("glUniform1ui"); return; }
    lxs_glUniform1ui(a0, a1);
}
void lxs_glUniform1uiv(int, int, void *) __attribute__((weak));
static void g_glUniform1uiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glUniform1uiv) { a32gl_missing("glUniform1uiv"); return; }
    lxs_glUniform1uiv(a0, a1, a2);
}
void lxs_glUniform2f(int, float, float) __attribute__((weak));
static void g_glUniform2f(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    if (!lxs_glUniform2f) { a32gl_missing("glUniform2f"); return; }
    lxs_glUniform2f(a0, a1, a2);
}
void lxs_glUniform2fv(int, int, void *) __attribute__((weak));
static void g_glUniform2fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glUniform2fv) { a32gl_missing("glUniform2fv"); return; }
    lxs_glUniform2fv(a0, a1, a2);
}
void lxs_glUniform2i(int, int, int) __attribute__((weak));
static void g_glUniform2i(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    if (!lxs_glUniform2i) { a32gl_missing("glUniform2i"); return; }
    lxs_glUniform2i(a0, a1, a2);
}
void lxs_glUniform2iv(int, int, void *) __attribute__((weak));
static void g_glUniform2iv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glUniform2iv) { a32gl_missing("glUniform2iv"); return; }
    lxs_glUniform2iv(a0, a1, a2);
}
void lxs_glUniform2ui(int, unsigned, unsigned) __attribute__((weak));
static void g_glUniform2ui(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    if (!lxs_glUniform2ui) { a32gl_missing("glUniform2ui"); return; }
    lxs_glUniform2ui(a0, a1, a2);
}
void lxs_glUniform2uiv(int, int, void *) __attribute__((weak));
static void g_glUniform2uiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glUniform2uiv) { a32gl_missing("glUniform2uiv"); return; }
    lxs_glUniform2uiv(a0, a1, a2);
}
void lxs_glUniform3f(int, float, float, float) __attribute__((weak));
static void g_glUniform3f(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    float a3; { uint32_t b = a32cur_w(&k); memcpy(&a3, &b, 4); }
    if (!lxs_glUniform3f) { a32gl_missing("glUniform3f"); return; }
    lxs_glUniform3f(a0, a1, a2, a3);
}
void lxs_glUniform3fv(int, int, void *) __attribute__((weak));
static void g_glUniform3fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glUniform3fv) { a32gl_missing("glUniform3fv"); return; }
    lxs_glUniform3fv(a0, a1, a2);
}
void lxs_glUniform3i(int, int, int, int) __attribute__((weak));
static void g_glUniform3i(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    if (!lxs_glUniform3i) { a32gl_missing("glUniform3i"); return; }
    lxs_glUniform3i(a0, a1, a2, a3);
}
void lxs_glUniform3iv(int, int, void *) __attribute__((weak));
static void g_glUniform3iv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glUniform3iv) { a32gl_missing("glUniform3iv"); return; }
    lxs_glUniform3iv(a0, a1, a2);
}
void lxs_glUniform3ui(int, unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glUniform3ui(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    if (!lxs_glUniform3ui) { a32gl_missing("glUniform3ui"); return; }
    lxs_glUniform3ui(a0, a1, a2, a3);
}
void lxs_glUniform3uiv(int, int, void *) __attribute__((weak));
static void g_glUniform3uiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glUniform3uiv) { a32gl_missing("glUniform3uiv"); return; }
    lxs_glUniform3uiv(a0, a1, a2);
}
void lxs_glUniform4f(int, float, float, float, float) __attribute__((weak));
static void g_glUniform4f(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    float a3; { uint32_t b = a32cur_w(&k); memcpy(&a3, &b, 4); }
    float a4; { uint32_t b = a32cur_w(&k); memcpy(&a4, &b, 4); }
    if (!lxs_glUniform4f) { a32gl_missing("glUniform4f"); return; }
    lxs_glUniform4f(a0, a1, a2, a3, a4);
}
void lxs_glUniform4fv(int, int, void *) __attribute__((weak));
static void g_glUniform4fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glUniform4fv) { a32gl_missing("glUniform4fv"); return; }
    lxs_glUniform4fv(a0, a1, a2);
}
void lxs_glUniform4i(int, int, int, int, int) __attribute__((weak));
static void g_glUniform4i(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    if (!lxs_glUniform4i) { a32gl_missing("glUniform4i"); return; }
    lxs_glUniform4i(a0, a1, a2, a3, a4);
}
void lxs_glUniform4iv(int, int, void *) __attribute__((weak));
static void g_glUniform4iv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glUniform4iv) { a32gl_missing("glUniform4iv"); return; }
    lxs_glUniform4iv(a0, a1, a2);
}
void lxs_glUniform4ui(int, unsigned, unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glUniform4ui(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    unsigned a4 = a32cur_w(&k);
    if (!lxs_glUniform4ui) { a32gl_missing("glUniform4ui"); return; }
    lxs_glUniform4ui(a0, a1, a2, a3, a4);
}
void lxs_glUniform4uiv(int, int, void *) __attribute__((weak));
static void g_glUniform4uiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glUniform4uiv) { a32gl_missing("glUniform4uiv"); return; }
    lxs_glUniform4uiv(a0, a1, a2);
}
void lxs_glUniformBlockBinding(unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glUniformBlockBinding(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    if (!lxs_glUniformBlockBinding) { a32gl_missing("glUniformBlockBinding"); return; }
    lxs_glUniformBlockBinding(a0, a1, a2);
}
void lxs_glUniformMatrix2fv(int, int, unsigned, void *) __attribute__((weak));
static void g_glUniformMatrix2fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glUniformMatrix2fv) { a32gl_missing("glUniformMatrix2fv"); return; }
    lxs_glUniformMatrix2fv(a0, a1, a2, a3);
}
void lxs_glUniformMatrix2x3fv(int, int, unsigned, void *) __attribute__((weak));
static void g_glUniformMatrix2x3fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glUniformMatrix2x3fv) { a32gl_missing("glUniformMatrix2x3fv"); return; }
    lxs_glUniformMatrix2x3fv(a0, a1, a2, a3);
}
void lxs_glUniformMatrix2x4fv(int, int, unsigned, void *) __attribute__((weak));
static void g_glUniformMatrix2x4fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glUniformMatrix2x4fv) { a32gl_missing("glUniformMatrix2x4fv"); return; }
    lxs_glUniformMatrix2x4fv(a0, a1, a2, a3);
}
void lxs_glUniformMatrix3fv(int, int, unsigned, void *) __attribute__((weak));
static void g_glUniformMatrix3fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glUniformMatrix3fv) { a32gl_missing("glUniformMatrix3fv"); return; }
    lxs_glUniformMatrix3fv(a0, a1, a2, a3);
}
void lxs_glUniformMatrix3x2fv(int, int, unsigned, void *) __attribute__((weak));
static void g_glUniformMatrix3x2fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glUniformMatrix3x2fv) { a32gl_missing("glUniformMatrix3x2fv"); return; }
    lxs_glUniformMatrix3x2fv(a0, a1, a2, a3);
}
void lxs_glUniformMatrix3x4fv(int, int, unsigned, void *) __attribute__((weak));
static void g_glUniformMatrix3x4fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glUniformMatrix3x4fv) { a32gl_missing("glUniformMatrix3x4fv"); return; }
    lxs_glUniformMatrix3x4fv(a0, a1, a2, a3);
}
void lxs_glUniformMatrix4fv(int, int, unsigned, void *) __attribute__((weak));
static void g_glUniformMatrix4fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glUniformMatrix4fv) { a32gl_missing("glUniformMatrix4fv"); return; }
    lxs_glUniformMatrix4fv(a0, a1, a2, a3);
}
void lxs_glUniformMatrix4x2fv(int, int, unsigned, void *) __attribute__((weak));
static void g_glUniformMatrix4x2fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glUniformMatrix4x2fv) { a32gl_missing("glUniformMatrix4x2fv"); return; }
    lxs_glUniformMatrix4x2fv(a0, a1, a2, a3);
}
void lxs_glUniformMatrix4x3fv(int, int, unsigned, void *) __attribute__((weak));
static void g_glUniformMatrix4x3fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glUniformMatrix4x3fv) { a32gl_missing("glUniformMatrix4x3fv"); return; }
    lxs_glUniformMatrix4x3fv(a0, a1, a2, a3);
}
unsigned lxs_glUnmapBuffer(unsigned) __attribute__((weak));
static void g_glUnmapBuffer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glUnmapBuffer) { a32gl_missing("glUnmapBuffer"); return; }
    c->r[0] = (uint32_t)lxs_glUnmapBuffer(a0);
}
void lxs_glUseProgram(unsigned) __attribute__((weak));
static void g_glUseProgram(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glUseProgram) { a32gl_missing("glUseProgram"); return; }
    lxs_glUseProgram(a0);
}
void lxs_glValidateProgram(unsigned) __attribute__((weak));
static void g_glValidateProgram(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glValidateProgram) { a32gl_missing("glValidateProgram"); return; }
    lxs_glValidateProgram(a0);
}
void lxs_glVertexAttrib1f(unsigned, float) __attribute__((weak));
static void g_glVertexAttrib1f(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    if (!lxs_glVertexAttrib1f) { a32gl_missing("glVertexAttrib1f"); return; }
    lxs_glVertexAttrib1f(a0, a1);
}
void lxs_glVertexAttrib1fv(unsigned, void *) __attribute__((weak));
static void g_glVertexAttrib1fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glVertexAttrib1fv) { a32gl_missing("glVertexAttrib1fv"); return; }
    lxs_glVertexAttrib1fv(a0, a1);
}
void lxs_glVertexAttrib2f(unsigned, float, float) __attribute__((weak));
static void g_glVertexAttrib2f(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    if (!lxs_glVertexAttrib2f) { a32gl_missing("glVertexAttrib2f"); return; }
    lxs_glVertexAttrib2f(a0, a1, a2);
}
void lxs_glVertexAttrib2fv(unsigned, void *) __attribute__((weak));
static void g_glVertexAttrib2fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glVertexAttrib2fv) { a32gl_missing("glVertexAttrib2fv"); return; }
    lxs_glVertexAttrib2fv(a0, a1);
}
void lxs_glVertexAttrib3f(unsigned, float, float, float) __attribute__((weak));
static void g_glVertexAttrib3f(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    float a3; { uint32_t b = a32cur_w(&k); memcpy(&a3, &b, 4); }
    if (!lxs_glVertexAttrib3f) { a32gl_missing("glVertexAttrib3f"); return; }
    lxs_glVertexAttrib3f(a0, a1, a2, a3);
}
void lxs_glVertexAttrib3fv(unsigned, void *) __attribute__((weak));
static void g_glVertexAttrib3fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glVertexAttrib3fv) { a32gl_missing("glVertexAttrib3fv"); return; }
    lxs_glVertexAttrib3fv(a0, a1);
}
void lxs_glVertexAttrib4f(unsigned, float, float, float, float) __attribute__((weak));
static void g_glVertexAttrib4f(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    float a1; { uint32_t b = a32cur_w(&k); memcpy(&a1, &b, 4); }
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    float a3; { uint32_t b = a32cur_w(&k); memcpy(&a3, &b, 4); }
    float a4; { uint32_t b = a32cur_w(&k); memcpy(&a4, &b, 4); }
    if (!lxs_glVertexAttrib4f) { a32gl_missing("glVertexAttrib4f"); return; }
    lxs_glVertexAttrib4f(a0, a1, a2, a3, a4);
}
void lxs_glVertexAttrib4fv(unsigned, void *) __attribute__((weak));
static void g_glVertexAttrib4fv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glVertexAttrib4fv) { a32gl_missing("glVertexAttrib4fv"); return; }
    lxs_glVertexAttrib4fv(a0, a1);
}
void lxs_glVertexAttribDivisor(unsigned, unsigned) __attribute__((weak));
static void g_glVertexAttribDivisor(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glVertexAttribDivisor) { a32gl_missing("glVertexAttribDivisor"); return; }
    lxs_glVertexAttribDivisor(a0, a1);
}
void lxs_glVertexAttribI4i(unsigned, int, int, int, int) __attribute__((weak));
static void g_glVertexAttribI4i(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    if (!lxs_glVertexAttribI4i) { a32gl_missing("glVertexAttribI4i"); return; }
    lxs_glVertexAttribI4i(a0, a1, a2, a3, a4);
}
void lxs_glVertexAttribI4iv(unsigned, void *) __attribute__((weak));
static void g_glVertexAttribI4iv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glVertexAttribI4iv) { a32gl_missing("glVertexAttribI4iv"); return; }
    lxs_glVertexAttribI4iv(a0, a1);
}
void lxs_glVertexAttribI4ui(unsigned, unsigned, unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glVertexAttribI4ui(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    unsigned a4 = a32cur_w(&k);
    if (!lxs_glVertexAttribI4ui) { a32gl_missing("glVertexAttribI4ui"); return; }
    lxs_glVertexAttribI4ui(a0, a1, a2, a3, a4);
}
void lxs_glVertexAttribI4uiv(unsigned, void *) __attribute__((weak));
static void g_glVertexAttribI4uiv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glVertexAttribI4uiv) { a32gl_missing("glVertexAttribI4uiv"); return; }
    lxs_glVertexAttribI4uiv(a0, a1);
}
void lxs_glVertexAttribIPointer(unsigned, int, unsigned, int, void *) __attribute__((weak));
static void g_glVertexAttribIPointer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    { int bound = 0; if (lxs_glGetIntegerv) lxs_glGetIntegerv(0x8894, &bound); if (bound) a4 = (void *)(uintptr_t)g4; }
    if (!lxs_glVertexAttribIPointer) { a32gl_missing("glVertexAttribIPointer"); return; }
    lxs_glVertexAttribIPointer(a0, a1, a2, a3, a4);
}
void lxs_glVertexAttribPointer(unsigned, int, unsigned, unsigned, int, void *) __attribute__((weak));
static void g_glVertexAttribPointer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    uint32_t g5 = a32cur_w(&k); void *a5 = g5 ? A32_G(c, g5) : NULL;
    { int bound = 0; if (lxs_glGetIntegerv) lxs_glGetIntegerv(0x8894, &bound); if (bound) a5 = (void *)(uintptr_t)g5; }
    if (!lxs_glVertexAttribPointer) { a32gl_missing("glVertexAttribPointer"); return; }
    lxs_glVertexAttribPointer(a0, a1, a2, a3, a4, a5);
}
void lxs_glViewport(int, int, int, int) __attribute__((weak));
static void g_glViewport(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    if (!lxs_glViewport) { a32gl_missing("glViewport"); return; }
    lxs_glViewport(a0, a1, a2, a3);
}
void lxs_glWaitSync(void *, unsigned, int64_t) __attribute__((weak));
static void g_glWaitSync(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    void *a0 = a32gl_sync_host(a32cur_w(&k));
    unsigned a1 = a32cur_w(&k);
    int64_t a2 = (int64_t)a32cur_q(&k);
    if (!lxs_glWaitSync) { a32gl_missing("glWaitSync"); return; }
    lxs_glWaitSync(a0, a1, a2);
}
const unsigned char * lxs_glGetString(unsigned) __attribute__((weak));
static void g_glGetString(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glGetString) { a32gl_missing("glGetString"); return; }
    c->r[0] = a32gl_string(c, lxs_glGetString(a0));
}

static void g_glGetIntegerv(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGetIntegerv) { a32gl_missing("glGetIntegerv"); return; }
    lxs_glGetIntegerv(a0, a1);
}
void lxs_glBindFramebuffer(unsigned, unsigned) __attribute__((weak));
static void g_glBindFramebuffer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glBindFramebuffer) { a32gl_missing("glBindFramebuffer"); return; }
    lxs_glBindFramebuffer(a0, a1);
}
void lxs_glTexSubImage3D(unsigned, int, int, int, int, int, int, int, uint64_t, uint64_t, void *) __attribute__((weak));
static void g_glTexSubImage3D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    int a6 = (int)a32cur_w(&k);
    int a7 = (int)a32cur_w(&k);
    uint64_t a8 = a32cur_w(&k);
    uint64_t a9 = a32cur_w(&k);
    uint32_t g10 = a32cur_w(&k); void *a10 = g10 ? A32_G(c, g10) : NULL;
    if (!lxs_glTexSubImage3D) { a32gl_missing("glTexSubImage3D"); return; }
    lxs_glTexSubImage3D(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10);
}
void lxs_glCompressedTexSubImage3D(unsigned, int, int, int, int, int, int, int, uint64_t, uint64_t, void *) __attribute__((weak));
static void g_glCompressedTexSubImage3D(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    int a6 = (int)a32cur_w(&k);
    int a7 = (int)a32cur_w(&k);
    uint64_t a8 = a32cur_w(&k);
    uint64_t a9 = a32cur_w(&k);
    uint32_t g10 = a32cur_w(&k); void *a10 = g10 ? A32_G(c, g10) : NULL;
    if (!lxs_glCompressedTexSubImage3D) { a32gl_missing("glCompressedTexSubImage3D"); return; }
    lxs_glCompressedTexSubImage3D(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10);
}
void lxs_glBlitFramebuffer(int, int, int, int, int, int, int, int, uint64_t, uint64_t) __attribute__((weak));
static void g_glBlitFramebuffer(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    int a6 = (int)a32cur_w(&k);
    int a7 = (int)a32cur_w(&k);
    uint64_t a8 = a32cur_w(&k);
    uint64_t a9 = a32cur_w(&k);
    if (!lxs_glBlitFramebuffer) { a32gl_missing("glBlitFramebuffer"); return; }
    lxs_glBlitFramebuffer(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9);
}
void lxs_glLabelObjectEXT(unsigned, unsigned, int, void *) __attribute__((weak));
static void g_glLabelObjectEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glLabelObjectEXT) { a32gl_missing("glLabelObjectEXT"); return; }
    lxs_glLabelObjectEXT(a0, a1, a2, a3);
}
void lxs_glGetObjectLabelEXT(unsigned, unsigned, int, void *, void *) __attribute__((weak));
static void g_glGetObjectLabelEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glGetObjectLabelEXT) { a32gl_missing("glGetObjectLabelEXT"); return; }
    lxs_glGetObjectLabelEXT(a0, a1, a2, a3, a4);
}
void lxs_glInsertEventMarkerEXT(int, void *) __attribute__((weak));
static void g_glInsertEventMarkerEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glInsertEventMarkerEXT) { a32gl_missing("glInsertEventMarkerEXT"); return; }
    lxs_glInsertEventMarkerEXT(a0, a1);
}
void lxs_glPushGroupMarkerEXT(int, void *) __attribute__((weak));
static void g_glPushGroupMarkerEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glPushGroupMarkerEXT) { a32gl_missing("glPushGroupMarkerEXT"); return; }
    lxs_glPushGroupMarkerEXT(a0, a1);
}
void lxs_glPopGroupMarkerEXT(void) __attribute__((weak));
static void g_glPopGroupMarkerEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    if (!lxs_glPopGroupMarkerEXT) { a32gl_missing("glPopGroupMarkerEXT"); return; }
    lxs_glPopGroupMarkerEXT();
}
void lxs_glActiveShaderProgramEXT(unsigned, unsigned) __attribute__((weak));
static void g_glActiveShaderProgramEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    if (!lxs_glActiveShaderProgramEXT) { a32gl_missing("glActiveShaderProgramEXT"); return; }
    lxs_glActiveShaderProgramEXT(a0, a1);
}
void lxs_glBindProgramPipelineEXT(unsigned) __attribute__((weak));
static void g_glBindProgramPipelineEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glBindProgramPipelineEXT) { a32gl_missing("glBindProgramPipelineEXT"); return; }
    lxs_glBindProgramPipelineEXT(a0);
}
void lxs_glDeleteProgramPipelinesEXT(int, void *) __attribute__((weak));
static void g_glDeleteProgramPipelinesEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glDeleteProgramPipelinesEXT) { a32gl_missing("glDeleteProgramPipelinesEXT"); return; }
    lxs_glDeleteProgramPipelinesEXT(a0, a1);
}
void lxs_glGenProgramPipelinesEXT(int, void *) __attribute__((weak));
static void g_glGenProgramPipelinesEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    int a0 = (int)a32cur_w(&k);
    uint32_t g1 = a32cur_w(&k); void *a1 = g1 ? A32_G(c, g1) : NULL;
    if (!lxs_glGenProgramPipelinesEXT) { a32gl_missing("glGenProgramPipelinesEXT"); return; }
    lxs_glGenProgramPipelinesEXT(a0, a1);
}
void lxs_glGetProgramPipelineInfoLogEXT(unsigned, int, void *, void *) __attribute__((weak));
static void g_glGetProgramPipelineInfoLogEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glGetProgramPipelineInfoLogEXT) { a32gl_missing("glGetProgramPipelineInfoLogEXT"); return; }
    lxs_glGetProgramPipelineInfoLogEXT(a0, a1, a2, a3);
}
void lxs_glGetProgramPipelineivEXT(unsigned, unsigned, void *) __attribute__((weak));
static void g_glGetProgramPipelineivEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    uint32_t g2 = a32cur_w(&k); void *a2 = g2 ? A32_G(c, g2) : NULL;
    if (!lxs_glGetProgramPipelineivEXT) { a32gl_missing("glGetProgramPipelineivEXT"); return; }
    lxs_glGetProgramPipelineivEXT(a0, a1, a2);
}
unsigned lxs_glIsProgramPipelineEXT(unsigned) __attribute__((weak));
static void g_glIsProgramPipelineEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glIsProgramPipelineEXT) { a32gl_missing("glIsProgramPipelineEXT"); return; }
    c->r[0] = (uint32_t)lxs_glIsProgramPipelineEXT(a0);
}
void lxs_glProgramParameteriEXT(unsigned, unsigned, int) __attribute__((weak));
static void g_glProgramParameteriEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    if (!lxs_glProgramParameteriEXT) { a32gl_missing("glProgramParameteriEXT"); return; }
    lxs_glProgramParameteriEXT(a0, a1, a2);
}
void lxs_glUseProgramStagesEXT(unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glUseProgramStagesEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    unsigned a1 = a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    if (!lxs_glUseProgramStagesEXT) { a32gl_missing("glUseProgramStagesEXT"); return; }
    lxs_glUseProgramStagesEXT(a0, a1, a2);
}
void lxs_glValidateProgramPipelineEXT(unsigned) __attribute__((weak));
static void g_glValidateProgramPipelineEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    if (!lxs_glValidateProgramPipelineEXT) { a32gl_missing("glValidateProgramPipelineEXT"); return; }
    lxs_glValidateProgramPipelineEXT(a0);
}
void lxs_glProgramUniform1fEXT(unsigned, int, float) __attribute__((weak));
static void g_glProgramUniform1fEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    if (!lxs_glProgramUniform1fEXT) { a32gl_missing("glProgramUniform1fEXT"); return; }
    lxs_glProgramUniform1fEXT(a0, a1, a2);
}
void lxs_glProgramUniform1iEXT(unsigned, int, int) __attribute__((weak));
static void g_glProgramUniform1iEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    if (!lxs_glProgramUniform1iEXT) { a32gl_missing("glProgramUniform1iEXT"); return; }
    lxs_glProgramUniform1iEXT(a0, a1, a2);
}
void lxs_glProgramUniform1uiEXT(unsigned, int, unsigned) __attribute__((weak));
static void g_glProgramUniform1uiEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    if (!lxs_glProgramUniform1uiEXT) { a32gl_missing("glProgramUniform1uiEXT"); return; }
    lxs_glProgramUniform1uiEXT(a0, a1, a2);
}
void lxs_glProgramUniform1fvEXT(unsigned, int, int, void *) __attribute__((weak));
static void g_glProgramUniform1fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glProgramUniform1fvEXT) { a32gl_missing("glProgramUniform1fvEXT"); return; }
    lxs_glProgramUniform1fvEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform1ivEXT(unsigned, int, int, void *) __attribute__((weak));
static void g_glProgramUniform1ivEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glProgramUniform1ivEXT) { a32gl_missing("glProgramUniform1ivEXT"); return; }
    lxs_glProgramUniform1ivEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform1uivEXT(unsigned, int, int, void *) __attribute__((weak));
static void g_glProgramUniform1uivEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glProgramUniform1uivEXT) { a32gl_missing("glProgramUniform1uivEXT"); return; }
    lxs_glProgramUniform1uivEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform2fEXT(unsigned, int, float, float) __attribute__((weak));
static void g_glProgramUniform2fEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    float a3; { uint32_t b = a32cur_w(&k); memcpy(&a3, &b, 4); }
    if (!lxs_glProgramUniform2fEXT) { a32gl_missing("glProgramUniform2fEXT"); return; }
    lxs_glProgramUniform2fEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform2iEXT(unsigned, int, int, int) __attribute__((weak));
static void g_glProgramUniform2iEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    if (!lxs_glProgramUniform2iEXT) { a32gl_missing("glProgramUniform2iEXT"); return; }
    lxs_glProgramUniform2iEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform2uiEXT(unsigned, int, unsigned, unsigned) __attribute__((weak));
static void g_glProgramUniform2uiEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    if (!lxs_glProgramUniform2uiEXT) { a32gl_missing("glProgramUniform2uiEXT"); return; }
    lxs_glProgramUniform2uiEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform2fvEXT(unsigned, int, int, void *) __attribute__((weak));
static void g_glProgramUniform2fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glProgramUniform2fvEXT) { a32gl_missing("glProgramUniform2fvEXT"); return; }
    lxs_glProgramUniform2fvEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform2ivEXT(unsigned, int, int, void *) __attribute__((weak));
static void g_glProgramUniform2ivEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glProgramUniform2ivEXT) { a32gl_missing("glProgramUniform2ivEXT"); return; }
    lxs_glProgramUniform2ivEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform2uivEXT(unsigned, int, int, void *) __attribute__((weak));
static void g_glProgramUniform2uivEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glProgramUniform2uivEXT) { a32gl_missing("glProgramUniform2uivEXT"); return; }
    lxs_glProgramUniform2uivEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform3fEXT(unsigned, int, float, float, float) __attribute__((weak));
static void g_glProgramUniform3fEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    float a3; { uint32_t b = a32cur_w(&k); memcpy(&a3, &b, 4); }
    float a4; { uint32_t b = a32cur_w(&k); memcpy(&a4, &b, 4); }
    if (!lxs_glProgramUniform3fEXT) { a32gl_missing("glProgramUniform3fEXT"); return; }
    lxs_glProgramUniform3fEXT(a0, a1, a2, a3, a4);
}
void lxs_glProgramUniform3iEXT(unsigned, int, int, int, int) __attribute__((weak));
static void g_glProgramUniform3iEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    if (!lxs_glProgramUniform3iEXT) { a32gl_missing("glProgramUniform3iEXT"); return; }
    lxs_glProgramUniform3iEXT(a0, a1, a2, a3, a4);
}
void lxs_glProgramUniform3uiEXT(unsigned, int, unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glProgramUniform3uiEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    unsigned a4 = a32cur_w(&k);
    if (!lxs_glProgramUniform3uiEXT) { a32gl_missing("glProgramUniform3uiEXT"); return; }
    lxs_glProgramUniform3uiEXT(a0, a1, a2, a3, a4);
}
void lxs_glProgramUniform3fvEXT(unsigned, int, int, void *) __attribute__((weak));
static void g_glProgramUniform3fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glProgramUniform3fvEXT) { a32gl_missing("glProgramUniform3fvEXT"); return; }
    lxs_glProgramUniform3fvEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform3ivEXT(unsigned, int, int, void *) __attribute__((weak));
static void g_glProgramUniform3ivEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glProgramUniform3ivEXT) { a32gl_missing("glProgramUniform3ivEXT"); return; }
    lxs_glProgramUniform3ivEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform3uivEXT(unsigned, int, int, void *) __attribute__((weak));
static void g_glProgramUniform3uivEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glProgramUniform3uivEXT) { a32gl_missing("glProgramUniform3uivEXT"); return; }
    lxs_glProgramUniform3uivEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform4fEXT(unsigned, int, float, float, float, float) __attribute__((weak));
static void g_glProgramUniform4fEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    float a2; { uint32_t b = a32cur_w(&k); memcpy(&a2, &b, 4); }
    float a3; { uint32_t b = a32cur_w(&k); memcpy(&a3, &b, 4); }
    float a4; { uint32_t b = a32cur_w(&k); memcpy(&a4, &b, 4); }
    float a5; { uint32_t b = a32cur_w(&k); memcpy(&a5, &b, 4); }
    if (!lxs_glProgramUniform4fEXT) { a32gl_missing("glProgramUniform4fEXT"); return; }
    lxs_glProgramUniform4fEXT(a0, a1, a2, a3, a4, a5);
}
void lxs_glProgramUniform4iEXT(unsigned, int, int, int, int, int) __attribute__((weak));
static void g_glProgramUniform4iEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    int a3 = (int)a32cur_w(&k);
    int a4 = (int)a32cur_w(&k);
    int a5 = (int)a32cur_w(&k);
    if (!lxs_glProgramUniform4iEXT) { a32gl_missing("glProgramUniform4iEXT"); return; }
    lxs_glProgramUniform4iEXT(a0, a1, a2, a3, a4, a5);
}
void lxs_glProgramUniform4uiEXT(unsigned, int, unsigned, unsigned, unsigned, unsigned) __attribute__((weak));
static void g_glProgramUniform4uiEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    unsigned a2 = a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    unsigned a4 = a32cur_w(&k);
    unsigned a5 = a32cur_w(&k);
    if (!lxs_glProgramUniform4uiEXT) { a32gl_missing("glProgramUniform4uiEXT"); return; }
    lxs_glProgramUniform4uiEXT(a0, a1, a2, a3, a4, a5);
}
void lxs_glProgramUniform4fvEXT(unsigned, int, int, void *) __attribute__((weak));
static void g_glProgramUniform4fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glProgramUniform4fvEXT) { a32gl_missing("glProgramUniform4fvEXT"); return; }
    lxs_glProgramUniform4fvEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform4ivEXT(unsigned, int, int, void *) __attribute__((weak));
static void g_glProgramUniform4ivEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glProgramUniform4ivEXT) { a32gl_missing("glProgramUniform4ivEXT"); return; }
    lxs_glProgramUniform4ivEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniform4uivEXT(unsigned, int, int, void *) __attribute__((weak));
static void g_glProgramUniform4uivEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    uint32_t g3 = a32cur_w(&k); void *a3 = g3 ? A32_G(c, g3) : NULL;
    if (!lxs_glProgramUniform4uivEXT) { a32gl_missing("glProgramUniform4uivEXT"); return; }
    lxs_glProgramUniform4uivEXT(a0, a1, a2, a3);
}
void lxs_glProgramUniformMatrix2fvEXT(unsigned, int, int, unsigned, void *) __attribute__((weak));
static void g_glProgramUniformMatrix2fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glProgramUniformMatrix2fvEXT) { a32gl_missing("glProgramUniformMatrix2fvEXT"); return; }
    lxs_glProgramUniformMatrix2fvEXT(a0, a1, a2, a3, a4);
}
void lxs_glProgramUniformMatrix3fvEXT(unsigned, int, int, unsigned, void *) __attribute__((weak));
static void g_glProgramUniformMatrix3fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glProgramUniformMatrix3fvEXT) { a32gl_missing("glProgramUniformMatrix3fvEXT"); return; }
    lxs_glProgramUniformMatrix3fvEXT(a0, a1, a2, a3, a4);
}
void lxs_glProgramUniformMatrix4fvEXT(unsigned, int, int, unsigned, void *) __attribute__((weak));
static void g_glProgramUniformMatrix4fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glProgramUniformMatrix4fvEXT) { a32gl_missing("glProgramUniformMatrix4fvEXT"); return; }
    lxs_glProgramUniformMatrix4fvEXT(a0, a1, a2, a3, a4);
}
void lxs_glProgramUniformMatrix2x3fvEXT(unsigned, int, int, unsigned, void *) __attribute__((weak));
static void g_glProgramUniformMatrix2x3fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glProgramUniformMatrix2x3fvEXT) { a32gl_missing("glProgramUniformMatrix2x3fvEXT"); return; }
    lxs_glProgramUniformMatrix2x3fvEXT(a0, a1, a2, a3, a4);
}
void lxs_glProgramUniformMatrix3x2fvEXT(unsigned, int, int, unsigned, void *) __attribute__((weak));
static void g_glProgramUniformMatrix3x2fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glProgramUniformMatrix3x2fvEXT) { a32gl_missing("glProgramUniformMatrix3x2fvEXT"); return; }
    lxs_glProgramUniformMatrix3x2fvEXT(a0, a1, a2, a3, a4);
}
void lxs_glProgramUniformMatrix2x4fvEXT(unsigned, int, int, unsigned, void *) __attribute__((weak));
static void g_glProgramUniformMatrix2x4fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glProgramUniformMatrix2x4fvEXT) { a32gl_missing("glProgramUniformMatrix2x4fvEXT"); return; }
    lxs_glProgramUniformMatrix2x4fvEXT(a0, a1, a2, a3, a4);
}
void lxs_glProgramUniformMatrix4x2fvEXT(unsigned, int, int, unsigned, void *) __attribute__((weak));
static void g_glProgramUniformMatrix4x2fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glProgramUniformMatrix4x2fvEXT) { a32gl_missing("glProgramUniformMatrix4x2fvEXT"); return; }
    lxs_glProgramUniformMatrix4x2fvEXT(a0, a1, a2, a3, a4);
}
void lxs_glProgramUniformMatrix3x4fvEXT(unsigned, int, int, unsigned, void *) __attribute__((weak));
static void g_glProgramUniformMatrix3x4fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glProgramUniformMatrix3x4fvEXT) { a32gl_missing("glProgramUniformMatrix3x4fvEXT"); return; }
    lxs_glProgramUniformMatrix3x4fvEXT(a0, a1, a2, a3, a4);
}
void lxs_glProgramUniformMatrix4x3fvEXT(unsigned, int, int, unsigned, void *) __attribute__((weak));
static void g_glProgramUniformMatrix4x3fvEXT(struct a32ctx *c) {
    struct a32cur k = a32cur_regs(c); (void)k;
    unsigned a0 = a32cur_w(&k);
    int a1 = (int)a32cur_w(&k);
    int a2 = (int)a32cur_w(&k);
    unsigned a3 = a32cur_w(&k);
    uint32_t g4 = a32cur_w(&k); void *a4 = g4 ? A32_G(c, g4) : NULL;
    if (!lxs_glProgramUniformMatrix4x3fvEXT) { a32gl_missing("glProgramUniformMatrix4x3fvEXT"); return; }
    lxs_glProgramUniformMatrix4x3fvEXT(a0, a1, a2, a3, a4);
}
void a32_gl_bind(void) {
    static const struct { const char *n; a32_handler h; } t[] = {
        {"glActiveTexture", g_glActiveTexture},
        {"glAttachShader", g_glAttachShader},
        {"glBeginQuery", g_glBeginQuery},
        {"glBeginTransformFeedback", g_glBeginTransformFeedback},
        {"glBindAttribLocation", g_glBindAttribLocation},
        {"glBindBuffer", g_glBindBuffer},
        {"glBindBufferBase", g_glBindBufferBase},
        {"glBindBufferRange", g_glBindBufferRange},
        {"glBindRenderbuffer", g_glBindRenderbuffer},
        {"glBindSampler", g_glBindSampler},
        {"glBindTexture", g_glBindTexture},
        {"glBindTransformFeedback", g_glBindTransformFeedback},
        {"glBindVertexArray", g_glBindVertexArray},
        {"glBlendColor", g_glBlendColor},
        {"glBlendEquation", g_glBlendEquation},
        {"glBlendEquationSeparate", g_glBlendEquationSeparate},
        {"glBlendFunc", g_glBlendFunc},
        {"glBlendFuncSeparate", g_glBlendFuncSeparate},
        {"glBufferData", g_glBufferData},
        {"glBufferSubData", g_glBufferSubData},
        {"glCheckFramebufferStatus", g_glCheckFramebufferStatus},
        {"glClear", g_glClear},
        {"glClearBufferfi", g_glClearBufferfi},
        {"glClearBufferfv", g_glClearBufferfv},
        {"glClearBufferiv", g_glClearBufferiv},
        {"glClearBufferuiv", g_glClearBufferuiv},
        {"glClearColor", g_glClearColor},
        {"glClearDepthf", g_glClearDepthf},
        {"glClearStencil", g_glClearStencil},
        {"glClientWaitSync", g_glClientWaitSync},
        {"glColorMask", g_glColorMask},
        {"glCompileShader", g_glCompileShader},
        {"glCompressedTexImage2D", g_glCompressedTexImage2D},
        {"glCompressedTexImage3D", g_glCompressedTexImage3D},
        {"glCompressedTexSubImage2D", g_glCompressedTexSubImage2D},
        {"glCopyBufferSubData", g_glCopyBufferSubData},
        {"glCopyTexImage2D", g_glCopyTexImage2D},
        {"glCopyTexSubImage2D", g_glCopyTexSubImage2D},
        {"glCopyTexSubImage3D", g_glCopyTexSubImage3D},
        {"glCreateProgram", g_glCreateProgram},
        {"glCreateShader", g_glCreateShader},
        {"glCullFace", g_glCullFace},
        {"glDeleteBuffers", g_glDeleteBuffers},
        {"glDeleteFramebuffers", g_glDeleteFramebuffers},
        {"glDeleteProgram", g_glDeleteProgram},
        {"glDeleteQueries", g_glDeleteQueries},
        {"glDeleteRenderbuffers", g_glDeleteRenderbuffers},
        {"glDeleteSamplers", g_glDeleteSamplers},
        {"glDeleteShader", g_glDeleteShader},
        {"glDeleteSync", g_glDeleteSync},
        {"glDeleteTextures", g_glDeleteTextures},
        {"glDeleteTransformFeedbacks", g_glDeleteTransformFeedbacks},
        {"glDeleteVertexArrays", g_glDeleteVertexArrays},
        {"glDepthFunc", g_glDepthFunc},
        {"glDepthMask", g_glDepthMask},
        {"glDepthRangef", g_glDepthRangef},
        {"glDetachShader", g_glDetachShader},
        {"glDisable", g_glDisable},
        {"glDisableVertexAttribArray", g_glDisableVertexAttribArray},
        {"glDrawArrays", g_glDrawArrays},
        {"glDrawArraysInstanced", g_glDrawArraysInstanced},
        {"glDrawBuffers", g_glDrawBuffers},
        {"glDrawElements", g_glDrawElements},
        {"glDrawElementsInstanced", g_glDrawElementsInstanced},
        {"glDrawRangeElements", g_glDrawRangeElements},
        {"glEnable", g_glEnable},
        {"glEnableVertexAttribArray", g_glEnableVertexAttribArray},
        {"glEndQuery", g_glEndQuery},
        {"glEndTransformFeedback", g_glEndTransformFeedback},
        {"glFenceSync", g_glFenceSync},
        {"glFinish", g_glFinish},
        {"glFlush", g_glFlush},
        {"glFlushMappedBufferRange", g_glFlushMappedBufferRange},
        {"glFramebufferRenderbuffer", g_glFramebufferRenderbuffer},
        {"glFramebufferTexture2D", g_glFramebufferTexture2D},
        {"glFramebufferTextureLayer", g_glFramebufferTextureLayer},
        {"glFrontFace", g_glFrontFace},
        {"glGenBuffers", g_glGenBuffers},
        {"glGenFramebuffers", g_glGenFramebuffers},
        {"glGenQueries", g_glGenQueries},
        {"glGenRenderbuffers", g_glGenRenderbuffers},
        {"glGenSamplers", g_glGenSamplers},
        {"glGenTextures", g_glGenTextures},
        {"glGenTransformFeedbacks", g_glGenTransformFeedbacks},
        {"glGenVertexArrays", g_glGenVertexArrays},
        {"glGenerateMipmap", g_glGenerateMipmap},
        {"glGetActiveAttrib", g_glGetActiveAttrib},
        {"glGetActiveUniform", g_glGetActiveUniform},
        {"glGetActiveUniformBlockName", g_glGetActiveUniformBlockName},
        {"glGetActiveUniformBlockiv", g_glGetActiveUniformBlockiv},
        {"glGetActiveUniformsiv", g_glGetActiveUniformsiv},
        {"glGetAttachedShaders", g_glGetAttachedShaders},
        {"glGetAttribLocation", g_glGetAttribLocation},
        {"glGetBooleanv", g_glGetBooleanv},
        {"glGetBufferParameteri64v", g_glGetBufferParameteri64v},
        {"glGetBufferParameteriv", g_glGetBufferParameteriv},
        {"glGetBufferPointerv", g_glGetBufferPointerv},
        {"glGetError", g_glGetError},
        {"glGetFloatv", g_glGetFloatv},
        {"glGetFragDataLocation", g_glGetFragDataLocation},
        {"glGetFramebufferAttachmentParameteriv", g_glGetFramebufferAttachmentParameteriv},
        {"glGetInteger64i_v", g_glGetInteger64i_v},
        {"glGetInteger64v", g_glGetInteger64v},
        {"glGetIntegeri_v", g_glGetIntegeri_v},
        {"glGetInternalformativ", g_glGetInternalformativ},
        {"glGetProgramBinary", g_glGetProgramBinary},
        {"glGetProgramInfoLog", g_glGetProgramInfoLog},
        {"glGetProgramiv", g_glGetProgramiv},
        {"glGetQueryObjectuiv", g_glGetQueryObjectuiv},
        {"glGetQueryiv", g_glGetQueryiv},
        {"glGetRenderbufferParameteriv", g_glGetRenderbufferParameteriv},
        {"glGetSamplerParameterfv", g_glGetSamplerParameterfv},
        {"glGetSamplerParameteriv", g_glGetSamplerParameteriv},
        {"glGetShaderInfoLog", g_glGetShaderInfoLog},
        {"glGetShaderPrecisionFormat", g_glGetShaderPrecisionFormat},
        {"glGetShaderSource", g_glGetShaderSource},
        {"glGetShaderiv", g_glGetShaderiv},
        {"glGetStringi", g_glGetStringi},
        {"glGetSynciv", g_glGetSynciv},
        {"glGetTexParameterfv", g_glGetTexParameterfv},
        {"glGetTexParameteriv", g_glGetTexParameteriv},
        {"glGetTransformFeedbackVarying", g_glGetTransformFeedbackVarying},
        {"glGetUniformBlockIndex", g_glGetUniformBlockIndex},
        {"glGetUniformIndices", g_glGetUniformIndices},
        {"glGetUniformLocation", g_glGetUniformLocation},
        {"glGetUniformfv", g_glGetUniformfv},
        {"glGetUniformiv", g_glGetUniformiv},
        {"glGetUniformuiv", g_glGetUniformuiv},
        {"glGetVertexAttribIiv", g_glGetVertexAttribIiv},
        {"glGetVertexAttribIuiv", g_glGetVertexAttribIuiv},
        {"glGetVertexAttribPointerv", g_glGetVertexAttribPointerv},
        {"glGetVertexAttribfv", g_glGetVertexAttribfv},
        {"glGetVertexAttribiv", g_glGetVertexAttribiv},
        {"glHint", g_glHint},
        {"glInvalidateFramebuffer", g_glInvalidateFramebuffer},
        {"glInvalidateSubFramebuffer", g_glInvalidateSubFramebuffer},
        {"glIsBuffer", g_glIsBuffer},
        {"glIsEnabled", g_glIsEnabled},
        {"glIsFramebuffer", g_glIsFramebuffer},
        {"glIsProgram", g_glIsProgram},
        {"glIsQuery", g_glIsQuery},
        {"glIsRenderbuffer", g_glIsRenderbuffer},
        {"glIsSampler", g_glIsSampler},
        {"glIsShader", g_glIsShader},
        {"glIsSync", g_glIsSync},
        {"glIsTexture", g_glIsTexture},
        {"glIsTransformFeedback", g_glIsTransformFeedback},
        {"glIsVertexArray", g_glIsVertexArray},
        {"glLineWidth", g_glLineWidth},
        {"glLinkProgram", g_glLinkProgram},
        {"glMapBufferRange", g_glMapBufferRange},
        {"glPauseTransformFeedback", g_glPauseTransformFeedback},
        {"glPixelStorei", g_glPixelStorei},
        {"glPolygonOffset", g_glPolygonOffset},
        {"glProgramBinary", g_glProgramBinary},
        {"glProgramParameteri", g_glProgramParameteri},
        {"glReadBuffer", g_glReadBuffer},
        {"glReadPixels", g_glReadPixels},
        {"glReleaseShaderCompiler", g_glReleaseShaderCompiler},
        {"glRenderbufferStorage", g_glRenderbufferStorage},
        {"glRenderbufferStorageMultisample", g_glRenderbufferStorageMultisample},
        {"glResumeTransformFeedback", g_glResumeTransformFeedback},
        {"glSampleCoverage", g_glSampleCoverage},
        {"glSamplerParameterf", g_glSamplerParameterf},
        {"glSamplerParameterfv", g_glSamplerParameterfv},
        {"glSamplerParameteri", g_glSamplerParameteri},
        {"glSamplerParameteriv", g_glSamplerParameteriv},
        {"glScissor", g_glScissor},
        {"glShaderBinary", g_glShaderBinary},
        {"glShaderSource", g_glShaderSource},
        {"glStencilFunc", g_glStencilFunc},
        {"glStencilFuncSeparate", g_glStencilFuncSeparate},
        {"glStencilMask", g_glStencilMask},
        {"glStencilMaskSeparate", g_glStencilMaskSeparate},
        {"glStencilOp", g_glStencilOp},
        {"glStencilOpSeparate", g_glStencilOpSeparate},
        {"glTexImage2D", g_glTexImage2D},
        {"glTexImage3D", g_glTexImage3D},
        {"glTexParameterf", g_glTexParameterf},
        {"glTexParameterfv", g_glTexParameterfv},
        {"glTexParameteri", g_glTexParameteri},
        {"glTexParameteriv", g_glTexParameteriv},
        {"glTexStorage2D", g_glTexStorage2D},
        {"glTexStorage3D", g_glTexStorage3D},
        {"glTexSubImage2D", g_glTexSubImage2D},
        {"glTransformFeedbackVaryings", g_glTransformFeedbackVaryings},
        {"glUniform1f", g_glUniform1f},
        {"glUniform1fv", g_glUniform1fv},
        {"glUniform1i", g_glUniform1i},
        {"glUniform1iv", g_glUniform1iv},
        {"glUniform1ui", g_glUniform1ui},
        {"glUniform1uiv", g_glUniform1uiv},
        {"glUniform2f", g_glUniform2f},
        {"glUniform2fv", g_glUniform2fv},
        {"glUniform2i", g_glUniform2i},
        {"glUniform2iv", g_glUniform2iv},
        {"glUniform2ui", g_glUniform2ui},
        {"glUniform2uiv", g_glUniform2uiv},
        {"glUniform3f", g_glUniform3f},
        {"glUniform3fv", g_glUniform3fv},
        {"glUniform3i", g_glUniform3i},
        {"glUniform3iv", g_glUniform3iv},
        {"glUniform3ui", g_glUniform3ui},
        {"glUniform3uiv", g_glUniform3uiv},
        {"glUniform4f", g_glUniform4f},
        {"glUniform4fv", g_glUniform4fv},
        {"glUniform4i", g_glUniform4i},
        {"glUniform4iv", g_glUniform4iv},
        {"glUniform4ui", g_glUniform4ui},
        {"glUniform4uiv", g_glUniform4uiv},
        {"glUniformBlockBinding", g_glUniformBlockBinding},
        {"glUniformMatrix2fv", g_glUniformMatrix2fv},
        {"glUniformMatrix2x3fv", g_glUniformMatrix2x3fv},
        {"glUniformMatrix2x4fv", g_glUniformMatrix2x4fv},
        {"glUniformMatrix3fv", g_glUniformMatrix3fv},
        {"glUniformMatrix3x2fv", g_glUniformMatrix3x2fv},
        {"glUniformMatrix3x4fv", g_glUniformMatrix3x4fv},
        {"glUniformMatrix4fv", g_glUniformMatrix4fv},
        {"glUniformMatrix4x2fv", g_glUniformMatrix4x2fv},
        {"glUniformMatrix4x3fv", g_glUniformMatrix4x3fv},
        {"glUnmapBuffer", g_glUnmapBuffer},
        {"glUseProgram", g_glUseProgram},
        {"glValidateProgram", g_glValidateProgram},
        {"glVertexAttrib1f", g_glVertexAttrib1f},
        {"glVertexAttrib1fv", g_glVertexAttrib1fv},
        {"glVertexAttrib2f", g_glVertexAttrib2f},
        {"glVertexAttrib2fv", g_glVertexAttrib2fv},
        {"glVertexAttrib3f", g_glVertexAttrib3f},
        {"glVertexAttrib3fv", g_glVertexAttrib3fv},
        {"glVertexAttrib4f", g_glVertexAttrib4f},
        {"glVertexAttrib4fv", g_glVertexAttrib4fv},
        {"glVertexAttribDivisor", g_glVertexAttribDivisor},
        {"glVertexAttribI4i", g_glVertexAttribI4i},
        {"glVertexAttribI4iv", g_glVertexAttribI4iv},
        {"glVertexAttribI4ui", g_glVertexAttribI4ui},
        {"glVertexAttribI4uiv", g_glVertexAttribI4uiv},
        {"glVertexAttribIPointer", g_glVertexAttribIPointer},
        {"glVertexAttribPointer", g_glVertexAttribPointer},
        {"glViewport", g_glViewport},
        {"glWaitSync", g_glWaitSync},
        {"glGetString", g_glGetString},
        {"glGetIntegerv", g_glGetIntegerv},
        {"glBindFramebuffer", g_glBindFramebuffer},
        {"glTexSubImage3D", g_glTexSubImage3D},
        {"glCompressedTexSubImage3D", g_glCompressedTexSubImage3D},
        {"glBlitFramebuffer", g_glBlitFramebuffer},
        {"glLabelObjectEXT", g_glLabelObjectEXT},
        {"glGetObjectLabelEXT", g_glGetObjectLabelEXT},
        {"glInsertEventMarkerEXT", g_glInsertEventMarkerEXT},
        {"glPushGroupMarkerEXT", g_glPushGroupMarkerEXT},
        {"glPopGroupMarkerEXT", g_glPopGroupMarkerEXT},
        {"glActiveShaderProgramEXT", g_glActiveShaderProgramEXT},
        {"glBindProgramPipelineEXT", g_glBindProgramPipelineEXT},
        {"glDeleteProgramPipelinesEXT", g_glDeleteProgramPipelinesEXT},
        {"glGenProgramPipelinesEXT", g_glGenProgramPipelinesEXT},
        {"glGetProgramPipelineInfoLogEXT", g_glGetProgramPipelineInfoLogEXT},
        {"glGetProgramPipelineivEXT", g_glGetProgramPipelineivEXT},
        {"glIsProgramPipelineEXT", g_glIsProgramPipelineEXT},
        {"glProgramParameteriEXT", g_glProgramParameteriEXT},
        {"glUseProgramStagesEXT", g_glUseProgramStagesEXT},
        {"glValidateProgramPipelineEXT", g_glValidateProgramPipelineEXT},
        {"glProgramUniform1fEXT", g_glProgramUniform1fEXT},
        {"glProgramUniform1iEXT", g_glProgramUniform1iEXT},
        {"glProgramUniform1uiEXT", g_glProgramUniform1uiEXT},
        {"glProgramUniform1fvEXT", g_glProgramUniform1fvEXT},
        {"glProgramUniform1ivEXT", g_glProgramUniform1ivEXT},
        {"glProgramUniform1uivEXT", g_glProgramUniform1uivEXT},
        {"glProgramUniform2fEXT", g_glProgramUniform2fEXT},
        {"glProgramUniform2iEXT", g_glProgramUniform2iEXT},
        {"glProgramUniform2uiEXT", g_glProgramUniform2uiEXT},
        {"glProgramUniform2fvEXT", g_glProgramUniform2fvEXT},
        {"glProgramUniform2ivEXT", g_glProgramUniform2ivEXT},
        {"glProgramUniform2uivEXT", g_glProgramUniform2uivEXT},
        {"glProgramUniform3fEXT", g_glProgramUniform3fEXT},
        {"glProgramUniform3iEXT", g_glProgramUniform3iEXT},
        {"glProgramUniform3uiEXT", g_glProgramUniform3uiEXT},
        {"glProgramUniform3fvEXT", g_glProgramUniform3fvEXT},
        {"glProgramUniform3ivEXT", g_glProgramUniform3ivEXT},
        {"glProgramUniform3uivEXT", g_glProgramUniform3uivEXT},
        {"glProgramUniform4fEXT", g_glProgramUniform4fEXT},
        {"glProgramUniform4iEXT", g_glProgramUniform4iEXT},
        {"glProgramUniform4uiEXT", g_glProgramUniform4uiEXT},
        {"glProgramUniform4fvEXT", g_glProgramUniform4fvEXT},
        {"glProgramUniform4ivEXT", g_glProgramUniform4ivEXT},
        {"glProgramUniform4uivEXT", g_glProgramUniform4uivEXT},
        {"glProgramUniformMatrix2fvEXT", g_glProgramUniformMatrix2fvEXT},
        {"glProgramUniformMatrix3fvEXT", g_glProgramUniformMatrix3fvEXT},
        {"glProgramUniformMatrix4fvEXT", g_glProgramUniformMatrix4fvEXT},
        {"glProgramUniformMatrix2x3fvEXT", g_glProgramUniformMatrix2x3fvEXT},
        {"glProgramUniformMatrix3x2fvEXT", g_glProgramUniformMatrix3x2fvEXT},
        {"glProgramUniformMatrix2x4fvEXT", g_glProgramUniformMatrix2x4fvEXT},
        {"glProgramUniformMatrix4x2fvEXT", g_glProgramUniformMatrix4x2fvEXT},
        {"glProgramUniformMatrix3x4fvEXT", g_glProgramUniformMatrix3x4fvEXT},
        {"glProgramUniformMatrix4x3fvEXT", g_glProgramUniformMatrix4x3fvEXT},
    };
    for (size_t i = 0; i < sizeof t / sizeof *t; i++) a32_bind(t[i].n, t[i].h);
}
