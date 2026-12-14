package android.os;

import java.util.HashMap;
import java.util.Map;

/**
 * Android's system properties, a hidden class apps and libraries reach by reflection (Firebase, F-Droid clients,
 * device checks). It answers the build properties from Build, keeps what the app sets for itself, and gives the
 * caller's default for anything else, as a property that isn't set does on Android.
 */
public class SystemProperties {
    public static final int PROP_VALUE_MAX = 91;
    private static final Map<String, String> sProps = new HashMap<String, String>();
    private static final java.util.List<Runnable> sCallbacks = new java.util.ArrayList<Runnable>();
    static {
        sProps.put("ro.build.version.sdk", String.valueOf(Build.VERSION.SDK_INT));
        sProps.put("ro.build.version.release", Build.VERSION.RELEASE);
        sProps.put("ro.build.version.codename", Build.VERSION.CODENAME);
        sProps.put("ro.build.fingerprint", Build.FINGERPRINT);
        sProps.put("ro.build.type", Build.TYPE);
        sProps.put("ro.build.tags", Build.TAGS);
        sProps.put("ro.product.model", Build.MODEL);
        sProps.put("ro.product.brand", Build.BRAND);
        sProps.put("ro.product.manufacturer", Build.MANUFACTURER);
        sProps.put("ro.product.device", Build.DEVICE);
        sProps.put("ro.product.name", Build.PRODUCT);
        sProps.put("ro.product.cpu.abi", Build.CPU_ABI);
        sProps.put("ro.hardware", Build.HARDWARE);
        sProps.put("ro.debuggable", "0");
        sProps.put("ro.secure", "1");
        sProps.put("persist.sys.locale", java.util.Locale.getDefault().toString().replace("_", "-"));
    }
    private SystemProperties() {}
    public static synchronized String get(String key) { String v = sProps.get(key); return v == null ? "" : v; }
    public static synchronized String get(String key, String def) { String v = sProps.get(key); return v == null || v.isEmpty() ? def : v; }
    public static int getInt(String key, int def) { try { return Integer.parseInt(get(key).trim()); } catch (NumberFormatException e) { return def; } }
    public static long getLong(String key, long def) { try { return Long.parseLong(get(key).trim()); } catch (NumberFormatException e) { return def; } }
    public static boolean getBoolean(String key, boolean def) {
        String v = get(key).trim();
        if (v.equals("1") || v.equals("y") || v.equals("yes") || v.equals("on") || v.equals("true")) return true;
        if (v.equals("0") || v.equals("n") || v.equals("no") || v.equals("off") || v.equals("false")) return false;
        return def;
    }
    /** only the app's own copy changes: ro.* stay as built, as on Android */
    public static void set(String key, String val) {
        if (key == null || key.startsWith("ro.")) return;
        synchronized (SystemProperties.class) { if (val == null || val.isEmpty()) sProps.remove(key); else sProps.put(key, val); }
        callChangeCallbacks();
    }
    public static void addChangeCallback(Runnable r) { synchronized (sCallbacks) { sCallbacks.add(r); } }
    public static void removeChangeCallback(Runnable r) { synchronized (sCallbacks) { sCallbacks.remove(r); } }
    private static void callChangeCallbacks() { Runnable[] rs; synchronized (sCallbacks) { rs = sCallbacks.toArray(new Runnable[0]); } for (Runnable r : rs) r.run(); }
    public static String digestOf(String... keys) { StringBuilder b = new StringBuilder(); for (String k : keys) b.append(k).append('=').append(get(k)).append('\n'); return Integer.toHexString(b.toString().hashCode()); }
}
