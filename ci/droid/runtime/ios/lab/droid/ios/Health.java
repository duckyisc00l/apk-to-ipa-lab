package lab.droid.ios;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lab.droid.Droid;
import lab.droid.Frames;
import org.robovm.apple.coreanimation.CADisplayLink;
import org.robovm.apple.foundation.NSObject;
import org.robovm.apple.foundation.NSProcessInfo;
import org.robovm.apple.foundation.NSProcessInfoThermalState;
import org.robovm.apple.uikit.*;
import org.robovm.objc.block.VoidBlock1;
import org.robovm.rt.bro.annotation.Bridge;
import org.robovm.rt.bro.annotation.Library;

/**
 * The phone check: what only a real iPhone can tell (heat, battery, smoothness, how quickly touches arrive), measured
 * while somebody plays, and shown when they take a screenshot. Only in test builds (the converter's HEALTH=1 puts
 * droid/lab-health.txt in the app); it samples every 10 seconds and watches the display for 2 seconds of each 20, so the
 * check itself costs next to nothing. The report is also kept as Documents/lab-health.txt.
 */
@Library("c")
final class Health {
    static { org.robovm.rt.bro.Bro.bind(Health.class); }
    @Bridge(symbol = "clock", optional = true) private static native long clock();
    @Bridge(symbol = "os_proc_available_memory", optional = true) private static native long os_proc_available_memory();
    @Bridge(symbol = "creat", optional = true) private static native int creat(org.robovm.rt.bro.ptr.BytePtr path, int mode);
    @Bridge(symbol = "dup2", optional = true) private static native int dup2(int from, int to);
    /** test builds: everything the app logs (Java and translated native code) also goes to Documents/lab-log.txt, which the
     *  Files app shows (plistextra.py shares Documents), so a real-iPhone problem with nothing on screen still leaves a log to send */
    static void logToFile() {
        try {
            int fd = creat(org.robovm.rt.bro.ptr.BytePtr.toBytePtrAsciiZ(new File(System.getenv("HOME"), "Documents/lab-log.txt").getPath()), 0644);
            if (fd >= 0 && dup2(fd, 2) >= 0) IosBackend.logErr = true;
        } catch (Throwable t) { }
    }
    static boolean on;
    private static long t0, cpu0, wall0, lastCpu, lastWall, lastFrames, lastNative, freeMin = Long.MAX_VALUE;
    private static float batt0 = -1; private static long battAt; private static int heatMax, heat0;
    private static final StringBuilder lines = new StringBuilder(); private static int n;
    private static final List<Integer> delays = new ArrayList<Integer>();
    private static final List<Float> cpus = new ArrayList<Float>(), fps = new ArrayList<Float>();
    private static long links, late, longestMs; private static double prev;
    private static Vsync vsync; private static NSObject shotObserver;

