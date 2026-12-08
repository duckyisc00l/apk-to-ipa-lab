package android.graphics.drawable;

import java.util.ArrayList;

/**
 * An animated vector: drawn as its first frame (the build turns the vector into an image). start() runs the
 * callbacks as an instant animation, so code waiting for the end (loading spinners, morphing play buttons) carries on.
 */
public class AnimatedVectorDrawable extends VectorDrawable implements Animatable2 {
    private final ArrayList<Animatable2.AnimationCallback> mCallbacks = new ArrayList<Animatable2.AnimationCallback>();
    private boolean mRunning;
    public AnimatedVectorDrawable() { super(); }
    public AnimatedVectorDrawable(Drawable image) { super(image); }
    public void start() {
        if (mRunning) return;
        mRunning = true;
        for (Animatable2.AnimationCallback cb : new ArrayList<Animatable2.AnimationCallback>(mCallbacks)) cb.onAnimationStart(this);
        lab.droid.Droid.be.post(new Runnable() { public void run() { finish(); } }, 0);
    }
    private void finish() {
        if (!mRunning) return;
        mRunning = false;
        for (Animatable2.AnimationCallback cb : new ArrayList<Animatable2.AnimationCallback>(mCallbacks)) cb.onAnimationEnd(AnimatedVectorDrawable.this);
    }
    public void stop() { finish(); }
    public boolean isRunning() { return mRunning; }
    public void reset() { mRunning = false; }
    public void registerAnimationCallback(Animatable2.AnimationCallback cb) { if (cb != null && !mCallbacks.contains(cb)) mCallbacks.add(cb); }
    public boolean unregisterAnimationCallback(Animatable2.AnimationCallback cb) { return mCallbacks.remove(cb); }
    public void clearAnimationCallbacks() { mCallbacks.clear(); }
    public boolean canReverse() { return false; }
    public void reverse() {}
}
