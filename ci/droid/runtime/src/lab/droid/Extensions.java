package lab.droid;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.IBinder;
import java.util.*;

/**
 * Optional parts (GMS-lite, links to other apps, location, OpenGL ES...) plug in here, so the core runtime doesn't depend
 * on them. Each part is a class with a static install() method: the built-in ones below are tried at launch (a part
 * the build left out is skipped), then any listed in res.json "extensions".
 */
public final class Extensions {
    /** the platform part first (it sets Extras), then the features that use it */
    static final String[] BUILT_IN = {
        "lab.droid.ios.IosExtras", "lab.droid.headless.HeadlessExtras", "lab.droid.ios.IosSensors", "lab.droid.headless.HeadlessSensors",
        "lab.droid.ios.IosAds", "lab.droid.headless.HeadlessAds", "lab.droid.links.Links", "lab.droid.gms.Gms",
    };

    public interface ServiceFactory { Object create(Context c, String name); }
    /** an implicit (or other-app) startActivity the runtime can't start itself: return true when handled */
    public interface IntentHandler { boolean handle(Intent intent, int requestCode, Activity from); }
    /** bindService to another app's service (Google Play services, Play Store billing...): an IBinder, or null */
    public interface BinderProvider { IBinder bind(Intent intent); }
    /** startService or sendBroadcast addressed to another app's package (how = "service" or "broadcast"): true when handled */
    public interface Outbound { boolean send(Intent intent, String how); }
    /** another "installed" package this runtime stands in for: its PackageInfo, or null */
    public interface PackageProvider { PackageInfo info(String packageName, int flags); }

    private static final List<ServiceFactory> sFactories = new ArrayList<ServiceFactory>();
    private static final List<IntentHandler> sIntents = new ArrayList<IntentHandler>();
    private static final List<BinderProvider> sBinders = new ArrayList<BinderProvider>();
    private static final List<PackageProvider> sPackages = new ArrayList<PackageProvider>();
    private static final List<Outbound> sOutbound = new ArrayList<Outbound>();
    private static final Set<String> sStarted = new LinkedHashSet<String>();

    public static void addServices(ServiceFactory f) { sFactories.add(f); }
    /** handlers added later are asked first (a feature part can take an intent before the general links part) */
    public static void addIntentHandler(IntentHandler h) { sIntents.add(0, h); }
    public static void addBinders(BinderProvider p) { sBinders.add(p); }
    public static void addPackages(PackageProvider p) { sPackages.add(p); }
    public static void addOutbound(Outbound o) { sOutbound.add(o); }
    public static boolean outbound(Intent i, String how) {
        for (Outbound o : sOutbound) { try { if (o.send(i, how)) return true; } catch (Throwable t) { Droid.report(how + " " + i.getAction(), t); return true; } }
        return false;
    }

    static Object service(Context c, String name) { for (ServiceFactory f : sFactories) { Object o = f.create(c, name); if (o != null) return o; } return null; }
    /** route an intent no activity of the app handles; true when a part took it */
    public static boolean intent(Intent i, int requestCode, Activity from) {
        for (IntentHandler h : new ArrayList<IntentHandler>(sIntents)) {
            try { if (h.handle(i, requestCode, from)) return true; } catch (Throwable t) { Droid.report("intent " + i.getAction(), t); return true; }
        }
        return false;
    }
    public static IBinder binder(Intent i) { for (BinderProvider p : sBinders) { IBinder b = p.bind(i); if (b != null) return b; } return null; }
    public static PackageInfo packageInfo(String pkg, int flags) { for (PackageProvider p : sPackages) { PackageInfo i = p.info(pkg, flags); if (i != null) return i; } return null; }
    public static boolean started(String cls) { return sStarted.contains(cls); }

    /** start the built-in parts that are in the app, then the ones the build listed (by class name, each with a static install()) */
    static void startAll(List<Object> names) {
        List<Object> all = new ArrayList<Object>(Arrays.asList((Object[]) BUILT_IN));
        if (names != null) all.addAll(names);
        for (Object n : all) {
            String cls = String.valueOf(n);
            if (sStarted.contains(cls)) continue;
            Class<?> c;
            try { c = Class.forName(cls); } catch (Throwable t) { continue; }   // not in this build (or for the other platform)
            try { c.getMethod("install").invoke(null); sStarted.add(cls); }
            catch (Throwable t) { Throwable e = t.getCause() != null ? t.getCause() : t; Droid.log("droid: extension " + cls + " failed: " + e); }
        }
    }
}
