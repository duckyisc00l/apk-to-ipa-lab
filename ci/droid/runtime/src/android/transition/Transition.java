package android.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/**
 * Android's scene transitions. Here a transition keeps all its settings and targets, and runs at once: changes show
 * in their end state with no animation, and listeners are told it started and ended on the next frame, so code that
 * waits for the end (fragments removing their views, Material's container transform) carries on as on Android.
 */
public abstract class Transition implements Cloneable {
    public static final int MATCH_INSTANCE = 1, MATCH_NAME = 2, MATCH_ID = 3, MATCH_ITEM_ID = 4;

    public interface TransitionListener {
        void onTransitionStart(Transition t);
        void onTransitionEnd(Transition t);
        void onTransitionCancel(Transition t);
        void onTransitionPause(Transition t);
        void onTransitionResume(Transition t);
    }
    public abstract static class EpicenterCallback { public abstract Rect onGetEpicenter(Transition t); }

    long mDuration = -1, mStartDelay = -1;
    TimeInterpolator mInterpolator;
    ArrayList<View> mTargets = new ArrayList<View>();
    ArrayList<Integer> mTargetIds = new ArrayList<Integer>();
    ArrayList<String> mTargetNames;
    ArrayList<Class<?>> mTargetTypes;
    ArrayList<TransitionListener> mListeners;
    PathMotion mPathMotion = PathMotion.STRAIGHT;
    EpicenterCallback mEpicenter;
    TransitionPropagation mPropagation;

    public Transition() {}
    public Transition(android.content.Context c, android.util.AttributeSet a) {}

    public Transition setDuration(long d) { mDuration = d; return this; }
    public long getDuration() { return mDuration; }
    public Transition setStartDelay(long d) { mStartDelay = d; return this; }
    public long getStartDelay() { return mStartDelay; }
    public Transition setInterpolator(TimeInterpolator i) { mInterpolator = i; return this; }
    public TimeInterpolator getInterpolator() { return mInterpolator; }
    public String[] getTransitionProperties() { return null; }
    public abstract void captureStartValues(TransitionValues v);
    public abstract void captureEndValues(TransitionValues v);
    public Animator createAnimator(ViewGroup sceneRoot, TransitionValues start, TransitionValues end) { return null; }
    public boolean isTransitionRequired(TransitionValues start, TransitionValues end) { return start != null && end != null; }
    public void setMatchOrder(int... m) {}

    public Transition addTarget(View v) { if (v != null) mTargets.add(v); return this; }
    public Transition addTarget(int id) { if (id != 0) mTargetIds.add(id); return this; }
    public Transition addTarget(String name) { if (name != null) { if (mTargetNames == null) mTargetNames = new ArrayList<String>(); mTargetNames.add(name); } return this; }
    public Transition addTarget(Class<?> c) { if (c != null) { if (mTargetTypes == null) mTargetTypes = new ArrayList<Class<?>>(); mTargetTypes.add(c); } return this; }
    public Transition removeTarget(View v) { mTargets.remove(v); return this; }
    public Transition removeTarget(int id) { mTargetIds.remove(Integer.valueOf(id)); return this; }
    public Transition removeTarget(String name) { if (mTargetNames != null) mTargetNames.remove(name); return this; }
    public Transition removeTarget(Class<?> c) { if (mTargetTypes != null) mTargetTypes.remove(c); return this; }
    public List<View> getTargets() { return mTargets; }
    public List<Integer> getTargetIds() { return mTargetIds; }
    public List<String> getTargetNames() { return mTargetNames; }
    public List<Class> getTargetTypes() { return mTargetTypes == null ? null : new ArrayList<Class>(mTargetTypes); }
    public Transition excludeTarget(View v, boolean e) { return this; }
    public Transition excludeTarget(int id, boolean e) { return this; }
    public Transition excludeTarget(String name, boolean e) { return this; }
    public Transition excludeTarget(Class<?> c, boolean e) { return this; }
    public Transition excludeChildren(View v, boolean e) { return this; }
    public Transition excludeChildren(int id, boolean e) { return this; }
    public Transition excludeChildren(Class<?> c, boolean e) { return this; }

    public Transition addListener(TransitionListener l) { if (mListeners == null) mListeners = new ArrayList<TransitionListener>(); mListeners.add(l); return this; }
    public Transition removeListener(TransitionListener l) { if (mListeners != null) mListeners.remove(l); return this; }
    public void setPathMotion(PathMotion m) { mPathMotion = m == null ? PathMotion.STRAIGHT : m; }
    public PathMotion getPathMotion() { return mPathMotion; }
    public void setEpicenterCallback(EpicenterCallback c) { mEpicenter = c; }
    public EpicenterCallback getEpicenterCallback() { return mEpicenter; }
    public Rect getEpicenter() { return mEpicenter == null ? null : mEpicenter.onGetEpicenter(this); }
    public void setPropagation(TransitionPropagation p) { mPropagation = p; }
    public TransitionPropagation getPropagation() { return mPropagation; }
    public TransitionValues getTransitionValues(View v, boolean start) { return null; }
    public boolean canRemoveViews() { return false; }
    public String getName() { return getClass().getName(); }

    @Override public Transition clone() {
        try {
            Transition t = (Transition) super.clone();
            t.mTargets = new ArrayList<View>(mTargets); t.mTargetIds = new ArrayList<Integer>(mTargetIds);
            if (mTargetNames != null) t.mTargetNames = new ArrayList<String>(mTargetNames);
            if (mTargetTypes != null) t.mTargetTypes = new ArrayList<Class<?>>(mTargetTypes);
            if (mListeners != null) t.mListeners = new ArrayList<TransitionListener>(mListeners);
            return t;
        } catch (CloneNotSupportedException e) { throw new AssertionError(e); }
    }
    @Override public String toString() { return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + (mDuration >= 0 ? " dur(" + mDuration + ")" : ""); }

    /** run at once: tell the listeners (this one's and its children's) that it started, then that it ended */
    void lab$run() {
        lab$tell(true);
        android.os.Handler h = new android.os.Handler(android.os.Looper.getMainLooper());
        h.post(new Runnable() { public void run() { lab$tell(false); } });
    }
    void lab$tell(boolean start) {
        if (mListeners == null) return;
        for (TransitionListener l : new ArrayList<TransitionListener>(mListeners)) {
            try { if (start) l.onTransitionStart(this); else l.onTransitionEnd(this); }
            catch (RuntimeException e) { lab.droid.Droid.report("transition listener", e); }
        }
    }
}
