package android.view;

public class KeyEvent extends InputEvent {
    public static final android.os.Parcelable.Creator<KeyEvent> CREATOR = new android.os.Parcel.lab$Ref<KeyEvent>(KeyEvent.class);
    public static final int ACTION_DOWN = 0, ACTION_UP = 1, ACTION_MULTIPLE = 2;
    public static final int KEYCODE_UNKNOWN = 0, KEYCODE_HOME = 3, KEYCODE_BACK = 4, KEYCODE_0 = 7, KEYCODE_1 = 8, KEYCODE_2 = 9, KEYCODE_3 = 10, KEYCODE_4 = 11, KEYCODE_5 = 12,
            KEYCODE_6 = 13, KEYCODE_7 = 14, KEYCODE_8 = 15, KEYCODE_9 = 16, KEYCODE_STAR = 17, KEYCODE_POUND = 18, KEYCODE_DPAD_UP = 19, KEYCODE_DPAD_DOWN = 20, KEYCODE_DPAD_LEFT = 21,
            KEYCODE_DPAD_RIGHT = 22, KEYCODE_DPAD_CENTER = 23, KEYCODE_VOLUME_UP = 24, KEYCODE_VOLUME_DOWN = 25, KEYCODE_POWER = 26, KEYCODE_CAMERA = 27, KEYCODE_A = 29, KEYCODE_B = 30,
            KEYCODE_C = 31, KEYCODE_D = 32, KEYCODE_E = 33, KEYCODE_F = 34, KEYCODE_G = 35, KEYCODE_H = 36, KEYCODE_I = 37, KEYCODE_J = 38, KEYCODE_K = 39, KEYCODE_L = 40, KEYCODE_M = 41,
            KEYCODE_N = 42, KEYCODE_O = 43, KEYCODE_P = 44, KEYCODE_Q = 45, KEYCODE_R = 46, KEYCODE_S = 47, KEYCODE_T = 48, KEYCODE_U = 49, KEYCODE_V = 50, KEYCODE_W = 51, KEYCODE_X = 52,
            KEYCODE_Y = 53, KEYCODE_Z = 54, KEYCODE_COMMA = 55, KEYCODE_PERIOD = 56, KEYCODE_ALT_LEFT = 57, KEYCODE_SHIFT_LEFT = 59, KEYCODE_TAB = 61, KEYCODE_SPACE = 62,
            KEYCODE_ENTER = 66, KEYCODE_DEL = 67, KEYCODE_MINUS = 69, KEYCODE_EQUALS = 70, KEYCODE_MENU = 82, KEYCODE_SEARCH = 84, KEYCODE_MEDIA_PLAY_PAUSE = 85, KEYCODE_PAGE_UP = 92,
            KEYCODE_PAGE_DOWN = 93, KEYCODE_BUTTON_A = 96, KEYCODE_BUTTON_B = 97, KEYCODE_BUTTON_X = 99, KEYCODE_BUTTON_Y = 100, KEYCODE_BUTTON_L1 = 102, KEYCODE_BUTTON_R1 = 103,
            KEYCODE_BUTTON_START = 108, KEYCODE_BUTTON_SELECT = 109, KEYCODE_ESCAPE = 111, KEYCODE_FORWARD_DEL = 112, KEYCODE_CTRL_LEFT = 113, KEYCODE_MOVE_HOME = 122, KEYCODE_MOVE_END = 123,
            KEYCODE_HEADSETHOOK = 79, KEYCODE_MEDIA_STOP = 86, KEYCODE_MEDIA_NEXT = 87, KEYCODE_MEDIA_PREVIOUS = 88, KEYCODE_MEDIA_REWIND = 89, KEYCODE_MEDIA_FAST_FORWARD = 90,
            KEYCODE_MEDIA_PLAY = 126, KEYCODE_MEDIA_PAUSE = 127, KEYCODE_F1 = 131, KEYCODE_NUMPAD_ENTER = 160, KEYCODE_VOLUME_MUTE = 164, KEYCODE_APP_SWITCH = 187;
    public static final int META_SHIFT_ON = 1, META_ALT_ON = 2, META_CTRL_ON = 4096, META_META_ON = 65536, FLAG_SOFT_KEYBOARD = 2, FLAG_KEEP_TOUCH_MODE = 4, FLAG_LONG_PRESS = 128, FLAG_CANCELED = 32, FLAG_EDITOR_ACTION = 16;
    public interface Callback { boolean onKeyDown(int keyCode, KeyEvent e); boolean onKeyLongPress(int keyCode, KeyEvent e); boolean onKeyUp(int keyCode, KeyEvent e); boolean onKeyMultiple(int keyCode, int count, KeyEvent e); }
    /** tracks a key from its press to its release (what makes a back press a "long press" or a plain one) */
    public static class DispatcherState {
        private KeyEvent mDown; private Object mTarget; private boolean mLong;
        public void reset() { mDown = null; mTarget = null; mLong = false; }
        public void reset(Object target) { if (mTarget == target) reset(); }
        public void startTracking(KeyEvent e, Object target) { if (e.getAction() != ACTION_DOWN) return; mDown = e; mTarget = target; mLong = false; }
        public boolean isTracking(KeyEvent e) { return mDown != null && mDown.getKeyCode() == e.getKeyCode(); }
        public void performedLongPress(KeyEvent e) { if (isTracking(e)) mLong = true; }
        public void handleUpEvent(KeyEvent e) { if (isTracking(e)) reset(); }
    }
    private final int mAction, mCode, mRepeat, mMeta; private int mFlags; private String mChars;
    private final long mDown, mTime;
    public KeyEvent(int action, int code) { this(0, 0, action, code, 0, 0); }
    public KeyEvent(long down, long time, int action, int code, int repeat) { this(down, time, action, code, repeat, 0); }
    public KeyEvent(long down, long time, int action, int code, int repeat, int meta) { mDown = down; mTime = time; mAction = action; mCode = code; mRepeat = repeat; mMeta = meta; }
    public KeyEvent(long down, long time, int action, int code, int repeat, int meta, int dev, int scan) { this(down, time, action, code, repeat, meta); }
    public KeyEvent(long down, long time, int action, int code, int repeat, int meta, int dev, int scan, int flags) { this(down, time, action, code, repeat, meta); mFlags = flags; }
    public KeyEvent(long down, long time, int action, int code, int repeat, int meta, int dev, int scan, int flags, int src) { this(down, time, action, code, repeat, meta); mFlags = flags; }
    /** as Android: a run of characters the keyboard couldn't send as single keys (ACTION_MULTIPLE, KEYCODE_UNKNOWN) */
    public KeyEvent(long time, String characters, int dev, int flags) { this(time, time, ACTION_MULTIPLE, KEYCODE_UNKNOWN, 0, 0); mChars = characters; mFlags = flags; }
    public KeyEvent(KeyEvent o) { this(o.mDown, o.mTime, o.mAction, o.mCode, o.mRepeat, o.mMeta); mFlags = o.mFlags; mChars = o.mChars; }
    public KeyEvent(KeyEvent o, long time, int repeat) { this(o.mDown, time, o.mAction, o.mCode, repeat, o.mMeta); mFlags = o.mFlags; mChars = o.mChars; }
    public final int getAction() { return mAction; }
    public final int getKeyCode() { return mCode; }
    public final int getRepeatCount() { return mRepeat; }
    public final int getMetaState() { return mMeta; }
    public final int getModifiers() { return mMeta; }
    public final int getFlags() { return mFlags; }
    public final long getDownTime() { return mDown; }
    public final long getEventTime() { return mTime; }
    public final int getDeviceId() { return 0; }
    public final KeyCharacterMap getKeyCharacterMap() { return KeyCharacterMap.load(0); }
    public final int getSource() { return InputDevice.SOURCE_KEYBOARD; }
    public final int getScanCode() { return 0; }
    public final boolean isShiftPressed() { return (mMeta & META_SHIFT_ON) != 0; }
    public final boolean isAltPressed() { return (mMeta & META_ALT_ON) != 0; }
    public final boolean isCtrlPressed() { return (mMeta & META_CTRL_ON) != 0; }
    public final boolean isMetaPressed() { return false; }
    public final boolean isLongPress() { return (mFlags & FLAG_LONG_PRESS) != 0; }
    public final boolean isCanceled() { return (mFlags & FLAG_CANCELED) != 0; }
    public final boolean isSystem() { return mCode == KEYCODE_BACK || mCode == KEYCODE_HOME || mCode == KEYCODE_MENU; }
    public final boolean isPrintingKey() { return getUnicodeChar() != 0; }
    public final void startTracking() {}
    public final boolean isTracking() { return false; }
    public int getUnicodeChar() { return getUnicodeChar(mMeta); }
    public int getUnicodeChar(int meta) {
        if (mCode >= KEYCODE_A && mCode <= KEYCODE_Z) return ((meta & META_SHIFT_ON) != 0 ? 'A' : 'a') + mCode - KEYCODE_A;
        if (mCode >= KEYCODE_0 && mCode <= KEYCODE_9) return '0' + mCode - KEYCODE_0;
        if (mCode == KEYCODE_SPACE) return ' '; if (mCode == KEYCODE_ENTER) return '\n'; if (mCode == KEYCODE_PERIOD) return '.'; if (mCode == KEYCODE_COMMA) return ',';
        return 0;
    }
    public char getDisplayLabel() { return (char) getUnicodeChar(META_SHIFT_ON); }
    public char getNumber() { return mCode >= KEYCODE_0 && mCode <= KEYCODE_9 ? (char) ('0' + mCode - KEYCODE_0) : 0; }
    public String getCharacters() { return mChars; }
    public char getMatch(char[] chars) { return getKeyCharacterMap().getMatch(mCode, chars, 0); }
    public char getMatch(char[] chars, int meta) { return getKeyCharacterMap().getMatch(mCode, chars, meta); }
    public final boolean hasNoModifiers() { return (mMeta & (META_SHIFT_ON | META_ALT_ON | META_CTRL_ON | META_META_ON)) == 0; }
    public final boolean hasModifiers(int m) { return (mMeta & (META_SHIFT_ON | META_ALT_ON | META_CTRL_ON | META_META_ON)) == m; }
    private static final int MODS = META_SHIFT_ON | META_ALT_ON | META_CTRL_ON | META_META_ON | 0x100000 /* SYM */ | 0x8 /* FUNCTION */;
    /** folds left/right modifier bits into the generic ones and drops lock and unknown bits, as Android does */
    public static int normalizeMetaState(int m) {
        if ((m & (0x40 | 0x80)) != 0) m |= META_SHIFT_ON;            // SHIFT_LEFT / RIGHT
        if ((m & (0x10 | 0x20)) != 0) m |= META_ALT_ON;              // ALT_LEFT / RIGHT
        if ((m & (0x2000 | 0x4000)) != 0) m |= META_CTRL_ON;         // CTRL_LEFT / RIGHT
        if ((m & (0x20000 | 0x40000)) != 0) m |= META_META_ON;       // META_LEFT / RIGHT
        return m & (MODS | 0x40 | 0x80 | 0x10 | 0x20 | 0x2000 | 0x4000 | 0x20000 | 0x40000 | 0x100000 | 0x200000 | 0x400000);
    }
    public static boolean metaStateHasNoModifiers(int m) { return (normalizeMetaState(m) & MODS) == 0; }
    public static boolean metaStateHasModifiers(int m, int mods) { return (normalizeMetaState(m) & MODS) == mods; }
    public static boolean isModifierKey(int code) { return code == KEYCODE_SHIFT_LEFT || code == 60 || code == KEYCODE_ALT_LEFT || code == 58 || code == KEYCODE_CTRL_LEFT || code == 114 || code == 117 || code == 118 || code == 119 || code == 63 || code == 78; }
    public static boolean isGamepadButton(int code) { return code >= KEYCODE_BUTTON_A && code <= 110; }
    public static int getMaxKeyCode() { return 300; }
    public static String keyCodeToString(int code) { return "KEYCODE_" + code; }
    /** as Android: hands the key to the receiver's onKeyDown, onKeyUp or onKeyMultiple */
    public final boolean dispatch(Callback r, DispatcherState s, Object target) {
        if (mAction == ACTION_DOWN) return r.onKeyDown(mCode, this);
        if (mAction == ACTION_UP) { if (s != null) s.handleUpEvent(this); return r.onKeyUp(mCode, this); }
        return r.onKeyMultiple(mCode, mRepeat, this);
    }
    public final boolean dispatch(Callback r) { return dispatch(r, null, null); }
    public static KeyEvent changeAction(KeyEvent e, int action) { KeyEvent k = new KeyEvent(e.mDown, e.mTime, action, e.mCode, e.mRepeat, e.mMeta); k.mFlags = e.mFlags; k.mChars = e.mChars; return k; }
    public static KeyEvent changeFlags(KeyEvent e, int flags) { KeyEvent k = new KeyEvent(e); k.mFlags = flags; return k; }
    public static KeyEvent changeTimeRepeat(KeyEvent e, long time, int repeat) { return new KeyEvent(e, time, repeat); }
}
