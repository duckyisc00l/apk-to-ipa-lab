package android.view;

import android.content.Context;
import lab.droid.Droid;

/**
 * How the phone is held, in degrees (0 upright, 90 turned right, 180 upside down, 270 turned left). Translated apps run
 * upright, so enabling reports 0 once on the main thread; camera apps use this to turn their photos and buttons.
 */
public abstract class OrientationEventListener {
    public static final int ORIENTATION_UNKNOWN = -1;
    private boolean mEnabled;
    private int mLast = ORIENTATION_UNKNOWN;

    public OrientationEventListener(Context context) {}
    public OrientationEventListener(Context context, int rate) {}

    public void enable() {
        if (mEnabled) return;
        mEnabled = true;
        Droid.be.post(new Runnable() { public void run() {
            if (!mEnabled || mLast == 0) return;
            mLast = 0;
            Droid.guard("onOrientationChanged", new Runnable() { public void run() { onOrientationChanged(0); } });
        }}, 0);
    }
    public void disable() { mEnabled = false; }
    public boolean canDetectOrientation() { return true; }

    public abstract void onOrientationChanged(int orientation);
}
