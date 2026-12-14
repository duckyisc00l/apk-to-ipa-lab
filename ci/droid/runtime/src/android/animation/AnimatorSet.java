package android.animation;

import java.util.*;
import lab.droid.Droid;

/** Plays animators together or one after another (sequences are timed by each part's duration). */
public final class AnimatorSet extends Animator {
    private final List<Animator> mChildren = new ArrayList<Animator>();
    private final Map<Animator, Long> mOffsets = new HashMap<Animator, Long>();
    private long mDuration = -1, mStartDelay;
    private TimeInterpolator mInterp;
    private boolean mRunning;
    public AnimatorSet() {}
    public void playTogether(Animator... items) { for (Animator a : items) { mChildren.add(a); mOffsets.put(a, 0L); } }
    public void playTogether(Collection<Animator> items) { playTogether(items.toArray(new Animator[0])); }
    public void playSequentially(Animator... items) { long t = 0; for (Animator a : items) { mChildren.add(a); mOffsets.put(a, t); t += Math.max(0, a.getTotalDuration()); } }
    public void playSequentially(List<Animator> items) { playSequentially(items.toArray(new Animator[0])); }
    public Builder play(Animator a) { if (!mChildren.contains(a)) { mChildren.add(a); mOffsets.put(a, 0L); } return new Builder(a); }
    public ArrayList<Animator> getChildAnimations() { return new ArrayList<Animator>(mChildren); }
    public AnimatorSet setDuration(long d) { mDuration = d; return this; }
    public long getDuration() { return mDuration; }
    public long getStartDelay() { return mStartDelay; }
    public void setStartDelay(long d) { mStartDelay = d; }
    public void setInterpolator(TimeInterpolator i) { mInterp = i; }
    public boolean isRunning() { return mRunning; }
    public long getTotalDuration() { long m = 0; for (Animator a : mChildren) m = Math.max(m, mOffsets.get(a) + Math.max(0, mDuration >= 0 ? mDuration : a.getTotalDuration())); return mStartDelay + m; }
    @Override public void setTarget(Object t) { for (Animator a : mChildren) a.setTarget(t); }
    @Override public void start() { lab$run(false); }
    /** Android's reverse: the whole set plays backwards, each part mirrored in time */
    public void reverse() { lab$run(true); }
    public boolean canReverse() { for (Animator a : mChildren) if (!(a instanceof ValueAnimator) && !(a instanceof AnimatorSet)) return false; return true; }
    private int mGen; private long mStartedAt = -1, mPlayed;
    private long lab$dur(Animator a) { return Math.max(0, mDuration >= 0 ? mDuration : a.getTotalDuration()); }
    private void lab$run(final boolean rev) {
        if (mRunning) cancel();
        final int gen = ++mGen;
        mRunning = true; mStartedAt = android.os.SystemClock.uptimeMillis();
        for (AnimatorListener l : lab$listeners()) l.onAnimationStart(this);
        final long body = getTotalDuration() - mStartDelay;
        for (final Animator a : mChildren) {
            if (mDuration >= 0) a.setDuration(mDuration);
            if (mInterp != null) a.setInterpolator(mInterp);
            long o = mOffsets.get(a); if (rev) o = Math.max(0, body - o - lab$dur(a));
            final long off = mStartDelay + o;
            Runnable go = new Runnable() { public void run() { if (!mRunning || mGen != gen) return; if (rev && a instanceof ValueAnimator) ((ValueAnimator) a).reverse(); else if (rev && a instanceof AnimatorSet) ((AnimatorSet) a).reverse(); else a.start(); } };
            if (off == 0) go.run(); else Droid.be.post(go, off);
        }
        Droid.be.post(new Runnable() { public void run() { if (mRunning && mGen == gen) { mRunning = false; mPlayed = getTotalDuration(); for (AnimatorListener l : lab$listeners()) l.onAnimationEnd(AnimatorSet.this); } } }, getTotalDuration() + 20);
    }
    /** Android: moves every part to where it is at time t (not counting the start delay) */
    public void setCurrentPlayTime(long t) {
        mPlayed = Math.max(0, t);
        for (Animator a : mChildren) {
            long ct = Math.max(0, Math.min(lab$dur(a), t - mOffsets.get(a)));
            if (a instanceof ValueAnimator) ((ValueAnimator) a).setCurrentPlayTime(ct);
            else if (a instanceof AnimatorSet) ((AnimatorSet) a).setCurrentPlayTime(ct);
        }
    }
    public long getCurrentPlayTime() { return mRunning ? Math.max(0, android.os.SystemClock.uptimeMillis() - mStartedAt - mStartDelay) : mPlayed; }
    @Override public void cancel() { if (!mRunning) return; mRunning = false; mGen++; for (Animator a : mChildren) a.cancel(); for (AnimatorListener l : lab$listeners()) l.onAnimationCancel(this); for (AnimatorListener l : lab$listeners()) l.onAnimationEnd(this); }
    @Override public void end() { for (Animator a : mChildren) a.end(); if (mRunning) { mRunning = false; for (AnimatorListener l : lab$listeners()) l.onAnimationEnd(this); } }
    public class Builder {
        private final Animator mAnchor;
        Builder(Animator a) { mAnchor = a; }
        public Builder with(Animator a) { add(a, mOffsets.get(mAnchor)); return this; }
        public Builder before(Animator a) { add(a, mOffsets.get(mAnchor) + Math.max(0, mAnchor.getTotalDuration())); return this; }
        public Builder after(Animator a) { add(a, 0); mOffsets.put(mAnchor, Math.max(mOffsets.get(mAnchor), Math.max(0, a.getTotalDuration()))); return this; }
        public Builder after(long delay) { mOffsets.put(mAnchor, mOffsets.get(mAnchor) + delay); return this; }
        private void add(Animator a, long off) { if (!mChildren.contains(a)) mChildren.add(a); mOffsets.put(a, off); }
    }
    @Override public AnimatorSet clone() { return (AnimatorSet) super.clone(); }
}
