package android.animation;

import java.util.*;
import lab.droid.Droid;

/** Ticks at about 60 frames a second on the main thread. */
public class ValueAnimator extends Animator {
    public static final int RESTART = 1, REVERSE = 2, INFINITE = -1;
    public interface AnimatorUpdateListener { void onAnimationUpdate(ValueAnimator animation); }
    private static float sScale = 1;
    private static TimeInterpolator sDefault;
    long mDuration = 300, mStartDelay, mStart, mPlayed;
    int mRepeatCount, mRepeatMode = RESTART, mRepeated;
    TimeInterpolator mInterp;
    PropertyValuesHolder[] mValues;
    boolean mRunning, mStarted, mReversed, mPaused;
    float mFraction, mAnimated;
    ArrayList<AnimatorUpdateListener> mUpdate;
    private final Runnable mTick = new Runnable() { public void run() { mQueued = false; lab$tick(); } };
    private final Runnable mLater = new Runnable() { public void run() { mWaiting = false; lab$frame(); } };
    private boolean mQueued, mWaiting;
    /** the next display frame (one tick per frame, however often this is asked) */
    void lab$frame() { if (!mQueued) { mQueued = true; lab.droid.Frames.post(mTick); } }
    /** a frame after a delay (start delays), without keeping the display awake meanwhile */
    void lab$frameIn(long ms) { if (ms <= 0) { lab$frame(); return; } if (!mWaiting) { mWaiting = true; Droid.be.post(mLater, ms); } }

    public ValueAnimator() {}
    public static ValueAnimator ofInt(int... v) { ValueAnimator a = new ValueAnimator(); a.setIntValues(v); return a; }
    public static ValueAnimator ofArgb(int... v) { ValueAnimator a = ofInt(v); a.setEvaluator(ArgbEvaluator.getInstance()); return a; }
    public static ValueAnimator ofFloat(float... v) { ValueAnimator a = new ValueAnimator(); a.setFloatValues(v); return a; }
    public static ValueAnimator ofPropertyValuesHolder(PropertyValuesHolder... v) { ValueAnimator a = new ValueAnimator(); a.setValues(v); return a; }
    public static ValueAnimator ofObject(TypeEvaluator e, Object... v) { ValueAnimator a = new ValueAnimator(); a.setObjectValues(v); a.setEvaluator(e); return a; }
    public static void setDurationScale(float s) { sScale = s; for (DurationScaleChangeListener l : sScaleListeners) l.onChanged(s); }
    public static float getDurationScale() { return sScale; }
    public interface DurationScaleChangeListener { void onChanged(float scale); }
    private static final java.util.List<DurationScaleChangeListener> sScaleListeners = new java.util.concurrent.CopyOnWriteArrayList<DurationScaleChangeListener>();
    public static boolean registerDurationScaleChangeListener(DurationScaleChangeListener l) { return l != null && sScaleListeners.add(l); }
    public static boolean unregisterDurationScaleChangeListener(DurationScaleChangeListener l) { return sScaleListeners.remove(l); }
    public static boolean areAnimatorsEnabled() { return true; }
    public static long getFrameDelay() { return 16; }
    public static void setFrameDelay(long d) {}
    public void setIntValues(int... v) { if (mValues == null || mValues.length == 0) mValues = new PropertyValuesHolder[] { PropertyValuesHolder.ofInt("", v) }; else mValues[0].setIntValues(v); }
    public void setFloatValues(float... v) { if (mValues == null || mValues.length == 0) mValues = new PropertyValuesHolder[] { PropertyValuesHolder.ofFloat("", v) }; else mValues[0].setFloatValues(v); }
    public void setObjectValues(Object... v) { if (mValues == null || mValues.length == 0) mValues = new PropertyValuesHolder[] { PropertyValuesHolder.ofObject("", null, v) }; else mValues[0].setObjectValues(v); }
    public void setValues(PropertyValuesHolder... v) { mValues = v; }
    public PropertyValuesHolder[] getValues() { return mValues; }
    public void setEvaluator(TypeEvaluator e) { if (mValues != null && mValues.length > 0) mValues[0].setEvaluator(e); }
    public ValueAnimator setDuration(long d) { if (d < 0) throw new IllegalArgumentException("Animators cannot have negative duration: " + d); mDuration = d; return this; }
    public long getDuration() { return mDuration; }
    public long getStartDelay() { return mStartDelay; }
    public void setStartDelay(long d) { mStartDelay = Math.max(0, d); }
    public void setRepeatCount(int c) { mRepeatCount = c; }
    public int getRepeatCount() { return mRepeatCount; }
    public void setRepeatMode(int m) { mRepeatMode = m; }
    public int getRepeatMode() { return mRepeatMode; }
    public void setInterpolator(TimeInterpolator i) { mInterp = i; }
    public TimeInterpolator getInterpolator() { return mInterp; }
    public long getTotalDuration() { return mRepeatCount == INFINITE ? DURATION_INFINITE : mStartDelay + mDuration * (mRepeatCount + 1); }
    public Object getAnimatedValue() { return mValues == null || mValues.length == 0 ? null : mValues[0].valueAt(mAnimated); }
    public Object getAnimatedValue(String name) { if (mValues != null) for (PropertyValuesHolder p : mValues) if (name.equals(p.mName)) return p.valueAt(mAnimated); return null; }
    public float getAnimatedFraction() { return mAnimated; }
    public long getCurrentPlayTime() { return mRunning ? android.os.SystemClock.uptimeMillis() - mStart : mPlayed; }
    public void setCurrentPlayTime(long t) { mPlayed = t; lab$apply(mDuration == 0 ? 1 : Math.min(1, t / (float) mDuration)); }
    public void setCurrentFraction(float f) { lab$apply(f); }
    public void addUpdateListener(AnimatorUpdateListener l) { if (mUpdate == null) mUpdate = new ArrayList<AnimatorUpdateListener>(); mUpdate.add(l); }
    public void removeUpdateListener(AnimatorUpdateListener l) { if (mUpdate != null) mUpdate.remove(l); }
    public void removeAllUpdateListeners() { if (mUpdate != null) mUpdate.clear(); }
    public boolean isRunning() { return mRunning; }
    public boolean isStarted() { return mStarted; }
    public boolean isPaused() { return mPaused; }

