package lab.droid.gms;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.ads.*;
import com.google.android.gms.ads.rewarded.RewardItem;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.*;
import java.util.*;
import lab.droid.Droid;

/**
 * Google's Android ads kit, swapped for Google's own iPhone ads kit. build.sh builds this part in (runtime/ads) only
 * for an app that uses Google's ads; the runtime's copies of the Android ads classes (AdView, InterstitialAd,
 * RewardedAd, MobileAds...) then replace the app's and come here. The developer's iPhone ad codes are in
 * droid/lab-ads.properties (written from the converter's "ads" setting): an Android ad unit is never sent to the iPhone
 * kit. With no iPhone codes, Google's own test ads show, and the run's notes say so.
 */
public final class Ads {
    private Ads() {}
    public static final int BANNER = 0, INTERSTITIAL = 1, REWARDED = 2, REWARDED_INTERSTITIAL = 3, APP_OPEN = 4, NATIVE = 5;
    static final String[] FORMAT = { "banner", "interstitial", "rewarded", "rewardedinterstitial", "appopen", "native" };
    /** Google's iPhone test ad units (developers.google.com/admob/ios/test-ads) */
    public static final String[] IOS_TEST = { "ca-app-pub-3940256099942544/2934735716", "ca-app-pub-3940256099942544/4411468910",
        "ca-app-pub-3940256099942544/1712485313", "ca-app-pub-3940256099942544/6978759866", "ca-app-pub-3940256099942544/5575463023",
        "ca-app-pub-3940256099942544/3986624511" };
    public static final String IOS_TEST_ADAPTIVE_BANNER = "ca-app-pub-3940256099942544/2435281174";
    public static final String GOOGLE_TEST_PUBLISHER = "ca-app-pub-3940256099942544";
    public static final String DOMAIN = "com.google.android.gms.ads";

    public interface Listener { void event(int what, String text, double a, double b); }

    private static Properties cfg;
    private static Handler main;
    private static final Map<Integer, Listener> listeners = new HashMap<Integer, Listener>();
    private static int next = 1;
    private static boolean started;
    private static final List<Runnable> whenStarted = new ArrayList<Runnable>();
    private static boolean ready;

    public static synchronized Properties cfg() {
        if (cfg == null) {
            cfg = new Properties();
            try { FileInputStream in = new FileInputStream(new File(Droid.be.bundleDir(), "lab-ads.properties")); try { cfg.load(in); } finally { in.close(); } }
            catch (Throwable t) { Droid.log("droid-ads: no lab-ads.properties (" + t + ")"); }
        }
        return cfg;
    }
    private static AdsHost sinked;
    /** the platform's ads kit, with this class listening to it (set before any call, consent checks included) */
    public static AdsHost host() {
        if (lab.droid.Offline.on()) return null;   // no network: every ad fails to load, as with no fill
        AdsHost h = AdsHost.Holder.host;
        if (h != null && sinked != h) { synchronized (Ads.class) { if (sinked != h) { h.sink(SINK); sinked = h; } } }
        return h;
    }
    public static synchronized Handler main() { if (main == null) main = new Handler(Looper.getMainLooper()); return main; }
    public static void onMain(Runnable r) { if (Looper.myLooper() == Looper.getMainLooper()) r.run(); else main().post(r); }
    public static void flag(String what) { Gms.flag("ads: " + what); }
    /** why no ad can load when there's no kit to ask: no network (the converter's offline setting) or no kit in the build */
    public static int noKitCode() { return lab.droid.Offline.on() ? AdRequest.ERROR_CODE_NETWORK_ERROR : AdRequest.ERROR_CODE_NO_FILL; }
    public static String noKitWhy() { return lab.droid.Offline.on() ? "Network error (offline)" : "Google's iPhone ads kit isn't in this build"; }

