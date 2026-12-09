package android.content.res;

import java.util.Locale;

public final class Configuration implements Comparable<Configuration> {
    public static final int ORIENTATION_UNDEFINED = 0, ORIENTATION_PORTRAIT = 1, ORIENTATION_LANDSCAPE = 2;
    public static final int UI_MODE_NIGHT_MASK = 48, UI_MODE_NIGHT_NO = 16, UI_MODE_NIGHT_YES = 32, UI_MODE_NIGHT_UNDEFINED = 0, UI_MODE_TYPE_MASK = 15, UI_MODE_TYPE_NORMAL = 1;
    public static final int SCREENLAYOUT_SIZE_MASK = 15, SCREENLAYOUT_SIZE_SMALL = 1, SCREENLAYOUT_SIZE_NORMAL = 2, SCREENLAYOUT_SIZE_LARGE = 3, SCREENLAYOUT_SIZE_XLARGE = 4, SCREENLAYOUT_LAYOUTDIR_MASK = 192, SCREENLAYOUT_LAYOUTDIR_RTL = 128;
    public static final int KEYBOARD_NOKEYS = 1, KEYBOARDHIDDEN_YES = 2, KEYBOARDHIDDEN_NO = 1, HARDKEYBOARDHIDDEN_YES = 2, NAVIGATION_NONAV = 1, TOUCHSCREEN_FINGER = 3;
    public static final int DENSITY_DPI_UNDEFINED = 0, SCREEN_WIDTH_DP_UNDEFINED = 0, SCREEN_HEIGHT_DP_UNDEFINED = 0, SMALLEST_SCREEN_WIDTH_DP_UNDEFINED = 0;
    public float fontScale = 1;
    public int orientation = ORIENTATION_PORTRAIT, uiMode = UI_MODE_NIGHT_NO | UI_MODE_TYPE_NORMAL, screenLayout = SCREENLAYOUT_SIZE_NORMAL,
            screenWidthDp, screenHeightDp, smallestScreenWidthDp, densityDpi, keyboard = KEYBOARD_NOKEYS, keyboardHidden = KEYBOARDHIDDEN_YES,
            hardKeyboardHidden = HARDKEYBOARDHIDDEN_YES, navigation = NAVIGATION_NONAV, touchscreen = TOUCHSCREEN_FINGER, mcc, mnc;
    public Locale locale = Locale.getDefault();
    public Configuration() {}
    public Configuration(Configuration o) { setTo(o); }
    public void setTo(Configuration o) { fontScale = o.fontScale; orientation = o.orientation; uiMode = o.uiMode; screenLayout = o.screenLayout; screenWidthDp = o.screenWidthDp; screenHeightDp = o.screenHeightDp; smallestScreenWidthDp = o.smallestScreenWidthDp; densityDpi = o.densityDpi; locale = o.locale; }
    public void setToDefaults() {}
    public void setLocale(Locale l) { locale = l; }
    public void setLocales(android.os.LocaleList l) { if (l != null && l.size() > 0) locale = l.get(0); }
    public android.os.LocaleList getLocales() { return new android.os.LocaleList(locale); }
    public void setLayoutDirection(Locale l) {}
    public int getLayoutDirection() { return 0; }
    public boolean isScreenRound() { return false; }
    public boolean isNightModeActive() { return (uiMode & UI_MODE_NIGHT_MASK) == UI_MODE_NIGHT_YES; }
    public boolean isLayoutSizeAtLeast(int size) { return (screenLayout & SCREENLAYOUT_SIZE_MASK) >= size; }
    public int updateFrom(Configuration o) { setTo(o); return 0; }
    public int diff(Configuration o) { return 0; }
    public int compareTo(Configuration o) { return 0; }
    public boolean equals(Configuration o) { return o != null && o.orientation == orientation; }
    public String toString() { return "{orientation=" + orientation + " " + screenWidthDp + "x" + screenHeightDp + "dp}"; }
}
