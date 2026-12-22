package android.content;

import android.content.pm.*;
import android.content.res.*;
import android.graphics.drawable.Drawable;
import android.os.*;
import android.util.AttributeSet;
import java.io.*;
import lab.droid.*;

/** The app's view of the system. Every method works on the Android-lite runtime; ContextWrapper and Activity inherit them. */
public abstract class Context {
    public static final int MODE_PRIVATE = 0, MODE_WORLD_READABLE = 1, MODE_WORLD_WRITEABLE = 2, MODE_APPEND = 32768, MODE_MULTI_PROCESS = 4,
            BIND_AUTO_CREATE = 1, CONTEXT_IGNORE_SECURITY = 2, CONTEXT_INCLUDE_CODE = 1, RECEIVER_EXPORTED = 2, RECEIVER_NOT_EXPORTED = 4;
    public static final String LAYOUT_INFLATER_SERVICE = "layout_inflater", INPUT_METHOD_SERVICE = "input_method", VIBRATOR_SERVICE = "vibrator",
            WINDOW_SERVICE = "window", CONNECTIVITY_SERVICE = "connectivity", AUDIO_SERVICE = "audio", CLIPBOARD_SERVICE = "clipboard",
            NOTIFICATION_SERVICE = "notification", ALARM_SERVICE = "alarm", LOCATION_SERVICE = "location", SENSOR_SERVICE = "sensor",
            POWER_SERVICE = "power", ACTIVITY_SERVICE = "activity", KEYGUARD_SERVICE = "keyguard", TELEPHONY_SERVICE = "phone",
            WIFI_SERVICE = "wifi", DISPLAY_SERVICE = "display", STORAGE_SERVICE = "storage", DOWNLOAD_SERVICE = "download",
            ACCESSIBILITY_SERVICE = "accessibility", UI_MODE_SERVICE = "uimode", VIBRATOR_MANAGER_SERVICE = "vibrator_manager",
            JOB_SCHEDULER_SERVICE = "jobscheduler", CAMERA_SERVICE = "camera", USER_SERVICE = "user", APP_OPS_SERVICE = "appops",
            SEARCH_SERVICE = "search", MEDIA_SESSION_SERVICE = "media_session", BATTERY_SERVICE = "batterymanager", SHORTCUT_SERVICE = "shortcut", USB_SERVICE = "usb", ACCOUNT_SERVICE = "account", LOCALE_SERVICE = "locale",
            WALLPAPER_SERVICE = "wallpaper", NSD_SERVICE = "servicediscovery", BLUETOOTH_SERVICE = "bluetooth", INPUT_SERVICE = "input",
            NFC_SERVICE = "nfc", CAPTIONING_SERVICE = "captioning", MEDIA_ROUTER_SERVICE = "media_router", TEXT_SERVICES_MANAGER_SERVICE = "textservices",
            TELECOM_SERVICE = "telecom", APPWIDGET_SERVICE = "appwidget", LAUNCHER_APPS_SERVICE = "launcherapps", USAGE_STATS_SERVICE = "usagestats",
            BIOMETRIC_SERVICE = "biometric", FINGERPRINT_SERVICE = "fingerprint", DEVICE_POLICY_SERVICE = "device_policy", ROLE_SERVICE = "role",
            RESTRICTIONS_SERVICE = "restrictions", STORAGE_STATS_SERVICE = "storagestats", AUTOFILL_MANAGER_SERVICE = "autofill", PRINT_SERVICE = "print",
            MEDIA_PROJECTION_SERVICE = "media_projection", CONSUMER_IR_SERVICE = "consumer_ir", TELEPHONY_SUBSCRIPTION_SERVICE = "telephony_subscription_service", CREDENTIAL_SERVICE = "credential",
            COMPANION_DEVICE_SERVICE = "companiondevice", MIDI_SERVICE = "midi", HARDWARE_PROPERTIES_SERVICE = "hardware_properties", GAME_SERVICE = "game",
            DROPBOX_SERVICE = "dropbox", NETWORK_STATS_SERVICE = "netstats", MEDIA_METRICS_SERVICE = "media_metrics", CARRIER_CONFIG_SERVICE = "carrier_config",
            EUICC_SERVICE = "euicc";

    private static Resources sResources;
    private Resources.Theme mTheme;

