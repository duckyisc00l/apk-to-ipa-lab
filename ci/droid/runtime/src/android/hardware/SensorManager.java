package android.hardware;

import android.os.Handler;
import java.util.*;

/** No sensors on this runtime yet: lists are empty, getDefaultSensor is null, listeners are accepted but never called. The maths helpers work. */
public class SensorManager {
    public static final int SENSOR_DELAY_FASTEST = 0, SENSOR_DELAY_GAME = 1, SENSOR_DELAY_UI = 2, SENSOR_DELAY_NORMAL = 3;
    public static final int SENSOR_STATUS_NO_CONTACT = -1, SENSOR_STATUS_UNRELIABLE = 0, SENSOR_STATUS_ACCURACY_LOW = 1, SENSOR_STATUS_ACCURACY_MEDIUM = 2, SENSOR_STATUS_ACCURACY_HIGH = 3;
    public static final int AXIS_X = 1, AXIS_Y = 2, AXIS_Z = 3, AXIS_MINUS_X = 0x81, AXIS_MINUS_Y = 0x82, AXIS_MINUS_Z = 0x83;
    public static final float GRAVITY_EARTH = 9.80665f, STANDARD_GRAVITY = 9.80665f, PRESSURE_STANDARD_ATMOSPHERE = 1013.25f, MAGNETIC_FIELD_EARTH_MAX = 60.0f, MAGNETIC_FIELD_EARTH_MIN = 30.0f;
    public List<Sensor> getSensorList(int type) { return new ArrayList<Sensor>(); }
    public List<Sensor> getDynamicSensorList(int type) { return new ArrayList<Sensor>(); }
    public Sensor getDefaultSensor(int type) { return null; }
    public Sensor getDefaultSensor(int type, boolean wakeUp) { return null; }
    public boolean registerListener(SensorEventListener l, Sensor s, int delayUs) { return false; }
    public boolean registerListener(SensorEventListener l, Sensor s, int delayUs, int maxReportLatencyUs) { return false; }
    public boolean registerListener(SensorEventListener l, Sensor s, int delayUs, Handler h) { return false; }
    public boolean registerListener(SensorEventListener l, Sensor s, int delayUs, int maxReportLatencyUs, Handler h) { return false; }
    public void unregisterListener(SensorEventListener l) {}
    public void unregisterListener(SensorEventListener l, Sensor s) {}
    public boolean flush(SensorEventListener l) { return false; }
    public boolean isDynamicSensorDiscoverySupported() { return false; }
    public static float getAltitude(float p0, float p) { return 44330.0f * (1.0f - (float) Math.pow(p / p0, 1.0f / 5.255f)); }
    public static float[] getOrientation(float[] R, float[] values) {
        if (R.length == 9) { values[0] = (float) Math.atan2(R[1], R[4]); values[1] = (float) Math.asin(-R[7]); values[2] = (float) Math.atan2(-R[6], R[8]); }
        else { values[0] = (float) Math.atan2(R[1], R[5]); values[1] = (float) Math.asin(-R[9]); values[2] = (float) Math.atan2(-R[8], R[10]); }
        return values;
    }
    public static void getRotationMatrixFromVector(float[] R, float[] rv) {
        float q1 = rv[0], q2 = rv[1], q3 = rv[2], q0;
        if (rv.length >= 4) q0 = rv[3]; else { q0 = 1 - q1 * q1 - q2 * q2 - q3 * q3; q0 = q0 > 0 ? (float) Math.sqrt(q0) : 0; }
        float sq1 = 2 * q1 * q1, sq2 = 2 * q2 * q2, sq3 = 2 * q3 * q3, q1q2 = 2 * q1 * q2, q3q0 = 2 * q3 * q0, q1q3 = 2 * q1 * q3, q2q0 = 2 * q2 * q0, q2q3 = 2 * q2 * q3, q1q0 = 2 * q1 * q0;
        if (R.length == 9) { R[0] = 1 - sq2 - sq3; R[1] = q1q2 - q3q0; R[2] = q1q3 + q2q0; R[3] = q1q2 + q3q0; R[4] = 1 - sq1 - sq3; R[5] = q2q3 - q1q0; R[6] = q1q3 - q2q0; R[7] = q2q3 + q1q0; R[8] = 1 - sq1 - sq2; }
        else if (R.length == 16) { R[0] = 1 - sq2 - sq3; R[1] = q1q2 - q3q0; R[2] = q1q3 + q2q0; R[3] = 0; R[4] = q1q2 + q3q0; R[5] = 1 - sq1 - sq3; R[6] = q2q3 - q1q0; R[7] = 0; R[8] = q1q3 - q2q0; R[9] = q2q3 + q1q0; R[10] = 1 - sq1 - sq2; R[11] = 0; R[12] = R[13] = R[14] = 0; R[15] = 1; }
    }
    public static boolean getRotationMatrix(float[] R, float[] I, float[] gravity, float[] geomagnetic) { return false; }
    public static boolean remapCoordinateSystem(float[] inR, int X, int Y, float[] outR) { System.arraycopy(inR, 0, outR, 0, Math.min(inR.length, outR.length)); return true; }
}
