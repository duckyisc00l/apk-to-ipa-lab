package android.provider;

import android.content.ContentResolver;
import android.net.Uri;

/**
 * Device settings. Apps read a few (animation scales, 24-hour clock, device name, ANDROID_ID); answers are the iPhone's
 * defaults, and what an app writes is kept for the run. The Settings screens an ACTION_ opens don't exist on iPhone.
 */
public final class Settings {
    public static final String AUTHORITY = "settings";
    public static final String ACTION_SETTINGS = "android.settings.SETTINGS", ACTION_APPLICATION_DETAILS_SETTINGS = "android.settings.APPLICATION_DETAILS_SETTINGS",
        ACTION_APP_NOTIFICATION_SETTINGS = "android.settings.APP_NOTIFICATION_SETTINGS", ACTION_CHANNEL_NOTIFICATION_SETTINGS = "android.settings.CHANNEL_NOTIFICATION_SETTINGS",
        ACTION_WIFI_SETTINGS = "android.settings.WIFI_SETTINGS", ACTION_LOCATION_SOURCE_SETTINGS = "android.settings.LOCATION_SOURCE_SETTINGS",
        ACTION_MANAGE_OVERLAY_PERMISSION = "android.settings.action.MANAGE_OVERLAY_PERMISSION", ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS = "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS",
        ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS = "android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS", ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION = "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION",
        ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION = "android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION", ACTION_REQUEST_SCHEDULE_EXACT_ALARM = "android.settings.REQUEST_SCHEDULE_EXACT_ALARM",
        ACTION_APP_LOCALE_SETTINGS = "android.settings.APP_LOCALE_SETTINGS", ACTION_MANAGE_UNKNOWN_APP_SOURCES = "android.settings.MANAGE_UNKNOWN_APP_SOURCES",
        ACTION_DATE_SETTINGS = "android.settings.DATE_SETTINGS", ACTION_SOUND_SETTINGS = "android.settings.SOUND_SETTINGS", ACTION_DISPLAY_SETTINGS = "android.settings.DISPLAY_SETTINGS",
        EXTRA_APP_PACKAGE = "android.provider.extra.APP_PACKAGE", EXTRA_CHANNEL_ID = "android.provider.extra.CHANNEL_ID";
    public static boolean canDrawOverlays(android.content.Context c) { return false; }
    public static boolean canWrite(android.content.Context c) { return false; }

    static final java.util.Map<String, String> kept = new java.util.concurrent.ConcurrentHashMap<String, String>();
    static String read(String table, String name) {
        String v = kept.get(table + "/" + name); if (v != null) return v;
        if (name == null) return null;
        switch (name) {
            case "animator_duration_scale": case "transition_animation_scale": case "window_animation_scale": case "font_scale": return "1.0";
            case "time_12_24": return null;            // follow the locale
            case "always_finish_activities": case "airplane_mode_on": case "adb_enabled": case "development_settings_enabled": case "accessibility_enabled": return "0";
            case "auto_time": case "auto_time_zone": case "haptic_feedback_enabled": case "sound_effects_enabled": return "1";
            case "device_name": case "bluetooth_name": return "iPhone";
            case "android_id": return lab.droid.Droid.res == null ? "0" : Long.toHexString(lab.droid.Droid.res.pkg.hashCode() & 0xffffffffL | 0x1000000000L);
            case "screen_brightness": return "128";
            case "screen_off_timeout": return "30000";
            default: return null;
        }
    }
    static float f(String t, String n) throws SettingNotFoundException { String v = read(t, n); if (v == null) throw new SettingNotFoundException(n); try { return Float.parseFloat(v); } catch (NumberFormatException e) { throw new SettingNotFoundException(n); } }
    static float f(String t, String n, float def) { try { return f(t, n); } catch (SettingNotFoundException e) { return def; } }

    public static class SettingNotFoundException extends android.util.AndroidException { public SettingNotFoundException(String msg) { super(msg); } }

    public static class NameValueTable implements BaseColumns { public static final String NAME = "name", VALUE = "value"; }

