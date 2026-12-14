package android.view;

public final class InputDevice {
    public static final android.os.Parcelable.Creator<InputDevice> CREATOR = new android.os.Parcel.lab$Ref<InputDevice>(InputDevice.class);
    public static final int SOURCE_TOUCHSCREEN = 0x1002, SOURCE_MOUSE = 0x2002, SOURCE_KEYBOARD = 0x101, SOURCE_GAMEPAD = 0x401, SOURCE_JOYSTICK = 0x1000010, SOURCE_DPAD = 0x201, SOURCE_CLASS_POINTER = 2, SOURCE_UNKNOWN = 0;
    public static int[] getDeviceIds() { return new int[0]; }
    public static InputDevice getDevice(int id) { return null; }
    public int getSources() { return SOURCE_TOUCHSCREEN; }
    public String getName() { return "touch"; }
    public boolean isVirtual() { return true; }
}
