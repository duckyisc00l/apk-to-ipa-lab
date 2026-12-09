package lab.droid;

import android.os.SystemClock;
import android.view.animation.Interpolator;

/** One axis of Scroller/OverScroller motion: timed scrolls, flings on Android's spline curve, and spring-backs. */
public final class ScrollMotion {
    private static final float INFLEXION = 0.35f, DECEL = (float) (Math.log(0.78) / Math.log(0.9));
    public int start, curr, fin, over; public float velocity, currVelocity;
    public long startTime; public int duration; public boolean finished = true;
    private int mode; // 0 scroll, 1 fling, 2 spring back
    private float friction = 0.015f;
    private Interpolator interp;
    private final float physCoeff;

    public ScrollMotion() { physCoeff = 9.80665f * 39.37f * (Droid.res == null ? 3f : Droid.res.density()) * 160f * 0.84f; }
    public void setFriction(float f) { friction = f; }
    public void setInterpolator(Interpolator i) { interp = i; }

    public void startScroll(int s, int d, int dur) {
        mode = 0; finished = d == 0 && dur <= 0; start = curr = s; fin = s + d; duration = Math.max(0, dur); startTime = SystemClock.uptimeMillis(); velocity = currVelocity = 0;
        if (duration == 0) { curr = fin; finished = true; }
    }
    double splineDistance(float v) { double l = Math.log(INFLEXION * Math.abs(v) / (friction * physCoeff)); return friction * physCoeff * Math.exp(DECEL / (DECEL - 1.0) * l); }
    int splineDuration(float v) { double l = Math.log(INFLEXION * Math.abs(v) / (friction * physCoeff)); return (int) (1000.0 * Math.exp(l / (DECEL - 1.0))); }
    public void fling(int s, int v, int min, int max, int overDist) {
        over = overDist; start = curr = s; velocity = currVelocity = v; startTime = SystemClock.uptimeMillis(); mode = 1;
        if (s < min || s > max) { springBack(s, min, max); return; }
        if (v == 0) { fin = s; duration = 0; finished = true; return; }
        double dist = splineDistance(v) * Math.signum(v);
        duration = Math.max(1, splineDuration(v));
        int target = (int) Math.round(s + dist);
        int lo = min - overDist, hi = max + overDist;
        if (target < lo || target > hi) {
            // stop at the edge: shorten the curve so it ends there
            int edge = target < lo ? lo : hi;
            double frac = Math.abs(dist) < 1 ? 1 : Math.min(1, Math.abs((edge - s) / dist));
            duration = Math.max(1, (int) (duration * Math.sqrt(frac)));
            target = edge;
        }
        fin = target; finished = false;
    }
    public boolean springBack(int s, int min, int max) {
        start = curr = s; velocity = currVelocity = 0; startTime = SystemClock.uptimeMillis(); mode = 2;
        if (s < min) fin = min; else if (s > max) fin = max; else { fin = s; finished = true; duration = 0; return false; }
        duration = 250; finished = false; return true;
    }
    /** advance to now; false once finished */
    public boolean update() {
        if (finished) return false;
        long t = SystemClock.uptimeMillis() - startTime;
        if (t >= duration) { curr = fin; currVelocity = 0; finished = true; return true; }
        float x = (float) t / duration;
        float p;
        if (mode == 1) { p = (float) (1 - Math.pow(1 - x, DECEL)); currVelocity = (float) ((fin - start) * DECEL * Math.pow(1 - x, DECEL - 1) * 1000.0 / duration); }
        else if (interp != null && mode == 0) p = interp.getInterpolation(x);
        else { p = viscous(x); currVelocity = 0; }
        curr = start + Math.round(p * (fin - start));
        return true;
    }
    private static float viscous(float x) {
        // Android's default scroll curve ("viscous fluid")
        x *= 8f;
        if (x < 1f) x -= 1f - (float) Math.exp(-x);
        else { float s = 0.36787944f; x = 1f - (float) Math.exp(1f - x); x = s + x * (1f - s); }
        return Math.min(1f, x / 0.99999976f);
    }
    public void finish() { curr = fin; finished = true; currVelocity = 0; }
    public void extend(int extra) { duration = (int) (SystemClock.uptimeMillis() - startTime) + extra; finished = false; }
    public int passed() { return (int) (SystemClock.uptimeMillis() - startTime); }
}
