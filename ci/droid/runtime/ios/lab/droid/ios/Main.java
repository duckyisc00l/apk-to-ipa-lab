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

    public static void main(String[] args) {
        if (IosPerf.ON) Foundation.log("perf: probe on");   // also starts its clock here, at main()
        try (NSAutoreleasePool pool = new NSAutoreleasePool()) {
            UIApplication.main(args, null, Main.class);
        }
    }
}
