package android.view.animation;

import android.animation.*;
import android.view.View;
import lab.droid.Droid;

/**
 * The old view animations. Each frame sets the view's alpha / translation / scale / rotation (like the newer property
 * animations); without fillAfter the view goes back to how it was at the end.
 */
public abstract class Animation implements Cloneable {
    public static final int INFINITE = -1, RESTART = 1, REVERSE = 2, START_ON_FIRST_FRAME = -1, ABSOLUTE = 0, RELATIVE_TO_SELF = 1, RELATIVE_TO_PARENT = 2, ZORDER_NORMAL = 0, ZORDER_TOP = 1, ZORDER_BOTTOM = -1;
    public interface AnimationListener { void onAnimationStart(Animation a); void onAnimationEnd(Animation a); void onAnimationRepeat(Animation a); }
    long mDuration, mStartOffset;
    int mRepeatCount, mRepeatMode = RESTART;
    boolean mFillAfter, mFillBefore = true, mEnded = true, mStarted;
    Interpolator mInterp = new AccelerateDecelerateInterpolator();
    AnimationListener mListener;
    ValueAnimator mAnim;
    public Animation() {}
    public Animation(android.content.Context c, android.util.AttributeSet a) {}
    public void setDuration(long d) { mDuration = d; }
    public long getDuration() { return mDuration; }
    public void setStartOffset(long o) { mStartOffset = o; }
    public long getStartOffset() { return mStartOffset; }
    public void setInterpolator(Interpolator i) { mInterp = i; }
    public void setInterpolator(android.content.Context c, int resId) {}
    public Interpolator getInterpolator() { return mInterp; }
    public void setRepeatCount(int c) { mRepeatCount = c; }
    public int getRepeatCount() { return mRepeatCount; }
    public void setRepeatMode(int m) { mRepeatMode = m; }
    public int getRepeatMode() { return mRepeatMode; }
    public void setFillAfter(boolean f) { mFillAfter = f; }
    public boolean getFillAfter() { return mFillAfter; }
    public void setFillBefore(boolean f) { mFillBefore = f; }
    public void setFillEnabled(boolean f) {}
    public void setZAdjustment(int z) {}
    public void setDetachWallpaper(boolean d) {}
    public void setStartTime(long t) {}
    public void setAnimationListener(AnimationListener l) { mListener = l; }
    public void start() {}
    public void startNow() {}
    public void cancel() { if (mAnim != null) mAnim.cancel(); }
    public void reset() { mEnded = true; mStarted = false; }
    public boolean hasStarted() { return mStarted; }
    public boolean hasEnded() { return mEnded; }
    public void initialize(int w, int h, int pw, int ph) {}
    public boolean isInitialized() { return true; }
    public long computeDurationHint() { return mStartOffset + mDuration * (mRepeatCount + 1); }
    public boolean willChangeBounds() { return true; }
    public boolean willChangeTransformationMatrix() { return true; }
    protected float resolveSize(int type, float value, int size, int parentSize) { return type == ABSOLUTE ? value : type == RELATIVE_TO_SELF ? size * value : parentSize * value; }
    protected void applyTransformation(float t, Transformation tr) {}
    public boolean getTransformation(long now, Transformation out) { return false; }
    @Override protected Animation clone() throws CloneNotSupportedException { return (Animation) super.clone(); }

    /** set the view for fraction f (0..1, already eased) */
    abstract void lab$set(View v, float f);
    /** remember the view's starting values; called when the animation starts */
    void lab$begin(View v) {}
    void lab$restore(View v) {}
    public void lab$run(final View v) {
        mStarted = true; mEnded = false;
        lab$begin(v);
        if (mFillBefore) lab$set(v, mInterp.getInterpolation(0));
        mAnim = ValueAnimator.ofFloat(0, 1);
        mAnim.setDuration(mDuration); mAnim.setStartDelay(mStartOffset);
        mAnim.setRepeatCount(mRepeatCount == INFINITE ? ValueAnimator.INFINITE : mRepeatCount);
        mAnim.setRepeatMode(mRepeatMode == REVERSE ? ValueAnimator.REVERSE : ValueAnimator.RESTART);
        mAnim.setInterpolator(mInterp);
        mAnim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { public void onAnimationUpdate(ValueAnimator a) { lab$set(v, (Float) a.getAnimatedValue()); } });
        mAnim.addListener(new AnimatorListenerAdapter() {
            public void onAnimationStart(Animator a) { if (mListener != null) mListener.onAnimationStart(Animation.this); }
            public void onAnimationRepeat(Animator a) { if (mListener != null) mListener.onAnimationRepeat(Animation.this); }
            public void onAnimationEnd(Animator a) { mEnded = true; if (!mFillAfter) lab$restore(v); if (mListener != null) Droid.guard("onAnimationEnd", new Runnable() { public void run() { mListener.onAnimationEnd(Animation.this); } }); }
        });
        mAnim.start();
    }
    public static class Description { public int type; public float value; }
}