    public static final class System extends NameValueTable {
        public static final Uri CONTENT_URI = Uri.parse("content://settings/system"), DEFAULT_RINGTONE_URI = Uri.parse("content://settings/system/ringtone"),
            DEFAULT_NOTIFICATION_URI = Uri.parse("content://settings/system/notification_sound"), DEFAULT_ALARM_ALERT_URI = Uri.parse("content://settings/system/alarm_alert");
        public static final String TIME_12_24 = "time_12_24", FONT_SCALE = "font_scale", SCREEN_BRIGHTNESS = "screen_brightness", SCREEN_OFF_TIMEOUT = "screen_off_timeout",
            ACCELEROMETER_ROTATION = "accelerometer_rotation", HAPTIC_FEEDBACK_ENABLED = "haptic_feedback_enabled", SOUND_EFFECTS_ENABLED = "sound_effects_enabled";
        public static String getString(ContentResolver r, String name) { return read("system", name); }
        public static boolean putString(ContentResolver r, String name, String v) { kept.put("system/" + name, v); return true; }
        public static int getInt(ContentResolver r, String name, int def) { return (int) f("system", name, def); }
        public static int getInt(ContentResolver r, String name) throws SettingNotFoundException { return (int) f("system", name); }
        public static long getLong(ContentResolver r, String name, long def) { return (long) f("system", name, def); }
        public static float getFloat(ContentResolver r, String name, float def) { return f("system", name, def); }
        public static float getFloat(ContentResolver r, String name) throws SettingNotFoundException { return f("system", name); }
        public static boolean putInt(ContentResolver r, String name, int v) { return putString(r, name, String.valueOf(v)); }
        public static boolean putFloat(ContentResolver r, String name, float v) { return putString(r, name, String.valueOf(v)); }
        public static Uri getUriFor(String name) { return Uri.parse("content://settings/system/" + name); }
    }
    public static final class Global extends NameValueTable {
        public static final Uri CONTENT_URI = Uri.parse("content://settings/global");
        public static final String ANIMATOR_DURATION_SCALE = "animator_duration_scale", TRANSITION_ANIMATION_SCALE = "transition_animation_scale", WINDOW_ANIMATION_SCALE = "window_animation_scale",
            AIRPLANE_MODE_ON = "airplane_mode_on", ADB_ENABLED = "adb_enabled", DEVELOPMENT_SETTINGS_ENABLED = "development_settings_enabled", AUTO_TIME = "auto_time", AUTO_TIME_ZONE = "auto_time_zone",
            DEVICE_NAME = "device_name", ALWAYS_FINISH_ACTIVITIES = "always_finish_activities", DATA_ROAMING = "data_roaming", WIFI_ON = "wifi_on", BLUETOOTH_ON = "bluetooth_on";
        public static String getString(ContentResolver r, String name) { return read("global", name); }
        public static boolean putString(ContentResolver r, String name, String v) { kept.put("global/" + name, v); return true; }
        public static int getInt(ContentResolver r, String name, int def) { return (int) f("global", name, def); }
        public static int getInt(ContentResolver r, String name) throws SettingNotFoundException { return (int) f("global", name); }
        public static long getLong(ContentResolver r, String name, long def) { return (long) f("global", name, def); }
        public static long getLong(ContentResolver r, String name) throws SettingNotFoundException { return (long) f("global", name); }
        public static float getFloat(ContentResolver r, String name, float def) { return f("global", name, def); }
        public static float getFloat(ContentResolver r, String name) throws SettingNotFoundException { return f("global", name); }
        public static boolean putInt(ContentResolver r, String name, int v) { return putString(r, name, String.valueOf(v)); }
        public static Uri getUriFor(String name) { return Uri.parse("content://settings/global/" + name); }
    }
    public static final class Secure extends NameValueTable {
        public static final Uri CONTENT_URI = Uri.parse("content://settings/secure");
        public static final String ANDROID_ID = "android_id", ACCESSIBILITY_ENABLED = "accessibility_enabled", DEFAULT_INPUT_METHOD = "default_input_method",
            ENABLED_ACCESSIBILITY_SERVICES = "enabled_accessibility_services", LOCATION_MODE = "location_mode", TTS_DEFAULT_RATE = "tts_default_rate", TTS_DEFAULT_PITCH = "tts_default_pitch",
            ALLOW_MOCK_LOCATION = "mock_location", INSTALL_NON_MARKET_APPS = "install_non_market_apps";
        public static final int LOCATION_MODE_OFF = 0, LOCATION_MODE_HIGH_ACCURACY = 3;
        public static String getString(ContentResolver r, String name) { return read("secure", name); }
        public static boolean putString(ContentResolver r, String name, String v) { kept.put("secure/" + name, v); return true; }
        public static int getInt(ContentResolver r, String name, int def) { return (int) f("secure", name, def); }
        public static int getInt(ContentResolver r, String name) throws SettingNotFoundException { return (int) f("secure", name); }
        public static long getLong(ContentResolver r, String name, long def) { return (long) f("secure", name, def); }
        public static float getFloat(ContentResolver r, String name, float def) { return f("secure", name, def); }
        public static boolean putInt(ContentResolver r, String name, int v) { return putString(r, name, String.valueOf(v)); }
        public static Uri getUriFor(String name) { return Uri.parse("content://settings/secure/" + name); }
    }
}