    public Resources getResources() { Resources own = lab$ownResources(); if (own != null) return own; if (sResources == null) sResources = new Resources(); return sResources; }
    /** lab: resources with a configuration of this context's own (applyOverrideConfiguration, createConfigurationContext),
     *  which wrappers around it see too, as Android's wrappers answer from their base */
    Resources lab$ownRes;
    final Resources lab$ownResources() {
        Context c = this;
        for (int i = 0; c != null && i < 32; i++) {
            if (c.lab$ownRes != null) return c.lab$ownRes;
            c = c instanceof ContextWrapper ? ((ContextWrapper) c).mBase : null;
        }
        return null;
    }
    /** derives from the resources this context's chain holds, never from a virtual getResources: AppCompat's wrapper calls
     *  createConfigurationContext from inside its own getResources */
    public final void lab$overrideConfiguration(android.content.res.Configuration c) { Resources b = lab$ownResources(); if (b == null) { if (sResources == null) sResources = new Resources(); b = sResources; } lab$ownRes = c == null ? null : b.lab$withOverride(c); }
    public final String getString(int resId) { return getResources().getString(resId); }
    public final String getString(int resId, Object... args) { return getResources().getString(resId, args); }
    public final CharSequence getText(int resId) { return getResources().getText(resId); }
    public final int getColor(int id) { return getResources().getColor(id, getTheme()); }
    public final ColorStateList getColorStateList(int id) { return getResources().getColorStateList(id, getTheme()); }
    public final Drawable getDrawable(int id) { return getResources().getDrawable(id, getTheme()); }
    public Resources.Theme getTheme() { if (mTheme == null) { mTheme = getResources().newTheme(); } return mTheme; }
    public void setTheme(int resid) { getTheme().lab$style = Droid.res.name(resid) == null ? null : Droid.res.name(resid)[1]; }
    public final TypedArray obtainStyledAttributes(int[] attrs) { return getTheme().obtainStyledAttributes(attrs); }
    public final TypedArray obtainStyledAttributes(int resid, int[] attrs) { return getTheme().obtainStyledAttributes(resid, attrs); }
    public final TypedArray obtainStyledAttributes(AttributeSet set, int[] attrs) { return getTheme().obtainStyledAttributes(set, attrs, 0, 0); }
    public final TypedArray obtainStyledAttributes(AttributeSet set, int[] attrs, int defStyleAttr, int defStyleRes) { return getTheme().obtainStyledAttributes(set, attrs, defStyleAttr, defStyleRes); }
    public AssetManager getAssets() { return getResources().getAssets(); }
    public String getPackageName() { return Droid.res.pkg; }
    public String getOpPackageName() { return getPackageName(); }
    public String getAttributionTag() { return null; }
    public String getPackageCodePath() { return Droid.apkPath(); }
    public String getPackageResourcePath() { return Droid.apkPath(); }
    /** callbacks live on the Application, as on Android */
    public void registerComponentCallbacks(ComponentCallbacks cb) { android.app.Application a = Droid.app; if (a != null && a != this) a.registerComponentCallbacks(cb); }
    public void unregisterComponentCallbacks(ComponentCallbacks cb) { android.app.Application a = Droid.app; if (a != null && a != this) a.unregisterComponentCallbacks(cb); }
    /** activities (and contexts made from them) can show UI; the Application cannot */
    public boolean isUiContext() { Context c = this; while (c instanceof ContextWrapper) { if (c instanceof android.app.Activity) return true; Context b = ((ContextWrapper) c).getBaseContext(); if (b == c) break; c = b; } return c instanceof android.app.Activity; }
    public Context getApplicationContext() { return Droid.app; }
    // one shared object, as on Android: views ask for it while measuring (right-to-left support, target SDK)
    private static volatile ApplicationInfo sAppInfo;
    public ApplicationInfo getApplicationInfo() { ApplicationInfo a = sAppInfo; if (a == null) sAppInfo = a = getPackageManager().lab$appInfo(); return a; }
    public PackageManager getPackageManager() { return PackageManager.lab$get(); }
    public ContentResolver getContentResolver() { return ContentResolver.lab$get(); }
    public AttributionSource getAttributionSource() { return new AttributionSource(android.os.Process.myUid(), getPackageName(), getAttributionTag()); }
    public Looper getMainLooper() { return Looper.getMainLooper(); }
    public ClassLoader getClassLoader() { return dalvik.system.PathClassLoader.app(); }   // an Android loader, as apps cast it so (GameActivity)
    public java.util.concurrent.Executor getMainExecutor() { return new java.util.concurrent.Executor() { public void execute(Runnable r) { Droid.be.post(r, 0); } }; }
    public boolean isRestricted() { return false; }
    public boolean isDeviceProtectedStorage() { return false; }
    public Context createDeviceProtectedStorageContext() { return this; }
    /** a context over the same resources (configurations aren't swapped here). Not `this`: AppCompat asks the returned
     *  context for its resources from inside its own getResources(), which looped until the stack overflowed. */
    public Context createConfigurationContext(Configuration c) { ContextWrapper w = new ContextWrapper(this); w.lab$overrideConfiguration(c); return w; }
    public Context createPackageContext(String pkg, int flags) { return this; }
    public Context createAttributionContext(String tag) { return this; }
    // one screen: a context for a window or display is this context's own, wrapped as Android does
    public Context createWindowContext(int type, android.os.Bundle options) { return new ContextWrapper(this); }
    public Context createWindowContext(android.view.Display display, int type, android.os.Bundle options) { if (display == null) throw new IllegalArgumentException("Display must not be null"); return new ContextWrapper(this); }
    public Context createDisplayContext(android.view.Display display) { if (display == null) throw new IllegalArgumentException("display must not be null"); return new ContextWrapper(this); }
    public Context createContextForSplit(String splitName) throws android.content.pm.PackageManager.NameNotFoundException { return this; }
    public android.view.Display getDisplay() { return new android.view.Display(); }
    public static final int DEVICE_ID_DEFAULT = 0, DEVICE_ID_INVALID = -1;
    /** The phone itself: iPhone has no virtual devices for apps to stream to. */
    public int getDeviceId() { return DEVICE_ID_DEFAULT; }
    public Context createDeviceContext(int deviceId) { if (deviceId != DEVICE_ID_DEFAULT) throw new IllegalArgumentException("not a valid device id: " + deviceId); return this; }