    @Override public void start() { lab$start(false); }
    /** Android: not running, plays from the end back to the start; running, turns round where it is */
    public void reverse() {
        if (mRunning && !mPaused && mDuration > 0) {
            long now = android.os.SystemClock.uptimeMillis(); float span = mDuration * sScale;
            float f = Math.max(0, Math.min(1, (now - mStart) / span));
            mReversed = !mReversed; mStart = now - (long) ((1 - f) * span); return;
        }
        lab$start(true);
    }
    void lab$start(boolean reversed) {
        if (mStarted) cancel();
        mReversed = reversed; mStarted = true; mRepeated = 0;
        lab$setupStart();
        for (AnimatorListener l : lab$listeners()) l.onAnimationStart(this, reversed);
        lab$apply(0);
        mStart = android.os.SystemClock.uptimeMillis() + mStartDelay; mRunning = mStartDelay == 0;
        if (mDuration == 0 && mStartDelay == 0) { lab$apply(1); lab$finish(); return; }
        lab$frameIn(mStartDelay);
    }
    void lab$setupStart() {}
    void lab$tick() {
        if (!mStarted || mPaused) return;
        long now = android.os.SystemClock.uptimeMillis();
        if (now < mStart) { lab$frameIn(mStart - now); return; }
        mRunning = true;
        float f = mDuration == 0 ? 1 : (now - mStart) / (mDuration * sScale);
        if (f >= 1) {
            if (mRepeatCount == INFINITE || mRepeated < mRepeatCount) {
                mRepeated++; mStart = now;
                if (mRepeatMode == REVERSE) mReversed = !mReversed;
                for (AnimatorListener l : lab$listeners()) l.onAnimationRepeat(this);
                lab$apply(0); lab$frame(); return;
            }
            lab$apply(1); lab$finish(); return;
        }
        lab$apply(f);
        lab$frame();
    }
    void lab$apply(float raw) {
        mFraction = raw;
        float f = mReversed ? 1 - raw : raw;
        TimeInterpolator in = mInterp != null ? mInterp : defaultInterpolator();
        mAnimated = in.getInterpolation(Math.max(0, Math.min(1, f)));
        animateValue(mAnimated);
        if (mUpdate != null) for (int i = 0; i < mUpdate.size(); i++) {   // every frame: no copies or wrappers
            AnimatorUpdateListener l = mUpdate.get(i);
            try { l.onAnimationUpdate(this); } catch (Throwable t) { Droid.report("onAnimationUpdate", t); }
        }
    }
    static TimeInterpolator defaultInterpolator() {
        if (sDefault == null) sDefault = new TimeInterpolator() { public float getInterpolation(float t) { return (float) (Math.cos((t + 1) * Math.PI) / 2.0f) + 0.5f; } };
        return sDefault;
    }
    void animateValue(float fraction) {}
    void lab$finish() {
        mRunning = false; mStarted = false;
        for (AnimatorListener l : lab$listeners()) l.onAnimationEnd(this, mReversed);
    }
    @Override public void cancel() { if (!mStarted) return; mStarted = false; mRunning = false; for (AnimatorListener l : lab$listeners()) l.onAnimationCancel(this); for (AnimatorListener l : lab$listeners()) l.onAnimationEnd(this, mReversed); }
    @Override public void end() { if (!mStarted) { lab$setupStart(); mStarted = true; } lab$apply(1); lab$finish(); }
    @Override public void pause() { if (mStarted && !mPaused) { mPaused = true; mPlayed = android.os.SystemClock.uptimeMillis() - mStart; if (mPauseListeners != null) for (AnimatorPauseListener l : mPauseListeners) l.onAnimationPause(this); } }
    @Override public void resume() { if (mPaused) { mPaused = false; mStart = android.os.SystemClock.uptimeMillis() - mPlayed; if (mPauseListeners != null) for (AnimatorPauseListener l : mPauseListeners) l.onAnimationResume(this); lab$frame(); } }
    @Override public ValueAnimator clone() { ValueAnimator a = (ValueAnimator) super.clone(); if (mUpdate != null) a.mUpdate = new ArrayList<AnimatorUpdateListener>(mUpdate); if (mValues != null) { a.mValues = new PropertyValuesHolder[mValues.length]; for (int i = 0; i < mValues.length; i++) a.mValues[i] = mValues[i].clone(); } a.mStarted = a.mRunning = false; return a; }
}
