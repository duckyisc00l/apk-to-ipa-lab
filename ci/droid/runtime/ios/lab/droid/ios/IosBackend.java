package lab.droid.ios;

import android.view.View;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import lab.droid.*;
import org.robovm.apple.coreanimation.CADisplayLink;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.dispatch.DispatchQueue;
import org.robovm.apple.foundation.*;
import org.robovm.apple.uikit.*;

/** The Android-lite runtime on UIKit. Sizes cross the boundary in Android pixels: points x screen scale. */
public final class IosBackend implements Backend {
    UIViewController vc; UIView content; final float density; final File bundle, data;
    /** inside a keyboard extension: the screen's sums stay the phone's, while the views fill the keyboard area */
    final boolean keyboard;
    INode root; Runnable back; String orientation = "any";

    static {   // the phone's languages, for the app's texts and Java's default locale (lab.droid.Droid.language)
        try {
            java.util.List<String> l = org.robovm.apple.foundation.NSLocale.getPreferredLanguages();
            StringBuilder b = new StringBuilder(); if (l != null) for (String x : l) { if (b.length() > 0) b.append(','); b.append(x); }
            if (b.length() > 0) System.setProperty("lab.languages", b.toString());
            String c = org.robovm.apple.foundation.NSLocale.getCurrentLocale().getCountryCode();
            if (c != null) System.setProperty("lab.region", c);
        } catch (Throwable t) { System.err.println("droid: languages not read: " + t); }
    }
    private static boolean readerWatched;
    private static long axPosted;
    /** VoiceOver on or off (DROID_SCREEN_READER=1 says on, for the lab's Simulator checks): Android's AccessibilityManager
     *  follows it, and an app's virtual accessibility tree (Flutter, Compose) is offered to it (INode.virtualAx) */
    static void screenReader() {
        if (readerWatched) return; readerWatched = true;
        // the lab's checks say a screen reader is on with -LabScreenReader YES at launch (the DROID_SCREEN_READER variable
        // didn't always reach the app); a real phone goes by VoiceOver
        boolean f = "1".equals(System.getenv("DROID_SCREEN_READER"));
        try { f = f || org.robovm.apple.foundation.NSUserDefaults.getStandardUserDefaults().getBoolean("LabScreenReader"); } catch (Throwable t) { }
        final boolean forced = f;
        Droid.a11yHook = new Runnable() { public void run() {
            INode.AXGEN++;
            long now = System.currentTimeMillis(); if (now - axPosted < 300) return; axPosted = now;   // at most a few times a second
            DispatchQueue.getMainQueue().after(300, TimeUnit.MILLISECONDS, new Runnable() { public void run() {
                INode.AXGEN++;
                try { UIAccessibilityGlobals.postNotification(UIAccessibilityNotification.LayoutChangedNotification, null); } catch (Throwable t) { }
            } });
        } };
        try {
            Droid.setScreenReader(forced || UIAccessibilityGlobals.isVoiceOverRunning());
            UIAccessibility.Notifications.observeVoiceOverStatusChanged(new Runnable() { public void run() {
                Droid.setScreenReader(forced || UIAccessibilityGlobals.isVoiceOverRunning()); INode.AXGEN++;
            } });
        } catch (Throwable t) { Droid.log("droid: screen reader state not read: " + t); }
    }
    IosBackend(UIViewController vc, UIView content) {
        if (lab.droid.Leaks.ON) lab.droid.Leaks.probe = new lab.droid.Leaks.Probe() { public String probe(Object a) { return INode.probe(a); } };
        this.vc = vc; this.content = content;
        keyboard = vc instanceof UIInputViewController;
        density = (float) UIScreen.getMainScreen().getScale();
        bundle = new File(Ext.appBundle(), "droid");   // an extension reads the app's own files
        data = Ext.dataDir();
        IosPerf.start(); heat();
        screenReader();
        NSNotificationCenter.getDefaultCenter().addObserver(new NSString("NSProcessInfoThermalStateDidChangeNotification"), null, NSOperationQueue.getMainQueue(), new org.robovm.objc.block.VoidBlock1<NSNotification>() { public void invoke(NSNotification n) { heat(); } });
        // test builds only (droid/lab-health.txt): the class itself isn't touched otherwise, as loading it binds the C
        // library by name (0.8 s on the main thread before the first frame, AntennaPod on a CI Simulator, Dec 28)
        if (!keyboard && new File(bundle, "lab-health.txt").isFile()) {
            Health.logToFile();
            org.robovm.apple.foundation.NSOperationQueue.getMainQueue().addOperation(new Runnable() { public void run() { Health.start(IosBackend.this); } });
        }
    }
    /** how hot the iPhone is, for games that turn their quality down by it (android.os.PowerManager) */
    static void heat() {
        try { NSProcessInfoThermalState t = NSProcessInfo.getSharedProcessInfo().getThermalState(); int v = t == null ? 0 : (int) t.value(); android.os.PowerManager.lab$thermal(v <= 1 ? v : v + 1); }
        catch (Throwable e) { /* stays at none */ }
    }
    static void trimImages() { IMAGES.clear(); }
    /** a keyboard extension: iOS makes a new view controller each time the keyboard comes back; the running app moves into it */
    void rehost(UIViewController v, UIView c) {
        vc = v; content = c;
        if (root != null) { root.real().removeFromSuperview(); content.addSubview(root.real()); }
    }

