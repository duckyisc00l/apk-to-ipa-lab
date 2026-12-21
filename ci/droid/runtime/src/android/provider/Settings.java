package android.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import java.util.*;

/** Settings: an iPhone has none of Android's system settings, so reads give the values a stock phone ships with and writes stay in this app. */
public final class Settings {
    public static final String AUTHORITY = "settings";
    public static final String ACTION_SETTINGS = "android.settings.SETTINGS";
    public static final String ACTION_APPLICATION_DETAILS_SETTINGS = "android.settings.APPLICATION_DETAILS_SETTINGS";
    public static final String ACTION_APPLICATION_SETTINGS = "android.settings.APPLICATION_SETTINGS";
    public static final String ACTION_APP_NOTIFICATION_SETTINGS = "android.settings.APP_NOTIFICATION_SETTINGS";
    public static final String ACTION_CHANNEL_NOTIFICATION_SETTINGS = "android.settings.CHANNEL_NOTIFICATION_SETTINGS";
    public static final String ACTION_APP_LOCALE_SETTINGS = "android.settings.APP_LOCALE_SETTINGS";
    public static final String ACTION_LOCALE_SETTINGS = "android.settings.LOCALE_SETTINGS";
    public static final String ACTION_WIFI_SETTINGS = "android.settings.WIFI_SETTINGS";
    public static final String ACTION_WIRELESS_SETTINGS = "android.settings.WIRELESS_SETTINGS";
    public static final String ACTION_BLUETOOTH_SETTINGS = "android.settings.BLUETOOTH_SETTINGS";
    public static final String ACTION_LOCATION_SOURCE_SETTINGS = "android.settings.LOCATION_SOURCE_SETTINGS";
    public static final String ACTION_DISPLAY_SETTINGS = "android.settings.DISPLAY_SETTINGS";
    public static final String ACTION_SOUND_SETTINGS = "android.settings.SOUND_SETTINGS";
    public static final String ACTION_DATE_SETTINGS = "android.settings.DATE_SETTINGS";
    public static final String ACTION_SECURITY_SETTINGS = "android.settings.SECURITY_SETTINGS";
    public static final String ACTION_INPUT_METHOD_SETTINGS = "android.settings.INPUT_METHOD_SETTINGS";
    public static final String ACTION_ACCESSIBILITY_SETTINGS = "android.settings.ACCESSIBILITY_SETTINGS";
    public static final String ACTION_INTERNAL_STORAGE_SETTINGS = "android.settings.INTERNAL_STORAGE_SETTINGS";
    public static final String ACTION_MANAGE_OVERLAY_PERMISSION = "android.settings.action.MANAGE_OVERLAY_PERMISSION";
    public static final String ACTION_MANAGE_WRITE_SETTINGS = "android.settings.action.MANAGE_WRITE_SETTINGS";
    public static final String ACTION_MANAGE_UNKNOWN_APP_SOURCES = "android.settings.MANAGE_UNKNOWN_APP_SOURCES";
    public static final String ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION = "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION";
    public static final String ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION = "android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION";
    public static final String ACTION_REQUEST_SCHEDULE_EXACT_ALARM = "android.settings.REQUEST_SCHEDULE_EXACT_ALARM";
    public static final String ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS = "android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS";
    public static final String ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS = "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS";
    public static final String ACTION_NOTIFICATION_LISTENER_SETTINGS = "android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS";
    public static final String ACTION_USAGE_ACCESS_SETTINGS = "android.settings.USAGE_ACCESS_SETTINGS";
    public static final String ACTION_MANAGE_DEFAULT_APPS_SETTINGS = "android.settings.MANAGE_DEFAULT_APPS_SETTINGS";
    public static final String EXTRA_APP_PACKAGE = "android.provider.extra.APP_PACKAGE";
    public static final String EXTRA_CHANNEL_ID = "android.provider.extra.CHANNEL_ID";
    public static final String EXTRA_AUTHORITIES = "authorities";

    public static boolean canDrawOverlays(Context c) { return false; }

    public static class SettingNotFoundException extends android.util.AndroidException {
        public SettingNotFoundException(String msg) { super(msg); }
    }

