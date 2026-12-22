package android.hardware;

import android.os.Handler;
import android.os.Looper;
import java.util.*;
import lab.droid.Droid;
import lab.droid.Sensors;

/**
 * Android's sensor service on the iPhone's sensors (lab.droid.Sensors: Core Motion on iPhone). The phone measures
 * acceleration, rotation rate, the magnetic field, gravity and linear acceleration; the rotation vector, the geomagnetic
 * rotation vector and the old orientation sensor are worked out here from gravity and the magnetic field, with Android's
 * own maths (getRotationMatrix and getOrientation below), so a compass points the same way it would on Android.
 * Readings come on the main thread, or on the Handler's thread when one is given.
 */
public class SensorManager {
    public static final int SENSOR_DELAY_FASTEST = 0, SENSOR_DELAY_GAME = 1, SENSOR_DELAY_UI = 2, SENSOR_DELAY_NORMAL = 3;
    public static final int SENSOR_STATUS_NO_CONTACT = -1, SENSOR_STATUS_UNRELIABLE = 0, SENSOR_STATUS_ACCURACY_LOW = 1, SENSOR_STATUS_ACCURACY_MEDIUM = 2, SENSOR_STATUS_ACCURACY_HIGH = 3;
    public static final int AXIS_X = 1, AXIS_Y = 2, AXIS_Z = 3, AXIS_MINUS_X = 0x81, AXIS_MINUS_Y = 0x82, AXIS_MINUS_Z = 0x83;
    public static final float GRAVITY_EARTH = 9.80665f, STANDARD_GRAVITY = 9.80665f, PRESSURE_STANDARD_ATMOSPHERE = 1013.25f, MAGNETIC_FIELD_EARTH_MAX = 60.0f, MAGNETIC_FIELD_EARTH_MIN = 30.0f,
        LIGHT_SUNLIGHT_MAX = 120000.0f, LIGHT_SUNLIGHT = 110000.0f, LIGHT_SHADE = 20000.0f, LIGHT_OVERCAST = 10000.0f, LIGHT_SUNRISE = 400.0f, LIGHT_CLOUDY = 100.0f, LIGHT_FULLMOON = 0.25f, LIGHT_NO_MOON = 0.001f;

    // ---- which sensors there are ----
    private static List<Sensor> sAll;
    private static synchronized List<Sensor> all() {
        if (sAll != null) return sAll;
        List<Sensor> l = new ArrayList<Sensor>();
        Sensors s = Sensors.Holder.sensors;
        if (s != null) {
            Set<Integer> have = new HashSet<Integer>();
            for (int t : s.types()) have.add(t);
            if (have.contains(1)) l.add(new Sensor(1, "iPhone accelerometer", Sensor.STRING_TYPE_ACCELEROMETER, 16 * GRAVITY_EARTH, 0.0024f));
            if (have.contains(2)) l.add(new Sensor(2, "iPhone magnetometer", Sensor.STRING_TYPE_MAGNETIC_FIELD, 2000f, 0.01f));
            if (have.contains(4)) l.add(new Sensor(4, "iPhone gyroscope", Sensor.STRING_TYPE_GYROSCOPE, 34.9f, 0.0011f));
            if (have.contains(9)) l.add(new Sensor(9, "iPhone gravity", Sensor.STRING_TYPE_GRAVITY, 2 * GRAVITY_EARTH, 0.0024f));
            if (have.contains(10)) l.add(new Sensor(10, "iPhone linear acceleration", Sensor.STRING_TYPE_LINEAR_ACCELERATION, 16 * GRAVITY_EARTH, 0.0024f));
            if (have.contains(9) && have.contains(2)) {
                l.add(new Sensor(11, "iPhone rotation vector", Sensor.STRING_TYPE_ROTATION_VECTOR, 1f, 1e-6f));
                l.add(new Sensor(20, "iPhone geomagnetic rotation vector", Sensor.STRING_TYPE_GEOMAGNETIC_ROTATION_VECTOR, 1f, 1e-6f));
                l.add(new Sensor(3, "iPhone orientation", Sensor.STRING_TYPE_ORIENTATION, 360f, 0.01f));
            }
            if (have.contains(6)) l.add(new Sensor(6, "iPhone barometer", Sensor.STRING_TYPE_PRESSURE, 1100f, 0.01f));   // hPa (Trail Sense's weather tools, Dec 22)
            if (have.contains(19)) l.add(new Sensor(19, "iPhone step counter", Sensor.STRING_TYPE_STEP_COUNTER, 1e7f, 1f));
        }
        return sAll = Collections.unmodifiableList(l);
    }
    public List<Sensor> getSensorList(int type) {
        List<Sensor> out = new ArrayList<Sensor>();
        for (Sensor s : all()) if (type == Sensor.TYPE_ALL || s.getType() == type) out.add(s);
        return out;
    }
    public List<Sensor> getDynamicSensorList(int type) { return new ArrayList<Sensor>(); }
    public Sensor getDefaultSensor(int type) { for (Sensor s : all()) if (s.getType() == type) return s; return null; }
    public Sensor getDefaultSensor(int type, boolean wakeUp) { return wakeUp ? null : getDefaultSensor(type); }
    public boolean isDynamicSensorDiscoverySupported() { return false; }

