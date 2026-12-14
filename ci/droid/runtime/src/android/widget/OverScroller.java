package android.widget;

import android.content.Context;
import android.view.animation.Interpolator;
import lab.droid.ScrollMotion;

public class OverScroller {
    private final ScrollMotion mX = new ScrollMotion(), mY = new ScrollMotion();
    public OverScroller(Context c) { this(c, null); }
    public OverScroller(Context c, Interpolator i) { mX.setInterpolator(i); mY.setInterpolator(i); }
    @Deprecated public OverScroller(Context c, Interpolator i, float bx, float by) { this(c, i); }
    @Deprecated public OverScroller(Context c, Interpolator i, float bx, float by, boolean flywheel) { this(c, i); }
    public final void setFriction(float f) { mX.setFriction(f); mY.setFriction(f); }
    public final boolean isFinished() { return mX.finished && mY.finished; }
    public final void forceFinished(boolean f) { mX.finished = mY.finished = f; }
    public final int getCurrX() { return mX.curr; }
    public final int getCurrY() { return mY.curr; }
    public float getCurrVelocity() { return (float) Math.hypot(mX.currVelocity, mY.currVelocity); }
    public final int getStartX() { return mX.start; }
    public final int getStartY() { return mY.start; }
    public final int getFinalX() { return mX.fin; }
    public final int getFinalY() { return mY.fin; }
    @Deprecated public final int getDuration() { return Math.max(mX.duration, mY.duration); }
    @Deprecated public void extendDuration(int extend) { mX.extend(extend); mY.extend(extend); }
    @Deprecated public void setFinalX(int x) { mX.fin = x; }
    @Deprecated public void setFinalY(int y) { mY.fin = y; }
    public boolean computeScrollOffset() { if (isFinished()) return false; mX.update(); mY.update(); return true; }
    public void startScroll(int sx, int sy, int dx, int dy) { startScroll(sx, sy, dx, dy, 250); }
    public void startScroll(int sx, int sy, int dx, int dy, int duration) { mX.startScroll(sx, dx, duration); mY.startScroll(sy, dy, duration); }
    public boolean springBack(int sx, int sy, int minX, int maxX, int minY, int maxY) { boolean a = mX.springBack(sx, minX, maxX), b = mY.springBack(sy, minY, maxY); return a || b; }
    public void fling(int sx, int sy, int vx, int vy, int minX, int maxX, int minY, int maxY) { fling(sx, sy, vx, vy, minX, maxX, minY, maxY, 0, 0); }
    public void fling(int sx, int sy, int vx, int vy, int minX, int maxX, int minY, int maxY, int overX, int overY) { mX.fling(sx, vx, minX, maxX, overX); mY.fling(sy, vy, minY, maxY, overY); }
    public void notifyHorizontalEdgeReached(int sx, int fx, int overX) { mX.springBack(sx, fx, fx); }
    public void notifyVerticalEdgeReached(int sy, int fy, int overY) { mY.springBack(sy, fy, fy); }
    public boolean isOverScrolled() { return false; }
    public void abortAnimation() { mX.finish(); mY.finish(); }
    public int timePassed() { return Math.max(mX.passed(), mY.passed()); }
    public boolean isScrollingInDirection(float xvel, float yvel) { return !isFinished() && Math.signum(xvel) == Math.signum(mX.fin - mX.start) && Math.signum(yvel) == Math.signum(mY.fin - mY.start); }
}
