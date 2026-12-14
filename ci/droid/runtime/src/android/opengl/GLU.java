package android.opengl;

import javax.microedition.khronos.opengles.GL10;

public class GLU {
    public GLU() {}
    public static String gluErrorString(int error) {
        switch (error) {
            case GL10.GL_NO_ERROR: return "no error";
            case GL10.GL_INVALID_ENUM: return "invalid enum";
            case GL10.GL_INVALID_VALUE: return "invalid value";
            case GL10.GL_INVALID_OPERATION: return "invalid operation";
            case GL10.GL_STACK_OVERFLOW: return "stack overflow";
            case GL10.GL_STACK_UNDERFLOW: return "stack underflow";
            case GL10.GL_OUT_OF_MEMORY: return "out of memory";
            default: return null;
        }
    }
    public static void gluLookAt(GL10 gl, float ex, float ey, float ez, float cx, float cy, float cz, float ux, float uy, float uz) {
        float[] m = new float[16]; Matrix.setLookAtM(m, 0, ex, ey, ez, cx, cy, cz, ux, uy, uz); gl.glMultMatrixf(m, 0);
    }
    public static void gluOrtho2D(GL10 gl, float left, float right, float bottom, float top) { gl.glOrthof(left, right, bottom, top, -1, 1); }
    public static void gluPerspective(GL10 gl, float fovy, float aspect, float zNear, float zFar) {
        float top = zNear * (float) Math.tan(fovy * (Math.PI / 360.0)), bottom = -top;
        gl.glFrustumf(bottom * aspect, top * aspect, bottom, top, zNear, zFar);
    }
    public static int gluProject(float x, float y, float z, float[] model, int mo, float[] proj, int po, int[] view, int vo, float[] win, int wo) {
        float[] s = new float[32]; Matrix.multiplyMM(s, 0, proj, po, model, mo);
        s[16] = x; s[17] = y; s[18] = z; s[19] = 1; Matrix.multiplyMV(s, 20, s, 0, s, 16);
        float w = s[23]; if (w == 0) return GL10.GL_FALSE;
        float rw = 1f / w;
        win[wo] = view[vo] + view[vo + 2] * (s[20] * rw + 1) * 0.5f;
        win[wo + 1] = view[vo + 1] + view[vo + 3] * (s[21] * rw + 1) * 0.5f;
        win[wo + 2] = (s[22] * rw + 1) * 0.5f;
        return GL10.GL_TRUE;
    }
    public static int gluUnProject(float wx, float wy, float wz, float[] model, int mo, float[] proj, int po, int[] view, int vo, float[] obj, int oo) {
        float[] s = new float[40]; Matrix.multiplyMM(s, 0, proj, po, model, mo);
        if (!Matrix.invertM(s, 16, s, 0)) return GL10.GL_FALSE;
        s[32] = 2 * (wx - view[vo]) / view[vo + 2] - 1; s[33] = 2 * (wy - view[vo + 1]) / view[vo + 3] - 1; s[34] = 2 * wz - 1; s[35] = 1;
        Matrix.multiplyMV(obj, oo, s, 16, s, 32);
        return GL10.GL_TRUE;
    }
}
