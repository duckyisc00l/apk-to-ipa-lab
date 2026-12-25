// a32: the OpenGL ES calls that need more than their arguments turned: sync objects (host pointers) as guest
// handles, strings copied into the guest, and mapped buffers (the guest gets a copy inside its window, written
// back on flush and unmap).
#include <pthread.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "a32sys.h"
#include "a32gl.h"

void a32gl_missing(const char *name) {
    static int n; if (n++ < 20) fprintf(stderr, "a32 gl: %s has no host function in this build\n", name);
}
static void *syncs[4096]; static pthread_mutex_t smu = PTHREAD_MUTEX_INITIALIZER;
uint32_t a32gl_sync_guest(void *s) {
    if (!s) return 0;
    pthread_mutex_lock(&smu);
    uint32_t i = 1;
    while (i < 4096 && syncs[i]) i++;
    if (i < 4096) syncs[i] = s;
    pthread_mutex_unlock(&smu);
    return i < 4096 ? i : 0;
}
void *a32gl_sync_host(uint32_t h) { return h && h < 4096 ? syncs[h] : NULL; }
void lxs_glDeleteSync(void *) __attribute__((weak));
static void h_glDeleteSync(struct a32ctx *c) {
    uint32_t h = c->r[0];
    void *s = a32gl_sync_host(h);
    if (s && lxs_glDeleteSync) lxs_glDeleteSync(s);
    if (h && h < 4096) { pthread_mutex_lock(&smu); syncs[h] = NULL; pthread_mutex_unlock(&smu); }
}
uint32_t a32gl_string(struct a32ctx *c, const unsigned char *s) {   // each distinct string copied once
    static struct { const unsigned char *h; uint32_t g; } seen[64]; static int n; static pthread_mutex_t mu = PTHREAD_MUTEX_INITIALIZER;
    if (!s) return 0;
    pthread_mutex_lock(&mu);
    for (int i = 0; i < n; i++) if (seen[i].h == s) { uint32_t g = seen[i].g; pthread_mutex_unlock(&mu); return g; }
    uint32_t g = a32_malloc(c, (uint32_t)strlen((const char *)s) + 1);
    strcpy(A32_G(c, g), (const char *)s);
    if (n < 64) { seen[n].h = s; seen[n].g = g; n++; }
    pthread_mutex_unlock(&mu);
    return g;
}
// mapped buffers, by target (one mapping per target at a time, as GL allows)
struct gmapping { unsigned target; uint32_t g; void *host; long len; unsigned access; };
static struct gmapping maps[16]; static pthread_mutex_t mmu = PTHREAD_MUTEX_INITIALIZER;
uint32_t a32gl_map(struct a32ctx *c, unsigned target, long off, long len, unsigned access, void *host) {
    (void)off;
    if (!host || len <= 0) return 0;
    uint32_t g = a32_malloc(c, (uint32_t)len);
    if (access & 1) memcpy(A32_G(c, g), host, (size_t)len);       // GL_MAP_READ_BIT
    else memset(A32_G(c, g), 0, (size_t)len);
    pthread_mutex_lock(&mmu);
    for (int i = 0; i < 16; i++) if (!maps[i].g) { maps[i].target = target; maps[i].g = g; maps[i].host = host; maps[i].len = len; maps[i].access = access; break; }
    pthread_mutex_unlock(&mmu);
    return g;
}
static struct gmapping *find_map(unsigned target) { for (int i = 0; i < 16; i++) if (maps[i].g && maps[i].target == target) return &maps[i]; return NULL; }
unsigned char lxs_glUnmapBuffer(unsigned) __attribute__((weak));
void lxs_glFlushMappedBufferRange(unsigned, long, long) __attribute__((weak));
static void h_glUnmapBuffer(struct a32ctx *c) {
    unsigned t = c->r[0];
    pthread_mutex_lock(&mmu);
    struct gmapping *m = find_map(t);
    if (m) {
        if ((m->access & 2) && !(m->access & 0x10)) memcpy(m->host, A32_G(c, m->g), (size_t)m->len);   // WRITE, not FLUSH_EXPLICIT
        a32_free(c, m->g); m->g = 0;
    }
    pthread_mutex_unlock(&mmu);
    c->r[0] = lxs_glUnmapBuffer ? lxs_glUnmapBuffer(t) : 0;
}
static void h_glFlushMappedBufferRange(struct a32ctx *c) {
    unsigned t = c->r[0]; long off = (int32_t)c->r[1], len = (int32_t)c->r[2];
    pthread_mutex_lock(&mmu);
    struct gmapping *m = find_map(t);
    if (m && off >= 0 && off + len <= m->len) memcpy((char *)m->host + off, (char *)A32_G(c, m->g) + off, (size_t)len);
    pthread_mutex_unlock(&mmu);
    if (lxs_glFlushMappedBufferRange) lxs_glFlushMappedBufferRange(t, off, len);
}
static void h_glGetBufferPointerv(struct a32ctx *c) {
    pthread_mutex_lock(&mmu); struct gmapping *m = find_map(c->r[0]); uint32_t g = m ? m->g : 0; pthread_mutex_unlock(&mmu);
    *(uint32_t *)A32_G(c, c->r[2]) = g;
}
void lxs_glGetVertexAttribPointerv(unsigned, unsigned, void **) __attribute__((weak));
static void h_glGetVertexAttribPointerv(struct a32ctx *c) {   // the host writes 8 bytes: the guest's slot holds 4
    void *p = NULL; if (lxs_glGetVertexAttribPointerv) lxs_glGetVertexAttribPointerv(c->r[0], c->r[1], &p);
    uint8_t *h = (uint8_t *)p, *w = (uint8_t *)A32_G(c, 0);
    uint32_t g = h >= w && h < w + 0x100000000ull ? (uint32_t)(h - w) : (uint32_t)(uintptr_t)p;   // an offset in a buffer
    if (c->r[2]) *(uint32_t *)A32_G(c, c->r[2]) = g;
}
void a32_gl_hand_bind(void) {
    a32_gl_bind();
    a32_bind("glDeleteSync", h_glDeleteSync);
    a32_bind("glUnmapBuffer", h_glUnmapBuffer);
    a32_bind("glFlushMappedBufferRange", h_glFlushMappedBufferRange);
    a32_bind("glGetBufferPointerv", h_glGetBufferPointerv);
    a32_bind("glGetVertexAttribPointerv", h_glGetVertexAttribPointerv);
}
