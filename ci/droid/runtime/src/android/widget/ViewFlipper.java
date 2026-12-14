package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import lab.droid.Attrs;

/** Flips to the next child every interval while started (and auto-starts if asked). */
public class ViewFlipper extends ViewAnimator {
    private int mFlipInterval = 3000;
    private boolean mAutoStart, mRunning;
    private final Runnable mFlip = new Runnable() { public void run() { if (mRunning) { showNext(); postDelayed(this, mFlipInterval); } } };
    public ViewFlipper(Context c) { super(c); }
    public ViewFlipper(Context c, AttributeSet a) {
        super(c, a);
        if (a instanceof Attrs) { mFlipInterval = ((Attrs) a).integer("flipInterval", 3000); mAutoStart = ((Attrs) a).bool("autoStart", false); }
    }
    @Override protected void onAttachedToWindow() { super.onAttachedToWindow(); if (mAutoStart) startFlipping(); }
    @Override protected void onDetachedFromWindow() { super.onDetachedFromWindow(); stopFlipping(); }
    public void setFlipInterval(int ms) { mFlipInterval = ms; }
    public int getFlipInterval() { return mFlipInterval; }
    public void startFlipping() { if (!mRunning) { mRunning = true; postDelayed(mFlip, mFlipInterval); } }
    public void stopFlipping() { mRunning = false; removeCallbacks(mFlip); }
    public boolean isFlipping() { return mRunning; }
    public void setAutoStart(boolean a) { mAutoStart = a; }
    public boolean isAutoStart() { return mAutoStart; }
    @Override public CharSequence getAccessibilityClassName() { return ViewFlipper.class.getName(); }
}
