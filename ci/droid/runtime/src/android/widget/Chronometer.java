package android.widget;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;

/** A TextView that counts up (or down) from a base time, ticking once a second while started and on screen. */
public class Chronometer extends TextView {
    public interface OnChronometerTickListener { void onChronometerTick(Chronometer c); }

    private long mBase;
    private String mFormat;
    private boolean mStarted, mAttached, mRunning, mCountDown;
    private OnChronometerTickListener mTickListener;
    private final Runnable mTick = new Runnable() {
        public void run() { if (mRunning) { lab$update(); dispatchChronometerTick(); postDelayed(this, 1000); } }
    };

    public Chronometer(Context c) { this(c, null); }
    public Chronometer(Context c, AttributeSet a) { this(c, a, 0); }
    public Chronometer(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public Chronometer(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (a != null) {
            String f = a.getAttributeValue("http://schemas.android.com/apk/res/android", "format");
            if (f != null && !f.startsWith("@")) mFormat = f;
            mCountDown = a.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "countDown", false);
        }
        mBase = SystemClock.elapsedRealtime();
        lab$update();
    }

    public void setCountDown(boolean d) { mCountDown = d; lab$update(); }
    public boolean isCountDown() { return mCountDown; }
    public boolean isTheFinalCountDown() { return false; }
    public void setBase(long base) { mBase = base; dispatchChronometerTick(); lab$update(); }
    public long getBase() { return mBase; }
    public void setFormat(String f) { mFormat = f; lab$update(); }
    public String getFormat() { return mFormat; }
    public void setOnChronometerTickListener(OnChronometerTickListener l) { mTickListener = l; }
    public OnChronometerTickListener getOnChronometerTickListener() { return mTickListener; }
    public void start() { mStarted = true; lab$running(); }
    public void stop() { mStarted = false; lab$running(); }
    public void setStarted(boolean s) { mStarted = s; lab$running(); }

    @Override protected void onAttachedToWindow() { super.onAttachedToWindow(); mAttached = true; lab$running(); }
    @Override protected void onDetachedFromWindow() { super.onDetachedFromWindow(); mAttached = false; lab$running(); }
    @Override protected void onWindowVisibilityChanged(int v) { super.onWindowVisibilityChanged(v); }

    private void lab$running() {
        boolean run = mStarted && mAttached;
        if (run == mRunning) return;
        mRunning = run;
        removeCallbacks(mTick);
        if (run) { lab$update(); dispatchChronometerTick(); postDelayed(mTick, 1000); }
    }
    private void lab$update() {
        long now = SystemClock.elapsedRealtime();
        long secs = (mCountDown ? mBase - now : now - mBase) / 1000;
        boolean neg = secs < 0; if (neg) secs = -secs;
        long h = secs / 3600, m = (secs % 3600) / 60, s = secs % 60;
        String t = h > 0 ? String.format(java.util.Locale.getDefault(), "%d:%02d:%02d", h, m, s) : String.format(java.util.Locale.getDefault(), "%02d:%02d", m, s);
        if (neg) t = "−" + t;
        if (mFormat != null) {
            try { t = String.format(java.util.Locale.getDefault(), mFormat.replace("%s", "%1$s"), t); } catch (RuntimeException e) { }
        }
        setText(t);
    }
    void dispatchChronometerTick() { if (mTickListener != null) mTickListener.onChronometerTick(this); }
}
