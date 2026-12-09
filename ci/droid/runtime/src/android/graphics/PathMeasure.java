package android.graphics;

/**
 * Android's PathMeasure over this runtime's Path (curves are already flattened to line segments there): length, point
 * and tangent at a distance, and segments of a contour, one contour at a time (nextContour). Used by progress
 * indicators, path animations and text-on-path code.
 */
public class PathMeasure {
    public static final int POSITION_MATRIX_FLAG = 1, TANGENT_MATRIX_FLAG = 2;
    private float[][] mXy = new float[0][];   // each contour's points, a copy taken at setPath (as Android does)
    private boolean[] mClosed = new boolean[0];
    private int mContour = -1;
    private float[] mCum;   // cumulative length at each point of the current contour
    private int mN;

    public PathMeasure() {}
    public PathMeasure(Path path, boolean forceClosed) { setPath(path, forceClosed); }

    public void setPath(Path path, boolean forceClosed) {
        int k = 0;
        if (path != null) for (Path.Sub s : path.subs) if (s.n > 1) k++;
        mXy = new float[k][]; mClosed = new boolean[k];
        if (path != null) {
            int i = 0;
            for (Path.Sub s : path.subs) {
                if (s.n <= 1) continue;
                boolean close = (s.closed || forceClosed) && (s.xy[0] != s.xy[s.n * 2 - 2] || s.xy[1] != s.xy[s.n * 2 - 1]);
                float[] xy = new float[(s.n + (close ? 1 : 0)) * 2];
                System.arraycopy(s.xy, 0, xy, 0, s.n * 2);
                if (close) { xy[s.n * 2] = s.xy[0]; xy[s.n * 2 + 1] = s.xy[1]; }
                mXy[i] = xy; mClosed[i] = s.closed || forceClosed; i++;
            }
        }
        mContour = -1; mCum = null; mN = 0;
        nextContour();
    }

    public boolean nextContour() {
        if (mContour + 1 >= mXy.length) { mContour = mXy.length; mCum = null; mN = 0; return false; }
        mContour++;
        float[] xy = mXy[mContour];
        mN = xy.length / 2; mCum = new float[mN];
        for (int i = 1; i < mN; i++) mCum[i] = mCum[i - 1] + (float) Math.hypot(xy[i * 2] - xy[i * 2 - 2], xy[i * 2 + 1] - xy[i * 2 - 1]);
        return true;
    }
    public float getLength() { return mCum == null || mN == 0 ? 0 : mCum[mN - 1]; }
    public boolean isClosed() { return mCum != null && mClosed[mContour]; }

    /** index of the segment holding distance d (0 .. mN-2) */
    private int seg(float d) {
        int lo = 0, hi = mN - 2;
        while (lo < hi) { int m = (lo + hi + 1) >>> 1; if (mCum[m] <= d) lo = m; else hi = m - 1; }
        return Math.max(0, lo);
    }
    private void at(float d, float[] out) {   // out: x, y, tx, ty
        float[] xy = mXy[mContour]; int i = seg(d);
        float len = mCum[i + 1] - mCum[i], f = len > 0 ? (d - mCum[i]) / len : 0;
        float dx = xy[i * 2 + 2] - xy[i * 2], dy = xy[i * 2 + 3] - xy[i * 2 + 1];
        out[0] = xy[i * 2] + dx * f; out[1] = xy[i * 2 + 1] + dy * f;
        float l = (float) Math.hypot(dx, dy); out[2] = l > 0 ? dx / l : 1; out[3] = l > 0 ? dy / l : 0;
    }
    public boolean getPosTan(float distance, float[] pos, float[] tan) {
        if (mCum == null || mN < 2) return false;
        float d = Math.max(0, Math.min(getLength(), distance));
        float[] o = new float[4]; at(d, o);
        if (pos != null) { pos[0] = o[0]; pos[1] = o[1]; }
        if (tan != null) { tan[0] = o[2]; tan[1] = o[3]; }
        return true;
    }
    public boolean getMatrix(float distance, Matrix matrix, int flags) {
        float[] pos = new float[2], tan = new float[2];
        if (!getPosTan(distance, pos, tan)) return false;
        matrix.reset();
        if ((flags & TANGENT_MATRIX_FLAG) != 0) matrix.setSinCos(tan[1], tan[0]);
        if ((flags & POSITION_MATRIX_FLAG) != 0) matrix.postTranslate(pos[0], pos[1]);
        return true;
    }
    /** appends the part of the current contour between the two distances to dst */
    public boolean getSegment(float start, float stop, Path dst, boolean startWithMoveTo) {
        if (mCum == null || mN < 2) return false;
        float len = getLength();
        start = Math.max(0, start); stop = Math.min(len, stop);
        if (start > stop || len <= 0) return false;
        float[] xy = mXy[mContour], o = new float[4];
        at(start, o);
        if (startWithMoveTo || dst.subs.isEmpty()) dst.moveTo(o[0], o[1]); else dst.lineTo(o[0], o[1]);
        int i = seg(start) + 1;
        while (i < mN && mCum[i] < stop) { dst.lineTo(xy[i * 2], xy[i * 2 + 1]); i++; }
        at(stop, o); dst.lineTo(o[0], o[1]);
        return true;
    }
}
