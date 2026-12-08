package android.graphics;

/** Length, position and tangent along a path's contours (the path is already flattened into lines, so this walks them). */
public class PathMeasure {
    public static final int POSITION_MATRIX_FLAG = 1, TANGENT_MATRIX_FLAG = 2;
    private Path path; private boolean forceClosed; private int contour = -1;
    private float[] xy; private int n; private float[] acc; private boolean closed;
    public PathMeasure() {}
    public PathMeasure(Path p, boolean forceClosed) { setPath(p, forceClosed); }
    public void setPath(Path p, boolean forceClosed) { path = p; this.forceClosed = forceClosed; contour = -1; nextContour(); }
    public boolean nextContour() {
        if (path == null) { n = 0; return false; }
        while (++contour < path.subs.size()) {
            Path.Sub s = path.subs.get(contour);
            if (s.n < 2) continue;
            closed = s.closed || forceClosed;
            n = s.n + (closed ? 1 : 0);
            xy = new float[n * 2]; System.arraycopy(s.xy, 0, xy, 0, s.n * 2);
            if (closed) { xy[n * 2 - 2] = s.xy[0]; xy[n * 2 - 1] = s.xy[1]; }
            acc = new float[n];
            for (int i = 1; i < n; i++) acc[i] = acc[i - 1] + (float) Math.hypot(xy[i * 2] - xy[i * 2 - 2], xy[i * 2 + 1] - xy[i * 2 - 1]);
            return true;
        }
        n = 0; acc = null; return false;
    }
    public float getLength() { return n < 2 ? 0 : acc[n - 1]; }
    public boolean isClosed() { return n >= 2 && closed; }
    private int seg(float d) { int lo = 1, hi = n - 1; while (lo < hi) { int m = (lo + hi) >>> 1; if (acc[m] < d) lo = m + 1; else hi = m; } return lo; }
    public boolean getPosTan(float d, float[] pos, float[] tan) {
        if (n < 2) return false;
        d = Math.max(0, Math.min(d, getLength()));
        int i = seg(d); float len = acc[i] - acc[i - 1], t = len == 0 ? 0 : (d - acc[i - 1]) / len;
        float x0 = xy[i * 2 - 2], y0 = xy[i * 2 - 1], x1 = xy[i * 2], y1 = xy[i * 2 + 1];
        if (pos != null) { pos[0] = x0 + (x1 - x0) * t; pos[1] = y0 + (y1 - y0) * t; }
        if (tan != null) { float l = (float) Math.hypot(x1 - x0, y1 - y0); tan[0] = l == 0 ? 1 : (x1 - x0) / l; tan[1] = l == 0 ? 0 : (y1 - y0) / l; }
        return true;
    }
    public boolean getMatrix(float d, Matrix m, int flags) {
        float[] p = new float[2], t = new float[2];
        if (!getPosTan(d, p, t)) return false;
        m.reset();
        if ((flags & TANGENT_MATRIX_FLAG) != 0) m.setSinCos(t[1], t[0]);
        if ((flags & POSITION_MATRIX_FLAG) != 0) m.postTranslate(p[0], p[1]);
        return true;
    }
    public boolean getSegment(float start, float stop, Path dst, boolean startWithMoveTo) {
        float len = getLength(); start = Math.max(0, start); stop = Math.min(len, stop);
        if (n < 2 || start > stop) return false;
        float[] p = new float[2]; getPosTan(start, p, null);
        if (startWithMoveTo) dst.moveTo(p[0], p[1]); else dst.lineTo(p[0], p[1]);
        for (int i = seg(start); i < n && acc[i] < stop; i++) dst.lineTo(xy[i * 2], xy[i * 2 + 1]);
        getPosTan(stop, p, null); dst.lineTo(p[0], p[1]);
        return true;
    }
}
