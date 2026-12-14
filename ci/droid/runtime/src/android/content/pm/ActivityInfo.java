package android.content.pm;

public class ActivityInfo extends ComponentInfo {
    public static final int SCREEN_ORIENTATION_UNSPECIFIED = -1, SCREEN_ORIENTATION_LANDSCAPE = 0, SCREEN_ORIENTATION_PORTRAIT = 1, SCREEN_ORIENTATION_USER = 2,
            SCREEN_ORIENTATION_BEHIND = 3, SCREEN_ORIENTATION_SENSOR = 4, SCREEN_ORIENTATION_NOSENSOR = 5, SCREEN_ORIENTATION_SENSOR_LANDSCAPE = 6,
            SCREEN_ORIENTATION_SENSOR_PORTRAIT = 7, SCREEN_ORIENTATION_REVERSE_LANDSCAPE = 8, SCREEN_ORIENTATION_REVERSE_PORTRAIT = 9,
            SCREEN_ORIENTATION_FULL_SENSOR = 10, SCREEN_ORIENTATION_USER_LANDSCAPE = 11, SCREEN_ORIENTATION_USER_PORTRAIT = 12,
            SCREEN_ORIENTATION_FULL_USER = 13, SCREEN_ORIENTATION_LOCKED = 14;
    public static final int CONFIG_MCC = 1, CONFIG_MNC = 2, CONFIG_LOCALE = 4, CONFIG_TOUCHSCREEN = 8, CONFIG_KEYBOARD = 16, CONFIG_KEYBOARD_HIDDEN = 32,
            CONFIG_NAVIGATION = 64, CONFIG_ORIENTATION = 128, CONFIG_SCREEN_LAYOUT = 256, CONFIG_UI_MODE = 512, CONFIG_SCREEN_SIZE = 1024,
            CONFIG_SMALLEST_SCREEN_SIZE = 2048, CONFIG_DENSITY = 4096, CONFIG_LAYOUT_DIRECTION = 8192, CONFIG_COLOR_MODE = 16384,
            CONFIG_GRAMMATICAL_GENDER = 32768, CONFIG_FONT_WEIGHT_ADJUSTMENT = 0x10000000, CONFIG_FONT_SCALE = 0x40000000;
    /** android:configChanges as the manifest writes it ("orientation|screenSize|uiMode") */
    public static int lab$configChanges(String s) {
        if (s == null) return 0;
        if (s.startsWith("0x")) try { return (int) Long.parseLong(s.substring(2), 16); } catch (NumberFormatException e) { return 0; }
        String[] n = { "mcc", "mnc", "locale", "touchscreen", "keyboard", "keyboardHidden", "navigation", "orientation", "screenLayout", "uiMode",
                "screenSize", "smallestScreenSize", "density", "layoutDirection", "colorMode", "grammaticalGender" };
        int v = 0;
        for (String p : s.split("\\|")) {
            p = p.trim();
            for (int i = 0; i < n.length; i++) if (n[i].equals(p)) v |= 1 << i;
            if ("fontScale".equals(p)) v |= CONFIG_FONT_SCALE;
            if ("fontWeightAdjustment".equals(p)) v |= CONFIG_FONT_WEIGHT_ADJUSTMENT;
        }
        return v;
    }
    public static final int LAUNCH_MULTIPLE = 0, LAUNCH_SINGLE_TOP = 1, LAUNCH_SINGLE_TASK = 2, LAUNCH_SINGLE_INSTANCE = 3;
    public int screenOrientation = SCREEN_ORIENTATION_UNSPECIFIED, launchMode, configChanges, theme, flags, softInputMode;
    public String targetActivity, taskAffinity, parentActivityName, permission;
    public int getThemeResource() { return theme; }
}