    /** One settings table: stock values first, then anything this app wrote. */
    static class Table {
        final Map<String, String> v = new HashMap<String, String>();
        synchronized String get(String k) { return v.get(k); }
        synchronized void put(String k, String s) { v.put(k, s); }
        String str(String k) { return get(k); }
        int i(String k, int d) { String s = get(k); if (s == null) return d; try { return Integer.parseInt(s.trim()); } catch (NumberFormatException e) { return d; } }
        int i(String k) throws SettingNotFoundException { String s = get(k); if (s == null) throw new SettingNotFoundException(k); try { return Integer.parseInt(s.trim()); } catch (NumberFormatException e) { throw new SettingNotFoundException(k); } }
        long l(String k, long d) { String s = get(k); if (s == null) return d; try { return Long.parseLong(s.trim()); } catch (NumberFormatException e) { return d; } }
        long l(String k) throws SettingNotFoundException { String s = get(k); if (s == null) throw new SettingNotFoundException(k); try { return Long.parseLong(s.trim()); } catch (NumberFormatException e) { throw new SettingNotFoundException(k); } }
        float f(String k, float d) { String s = get(k); if (s == null) return d; try { return Float.parseFloat(s.trim()); } catch (NumberFormatException e) { return d; } }
        float f(String k) throws SettingNotFoundException { String s = get(k); if (s == null) throw new SettingNotFoundException(k); try { return Float.parseFloat(s.trim()); } catch (NumberFormatException e) { throw new SettingNotFoundException(k); } }
    }

    public static class NameValueTable implements BaseColumns {
        public static final String NAME = "name";
        public static final String VALUE = "value";
        public static Uri getUriFor(Uri uri, String name) { return Uri.withAppendedPath(uri, name); }
    }

    public static final class Global extends NameValueTable {
        public static final Uri CONTENT_URI = Uri.parse("content://settings/global");
        public static final String ADB_ENABLED = "adb_enabled", AIRPLANE_MODE_ON = "airplane_mode_on", ALWAYS_FINISH_ACTIVITIES = "always_finish_activities",
            ANIMATOR_DURATION_SCALE = "animator_duration_scale", AUTO_TIME = "auto_time", AUTO_TIME_ZONE = "auto_time_zone", BLUETOOTH_ON = "bluetooth_on",
            DATA_ROAMING = "data_roaming", DEVELOPMENT_SETTINGS_ENABLED = "development_settings_enabled", DEVICE_NAME = "device_name", DEVICE_PROVISIONED = "device_provisioned",
            STAY_ON_WHILE_PLUGGED_IN = "stay_on_while_plugged_in", TRANSITION_ANIMATION_SCALE = "transition_animation_scale", USB_MASS_STORAGE_ENABLED = "usb_mass_storage_enabled",
            WIFI_ON = "wifi_on", WINDOW_ANIMATION_SCALE = "window_animation_scale", WAIT_FOR_DEBUGGER = "wait_for_debugger", BOOT_COUNT = "boot_count";
        static final Table T = new Table();
        static {
            for (String k : new String[] { ANIMATOR_DURATION_SCALE, TRANSITION_ANIMATION_SCALE, WINDOW_ANIMATION_SCALE }) T.put(k, "1.0");
            for (String k : new String[] { AUTO_TIME, AUTO_TIME_ZONE, DEVICE_PROVISIONED, WIFI_ON }) T.put(k, "1");
            for (String k : new String[] { ADB_ENABLED, AIRPLANE_MODE_ON, ALWAYS_FINISH_ACTIVITIES, BLUETOOTH_ON, DATA_ROAMING, DEVELOPMENT_SETTINGS_ENABLED, STAY_ON_WHILE_PLUGGED_IN, USB_MASS_STORAGE_ENABLED, WAIT_FOR_DEBUGGER }) T.put(k, "0");
            T.put(DEVICE_NAME, "iPhone"); T.put(BOOT_COUNT, "1");
        }
        public static Uri getUriFor(String name) { return getUriFor(CONTENT_URI, name); }
        public static String getString(ContentResolver r, String n) { return T.str(n); }
        public static boolean putString(ContentResolver r, String n, String v) { T.put(n, v); return true; }
        public static int getInt(ContentResolver r, String n, int d) { return T.i(n, d); }
        public static int getInt(ContentResolver r, String n) throws SettingNotFoundException { return T.i(n); }
        public static boolean putInt(ContentResolver r, String n, int v) { T.put(n, String.valueOf(v)); return true; }
        public static long getLong(ContentResolver r, String n, long d) { return T.l(n, d); }
        public static long getLong(ContentResolver r, String n) throws SettingNotFoundException { return T.l(n); }
        public static boolean putLong(ContentResolver r, String n, long v) { T.put(n, String.valueOf(v)); return true; }
        public static float getFloat(ContentResolver r, String n, float d) { return T.f(n, d); }
        public static float getFloat(ContentResolver r, String n) throws SettingNotFoundException { return T.f(n); }
        public static boolean putFloat(ContentResolver r, String n, float v) { T.put(n, String.valueOf(v)); return true; }
    }