    public NView create(String kind, View owner) { return new INode(this, kind, owner); }
    public void setRoot(NView r) {
        if (root != null) root.view.removeFromSuperview();
        root = (INode) r; content.addSubview(root.real()); INode.axCheckLater(root);
    }
    private float refresh;
    public float refreshRate() {
        if (refresh <= 0) { try { refresh = (float) org.robovm.apple.uikit.UIScreen.getMainScreen().getMaximumFramesPerSecond(); } catch (Throwable t) { refresh = 60; } if (refresh <= 0) refresh = 60; }
        return refresh;
    }
    public float density() { return density; }
    public int screenWidth() { return Math.round((float) content.getBounds().getWidth() * density); }
    public int screenHeight() {
        if (keyboard) { CGRect s = UIScreen.getMainScreen().getBounds(); return Math.round((float) (content.getBounds().getWidth() > s.getWidth() ? s.getWidth() : s.getHeight()) * density); }
        return Math.round((float) content.getBounds().getHeight() * density);
    }
    // Posted work waits in Java queues; GCD only ever gets the two runnables below. MobiVM wraps every Runnable it hands
    // to GCD in a new block that keeps the Runnable, so posting the app's own runnables kept whatever they held.
    private static final java.util.concurrent.ConcurrentLinkedQueue<Runnable> NOW = new java.util.concurrent.ConcurrentLinkedQueue<Runnable>();
    private static final java.util.concurrent.atomic.AtomicBoolean drainAsked = new java.util.concurrent.atomic.AtomicBoolean();
    private static final class Timed implements Comparable<Timed> {
        final long due, seq; final Runnable r;
        Timed(long due, long seq, Runnable r) { this.due = due; this.seq = seq; this.r = r; }
        public int compareTo(Timed o) { return due != o.due ? (due < o.due ? -1 : 1) : (seq < o.seq ? -1 : seq > o.seq ? 1 : 0); }
    }
    private static final java.util.PriorityQueue<Timed> LATER = new java.util.PriorityQueue<Timed>();
    private static long seq, wakeAt = Long.MAX_VALUE;   // (under LATER) when the one GCD timer that is out fires
    private final Runnable DRAIN = new Runnable() { public void run() {
        drainAsked.set(false);
        Runnable r; int n = 0;
        while (n++ < 500 && (r = NOW.poll()) != null) runPosted(r);
        if (!NOW.isEmpty() && drainAsked.compareAndSet(false, true)) DispatchQueue.getMainQueue().async(this);   // lets touches in between
    } };
    private final Runnable DUE = new Runnable() { public void run() {
        java.util.ArrayList<Runnable> run = new java.util.ArrayList<Runnable>();
        synchronized (LATER) {
            wakeAt = Long.MAX_VALUE;
            long now = System.nanoTime();
            while (!LATER.isEmpty() && LATER.peek().due - now <= 500000L) run.add(LATER.poll().r);   // within half a millisecond
            wake();
        }
        for (Runnable r : run) runPosted(r);
    } };
    /** (under LATER) one GCD timer out, for the earliest waiting runnable */
    private void wake() {
        if (LATER.isEmpty()) return;
        long due = LATER.peek().due;
        if (due >= wakeAt) return;
        wakeAt = due;
        long ms = Math.max(0, (due - System.nanoTime() + 999999L) / 1000000L);
        DispatchQueue.getMainQueue().after(ms, TimeUnit.MILLISECONDS, DUE);
    }
    private void runPosted(Runnable r) {
        if (Droid.perf) { long t = System.nanoTime(); guard(r); Droid.perfPosted += System.nanoTime() - t; } else guard(r);
    }
    public void post(final Runnable r, long delayMs) {
        if (delayMs <= 0) {
            NOW.add(r);
            if (drainAsked.compareAndSet(false, true)) DispatchQueue.getMainQueue().async(DRAIN);
            return;
        }
        synchronized (LATER) { LATER.add(new Timed(System.nanoTime() + delayMs * 1000000L, seq++, r)); wake(); }
    }
    // ---- frames: Android's vsync on the display's refresh (120 Hz on ProMotion), paused while nothing waits ----
    // A link that never calls back, or crawls (a Simulator with no window on screen runs it at about 1 Hz), must not make
    // the app feel slow: then frames go to timers paced at 60 Hz instead.
    private Vsync vs; private volatile Runnable frame; private boolean linkOn, noLink; private int idle, slow;
    private volatile long asked, pinged; private long lastTimed; private int checks = 40;
    // early on, each ask also pings the main queue: a link that comes >100 ms after the ask while the main thread was free
    // (the ping ran within 20 ms) is crawling, not just late behind busy work. 40 frames, then no more pings.
    private final Runnable PING = new Runnable() { public void run() { pinged = System.nanoTime(); } };
    private final Runnable START = new Runnable() { public void run() { startLink(); } };
    // until the link has ticked once, each frame also has a timer 33 ms out: a link that is silent (the CI Simulator's,
    // with no window on screen) costs at most that, and after 300 ms of silence frames go to timers for good
    private long linkMade;
    private final Runnable BACKSTOP = new Runnable() { public void run() {
        if (noLink || (vs != null && vs.ticks > 0)) return;
        if (vs == null) { post(this, 33); return; }   // the link is still being made on the main thread
        if (System.nanoTime() - linkMade > 300000000L) { toTimers("silent"); return; }
        Runnable r = frame; frame = null; if (r != null) runFrame(r);
    } };
    private final Runnable TIMED = new Runnable() { public void run() {
        Runnable r = frame; frame = null; if (r == null) return;
        lastTimed = System.nanoTime(); runFrame(r);
    } };
    public void nextFrame(Runnable r) {
        if (noLink) {
            if (frame != null) return;   // one frame waits at a time (Frames asks once per frame)
            frame = r;
            long wait = (lastTimed + 16666667L - System.nanoTime()) / 1000000L;   // paced to the 60 Hz grid, not 16 ms after each ask
            post(TIMED, Math.max(0, wait));
            return;
        }
        boolean fresh = frame == null;
        if (fresh) { asked = System.nanoTime(); if (checks > 0) { pinged = 0; DispatchQueue.getMainQueue().async(PING); } }
        frame = r;
        if (isMainThread()) startLink(); else DispatchQueue.getMainQueue().async(START);
        if (fresh && (vs == null || vs.ticks == 0)) post(BACKSTOP, 33);
    }
    private void toTimers(String why) {
        log("frames: display link " + why + ", using timers at 60 Hz"); noLink = true; linkOn = false;
        try { vs.link.invalidate(); } catch (Throwable ignored) {}
        Runnable r = frame; frame = null; if (r != null) nextFrame(r);
    }
    private void startLink() {
        if (linkOn || noLink) return;
        try {
            if (vs == null) {
                vs = new Vsync(new Vsync.Tick() { public void tick(CADisplayLink l) { vsync(); } });
                linkMade = System.nanoTime();
            } else vs.link.setPaused(false);
            linkOn = true; idle = 0;
        } catch (Throwable t) { toTimers("unavailable (" + t + ")"); }
    }
    private void vsync() {
        if (noLink) return;
        Runnable r = frame;
        if (r == null) { if (++idle > 2) { vs.link.setPaused(true); linkOn = false; } return; }
        if (checks > 0) {
            checks--;
            long a = asked, p = pinged;
            if (p != 0 && p - a < 20000000L) {   // the main thread was free soon after the ask
                if (System.nanoTime() - a > 100000000L) { if (++slow >= 3) { toTimers("crawling"); return; } } else slow = 0;
            }
        }
        frame = null; idle = 0;
        runFrame(r);
    }
    private void runFrame(Runnable r) {
        if (IosPerf.ON) { long t = System.nanoTime(); guard(r); INode.settle(); IosPerf.work(System.nanoTime() - t); }
        else { guard(r); INode.settle(); }
    }

