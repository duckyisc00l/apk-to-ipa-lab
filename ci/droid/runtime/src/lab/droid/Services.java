package lab.droid;

import android.app.Service;
import android.content.*;
import android.os.IBinder;
import java.util.*;

/** Services run inside the app on the main thread for as long as the app is open. */
public final class Services {
    private static final Map<String, Service> sRunning = new HashMap<String, Service>();
    private static final Map<ServiceConnection, Object[]> sBound = new HashMap<ServiceConnection, Object[]>();
    private static int sStartId;
    private static String name(Intent i) {
        if (i.getComponent() != null) return i.getComponent().getClassName();
        if (i.getPackage() != null && !i.getPackage().equals(Droid.res.pkg)) return null;
        return i.getAction() == null ? null : android.content.pm.PackageManager.lab$find("service", i.getAction());   // an implicit intent for one of the app's own services
    }
    private static boolean foreign(Intent i) {
        String p = i.getComponent() != null ? i.getComponent().getPackageName() : i.getPackage();
        return p != null && !p.equals(Droid.res.pkg) && (i.getComponent() == null || !i.getComponent().getClassName().startsWith(Droid.res.pkg));
    }
    public static Service get(String cls) {
        Service s = sRunning.get(cls);
        if (s != null) return s;
        try { s = (Service) Class.forName(cls).newInstance(); } catch (Throwable t) { Droid.log("droid: can't create service " + cls + ": " + t); return null; }
        s.lab$attach(Droid.app);
        sRunning.put(cls, s);
        final Service fs = s;
        Droid.guard("Service.onCreate", new Runnable() { public void run() { fs.onCreate(); } });
        return s;
    }
    public static ComponentName start(Context c, final Intent intent) {
        if (foreign(intent)) {   // another app's service (Google Play services): a stand-in from an extension, if any
            if (Extensions.outbound(intent, "service")) return intent.getComponent() != null ? intent.getComponent() : new ComponentName(intent.getPackage(), String.valueOf(intent.getAction()));
            Droid.missing("startService " + intent.getAction() + " " + intent.getPackage());
            return null;
        }
        final String cls = name(intent);
        if (cls == null) { Droid.missing("implicit service intent " + intent.getAction()); return null; }
        Droid.runOnMain(new Runnable() { public void run() {
            final Service s = get(cls); if (s == null) return;
            final int id = ++sStartId;
            Droid.guard("onStartCommand", new Runnable() { public void run() { s.onStartCommand(intent, 0, id); } });
        }});
        return intent.getComponent();
    }
    public static boolean stop(Intent intent) { String cls = name(intent); return cls != null && stopNamed(cls); }
    public static void stopSelf(Service s) { for (Map.Entry<String, Service> e : new HashMap<String, Service>(sRunning).entrySet()) if (e.getValue() == s) stopNamed(e.getKey()); }
    static boolean stopNamed(String cls) {
        final Service s = sRunning.remove(cls); if (s == null) return false;
        Droid.guard("Service.onDestroy", new Runnable() { public void run() { s.onDestroy(); } });
        return true;
    }
    public static boolean bind(Context c, final Intent intent, final ServiceConnection conn) {
        final String cls = name(intent);
        if (cls == null || foreign(intent)) {
            // another app's service (Google Play services, Play Store billing...): a stand-in from an extension, if any
            final IBinder ext = Extensions.binder(intent);
            if (ext == null) { if (cls == null) Droid.missing("bindService " + intent.getAction() + " " + intent.getPackage()); return false; }
            final ComponentName cn = intent.getComponent() != null ? intent.getComponent() : new ComponentName(intent.getPackage() == null ? "ext" : intent.getPackage(), String.valueOf(intent.getAction()));
            sBound.put(conn, new Object[] { null, intent });
            Droid.be.post(new Runnable() { public void run() { Droid.guard("onServiceConnected", new Runnable() { public void run() { conn.onServiceConnected(cn, ext); } }); } }, 0);
            return true;
        }
        Droid.be.post(new Runnable() { public void run() {
            final Service s = get(cls); if (s == null) return;
            final IBinder[] b = new IBinder[1];
            Droid.guard("onBind", new Runnable() { public void run() { b[0] = s.onBind(intent); } });
            sBound.put(conn, new Object[] { cls, intent });
            final ComponentName cn = new ComponentName(Droid.res.pkg, cls);
            if (b[0] != null) Droid.guard("onServiceConnected", new Runnable() { public void run() { conn.onServiceConnected(cn, b[0]); } });
            else Droid.guard("onNullBinding", new Runnable() { public void run() { conn.onNullBinding(cn); } });
        }}, 0);
        return true;
    }
    public static void unbind(ServiceConnection conn) {
        Object[] b = sBound.remove(conn); if (b == null || b[0] == null) return;
        final Service s = sRunning.get(b[0]); final Intent i = (Intent) b[1];
        if (s != null) Droid.guard("onUnbind", new Runnable() { public void run() { s.onUnbind(i); } });
    }
}