    public SharedPreferences getSharedPreferences(String name, int mode) { return Prefs.get(name == null ? "null" : name); }
    /** all of an app's contexts share one preferences folder here (no separate device-protected storage), so it's already there */
    public boolean moveSharedPreferencesFrom(Context source, String name) { return true; }
    public boolean deleteSharedPreferences(String name) { new File(new File(Droid.be.dataDir(), "shared_prefs"), name + ".json").delete(); return true; }

    // ---- files ----
    private static File dir(String name) { File f = new File(Droid.be.dataDir(), name); f.mkdirs(); return f; }
    public File getFilesDir() { return dir("files"); }
    public File getNoBackupFilesDir() { return dir("no_backup"); }
    public File getCacheDir() { return dir("cache"); }
    public File getCodeCacheDir() { return dir("code_cache"); }
    public File getDataDir() { return Droid.be.dataDir(); }
    public File getExternalCacheDir() { return dir("external/cache"); }
    public File[] getExternalCacheDirs() { return new File[] { getExternalCacheDir() }; }
    public File getExternalFilesDir(String type) { return dir("external/files" + (type == null ? "" : "/" + type)); }
    public File[] getExternalFilesDirs(String type) { return new File[] { getExternalFilesDir(type) }; }
    public File[] getExternalMediaDirs() { File d = getExternalFilesDir("media"); return new File[] { d }; }
    /**
     * An XAPK's game data (OBB) travels inside the app (the converter puts it in the app's obb folder, read-only);
     * when it is there the app gets that folder, else a writable one where Android would keep it.
     */
    public File getObbDir() {
        File c = bundledObb();
        return c != null ? c : dir("external/Android/obb/" + getPackageName());
    }
    /** the app's own folder of OBB files, inside the app bundle, or null */
    public static File bundledObb() {
        File b = Droid.be.bundleDir();
        for (File c : new File[] { new File(b, "obb"), b.getParentFile() == null ? null : new File(b.getParentFile(), "obb") }) {
            if (c == null) continue;
            String[] l = c.list();
            if (l != null) for (String n : l) if (n.toLowerCase().endsWith(".obb")) return c;
        }
        return null;
    }
    /**
     * Games often build the OBB path themselves (Environment.getExternalStorageDirectory() + "/Android/obb/<pkg>/main.N.pkg.obb",
     * Google's expansion-file helpers, Unity). Each bundled OBB gets a link there, so those paths find the files too.
     */
    public static void lab$linkObbs(String pkg) {
        File src = bundledObb(); if (src == null) return;
        File dst = new File(Droid.be.dataDir(), "external/Android/obb/" + pkg); dst.mkdirs();
        String[] l = src.list(); if (l == null) return;
        int made = 0;
        for (String n : l) {
            if (!n.toLowerCase().endsWith(".obb")) continue;
            File to = new File(dst, n), from = new File(src, n);
            if (to.exists() && to.length() == from.length()) continue;
            to.delete();
            if (symlink(from.getAbsolutePath(), to.getAbsolutePath())) made++;
            else Droid.log("droid: OBB link failed for " + n);
        }
        if (made > 0) Droid.log("droid: " + made + " OBB file(s) linked into " + dst);
    }
    private static boolean symlink(String target, String link) {
        try {   // iOS (MobiVM's libcore)
            Class<?> lc = Class.forName("libcore.io.Libcore");
            Object os = lc.getField("os").get(null);
            os.getClass().getMethod("symlink", String.class, String.class).invoke(os, target, link);
            return true;
        } catch (Throwable ignored) {}
        try {   // desktop Java (the headless bench)
            Class<?> paths = Class.forName("java.nio.file.Paths"), files = Class.forName("java.nio.file.Files"), path = Class.forName("java.nio.file.Path");
            java.lang.reflect.Method get = paths.getMethod("get", String.class, String[].class);
            Object to = get.invoke(null, link, new String[0]), from = get.invoke(null, target, new String[0]);
            Object attrs = java.lang.reflect.Array.newInstance(Class.forName("java.nio.file.attribute.FileAttribute"), 0);
            files.getMethod("createSymbolicLink", path, path, attrs.getClass()).invoke(null, to, from, attrs);
            return true;
        } catch (Throwable ignored) {}
        return false;
    }
    public File[] getObbDirs() { return new File[] { getObbDir() }; }
    public File getDir(String name, int mode) { return dir("app_" + name); }
    public File getDatabasePath(String name) { if (name.startsWith("/")) return new File(name); return new File(dir("databases"), name); }
    public String[] databaseList() { return dir("databases").list(); }
    public android.database.sqlite.SQLiteDatabase openOrCreateDatabase(String name, int mode, android.database.sqlite.SQLiteDatabase.CursorFactory f) { return openOrCreateDatabase(name, mode, f, null); }
    public android.database.sqlite.SQLiteDatabase openOrCreateDatabase(String name, int mode, android.database.sqlite.SQLiteDatabase.CursorFactory f, android.database.DatabaseErrorHandler h) {
        return android.database.sqlite.SQLiteDatabase.openDatabase(getDatabasePath(name).getPath(), f, android.database.sqlite.SQLiteDatabase.CREATE_IF_NECESSARY | ((mode & 8) != 0 ? android.database.sqlite.SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 0), h);
    }
    public boolean moveDatabaseFrom(Context source, String name) { return false; }
    public boolean deleteDatabase(String name) { return getDatabasePath(name).delete(); }
    public File getFileStreamPath(String name) { return new File(getFilesDir(), name); }
    public FileInputStream openFileInput(String name) throws FileNotFoundException { return new FileInputStream(new File(getFilesDir(), name)); }
    public FileOutputStream openFileOutput(String name, int mode) throws FileNotFoundException { return new FileOutputStream(new File(getFilesDir(), name), (mode & MODE_APPEND) != 0); }
    public boolean deleteFile(String name) { return new File(getFilesDir(), name).delete(); }
    public String[] fileList() { String[] l = getFilesDir().list(); return l == null ? new String[0] : l; }