    // ---- listening ----
    private static final class Reg {
        final SensorEventListener l; final Sensor sensor; final Handler h;
        final List<Object> handles = new ArrayList<Object>();
        int lastAccuracy = Integer.MIN_VALUE; volatile boolean live = true;
        float[] gravity, field; int fieldAccuracy = SENSOR_STATUS_UNRELIABLE;
        Reg(SensorEventListener l, Sensor s, Handler h) { this.l = l; sensor = s; this.h = h; }
    }
    private static final List<Reg> sRegs = new ArrayList<Reg>();

    /** Android's named rates, in microseconds between readings (any other value is a period in microseconds) */
    static int periodUs(int delay) {
        switch (delay) { case SENSOR_DELAY_FASTEST: return 10000; case SENSOR_DELAY_GAME: return 20000; case SENSOR_DELAY_UI: return 66667; case SENSOR_DELAY_NORMAL: return 200000; }
        return Math.max(10000, delay);
    }

    public boolean registerListener(SensorEventListener l, Sensor s, int delayUs) { return registerListener(l, s, delayUs, null); }
    public boolean registerListener(SensorEventListener l, Sensor s, int delayUs, int maxReportLatencyUs) { return registerListener(l, s, delayUs, null); }
    public boolean registerListener(SensorEventListener l, Sensor s, int delayUs, int maxReportLatencyUs, Handler h) { return registerListener(l, s, delayUs, h); }
    public boolean registerListener(SensorEventListener l, Sensor s, int delayUs, Handler h) {
        final Sensors phone = Sensors.Holder.sensors;
        if (l == null || s == null || phone == null || !all().contains(s)) return false;
        synchronized (sRegs) { for (Reg r : sRegs) if (r.l == l && r.sensor == s) return true; }
        final Reg r = new Reg(l, s, h);
        int period = periodUs(delayUs), type = s.getType();
        if (type == Sensor.TYPE_ROTATION_VECTOR || type == Sensor.TYPE_GEOMAGNETIC_ROTATION_VECTOR || type == Sensor.TYPE_ORIENTATION) {
            r.handles.add(phone.start(Sensor.TYPE_MAGNETIC_FIELD, period, new Sensors.Sink() { public void reading(float[] v, int accuracy) { r.field = v.clone(); r.fieldAccuracy = accuracy; } }));
            r.handles.add(phone.start(Sensor.TYPE_GRAVITY, period, new Sensors.Sink() { public void reading(float[] v, int accuracy) { r.gravity = v.clone(); derived(r); } }));
        } else {
            r.handles.add(phone.start(type, period, new Sensors.Sink() { public void reading(float[] v, int accuracy) { deliver(r, v.clone(), accuracy); } }));
        }
        synchronized (sRegs) { sRegs.add(r); }
        return true;
    }

