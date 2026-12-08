package lab.droid.ios;

import java.nio.*;
import org.robovm.rt.VM;
import org.robovm.rt.bro.Bro;
import org.robovm.rt.bro.annotation.*;
import org.robovm.rt.bro.ptr.BytePtr;

/** The GL calls whose Java form C can't take as-is (strings out, string arrays, mapped buffers). The rest: IosGlBase. */
final class IosGl extends IosGlBase {
    @Library("OpenGLES")
    static final class R {
        static { Bro.bind(R.class); }
        @Bridge(symbol = "glShaderSource", optional = true) static native void shaderSource(int shader, int count, @Pointer long strings, @Pointer long lengths);
        @Bridge(symbol = "glGetShaderInfoLog", optional = true) static native void shaderInfoLog(int shader, int size, @Pointer long len, @Pointer long buf);
        @Bridge(symbol = "glGetProgramInfoLog", optional = true) static native void programInfoLog(int program, int size, @Pointer long len, @Pointer long buf);
        @Bridge(symbol = "glGetShaderiv", optional = true) static native void shaderiv(int shader, int pname, @Pointer long out);
        @Bridge(symbol = "glGetProgramiv", optional = true) static native void programiv(int program, int pname, @Pointer long out);
        @Bridge(symbol = "glTransformFeedbackVaryings", optional = true) static native void tfVaryings(int program, int count, @Pointer long names, int mode);
        @Bridge(symbol = "glGetUniformIndices", optional = true) static native void uniformIndices(int program, int count, @Pointer long names, @Pointer long out);
        @Bridge(symbol = "glMapBufferRange", optional = true) static native @Pointer long mapBufferRange(int target, @MachineSizedSInt long offset, @MachineSizedSInt long length, int access);
        @Bridge(symbol = "glGetBufferPointerv", optional = true) static native void bufferPointerv(int target, int pname, @Pointer long out);
        @Bridge(symbol = "glGetBufferParameteriv", optional = true) static native void bufferParameteriv(int target, int pname, @Pointer long out);
    }
    private static String text(byte[] b, int len) { try { return new String(b, 0, Math.max(0, Math.min(len, b.length)), "UTF-8"); } catch (Exception e) { return ""; } }
    private static int iv(boolean program, int id, int pname) { int[] v = new int[1]; if (program) R.programiv(id, pname, A(v, 0, 2)); else R.shaderiv(id, pname, A(v, 0, 2)); return v[0]; }
    /** C string array for the duration of a call: the address array plus the strings it points to */
    private static long[] cstrings(String[] s, Object[] keep) {
        long[] p = new long[s.length];
        for (int i = 0; i < s.length; i++) { BytePtr b = BytePtr.toBytePtrAsciiZ(s[i] == null ? "" : s[i]); keep[i] = b; p[i] = b.getHandle(); }
        return p;
    }

