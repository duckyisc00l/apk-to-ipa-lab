package lab.droid.ios;

import java.io.File;
import org.robovm.apple.foundation.*;
import org.robovm.objc.ObjCClass;
import org.robovm.objc.ObjCObject;
import org.robovm.apple.uikit.UIViewController;
import org.robovm.rt.bro.Bro;
import org.robovm.rt.bro.Struct;
import org.robovm.rt.bro.annotation.Bridge;
import org.robovm.rt.bro.annotation.Library;
import org.robovm.rt.bro.ptr.BytePtr;

/**
 * The app's iPhone extensions: its keyboard (an Android keyboard app) and its share sheet entry. Each extension carries
 * a copy of the app's own program; at start it sees that it runs inside an .appex and hands over to Apple's extension
 * main instead of starting the app, which then makes the extension's view controller (KeyboardVC, ShareVC). The app's
 * files (droid/) are read from the app around the extension, and its data is kept in the app group both share.
 */
@Library("Foundation")
public final class Ext {
    static { Bro.bind(Ext.class); }
    @Bridge(symbol = "NSExtensionMain", optional = true) private static native int NSExtensionMain(int argc, BytePtr.BytePtrPtr argv);

    private static Boolean in;
    /** running as an extension (keyboard, share sheet), not as the app */
    public static boolean inExtension() {
        if (in == null) { String p = NSBundle.getMainBundle().getBundlePath(); in = p != null && p.endsWith(".appex"); }
        return in;
    }
    /** the app's own bundle: around the extension (App.app/PlugIns/X.appex), or the main bundle */
    public static File appBundle() {
        File b = new File(NSBundle.getMainBundle().getBundlePath());
        if (inExtension()) { File plugins = b.getParentFile(); if (plugins != null && plugins.getParentFile() != null) return plugins.getParentFile(); }
        return b;
    }
    /** the app group the app and its extensions share: the one a sideloading app gave it (ALTAppGroups), else the converter's */
    private static Boolean kb;
    /** running as a keyboard extension (its Info.plist's extension point is Apple's keyboard service) */
    static boolean isKeyboard() {
        if (kb == null) {
            boolean k = false;
            try {
                if (inExtension()) {
                    NSObject e = NSBundle.getMainBundle().getInfoDictionary().get(new NSString("NSExtension"));
                    if (e instanceof NSDictionary) { NSObject p = ((NSDictionary<?, ?>) e).get(new NSString("NSExtensionPointIdentifier")); k = p != null && p.toString().equals("com.apple.keyboard-service"); }
                }
            } catch (Throwable t) { /* not a keyboard */ }
            kb = k;
        }
        return kb;
    }
    static String group() {
        for (NSBundle b : new NSBundle[] { NSBundle.getMainBundle() }) {
            NSDictionary<?, ?> d = b.getInfoDictionary(); if (d == null) continue;
            NSObject alt = d.get(new NSString("ALTAppGroups"));
            if (alt instanceof NSArray && ((NSArray<?>) alt).size() > 0) return ((NSArray<?>) alt).get(0).toString();
            NSObject g = d.get(new NSString("LabAppGroup"));
            if (g != null) return g.toString();
        }
        return null;
    }
    private static File data;
    /** where the app keeps its Android data: the app group's folder when the app has extensions and the group is
     *  reachable (a keyboard reaches it only with Full Access), else the app's (or extension's) own Documents */
    static synchronized File dataDir() {
        if (data != null) return data;
        NSURL docs = NSFileManager.getDefaultManager().getURLsForDirectory(NSSearchPathDirectory.DocumentDirectory, NSSearchPathDomainMask.UserDomainMask).get(0);
        File own = new File(docs.getPath(), "droid-data");
        File shared = null;
        String g = group();
        if (g != null) {
            try {
                NSURL u = NSFileManager.getDefaultManager().getContainerURLForSecurityApplication(g);
                if (u != null) {
                    File s = new File(u.getPath(), "droid-data"); s.mkdirs();
                    File probe = new File(s, ".lab-probe");
                    if (s.isDirectory() && (probe.exists() || probe.createNewFile())) shared = s;
                }
            } catch (Throwable t) { Foundation.log("droid: app group " + g + " not reachable: " + t); }
        }
        if (shared != null) {
            // the app's data from before it had a group moves there once, so the app and its keyboard see the same settings
            String[] in = shared.list();
            if (!inExtension() && own.isDirectory() && (in == null || in.length <= 1)) {
                String[] old = own.list();
                if (old != null) for (String n : old) new File(own, n).renameTo(new File(shared, n));
            }
            data = shared;
        } else data = own;
        data.mkdirs();
        Foundation.log("droid: data in " + (data == shared ? "the app group " + g : "this " + (inExtension() ? "extension" : "app") + "'s own folder"));
        return data;
    }

