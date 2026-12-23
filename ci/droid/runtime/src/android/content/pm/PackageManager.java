package android.content.pm;

import android.content.ComponentName;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import java.util.*;
import lab.droid.*;

public class PackageManager {
    public boolean isInstantApp() { return false; }
    public boolean isInstantApp(String packageName) { return false; }
    public static final int PERMISSION_GRANTED = 0, PERMISSION_DENIED = -1;
    public static final int GET_ACTIVITIES = 1, GET_META_DATA = 128, GET_SIGNATURES = 64, GET_PERMISSIONS = 4096, MATCH_DEFAULT_ONLY = 65536, GET_SIGNING_CERTIFICATES = 0x08000000, MATCH_ALL = 0x20000;
    // the rest of Android's flag numbers: Java code has them built in, but native code reads them by name (Unity read
    // GET_INTENT_FILTERS, and without it lost the package name: Jump Ball, Dec 22)
    public static final int GET_RECEIVERS = 2, GET_SERVICES = 4, GET_PROVIDERS = 8, GET_INSTRUMENTATION = 16, GET_INTENT_FILTERS = 32,
            GET_RESOLVED_FILTER = 64, GET_GIDS = 256, GET_DISABLED_COMPONENTS = 512, MATCH_DISABLED_COMPONENTS = 512, GET_SHARED_LIBRARY_FILES = 1024,
            GET_URI_PERMISSION_PATTERNS = 2048, GET_UNINSTALLED_PACKAGES = 8192, MATCH_UNINSTALLED_PACKAGES = 8192, GET_CONFIGURATIONS = 16384,
            GET_DISABLED_UNTIL_USED_COMPONENTS = 32768, MATCH_SYSTEM_ONLY = 0x100000, MATCH_DIRECT_BOOT_AWARE = 0x80000, MATCH_DIRECT_BOOT_UNAWARE = 0x40000;
    public static final int COMPONENT_ENABLED_STATE_DEFAULT = 0, COMPONENT_ENABLED_STATE_ENABLED = 1, COMPONENT_ENABLED_STATE_DISABLED = 2, DONT_KILL_APP = 1;
    public static final String FEATURE_AUDIO_LOW_LATENCY = "android.hardware.audio.low_latency", FEATURE_AUDIO_OUTPUT = "android.hardware.audio.output", FEATURE_AUDIO_PRO = "android.hardware.audio.pro",
            FEATURE_CAMERA = "android.hardware.camera", FEATURE_CAMERA_ANY = "android.hardware.camera.any", FEATURE_CAMERA_FRONT = "android.hardware.camera.front",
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
        a.packageName = a.processName = a.taskAffinity = Droid.res.pkg; a.uid = android.os.Process.myUid(); a.name = Res.str(Droid.res.manifest.get("application")); a.dataDir = a.deviceProtectedDataDir = a.credentialProtectedDataDir = Droid.be.dataDir().getPath();
        a.sourceDir = a.publicSourceDir = Droid.apkPath(); a.nativeLibraryDir = Droid.be.bundleDir().getPath();
        a.targetSdkVersion = Res.parseInt(String.valueOf(Droid.res.manifest.get("targetSdk") == null ? "34" : Droid.res.manifest.get("targetSdk")));
        a.minSdkVersion = Res.parseInt(String.valueOf(Droid.res.manifest.get("minSdk") == null ? "21" : Droid.res.manifest.get("minSdk")));
        lab$label(a, Res.str(Droid.res.manifest.get("label"))); a.metaData = lab$metaData(); a.enabled = true;
        String ic = Res.str(Droid.res.manifest.get("icon")); if (ic != null && ic.startsWith("@")) a.icon = Droid.res.refId(ic);   // launchers load it as a resource
        return a;
    }
    static android.os.Bundle lab$metaData() { return lab$bundle(Res.map(Droid.res.manifest.get("metaData"))); }
    /** a manifest meta-data map as Android hands it over: typed values, and resource ids for android:resource */
    public static android.os.Bundle lab$bundle(Map<String, Object> m) {
        android.os.Bundle b = new android.os.Bundle();
        for (Map.Entry<String, Object> e : m.entrySet()) {
            Object v = e.getValue(); String k = e.getKey();
            if (v instanceof Map) { b.putInt(k, Droid.res.refId(Res.str(((Map<?, ?>) v).get("r")))); continue; }
            if (v == null) { b.putString(k, null); continue; }
            String s = String.valueOf(v);
            if (s.startsWith("@") && !s.startsWith("@android:")) { Object r = Droid.res.resolve(s); if (r != null) s = String.valueOf(r); }
            if (s.equals("true") || s.equals("false")) b.putBoolean(k, Boolean.parseBoolean(s));
            else if (s.matches("-?[0-9]+")) { try { b.putInt(k, Integer.parseInt(s)); } catch (NumberFormatException x) { b.putString(k, s); } }
            else if (s.matches("-?[0-9]*\\.[0-9]+")) b.putFloat(k, Float.parseFloat(s));
            else b.putString(k, s);
        }
        return b;
    }
    /** the first of this app's components of a kind ("service", "receiver"...) whose intent filters have this action, or null */
    public static String lab$find(String kind, String action) {
        for (Map.Entry<String, Object> e : Res.map(Droid.res.manifest.get("components")).entrySet()) {
            Map<String, Object> c = Res.map(e.getValue());
            Object a = c.get("actions");
            if (kind.equals(Res.str(c.get("kind"))) && a instanceof List && ((List<?>) a).contains(action) && !"false".equals(Res.str(c.get("enabled")))) return e.getKey();
        }
        return null;
    }
    /** the manifest's entry for a component of this app (activity, service, receiver, provider), or null */
    public static Map<String, Object> lab$component(String cls) {
        if (cls == null) return null;
        Map<String, Object> all = Res.map(Droid.res.manifest.get("components"));
        Object c = all.get(cls.startsWith(".") ? Droid.res.pkg + cls : cls);
        return c == null ? null : Res.map(c);
    }
    private <T extends ComponentInfo> T lab$fill(T i, ComponentName cn, String kind, int flags) throws NameNotFoundException {
        if (cn == null || !Droid.res.pkg.equals(cn.getPackageName())) throw new NameNotFoundException(cn == null ? "null" : cn.toString());
        Map<String, Object> c = lab$component(cn.getClassName());
        if (c == null || (kind != null && !kind.equals(Res.str(c.get("kind"))))) throw new NameNotFoundException(cn.flattenToString());
        i.name = cn.getClassName(); i.packageName = cn.getPackageName(); i.applicationInfo = lab$appInfo();
        // android:process as the manifest gives it (":crash" is the app's own private process, pkg:crash): the app may
        // check that a component runs apart from the main process (GeckoView's crash handler), though here all run in one
        String proc = Res.str(c.get("process"));
        i.processName = proc == null || proc.isEmpty() ? Droid.res.pkg : proc.startsWith(":") ? Droid.res.pkg + proc : proc;
        i.exported = "true".equals(Res.str(c.get("exported"))); i.enabled = !"false".equals(Res.str(c.get("enabled")));
        // a component with no label of its own takes the app's, as Android's package parser fills it in
        // (settings screens read ActivityInfo.labelRes for their title)
        String lb = Res.str(c.get("label")); lab$label(i, lb == null || lb.isEmpty() ? Res.str(Droid.res.manifest.get("label")) : lb);
        i.metaData = (flags & GET_META_DATA) != 0 ? lab$bundle(Res.map(c.get("metaData"))) : null;
        return i;
    }
    public ServiceInfo getServiceInfo(ComponentName c, int flags) throws NameNotFoundException {
        ServiceInfo i = lab$fill(new ServiceInfo(), c, "service", flags); i.permission = Res.str(lab$component(c.getClassName()).get("permission")); return i;
    }
    public ServiceInfo getServiceInfo(ComponentName c, ComponentInfoFlags flags) throws NameNotFoundException { return getServiceInfo(c, (int) flags.v); }
    public ActivityInfo getReceiverInfo(ComponentName c, int flags) throws NameNotFoundException { return lab$fill(new ActivityInfo(), c, "receiver", flags); }
    public ActivityInfo getReceiverInfo(ComponentName c, ComponentInfoFlags flags) throws NameNotFoundException { return getReceiverInfo(c, (int) flags.v); }
    public ProviderInfo getProviderInfo(ComponentName c, int flags) throws NameNotFoundException {
        ProviderInfo i = lab$fill(new ProviderInfo(), c, "provider", flags); Map<String, Object> m = lab$component(c.getClassName());
        i.authority = lab$authorities(Res.str(m.get("authorities"))); i.readPermission = i.writePermission = Res.str(m.get("permission"));
        i.grantUriPermissions = "true".equals(Res.str(m.get("grantUriPermissions"))); i.initOrder = Res.parseInt(String.valueOf(m.get("initOrder") == null ? "0" : m.get("initOrder")));
        return i;
    }
    public ProviderInfo getProviderInfo(ComponentName c, ComponentInfoFlags flags) throws NameNotFoundException { return getProviderInfo(c, (int) flags.v); }
    /** android:authorities with ${applicationId} and @string references filled in */
    public static String lab$authorities(String a) {
        if (a == null) return null;
        if (a.startsWith("@")) { Object r = Droid.res.resolve(a); if (r != null) a = String.valueOf(r); }
        return a.replace("${applicationId}", Droid.res.pkg);
    }
    public ProviderInfo resolveContentProvider(String authority, int flags) {
        for (Map.Entry<String, Object> e : Res.map(Droid.res.manifest.get("components")).entrySet()) {
            Map<String, Object> c = Res.map(e.getValue());
            if (!"provider".equals(Res.str(c.get("kind")))) continue;
            String a = lab$authorities(Res.str(c.get("authorities")));
            if (a != null) for (String x : a.split(";")) if (x.trim().equals(authority)) {
                try { return getProviderInfo(new ComponentName(Droid.res.pkg, e.getKey()), flags); } catch (NameNotFoundException n) { return null; }
            }
        }
        return null;
    }
    public static final class ResolveInfoFlags { final long v; private ResolveInfoFlags(long v) { this.v = v; } public static ResolveInfoFlags of(long v) { return new ResolveInfoFlags(v); } public long getValue() { return v; } }
    public List<ResolveInfo> queryIntentActivities(Intent i, ResolveInfoFlags f) { return queryIntentActivities(i, (int) f.v); }
    public List<ResolveInfo> queryIntentServices(Intent i, ResolveInfoFlags f) { return queryIntentServices(i, (int) f.v); }
    public List<ResolveInfo> queryBroadcastReceivers(Intent i, ResolveInfoFlags f) { return queryBroadcastReceivers(i, (int) f.v); }
    public ResolveInfo resolveActivity(Intent i, ResolveInfoFlags f) { return resolveActivity(i, (int) f.v); }
    public ResolveInfo resolveService(Intent i, ResolveInfoFlags f) { return resolveService(i, (int) f.v); }
    public static final class ComponentInfoFlags { final long v; private ComponentInfoFlags(long v) { this.v = v; } public static ComponentInfoFlags of(long v) { return new ComponentInfoFlags(v); } public long getValue() { return v; } }
    public PackageInfo getPackageInfo(String packageName, int flags) throws NameNotFoundException {
        if ("android".equals(packageName)) {   // the framework itself: apps read its version (OkHttp's user agent, WebView checks)
            PackageInfo f = new PackageInfo(); f.packageName = "android"; f.versionName = android.os.Build.VERSION.RELEASE; f.versionCode = android.os.Build.VERSION.SDK_INT;
            f.applicationInfo = new ApplicationInfo(); f.applicationInfo.packageName = "android";
            f.signatures = new Signature[] { Signature.lab$framework() }; f.signingInfo = new SigningInfo(f.signatures); return f;
        }
        if (!Droid.res.pkg.equals(packageName)) { PackageInfo o = Extensions.packageInfo(packageName, flags); if (o != null) return o; throw new NameNotFoundException(packageName); }
        PackageInfo p = new PackageInfo();
        p.packageName = packageName; p.versionName = Res.str(Droid.res.manifest.get("versionName"));
        p.versionCode = Res.parseInt(String.valueOf(Droid.res.manifest.get("versionCode") == null ? "1" : Droid.res.manifest.get("versionCode")));
        p.applicationInfo = lab$appInfo(); p.firstInstallTime = p.lastUpdateTime = System.currentTimeMillis();
        p.signatures = new Signature[] { Signature.lab$app() }; p.signingInfo = new SigningInfo(p.signatures);
        return p;
    }
    public PackageInfo getPackageInfo(String packageName, PackageInfoFlags flags) throws NameNotFoundException { return getPackageInfo(packageName, (int) flags.v); }
    /** Android 13's typed flags (Sentry, Firebase and others read the manifest's meta-data through this one) */
    public static final class ApplicationInfoFlags { final long v; private ApplicationInfoFlags(long v) { this.v = v; } public static ApplicationInfoFlags of(long v) { return new ApplicationInfoFlags(v); } public long getValue() { return v; } }
    public ApplicationInfo getApplicationInfo(String packageName, ApplicationInfoFlags flags) throws NameNotFoundException { return getApplicationInfo(packageName, (int) flags.v); }
    public List<ApplicationInfo> getInstalledApplications(ApplicationInfoFlags flags) { return getInstalledApplications((int) flags.v); }
    public List<PackageInfo> getInstalledPackages(PackageInfoFlags flags) { return getInstalledPackages((int) flags.v); }
    public int getPackageUid(String packageName, int flags) throws NameNotFoundException { if (!Droid.res.pkg.equals(packageName)) throw new NameNotFoundException(packageName); return android.os.Process.myUid(); }
    public int getPackageUid(String packageName, PackageInfoFlags flags) throws NameNotFoundException { return getPackageUid(packageName, (int) flags.v); }
    public ApplicationInfo getApplicationInfo(String packageName, int flags) throws NameNotFoundException {
        if (!Droid.res.pkg.equals(packageName)) { PackageInfo o = Extensions.packageInfo(packageName, flags); if (o != null && o.applicationInfo != null) return o.applicationInfo; throw new NameNotFoundException(packageName); }
        return lab$appInfo();
    }
    public ActivityInfo getActivityInfo(ComponentName c, int flags) throws NameNotFoundException {
        if (lab$component(c.getClassName()) != null) { ActivityInfo a = lab$fill(new ActivityInfo(), c, null, flags); a.configChanges = ActivityInfo.lab$configChanges(Res.str(lab$component(c.getClassName()).get("configChanges"))); return a; }
        ActivityInfo a = new ActivityInfo(); a.name = c.getClassName(); a.packageName = c.getPackageName(); a.applicationInfo = lab$appInfo(); return a;
    }
    public ActivityInfo getActivityInfo(ComponentName c, ComponentInfoFlags flags) throws NameNotFoundException { return getActivityInfo(c, (int) flags.v); }
    public CharSequence getApplicationLabel(ApplicationInfo info) { return info.loadLabel(this); }
    /** a manifest label as Android keeps it: a resource label ("@string/app_name") as labelRes, plain text as nonLocalizedLabel */
    static void lab$label(PackageItemInfo i, String raw) {
        if (raw == null || raw.isEmpty()) return;
        if (raw.startsWith("@")) { int id = Droid.res.refId(raw); if (id != 0) { i.labelRes = id; i.nonLocalizedLabel = null; return; } }
        i.nonLocalizedLabel = raw;
    }
    public Drawable getApplicationIcon(String pkg) throws NameNotFoundException { return Droid.res.pkg.equals(pkg) ? lab$appIcon() : new android.graphics.drawable.ColorDrawable(0); }
    public Drawable getApplicationIcon(ApplicationInfo info) { return info == null || info.packageName == null || Droid.res.pkg.equals(info.packageName) ? lab$appIcon() : new android.graphics.drawable.ColorDrawable(0); }
    /** this app's own icon, as a launcher or a settings screen shows it: the picture the build drew from the launcher icon
     *  (adaptive layers, vector or bitmap; the same one the home screen uses), else the manifest's icon resource */
    public static Drawable lab$appIcon() {
        Object f = Droid.res.manifest.get("appIcon");
        if (f != null) {
            java.io.File p = new java.io.File(Droid.be.bundleDir(), f.toString());
            if (p.isFile()) {
                int px = Math.max(1, Math.round(Droid.res.density() * 48));   // Android's launcher icon size, 48 dp
                return new android.graphics.drawable.BitmapDrawable(null, android.graphics.Bitmap.lab$file(p.getPath(), px, px));
            }
        }
        Object ic = Droid.res.manifest.get("icon");
        Drawable d = ic == null ? null : Drawables.from(ic.toString());
        return d != null ? d : new android.graphics.drawable.ColorDrawable(0);
    }
    // icons of this app's own screens: the app's icon, as Android shows for an activity with none of its own
    public Drawable getDefaultActivityIcon() { return getApplicationIcon(lab$appInfo()); }
    public Drawable getActivityIcon(ComponentName c) throws NameNotFoundException { if (!Droid.res.pkg.equals(c.getPackageName())) throw new NameNotFoundException(c.flattenToString()); return getApplicationIcon(lab$appInfo()); }
    public Drawable getActivityIcon(Intent i) throws NameNotFoundException { ComponentName c = i.getComponent(); if (c == null) throw new NameNotFoundException(String.valueOf(i)); return getActivityIcon(c); }
    public Drawable getActivityLogo(ComponentName c) throws NameNotFoundException { return null; }
    public Drawable getApplicationLogo(ApplicationInfo info) { return null; }
    public Drawable getUserBadgedIcon(Drawable icon, android.os.UserHandle user) { return icon; }
    public Drawable getUserBadgedDrawableForDensity(Drawable d, android.os.UserHandle user, android.graphics.Rect r, int density) { return d; }
    public CharSequence getUserBadgedLabel(CharSequence label, android.os.UserHandle user) { return label; }
    /** a drawable from a package's resources: this app's own, or null as for a package Android can't find */
    public Drawable getDrawable(String pkg, int resid, ApplicationInfo appInfo) {
        if (resid == 0 || (pkg != null && !Droid.res.pkg.equals(pkg))) return null;
        try { return lab$appResources().getDrawable(resid, null); } catch (RuntimeException e) { return null; }
    }
    public CharSequence getText(String pkg, int resid, ApplicationInfo appInfo) {
        if (resid == 0 || (pkg != null && !Droid.res.pkg.equals(pkg))) return null;
        try { return lab$appResources().getText(resid); } catch (RuntimeException e) { return null; }
    }
    /** a manifest &lt;property&gt;: none are kept from the manifest, so every name is missing, as Android reports it */
    public static final class Property {
        private final String name, pkg, cls; private final Object value;
        Property(String name, Object value, String pkg, String cls) { this.name = name; this.value = value; this.pkg = pkg; this.cls = cls; }
        public String getName() { return name; } public String getPackageName() { return pkg; } public String getClassName() { return cls; }
        public boolean getBoolean() { return value instanceof Boolean && (Boolean) value; } public float getFloat() { return value instanceof Float ? (Float) value : 0f; }
        public int getInteger() { return value instanceof Integer ? (Integer) value : 0; } public int getResourceId() { return getInteger(); }
        public String getString() { return value instanceof String ? (String) value : null; }
        public boolean isBoolean() { return value instanceof Boolean; } public boolean isFloat() { return value instanceof Float; } public boolean isInteger() { return value instanceof Integer; }
        public boolean isResourceId() { return false; } public boolean isString() { return value instanceof String; }
    }
    public Property getProperty(String name, String packageName) throws NameNotFoundException { throw new NameNotFoundException(name); }
    public Property getProperty(String name, ComponentName component) throws NameNotFoundException { throw new NameNotFoundException(name); }
    public List<Property> queryApplicationProperty(String name) { return new ArrayList<Property>(); }
    public List<Property> queryActivityProperty(String name) { return new ArrayList<Property>(); }
    public List<ResolveInfo> queryIntentActivityOptions(ComponentName caller, Intent[] specifics, Intent intent, int flags) { return queryIntentActivities(intent, flags); }
    public boolean isAutoRevokeWhitelisted() { return true; }
    public boolean isAutoRevokeWhitelisted(String pkg) { return true; }
    public PackageInfo getPackageArchiveInfo(String archiveFilePath, int flags) { return null; }
    public Intent getLaunchIntentForPackage(String pkg) { if (!Droid.res.pkg.equals(pkg)) return null; Intent i = new Intent(Intent.ACTION_MAIN); i.setClassName(pkg, Res.str(Droid.res.manifest.get("launcher"))); return i; }
    /** as Android: some filter with the action holds every category the intent names (DEFAULT is only required when
     *  starting an activity). Without filters (an older converted app) the action alone decides. */
    static boolean lab$categories(Intent intent, Object filters, String act) {
        java.util.Set<String> cats = intent.getCategories();
        if (cats == null || cats.isEmpty() || !(filters instanceof List)) return true;
        for (Object o : (List<?>) filters) {
            Map<String, Object> f = Res.map(o);
            if (!(f.get("actions") instanceof List) || !((List<?>) f.get("actions")).contains(act)) continue;
            List<?> fc = f.get("categories") instanceof List ? (List<?>) f.get("categories") : java.util.Collections.emptyList();
            boolean all = true;
            for (String k : cats) if (!"android.intent.category.DEFAULT".equals(k) && !fc.contains(k)) { all = false; break; }
            if (all) return true;
        }
        return false;
    }
    /** this app's own components of a kind that take the intent: the one it names, or those whose intent-filter has its action */
    List<ResolveInfo> lab$query(Intent intent, String kind, int flags) {
        List<ResolveInfo> l = new ArrayList<ResolveInfo>();
        if (intent == null) return l;
        String pkg = intent.getComponent() != null ? intent.getComponent().getPackageName() : intent.getPackage();
        if (pkg != null && !pkg.equals(Droid.res.pkg)) return l;
        String act = intent.getAction();
        for (Map.Entry<String, Object> e : Res.map(Droid.res.manifest.get("components")).entrySet()) {
            Map<String, Object> c = Res.map(e.getValue());
            if (!kind.equals(Res.str(c.get("kind")))) continue;
            boolean hit = intent.getComponent() != null ? e.getKey().equals(intent.getComponent().getClassName())
                    : act != null && c.get("actions") instanceof List && ((List<?>) c.get("actions")).contains(act) && lab$categories(intent, c.get("filters"), act);
            if (!hit) continue;
            // a disabled component isn't offered (the manifest's enabled="false", or turned off since), unless asked for
            Integer st = mEnabled.get(e.getKey());
            boolean on = st == null || st == COMPONENT_ENABLED_STATE_DEFAULT ? !"false".equals(Res.str(c.get("enabled"))) : st == COMPONENT_ENABLED_STATE_ENABLED;
            if (!on && (flags & 0x200) == 0) continue;
            try {
                ResolveInfo r = new ResolveInfo();
                ComponentName cn = new ComponentName(Droid.res.pkg, e.getKey());
                if (kind.equals("service")) { r.serviceInfo = getServiceInfo(cn, flags); r.activityInfo = null; }
                else if (kind.equals("provider")) { r.providerInfo = getProviderInfo(cn, flags); r.activityInfo = null; }
                else if (kind.equals("receiver")) r.activityInfo = getReceiverInfo(cn, flags);
                else r.activityInfo = getActivityInfo(cn, flags);
                r.isDefault = true; r.match = 0x108000;
                l.add(r);
            } catch (NameNotFoundException x) { }
        }
        return l;
    }
    public List<ResolveInfo> queryIntentActivities(Intent intent, int flags) {
        List<ResolveInfo> l = lab$query(intent, "activity", flags);
        if (l.isEmpty() && intent.resolveActivity(this) != null) {
            // handed to iPhone (Safari, Mail, Phone, the share sheet): one answer that names that, so code reading the
            // component's package or class finds names rather than nothing
            ResolveInfo r = new ResolveInfo(); ComponentName c = intent.resolveActivity(this);
            r.activityInfo.packageName = c.getPackageName(); r.activityInfo.name = c.getClassName(); r.activityInfo.exported = true;
            r.activityInfo.applicationInfo = new ApplicationInfo(); r.activityInfo.applicationInfo.packageName = c.getPackageName(); r.activityInfo.processName = c.getPackageName();
            r.resolvePackageName = c.getPackageName(); r.isDefault = true; r.match = 0x108000;   // MATCH_CATEGORY_EMPTY | MATCH_ADJUSTMENT_NORMAL
            l.add(r);
        }
        return l;
    }
    public ResolveInfo resolveActivity(Intent intent, int flags) { List<ResolveInfo> l = queryIntentActivities(intent, flags); return l.isEmpty() ? null : l.get(0); }
    public List<ResolveInfo> queryIntentServices(Intent intent, int flags) {
        List<ResolveInfo> l = lab$query(intent, "service", flags);
        String pkg = intent.getPackage() != null ? intent.getPackage() : intent.getComponent() != null ? intent.getComponent().getPackageName() : null;
        // a service of a stand-in package (Play services, Play Store): answered by an extension
        if (l.isEmpty() && pkg != null && !pkg.equals(Droid.res.pkg) && Extensions.packageInfo(pkg, 0) != null && Extensions.binder(intent) != null) {
            ResolveInfo r = new ResolveInfo(); r.serviceInfo = new ServiceInfo(); r.serviceInfo.packageName = pkg;
            r.serviceInfo.name = intent.getComponent() != null ? intent.getComponent().getClassName() : String.valueOf(intent.getAction());
            r.serviceInfo.exported = true; r.serviceInfo.enabled = true;
            try { r.serviceInfo.applicationInfo = getApplicationInfo(pkg, 0); } catch (NameNotFoundException e) {}
            l.add(r);
        }
        return l;
    }
    public ResolveInfo resolveService(Intent intent, int flags) { List<ResolveInfo> l = queryIntentServices(intent, flags); return l.isEmpty() ? null : l.get(0); }
    public List<ResolveInfo> queryBroadcastReceivers(Intent intent, int flags) { return lab$query(intent, "receiver", flags); }
    public List<ResolveInfo> queryIntentContentProviders(Intent intent, int flags) { return lab$query(intent, "provider", flags); }
    public List<PackageInfo> getInstalledPackages(int flags) {
        List<PackageInfo> l = new ArrayList<PackageInfo>(); try { l.add(getPackageInfo(Droid.res.pkg, flags)); } catch (NameNotFoundException e) {}
        for (String p : new String[] { "com.google.android.gms", "com.android.vending" }) { PackageInfo o = Extensions.packageInfo(p, flags); if (o != null) l.add(o); }
        return l;
    }
    public List<ApplicationInfo> getInstalledApplications(int flags) { return Collections.singletonList(lab$appInfo()); }
    public boolean hasSystemFeature(String name) {
        // every iPhone screen takes five or more fingers: games pick their touch controls from the multitouch features
        // (Pixel Wheels said "Player #1: Disconnected" without them, Dec 15)
        if (name.startsWith("android.hardware.vulkan.")) return lab$vulkan();
        return name.startsWith(FEATURE_TOUCHSCREEN) || name.startsWith("android.hardware.faketouch") || name.equals("android.hardware.screen.landscape")
                || name.startsWith("android.hardware.camera") || name.startsWith("android.hardware.location") || name.equals(FEATURE_MICROPHONE)
                || name.equals(FEATURE_WIFI) || name.equals(FEATURE_BLUETOOTH) || name.startsWith("android.hardware.sensor.") || name.equals("android.hardware.faketouch") || name.equals("android.hardware.screen.portrait");
    }
    public boolean hasSystemFeature(String name, int version) {
        if (name.equals("android.hardware.vulkan.version")) return lab$vulkan() && version <= 0x402000;
        if (name.equals("android.hardware.vulkan.level") || name.equals("android.hardware.vulkan.compute")) return lab$vulkan() && version <= (name.endsWith("level") ? 1 : 0);   // Apple's GPUs have all of level 1
        return hasSystemFeature(name);
    }
    /** Vulkan 1.2 on MoltenVK, when the converter linked it in because the app's native code uses Vulkan (lab-vulkan.txt) */
    static Boolean sVulkan;
    static boolean lab$vulkan() {
        if (sVulkan == null) sVulkan = Droid.be != null && new java.io.File(Droid.be.bundleDir(), "lab-vulkan.txt").isFile();
        return sVulkan;
    }
    public FeatureInfo[] getSystemAvailableFeatures() {
        String[] names = { FEATURE_TOUCHSCREEN, "android.hardware.touchscreen.multitouch", "android.hardware.touchscreen.multitouch.distinct",
            "android.hardware.touchscreen.multitouch.jazzhand", "android.hardware.faketouch", "android.hardware.screen.landscape", "android.hardware.camera", "android.hardware.camera.any", "android.hardware.location",
            FEATURE_MICROPHONE, FEATURE_WIFI, FEATURE_BLUETOOTH, "android.hardware.screen.portrait" };
        if (lab$vulkan()) {
            FeatureInfo[] vk = new FeatureInfo[3]; String[] vn = { "android.hardware.vulkan.version", "android.hardware.vulkan.level", "android.hardware.vulkan.compute" };
            int[] vv = { 0x402000, 1, 0 };
            for (int i = 0; i < 3; i++) { vk[i] = new FeatureInfo(); vk[i].name = vn[i]; vk[i].version = vv[i]; }
            FeatureInfo[] base = lab$features(names);
            FeatureInfo[] all = new FeatureInfo[base.length + 3];
            System.arraycopy(base, 0, all, 0, base.length); System.arraycopy(vk, 0, all, base.length, 3);
            return all;
        }
        return lab$features(names);
    }
    FeatureInfo[] lab$features(String[] names) {
        FeatureInfo[] out = new FeatureInfo[names.length + 1];
        for (int i = 0; i < names.length; i++) { out[i] = new FeatureInfo(); out[i].name = names[i]; }
        out[names.length] = new FeatureInfo(); out[names.length].reqGlEsVersion = 0x30002;   // OpenGL ES 3.2, as an entry with no name
        return out;
    }
    public int checkPermission(String permission, String pkg) { return Permissions.granted(permission) ? PERMISSION_GRANTED : PERMISSION_DENIED; }
    public void setComponentEnabledSetting(ComponentName c, int state, int flags) { mEnabled.put(c.getClassName(), state); }
    private final Map<String, Integer> mEnabled = new HashMap<String, Integer>();
    public int getComponentEnabledSetting(ComponentName c) { Integer v = mEnabled.get(c.getClassName()); return v == null ? COMPONENT_ENABLED_STATE_DEFAULT : v; }
    public String getInstallerPackageName(String pkg) { return null; }
    private PackageInstaller lab$installer;
    public PackageInstaller getPackageInstaller() { if (lab$installer == null) lab$installer = new PackageInstaller(); return lab$installer; }
    public boolean canRequestPackageInstalls() { return false; }
    public InstallSourceInfo getInstallSourceInfo(String pkg) { return new InstallSourceInfo(); }
    public String[] getPackagesForUid(int uid) { return new String[] { Droid.res.pkg }; }
    public String getNameForUid(int uid) { return Droid.res.pkg; }
    public boolean isSafeMode() { return false; }
    public static final class PackageInfoFlags { final long v; private PackageInfoFlags(long v) { this.v = v; } public static PackageInfoFlags of(long v) { return new PackageInfoFlags(v); } public long getValue() { return v; } }
    // the app's own resources (the only package installed here)
    public android.content.res.Resources getResourcesForApplication(String pkg) throws NameNotFoundException { return lab$appResources(); }
    public android.content.res.Resources getResourcesForApplication(ApplicationInfo info) throws NameNotFoundException { return lab$appResources(); }
    private static android.content.res.Resources lab$appResources() { return lab.droid.Droid.app != null ? lab.droid.Droid.app.getResources() : android.content.res.Resources.getSystem(); }
    public int getApplicationEnabledSetting(String pkg) { if (!Droid.res.pkg.equals(pkg)) throw new IllegalArgumentException("Unknown package: " + pkg); return COMPONENT_ENABLED_STATE_DEFAULT; }
}