    public static final class Secure extends NameValueTable {
        public static final Uri CONTENT_URI = Uri.parse("content://settings/secure");
        public static final String TTS_DEFAULT_RATE = "tts_default_rate", TTS_DEFAULT_PITCH = "tts_default_pitch";
        public static final String ANDROID_ID = "android_id", ACCESSIBILITY_ENABLED = "accessibility_enabled", ENABLED_ACCESSIBILITY_SERVICES = "enabled_accessibility_services",
            DEFAULT_INPUT_METHOD = "default_input_method", ENABLED_INPUT_METHODS = "enabled_input_methods", LOCATION_MODE = "location_mode", SKIP_FIRST_USE_HINTS = "skip_first_use_hints",
            TOUCH_EXPLORATION_ENABLED = "touch_exploration_enabled", ALLOW_MOCK_LOCATION = "mock_location", INSTALL_NON_MARKET_APPS = "install_non_market_apps",
            ADB_ENABLED = Global.ADB_ENABLED, DEVELOPMENT_SETTINGS_ENABLED = Global.DEVELOPMENT_SETTINGS_ENABLED, BLUETOOTH_ON = Global.BLUETOOTH_ON;
        public static final int LOCATION_MODE_OFF = 0, LOCATION_MODE_SENSORS_ONLY = 1, LOCATION_MODE_BATTERY_SAVING = 2, LOCATION_MODE_HIGH_ACCURACY = 3;
        static final Table T = new Table();
        static {
            for (String k : new String[] { ACCESSIBILITY_ENABLED, TOUCH_EXPLORATION_ENABLED, ALLOW_MOCK_LOCATION, INSTALL_NON_MARKET_APPS, SKIP_FIRST_USE_HINTS }) T.put(k, "0");
            T.put(LOCATION_MODE, "3"); T.put(DEFAULT_INPUT_METHOD, "com.apple.keyboard/.Keyboard"); T.put(ENABLED_INPUT_METHODS, "com.apple.keyboard/.Keyboard");
        }
        /** A stable 16-hex-digit id for this app on this phone, as Android 8+ gives each app its own. */
        static synchronized String androidId() {
            String id = T.get(ANDROID_ID);
            if (id != null) return id;
            java.io.File f = null;
            try { android.content.Context c = lab.droid.Droid.app; if (c != null) f = new java.io.File(c.getFilesDir(), ".lab-android-id"); } catch (Throwable t) { }
            if (f != null && f.exists()) { try (java.io.BufferedReader in = new java.io.BufferedReader(new java.io.FileReader(f))) { id = in.readLine(); if (id != null) id = id.trim(); } catch (Throwable t) { } }
            if (id == null || id.length() != 16) {
                id = String.format(Locale.ROOT, "%016x", new java.security.SecureRandom().nextLong());
                if (f != null) { try (java.io.FileWriter w = new java.io.FileWriter(f)) { w.write(id); } catch (Throwable t) { } }
            }
            T.put(ANDROID_ID, id);
            return id;
        }
        public static Uri getUriFor(String name) { return getUriFor(CONTENT_URI, name); }
        public static String getString(ContentResolver r, String n) { if (DEFAULT_INPUT_METHOD.equals(n) || ENABLED_INPUT_METHODS.equals(n)) return lab.droid.Ime.secureSetting(n, T.str(n)); return ANDROID_ID.equals(n) ? androidId() : Global.T.get(n) != null && T.get(n) == null ? Global.T.str(n) : T.str(n); }
        public static boolean putString(ContentResolver r, String n, String v) { T.put(n, v); return true; }
        public static int getInt(ContentResolver r, String n, int d) { return T.get(n) == null ? Global.T.i(n, d) : T.i(n, d); }
        public static int getInt(ContentResolver r, String n) throws SettingNotFoundException { return T.get(n) == null ? Global.T.i(n) : T.i(n); }
        public static boolean putInt(ContentResolver r, String n, int v) { T.put(n, String.valueOf(v)); return true; }
        public static long getLong(ContentResolver r, String n, long d) { return T.l(n, d); }
        public static long getLong(ContentResolver r, String n) throws SettingNotFoundException { return T.l(n); }
        public static boolean putLong(ContentResolver r, String n, long v) { T.put(n, String.valueOf(v)); return true; }
        public static float getFloat(ContentResolver r, String n, float d) { return T.f(n, d); }
        public static float getFloat(ContentResolver r, String n) throws SettingNotFoundException { return T.f(n); }
        public static boolean putFloat(ContentResolver r, String n, float v) { T.put(n, String.valueOf(v)); return true; }
        public static boolean isLocationProviderEnabled(ContentResolver r, String provider) { return true; }
    }

