package android.graphics;

/** A 2D affine matrix (perspective entries are kept but ignored when drawing). */
public class Matrix {
    public static final int MSCALE_X = 0, MSKEW_X = 1, MTRANS_X = 2, MSKEW_Y = 3, MSCALE_Y = 4, MTRANS_Y = 5, MPERSP_0 = 6, MPERSP_1 = 7, MPERSP_2 = 8;
    public enum ScaleToFit { FILL, START, CENTER, END }
    public static final Matrix IDENTITY_MATRIX = new Matrix();
    final float[] v = { 1, 0, 0, 0, 1, 0, 0, 0, 1 };
    public Matrix() {}
    public Matrix(Matrix src) { set(src); }
    public boolean isIdentity() { return v[0] == 1 && v[1] == 0 && v[2] == 0 && v[3] == 0 && v[4] == 1 && v[5] == 0; }
    public boolean isAffine() { return true; }
    public boolean rectStaysRect() { return v[1] == 0 && v[3] == 0; }
    public void set(Matrix src) { if (src == null) reset(); else System.arraycopy(src.v, 0, v, 0, 9); }
    public void reset() { float[] i = { 1, 0, 0, 0, 1, 0, 0, 0, 1 }; System.arraycopy(i, 0, v, 0, 9); }
    public void getValues(float[] out) { System.arraycopy(v, 0, out, 0, 9); }
    public void setValues(float[] in) { System.arraycopy(in, 0, v, 0, 9); }
    private static float[] mul(float[] a, float[] b) {
        return new float[] { a[0] * b[0] + a[1] * b[3], a[0] * b[1] + a[1] * b[4], a[0] * b[2] + a[1] * b[5] + a[2], a[3] * b[0] + a[4] * b[3], a[3] * b[1] + a[4] * b[4], a[3] * b[2] + a[4] * b[5] + a[5], 0, 0, 1 };
    }
    private static float[] t(float dx, float dy) { return new float[] { 1, 0, dx, 0, 1, dy, 0, 0, 1 }; }
    private static float[] s(float sx, float sy, float px, float py) { return new float[] { sx, 0, px - sx * px, 0, sy, py - sy * py, 0, 0, 1 }; }
    private static float[] r(float deg, float px, float py) { double a = Math.toRadians(deg); float c = (float) Math.cos(a), sn = (float) Math.sin(a); return new float[] { c, -sn, sn * py + (1 - c) * px, sn, c, -sn * px + (1 - c) * py, 0, 0, 1 }; }
    private static float[] k(float kx, float ky, float px, float py) { return new float[] { 1, kx, -kx * py, ky, 1, -ky * px, 0, 0, 1 }; }
    private void setTo(float[] m) { System.arraycopy(m, 0, v, 0, 9); }
    public void setTranslate(float dx, float dy) { setTo(t(dx, dy)); }
    public void setScale(float sx, float sy, float px, float py) { setTo(s(sx, sy, px, py)); }
    public void setScale(float sx, float sy) { setTo(s(sx, sy, 0, 0)); }
    public void setRotate(float d, float px, float py) { setTo(r(d, px, py)); }
    public void setRotate(float d) { setTo(r(d, 0, 0)); }
    public void setSinCos(float sin, float cos, float px, float py) { setTo(new float[] { cos, -sin, sin * py + (1 - cos) * px, sin, cos, -sin * px + (1 - cos) * py, 0, 0, 1 }); }
    public void setSinCos(float sin, float cos) { setSinCos(sin, cos, 0, 0); }
    public void setSkew(float kx, float ky, float px, float py) { setTo(k(kx, ky, px, py)); }
    public void setSkew(float kx, float ky) { setTo(k(kx, ky, 0, 0)); }
    public boolean setConcat(Matrix a, Matrix b) { setTo(mul(a.v, b.v)); return true; }
    public boolean preTranslate(float dx, float dy) { setTo(mul(v, t(dx, dy))); return true; }
    public boolean preScale(float sx, float sy, float px, float py) { setTo(mul(v, s(sx, sy, px, py))); return true; }
    public boolean preScale(float sx, float sy) { return preScale(sx, sy, 0, 0); }
    public boolean preRotate(float d, float px, float py) { setTo(mul(v, r(d, px, py))); return true; }
    public boolean preRotate(float d) { return preRotate(d, 0, 0); }
    public boolean preSkew(float kx, float ky, float px, float py) { setTo(mul(v, k(kx, ky, px, py))); return true; }
    public boolean preSkew(float kx, float ky) { return preSkew(kx, ky, 0, 0); }
    public boolean preConcat(Matrix o) { setTo(mul(v, o.v)); return true; }
    public boolean postTranslate(float dx, float dy) { setTo(mul(t(dx, dy), v)); return true; }
    public boolean postScale(float sx, float sy, float px, float py) { setTo(mul(s(sx, sy, px, py), v)); return true; }
    public boolean postScale(float sx, float sy) { return postScale(sx, sy, 0, 0); }
    public boolean postRotate(float d, float px, float py) { setTo(mul(r(d, px, py), v)); return true; }
    public boolean postRotate(float d) { return postRotate(d, 0, 0); }
    public boolean postSkew(float kx, float ky, float px, float py) { setTo(mul(k(kx, ky, px, py), v)); return true; }
    public boolean postSkew(float kx, float ky) { return postSkew(kx, ky, 0, 0); }
    public boolean postConcat(Matrix o) { setTo(mul(o.v, v)); return true; }
    public boolean setRectToRect(RectF src, RectF dst, ScaleToFit stf) {
        if (src.isEmpty()) { reset(); return false; }
        float sx = dst.width() / src.width(), sy = dst.height() / src.height(), tx, ty;
        if (stf != ScaleToFit.FILL) { float sc = Math.min(sx, sy); sx = sy = sc; }
        tx = dst.left - src.left * sx; ty = dst.top - src.top * sy;
        if (stf == ScaleToFit.CENTER || stf == ScaleToFit.END) { float dw = dst.width() - src.width() * sx, dh = dst.height() - src.height() * sy; if (stf == ScaleToFit.CENTER) { dw /= 2; dh /= 2; } tx += dw; ty += dh; }
        setTo(new float[] { sx, 0, tx, 0, sy, ty, 0, 0, 1 }); return true;
    }
    public boolean setPolyToPoly(float[] src, int si, float[] dst, int di, int count) { return false; }
    public boolean invert(Matrix out) {
        float det = v[0] * v[4] - v[1] * v[3]; if (det == 0) return false;
        float a = v[4] / det, b = -v[1] / det, d = -v[3] / det, e = v[0] / det, c = -(a * v[2] + b * v[5]), f = -(d * v[2] + e * v[5]);
        if (out != null) out.setTo(new float[] { a, b, c, d, e, f, 0, 0, 1 }); return true;
    }
    public void mapPoints(float[] dst, int di, float[] src, int si, int count) {
        for (int i = 0; i < count; i++) { float x = src[si + i * 2], y = src[si + i * 2 + 1]; dst[di + i * 2] = v[0] * x + v[1] * y + v[2]; dst[di + i * 2 + 1] = v[3] * x + v[4] * y + v[5]; }
    }
    public void mapPoints(float[] dst, float[] src) { mapPoints(dst, 0, src, 0, src.length / 2); }
    public void mapPoints(float[] pts) { mapPoints(pts, 0, pts, 0, pts.length / 2); }
    public void mapVectors(float[] dst, int di, float[] src, int si, int count) { for (int i = 0; i < count; i++) { float x = src[si + i * 2], y = src[si + i * 2 + 1]; dst[di + i * 2] = v[0] * x + v[1] * y; dst[di + i * 2 + 1] = v[3] * x + v[4] * y; } }
    public void mapVectors(float[] vecs) { mapVectors(vecs, 0, vecs, 0, vecs.length / 2); }
    public void mapVectors(float[] dst, float[] src) { mapVectors(dst, 0, src, 0, src.length / 2); }
    public boolean mapRect(RectF dst, RectF src) {
        float[] p = { src.left, src.top, src.right, src.top, src.right, src.bottom, src.left, src.bottom }; mapPoints(p);
        dst.set(Math.min(Math.min(p[0], p[2]), Math.min(p[4], p[6])), Math.min(Math.min(p[1], p[3]), Math.min(p[5], p[7])), Math.max(Math.max(p[0], p[2]), Math.max(p[4], p[6])), Math.max(Math.max(p[1], p[3]), Math.max(p[5], p[7])));
        return rectStaysRect();
    }
    public boolean mapRect(RectF r) { return mapRect(r, new RectF(r)); }
    public float mapRadius(float r) { return r * (float) Math.sqrt(Math.abs(v[0] * v[4] - v[1] * v[3])); }
    public boolean equals(Object o) { return o instanceof Matrix && java.util.Arrays.equals(v, ((Matrix) o).v); }
    public int hashCode() { return java.util.Arrays.hashCode(v); }
    public String toString() { return "Matrix" + java.util.Arrays.toString(v); }
    public String toShortString() { return java.util.Arrays.toString(v); }
}
