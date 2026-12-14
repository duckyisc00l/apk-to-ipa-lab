package android.view;

/** One built-in full keyboard map, which is what iPhone hardware and software keyboards look like to an app. */
public class KeyCharacterMap implements android.os.Parcelable {
    public static final int BUILT_IN_KEYBOARD = 0, VIRTUAL_KEYBOARD = -1;
    public static final int NUMERIC = 1, PREDICTIVE = 2, ALPHA = 3, FULL = 4, SPECIAL_FUNCTION = 5;
    public static final int MODIFIER_BEHAVIOR_CHORDED = 0, MODIFIER_BEHAVIOR_CHORDED_OR_TOGGLED = 1;
    public static final int COMBINING_ACCENT = 0x80000000, COMBINING_ACCENT_MASK = 0x7FFFFFFF;
    public static final char HEX_INPUT = '', PICKER_DIALOG_INPUT = '';
    public static final android.os.Parcelable.Creator<KeyCharacterMap> CREATOR = new android.os.Parcelable.Creator<KeyCharacterMap>() {
        public KeyCharacterMap createFromParcel(android.os.Parcel p) { return MAP; }
        public KeyCharacterMap[] newArray(int n) { return new KeyCharacterMap[n]; }
    };
    private static final KeyCharacterMap MAP = new KeyCharacterMap();
    public static class KeyData { public static final int META_LENGTH = 4; public char displayLabel, number; public char[] meta = new char[META_LENGTH]; }
    public static class UnavailableException extends android.util.AndroidRuntimeException { public UnavailableException(String m) { super(m); } }

    private KeyCharacterMap() {}
    public static KeyCharacterMap load(int deviceId) { return MAP; }
    public int getKeyboardType() { return FULL; }
    public int getModifierBehavior() { return MODIFIER_BEHAVIOR_CHORDED_OR_TOGGLED; }
    public boolean isPrintingKey(int code) { return get(code, 0) != 0; }
    public int get(int code, int meta) { return new KeyEvent(0, 0, KeyEvent.ACTION_DOWN, code, 0, meta).getUnicodeChar(meta); }
    public char getDisplayLabel(int code) { return (char) get(code, KeyEvent.META_SHIFT_ON); }
    public char getNumber(int code) { return code >= KeyEvent.KEYCODE_0 && code <= KeyEvent.KEYCODE_9 ? (char) ('0' + code - KeyEvent.KEYCODE_0) : 0; }
    public char getMatch(int code, char[] chars) { return getMatch(code, chars, 0); }
    public char getMatch(int code, char[] chars, int meta) {
        if (chars == null) throw new IllegalArgumentException("chars must not be null");
        int[] metas = {meta, meta | KeyEvent.META_SHIFT_ON};
        for (int m : metas) { char c = (char) get(code, m); for (char x : chars) if (x == c && c != 0) return c; }
        return 0;
    }
    @Deprecated public boolean getKeyData(int code, KeyData r) { r.displayLabel = getDisplayLabel(code); r.number = getNumber(code); r.meta[0] = (char) get(code, 0); r.meta[1] = (char) get(code, KeyEvent.META_SHIFT_ON); return r.displayLabel != 0; }
    public KeyEvent[] getEvents(char[] chars) {
        if (chars == null) throw new IllegalArgumentException("chars must not be null");
        java.util.ArrayList<KeyEvent> out = new java.util.ArrayList<>();
        long t = android.os.SystemClock.uptimeMillis();
        for (char c : chars) {
            int code = 0, meta = 0;
            if (c >= 'a' && c <= 'z') code = KeyEvent.KEYCODE_A + c - 'a';
            else if (c >= 'A' && c <= 'Z') { code = KeyEvent.KEYCODE_A + c - 'A'; meta = KeyEvent.META_SHIFT_ON; }
            else if (c >= '0' && c <= '9') code = KeyEvent.KEYCODE_0 + c - '0';
            else if (c == ' ') code = KeyEvent.KEYCODE_SPACE; else if (c == '\n') code = KeyEvent.KEYCODE_ENTER;
            else if (c == '.') code = KeyEvent.KEYCODE_PERIOD; else if (c == ',') code = KeyEvent.KEYCODE_COMMA;
            else return null;
            out.add(new KeyEvent(t, t, KeyEvent.ACTION_DOWN, code, 0, meta));
            out.add(new KeyEvent(t, t, KeyEvent.ACTION_UP, code, 0, meta));
        }
        return out.toArray(new KeyEvent[0]);
    }
    public static int getDeadChar(int accent, int c) { return 0; }
    public static boolean deviceHasKey(int code) { return code != 0; }
    public static boolean[] deviceHasKeys(int[] codes) { boolean[] r = new boolean[codes.length]; for (int i = 0; i < codes.length; i++) r[i] = codes[i] != 0; return r; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
