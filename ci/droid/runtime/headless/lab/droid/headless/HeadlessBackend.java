package lab.droid.headless;

import android.view.View;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.*;
import java.util.List;
import lab.droid.*;

/**
 * Runs a converted app on a desktop JVM (Linux CI) with no UI toolkit: widgets are plain objects, text is measured with
 * AWT fonts, and the screen can be saved as a PNG. Used by the lab to test apps before spending Mac minutes.
 */
public final class HeadlessBackend implements Backend {
    final File bundle, data;
    final int width, height; final float density;
    final PriorityQueue<Object[]> queue = new PriorityQueue<Object[]>(16, new Comparator<Object[]>() { public int compare(Object[] a, Object[] b) { int c = Long.compare((Long) a[0], (Long) b[0]); return c != 0 ? c : Long.compare((Long) a[1], (Long) b[1]); } });
    long seq, now;
    final Thread main = Thread.currentThread();
    HNode root;
    Runnable back;
    String clip = "", orientation = "any";
    final List<String> log = new ArrayList<String>();
    final List<String> notes = new ArrayList<String>();
    /** Roboto (Android's font) from ci/droid/runtime/fonts, found through -Dlab.fonts=<dir>; a plain sans-serif otherwise */
    static final Font FONT = load("Roboto-Regular.ttf", Font.PLAIN), FONT_BOLD = load("Roboto-Bold.ttf", Font.BOLD), FONT_MEDIUM = load("Roboto-Medium.ttf", Font.PLAIN);
    static Font load(String file, int style) {
        String dir = System.getProperty("lab.fonts");
        if (dir != null) try { return Font.createFont(Font.TRUETYPE_FONT, new File(dir, file)).deriveFont(10f); } catch (Exception e) { System.out.println("headless: no font " + file + ": " + e); }
        return new Font(Font.SANS_SERIF, style, 10);
    }
    /** like Android's font fallback: glyphs the face lacks (symbols, emoji, CJK) come from a system font */
    static Font fontFor(String s, float size, int font) {
        Font f = font(size, font); if (f.canDisplayUpTo(s) < 0) return f;
        return new Font(Font.SANS_SERIF, (lab.droid.Fonts.bold(font) ? Font.BOLD : 0) | (lab.droid.Fonts.italic(font) ? Font.ITALIC : 0), 10).deriveFont(size);
    }
    private static final java.util.Map<Integer, Font> FACES = new java.util.HashMap<Integer, Font>();
    /** the face for a font int: an app font file, Roboto, or the platform's serif and monospace; a style the face
     *  lacks is made by Java2D (as Android fakes it) */
    static synchronized Font font(float size, int font) {
        Font f = FACES.get(font);
        if (f == null) {
            boolean bold = lab.droid.Fonts.bold(font), italic = lab.droid.Fonts.italic(font);
            String file = lab.droid.Fonts.file(font); Font base = null;
            if (file != null) try { base = Font.createFont(Font.TRUETYPE_FONT, new File(file)); } catch (Exception e) { System.out.println("headless: font " + new File(file).getName() + ": " + e); }
            if (base == null) {
                int g = lab.droid.Fonts.generic(font);
                if (g == 3 && !bold) base = FONT_MEDIUM;
                else if (g == 1) base = new Font(Font.SERIF, Font.PLAIN, 10); else if (g == 2) base = new Font(Font.MONOSPACED, Font.PLAIN, 10);
                else { base = bold ? FONT_BOLD : FONT; bold = false; }
            }
            int st = (bold ? Font.BOLD : 0) | (italic ? Font.ITALIC : 0);
            f = st == 0 ? base.deriveFont(10f) : base.deriveFont(st, 10f);
            FACES.put(font, f);
        }
        return f.deriveFont(size);
    }
    static final BufferedImage SCRATCH = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);

    public HeadlessBackend(File bundle, File data, int wPt, int hPt, float density) {
        this.bundle = bundle; this.data = data; this.density = density;
        width = Math.round(wPt * density); height = Math.round(hPt * density);
        data.mkdirs();
    }
    public NView create(String kind, View owner) { return new HNode(this, kind, owner); }
    public void setRoot(NView r) { root = (HNode) r; }
    public float refreshRate() { return 60; }
    public float density() { return density; }
    public int screenWidth() { return orientation.equals("landscape") ? Math.max(width, height) : width; }
    public int screenHeight() { return orientation.equals("landscape") ? Math.min(width, height) : height; }
    long lastFrame = -16;
    /** frames every 16 ms of virtual time */
    public synchronized void nextFrame(Runnable r) { long at = Math.max(now, lastFrame + 16); lastFrame = at; post(r, at - now); }
    public synchronized void post(Runnable r, long delayMs) { queue.add(new Object[] { now + Math.max(0, delayMs), seq++, r }); }
    public boolean isMainThread() { return Thread.currentThread() == main; }
    public File dataDir() { return data; }
    public File bundleDir() { return bundle; }
    public void setOnBack(Runnable r) { back = r; }
    public void log(String line) { log.add(line); System.out.println(line); }
    static final Painter.Width AWT = new Painter.Width() {
        public float width(String t, float sizePx, int font) {
            Graphics2D g = SCRATCH.createGraphics(); FontMetrics fm = g.getFontMetrics(fontFor(t, sizePx, font)); g.dispose();
            return (float) fm.getStringBounds(t, g).getWidth();
        }
    };
    public float[] measureText(String text, float sizePx, int font, int maxW, int maxLines) { return Painter.measure(text, sizePx, font, maxW, maxLines, AWT); }
    public void hideKeyboard() { keyboard = null; }
    /** the keyboard for a view with its own text connection (Compose); the bench's "keys" step types into it */
    public lab.droid.TextInput keyboard; public int keyboardShows;
    public void startTextInput(lab.droid.TextInput t) { keyboard = t; keyboardShows++; log("bench: keyboard up for " + t.view.getClass().getName() + " (input type 0x" + Integer.toHexString(t.inputType()) + ", action " + t.returnAction() + ")"); }
    public void stopTextInput(lab.droid.TextInput t) { if (keyboard == t) keyboard = null; }
    public void openUrl(String url) { notes.add("openUrl " + url); log("headless: open " + url); }
    public void share(String text) { notes.add("share " + text); log("headless: share " + text); }
    public void vibrate(long ms) { notes.add("vibrate " + ms); }
    public String clipboard() { return clip; }
    public void setClipboard(String t) { clip = t; }
    public void setOrientation(String o) {   // asked from any thread; a turned screen is laid out again, as on iPhone (Controller.layout)
        boolean was = isLandscape(); orientation = o == null ? "any" : o;
        if (was != isLandscape() && Droid.screen != null) post(new Runnable() { public void run() { Droid.screenChanged(); } }, 0);
    }
    public boolean isLandscape() { return orientation.equals("landscape"); }
    public void notify(int id, String title, String text, long delayMs) { notes.add("notify " + title + ": " + text); log("headless: notification " + title + " / " + text); }
    public void cancelNotification(int id) {}
    private final Sql sql = new JdbcSql();
    public Sql sql() { return sql; }
    private final lab.droid.Audio audio = new HeadlessAudio();
    public lab.droid.Audio audio() { return audio; }
    private final lab.droid.Av av = new HeadlessAv();
    public lab.droid.Av av() { return av; }
    public void keepAwake(boolean on) {}
    public int[] imageSize(String path) {
        try { BufferedImage i = javax.imageio.ImageIO.read(new File(path)); return i == null ? null : new int[] { i.getWidth(), i.getHeight() }; }
        catch (IOException e) { return null; }
    }

    /** main-thread work: tasks run, the longest (real time), and how many took longer than a 60 Hz frame */
    public long maxTaskNs; public int tasks, slowTasks;
    /** run queued work for the given (virtual) milliseconds */
    /** main-thread time spent running posted work, for timing taps (LAB_PERF=1) */
    public long busyNs;
    /** 60 Hz frames lost to main-thread tasks longer than a frame (a 40 ms task loses 2): the bench's frame-rate measure */
    public long droppedFrames;
    public void run(long ms) {
        // virtual time moves in slices with a little real time between them, so work the app does on
        // background threads (database, network, WorkManager) gets to post its results back while we wait,
        // as it would on a phone; one long wait then behaves like several short ones
        long end = now + ms;
        if (NativeBench.on) { runReal(end); return; }
        while (true) {
            long slice = Math.min(end, now + 50);
            while (true) {
                Object[] t;
                synchronized (this) { t = queue.peek(); if (t == null || (Long) t[0] > slice) break; queue.poll(); now = Math.max(now, (Long) t[0]); }
                long t0 = System.nanoTime();
                try { ((Runnable) t[2]).run(); } catch (Throwable e) { log("headless: uncaught " + e); e.printStackTrace(); }
                long dt = System.nanoTime() - t0; busyNs += dt; tasks++; if (dt > maxTaskNs) maxTaskNs = dt; if (dt > 16000000L) slowTasks++; if (dt > 16666667L) droppedFrames += dt / 16666667L;
            }
            now = slice;
            try { Thread.sleep(slice >= end ? 1 : 12); } catch (InterruptedException e) {}
            if (slice >= end) break;
        }
    }

    /** with the app's native code running, time is real: its threads and this loop go by the same clock */
    private void runReal(long end) {
        long real0 = System.currentTimeMillis() - now;
        while (true) {
            if (NativeBench.dead() != null) return;   // the app is gone: straight to the report
            Object[] t; long clock = System.currentTimeMillis() - real0;
            synchronized (this) { t = queue.peek(); if (t != null && (Long) t[0] <= clock) queue.poll(); else t = null; now = Math.max(now, clock); }
            if (t != null) {
                long t0 = System.nanoTime();
                try { ((Runnable) t[2]).run(); } catch (Throwable e) { log("headless: uncaught " + e); e.printStackTrace(); }
                long dt = System.nanoTime() - t0; busyNs += dt; tasks++; if (dt > maxTaskNs) maxTaskNs = dt; if (dt > 16000000L) slowTasks++; if (dt > 16666667L) droppedFrames += dt / 16666667L;
                continue;
            }
            if (clock >= end) break;
            try { Thread.sleep(2); } catch (InterruptedException e) {}
        }
    }

    // ---- finding and poking views ----
    public HNode find(String sel) {
        if (root == null) return null;
        List<HNode> all = new ArrayList<HNode>(); root.collect(all, 0, 0, true);
        HNode best = null;
        for (int i = all.size() - 1; i >= 0; i--) {   // topmost first (overlays are added last)
            HNode n = all.get(i);
            if (sel.startsWith("id:")) { String name = sel.substring(3); String[] r = n.owner == null ? null : Droid.res.name(n.owner.getId()); if (r != null && r[1].equals(name)) return n; }
            else if (sel.startsWith("text:")) { String t = sel.substring(5); if (n.text != null && n.text.equalsIgnoreCase(t)) return n; if (best == null && n.text != null && n.text.toLowerCase().contains(t.toLowerCase())) best = n; }
            else if (sel.startsWith("class:")) { if (n.owner != null && n.owner.getClass().getSimpleName().equals(sel.substring(6))) return n; }
        }
        return best;
    }
    /** a tap reaches the deepest view with a tap handler under the point, like UIKit hit testing */
    public boolean tapAt(HNode target) {
        for (HNode n = target; n != null; n = n.up()) {
            if (!n.enabled || !n.visible) return false;
            if (n.isToggle()) { n.userToggle(); return true; }
            if (n.onTap != null) { n.onTap.run(); return true; }
            // a view that turns the press down passes it to its parent, as on Android
            if (n.sink != null && n.sink.touch(0, n.w / 2f, n.h / 2f)) { n.sink.touch(1, n.w / 2f, n.h / 2f); return true; }
        }
        return false;
    }
    /** a tap at a screen point (pixels), for screens drawn on a canvas (Compose) that have no widgets to name:
     *  it reaches the topmost touch-handling view under the point, at the point's own place in that view */
    public boolean tapXY(float X, float Y) {
        if (root == null) return false;
        // every touch handler under the point, topmost first: one that turns the touch down passes it to the next, as on Android
        List<Object[]> hits = new ArrayList<Object[]>(); hitAll(root, 0, 0, X, Y, hits);
        if (hits.isEmpty()) return false;
        for (int i = hits.size() - 1; i >= 0; i--) {
            HNode n = (HNode) hits.get(i)[0]; float lx = (Float) hits.get(i)[1], ly = (Float) hits.get(i)[2];
            if (n.sink.touch(0, lx, ly) || i == 0) { run(60); n.sink.touch(1, lx, ly); return true; }
        }
        return false;
    }
    /** two fingers on the view under the first one: they land one after the other, hold (drifting a little), and the first
     *  lifts before the second */
    public boolean twoXY(float X1, float Y1, float X2, float Y2, long hold) {
        if (root == null) return false;
        List<Object[]> hits = new ArrayList<Object[]>(); hitAll(root, 0, 0, X1, Y1, hits);
        for (int i = hits.size() - 1; i >= 0; i--) {
            HNode n = (HNode) hits.get(i)[0]; float x = (Float) hits.get(i)[1], y = (Float) hits.get(i)[2], x2 = x + X2 - X1, y2 = y + Y2 - Y1;
            lab.droid.Fingers f = new lab.droid.Fingers(); f.down(1, x, y);
            if (!f.send(n.sink, lab.droid.Fingers.DOWN, 0) && i > 0) continue;
            run(80); f.send(n.sink, lab.droid.Fingers.POINTER_DOWN, f.down(2, x2, y2));
            for (int k = 1; k <= 10; k++) { run(hold / 10); f.move(1, x, y - 4 * k); f.move(2, x2 + 4 * k, y2); f.send(n.sink, lab.droid.Fingers.MOVE, 0); }
            f.send(n.sink, lab.droid.Fingers.POINTER_UP, f.index(1)); f.lift(1); run(60); f.send(n.sink, lab.droid.Fingers.UP, 0); return true;
        }
        return false;
    }
    private static void hitAll(HNode n, float ox, float oy, float X, float Y, List<Object[]> hits) {
        if (!n.visible) return;
        float ax = ox + n.x, ay = oy + n.y;
        if (X < ax || Y < ay || X >= ax + n.w || Y >= ay + n.h) return;
        if (n.sink != null && n.enabled) hits.add(new Object[] { n, X - ax, Y - ay });
        for (HNode k : n.children()) hitAll(k, ax - n.sx, ay - n.sy, X, Y, hits);
    }
    private static void hitAt(HNode n, float ox, float oy, float X, float Y, Object[] hit) {
        if (!n.visible) return;
        float ax = ox + n.x, ay = oy + n.y;
        if (X < ax || Y < ay || X >= ax + n.w || Y >= ay + n.h) return;
        if (n.sink != null && n.enabled) { hit[0] = n; hit[1] = X - ax; hit[2] = Y - ay; }
        for (HNode k : n.children()) hitAt(k, ax - n.sx, ay - n.sy, X, Y, hit);
    }
    public boolean type(HNode n, String s) { if (!n.kind.equals("edit")) return false; n.text = s; if (n.onChange != null) n.onChange.run(); return true; }
    public void back() { if (back != null) back.run(); }

    // ---- output ----
    public String dump() { StringBuilder b = new StringBuilder(); if (root != null) root.dump(b, 0); return b.toString(); }
    /** a view tree drawn on its own (a home screen widget), as the screenshot draws the screen */
    public boolean renderView(android.view.View root, int w, int h, File out) {
        try {
            BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = img.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g.clipRect(0, 0, w, h);
            ((HNode) root.nv()).paint(g, this);
            g.dispose();
            out.getParentFile().mkdirs();
            return javax.imageio.ImageIO.write(img, "png", out);
        } catch (Throwable t) { log("bench: widget picture failed: " + t); return false; }
    }
    public void screenshot(File out) throws IOException {
        int w = screenWidth(), h = screenHeight();
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setColor(Color.WHITE); g.fillRect(0, 0, w, h);
        g.clipRect(0, 0, w, h);   // so drawing can tell what part of a shape shows (AwtCanvas.rect trims huge views to it)
        if (root != null) root.paint(g, this);
        g.dispose();
        out.getParentFile().mkdirs();
        javax.imageio.ImageIO.write(img, "png", out);
    }
}
