package android.hardware;

public class SensorEvent {
    public final float[] values;
    public Sensor sensor;
    public int accuracy;
    public long timestamp;
    public boolean firstEventAfterDiscontinuity;
    public SensorEvent(int valueSize) { values = new float[valueSize]; }
    SensorEvent(float[] v) { values = v; }
}