    @Library("LabExt")
    static final class Swift { @Bridge(symbol = "lab_ext_set_hook") static native void lab_ext_set_hook(@org.robovm.rt.bro.annotation.Pointer long hook); }

    private static final java.util.Map<Long, Object> HOSTS = new java.util.HashMap<Long, Object>();
    /** an event of LabKeyboard or LabShare (0 viewDidLoad, 1 viewDidLayoutSubviews, 2 viewWillAppear, 3 viewDidDisappear,
     *  4 textDidChange, 5 selectionDidChange, 6 didReceiveMemoryWarning), after UIKit's own handling */
    @org.robovm.rt.bro.annotation.Callback
    static void hook(int event, @org.robovm.rt.bro.annotation.Pointer long self) {
        try {
            Object h = HOSTS.get(self);
            if (h == null) {
                UIViewController c = ObjCObject.toObjCObject(UIViewController.class, self, 0);
                if (c instanceof org.robovm.apple.uikit.UIInputViewController) h = new KeyboardVC((org.robovm.apple.uikit.UIInputViewController) c);
                else h = new ShareVC(c);
                HOSTS.put(self, h);
            }
            if (h instanceof KeyboardVC) {
                KeyboardVC k = (KeyboardVC) h;
                switch (event) { case 0: k.viewDidLoad(); break; case 1: k.viewDidLayoutSubviews(); break; case 2: k.viewWillAppear(); break;
                    case 3: k.viewDidDisappear(); break; case 4: k.textDidChange(); break; case 5: k.selectionDidChange(); break; case 6: k.didReceiveMemoryWarning(); break; }
            } else {
                ShareVC v = (ShareVC) h;
                switch (event) { case 0: v.viewDidLoad(); break; case 1: v.viewDidLayoutSubviews(); break; case 6: lab.droid.Droid.lifecycle("lowmemory"); break; default: break; }
            }
        } catch (Throwable t) { Foundation.log("droid-crash: extension event " + event + ": " + t); }
    }

    /** main(): the extension's start, in place of UIApplication.main */
    static void main(String[] args) {
        // the classes Apple's extension main makes by name from Info.plist (NSExtensionPrincipalClass)
        try {
            byte[] list = org.robovm.rt.VM.getRuntimeData("org.robovm.apple.uikit.UIApplication.preloadClasses");
            if (list != null) for (String c : new String(list, "UTF8").split(",")) {
                if (c.isEmpty()) continue;
                try { @SuppressWarnings("unchecked") Class<? extends ObjCObject> k = (Class<? extends ObjCObject>) Class.forName(c); ObjCClass.registerCustomClass(k); }
                catch (Throwable t) { Foundation.log("droid: extension class " + c + ": " + t); }
            }
        } catch (Throwable t) { Foundation.log("droid: extension classes: " + t); }
        // the view controllers iOS makes by name (LabKeyboard, LabShare) are small Swift classes beside the program:
        // they hand their events to hook() below
        try {
            Bro.addSearchPath(NSBundle.getMainBundle().getBundlePath());
            Bro.bind(Swift.class);
            Swift.lab_ext_set_hook(org.robovm.rt.VM.getCallbackMethodImpl(Ext.class.getDeclaredMethod("hook", int.class, long.class)));
        } catch (Throwable t) { Foundation.log("droid-crash: extension: the Swift part (libLabExt.dylib) didn't load: " + t); }
        if (System.getenv("ROBOVM_LAUNCH_MODE") == null) {
            System.setErr(new FoundationLogPrintStream()); System.setOut(new FoundationLogPrintStream());
        }
        String exe = NSBundle.getMainBundle().getExecutablePath();
        String[] all = new String[args.length + 1]; all[0] = exe == null ? "extension" : exe; System.arraycopy(args, 0, all, 1, args.length);
        BytePtr.BytePtrPtr argv = Struct.allocate(BytePtr.BytePtrPtr.class, all.length + 1);
        for (int i = 0; i < all.length; i++) argv.next(i).set(BytePtr.toBytePtrAsciiZ(all[i]));
        Foundation.log("droid: extension " + NSBundle.getMainBundle().getBundleIdentifier() + " starting");
        NSExtensionMain(all.length, argv);
    }
}
