package lab.droid;

import android.content.Context;
import java.util.*;

/** Context.getSystemService: the services that make sense on iPhone; the rest are logged as missing. */
public final class SystemServices {
    private static final Map<String, Object> sCache = new HashMap<String, Object>();
    private static final Map<Class<?>, String> sByClass = new HashMap<Class<?>, String>();
    static {
        sByClass.put(android.view.LayoutInflater.class, Context.LAYOUT_INFLATER_SERVICE);
        sByClass.put(android.view.inputmethod.InputMethodManager.class, Context.INPUT_METHOD_SERVICE);
        sByClass.put(android.os.Vibrator.class, Context.VIBRATOR_SERVICE);
        sByClass.put(android.view.WindowManager.class, Context.WINDOW_SERVICE);
        sByClass.put(android.content.ClipboardManager.class, Context.CLIPBOARD_SERVICE);
        sByClass.put(android.app.NotificationManager.class, Context.NOTIFICATION_SERVICE);
        sByClass.put(android.app.AlarmManager.class, Context.ALARM_SERVICE);
        sByClass.put(android.os.PowerManager.class, Context.POWER_SERVICE);
        sByClass.put(android.app.ActivityManager.class, Context.ACTIVITY_SERVICE);
        sByClass.put(android.view.accessibility.AccessibilityManager.class, Context.ACCESSIBILITY_SERVICE);
        sByClass.put(android.os.BatteryManager.class, Context.BATTERY_SERVICE);
        sByClass.put(android.media.session.MediaSessionManager.class, Context.MEDIA_SESSION_SERVICE);
        sByClass.put(android.app.KeyguardManager.class, Context.KEYGUARD_SERVICE);
        sByClass.put(android.app.UiModeManager.class, Context.UI_MODE_SERVICE);
        sByClass.put(android.net.ConnectivityManager.class, "connectivity");
        sByClass.put(android.telephony.TelephonyManager.class, "phone");
        sByClass.put(android.app.job.JobScheduler.class, "jobscheduler");
        sByClass.put(android.media.AudioManager.class, Context.AUDIO_SERVICE);
        sByClass.put(android.hardware.camera2.CameraManager.class, Context.CAMERA_SERVICE);
        sByClass.put(android.content.pm.ShortcutManager.class, "shortcut");
        sByClass.put(android.appwidget.AppWidgetManager.class, "appwidget");
        sByClass.put(android.os.storage.StorageManager.class, "storage");
        sByClass.put(android.os.UserManager.class, "user");
        sByClass.put(android.app.LocaleManager.class, "locale");
        sByClass.put(android.hardware.SensorManager.class, "sensor");
        sByClass.put(android.net.wifi.WifiManager.class, "wifi");
        sByClass.put(android.os.VibratorManager.class, "vibrator_manager");
        sByClass.put(android.hardware.usb.UsbManager.class, "usb");
        sByClass.put(android.accounts.AccountManager.class, "account");
        sByClass.put(android.view.autofill.AutofillManager.class, "autofill");
        sByClass.put(android.telephony.TelephonyManager.class, "phone");
        sByClass.put(android.location.LocationManager.class, Context.LOCATION_SERVICE);
        sByClass.put(android.hardware.display.DisplayManager.class, "display");
        sByClass.put(android.app.admin.DevicePolicyManager.class, "device_policy");
        sByClass.put(android.app.role.RoleManager.class, "role");
        sByClass.put(android.telecom.TelecomManager.class, "telecom");
        sByClass.put(android.content.RestrictionsManager.class, "restrictions");
        sByClass.put(android.app.DownloadManager.class, "download");
        sByClass.put(android.hardware.biometrics.BiometricManager.class, "biometric");
        sByClass.put(android.hardware.fingerprint.FingerprintManager.class, "fingerprint");
        sByClass.put(android.app.AppOpsManager.class, "appops");
        sByClass.put(android.app.SearchManager.class, "search");
        sByClass.put(android.app.usage.UsageStatsManager.class, "usagestats");
        sByClass.put(android.app.usage.StorageStatsManager.class, "storagestats");
        sByClass.put(android.content.pm.LauncherApps.class, "launcherapps");
        sByClass.put(android.nfc.NfcManager.class, "nfc");
        sByClass.put(android.view.accessibility.CaptioningManager.class, "captioning");
        sByClass.put(android.bluetooth.BluetoothManager.class, "bluetooth");
        sByClass.put(android.hardware.input.InputManager.class, "input");
        sByClass.put(android.app.WallpaperManager.class, "wallpaper");
        sByClass.put(android.net.nsd.NsdManager.class, "servicediscovery");
        sByClass.put(android.media.MediaRouter.class, Context.MEDIA_ROUTER_SERVICE);
        sByClass.put(android.app.GameManager.class, "game");
    }
    public static String nameOf(Class<?> c) { return sByClass.get(c); }
    public static Object byClass(Context ctx, Class<?> c) { String n = sByClass.get(c); if (n == null) { Droid.missing("system service " + c.getName()); return null; } return get(ctx, n); }
    public static synchronized Object get(Context ctx, String name) {
        if (Context.LAYOUT_INFLATER_SERVICE.equals(name)) return android.view.LayoutInflater.lab$of(ctx);
        Object o = sCache.get(name);
        if (o != null) return o;
        if (Context.INPUT_METHOD_SERVICE.equals(name)) o = new android.view.inputmethod.InputMethodManager();
        else if (Context.VIBRATOR_SERVICE.equals(name)) o = new android.os.Vibrator();
        else if (Context.WINDOW_SERVICE.equals(name)) o = new android.view.WindowManager.Lab();
        else if (Context.CLIPBOARD_SERVICE.equals(name)) o = new android.content.ClipboardManager();
        else if (Context.NOTIFICATION_SERVICE.equals(name)) o = new android.app.NotificationManager();
        else if (Context.ALARM_SERVICE.equals(name)) o = new android.app.AlarmManager();
        else if (Context.POWER_SERVICE.equals(name)) o = new android.os.PowerManager();
        else if (Context.ACTIVITY_SERVICE.equals(name)) o = new android.app.ActivityManager();
        else if (Context.ACCESSIBILITY_SERVICE.equals(name)) o = new android.view.accessibility.AccessibilityManager();
        else if (Context.BATTERY_SERVICE.equals(name)) o = new android.os.BatteryManager();
        else if (Context.MEDIA_SESSION_SERVICE.equals(name)) o = new android.media.session.MediaSessionManager();
        else if (Context.KEYGUARD_SERVICE.equals(name)) o = new android.app.KeyguardManager();
        else if (Context.UI_MODE_SERVICE.equals(name)) o = new android.app.UiModeManager();
        else if ("connectivity".equals(name)) o = new android.net.ConnectivityManager();
        else if ("jobscheduler".equals(name)) o = android.app.job.JobScheduler.lab$get();
        else if (Context.AUDIO_SERVICE.equals(name)) o = new android.media.AudioManager();
        else if ("shortcut".equals(name)) o = new android.content.pm.ShortcutManager();
        else if ("appwidget".equals(name)) o = android.appwidget.AppWidgetManager.getInstance(ctx);
        else if ("storage".equals(name)) o = new android.os.storage.StorageManager();
        else if ("user".equals(name)) o = new android.os.UserManager();
        else if ("locale".equals(name)) o = new android.app.LocaleManager();
        else if ("sensor".equals(name)) o = new android.hardware.SensorManager();
        else if ("wifi".equals(name)) o = new android.net.wifi.WifiManager();
        else if ("vibrator_manager".equals(name)) o = new android.os.VibratorManager();
        else if ("usb".equals(name)) o = new android.hardware.usb.UsbManager();
        else if (Context.CAMERA_SERVICE.equals(name)) o = android.hardware.camera2.CameraManager.lab$create();
        else if ("account".equals(name)) o = android.accounts.AccountManager.get(ctx);
        else if ("autofill".equals(name)) o = new android.view.autofill.AutofillManager();
        else if ("phone".equals(name)) o = new android.telephony.TelephonyManager();
        else if (Context.LOCATION_SERVICE.equals(name)) o = new android.location.LocationManager();
        else if ("display".equals(name)) o = new android.hardware.display.DisplayManager();
        else if ("device_policy".equals(name)) o = new android.app.admin.DevicePolicyManager();
        else if ("role".equals(name)) o = new android.app.role.RoleManager();
        else if ("telecom".equals(name)) o = new android.telecom.TelecomManager();
        else if ("restrictions".equals(name)) o = new android.content.RestrictionsManager();
        else if ("download".equals(name)) o = new android.app.DownloadManager();
        else if ("biometric".equals(name)) o = new android.hardware.biometrics.BiometricManager();
        else if ("fingerprint".equals(name)) o = new android.hardware.fingerprint.FingerprintManager();
        else if ("appops".equals(name)) o = new android.app.AppOpsManager();
        else if ("search".equals(name)) o = new android.app.SearchManager();
        else if ("usagestats".equals(name)) o = new android.app.usage.UsageStatsManager();
        else if ("captioning".equals(name)) o = new android.view.accessibility.CaptioningManager();
        else if ("bluetooth".equals(name)) o = new android.bluetooth.BluetoothManager();
        else if ("input".equals(name)) o = new android.hardware.input.InputManager();
        else if ("storagestats".equals(name)) o = new android.app.usage.StorageStatsManager();
        else if ("launcherapps".equals(name)) o = new android.content.pm.LauncherApps();
        else if ("nfc".equals(name)) o = new android.nfc.NfcManager();
        else if ("wallpaper".equals(name)) o = android.app.WallpaperManager.getInstance(ctx);
        else if ("servicediscovery".equals(name)) o = new android.net.nsd.NsdManager();
        else if ("game".equals(name)) o = new android.app.GameManager();
        else if (Context.MEDIA_ROUTER_SERVICE.equals(name)) o = new android.media.MediaRouter(ctx.getApplicationContext() != null ? ctx.getApplicationContext() : ctx);
        // services apps already treat as optional ("older Android" or "not on this device") and carry on without
        else if ("media_metrics".equals(name) || "permission_controller".equals(name) || "companiondevice".equals(name)) return null;
        else { Object ext = Extensions.service(ctx, name); if (ext != null) o = ext; else { Droid.missing("system service " + name); return null; } }
        sCache.put(name, o);
        return o;
    }
}
