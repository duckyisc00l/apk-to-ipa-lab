package android.hardware;

/**
 * A device sensor. The runtime offers the ones the iPhone has (lab.droid.Sensors): accelerometer, gyroscope, magnetic
 * field, gravity, linear acceleration, barometer, step counter, and the rotation vector and compass angles worked out from them.
 */
public final class Sensor {
    public static final int TYPE_ALL = -1, TYPE_ACCELEROMETER = 1, TYPE_MAGNETIC_FIELD = 2, TYPE_ORIENTATION = 3, TYPE_GYROSCOPE = 4, TYPE_LIGHT = 5, TYPE_PRESSURE = 6,
        TYPE_TEMPERATURE = 7, TYPE_PROXIMITY = 8, TYPE_GRAVITY = 9, TYPE_LINEAR_ACCELERATION = 10, TYPE_ROTATION_VECTOR = 11, TYPE_RELATIVE_HUMIDITY = 12, TYPE_AMBIENT_TEMPERATURE = 13,
        TYPE_MAGNETIC_FIELD_UNCALIBRATED = 14, TYPE_GAME_ROTATION_VECTOR = 15, TYPE_GYROSCOPE_UNCALIBRATED = 16, TYPE_SIGNIFICANT_MOTION = 17, TYPE_STEP_DETECTOR = 18,
        TYPE_STEP_COUNTER = 19, TYPE_GEOMAGNETIC_ROTATION_VECTOR = 20, TYPE_HEART_RATE = 21, TYPE_ACCELEROMETER_UNCALIBRATED = 35;
    public static final String STRING_TYPE_ACCELEROMETER = "android.sensor.accelerometer", STRING_TYPE_MAGNETIC_FIELD = "android.sensor.magnetic_field",
        STRING_TYPE_ORIENTATION = "android.sensor.orientation", STRING_TYPE_GYROSCOPE = "android.sensor.gyroscope", STRING_TYPE_GRAVITY = "android.sensor.gravity",
        STRING_TYPE_LINEAR_ACCELERATION = "android.sensor.linear_acceleration", STRING_TYPE_ROTATION_VECTOR = "android.sensor.rotation_vector",
        STRING_TYPE_GEOMAGNETIC_ROTATION_VECTOR = "android.sensor.geomagnetic_rotation_vector", STRING_TYPE_PRESSURE = "android.sensor.pressure",
        STRING_TYPE_STEP_COUNTER = "android.sensor.step_counter";
    public static final int REPORTING_MODE_CONTINUOUS = 0, REPORTING_MODE_ON_CHANGE = 1, REPORTING_MODE_ONE_SHOT = 2, REPORTING_MODE_SPECIAL_TRIGGER = 3;
    private final int type; private final String name, stringType; private final float range, resolution;
    Sensor(int type, String name) { this(type, name, "android.sensor." + type, 0, 0); }
    Sensor(int type, String name, String stringType, float range, float resolution) { this.type = type; this.name = name; this.stringType = stringType; this.range = range; this.resolution = resolution; }
    public int getType() { return type; }
    public String getName() { return name; }
    public String getVendor() { return "Apple"; }
    public String getStringType() { return stringType; }
    public int getVersion() { return 1; }
    public int getId() { return type; }
    public float getMaximumRange() { return range; }
    public float getResolution() { return resolution; }
    public float getPower() { return 0.5f; }
    /** Core Motion reads at most 100 times a second */
    public int getMinDelay() { return 10000; }
    public int getMaxDelay() { return 1000000; }
    public int getReportingMode() { return type == TYPE_STEP_COUNTER ? REPORTING_MODE_ON_CHANGE : REPORTING_MODE_CONTINUOUS; }
    public boolean isWakeUpSensor() { return false; }
    public boolean isDynamicSensor() { return false; }
    public boolean isAdditionalInfoSupported() { return false; }
    public int getFifoMaxEventCount() { return 0; }
    public int getFifoReservedEventCount() { return 0; }
    public int getHighestDirectReportRateLevel() { return 0; }
    public boolean isDirectChannelTypeSupported(int sharedMemType) { return false; }
    @Override public String toString() { return "{Sensor name=\"" + name + "\", vendor=\"Apple\", version=1, type=" + type + ", maxRange=" + range + ", resolution=" + resolution + ", power=0.5, minDelay=10000}"; }
}