    private static final float[] sR = new float[9], sQ = new float[4], sO = new float[3];
    /** rotation vector and compass angles from the latest gravity and magnetic field */
    static void derived(Reg r) {
        if (r.gravity == null || r.field == null) return;
        float[] out;
        synchronized (sR) {
            if (!getRotationMatrix(sR, null, r.gravity, r.field)) return;
            if (r.sensor.getType() == Sensor.TYPE_ORIENTATION) {
                getOrientation(sR, sO);
                float az = (float) Math.toDegrees(sO[0]); if (az < 0) az += 360;
                out = new float[] { az, (float) Math.toDegrees(sO[1]), -(float) Math.toDegrees(sO[2]) };
            } else {
                quaternion(sR, sQ);
                // x, y, z, w and the heading's accuracy in radians (-1 when unknown)
                float acc = r.fieldAccuracy >= SENSOR_STATUS_ACCURACY_HIGH ? 0.17f : r.fieldAccuracy == SENSOR_STATUS_ACCURACY_MEDIUM ? 0.35f : r.fieldAccuracy == SENSOR_STATUS_ACCURACY_LOW ? 0.7f : -1f;
                out = new float[] { sQ[1], sQ[2], sQ[3], sQ[0], acc };
            }
        }
        deliver(r, out, r.fieldAccuracy);
    }
    /** a rotation matrix (device to world, as getRotationMatrix gives) as a unit quaternion {w, x, y, z} with w >= 0 */
    static void quaternion(float[] R, float[] q) {
        float m00 = R[0], m01 = R[1], m02 = R[2], m10 = R[3], m11 = R[4], m12 = R[5], m20 = R[6], m21 = R[7], m22 = R[8];
        float tr = m00 + m11 + m22, w, x, y, z;
        if (tr > 0) { float s = (float) Math.sqrt(tr + 1) * 2; w = s / 4; x = (m21 - m12) / s; y = (m02 - m20) / s; z = (m10 - m01) / s; }
        else if (m00 > m11 && m00 > m22) { float s = (float) Math.sqrt(1 + m00 - m11 - m22) * 2; w = (m21 - m12) / s; x = s / 4; y = (m01 + m10) / s; z = (m02 + m20) / s; }
        else if (m11 > m22) { float s = (float) Math.sqrt(1 + m11 - m00 - m22) * 2; w = (m02 - m20) / s; x = (m01 + m10) / s; y = s / 4; z = (m12 + m21) / s; }
        else { float s = (float) Math.sqrt(1 + m22 - m00 - m11) * 2; w = (m10 - m01) / s; x = (m02 + m20) / s; y = (m12 + m21) / s; z = s / 4; }
        if (w < 0) { w = -w; x = -x; y = -y; z = -z; }
        float n = (float) Math.sqrt(w * w + x * x + y * y + z * z);
        q[0] = w / n; q[1] = x / n; q[2] = y / n; q[3] = z / n;
    }
    static void deliver(final Reg r, final float[] v, final int accuracy) {
        if (!r.live) return;
        Runnable run = new Runnable() { public void run() {
            if (!r.live) return;
            if (accuracy != r.lastAccuracy) { r.lastAccuracy = accuracy; r.l.onAccuracyChanged(r.sensor, accuracy); }
            SensorEvent e = new SensorEvent(v);
            e.sensor = r.sensor; e.accuracy = accuracy; e.timestamp = android.os.SystemClock.elapsedRealtimeNanos();
            r.l.onSensorChanged(e);
        } };
        if (r.h != null && r.h.getLooper() != Looper.getMainLooper()) { r.h.post(run); return; }
        Droid.guard("sensor reading", run);
    }

