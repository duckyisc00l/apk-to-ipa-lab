package android.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import lab.droid.ScrollMotion;

public class Scroller {
    private final ScrollMotion mX = new ScrollMotion(), mY = new ScrollMotion();
    private int mMinX, mMaxX, mMinY, mMaxY;
    public Scroller(Context c) { this(c, null); }
    public Scroller(Context c, Interpolator i) { mX.setInterpolator(i); mY.setInterpolator(i); }
    public Scroller(Context c, Interpolator i, boolean flywheel) { this(c, i); }
    public final void setFriction(float f) { mX.setFriction(f); mY.setFriction(f); }
    public final boolean isFinished() { return mX.finished && mY.finished; }
    public final void forceFinished(boolean f) { mX.finished = mY.finished = f; }
    public final int getDuration() { return Math.max(mX.duration, mY.duration); }
    public final int getCurrX() { return mX.curr; }
    public final int getCurrY() { return mY.curr; }
    public float getCurrVelocity() { return (float) Math.hypot(mX.currVelocity, mY.currVelocity); }
    public final int getStartX() { return mX.start; }
    public final int getStartY() { return mY.start; }
    public final int getFinalX() { return mX.fin; }
    public final int getFinalY() { return mY.fin; }
    public boolean computeScrollOffset() { if (isFinished()) return false; mX.update(); mY.update(); return true; }
    public void startScroll(int sx, int sy, int dx, int dy) { startScroll(sx, sy, dx, dy, 250); }
    public void startScroll(int sx, int sy, int dx, int dy, int duration) { mX.startScroll(sx, dx, duration); mY.startScroll(sy, dy, duration); }
    public void fling(int sx, int sy, int vx, int vy, int minX, int maxX, int minY, int maxY) { mX.fling(sx, vx, minX, maxX, 0); mY.fling(sy, vy, minY, maxY, 0); }
    public void abortAnimation() { mX.finish(); mY.finish(); }
    public void extendDuration(int extend) { mX.extend(extend); mY.extend(extend); }
    public int timePassed() { return Math.max(mX.passed(), mY.passed()); }
    public void setFinalX(int x) { mX.fin = x; mX.finished = false; }
    public void setFinalY(int y) { mY.fin = y; mY.finished = false; }
    public boolean isScrollingInDirection(float xvel, float yvel) { return !isFinished() && Math.signum(xvel) == Math.signum(mX.fin - mX.start) && Math.signum(yvel) == Math.signum(mY.fin - mY.start); }
}
