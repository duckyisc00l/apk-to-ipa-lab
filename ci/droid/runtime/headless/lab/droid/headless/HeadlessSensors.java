package lab.droid.headless;

import java.util.*;
import lab.droid.Droid;
import lab.droid.Sensors;

/**
 * {@link Sensors} on the Linux test bench: a phone lying still and face up on a table in Westminster, top edge to
 * magnetic north. So the readings are steady and known (gravity straight up, the field north and down), and an app's
 * compass, tilt and step code runs its normal path. Readings come on the main thread at the rate asked for.
 */
public final class HeadlessSensors implements Sensors {
    public static void install() {
        if (!(Droid.be instanceof HeadlessBackend) || Sensors.Holder.sensors != null) return;
        Sensors.Holder.sensors = new HeadlessSensors();
    }
    /** what the bench phone reads, by Android sensor type; a test can change these */
    public static final Map<Integer, float[]> READINGS = Collections.synchronizedMap(new HashMap<Integer, float[]>());
    static {
        READINGS.put(1, new float[] { 0, 0, 9.80665f });        // accelerometer: at rest, so it feels gravity's push up
        READINGS.put(2, new float[] { 0, 19.5f, -45.0f });     // µT: London's field, 19.5 north and 45 down
        READINGS.put(4, new float[] { 0, 0, 0 });              // not turning
        READINGS.put(9, new float[] { 0, 0, 9.80665f });
        READINGS.put(10, new float[] { 0, 0, 0 });
        READINGS.put(6, new float[] { 1013.25f });             // hPa: sea-level air
        READINGS.put(19, new float[] { 0 });                   // no steps: it lies on the table
    }
    public int[] types() { return new int[] { 1, 2, 4, 9, 10, 6, 19 }; }
    private static final class H { final int type; final Sink sink; final long ms; volatile boolean live = true; H(int t, Sink s, long ms) { type = t; sink = s; this.ms = ms; } }
    public Object start(int type, int periodUs, Sink sink) {
        final H h = new H(type, sink, Math.max(10, periodUs / 1000));
        Droid.be.post(new Runnable() { public void run() {
            if (!h.live) return;
            float[] v = READINGS.get(h.type);
            if (v != null) h.sink.reading(v.clone(), 3);
            Droid.be.post(this, h.ms);
        } }, h.ms);
        return h;
    }
    public void stop(Object handle) { if (handle instanceof H) ((H) handle).live = false; }
}
