package lab.droid.ios;

import lab.droid.Droid;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.foundation.*;
import org.robovm.apple.uikit.*;

/** The iPhone app: one window, one view controller, and the Android app running inside it. */
public final class Main extends UIApplicationDelegateAdapter {
    UIWindow window;

    @Override public boolean didFinishLaunching(UIApplication app, UIApplicationLaunchOptions opts) {
        window = new UIWindow(UIScreen.getMainScreen().getBounds());
        Controller vc = new Controller();
        window.setRootViewController(vc);
        window.makeKeyAndVisible();
        Notifications.setup();
        return true;
    }
    @Override public void willResignActive(UIApplication app) { Droid.lifecycle("pause"); }
    @Override public void didBecomeActive(UIApplication app) { Droid.lifecycle("resume"); }
    @Override public void didEnterBackground(UIApplication app) { Droid.lifecycle("stop"); }
    @Override public void willEnterForeground(UIApplication app) { Droid.lifecycle("start"); }
    @Override public void didReceiveMemoryWarning(UIApplication app) { Droid.lifecycle("lowmemory"); }
    // links into the app (its own URL schemes and https links) and push registration: lab.droid.links and IosExtras
    @Override public boolean openURL(UIApplication app, NSURL url, UIApplicationOpenURLOptions o) { lab.droid.links.Links.inbound(url.getAbsoluteString()); return true; }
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

    public static void main(String[] args) {
        try (NSAutoreleasePool pool = new NSAutoreleasePool()) {
            UIApplication.main(args, null, Main.class);
        }
    }
}