    private static IosBackend be;
    static void start(IosBackend b) {
        if (on || !new File(b.bundle, "lab-health.txt").isFile()) return;
        be = b;
        on = true; t0 = wall0 = lastWall = System.currentTimeMillis(); cpu0 = lastCpu = cpu();
        UIDevice.getCurrentDevice().setBatteryMonitoringEnabled(true);
        batt0 = UIDevice.getCurrentDevice().getBatteryLevel(); battAt = t0; heat0 = heatMax = heat();
        vsync = new Vsync(new Vsync.Tick() { public void tick(CADisplayLink l) { frame(l.getTimestamp(), l.getDuration()); } });
        shotObserver = UIApplication.Notifications.observeUserDidTakeScreenshot(new Runnable() { public void run() { show(); } });
        later(new Runnable() { public void run() { sample(); later(this, 10000); } }, 10000);
        later(new Runnable() { boolean run = true; public void run() { run = !run; prev = 0; vsync.link.setPaused(!run); later(this, run ? 2000 : 18000); } }, 5000);
        Droid.log("health: phone check on (take a screenshot to see the report)");
        if (System.getenv("SIMULATOR_DEVICE_NAME") != null) new Thread(new Runnable() { public void run() { tlsProbe(); } }, "lab-tlsprobe").start();
    }
    /** Simulator checks only: a bare TLS handshake with a few servers through the platform's TLS (a podcast feed failed to
     *  load on a real iPhone, Dec 30), logged as "tlsprobe:" lines */
    static void tlsProbe() {
        // the ClientHello this TLS sends, caught by a local listener and logged in hex (to replay it at a server elsewhere)
        try {
            final java.net.ServerSocket ss = new java.net.ServerSocket(0, 1, java.net.InetAddress.getByName("127.0.0.1"));
            new Thread(new Runnable() { public void run() {
                try { javax.net.ssl.SSLSocket k = (javax.net.ssl.SSLSocket) javax.net.ssl.SSLSocketFactory.getDefault().createSocket("127.0.0.1", ss.getLocalPort());
                      k.setSoTimeout(3000); k.startHandshake(); } catch (Throwable ignore) { }
            } }, "lab-tlsprobe-hello").start();
            java.net.Socket in = ss.accept(); in.setSoTimeout(3000);
            java.io.InputStream is = in.getInputStream(); byte[] h = new byte[5]; int n = 0; while (n < 5) { int r = is.read(h, n, 5 - n); if (r < 0) break; n += r; }
            int len = ((h[3] & 255) << 8) | (h[4] & 255); byte[] body = new byte[len]; int m = 0; while (m < len) { int r = is.read(body, m, len - m); if (r < 0) break; m += r; }
            StringBuilder hex = new StringBuilder(); for (int i = 0; i < n; i++) hex.append(String.format("%02x", h[i] & 255)); for (int i = 0; i < m; i++) hex.append(String.format("%02x", body[i] & 255));
            Droid.log("tlsprobe: hello " + hex); in.close(); ss.close();
        } catch (Throwable e) { Droid.log("tlsprobe: hello not caught " + e); }
        for (String h : new String[] { "itunes.apple.com", "feeds.simplecast.com", "www.google.com" }) {
            for (int wide = 0; wide < 2; wide++) {   // the second try also allows TLS 1.0 and 1.1, so a server's alert is read as one
                try {
                    javax.net.ssl.SSLSocket k = (javax.net.ssl.SSLSocket) javax.net.ssl.SSLSocketFactory.getDefault().createSocket(h, 443);
                    k.setSoTimeout(15000);
                    if (wide == 1) k.setEnabledProtocols(new String[] { "TLSv1", "TLSv1.1", "TLSv1.2" });
                    k.startHandshake();
                    Droid.log("tlsprobe: " + h + (wide == 1 ? " (wide)" : "") + " OK " + k.getSession().getProtocol() + " " + k.getSession().getCipherSuite());
                    k.close();
                } catch (Throwable e) {
                    String m = "tlsprobe: " + h + (wide == 1 ? " (wide)" : "") + " FAILED " + e; for (Throwable x = e.getCause(); x != null; x = x.getCause()) m += " / " + x;
                    Droid.log(m);
                }
            }
        }
    }
    private static void later(Runnable r, long ms) { be.post(r, ms); }
    private static long cpu() { try { return clock(); } catch (Throwable t) { return 0; } }
    private static int heat() { NSProcessInfoThermalState s = NSProcessInfo.getSharedProcessInfo().getThermalState(); return s == null ? 0 : (int) s.value(); }
    private static final String[] HEAT = { "normal", "warm", "hot", "too hot" };
    private static String heatName(int h) { return HEAT[Math.max(0, Math.min(3, h))]; }

