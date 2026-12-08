package lab.droid;

import android.content.Context;
import java.util.*;

/**
 * Optional parts (GMS-lite, media, web, sensors, location...) register system services here, so the core runtime
 * doesn't depend on them. Each extension class is listed in res.json "extensions" and started at launch.
 */
public final class Extensions {
    public interface ServiceFactory { Object create(Context c, String name); }
    private static final List<ServiceFactory> sFactories = new ArrayList<ServiceFactory>();
    public static void addServices(ServiceFactory f) { sFactories.add(f); }
    static Object service(Context c, String name) { for (ServiceFactory f : sFactories) { Object o = f.create(c, name); if (o != null) return o; } return null; }
    /** start the extensions the build put in the app (by class name, each with a static install() method) */
    static void startAll(List<Object> names) {
        if (names == null) return;
        for (Object n : names) {
            try { Class.forName(String.valueOf(n)).getMethod("install").invoke(null); }
            catch (Throwable t) { Droid.log("droid: extension " + n + " failed: " + t); }
        }
    }
}
