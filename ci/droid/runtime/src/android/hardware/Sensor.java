package android.hardware;

/** A device sensor. None is reported on this runtime yet (CoreMotion isn't wired in), so apps never receive one. */
public final class Sensor {
    public static final int TYPE_ALL = -1, TYPE_ACCELEROMETER = 1, TYPE_MAGNETIC_FIELD = 2, TYPE_ORIENTATION = 3, TYPE_GYROSCOPE = 4, TYPE_LIGHT = 5, TYPE_PRESSURE = 6,
        TYPE_TEMPERATURE = 7, TYPE_PROXIMITY = 8, TYPE_GRAVITY = 9, TYPE_LINEAR_ACCELERATION = 10, TYPE_ROTATION_VECTOR = 11, TYPE_RELATIVE_HUMIDITY = 12, TYPE_AMBIENT_TEMPERATURE = 13,
        TYPE_MAGNETIC_FIELD_UNCALIBRATED = 14, TYPE_GAME_ROTATION_VECTOR = 15, TYPE_GYROSCOPE_UNCALIBRATED = 16, TYPE_SIGNIFICANT_MOTION = 17, TYPE_STEP_DETECTOR = 18,
        TYPE_STEP_COUNTER = 19, TYPE_GEOMAGNETIC_ROTATION_VECTOR = 20, TYPE_HEART_RATE = 21, TYPE_ACCELEROMETER_UNCALIBRATED = 35;
    public static final int REPORTING_MODE_CONTINUOUS = 0, REPORTING_MODE_ON_CHANGE = 1, REPORTING_MODE_ONE_SHOT = 2, REPORTING_MODE_SPECIAL_TRIGGER = 3;
    private final int type; private final String name;
    Sensor(int type, String name) { this.type = type; this.name = name; }
    public int getType() { return type; }
    public String getName() { return name; }
    public String getVendor() { return "Apple"; }
    public String getStringType() { return "android.sensor." + type; }
    public int getVersion() { return 1; }
    public float getMaximumRange() { return 0; }
    public float getResolution() { return 0; }
    public float getPower() { return 0; }
    public int getMinDelay() { return 0; }
    public int getMaxDelay() { return 0; }
    public int getReportingMode() { return REPORTING_MODE_CONTINUOUS; }
    public boolean isWakeUpSensor() { return false; }
    public boolean isDynamicSensor() { return false; }
    public int getFifoMaxEventCount() { return 0; }
    public int getFifoReservedEventCount() { return 0; }
}
