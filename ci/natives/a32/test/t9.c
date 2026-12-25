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
#endif
