// a32: helpers for the OpenGL ES handlers (a32gl.c, made by gen_gl.py; a32gl_hand.c)
#include <stdint.h>
#include "a32rt.h"
void a32gl_missing(const char *name);
void *a32gl_sync_host(uint32_t h);
uint32_t a32gl_sync_guest(void *s);
uint32_t a32gl_string(struct a32ctx *c, const unsigned char *s);
uint32_t a32gl_map(struct a32ctx *c, unsigned target, long off, long len, unsigned access, void *host);
void a32_gl_bind(void);
