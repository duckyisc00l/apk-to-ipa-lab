package android.view;

import android.content.Context;

/**
 * Tells an app which way up the phone is held, in degrees. The runtime gives it no tilt readings, so, as on an Android
 * device without an accelerometer, canDetectOrientation() is false and apps take their usual fallback (the screen's
 * own rotation, which the runtime does report).
 */
public abstract class OrientationEventListener {
    public static final int ORIENTATION_UNKNOWN = -1;
    private boolean mEnabled;
    public OrientationEventListener(Context context) {}
    public OrientationEventListener(Context context, int rate) {}
    public void enable() { mEnabled = true; }
    public void disable() { mEnabled = false; }
    public boolean canDetectOrientation() { return false; }
    public abstract void onOrientationChanged(int orientation);
}