    void guard(Runnable r) {
        try { r.run(); }
        catch (Throwable t) { Droid.report(t); }
    }
    public boolean isMainThread() { return NSThread.isCurrentThreadMainThread(); }
    public File dataDir() { return data; }
    public File bundleDir() { return bundle; }
    public void setOnBack(Runnable r) { back = r; }
    static volatile boolean logErr;   // test builds: stderr is Documents/lab-log.txt (Health.logToFile)
    public void log(String line) { Foundation.log("%@", new NSString(line)); if (logErr) System.err.println(line); }

    public float[] measureText(String text, float sizePx, int font, int maxW, int maxLines) { return Painter.measure(text, sizePx, font, maxW, maxLines, WIDTH); }
    final Painter.Width WIDTH = new Painter.Width() { public float width(String s, float z, int b) { return CgCanvas.width(s, z, b, density); } };

    public void hideKeyboard() { vc.getView().endEditing(true); }
    /** a touch outside any text box puts the keyboard away, as tapping outside a field does on iPhone; a touch on
     *  the view whose own text connection has the keyboard (a Compose screen) leaves it to the app */
    void hideKeyboardUnlessField(INode n) {
        if (n.field != null || n.area != null || n.kind.equals("edit")) return;
        TextInput t = TextInput.current();
        if (t != null && keys != null && keys.isFirstResponder() && n.owner != null && isWithin(n.owner, t.view)) return;
        hideKeyboard();
    }
    private static boolean isWithin(View v, View top) {
        for (int i = 0; v != null && i < 100; i++) { if (v == top) return true; android.view.ViewParent p = v.getParent(); v = p instanceof View ? (View) p : null; }
        return false;
    }
    private IKeyInput keys;
    public void startTextInput(TextInput t) {
        if (keys == null) { keys = new IKeyInput(); vc.getView().addSubview(keys); }
        keys.configure(t);
        if (!keys.isFirstResponder()) {
            long t0 = Droid.perf ? System.nanoTime() : 0;
            keys.becomeFirstResponder();
            if (Droid.perf && System.nanoTime() - t0 > 20000000L) log("perf: keyboard focus took " + (System.nanoTime() - t0) / 1000000 + " ms");
        }
    }
    public void stopTextInput(TextInput t) {
        if (keys == null || keys.session != t) return;
        keys.session = null;
        if (keys.isFirstResponder()) keys.resignFirstResponder();
    }
    public void openUrl(String url) {
        NSURL u = new NSURL(url);
        if (Ext.inExtension()) { Droid.missing("opening a link from a keyboard or share sheet (iPhone extensions can't open other apps): " + url); return; }
        UIApplication.getSharedApplication().openURL(u, new UIApplicationOpenURLOptions(), null);
    }
    public void share(String text) {
        UIActivityViewController a = new UIActivityViewController(new NSArray<NSObject>(new NSString(text)), null);
        if (a.getPopoverPresentationController() != null) { a.getPopoverPresentationController().setSourceView(vc.getView()); a.getPopoverPresentationController().setSourceRect(new CGRect(vc.getView().getBounds().getWidth() / 2, vc.getView().getBounds().getHeight() / 2, 1, 1)); }
        vc.presentViewController(a, true, null);
    }
    public void vibrate(long ms) { new UIImpactFeedbackGenerator(UIImpactFeedbackStyle.Medium).impactOccurred(); }
    public String clipboard() { String s = UIPasteboard.getGeneralPasteboard().getString(); return s == null ? "" : s; }
    public void setClipboard(String t) { UIPasteboard.getGeneralPasteboard().setString(t == null ? "" : t); }
    public void setOrientation(String o) {
        orientation = o == null ? "any" : o;
        if (!isMainThread()) { DispatchQueue.getMainQueue().async(new Runnable() { public void run() { rotate(); } }); return; }
        rotate();
    }
    /** UIKit only takes this from the main thread; games (SDL, NativeActivity) ask from their own */
    private void rotate() {
        if (Foundation.getMajorSystemVersion() >= 16) vc.setNeedsUpdateOfSupportedInterfaceOrientations();
        else UIViewController.attemptRotationToDeviceOrientation();
    }
    public boolean isLandscape() { return vc.getView().getBounds().getWidth() > vc.getView().getBounds().getHeight(); }
    public void notify(int id, String title, String text, long delayMs) { Notifications.show(id, title, text, delayMs); }
    public void cancelNotification(int id) { Notifications.cancel(id); }
    private Sql sql;
    public Sql sql() { if (sql == null) sql = new NativeSql(); return sql; }
    private final IosAudio audio = new IosAudio();
    public lab.droid.Audio audio() { return audio; }
    private lab.droid.Av av;
    public synchronized lab.droid.Av av() { if (av == null) av = new IosAv(); return av; }
    public void keepAwake(boolean on) { if (!Ext.inExtension()) UIApplication.getSharedApplication().setIdleTimerDisabled(on); }

