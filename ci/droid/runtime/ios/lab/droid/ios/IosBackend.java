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
    final Controller vc; final float density; final File bundle, data;
    INode root; Runnable back; String orientation = "any";

    IosBackend(Controller vc) {
        this.vc = vc;
        density = (float) UIScreen.getMainScreen().getScale();
        bundle = new File(NSBundle.getMainBundle().getBundlePath(), "droid");
        NSURL docs = NSFileManager.getDefaultManager().getURLsForDirectory(NSSearchPathDirectory.DocumentDirectory, NSSearchPathDomainMask.UserDomainMask).get(0);
        data = new File(docs.getPath(), "droid-data"); data.mkdirs();
        IosPerf.start();
    }

    public NView create(String kind, View owner) { return new INode(this, kind, owner); }
    public void setRoot(NView r) {
        if (root != null) root.view.removeFromSuperview();
        root = (INode) r; vc.content.addSubview(root.view);
    }
    public float density() { return density; }
    public int screenWidth() { return Math.round((float) vc.content.getBounds().getWidth() * density); }
    public int screenHeight() { return Math.round((float) vc.content.getBounds().getHeight() * density); }
    public void post(final Runnable r, long delayMs) {
        Runnable safe = new Runnable() { public void run() { guard(r); } };
        if (delayMs <= 0) DispatchQueue.getMainQueue().async(safe); else DispatchQueue.getMainQueue().after(delayMs, TimeUnit.MILLISECONDS, safe);
    }
    // ---- frames: Android's vsync on the display's refresh (120 Hz on ProMotion), paused while nothing waits ----
    private Vsync vs; private volatile Runnable frame; private boolean linkOn, noLink; private int idle, watched;
    private final Runnable START = new Runnable() { public void run() { startLink(); } };
    // a link that never calls back (it should, at once) must not freeze the app: after 250 ms the frames go to timers
    private final Runnable WATCH = new Runnable() { public void run() {
        if (noLink || vs == null || vs.ticks > 0) return;
        if (++watched < 3) { post(this, 250); return; }   // three looks, so a busy start-up alone can't trip it
        log("frames: display link silent, using 16 ms timers"); noLink = true; linkOn = false;
        try { vs.link.invalidate(); } catch (Throwable ignored) {}
        Runnable r = frame; frame = null; if (r != null) post(r, 0);
    } };
    public void nextFrame(Runnable r) {
        if (noLink) { post(r, 16); return; }
        frame = r;
        if (isMainThread()) startLink(); else DispatchQueue.getMainQueue().async(START);
    }
    private void startLink() {
        if (linkOn) return;
        try {
            if (vs == null) {
                vs = new Vsync(new Vsync.Tick() { public void tick(CADisplayLink l) { vsync(); } });
                post(WATCH, 250);
            } else vs.link.setPaused(false);
            linkOn = true; idle = 0;
        } catch (Throwable t) {
            log("frames: no display link (" + t + "), using 16 ms timers"); noLink = true;
            Runnable r = frame; frame = null; if (r != null) post(r, 16);
        }
    }
    private void vsync() {
        Runnable r = frame;
        if (r == null) { if (++idle > 2) { vs.link.setPaused(true); linkOn = false; } return; }
        frame = null; idle = 0;
        if (IosPerf.ON) { long t = System.nanoTime(); guard(r); IosPerf.work(System.nanoTime() - t); }
        else guard(r);
    }

    void guard(Runnable r) {
        try { r.run(); }
        catch (Throwable t) { Droid.report(t); }
    }
    public boolean isMainThread() { return NSThread.isCurrentThreadMainThread(); }
    public File dataDir() { return data; }
    public File bundleDir() { return bundle; }
    public void setOnBack(Runnable r) { back = r; }
    public void log(String line) { Foundation.log("%@", new NSString(line)); }

    public float[] measureText(String text, float sizePx, boolean bold, int maxW, int maxLines) { return Painter.measure(text, sizePx, bold, maxW, maxLines, WIDTH); }
    final Painter.Width WIDTH = new Painter.Width() { public float width(String s, float z, boolean b) { return CgCanvas.width(s, z, b, density); } };

    public void hideKeyboard() { vc.getView().endEditing(true); }
    void hideKeyboardUnlessField(INode n) { if (n.field == null && n.area == null) hideKeyboard(); }
    public void openUrl(String url) {
        NSURL u = new NSURL(url);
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
    public void keepAwake(boolean on) { UIApplication.getSharedApplication().setIdleTimerDisabled(on); }

    private static final Map<String, UIImage> IMAGES = new LinkedHashMap<String, UIImage>(64, 0.75f, true) {
        @Override protected boolean removeEldestEntry(Map.Entry<String, UIImage> e) { return size() > 120; }
    };
    static UIImage image(String path) {
        if (path == null) return null;
        UIImage i = IMAGES.get(path);
        if (i == null && !IMAGES.containsKey(path)) { File f = new File(path); i = f.exists() ? UIImage.getImage(f) : null; IMAGES.put(path, i); }
        return i;
    }
    public int[] imageSize(String path) {
        UIImage i = image(path); if (i == null) return null;
        return new int[] { (int) Math.round(i.getSize().getWidth() * i.getScale()), (int) Math.round(i.getSize().getHeight() * i.getScale()) };
    }
}