    public static synchronized int listen(Listener l) { int id = next++; listeners.put(id, l); return id; }
    public static synchronized void forget(int id) { listeners.remove(id); }
    private static final AdsHost.Sink SINK = new AdsHost.Sink() {
        public void event(final int id, final int what, final String text, final double a, final double b) {
            onMain(new Runnable() { public void run() { dispatch(id, what, text, a, b); } });
        }
    };
    static void dispatch(int id, int what, String text, double a, double b) {
        if (id == 0) {
            if (what == 1) { Runnable[] rs; synchronized (Ads.class) { ready = true; rs = whenStarted.toArray(new Runnable[0]); whenStarted.clear(); }
                Droid.log("droid-ads: iPhone ads kit started"); for (Runnable r : rs) r.run(); }
            else if (what == 2) Droid.log("droid-ads: consent message: " + text);
            else if (what == 3) flag("the person didn't give consent for ads, so none are requested");
            Listener l; synchronized (Ads.class) { l = listeners.get(0); }
            if (l != null) l.event(what, text, a, b);
            return;
        }
        Listener l; synchronized (Ads.class) { l = listeners.get(id); }
        if (l == null) return;
        try { l.event(what, text, a, b); } catch (Throwable t) { Droid.report("ad callback", t); }
    }

    /** start the iPhone kit once (MobileAds.initialize, or the first ad if the app never calls it); r runs once it's up */
    public static void start(Runnable r) {
        if (lab.droid.Offline.on()) { flag("the converter's offline setting is on, so no ads load (as on a phone with no network)"); if (r != null) onMain(r); return; }
        AdsHost h = host();
        if (h == null) { flag("Google's iPhone ads kit isn't in this build, so ads can't load"); if (r != null) onMain(r); return; }
        boolean go;
        synchronized (Ads.class) {
            if (ready) { if (r != null) onMain(r); return; }
            if (r != null) whenStarted.add(r);
            go = !started; started = true;
        }
        if (!go) return;
        Properties c = cfg();
        if ("1".equals(c.getProperty("test"))) flag("no iPhone ad codes were given to the converter, so Google's test ads show (they earn nothing)");
        int child = -1, under = -1; String rating = "";
        try {
            RequestConfiguration rc = MobileAds.getRequestConfiguration();
            if (rc != null) { child = rc.getTagForChildDirectedTreatment(); under = rc.getTagForUnderAgeOfConsent(); rating = rc.getMaxAdContentRating(); }
        } catch (Throwable t) { /* older kit */ }
        if (rating == null) rating = "";
        boolean consent = "auto".equals(c.getProperty("consent", "auto")) && !"1".equals(c.getProperty("ump")) && !"1".equals(c.getProperty("test"));
        boolean att = "ask".equals(c.getProperty("att"));
        Droid.log("droid-ads: starting Google's iPhone ads kit (app " + c.getProperty("app") + (consent ? ", consent message first" : "") + (att ? ", tracking prompt" : "") + ")");
        h.start(c.getProperty("devices", ""), child, under, rating, consent, att);
    }

    /** the iPhone ad unit for one of the app's Android ad units, or null (then the ad fails to load, as with no fill) */
    public static String unit(String android, int format) {
        Properties c = cfg();
        if (android != null) { String m = c.getProperty("map." + android.trim()); if (m != null && m.length() > 0) return m.trim(); }
        if (android != null && android.startsWith(GOOGLE_TEST_PUBLISHER + "/")) return IOS_TEST[format];   // Google's Android test unit: its iPhone twin
        String f = c.getProperty(FORMAT[format]);
        if (f != null && f.length() > 0) return f.trim();
        if ("1".equals(c.getProperty("test"))) return IOS_TEST[format];
        flag("no iPhone ad unit for the app's " + FORMAT[format] + " unit " + android + ": add one to the converter's ads setting (" + FORMAT[format] + "=ca-app-pub-...)");
        return null;
    }

