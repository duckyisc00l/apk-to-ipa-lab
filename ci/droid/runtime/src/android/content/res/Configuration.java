package android.content.res;

import java.util.Locale;

public final class Configuration implements Comparable<Configuration> {
    public static final android.os.Parcelable.Creator<Configuration> CREATOR = new android.os.Parcel.lab$Ref<Configuration>(Configuration.class);
    public static final int ORIENTATION_UNDEFINED = 0, ORIENTATION_PORTRAIT = 1, ORIENTATION_LANDSCAPE = 2;
    public static final int UI_MODE_NIGHT_MASK = 48, UI_MODE_NIGHT_NO = 16, UI_MODE_NIGHT_YES = 32, UI_MODE_NIGHT_UNDEFINED = 0, UI_MODE_TYPE_MASK = 15, UI_MODE_TYPE_NORMAL = 1;
    public static final int SCREENLAYOUT_SIZE_MASK = 15, SCREENLAYOUT_SIZE_SMALL = 1, SCREENLAYOUT_SIZE_NORMAL = 2, SCREENLAYOUT_SIZE_LARGE = 3, SCREENLAYOUT_SIZE_XLARGE = 4, SCREENLAYOUT_LAYOUTDIR_MASK = 192, SCREENLAYOUT_LAYOUTDIR_RTL = 128;
    public static final int KEYBOARD_NOKEYS = 1, KEYBOARDHIDDEN_YES = 2, KEYBOARDHIDDEN_NO = 1, HARDKEYBOARDHIDDEN_YES = 2, NAVIGATION_NONAV = 1, TOUCHSCREEN_FINGER = 3;
    public static final int DENSITY_DPI_UNDEFINED = 0, SCREEN_WIDTH_DP_UNDEFINED = 0, SCREEN_HEIGHT_DP_UNDEFINED = 0, SMALLEST_SCREEN_WIDTH_DP_UNDEFINED = 0;
    public float fontScale = 1;
    public int orientation = ORIENTATION_PORTRAIT, uiMode = UI_MODE_NIGHT_NO | UI_MODE_TYPE_NORMAL, screenLayout = SCREENLAYOUT_SIZE_NORMAL,
            screenWidthDp, screenHeightDp, smallestScreenWidthDp, densityDpi, keyboard = KEYBOARD_NOKEYS, keyboardHidden = KEYBOARDHIDDEN_YES,
            hardKeyboardHidden = HARDKEYBOARDHIDDEN_YES, navigation = NAVIGATION_NONAV, touchscreen = TOUCHSCREEN_FINGER, mcc, mnc,
            navigationHidden = 2, colorMode = 5, fontWeightAdjustment;
    public Locale locale = Locale.getDefault();
    public Configuration() {}
    public Configuration(Configuration o) { setTo(o); }
    public void setTo(Configuration o) { fontScale = o.fontScale; orientation = o.orientation; uiMode = o.uiMode; screenLayout = o.screenLayout; screenWidthDp = o.screenWidthDp; screenHeightDp = o.screenHeightDp; smallestScreenWidthDp = o.smallestScreenWidthDp; densityDpi = o.densityDpi; locale = o.locale; keyboard = o.keyboard; keyboardHidden = o.keyboardHidden; hardKeyboardHidden = o.hardKeyboardHidden; navigation = o.navigation; touchscreen = o.touchscreen; mcc = o.mcc; mnc = o.mnc; navigationHidden = o.navigationHidden; colorMode = o.colorMode; fontWeightAdjustment = o.fontWeightAdjustment; }
    public void setToDefaults() {}
    public void setLocale(Locale l) { locale = l; }
    public void setLocales(android.os.LocaleList l) { if (l != null && l.size() > 0) locale = l.get(0); }
    public android.os.LocaleList getLocales() { return new android.os.LocaleList(locale); }
    public void setLayoutDirection(Locale l) {}
    public int getLayoutDirection() { return (screenLayout & SCREENLAYOUT_LAYOUTDIR_MASK) == SCREENLAYOUT_LAYOUTDIR_RTL ? 1 : 0; }
    public boolean isScreenWideColorGamut() { return (colorMode & 3) == 2; }
    public boolean isScreenHdr() { return (colorMode & 12) == 8; }
    public boolean isScreenRound() { return false; }
    public boolean isNightModeActive() { return (uiMode & UI_MODE_NIGHT_MASK) == UI_MODE_NIGHT_YES; }
    public boolean isLayoutSizeAtLeast(int size) { return (screenLayout & SCREENLAYOUT_SIZE_MASK) >= size; }
    public int updateFrom(Configuration o) { int d = diff(o); setTo(o); return d; }
    /** Android's ActivityInfo.CONFIG_* bits for what differs (apps and AppCompat use it to notice dark mode, font size, rotation) */
    public int diff(Configuration o) {
        if (o == null) return 0xffffffff;
        int d = 0;
        if (o.mcc != mcc) d |= 1; if (o.mnc != mnc) d |= 2;
        if (o.locale == null ? locale != null : !o.locale.equals(locale)) d |= 4 | 0x2000;
        if (o.touchscreen != touchscreen) d |= 8; if (o.keyboard != keyboard) d |= 0x10;
        if (o.keyboardHidden != keyboardHidden || o.hardKeyboardHidden != hardKeyboardHidden) d |= 0x20;
        if (o.navigation != navigation || o.navigationHidden != navigationHidden) d |= 0x40;
        if (o.orientation != orientation) d |= 0x80;
        if ((o.screenLayout & ~SCREENLAYOUT_LAYOUTDIR_MASK) != (screenLayout & ~SCREENLAYOUT_LAYOUTDIR_MASK)) d |= 0x100;
        if ((o.screenLayout & SCREENLAYOUT_LAYOUTDIR_MASK) != (screenLayout & SCREENLAYOUT_LAYOUTDIR_MASK)) d |= 0x2000;
        if (o.uiMode != uiMode) d |= 0x200;
        if (o.screenWidthDp != screenWidthDp || o.screenHeightDp != screenHeightDp) d |= 0x400;
        if (o.smallestScreenWidthDp != smallestScreenWidthDp) d |= 0x800;
        if (o.densityDpi != densityDpi) d |= 0x1000;
        if (o.colorMode != colorMode) d |= 0x4000;
        if (o.fontWeightAdjustment != fontWeightAdjustment) d |= 0x10000000;
        if (o.fontScale != fontScale) d |= 0x40000000;
        return d;
    }
    public static boolean needNewResources(int configChanges, int interestingChanges) { return (configChanges & (interestingChanges | 0x40000000)) != 0; }
    public int compareTo(Configuration o) {
        if (o == null) return 1;
        int c = Float.compare(fontScale, o.fontScale); if (c != 0) return c;
        int[] a = { orientation, uiMode, screenLayout, screenWidthDp, screenHeightDp, smallestScreenWidthDp, densityDpi, colorMode, fontWeightAdjustment, mcc, mnc };
        int[] b = { o.orientation, o.uiMode, o.screenLayout, o.screenWidthDp, o.screenHeightDp, o.smallestScreenWidthDp, o.densityDpi, o.colorMode, o.fontWeightAdjustment, o.mcc, o.mnc };
        for (int i = 0; i < a.length; i++) if (a[i] != b[i]) return a[i] < b[i] ? -1 : 1;
        return String.valueOf(locale).compareTo(String.valueOf(o.locale));
    }
    public boolean equals(Configuration o) { return o != null && compareTo(o) == 0; }
    @Override public boolean equals(Object o) { return o instanceof Configuration && equals((Configuration) o); }
    @Override public int hashCode() { return java.util.Arrays.hashCode(new int[] { Float.floatToIntBits(fontScale), orientation, uiMode, screenLayout, screenWidthDp, screenHeightDp, smallestScreenWidthDp, densityDpi, colorMode, fontWeightAdjustment, String.valueOf(locale).hashCode() }); }
    public String toString() { return "{orientation=" + orientation + " " + screenWidthDp + "x" + screenHeightDp + "dp}"; }
}
