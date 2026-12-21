package lab.droid.ios;

import lab.droid.Droid;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.foundation.*;
import org.robovm.apple.uikit.*;

/** The iPhone app: one window, one view controller, and the Android app running inside it. */
public final class Main extends UIApplicationDelegateAdapter {
    UIWindow window;

    @Override public boolean didFinishLaunching(UIApplication app, UIApplicationLaunchOptions opts) {
        CgCanvas.warmFonts((float) UIScreen.getMainScreen().getScale());   // first: its font load runs beside the app's start
        lab.natives.Lx.start();   // the app's translated native libraries (if any): constructors and JNI_OnLoad
        window = new UIWindow(UIScreen.getMainScreen().getBounds());
        Controller vc = new Controller();
        window.setRootViewController(vc);
        window.makeKeyAndVisible();
        Notifications.setup();
        INode.warmTextInput(window);
        quickActions(app);
        if (opts != null && opts.getShortcutItem() != null) { lab.droid.Shortcuts.chosen(opts.getShortcutItem().getType()); return false; }
        return true;
    }
    /** The app's Android shortcuts as the icon's quick actions (press and hold the app icon). */
    static void quickActions(final UIApplication app) {
        lab.droid.Shortcuts.publisher = new lab.droid.Shortcuts.Publisher() { public void publish(final java.util.List<String[]> items) {
            Runnable r = new Runnable() { public void run() {
                NSMutableArray<UIApplicationShortcutItem> a = new NSMutableArray<UIApplicationShortcutItem>();
                for (String[] it : items) { UIMutableApplicationShortcutItem s = new UIMutableApplicationShortcutItem(it[0], it[1]); if (it[2] != null) s.setLocalizedSubtitle(it[2]); a.add(s); }
                app.setShortcutItems(a);
            } };
            if (NSThread.isCurrentThreadMainThread()) r.run(); else NSOperationQueue.getMainQueue().addOperation(r);
        } };
    }
    @Override public void performAction(UIApplication app, UIApplicationShortcutItem item, org.robovm.objc.block.VoidBooleanBlock done) {
        lab.droid.Shortcuts.chosen(item.getType());
        if (done != null) done.invoke(true);
    }
    @Override public void willResignActive(UIApplication app) { Droid.lifecycle("pause"); }
    @Override public void didBecomeActive(UIApplication app) { Droid.lifecycle("resume"); }
    @Override public void didEnterBackground(UIApplication app) { Droid.lifecycle("stop"); }
    @Override public void willEnterForeground(UIApplication app) { Droid.lifecycle("start"); }
    @Override public void didReceiveMemoryWarning(UIApplication app) { Droid.lifecycle("lowmemory"); }
    // links into the app (its own URL schemes and https links) and push registration: lab.droid.links and IosExtras
    @Override public boolean openURL(UIApplication app, NSURL url, UIApplicationOpenURLOptions o) { if (!lab.droid.Widgets.link(url.getAbsoluteString())) lab.droid.links.Links.inbound(url.getAbsoluteString()); return true; }
    @Override public boolean continueUserActivity(UIApplication app, NSUserActivity a, org.robovm.objc.block.VoidBlock1<NSArray<UIResponder>> restore) {
        if (a.getWebpageURL() == null) return false;
        lab.droid.links.Links.inbound(a.getWebpageURL().getAbsoluteString()); return true;
    }
    @Override public void didRegisterForRemoteNotifications(UIApplication app, NSData token) { IosExtras.pushRegistered(token.getBytes(), null); }
    @Override public void didFailToRegisterForRemoteNotifications(UIApplication app, NSError e) { IosExtras.pushRegistered(null, e.getLocalizedDescription()); }
    /** a background ("content-available") push: its data goes to the app */
    @Override public void didReceiveRemoteNotification(UIApplication app, UIRemoteNotification n, org.robovm.objc.block.VoidBlock1<UIBackgroundFetchResult> done) {
        IosExtras.pushReceived(n.getDictionary());
        if (done != null) done.invoke(UIBackgroundFetchResult.NewData);
    }

    /** whether the person added this app's keyboard in Settings > General > Keyboard (the app's own setup screens ask) */
    static boolean keyboardAdded() {
        java.util.List<String> l = NSUserDefaults.getStandardUserDefaults().getStringArray("AppleKeyboards");
        String id = NSBundle.getMainBundle().getBundleIdentifier() + ".keyboard";
        return l != null && l.contains(id);
    }
    /** Lab runs only: says whether the pieces Java's TLS needs made it into the build, and why not. */
    static void netCheck() {
        String[][] checks = {{"CertPathValidator", "PKIX"}, {"CertificateFactory", "X509"}, {"KeyStore", "AndroidCAStore"}, {"KeyStore", "BKS"}};
        for (String[] c : checks) {
            try {
                Object o;
                if (c[0].equals("CertPathValidator")) o = java.security.cert.CertPathValidator.getInstance(c[1]);
                else if (c[0].equals("CertificateFactory")) o = java.security.cert.CertificateFactory.getInstance(c[1]);
                else {
                    java.security.KeyStore ks = java.security.KeyStore.getInstance(c[1]);
                    ks.load(null, null);
                    o = ks.size() + " entries";
                }
                Foundation.log("netcheck: " + c[0] + " " + c[1] + " ok (" + o + ")");
            } catch (Throwable e) {
                Foundation.log("netcheck: " + c[0] + " " + c[1] + " FAILED " + e);
                for (Throwable x = e.getCause(); x != null; x = x.getCause()) Foundation.log("netcheck:   cause " + x);
            }
        }
        try {
            javax.net.ssl.TrustManagerFactory f = javax.net.ssl.TrustManagerFactory.getInstance(javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm());
            f.init((java.security.KeyStore) null);
            for (javax.net.ssl.TrustManager m : f.getTrustManagers()) {
                String err = "";
                try {
                    java.lang.reflect.Field fe = m.getClass().getDeclaredField("err");
                    fe.setAccessible(true);
                    Object x = fe.get(m);
                    if (x != null) { err = " err=" + x; for (Throwable y = ((Throwable) x).getCause(); y != null; y = y.getCause()) err += " / cause " + y; }
                } catch (Throwable ignore) { }
                int n = m instanceof javax.net.ssl.X509TrustManager ? ((javax.net.ssl.X509TrustManager) m).getAcceptedIssuers().length : -1;
                Foundation.log("netcheck: trust manager " + m.getClass().getName() + " issuers=" + n + err);
            }
        } catch (Throwable e) {
            Foundation.log("netcheck: trust manager FAILED " + e);
        }
    }

    public static void main(String[] args) {
        if (Ext.inExtension()) { try (NSAutoreleasePool pool = new NSAutoreleasePool()) { Ext.main(args); } return; }   // the app's keyboard or share sheet entry
        lab.droid.Ime.status = new lab.droid.Ime.Status() { public boolean added() { return keyboardAdded(); } };
        if (IosPerf.ON) {
            Foundation.log("perf: probe on");   // also starts its clock here, at main()
            Thread t = new Thread(Main::netCheck, "netcheck");
            t.setDaemon(true);
            t.start();
        }
        try (NSAutoreleasePool pool = new NSAutoreleasePool()) {
            UIApplication.main(args, null, Main.class);
        }
    }
}
