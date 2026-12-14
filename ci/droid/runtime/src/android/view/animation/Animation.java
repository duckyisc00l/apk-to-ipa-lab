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
    public boolean getTransformation(long now, Transformation out, float scale) { return getTransformation(now, out); }
    @Override protected Animation clone() throws CloneNotSupportedException { return (Animation) super.clone(); }

    // An app's own Animation subclass (it overrides applyTransformation, as SwipeRefreshLayout's do) is run here:
    // each frame its Transformation's alpha and matrix become the view's alpha, scale, rotation and translation.
    private Transformation lab$t;
    private float[] lab$m, lab$orig;
    /** set the view for fraction f (0..1, already eased) */
    void lab$set(View v, float f) {
        if (lab$t == null) { lab$t = new Transformation(); lab$m = new float[9]; }
        lab$t.clear();
        applyTransformation(f, lab$t);
        float[] o = lab$orig;
        v.setAlpha((o == null ? 1 : o[0]) * lab$t.getAlpha());
        lab$t.getMatrix().getValues(lab$m);
        float[] m = lab$m;
        if (m[0] == 1 && m[1] == 0 && m[3] == 0 && m[4] == 1 && m[2] == 0 && m[5] == 0 && o == null) return;
        float sx = (float) Math.sqrt(m[0] * m[0] + m[3] * m[3]), sy = (float) Math.sqrt(m[1] * m[1] + m[4] * m[4]);
        float rot = (float) Math.toDegrees(Math.atan2(m[3], m[0]));
        // the matrix works about the view's top-left corner, the view's own transform about its centre
        float cx = v.getWidth() / 2f, cy = v.getHeight() / 2f;
        float tx = m[2] + m[0] * cx + m[1] * cy - cx, ty = m[5] + m[3] * cx + m[4] * cy - cy;
        v.setScaleX((o == null ? 1 : o[1]) * sx); v.setScaleY((o == null ? 1 : o[2]) * sy);
        v.setRotation((o == null ? 0 : o[5]) + rot);
        v.setTranslationX((o == null ? 0 : o[3]) + tx); v.setTranslationY((o == null ? 0 : o[4]) + ty);
    }
    /** remember the view's starting values; called when the animation starts */
    void lab$begin(View v) {
        lab$orig = new float[] { v.getAlpha(), v.getScaleX(), v.getScaleY(), v.getTranslationX(), v.getTranslationY(), v.getRotation() };
        View p = v.getParent() instanceof View ? (View) v.getParent() : v;
        initialize(v.getWidth(), v.getHeight(), p.getWidth(), p.getHeight());
    }
    void lab$restore(View v) {
        float[] o = lab$orig; if (o == null) return;
        v.setAlpha(o[0]); v.setScaleX(o[1]); v.setScaleY(o[2]); v.setTranslationX(o[3]); v.setTranslationY(o[4]); v.setRotation(o[5]);
    }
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
            public void onAnimationEnd(Animator a) { if (mEnded) return; mEnded = true; if (!mFillAfter) lab$restore(v); if (mListener != null) Droid.guard("onAnimationEnd", new Runnable() { public void run() { mListener.onAnimationEnd(Animation.this); } }); if (!mCancelling) v.lab$animationEnded(Animation.this); }
        });
        mAnim.start();
    }
    private boolean mCancelling;
    /** View.clearAnimation: stop here; the listener still hears the end (Android's detach), the view's onAnimationEnd doesn't */
    public void lab$cancel(View v) {
        if (mAnim == null || mEnded) return;
        mCancelling = true;
        try { mAnim.cancel(); } finally { mCancelling = false; }
    }
    public static class Description { public int type; public float value; }
}
