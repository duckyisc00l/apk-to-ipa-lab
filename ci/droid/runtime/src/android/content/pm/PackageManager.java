package android.content.pm;

import android.content.ComponentName;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import java.util.*;
import lab.droid.*;

public class PackageManager {
    public static final int PERMISSION_GRANTED = 0, PERMISSION_DENIED = -1;
    public static final int GET_ACTIVITIES = 1, GET_META_DATA = 128, GET_SIGNATURES = 64, GET_PERMISSIONS = 4096, MATCH_DEFAULT_ONLY = 65536, GET_SIGNING_CERTIFICATES = 0x08000000, MATCH_ALL = 0x20000;
    public static final int COMPONENT_ENABLED_STATE_DEFAULT = 0, COMPONENT_ENABLED_STATE_ENABLED = 1, COMPONENT_ENABLED_STATE_DISABLED = 2, DONT_KILL_APP = 1;
    public static final String FEATURE_CAMERA = "android.hardware.camera", FEATURE_CAMERA_ANY = "android.hardware.camera.any", FEATURE_CAMERA_FRONT = "android.hardware.camera.front",
            FEATURE_TOUCHSCREEN = "android.hardware.touchscreen", FEATURE_TELEPHONY = "android.hardware.telephony", FEATURE_BLUETOOTH = "android.hardware.bluetooth",
            FEATURE_LOCATION = "android.hardware.location", FEATURE_LOCATION_GPS = "android.hardware.location.gps", FEATURE_MICROPHONE = "android.hardware.microphone",
            FEATURE_WIFI = "android.hardware.wifi", FEATURE_NFC = "android.hardware.nfc", FEATURE_SENSOR_ACCELEROMETER = "android.hardware.sensor.accelerometer",
            FEATURE_SENSOR_GYROSCOPE = "android.hardware.sensor.gyroscope", FEATURE_LEANBACK = "android.software.leanback", FEATURE_FINGERPRINT = "android.hardware.fingerprint",
            FEATURE_WATCH = "android.hardware.type.watch", FEATURE_AUTOMOTIVE = "android.hardware.type.automotive", FEATURE_PC = "android.hardware.type.pc";
    public static class NameNotFoundException extends Exception { public NameNotFoundException() {} public NameNotFoundException(String n) { super(n); } }
    private static PackageManager sInstance;
    public static PackageManager lab$get() { if (sInstance == null) sInstance = new PackageManager(); return sInstance; }

