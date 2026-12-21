package lab.droid;

/**
 * The converter's "offline" setting (droid/lab-offline.txt in the bundle): the app runs as an Android phone does in
 * airplane mode. Android reports no network, host names don't resolve and connections fail with the errors Android gives
 * then, so an app or game with an offline mode of its own uses it. Nothing else changes: a licence, Play Integrity or
 * sign-in check still fails, as it would on a phone with no connection; nothing is faked.
 *
 * Covered: ConnectivityManager, everything in Java that opens a connection (HTTP clients, sockets: the iPhone build
 * stops them at the system-call layer, IosOffline), WebView pages from the internet, Google's ads. Native code that
 * opens its own connections (a game engine's C++ networking) is not covered.
 */
public final class Offline {
    private static Boolean on;

    public static boolean on() {
        Boolean o = on;
        if (o == null) {
            o = Droid.be != null && new java.io.File(Droid.be.bundleDir(), "lab-offline.txt").isFile();
            on = o;
        }
        return o;
    }

    /** cut the connections, once, at start (each backend has its own way in: lab.droid.ios.IosOffline, lab.droid.headless.HeadlessOffline) */
    static void install() {
        if (!on()) return;
        for (String c : new String[] { "lab.droid.ios.IosOffline", "lab.droid.headless.HeadlessOffline" }) {
            try { Class.forName(c).getMethod("install").invoke(null); Droid.log("droid: offline (the converter's setting): no network, as in airplane mode"); return; }
            catch (ClassNotFoundException e) { /* the other backend */ }
            catch (Throwable t) { Droid.log("droid: offline setting: " + t); return; }
        }
    }

    private Offline() {}
}
