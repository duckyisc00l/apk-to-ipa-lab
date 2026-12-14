package android.graphics.drawable;

import java.util.*;
import lab.droid.Droid;

/** Frame animation: frames switch on a timer while running. */
public class AnimationDrawable extends DrawableContainer implements Runnable, Animatable {
    private final List<Integer> mDurations = new ArrayList<Integer>();
    private boolean mOneShot, mRunning;
    private int mFrame;
    public AnimationDrawable() {}
    public void addFrame(Drawable frame, int duration) { lab$add(frame); mDurations.add(duration); }
    public int getNumberOfFrames() { return mDurations.size(); }
    public Drawable getFrame(int i) { return lab$child(i); }
    public int getDuration(int i) { return mDurations.get(i); }
    public boolean isOneShot() { return mOneShot; }
    public void setOneShot(boolean o) { mOneShot = o; }
    public void start() { if (mRunning || mDurations.isEmpty()) return; mRunning = true; mFrame = 0; selectDrawable(0); Droid.be.post(this, mDurations.get(0)); }
    public void stop() { mRunning = false; }
    public boolean isRunning() { return mRunning; }
    public void run() {
        if (!mRunning) return;
        int next = mFrame + 1;
        if (next >= mDurations.size()) { if (mOneShot) { mRunning = false; return; } next = 0; }
        mFrame = next; selectDrawable(next);
        Droid.be.post(this, mDurations.get(next));
    }
    @Override public boolean setVisible(boolean v, boolean restart) { boolean c = super.setVisible(v, restart); if (!v) stop(); else if (restart) { stop(); start(); } return c; }
}