    public ApplicationInfo lab$appInfo() {
        ApplicationInfo a = new ApplicationInfo();
        a.packageName = Droid.res.pkg; a.name = Res.str(Droid.res.manifest.get("application")); a.dataDir = Droid.be.dataDir().getPath();
        a.sourceDir = a.publicSourceDir = Droid.be.bundleDir().getPath(); a.nativeLibraryDir = a.sourceDir;
        a.targetSdkVersion = Res.parseInt(String.valueOf(Droid.res.manifest.get("targetSdk") == null ? "34" : Droid.res.manifest.get("targetSdk")));
        a.minSdkVersion = Res.parseInt(String.valueOf(Droid.res.manifest.get("minSdk") == null ? "21" : Droid.res.manifest.get("minSdk")));
        a.labelRes = 0; a.nonLocalizedLabel = Res.str(Droid.res.manifest.get("label")); a.metaData = lab$metaData(); a.enabled = true;
        return a;
    }
    @SuppressWarnings("unchecked")
    static android.os.Bundle lab$metaData() {
        android.os.Bundle b = new android.os.Bundle();
        Map<String, Object> m = Res.map(Droid.res.manifest.get("metaData"));
        for (Map.Entry<String, Object> e : m.entrySet()) {
            Object v = e.getValue(); String s = String.valueOf(v);
            if (s.equals("true") || s.equals("false")) b.putBoolean(e.getKey(), Boolean.parseBoolean(s));
            else if (s.matches("-?[0-9]+")) b.putInt(e.getKey(), Integer.parseInt(s));
            else b.putString(e.getKey(), s);
        }
        return b;
    }
    public PackageInfo getPackageInfo(String packageName, int flags) throws NameNotFoundException {
        if (!Droid.res.pkg.equals(packageName)) throw new NameNotFoundException(packageName);
        PackageInfo p = new PackageInfo();
        p.packageName = packageName; p.versionName = Res.str(Droid.res.manifest.get("versionName"));
        p.versionCode = Res.parseInt(String.valueOf(Droid.res.manifest.get("versionCode") == null ? "1" : Droid.res.manifest.get("versionCode")));
        p.applicationInfo = lab$appInfo(); p.firstInstallTime = p.lastUpdateTime = System.currentTimeMillis();
        p.signatures = new Signature[] { new Signature(new byte[] { 1 }) };
        return p;
    }
    public PackageInfo getPackageInfo(String packageName, PackageInfoFlags flags) throws NameNotFoundException { return getPackageInfo(packageName, 0); }
    public ApplicationInfo getApplicationInfo(String packageName, int flags) throws NameNotFoundException { if (!Droid.res.pkg.equals(packageName)) throw new NameNotFoundException(packageName); return lab$appInfo(); }
    public ActivityInfo getActivityInfo(ComponentName c, int flags) throws NameNotFoundException { ActivityInfo a = new ActivityInfo(); a.name = c.getClassName(); a.packageName = c.getPackageName(); a.metaData = lab$metaData(); return a; }
    public CharSequence getApplicationLabel(ApplicationInfo info) { return info.nonLocalizedLabel != null ? info.nonLocalizedLabel : Droid.res.pkg; }
    public Drawable getApplicationIcon(String pkg) throws NameNotFoundException { return new android.graphics.drawable.ColorDrawable(0); }
    public Drawable getApplicationIcon(ApplicationInfo info) { return new android.graphics.drawable.ColorDrawable(0); }
    public Intent getLaunchIntentForPackage(String pkg) { if (!Droid.res.pkg.equals(pkg)) return null; Intent i = new Intent(Intent.ACTION_MAIN); i.setClassName(pkg, Res.str(Droid.res.manifest.get("launcher"))); return i; }
    public List<ResolveInfo> queryIntentActivities(Intent intent, int flags) { List<ResolveInfo> l = new ArrayList<ResolveInfo>(); if (intent.resolveActivity(this) != null) l.add(new ResolveInfo()); return l; }
    public ResolveInfo resolveActivity(Intent intent, int flags) { return intent.resolveActivity(this) != null ? new ResolveInfo() : null; }
    public List<ResolveInfo> queryIntentServices(Intent intent, int flags) { return new ArrayList<ResolveInfo>(); }
    public List<ResolveInfo> queryBroadcastReceivers(Intent intent, int flags) { return new ArrayList<ResolveInfo>(); }
    public List<PackageInfo> getInstalledPackages(int flags) { List<PackageInfo> l = new ArrayList<PackageInfo>(); try { l.add(getPackageInfo(Droid.res.pkg, flags)); } catch (NameNotFoundException e) {} return l; }
    public List<ApplicationInfo> getInstalledApplications(int flags) { return Collections.singletonList(lab$appInfo()); }
    public boolean hasSystemFeature(String name) {
        return name.equals(FEATURE_TOUCHSCREEN) || name.startsWith("android.hardware.camera") || name.startsWith("android.hardware.location") || name.equals(FEATURE_MICROPHONE)
                || name.equals(FEATURE_WIFI) || name.equals(FEATURE_BLUETOOTH) || name.startsWith("android.hardware.sensor.") || name.equals("android.hardware.faketouch") || name.equals("android.hardware.screen.portrait");
    }
    public boolean hasSystemFeature(String name, int version) { return hasSystemFeature(name); }
    public int checkPermission(String permission, String pkg) { return Permissions.granted(permission) ? PERMISSION_GRANTED : PERMISSION_DENIED; }
    public void setComponentEnabledSetting(ComponentName c, int state, int flags) {}
    public int getComponentEnabledSetting(ComponentName c) { return COMPONENT_ENABLED_STATE_DEFAULT; }
    public String getInstallerPackageName(String pkg) { return null; }
    public InstallSourceInfo getInstallSourceInfo(String pkg) { return new InstallSourceInfo(); }
    public String[] getPackagesForUid(int uid) { return new String[] { Droid.res.pkg }; }
    public String getNameForUid(int uid) { return Droid.res.pkg; }
    public boolean isSafeMode() { return false; }
    public static final class PackageInfoFlags { public static PackageInfoFlags of(long v) { return new PackageInfoFlags(); } }
}
