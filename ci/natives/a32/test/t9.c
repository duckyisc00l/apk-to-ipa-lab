// a32 test set 9 (guest side): OpenGL ES calls with floats, strings, buffers, mapped memory and sync objects
#ifdef __arm__   // guest only: the 64-bit reference build has no GL to link against
typedef unsigned GLenum; typedef unsigned GLuint; typedef int GLint; typedef float GLfloat; typedef long GLsizeiptr;
void glClearColor(float, float, float, float); void glUniform4f(int, float, float, float, float);
const unsigned char *glGetString(GLenum); void glBufferData(GLenum, GLsizeiptr, const void *, GLenum);
void *glMapBufferRange(GLenum, long, GLsizeiptr, unsigned); unsigned char glUnmapBuffer(GLenum);
void *glFenceSync(GLenum, unsigned); GLenum glClientWaitSync(void *, unsigned, unsigned long long); void glDeleteSync(void *);
void glVertexAttribPointer(GLuint, GLint, GLenum, unsigned char, int, const void *); void glBindBuffer(GLenum, GLuint);
int strcmp(const char *, const char *);
int floats(void) { glClearColor(0.25f, 0.5f, 0.75f, 1.0f); glUniform4f(7, 1.5f, -2.0f, 3.25f, 8.0f); return 1; }
int strings(void) { const char *s = (const char *)glGetString(0x1F00); return s && !strcmp(s, "Fake GL vendor"); }
int buffers(void) {
    float v[4] = {1, 2, 3, 4}; glBufferData(0x8892, 16, v, 0x88E4);
    float *m = glMapBufferRange(0x8892, 0, 16, 1 | 2);           // read and write
    if (!m) return -1;
    int before = (int)(m[0] + m[3]);                              // 5: read back from the host's copy
    m[1] = 20; glUnmapBuffer(0x8892);                             // written back on unmap
    return before;
}
int syncs(void) { void *s = glFenceSync(0x9117, 0); if (!s) return -1; GLenum r = glClientWaitSync(s, 1, 1000000000ull); glDeleteSync(s); return (int)r; }
static float verts[6] = {0, 1, 2, 3, 4, 5};
int attribs(void) { glBindBuffer(0x8892, 0); glVertexAttribPointer(0, 2, 0x1406, 0, 8, verts); glBindBuffer(0x8892, 3); glVertexAttribPointer(1, 2, 0x1406, 0, 8, (const void *)24); return 1; }
void *eglGetDisplay(void *); unsigned eglInitialize(void *, int *, int *); unsigned eglChooseConfig(void *, const int *, void **, int, int *);
void *eglCreateContext(void *, void *, void *, const int *); unsigned eglMakeCurrent(void *, void *, void *, void *);
void *eglGetCurrentContext(void); void *eglGetProcAddress(const char *);
int egl(void) {
    void *d = eglGetDisplay(0); int maj = 0, min = 0; if (!d || !eglInitialize(d, &maj, &min)) return -1;
    const int attrs[] = {0x3024, 8, 0x3038}; void *cfg[4]; int n = 0;
    if (!eglChooseConfig(d, attrs, cfg, 4, &n) || n != 2 || !cfg[0] || cfg[0] == cfg[1]) return -2;
    void *x = eglCreateContext(d, cfg[1], 0, 0); if (!x) return -3;
    eglMakeCurrent(d, 0, 0, x);
    if (eglGetCurrentContext() != x) return -4;
    void (*cc)(float, float, float, float) = (void (*)(float, float, float, float))eglGetProcAddress("glClearColor");
    if (!cc) return -5;
    cc(0.5f, 0.5f, 0.5f, 0.5f);
    return maj * 10 + min;                                 // 14
}
#endif
