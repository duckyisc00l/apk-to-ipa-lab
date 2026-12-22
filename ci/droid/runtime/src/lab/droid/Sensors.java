package lab.droid;

/**
 * The phone's motion sensors, already in Android's units and axes (m/s², rad/s, µT; x to the right, y to the top edge,
 * z out of the screen; a phone at rest reads +9.81 on the axis pointing up). android.hardware.SensorManager sits on this
 * and works out the rotation vector and the compass angles itself. lab.droid.ios.IosSensors reads Core Motion;
 * lab.droid.headless.HeadlessSensors gives a phone lying still on a table, top edge to the north, for the Linux bench.
 */
public interface Sensors {
    final class Holder { public static volatile Sensors sensors; private Holder() {} }
    interface Sink {
        /** one reading on the main thread; accuracy is one of SensorManager's SENSOR_STATUS_ values */
        void reading(float[] values, int accuracy);
    }
    /** the Android sensor types the phone measures directly (accelerometer 1, magnetic field 2, gyroscope 4, gravity 9, linear acceleration 10, pressure 6, step counter 19) */
    int[] types();
    /** start readings about every periodUs microseconds; returns the handle for stop */
    Object start(int type, int periodUs, Sink sink);
    void stop(Object handle);
}
