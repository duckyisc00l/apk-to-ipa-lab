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
    @Override public void start() {
        mRunning = true;
        for (AnimatorListener l : lab$listeners()) l.onAnimationStart(this);
        for (final Animator a : mChildren) {
            if (mDuration >= 0) a.setDuration(mDuration);
            if (mInterp != null) a.setInterpolator(mInterp);
            final long off = mStartDelay + mOffsets.get(a);
            if (off == 0) a.start(); else Droid.be.post(new Runnable() { public void run() { if (mRunning) a.start(); } }, off);
        }
        Droid.be.post(new Runnable() { public void run() { if (mRunning) { mRunning = false; for (AnimatorListener l : lab$listeners()) l.onAnimationEnd(AnimatorSet.this); } } }, getTotalDuration() + 20);
    }
    @Override public void cancel() { if (!mRunning) return; mRunning = false; for (Animator a : mChildren) a.cancel(); for (AnimatorListener l : lab$listeners()) l.onAnimationCancel(this); for (AnimatorListener l : lab$listeners()) l.onAnimationEnd(this); }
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
