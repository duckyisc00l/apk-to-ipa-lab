package android.os;
public final class VibrationAttributes {
    public static final int USAGE_UNKNOWN = 0, USAGE_ALARM = 17, USAGE_RINGTONE = 33, USAGE_NOTIFICATION = 49, USAGE_COMMUNICATION_REQUEST = 65, USAGE_TOUCH = 18, USAGE_PHYSICAL_EMULATION = 34, USAGE_HARDWARE_FEEDBACK = 50, USAGE_ACCESSIBILITY = 66, USAGE_MEDIA = 19;
    private final int mUsage; private VibrationAttributes(int u) { mUsage = u; }
    public static VibrationAttributes createForUsage(int u) { return new VibrationAttributes(u); }
    public int getUsage() { return mUsage; }
    public static final class Builder { private int u; public Builder() {} public Builder setUsage(int x) { u = x; return this; } public VibrationAttributes build() { return new VibrationAttributes(u); } }
}