    public static final class System extends NameValueTable {
        public static final Uri CONTENT_URI = Uri.parse("content://settings/system");
        public static final Uri DEFAULT_RINGTONE_URI = Uri.parse("content://settings/system/ringtone");
        public static final Uri DEFAULT_NOTIFICATION_URI = Uri.parse("content://settings/system/notification_sound");
        public static final Uri DEFAULT_ALARM_ALERT_URI = Uri.parse("content://settings/system/alarm_alert");
        public static final String ACCELEROMETER_ROTATION = "accelerometer_rotation", FONT_SCALE = "font_scale", HAPTIC_FEEDBACK_ENABLED = "haptic_feedback_enabled",
            SCREEN_BRIGHTNESS = "screen_brightness", SCREEN_BRIGHTNESS_MODE = "screen_brightness_mode", SCREEN_OFF_TIMEOUT = "screen_off_timeout",
            SOUND_EFFECTS_ENABLED = "sound_effects_enabled", TIME_12_24 = "time_12_24", DATE_FORMAT = "date_format", VIBRATE_WHEN_RINGING = "vibrate_when_ringing",
            TEXT_SHOW_PASSWORD = "show_password", USER_ROTATION = "user_rotation", RINGTONE = "ringtone", NOTIFICATION_SOUND = "notification_sound", ALARM_ALERT = "alarm_alert",
            AIRPLANE_MODE_ON = Global.AIRPLANE_MODE_ON, AUTO_TIME = Global.AUTO_TIME, ANIMATOR_DURATION_SCALE = Global.ANIMATOR_DURATION_SCALE,
            TRANSITION_ANIMATION_SCALE = Global.TRANSITION_ANIMATION_SCALE, WINDOW_ANIMATION_SCALE = Global.WINDOW_ANIMATION_SCALE;
        public static final int SCREEN_BRIGHTNESS_MODE_MANUAL = 0, SCREEN_BRIGHTNESS_MODE_AUTOMATIC = 1;
        static final Table T = new Table();
        static {
            for (String k : new String[] { ACCELEROMETER_ROTATION, HAPTIC_FEEDBACK_ENABLED, SOUND_EFFECTS_ENABLED, TEXT_SHOW_PASSWORD, SCREEN_BRIGHTNESS_MODE }) T.put(k, "1");
            T.put(FONT_SCALE, "1.0"); T.put(SCREEN_BRIGHTNESS, "128"); T.put(SCREEN_OFF_TIMEOUT, "30000"); T.put(USER_ROTATION, "0"); T.put(VIBRATE_WHEN_RINGING, "0");
            T.put(RINGTONE, DEFAULT_RINGTONE_URI.toString()); T.put(NOTIFICATION_SOUND, DEFAULT_NOTIFICATION_URI.toString()); T.put(ALARM_ALERT, DEFAULT_ALARM_ALERT_URI.toString());
        }
        public static boolean canWrite(Context c) { return false; }
        public static Uri getUriFor(String name) { return getUriFor(CONTENT_URI, name); }
        public static String getString(ContentResolver r, String n) {
            if (TIME_12_24.equals(n) && T.get(n) == null) { try { return android.text.format.DateFormat.is24HourFormat(lab.droid.Droid.app) ? "24" : "12"; } catch (Throwable t) { return null; } }
            return T.get(n) == null ? Global.T.str(n) : T.str(n);
        }
        public static boolean putString(ContentResolver r, String n, String v) { T.put(n, v); return true; }
        public static int getInt(ContentResolver r, String n, int d) { return T.get(n) == null ? Global.T.i(n, d) : T.i(n, d); }
        public static int getInt(ContentResolver r, String n) throws SettingNotFoundException { return T.get(n) == null ? Global.T.i(n) : T.i(n); }
        public static boolean putInt(ContentResolver r, String n, int v) { T.put(n, String.valueOf(v)); return true; }
        public static long getLong(ContentResolver r, String n, long d) { return T.l(n, d); }
        public static long getLong(ContentResolver r, String n) throws SettingNotFoundException { return T.l(n); }
        public static boolean putLong(ContentResolver r, String n, long v) { T.put(n, String.valueOf(v)); return true; }
        public static float getFloat(ContentResolver r, String n, float d) { return T.get(n) == null ? Global.T.f(n, d) : T.f(n, d); }
        public static float getFloat(ContentResolver r, String n) throws SettingNotFoundException { return T.get(n) == null ? Global.T.f(n) : T.f(n); }
        public static boolean putFloat(ContentResolver r, String n, float v) { T.put(n, String.valueOf(v)); return true; }
        public static void getConfiguration(ContentResolver r, android.content.res.Configuration c) { c.fontScale = getFloat(r, FONT_SCALE, 1f); }
    }
}