    // ---- the app's own result objects, made the way its version of the ads kit makes them ----
    public static int androidCode(double iosCode) {
        switch ((int) iosCode) {
            case 0: case 12: return AdRequest.ERROR_CODE_INVALID_REQUEST;
            case 1: return AdRequest.ERROR_CODE_NO_FILL;
            case 2: case 5: return AdRequest.ERROR_CODE_NETWORK_ERROR;
            case 9: return 9;   // mediation no fill
            case 20: return 8;  // app id missing
            default: return AdRequest.ERROR_CODE_INTERNAL_ERROR;
        }
    }
    public static LoadAdError loadError(int code, String msg) {
        try { return new LoadAdError(code, msg, DOMAIN, null, null); }
        catch (Throwable t) {
            for (Constructor<?> k : LoadAdError.class.getDeclaredConstructors()) {
                try {
                    Class<?>[] p = k.getParameterTypes(); Object[] v = new Object[p.length];
                    for (int i = 0; i < p.length; i++) v[i] = p[i] == int.class ? (Object) code : p[i] == String.class ? (i == 1 ? msg : DOMAIN) : null;
                    k.setAccessible(true); return (LoadAdError) k.newInstance(v);
                } catch (Throwable t2) { /* next */ }
            }
            return null;
        }
    }
    public static AdError adError(int code, String msg) {
        try { return new AdError(code, msg, DOMAIN); } catch (Throwable t) { return null; }
    }
    /** AdValue has no public constructor: its own factory (an obfuscated static method taking int, String, long) */
    public static AdValue adValue(int precision, String currency, long micros) {
        try {
            for (Method m : AdValue.class.getDeclaredMethods()) {
                Class<?>[] p = m.getParameterTypes();
                if (Modifier.isStatic(m.getModifiers()) && m.getReturnType() == AdValue.class && p.length == 3 && p[0] == int.class && p[1] == String.class && p[2] == long.class) {
                    m.setAccessible(true); return (AdValue) m.invoke(null, precision, currency, micros);
                }
            }
            for (Constructor<?> k : AdValue.class.getDeclaredConstructors()) {
                Class<?>[] p = k.getParameterTypes();
                if (p.length == 3 && p[0] == int.class && p[1] == String.class && p[2] == long.class) { k.setAccessible(true); return (AdValue) k.newInstance(precision, currency, micros); }
            }
        } catch (Throwable t) { /* below */ }
        return null;
    }
    /** iPhone precision (0 unknown, 1 estimated, 2 publisher provided, 3 precise) is Android's numbering too */
    public static void paid(OnPaidEventListener l, String currency, double micros, double precision) {
        if (l == null) return;
        AdValue v = adValue((int) precision, currency == null ? "USD" : currency, (long) micros);
        if (v != null) l.onPaidEvent(v); else flag("paid events can't be passed on (this app's ads kit makes ad values another way)");
    }
    public static RewardItem reward(final String type, final double amount) {
        return new RewardItem() {
            public String getType() { return type == null ? "" : type; }
            public int getAmount() { return (int) Math.round(amount); }
        };
    }

    // ---- AdListener, any version: onAdFailedToLoad(LoadAdError) since 19.4, onAdFailedToLoad(int) before ----
    public static void failed(AdListener l, int code, String msg) {
        if (l == null) return;
        LoadAdError e = loadError(code, msg);
        try { if (e != null) { l.onAdFailedToLoad(e); return; } } catch (AbstractMethodError x) { /* old */ } catch (NoSuchMethodError x) { /* old */ }
        try { Method m = l.getClass().getMethod("onAdFailedToLoad", int.class); m.invoke(l, code); } catch (Throwable t) { /* none */ }
    }
    public static void call(Object l, String name) {
        if (l == null) return;
        try { l.getClass().getMethod(name).invoke(l); }
        catch (NoSuchMethodException e) { /* that version has no such callback */ }
        catch (InvocationTargetException e) { Droid.report("ad callback " + name, e.getCause()); }
        catch (Throwable t) { Droid.report("ad callback " + name, t); }
    }
}
