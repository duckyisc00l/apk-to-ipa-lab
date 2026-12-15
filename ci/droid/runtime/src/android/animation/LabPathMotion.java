package android.animation;

import android.graphics.Path;
import android.graphics.PathIterator;
import android.graphics.PointF;

/** lab: a point moving along a Path at even speed, as Android's path animators move (a moveTo is a jump). */
final class LabPathMotion implements TypeEvaluator<Object> {
    private float[] xs = new float[16], ys = new float[16], at = new float[16];
    private int n;
    LabPathMotion(Path path) {
        float sx = 0, sy = 0;
        PathIterator it = path.getPathIterator(); float[] p = new float[8];
        while (it.hasNext()) {
            int v = it.next(p, 0);
            if (v == PathIterator.VERB_MOVE) { add(p[0], p[1], true); sx = p[0]; sy = p[1]; }
            else if (v == PathIterator.VERB_LINE) add(p[2], p[3], false);
            else if (v == PathIterator.VERB_CLOSE) add(sx, sy, false);
        }
        if (n == 0) add(0, 0, true);
    }
    private void add(float x, float y, boolean jump) {
        if (n == xs.length) { xs = java.util.Arrays.copyOf(xs, n * 2); ys = java.util.Arrays.copyOf(ys, n * 2); at = java.util.Arrays.copyOf(at, n * 2); }
        at[n] = n == 0 ? 0 : at[n - 1] + (jump ? 0 : (float) Math.hypot(x - xs[n - 1], y - ys[n - 1]));
        xs[n] = x; ys[n] = y; n++;
    }
    PointF point(float f) {
        float total = at[n - 1];
        if (n == 1 || total <= 0) return new PointF(xs[n - 1], ys[n - 1]);
        float want = Math.max(0, Math.min(1, f)) * total;
        int i = 1; while (i < n - 1 && at[i] < want) i++;
        float seg = at[i] - at[i - 1];
        if (seg <= 0) return new PointF(xs[i], ys[i]);
        float t = (want - at[i - 1]) / seg;
        return new PointF(xs[i - 1] + (xs[i] - xs[i - 1]) * t, ys[i - 1] + (ys[i] - ys[i - 1]) * t);
    }
    public Object evaluate(float f, Object a, Object b) { return point(f); }
    /** evenly spaced samples for animators that need plain x and y numbers */
    float[][] samples(int count) {
        float[][] r = new float[2][count];
        for (int i = 0; i < count; i++) { PointF q = point(i / (float) (count - 1)); r[0][i] = q.x; r[1][i] = q.y; }
        return r;
    }
}
