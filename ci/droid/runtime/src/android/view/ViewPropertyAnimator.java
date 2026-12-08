package android.view;

import android.animation.*;
import java.util.*;
import lab.droid.Droid;

/** view.animate().alpha(0).translationY(100).setDuration(300).start() */
public class ViewPropertyAnimator {
    private final View mView;
    private final Map<String, float[]> mProps = new LinkedHashMap<String, float[]>();
    private long mDuration = 300, mDelay;
    private TimeInterpolator mInterp;
    private Animator.AnimatorListener mListener;
    private ValueAnimator.AnimatorUpdateListener mUpdate;
    private Runnable mStartAction, mEndAction;
    private ValueAnimator mRunning;
    private boolean mScheduled;
    ViewPropertyAnimator(View v) { mView = v; }
    private ViewPropertyAnimator to(String n, float to) { mProps.put(n, new float[] { Float.NaN, to }); schedule(); return this; }
    private ViewPropertyAnimator by(String n, float by) { mProps.put(n, new float[] { Float.NaN, get(n) + by }); schedule(); return this; }
    private void schedule() { if (mScheduled) return; mScheduled = true; Droid.be.post(new Runnable() { public void run() { if (mScheduled) start(); } }, 0); }
    float get(String n) {
        if (n.equals("alpha")) return mView.getAlpha(); if (n.equals("tx")) return mView.getTranslationX(); if (n.equals("ty")) return mView.getTranslationY();
        if (n.equals("sx")) return mView.getScaleX(); if (n.equals("sy")) return mView.getScaleY(); if (n.equals("rot")) return mView.getRotation(); return 0;
    }
    void set(String n, float v) {
        if (n.equals("alpha")) mView.setAlpha(v); else if (n.equals("tx")) mView.setTranslationX(v); else if (n.equals("ty")) mView.setTranslationY(v);
        else if (n.equals("sx")) mView.setScaleX(v); else if (n.equals("sy")) mView.setScaleY(v); else if (n.equals("rot")) mView.setRotation(v);
    }
    public ViewPropertyAnimator alpha(float v) { return to("alpha", v); }
    public ViewPropertyAnimator alphaBy(float v) { return by("alpha", v); }
    public ViewPropertyAnimator translationX(float v) { return to("tx", v); }
    public ViewPropertyAnimator translationXBy(float v) { return by("tx", v); }
    public ViewPropertyAnimator translationY(float v) { return to("ty", v); }
    public ViewPropertyAnimator translationYBy(float v) { return by("ty", v); }
    public ViewPropertyAnimator translationZ(float v) { return this; }
    public ViewPropertyAnimator translationZBy(float v) { return this; }
    public ViewPropertyAnimator x(float v) { return to("tx", v - mView.getLeft()); }
    public ViewPropertyAnimator xBy(float v) { return by("tx", v); }
    public ViewPropertyAnimator y(float v) { return to("ty", v - mView.getTop()); }
    public ViewPropertyAnimator yBy(float v) { return by("ty", v); }
    public ViewPropertyAnimator z(float v) { return this; }
    public ViewPropertyAnimator zBy(float v) { return this; }
    public ViewPropertyAnimator scaleX(float v) { return to("sx", v); }
    public ViewPropertyAnimator scaleXBy(float v) { return by("sx", v); }
    public ViewPropertyAnimator scaleY(float v) { return to("sy", v); }
    public ViewPropertyAnimator scaleYBy(float v) { return by("sy", v); }
    public ViewPropertyAnimator rotation(float v) { return to("rot", v); }
    public ViewPropertyAnimator rotationBy(float v) { return by("rot", v); }
    public ViewPropertyAnimator rotationX(float v) { return this; }
    public ViewPropertyAnimator rotationY(float v) { return this; }
    public ViewPropertyAnimator setDuration(long d) { mDuration = d; return this; }
    public long getDuration() { return mDuration; }
    public ViewPropertyAnimator setStartDelay(long d) { mDelay = d; return this; }
    public long getStartDelay() { return mDelay; }
    public ViewPropertyAnimator setInterpolator(TimeInterpolator i) { mInterp = i; return this; }
    public TimeInterpolator getInterpolator() { return mInterp; }
    public ViewPropertyAnimator setListener(Animator.AnimatorListener l) { mListener = l; return this; }
    public ViewPropertyAnimator setUpdateListener(ValueAnimator.AnimatorUpdateListener l) { mUpdate = l; return this; }
    public ViewPropertyAnimator withStartAction(Runnable r) { mStartAction = r; return this; }
    public ViewPropertyAnimator withEndAction(Runnable r) { mEndAction = r; return this; }
    public ViewPropertyAnimator withLayer() { return this; }
    public void cancel() { mScheduled = false; if (mRunning != null) mRunning.cancel(); }
    public void start() {
        mScheduled = false;
        final Map<String, float[]> props = new LinkedHashMap<String, float[]>(mProps); mProps.clear();
        ValueAnimator a = ValueAnimator.ofFloat(0, 1);
        a.setDuration(mDuration); a.setStartDelay(mDelay);
        if (mInterp != null) a.setInterpolator(mInterp);
        a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { public void onAnimationUpdate(ValueAnimator va) {
            float f = va.getAnimatedFraction();
            for (Map.Entry<String, float[]> e : props.entrySet()) { float[] v = e.getValue(); if (Float.isNaN(v[0])) v[0] = get(e.getKey()); set(e.getKey(), v[0] + (v[1] - v[0]) * f); }
            if (mUpdate != null) mUpdate.onAnimationUpdate(va);
        }});
        final Animator.AnimatorListener l = mListener; final Runnable sa = mStartAction, ea = mEndAction;
        mStartAction = null; mEndAction = null;
        a.addListener(new AnimatorListenerAdapter() {
            public void onAnimationStart(Animator x) { if (sa != null) sa.run(); if (l != null) l.onAnimationStart(x); }
            public void onAnimationEnd(Animator x) { if (l != null) l.onAnimationEnd(x); if (ea != null) ea.run(); }
            public void onAnimationCancel(Animator x) { if (l != null) l.onAnimationCancel(x); }
        });
        mRunning = a;
        a.start();
    }
}
