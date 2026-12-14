package lab.droid.headless;

import java.nio.*;
import lab.droid.gl.NoGl;

/**
 * GL on the Linux test bench: nothing is drawn, but objects get ids, shaders compile, framebuffers are complete and
 * queries answer like a small GPU, so the app's GL code runs its normal path and its non-GL behaviour can be tested.
 */
final class HeadlessGl extends NoGl {
    private int next = 1;
    int calls;
    private void fill(int n, int[] a, int off) { for (int i = 0; i < n && off + i < a.length; i++) a[off + i] = next++; calls++; }
    private void fill(int n, IntBuffer b) { for (int i = 0; i < n && b.position() + i < b.limit(); i++) b.put(b.position() + i, next++); calls++; }
    @Override public int glCreateShader(int t) { calls++; return next++; }
    @Override public int glCreateProgram() { calls++; return next++; }
    @Override public void glGenTextures(int n, int[] a, int o) { fill(n, a, o); }
    @Override public void glGenTextures(int n, IntBuffer b) { fill(n, b); }
    @Override public void glGenBuffers(int n, int[] a, int o) { fill(n, a, o); }
    @Override public void glGenBuffers(int n, IntBuffer b) { fill(n, b); }
    @Override public void glGenFramebuffers(int n, int[] a, int o) { fill(n, a, o); }
    @Override public void glGenFramebuffers(int n, IntBuffer b) { fill(n, b); }
    @Override public void glGenRenderbuffers(int n, int[] a, int o) { fill(n, a, o); }
    @Override public void glGenRenderbuffers(int n, IntBuffer b) { fill(n, b); }
    @Override public void glGenVertexArrays(int n, int[] a, int o) { fill(n, a, o); }
    @Override public void glGenVertexArrays(int n, IntBuffer b) { fill(n, b); }
    @Override public int glGetAttribLocation(int p, String n) { calls++; return 0; }
    @Override public int glGetUniformLocation(int p, String n) { calls++; return 1; }
    @Override public int glCheckFramebufferStatus(int t) { return 0x8CD5; }
    @Override public String glGetString(int n) { return n == 0x1F00 ? "Lab" : n == 0x1F01 ? "Headless GL" : n == 0x1F02 ? "OpenGL ES 3.0 Headless" : n == 0x8B8C ? "OpenGL ES GLSL ES 3.00" : ""; }
    @Override public String glGetShaderInfoLog(int s) { return ""; }
    @Override public String glGetProgramInfoLog(int p) { return ""; }
    private static int value(int pname) {
        switch (pname) {
            case 0x0D33: return 4096;   // MAX_TEXTURE_SIZE
            case 0x8869: return 16;     // MAX_VERTEX_ATTRIBS
            case 0x8872: case 0x8B4D: case 0x8B4C: return 16;   // texture units
            case 0x8DFB: case 0x8DFD: return 256;  // uniform vectors
            case 0x8DFC: return 15;     // varying vectors
            case 0x84E8: return 4096;   // MAX_RENDERBUFFER_SIZE
            case 0x8D57: return 4;      // MAX_SAMPLES
            case 0x821B: return 3;      // MAJOR_VERSION
            case 0x0D50: case 0x0D51: case 0x0D52: case 0x0D53: return 8;   // colour bits
            case 0x0D56: return 24; case 0x0D57: return 8;   // depth, stencil bits
            default: return 0;
        }
    }
    @Override public void glGetIntegerv(int p, int[] a, int o) { if (o < a.length) a[o] = value(p); }
    @Override public void glGetIntegerv(int p, IntBuffer b) { b.put(b.position(), value(p)); }
    private static int status(int pname) { return pname == 0x8B81 || pname == 0x8B82 || pname == 0x8B83 ? 1 : 0; }   // compile, link, validate status
    @Override public void glGetShaderiv(int s, int p, int[] a, int o) { a[o] = status(p); }
    @Override public void glGetShaderiv(int s, int p, IntBuffer b) { b.put(b.position(), status(p)); }
    @Override public void glGetProgramiv(int s, int p, int[] a, int o) { a[o] = status(p); }
    @Override public void glGetProgramiv(int s, int p, IntBuffer b) { b.put(b.position(), status(p)); }
    @Override public void glDrawArrays(int m, int f, int c) { calls++; }
    @Override public void glDrawElements(int m, int c, int t, int o) { calls++; }
    @Override public void glDrawElements(int m, int c, int t, Buffer b) { calls++; }
    @Override public void glVertexAttribPointer(int i, int s, int t, boolean n, int st, Buffer b) { calls++; }
    @Override public void glVertexAttribIPointer(int i, int s, int t, int st, Buffer b) { calls++; }
    @Override public void glVertexPointer(int s, int t, int st, Buffer b) { calls++; }
    @Override public void glColorPointer(int s, int t, int st, Buffer b) { calls++; }
    @Override public void glNormalPointer(int t, int st, Buffer b) { calls++; }
    @Override public void glTexCoordPointer(int s, int t, int st, Buffer b) { calls++; }
    @Override public void glPointSizePointerOES(int t, int st, Buffer b) { calls++; }
    @Override public void glClear(int m) { calls++; }
    @Override public Buffer glMapBufferRange(int t, int o, int l, int a) { return ByteBuffer.allocateDirect(Math.max(0, l)).order(ByteOrder.nativeOrder()); }
}
