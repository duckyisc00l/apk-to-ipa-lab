package android.opengl;

/** 4x4 column-major float matrices and vectors, the OpenGL layout (m[col * 4 + row]) */
public class Matrix {
    public Matrix() {}
    private static final ThreadLocal<float[]> TMP = new ThreadLocal<float[]>() { @Override protected float[] initialValue() { return new float[32]; } };

    public static void multiplyMM(float[] result, int ro, float[] lhs, int lo, float[] rhs, int rro) {
        float[] t = TMP.get();
        for (int i = 0; i < 4; i++) {          // column of rhs
            for (int j = 0; j < 4; j++) {      // row of lhs
                float s = 0;
                for (int k = 0; k < 4; k++) s += lhs[lo + k * 4 + j] * rhs[rro + i * 4 + k];
                t[i * 4 + j] = s;
            }
        }
        System.arraycopy(t, 0, result, ro, 16);
    }
    public static void multiplyMV(float[] result, int ro, float[] lhs, int lo, float[] v, int vo) {
        float x = v[vo], y = v[vo + 1], z = v[vo + 2], w = v[vo + 3];
        for (int j = 0; j < 4; j++) result[ro + j] = lhs[lo + j] * x + lhs[lo + 4 + j] * y + lhs[lo + 8 + j] * z + lhs[lo + 12 + j] * w;
    }
    public static void transposeM(float[] mt, int to, float[] m, int mo) {
        for (int i = 0; i < 4; i++) { int b = i * 4 + mo; mt[i + to] = m[b]; mt[i + 4 + to] = m[b + 1]; mt[i + 8 + to] = m[b + 2]; mt[i + 12 + to] = m[b + 3]; }
    }
    public static boolean invertM(float[] inv, int io, float[] m, int mo) {
        float a0 = m[mo], a1 = m[mo + 1], a2 = m[mo + 2], a3 = m[mo + 3], a4 = m[mo + 4], a5 = m[mo + 5], a6 = m[mo + 6], a7 = m[mo + 7];
        float a8 = m[mo + 8], a9 = m[mo + 9], a10 = m[mo + 10], a11 = m[mo + 11], a12 = m[mo + 12], a13 = m[mo + 13], a14 = m[mo + 14], a15 = m[mo + 15];
        float[] r = TMP.get();
        r[0] = a5 * a10 * a15 - a5 * a11 * a14 - a9 * a6 * a15 + a9 * a7 * a14 + a13 * a6 * a11 - a13 * a7 * a10;
        r[4] = -a4 * a10 * a15 + a4 * a11 * a14 + a8 * a6 * a15 - a8 * a7 * a14 - a12 * a6 * a11 + a12 * a7 * a10;
        r[8] = a4 * a9 * a15 - a4 * a11 * a13 - a8 * a5 * a15 + a8 * a7 * a13 + a12 * a5 * a11 - a12 * a7 * a9;
        r[12] = -a4 * a9 * a14 + a4 * a10 * a13 + a8 * a5 * a14 - a8 * a6 * a13 - a12 * a5 * a10 + a12 * a6 * a9;
        r[1] = -a1 * a10 * a15 + a1 * a11 * a14 + a9 * a2 * a15 - a9 * a3 * a14 - a13 * a2 * a11 + a13 * a3 * a10;
        r[5] = a0 * a10 * a15 - a0 * a11 * a14 - a8 * a2 * a15 + a8 * a3 * a14 + a12 * a2 * a11 - a12 * a3 * a10;
        r[9] = -a0 * a9 * a15 + a0 * a11 * a13 + a8 * a1 * a15 - a8 * a3 * a13 - a12 * a1 * a11 + a12 * a3 * a9;
        r[13] = a0 * a9 * a14 - a0 * a10 * a13 - a8 * a1 * a14 + a8 * a2 * a13 + a12 * a1 * a10 - a12 * a2 * a9;
        r[2] = a1 * a6 * a15 - a1 * a7 * a14 - a5 * a2 * a15 + a5 * a3 * a14 + a13 * a2 * a7 - a13 * a3 * a6;
        r[6] = -a0 * a6 * a15 + a0 * a7 * a14 + a4 * a2 * a15 - a4 * a3 * a14 - a12 * a2 * a7 + a12 * a3 * a6;
        r[10] = a0 * a5 * a15 - a0 * a7 * a13 - a4 * a1 * a15 + a4 * a3 * a13 + a12 * a1 * a7 - a12 * a3 * a5;
        r[14] = -a0 * a5 * a14 + a0 * a6 * a13 + a4 * a1 * a14 - a4 * a2 * a13 - a12 * a1 * a6 + a12 * a2 * a5;
        r[3] = -a1 * a6 * a11 + a1 * a7 * a10 + a5 * a2 * a11 - a5 * a3 * a10 - a9 * a2 * a7 + a9 * a3 * a6;
        r[7] = a0 * a6 * a11 - a0 * a7 * a10 - a4 * a2 * a11 + a4 * a3 * a10 + a8 * a2 * a7 - a8 * a3 * a6;
        r[11] = -a0 * a5 * a11 + a0 * a7 * a9 + a4 * a1 * a11 - a4 * a3 * a9 - a8 * a1 * a7 + a8 * a3 * a5;
        r[15] = a0 * a5 * a10 - a0 * a6 * a9 - a4 * a1 * a10 + a4 * a2 * a9 + a8 * a1 * a6 - a8 * a2 * a5;
        float det = a0 * r[0] + a1 * r[4] + a2 * r[8] + a3 * r[12];
        if (det == 0) return false;
        float id = 1f / det;
        for (int i = 0; i < 16; i++) inv[io + i] = r[i] * id;
        return true;
    }
    public static void orthoM(float[] m, int o, float left, float right, float bottom, float top, float near, float far) {
        if (left == right || bottom == top || near == far) throw new IllegalArgumentException();
        float rw = 1f / (right - left), rh = 1f / (top - bottom), rd = 1f / (far - near);
        setZero(m, o);
        m[o] = 2 * rw; m[o + 5] = 2 * rh; m[o + 10] = -2 * rd;
        m[o + 12] = -(right + left) * rw; m[o + 13] = -(top + bottom) * rh; m[o + 14] = -(far + near) * rd; m[o + 15] = 1;
    }
    public static void frustumM(float[] m, int o, float left, float right, float bottom, float top, float near, float far) {
        if (left == right || top == bottom || near == far || near <= 0 || far <= 0) throw new IllegalArgumentException();
        float rw = 1f / (right - left), rh = 1f / (top - bottom), rd = 1f / (near - far);
        setZero(m, o);
        m[o] = 2 * near * rw; m[o + 5] = 2 * near * rh;
        m[o + 8] = (right + left) * rw; m[o + 9] = (top + bottom) * rh; m[o + 10] = (far + near) * rd; m[o + 11] = -1;
        m[o + 14] = 2 * far * near * rd;
    }
    public static void perspectiveM(float[] m, int o, float fovy, float aspect, float zNear, float zFar) {
        float f = 1f / (float) Math.tan(fovy * (Math.PI / 360.0)), rd = 1f / (zNear - zFar);
        setZero(m, o);
        m[o] = f / aspect; m[o + 5] = f; m[o + 10] = (zFar + zNear) * rd; m[o + 11] = -1; m[o + 14] = 2 * zFar * zNear * rd;
    }
    public static float length(float x, float y, float z) { return (float) Math.sqrt(x * x + y * y + z * z); }
    private static void setZero(float[] m, int o) { for (int i = 0; i < 16; i++) m[o + i] = 0; }
    public static void setIdentityM(float[] m, int o) { setZero(m, o); m[o] = m[o + 5] = m[o + 10] = m[o + 15] = 1; }
    public static void scaleM(float[] r, int ro, float[] m, int mo, float x, float y, float z) {
        for (int i = 0; i < 4; i++) { r[ro + i] = m[mo + i] * x; r[ro + 4 + i] = m[mo + 4 + i] * y; r[ro + 8 + i] = m[mo + 8 + i] * z; r[ro + 12 + i] = m[mo + 12 + i]; }
    }
    public static void scaleM(float[] m, int o, float x, float y, float z) {
        for (int i = 0; i < 4; i++) { m[o + i] *= x; m[o + 4 + i] *= y; m[o + 8 + i] *= z; }
    }
    public static void translateM(float[] r, int ro, float[] m, int mo, float x, float y, float z) {
        for (int i = 0; i < 12; i++) r[ro + i] = m[mo + i];
        for (int i = 0; i < 4; i++) r[ro + 12 + i] = m[mo + i] * x + m[mo + 4 + i] * y + m[mo + 8 + i] * z + m[mo + 12 + i];
    }
    public static void translateM(float[] m, int o, float x, float y, float z) {
        for (int i = 0; i < 4; i++) m[o + 12 + i] += m[o + i] * x + m[o + 4 + i] * y + m[o + 8 + i] * z;
    }
    public static void rotateM(float[] r, int ro, float[] m, int mo, float a, float x, float y, float z) {
        float[] t = TMP.get();
        setRotateM(t, 16, a, x, y, z);
        multiplyMM(r, ro, m, mo, t, 16);
    }
    public static void rotateM(float[] m, int o, float a, float x, float y, float z) {
        float[] t = TMP.get();
        setRotateM(t, 16, a, x, y, z);
        float[] copy = new float[16]; System.arraycopy(m, o, copy, 0, 16);
        multiplyMM(m, o, copy, 0, t, 16);
    }
    public static void setRotateM(float[] m, int o, float a, float x, float y, float z) {
        m[o + 3] = m[o + 7] = m[o + 11] = m[o + 12] = m[o + 13] = m[o + 14] = 0; m[o + 15] = 1;
        a *= (float) (Math.PI / 180.0);
        float s = (float) Math.sin(a), c = (float) Math.cos(a);
        if (x == 1 && y == 0 && z == 0) { m[o + 5] = c; m[o + 10] = c; m[o + 6] = s; m[o + 9] = -s; m[o + 1] = m[o + 2] = m[o + 4] = m[o + 8] = 0; m[o] = 1; return; }
        if (x == 0 && y == 1 && z == 0) { m[o] = c; m[o + 10] = c; m[o + 8] = s; m[o + 2] = -s; m[o + 1] = m[o + 4] = m[o + 6] = m[o + 9] = 0; m[o + 5] = 1; return; }
        if (x == 0 && y == 0 && z == 1) { m[o] = c; m[o + 5] = c; m[o + 1] = s; m[o + 4] = -s; m[o + 2] = m[o + 6] = m[o + 8] = m[o + 9] = 0; m[o + 10] = 1; return; }
        float len = length(x, y, z);
        if (len != 1) { float r = 1f / len; x *= r; y *= r; z *= r; }
        float nc = 1 - c, xy = x * y, yz = y * z, zx = z * x, xs = x * s, ys = y * s, zs = z * s;
        m[o] = x * x * nc + c; m[o + 4] = xy * nc - zs; m[o + 8] = zx * nc + ys;
        m[o + 1] = xy * nc + zs; m[o + 5] = y * y * nc + c; m[o + 9] = yz * nc - xs;
        m[o + 2] = zx * nc - ys; m[o + 6] = yz * nc + xs; m[o + 10] = z * z * nc + c;
    }
    @Deprecated public static void setRotateEulerM(float[] m, int o, float x, float y, float z) { setRotateEulerM2(m, o, x, y, z); }
    public static void setRotateEulerM2(float[] m, int o, float x, float y, float z) {
        x *= (float) (Math.PI / 180.0); y *= (float) (Math.PI / 180.0); z *= (float) (Math.PI / 180.0);
        float cx = (float) Math.cos(x), sx = (float) Math.sin(x), cy = (float) Math.cos(y), sy = (float) Math.sin(y), cz = (float) Math.cos(z), sz = (float) Math.sin(z);
        float cxsy = cx * sy, sxsy = sx * sy;
        m[o] = cy * cz; m[o + 1] = -cy * sz; m[o + 2] = sy; m[o + 3] = 0;
        m[o + 4] = sxsy * cz + cx * sz; m[o + 5] = -sxsy * sz + cx * cz; m[o + 6] = -sx * cy; m[o + 7] = 0;
        m[o + 8] = -cxsy * cz + sx * sz; m[o + 9] = cxsy * sz + sx * cz; m[o + 10] = cx * cy; m[o + 11] = 0;
        m[o + 12] = 0; m[o + 13] = 0; m[o + 14] = 0; m[o + 15] = 1;
    }
    public static void setLookAtM(float[] rm, int o, float ex, float ey, float ez, float cx, float cy, float cz, float ux, float uy, float uz) {
        float fx = cx - ex, fy = cy - ey, fz = cz - ez;
        float rlf = 1f / length(fx, fy, fz); fx *= rlf; fy *= rlf; fz *= rlf;
        float sx = fy * uz - fz * uy, sy = fz * ux - fx * uz, sz = fx * uy - fy * ux;
        float rls = 1f / length(sx, sy, sz); sx *= rls; sy *= rls; sz *= rls;
        float vx = sy * fz - sz * fy, vy = sz * fx - sx * fz, vz = sx * fy - sy * fx;
        rm[o] = sx; rm[o + 1] = vx; rm[o + 2] = -fx; rm[o + 3] = 0;
        rm[o + 4] = sy; rm[o + 5] = vy; rm[o + 6] = -fy; rm[o + 7] = 0;
        rm[o + 8] = sz; rm[o + 9] = vz; rm[o + 10] = -fz; rm[o + 11] = 0;
        rm[o + 12] = 0; rm[o + 13] = 0; rm[o + 14] = 0; rm[o + 15] = 1;
        translateM(rm, o, -ex, -ey, -ez);
    }
}
