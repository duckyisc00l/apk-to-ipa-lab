package android.view;

/** The phone's input devices as an app sees them: one touch screen (id TOUCH) and the virtual keyboard (-1). Unity's
 *  newer Input System takes touches only from a device it has listed as a touch screen (Turbo Race and Color Block Jam
 *  ignored every tap while there was none, Dec 25). Game controllers would come through Apple's GameController. */
public final class InputDevice {
    public static final android.os.Parcelable.Creator<InputDevice> CREATOR = new android.os.Parcel.lab$Ref<InputDevice>(InputDevice.class);
    public static final int SOURCE_CLASS_MASK = 0xff, SOURCE_CLASS_NONE = 0, SOURCE_CLASS_BUTTON = 1, SOURCE_CLASS_POINTER = 2,
        SOURCE_CLASS_TRACKBALL = 4, SOURCE_CLASS_POSITION = 8, SOURCE_CLASS_JOYSTICK = 16;
    public static final int SOURCE_TOUCHSCREEN = 0x1002, SOURCE_MOUSE = 0x2002, SOURCE_KEYBOARD = 0x101, SOURCE_GAMEPAD = 0x401,
        SOURCE_JOYSTICK = 0x1000010, SOURCE_DPAD = 0x201, SOURCE_STYLUS = 0x4002, SOURCE_TOUCHPAD = 0x100008,
        SOURCE_TRACKBALL = 0x10004, SOURCE_ROTARY_ENCODER = 0x400000, SOURCE_HDMI = 0x2000001, SOURCE_ANY = 0xffffff00,
        SOURCE_UNKNOWN = 0;
    public static final int KEYBOARD_TYPE_NONE = 0, KEYBOARD_TYPE_NON_ALPHABETIC = 1, KEYBOARD_TYPE_ALPHABETIC = 2;
    public static final int MOTION_RANGE_X = 0, MOTION_RANGE_Y = 1, MOTION_RANGE_PRESSURE = 2, MOTION_RANGE_SIZE = 3,
        MOTION_RANGE_TOUCH_MAJOR = 4, MOTION_RANGE_TOUCH_MINOR = 5, MOTION_RANGE_TOOL_MAJOR = 6, MOTION_RANGE_TOOL_MINOR = 7,
        MOTION_RANGE_ORIENTATION = 8;
    public static final int TOUCH = 2, VIRTUAL_KEYBOARD = -1;
    private static InputDevice sTouch, sKeys;
    private final int mId, mSources;
    private final String mName;

    private InputDevice(int id, int sources, String name) { mId = id; mSources = sources; mName = name; }

    public static int[] getDeviceIds() { return new int[] { VIRTUAL_KEYBOARD, TOUCH }; }
    public static synchronized InputDevice getDevice(int id) {
        if (id == TOUCH) { if (sTouch == null) sTouch = new InputDevice(TOUCH, SOURCE_TOUCHSCREEN, "lab touch screen"); return sTouch; }
        if (id == VIRTUAL_KEYBOARD) { if (sKeys == null) sKeys = new InputDevice(VIRTUAL_KEYBOARD, SOURCE_KEYBOARD, "Virtual"); return sKeys; }
        return null;
    }
    public int getId() { return mId; }
    public int getSources() { return mSources; }
    public boolean supportsSource(int s) { return (mSources & s) == s; }
    public String getName() { return mName; }
    public String getDescriptor() { return "lab-" + mId; }
    public int getVendorId() { return 0; }
    public int getProductId() { return 0; }
    public int getControllerNumber() { return 0; }
    public int getGeneration() { return 1; }
    public boolean isVirtual() { return mId < 0; }
    public boolean isExternal() { return false; }
    public boolean isEnabled() { return true; }
    public boolean isFullKeyboard() { return false; }
    public int getKeyboardType() { return mId < 0 ? KEYBOARD_TYPE_ALPHABETIC : KEYBOARD_TYPE_NONE; }
    public KeyCharacterMap getKeyCharacterMap() { return KeyCharacterMap.load(mId); }
    public boolean[] hasKeys(int... keys) { return new boolean[keys.length]; }
    public boolean hasMicrophone() { return false; }
    public android.os.Vibrator getVibrator() { return null; }
    public java.util.List<MotionRange> getMotionRanges() {
        java.util.List<MotionRange> l = new java.util.ArrayList<>();
        if (mId == TOUCH) { l.add(getMotionRange(MotionEvent.AXIS_X)); l.add(getMotionRange(MotionEvent.AXIS_Y));
            l.add(getMotionRange(MotionEvent.AXIS_PRESSURE)); l.add(getMotionRange(MotionEvent.AXIS_SIZE)); }
        return l;
    }
    public MotionRange getMotionRange(int axis) {
        if (mId != TOUCH) return null;
        float w = 1080, h = 2400;
        try { android.util.DisplayMetrics dm = android.content.res.Resources.getSystem().getDisplayMetrics(); w = dm.widthPixels; h = dm.heightPixels; } catch (Throwable t) { }
        switch (axis) {
            case MotionEvent.AXIS_X: return new MotionRange(axis, SOURCE_TOUCHSCREEN, 0, Math.max(w, h), 0, 0, 1);
            case MotionEvent.AXIS_Y: return new MotionRange(axis, SOURCE_TOUCHSCREEN, 0, Math.max(w, h), 0, 0, 1);
            case MotionEvent.AXIS_PRESSURE: case MotionEvent.AXIS_SIZE: return new MotionRange(axis, SOURCE_TOUCHSCREEN, 0, 1, 0, 0, 0);
            default: return null;
        }
    }
    public MotionRange getMotionRange(int axis, int source) { return (mSources & source) == source ? getMotionRange(axis) : null; }
    @Override public String toString() { return "Input Device " + mId + ": " + mName; }

    public static final class MotionRange {
        private final int mAxis, mSource; private final float mMin, mMax, mFlat, mFuzz, mRes;
        MotionRange(int axis, int source, float min, float max, float flat, float fuzz, float res) {
            mAxis = axis; mSource = source; mMin = min; mMax = max; mFlat = flat; mFuzz = fuzz; mRes = res; }
        public int getAxis() { return mAxis; }
        public int getSource() { return mSource; }
        public boolean isFromSource(int s) { return (mSource & s) == s; }
        public float getMin() { return mMin; }
        public float getMax() { return mMax; }
        public float getRange() { return mMax - mMin; }
        public float getFlat() { return mFlat; }
        public float getFuzz() { return mFuzz; }
        public float getResolution() { return mRes; }
    }
}