    // ---- services ----
    public Object getSystemService(String name) { return SystemServices.get(this, name); }
    public final <T> T getSystemService(Class<T> c) { Object o = SystemServices.byClass(this, c); return c.isInstance(o) ? c.cast(o) : null; }
    public String getSystemServiceName(Class<?> c) { return SystemServices.nameOf(c); }

    // ---- activities, broadcasts, services ----
    public void startActivity(Intent intent) { Droid.launch(intent, -1, null); }
    // as ContextWrapper on Android, no overload calls another through this: apps override one to call the other
    public void startActivity(Intent intent, Bundle options) { Droid.launch(intent, -1, null); }
    public void startActivities(Intent[] intents) { for (Intent i : intents) Droid.launch(i, -1, null); }
    public void startActivities(Intent[] intents, Bundle options) { for (Intent i : intents) Droid.launch(i, -1, null); }
    public void sendBroadcast(Intent intent) { Broadcasts.send(this, intent); }
    public void sendBroadcast(Intent intent, String permission) { Broadcasts.send(this, intent); }
    public void sendOrderedBroadcast(Intent intent, String permission) { Broadcasts.send(this, intent, true, null, null, 0, null, null); }
    public void sendOrderedBroadcast(Intent intent, String permission, BroadcastReceiver resultReceiver, Handler scheduler, int initialCode, String initialData, android.os.Bundle initialExtras) {
        Broadcasts.send(this, intent, true, resultReceiver, scheduler, initialCode, initialData, initialExtras);
    }
    /** Android hands back the last "sticky" broadcast a filter matches; apps read the battery this way
     *  (registerReceiver(null, new IntentFilter(ACTION_BATTERY_CHANGED))) and expect an intent, never null */
    static Intent lab$sticky(IntentFilter f) {
        if (f == null || !f.hasAction(Intent.ACTION_BATTERY_CHANGED)) return null;
        android.os.BatteryManager bm = new android.os.BatteryManager();
        Intent i = new Intent(Intent.ACTION_BATTERY_CHANGED);
        i.putExtra(android.os.BatteryManager.EXTRA_LEVEL, bm.getIntProperty(android.os.BatteryManager.BATTERY_PROPERTY_CAPACITY));
        i.putExtra(android.os.BatteryManager.EXTRA_SCALE, 100);
        i.putExtra(android.os.BatteryManager.EXTRA_STATUS, bm.getIntProperty(android.os.BatteryManager.BATTERY_PROPERTY_STATUS));
        i.putExtra(android.os.BatteryManager.EXTRA_PLUGGED, bm.isCharging() ? android.os.BatteryManager.BATTERY_PLUGGED_AC : 0);
        i.putExtra(android.os.BatteryManager.EXTRA_PRESENT, true);
        i.putExtra(android.os.BatteryManager.EXTRA_HEALTH, 2);   // BATTERY_HEALTH_GOOD
        i.putExtra(android.os.BatteryManager.EXTRA_TEMPERATURE, 250);
        i.putExtra(android.os.BatteryManager.EXTRA_VOLTAGE, 3900);
        i.putExtra(android.os.BatteryManager.EXTRA_TECHNOLOGY, "Li-ion");
        return i;
    }
    public Intent registerReceiver(BroadcastReceiver r, IntentFilter f) { if (r != null) Broadcasts.register(r, f); return lab$sticky(f); }
    public Intent registerReceiver(BroadcastReceiver r, IntentFilter f, int flags) { if (r != null) Broadcasts.register(r, f); return lab$sticky(f); }
    public Intent registerReceiver(BroadcastReceiver r, IntentFilter f, String permission, Handler h) { if (r != null) Broadcasts.register(r, f); return lab$sticky(f); }
    public Intent registerReceiver(BroadcastReceiver r, IntentFilter f, String permission, Handler h, int flags) { if (r != null) Broadcasts.register(r, f); return lab$sticky(f); }
    public void unregisterReceiver(BroadcastReceiver r) { Broadcasts.unregister(r); }
    public ComponentName startService(Intent service) { return Services.start(this, service); }
    public ComponentName startForegroundService(Intent service) { return Services.start(this, service); }
    public boolean stopService(Intent service) { return Services.stop(service); }
    public boolean bindService(Intent service, ServiceConnection conn, int flags) { return Services.bind(this, service, conn); }
    public void unbindService(ServiceConnection conn) { Services.unbind(conn); }
    public void grantUriPermission(String pkg, android.net.Uri uri, int flags) {}
    public void revokeUriPermission(android.net.Uri uri, int flags) {}

    // ---- permissions: granted unless the iPhone has no such feature ----
    public int checkSelfPermission(String permission) { return Permissions.granted(permission) ? PackageManager.PERMISSION_GRANTED : PackageManager.PERMISSION_DENIED; }
    public int checkCallingOrSelfPermission(String permission) { return checkSelfPermission(permission); }
    public int checkPermission(String permission, int pid, int uid) { return checkSelfPermission(permission); }
    public int checkCallingPermission(String permission) { return checkSelfPermission(permission); }
    public void enforceCallingOrSelfPermission(String permission, String message) {}
}