    public void unregisterListener(SensorEventListener l) { unregisterListener(l, null); }
    public void unregisterListener(SensorEventListener l, Sensor s) {
        List<Reg> gone = new ArrayList<Reg>();
        synchronized (sRegs) { for (Iterator<Reg> it = sRegs.iterator(); it.hasNext(); ) { Reg r = it.next(); if (r.l == l && (s == null || r.sensor == s)) { it.remove(); gone.add(r); } } }
        Sensors phone = Sensors.Holder.sensors;
        for (Reg r : gone) { r.live = false; if (phone != null) for (Object h : r.handles) phone.stop(h); }
    }
    /** readings are never held back in a queue here, so a flush has nothing to send but its completion */
    public boolean flush(SensorEventListener l) {
        if (l instanceof SensorEventListener2) {
            synchronized (sRegs) { for (Reg r : sRegs) if (r.l == l) { final Reg x = r; Droid.be.post(new Runnable() { public void run() { ((SensorEventListener2) x.l).onFlushCompleted(x.sensor); } }, 0); } }
            return true;
        }
        return false;
    }
    public boolean cancelTriggerSensor(TriggerEventListener l, Sensor s) { return false; }
    public boolean requestTriggerSensor(TriggerEventListener l, Sensor s) { return false; }

    // ---- Android's sensor maths (the same formulas as android.hardware.SensorManager) ----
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
    public static void getQuaternionFromVector(float[] Q, float[] rv) {
        if (rv.length >= 4) Q[0] = rv[3];
        else { Q[0] = 1 - rv[0] * rv[0] - rv[1] * rv[1] - rv[2] * rv[2]; Q[0] = Q[0] > 0 ? (float) Math.sqrt(Q[0]) : 0; }
        Q[1] = rv[0]; Q[2] = rv[1]; Q[3] = rv[2];
    }
    public static boolean getRotationMatrix(float[] R, float[] I, float[] gravity, float[] geomagnetic) {
        float Ax = gravity[0], Ay = gravity[1], Az = gravity[2];
        final float normsqA = Ax * Ax + Ay * Ay + Az * Az, g = 9.81f;
        if (normsqA < 0.01f * g * g) return false;   // free fall: no up to measure against
        final float Ex = geomagnetic[0], Ey = geomagnetic[1], Ez = geomagnetic[2];
        float Hx = Ey * Az - Ez * Ay, Hy = Ez * Ax - Ex * Az, Hz = Ex * Ay - Ey * Ax;
        final float normH = (float) Math.sqrt(Hx * Hx + Hy * Hy + Hz * Hz);
        if (normH < 0.1f) return false;               // in free fall or close to a magnetic pole
        final float invH = 1.0f / normH; Hx *= invH; Hy *= invH; Hz *= invH;
        final float invA = 1.0f / (float) Math.sqrt(normsqA); Ax *= invA; Ay *= invA; Az *= invA;
        final float Mx = Ay * Hz - Az * Hy, My = Az * Hx - Ax * Hz, Mz = Ax * Hy - Ay * Hx;
        if (R != null) {
            if (R.length == 9) { R[0] = Hx; R[1] = Hy; R[2] = Hz; R[3] = Mx; R[4] = My; R[5] = Mz; R[6] = Ax; R[7] = Ay; R[8] = Az; }
            else if (R.length == 16) { R[0] = Hx; R[1] = Hy; R[2] = Hz; R[3] = 0; R[4] = Mx; R[5] = My; R[6] = Mz; R[7] = 0; R[8] = Ax; R[9] = Ay; R[10] = Az; R[11] = 0; R[12] = 0; R[13] = 0; R[14] = 0; R[15] = 1; }
        }
        if (I != null) {
            final float invE = 1.0f / (float) Math.sqrt(Ex * Ex + Ey * Ey + Ez * Ez);
            final float c = (Ex * Mx + Ey * My + Ez * Mz) * invE, s = (Ex * Ax + Ey * Ay + Ez * Az) * invE;
            if (I.length == 9) { I[0] = 1; I[1] = 0; I[2] = 0; I[3] = 0; I[4] = c; I[5] = s; I[6] = 0; I[7] = -s; I[8] = c; }
            else if (I.length == 16) { I[0] = 1; I[1] = 0; I[2] = 0; I[4] = 0; I[5] = c; I[6] = s; I[8] = 0; I[9] = -s; I[10] = c; I[3] = I[7] = I[11] = I[12] = I[13] = I[14] = 0; I[15] = 1; }
        }
        return true;
    }
    public static float getInclination(float[] I) { return I.length == 9 ? (float) Math.atan2(I[5], I[4]) : (float) Math.atan2(I[6], I[5]); }
    public static boolean remapCoordinateSystem(float[] inR, int X, int Y, float[] outR) {
        if (inR == outR) {
            float[] temp = new float[outR.length];
            if (!remap(inR, X, Y, temp)) return false;
            System.arraycopy(temp, 0, outR, 0, outR.length); return true;
        }
        return remap(inR, X, Y, outR);
    }
    private static boolean remap(float[] inR, int X, int Y, float[] outR) {
        final int length = outR.length;
        if (inR.length != length) return false;
        if ((X & 0x7C) != 0 || (Y & 0x7C) != 0) return false;
        if ((X & 0x3) == 0 || (Y & 0x3) == 0) return false;
        if ((X & 0x3) == (Y & 0x3)) return false;
        int Z = X ^ Y;
        final int x = (X & 0x3) - 1, y = (Y & 0x3) - 1, z = (Z & 0x3) - 1;
        final int axisY = (z + 1) % 3, axisZ = (z + 2) % 3;
        if (((x ^ axisY) | (y ^ axisZ)) != 0) Z ^= 0x80;
        final boolean sx = X >= 0x80, sy = Y >= 0x80, sz = Z >= 0x80;
        final int rowLength = length == 16 ? 4 : 3;
        for (int j = 0; j < 3; j++) {
            final int offset = j * rowLength;
            for (int i = 0; i < 3; i++) {
                if (x == i) outR[offset + i] = sx ? -inR[offset + 0] : inR[offset + 0];
                if (y == i) outR[offset + i] = sy ? -inR[offset + 1] : inR[offset + 1];
                if (z == i) outR[offset + i] = sz ? -inR[offset + 2] : inR[offset + 2];
            }
        }
        if (length == 16) { outR[3] = outR[7] = outR[11] = outR[12] = outR[13] = outR[14] = 0; outR[15] = 1; }
        return true;
    }
    public static void getAngleChange(float[] angleChange, float[] R, float[] prevR) {
        float ri0, ri1, ri2, ri3, ri4, ri5, ri6, ri7, ri8, p0, p1, p2, p3, p4, p5, p6, p7, p8;
        if (R.length == 9) { ri0 = R[0]; ri1 = R[1]; ri2 = R[2]; ri3 = R[3]; ri4 = R[4]; ri5 = R[5]; ri6 = R[6]; ri7 = R[7]; ri8 = R[8]; }
        else { ri0 = R[0]; ri1 = R[1]; ri2 = R[2]; ri3 = R[4]; ri4 = R[5]; ri5 = R[6]; ri6 = R[8]; ri7 = R[9]; ri8 = R[10]; }
        if (prevR.length == 9) { p0 = prevR[0]; p1 = prevR[1]; p2 = prevR[2]; p3 = prevR[3]; p4 = prevR[4]; p5 = prevR[5]; p6 = prevR[6]; p7 = prevR[7]; p8 = prevR[8]; }
        else { p0 = prevR[0]; p1 = prevR[1]; p2 = prevR[2]; p3 = prevR[4]; p4 = prevR[5]; p5 = prevR[6]; p6 = prevR[8]; p7 = prevR[9]; p8 = prevR[10]; }
        float rd1 = p0 * ri1 + p3 * ri4 + p6 * ri7, rd4 = p1 * ri1 + p4 * ri4 + p7 * ri7, rd6 = p2 * ri0 + p5 * ri3 + p8 * ri6, rd7 = p2 * ri1 + p5 * ri4 + p8 * ri7, rd8 = p2 * ri2 + p5 * ri5 + p8 * ri8;
        angleChange[0] = (float) Math.atan2(rd1, rd4); angleChange[1] = (float) Math.asin(-rd7); angleChange[2] = (float) Math.atan2(-rd6, rd8);
    }
}
