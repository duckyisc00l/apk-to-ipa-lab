package android.view;

import android.content.Context;
import android.hardware.*;

/**
 * Tells an app which way up the phone is held, in degrees (0 upright, 90 with its left side at the top, 270 with its right side at the top), from the
 * accelerometer, with Android's own formula. Readings come on the main thread.
 */
public abstract class OrientationEventListener {
    public static final int ORIENTATION_UNKNOWN = -1;
    private final SensorManager mSm; private final Sensor mSensor; private final int mRate;
    private boolean mEnabled; private int mOrientation = ORIENTATION_UNKNOWN;
    private final SensorEventListener mListener = new SensorEventListener() {
        public void onSensorChanged(SensorEvent e) {
            float X = -e.values[0], Y = -e.values[1], Z = -e.values[2];
            int orientation = ORIENTATION_UNKNOWN;
            if ((X * X + Y * Y) * 4 >= Z * Z) {   // not lying flat
                float angle = (float) Math.atan2(-Y, X) * 57.29577957855f;
                orientation = 90 - Math.round(angle);
                while (orientation >= 360) orientation -= 360;
                while (orientation < 0) orientation += 360;
            }
            if (orientation != mOrientation) { mOrientation = orientation; onOrientationChanged(orientation); }
        }
        public void onAccuracyChanged(Sensor s, int accuracy) {}
    };
    public OrientationEventListener(Context context) { this(context, SensorManager.SENSOR_DELAY_NORMAL); }
    public OrientationEventListener(Context context, int rate) {
        mSm = context == null ? null : (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        mSensor = mSm == null ? null : mSm.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        mRate = rate;
    }
    public void enable() { if (mSensor == null || mEnabled) return; mEnabled = mSm.registerListener(mListener, mSensor, mRate); }
    public void disable() { if (!mEnabled) return; mSm.unregisterListener(mListener); mEnabled = false; }
    public boolean canDetectOrientation() { return mSensor != null; }
    public abstract void onOrientationChanged(int orientation);
}
