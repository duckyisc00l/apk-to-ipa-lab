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
    static final Font FONT = load("Roboto-Regular.ttf", Font.PLAIN), FONT_BOLD = load("Roboto-Bold.ttf", Font.BOLD);
    static Font load(String file, int style) {
        String dir = System.getProperty("lab.fonts");
        if (dir != null) try { return Font.createFont(Font.TRUETYPE_FONT, new File(dir, file)).deriveFont(10f); } catch (Exception e) { System.out.println("headless: no font " + file + ": " + e); }
        return new Font(Font.SANS_SERIF, style, 10);
    }
    /** like Android's font fallback: glyphs Roboto lacks (symbols, emoji, CJK) come from a system font */
    static Font fontFor(String s, float size, boolean bold) { Font f = font(size, bold); return f.canDisplayUpTo(s) < 0 ? f : new Font(Font.SANS_SERIF, bold ? Font.BOLD : Font.PLAIN, 10).deriveFont(size); }
    static Font font(float size, boolean bold) { return (bold ? FONT_BOLD : FONT).deriveFont(size); }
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
        public float width(String t, float sizePx, boolean bold) {
            Graphics2D g = SCRATCH.createGraphics(); FontMetrics fm = g.getFontMetrics(fontFor(t, sizePx, bold)); g.dispose();
            return (float) fm.getStringBounds(t, g).getWidth();
        }
    };
    public float[] measureText(String text, float sizePx, boolean bold, int maxW, int maxLines) { return Painter.measure(text, sizePx, bold, maxW, maxLines, AWT); }
    public void hideKeyboard() {}
    public void openUrl(String url) { notes.add("openUrl " + url); log("headless: open " + url); }
    public void share(String text) { notes.add("share " + text); log("headless: share " + text); }
    public void vibrate(long ms) { notes.add("vibrate " + ms); }
    public String clipboard() { return clip; }
    public void setClipboard(String t) { clip = t; }
    public void setOrientation(String o) { orientation = o; }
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

    /** run queued work for the given (virtual) milliseconds */
    /** main-thread time spent running posted work, for timing taps (LAB_PERF=1) */
    public long busyNs;
    public void run(long ms) {
        // virtual time moves in slices with a little real time between them, so work the app does on
        // background threads (database, network, WorkManager) gets to post its results back while we wait,
        // as it would on a phone; one long wait then behaves like several short ones
        long end = now + ms;
        while (true) {
            long slice = Math.min(end, now + 50);
            while (true) {
                Object[] t;
                synchronized (this) { t = queue.peek(); if (t == null || (Long) t[0] > slice) break; queue.poll(); now = Math.max(now, (Long) t[0]); }
                long b0 = System.nanoTime();
                try { ((Runnable) t[2]).run(); } catch (Throwable e) { log("headless: uncaught " + e); e.printStackTrace(); }
                busyNs += System.nanoTime() - b0;
            }
            now = slice;
            try { Thread.sleep(slice >= end ? 1 : 12); } catch (InterruptedException e) {}
            if (slice >= end) break;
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
    public boolean type(HNode n, String s) { if (!n.kind.equals("edit")) return false; n.text = s; if (n.onChange != null) n.onChange.run(); return true; }
    public void back() { if (back != null) back.run(); }

    // ---- output ----
    public String dump() { StringBuilder b = new StringBuilder(); if (root != null) root.dump(b, 0); return b.toString(); }
    public void screenshot(File out) throws IOException {
        int w = screenWidth(), h = screenHeight();
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setColor(Color.WHITE); g.fillRect(0, 0, w, h);
        if (root != null) root.paint(g, this);
        g.dispose();
        out.getParentFile().mkdirs();
        javax.imageio.ImageIO.write(img, "png", out);
    }
}
