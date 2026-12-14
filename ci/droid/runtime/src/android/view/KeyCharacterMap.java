package android.view;

/** The key map of the iPhone's on-screen keyboard: letters, digits and the usual punctuation, no hardware Back or Menu keys. */
public class KeyCharacterMap implements android.os.Parcelable {
    public static final int BUILT_IN_KEYBOARD = 0, VIRTUAL_KEYBOARD = -1;
    public static final int NUMERIC = 1, PREDICTIVE = 2, ALPHA = 3, FULL = 4, SPECIAL_FUNCTION = 5;
    public static final char HEX_INPUT = '', PICKER_DIALOG_INPUT = '';
    public static final int MODIFIER_BEHAVIOR_CHORDED = 0, MODIFIER_BEHAVIOR_CHORDED_OR_TOGGLED = 1;
    public static final int COMBINING_ACCENT = 0x80000000, COMBINING_ACCENT_MASK = 0x7FFFFFFF;
    private static final KeyCharacterMap VIRTUAL = new KeyCharacterMap();

    public static class UnavailableException extends android.util.AndroidException { public UnavailableException(String m) { super(m); } }
    public static class KeyData { public static final int META_LENGTH = 4; public char displayLabel; public char number; public char[] meta = new char[META_LENGTH]; }

    public static KeyCharacterMap load(int deviceId) { return VIRTUAL; }
    /** Hardware keys: an iPhone has none of Android's (Back, Menu, Home, Search, volume keys belong to the system). */
    public static boolean deviceHasKey(int keyCode) { return false; }
    public static boolean[] deviceHasKeys(int[] keyCodes) { return new boolean[keyCodes == null ? 0 : keyCodes.length]; }
    public static int getDeadChar(int accent, int c) { return 0; }

    public int get(int keyCode, int metaState) { return new KeyEvent(0, 0, KeyEvent.ACTION_DOWN, keyCode, 0, metaState).getUnicodeChar(metaState); }
    public char getDisplayLabel(int keyCode) { char c = (char) get(keyCode, KeyEvent.META_SHIFT_ON); return c; }
    public char getNumber(int keyCode) { return keyCode >= KeyEvent.KEYCODE_0 && keyCode <= KeyEvent.KEYCODE_9 ? (char) ('0' + keyCode - KeyEvent.KEYCODE_0) : 0; }
    public char getMatch(int keyCode, char[] chars) { return getMatch(keyCode, chars, 0); }
    public char getMatch(int keyCode, char[] chars, int metaState) {
        if (chars == null) throw new IllegalArgumentException("chars must not be null.");
        int[] metas = { metaState, metaState | KeyEvent.META_SHIFT_ON };
        for (int m : metas) { char c = (char) get(keyCode, m); for (char x : chars) if (c != 0 && x == c) return c; }
        return 0;
    }
    public boolean getKeyData(int keyCode, KeyData d) { d.displayLabel = getDisplayLabel(keyCode); d.number = getNumber(keyCode); d.meta[0] = (char) get(keyCode, 0); d.meta[1] = (char) get(keyCode, KeyEvent.META_SHIFT_ON); return d.displayLabel != 0; }
    /** The key presses that type these characters, as down and up pairs; null when a character has no key. */
    public KeyEvent[] getEvents(char[] chars) {
        if (chars == null) throw new IllegalArgumentException("chars must not be null.");
        java.util.ArrayList<KeyEvent> out = new java.util.ArrayList<KeyEvent>();
        long now = android.os.SystemClock.uptimeMillis();
        for (char c : chars) {
            int code, meta = 0;
            if (c >= 'a' && c <= 'z') code = KeyEvent.KEYCODE_A + c - 'a';
            else if (c >= 'A' && c <= 'Z') { code = KeyEvent.KEYCODE_A + c - 'A'; meta = KeyEvent.META_SHIFT_ON; }
            else if (c >= '0' && c <= '9') code = KeyEvent.KEYCODE_0 + c - '0';
            else if (c == ' ') code = KeyEvent.KEYCODE_SPACE; else if (c == '\n') code = KeyEvent.KEYCODE_ENTER;
            else if (c == '.') code = KeyEvent.KEYCODE_PERIOD; else if (c == ',') code = KeyEvent.KEYCODE_COMMA;
            else return null;
            out.add(new KeyEvent(now, now, KeyEvent.ACTION_DOWN, code, 0, meta)); out.add(new KeyEvent(now, now, KeyEvent.ACTION_UP, code, 0, meta));
        }
        return out.toArray(new KeyEvent[0]);
    }
    public boolean isPrintingKey(int keyCode) { return get(keyCode, 0) != 0; }
    public int getKeyboardType() { return FULL; }
    public int getModifierBehavior() { return MODIFIER_BEHAVIOR_CHORDED_OR_TOGGLED; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
    public static final android.os.Parcelable.Creator<KeyCharacterMap> CREATOR = new android.os.Parcelable.Creator<KeyCharacterMap>() {
        public KeyCharacterMap createFromParcel(android.os.Parcel p) { return VIRTUAL; }
        public KeyCharacterMap[] newArray(int n) { return new KeyCharacterMap[n]; }
    };
}
