package android.view.animation;

/** Cubic bezier easing from (0,0) to (1,1). */
public class PathInterpolator extends BaseInterpolator {
    private final float x1, y1, x2, y2;
    public PathInterpolator(float cx, float cy) { this(cx * 2 / 3f, cy * 2 / 3f, 1 + (cx - 1) * 2 / 3f, 1 + (cy - 1) * 2 / 3f); }
    public PathInterpolator(float x1, float y1, float x2, float y2) { this.x1 = x1; this.y1 = y1; this.x2 = x2; this.y2 = y2; }
    public PathInterpolator(android.graphics.Path p) { this(0.4f, 0, 0.2f, 1); }
    private static float b(float t, float p1, float p2) { float u = 1 - t; return 3 * u * u * t * p1 + 3 * u * t * t * p2 + t * t * t; }
    public float getInterpolation(float x) {
        float lo = 0, hi = 1, t = x;
        for (int i = 0; i < 30; i++) { t = (lo + hi) / 2; if (b(t, x1, x2) < x) lo = t; else hi = t; }
        return b(t, y1, y2);
    }
}