    /** a display refresh: late when more than one and a half refreshes passed since the last */
    private static void frame(double at, double dur) {
        if (prev > 0) { links++; double gap = at - prev; if (dur > 0 && gap > dur * 1.5) late++; long ms = Math.round(gap * 1000); if (ms > longestMs) longestMs = ms; }
        prev = at;
    }
    /** a finger came down: how long ago the screen felt it */
    static void touch(UITouch t) {
        if (!on || t == null) return;
        int ms = (int) Math.round((NSProcessInfo.getSharedProcessInfo().getSystemUptime() - t.getTimestamp()) * 1000);
        if (ms >= 0 && ms < 5000 && delays.size() < 5000) delays.add(ms);
    }
    private static void sample() {
        long now = System.currentTimeMillis(), c = cpu(); double s = (now - lastWall) / 1000.0; if (s < 1) return;
        float load = (float) ((c - lastCpu) / 1e6 / s * 100); lastCpu = c;
        long f = Frames.count, g = 0; try { g = lab.natives.Lx.framesShown(); } catch (Throwable t) { /* no translated graphics in this app */ }
        float rate = (float) (((f - lastFrames) + (g - lastNative)) / s); lastFrames = f; lastNative = g; lastWall = now;
        long free = -1; try { free = os_proc_available_memory() >> 20; } catch (Throwable t) { /* older iOS */ }
        if (free > 0 && free < freeMin) freeMin = free;
        int h = heat(); if (h > heatMax) heatMax = h;
        cpus.add(load); fps.add(rate); n++;
        lines.append(String.format(java.util.Locale.US, "%5ds  battery %3.0f%%  heat %-7s  processor %3.0f%%  %3.0f frames/s  room left %d MB\n",
            (now - t0) / 1000, UIDevice.getCurrentDevice().getBatteryLevel() * 100, heatName(h), load, rate, free));
        if (n % 6 == 0) save();
        File ask = new File(System.getenv("HOME"), "Documents/lab-health.show");   // the Simulator check asks this way (ci/sim/run.sh "health")
        if (ask.exists()) { ask.delete(); show(); }
    }
    private static float mid(List<Float> l, double at) { if (l.isEmpty()) return 0; List<Float> s = new ArrayList<Float>(l); Collections.sort(s); return s.get((int) Math.min(s.size() - 1, s.size() * at)); }
    static String summary() {
        long mins = (System.currentTimeMillis() - t0) / 60000; float b = UIDevice.getCurrentDevice().getBatteryLevel(); StringBuilder o = new StringBuilder();
        o.append("Played ").append(mins).append(" min\n");
        o.append("Heat: ").append(heatName(heat())).append(" now, ").append(heatName(heatMax)).append(" at most (").append(heatName(heat0)).append(" at the start)\n");
        if (b < 0 || batt0 < 0) o.append("Battery: not known here\n");
        else { UIDeviceBatteryState st = UIDevice.getCurrentDevice().getBatteryState(); float used = (batt0 - b) * 100; o.append(String.format(java.util.Locale.US, "Battery: %.0f%% to %.0f%%", batt0 * 100, b * 100)); if (st == UIDeviceBatteryState.Charging || st == UIDeviceBatteryState.Full) o.append(" (on the charger, so this says nothing)"); else if (mins >= 5) o.append(String.format(java.util.Locale.US, ", about %.0f%% an hour", used * 60 / mins)); o.append('\n'); }
        o.append(String.format(java.util.Locale.US, "Processor: %.0f%% of one core (typical), %.0f%% at busy times\n", mid(cpus, 0.5), mid(cpus, 0.95)));
        if (mid(fps, 0.5) > 1) o.append(String.format(java.util.Locale.US, "Frames: %.0f a second (typical), %.0f at slow times\n", mid(fps, 0.5), mid(fps, 0.05)));
        if (links > 60) o.append(String.format(java.util.Locale.US, "Smoothness: %.1f%% of screen refreshes late, longest wait %d ms\n", late * 100.0 / links, longestMs));
        if (!delays.isEmpty()) { List<Integer> d = new ArrayList<Integer>(delays); Collections.sort(d); o.append("Touch reaches the app after ").append(d.get(d.size() / 2)).append(" ms (typical), ").append(d.get((int) Math.min(d.size() - 1, d.size() * 0.95))).append(" ms at worst, ").append(d.size()).append(" touches\n"); }
        if (freeMin != Long.MAX_VALUE) o.append("Memory still free at the tightest moment: ").append(freeMin).append(" MB\n");
        return o.toString();
    }
    static String report() {
        UIDevice d = UIDevice.getCurrentDevice(); org.robovm.apple.foundation.NSBundle bu = org.robovm.apple.foundation.NSBundle.getMainBundle();
        return "Phone check: " + bu.getBundleIdentifier() + " on iOS " + d.getSystemVersion() + (NSProcessInfo.getSharedProcessInfo().isLowPowerModeEnabled() ? ", Low Power Mode on" : "") + "\n" + summary() + "\n" + lines;
    }
    private static void save() { try { FileOutputStream o = new FileOutputStream(new File(System.getenv("HOME"), "Documents/lab-health.txt")); o.write(report().getBytes("UTF-8")); o.close(); } catch (Throwable t) { Droid.log("health: not saved: " + t); } }
    private static void show() {
        sample(); save();
        UIWindow w = UIApplication.getSharedApplication().getKeyWindow(); UIViewController vc = w == null ? null : w.getRootViewController(); if (vc == null) return;
        while (vc.getPresentedViewController() != null) vc = vc.getPresentedViewController();
        UIAlertController a = new UIAlertController("Phone check", summary(), UIAlertControllerStyle.Alert);
        a.addAction(new UIAlertAction("Copy the full report", UIAlertActionStyle.Default, new VoidBlock1<UIAlertAction>() { public void invoke(UIAlertAction x) { UIPasteboard.getGeneralPasteboard().setString(report()); } }));
        a.addAction(new UIAlertAction("Close", UIAlertActionStyle.Cancel, null));
        vc.presentViewController(a, true, null);
    }
}