    private static final Map<String, UIImage> IMAGES = new LinkedHashMap<String, UIImage>(64, 0.75f, true) {
        @Override protected boolean removeEldestEntry(Map.Entry<String, UIImage> e) { return size() > 120; }
    };
    static UIImage image(String path) {
        if (path == null) return null;
        UIImage i = IMAGES.get(path);
        if (i == null && !IMAGES.containsKey(path)) { File f = new File(path); i = f.exists() ? UIImage.getImage(f) : null; IMAGES.put(path, i); }
        return i;
    }
    /** an image drawn in one colour (Android's SRC_IN tint), made once per image and colour */
    static UIImage image(String path, int tint) {
        if (tint == 0) return image(path);
        String key = path + "#" + Integer.toHexString(tint);
        UIImage i = IMAGES.get(key);
        if (i == null && !IMAGES.containsKey(key)) { UIImage base = image(path); i = base == null ? null : base.imageWithTintColor(CgCanvas.ui(tint), UIImageRenderingMode.AlwaysOriginal); IMAGES.put(key, i); }
        return i;
    }
    public int[] imageSize(String path) {
        UIImage i = image(path); if (i == null) return null;
        return new int[] { (int) Math.round(i.getSize().getWidth() * i.getScale()), (int) Math.round(i.getSize().getHeight() * i.getScale()) };
    }
}