    public void glShaderSource(int shader, String src) {
        byte[] b; try { b = (src == null ? "" : src).getBytes("UTF-8"); } catch (Exception e) { b = new byte[0]; }
        byte[] z = new byte[b.length + 1]; System.arraycopy(b, 0, z, 0, b.length);
        long[] p = { A(z, 0, 0) };
        R.shaderSource(shader, 1, A(p, 0, 3), 0);
        KEEP.set(z);
    }
    public String glGetShaderInfoLog(int shader) {
        int n = Math.max(1, iv(false, shader, 0x8B84 /* GL_INFO_LOG_LENGTH */)); byte[] b = new byte[n + 1]; int[] len = new int[1];
        R.shaderInfoLog(shader, b.length, A(len, 0, 2), A(b, 0, 0)); return text(b, len[0]);
    }
    public String glGetProgramInfoLog(int program) {
        int n = Math.max(1, iv(true, program, 0x8B84)); byte[] b = new byte[n + 1]; int[] len = new int[1];
        R.programInfoLog(program, b.length, A(len, 0, 2), A(b, 0, 0)); return text(b, len[0]);
    }
    public String glGetShaderSource(int shader) {
        int n = Math.max(1, iv(false, shader, 0x8B88 /* GL_SHADER_SOURCE_LENGTH */)); byte[] b = new byte[n + 1]; int[] len = new int[1];
        glGetShaderSource(shader, b.length, len, 0, b, 0); return text(b, len[0]);
    }
    public String glGetActiveAttrib(int program, int index, int[] size, int sizeOff, int[] type, int typeOff) {
        int n = Math.max(1, iv(true, program, 0x8B8A /* GL_ACTIVE_ATTRIBUTE_MAX_LENGTH */)); byte[] b = new byte[n + 1]; int[] len = new int[1];
        glGetActiveAttrib(program, index, b.length, len, 0, size, sizeOff, type, typeOff, b, 0); return text(b, len[0]);
    }
    public String glGetActiveAttrib(int program, int index, IntBuffer size, IntBuffer type) {
        int[] s = new int[1], t = new int[1]; String r = glGetActiveAttrib(program, index, s, 0, t, 0);
        if (size != null) size.put(size.position(), s[0]); if (type != null) type.put(type.position(), t[0]); return r;
    }
    public String glGetActiveUniform(int program, int index, int[] size, int sizeOff, int[] type, int typeOff) {
        int n = Math.max(1, iv(true, program, 0x8B87 /* GL_ACTIVE_UNIFORM_MAX_LENGTH */)); byte[] b = new byte[n + 1]; int[] len = new int[1];
        glGetActiveUniform(program, index, b.length, len, 0, size, sizeOff, type, typeOff, b, 0); return text(b, len[0]);
    }
    public String glGetActiveUniform(int program, int index, IntBuffer size, IntBuffer type) {
        int[] s = new int[1], t = new int[1]; String r = glGetActiveUniform(program, index, s, 0, t, 0);
        if (size != null) size.put(size.position(), s[0]); if (type != null) type.put(type.position(), t[0]); return r;
    }
    public String glGetTransformFeedbackVarying(int program, int index, int[] size, int sizeOff, int[] type, int typeOff) {
        int n = Math.max(1, iv(true, program, 0x8C76 /* GL_TRANSFORM_FEEDBACK_VARYING_MAX_LENGTH */)); byte[] b = new byte[n + 1]; int[] len = new int[1];
        glGetTransformFeedbackVarying(program, index, b.length, len, 0, size, sizeOff, type, typeOff, b, 0); return text(b, len[0]);
    }
    public String glGetTransformFeedbackVarying(int program, int index, IntBuffer size, IntBuffer type) {
        int[] s = new int[1], t = new int[1]; String r = glGetTransformFeedbackVarying(program, index, s, 0, t, 0);
        if (size != null) size.put(size.position(), s[0]); if (type != null) type.put(type.position(), t[0]); return r;
    }
    public String glGetActiveUniformBlockName(int program, int index) {
        int[] n = new int[1]; glGetActiveUniformBlockiv(program, index, 0x8A41 /* GL_UNIFORM_BLOCK_NAME_LENGTH */, n, 0);
        byte[] b = new byte[Math.max(1, n[0]) + 1]; int[] len = new int[1];
        glGetActiveUniformBlockName(program, index, b.length, len, 0, b, 0); return text(b, len[0]);
    }
    public void glTransformFeedbackVaryings(int program, String[] names, int mode) {
        Object[] keep = new Object[names.length]; long[] p = cstrings(names, keep);
        R.tfVaryings(program, names.length, A(p, 0, 3), mode); KEEP.set(keep);
    }
    public void glGetUniformIndices(int program, String[] names, int[] out, int off) {
        Object[] keep = new Object[names.length]; long[] p = cstrings(names, keep);
        R.uniformIndices(program, names.length, A(p, 0, 3), A(out, off, 2)); KEEP.set(keep);
    }
    public void glGetUniformIndices(int program, String[] names, IntBuffer out) {
        Object[] keep = new Object[names.length]; long[] p = cstrings(names, keep);
        R.uniformIndices(program, names.length, A(p, 0, 3), B(out)); KEEP.set(keep);
    }
    public Buffer glMapBufferRange(int target, int offset, int length, int access) {
        long p = R.mapBufferRange(target, offset, length, access);
        return p == 0 ? null : VM.newDirectByteBuffer(p, length).order(ByteOrder.nativeOrder());
    }
    public Buffer glGetBufferPointerv(int target, int pname) {
        long[] p = new long[1]; R.bufferPointerv(target, pname, A(p, 0, 3));
        int[] len = new int[1]; R.bufferParameteriv(target, 0x9120 /* GL_BUFFER_MAP_LENGTH */, A(len, 0, 2));
        return p[0] == 0 ? null : VM.newDirectByteBuffer(p[0], len[0]).order(ByteOrder.nativeOrder());
    }
}
