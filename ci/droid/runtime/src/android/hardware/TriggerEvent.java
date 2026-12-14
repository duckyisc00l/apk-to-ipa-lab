package android.hardware;

/** a one-shot sensor's event (significant motion); the iPhone runtime offers no one-shot sensors, so none is sent */
public final class TriggerEvent {
    public final float[] values;
    public Sensor sensor;
    public long timestamp;
    TriggerEvent(int size) { values = new float[size]; }
}
