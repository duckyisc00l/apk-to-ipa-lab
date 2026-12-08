package android.animation;

import java.util.*;

public abstract class Animator implements Cloneable {
    public static final long DURATION_INFINITE = -1;
    public interface AnimatorListener {
        default void onAnimationStart(Animator a, boolean reverse) { onAnimationStart(a); }
        void onAnimationStart(Animator a);
        default void onAnimationEnd(Animator a, boolean reverse) { onAnimationEnd(a); }
        void onAnimationEnd(Animator a);
        void onAnimationCancel(Animator a);
        void onAnimationRepeat(Animator a);
    }
    public interface AnimatorPauseListener { void onAnimationPause(Animator a); void onAnimationResume(Animator a); }
    ArrayList<AnimatorListener> mListeners;
    ArrayList<AnimatorPauseListener> mPauseListeners;
    public void start() {}
    public void cancel() {}
    public void end() {}
    public void pause() {}
    public void resume() {}
    public boolean isPaused() { return false; }
    public abstract long getStartDelay();
    public abstract void setStartDelay(long d);
    public abstract Animator setDuration(long d);
    public abstract long getDuration();
    public long getTotalDuration() { return getStartDelay() + getDuration(); }
    public abstract void setInterpolator(TimeInterpolator i);
    public TimeInterpolator getInterpolator() { return null; }
    public abstract boolean isRunning();
    public boolean isStarted() { return isRunning(); }
    public void addListener(AnimatorListener l) { if (mListeners == null) mListeners = new ArrayList<AnimatorListener>(); mListeners.add(l); }
    public void removeListener(AnimatorListener l) { if (mListeners != null) mListeners.remove(l); }
    public ArrayList<AnimatorListener> getListeners() { return mListeners; }
    public void addPauseListener(AnimatorPauseListener l) { if (mPauseListeners == null) mPauseListeners = new ArrayList<AnimatorPauseListener>(); mPauseListeners.add(l); }
    public void removePauseListener(AnimatorPauseListener l) { if (mPauseListeners != null) mPauseListeners.remove(l); }
    public void removeAllListeners() { if (mListeners != null) mListeners.clear(); if (mPauseListeners != null) mPauseListeners.clear(); }
    public void setTarget(Object target) {}
    public void setupStartValues() {}
    public void setupEndValues() {}
    public Animator clone() { try { Animator a = (Animator) super.clone(); if (mListeners != null) a.mListeners = new ArrayList<AnimatorListener>(mListeners); return a; } catch (CloneNotSupportedException e) { throw new AssertionError(); } }
    List<AnimatorListener> lab$listeners() { return mListeners == null ? Collections.<AnimatorListener>emptyList() : new ArrayList<AnimatorListener>(mListeners); }
}
