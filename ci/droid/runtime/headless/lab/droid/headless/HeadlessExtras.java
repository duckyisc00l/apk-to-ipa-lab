package lab.droid.headless;

import android.view.View;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.*;
import lab.droid.Droid;
import lab.droid.Extras;
import lab.droid.gl.Gl;
import lab.droid.gl.GlHolder;

/**
 * {@link Extras} on the Linux test bench: every system action is written to the run's notes, pickers and the camera hand
 * back a small test file, location is a fixed spot (Westminster), and GL counts calls without drawing. So a converted
 * app's share buttons, photo pickers, maps code and 3D views all run their normal path in CI.
 */
public final class HeadlessExtras implements Extras {
    /** tried at launch by lab.droid.Extensions */
    public static void install() {
        if (!(Droid.be instanceof HeadlessBackend) || Extras.Holder.extras != null) return;
        HeadlessExtras x = new HeadlessExtras((HeadlessBackend) Droid.be);
        Extras.Holder.extras = x;
        GlHolder.set(x.gl);
    }
    final HeadlessBackend be; final HeadlessGl gl = new HeadlessGl();
    HeadlessExtras(HeadlessBackend be) { this.be = be; }
    private void note(String s) { synchronized (be.notes) { be.notes.add(s); } be.log("headless: " + s); }
    private <T> void later(final Done<T> d, final T v) { if (d != null) be.post(new Runnable() { public void run() { d.done(v); } }, 300); }
    private File cache() { File d = new File(be.dataDir(), "cache/picked"); d.mkdirs(); return d; }
    private File testImage(String name) {
        File f = new File(cache(), name);
        try {
            BufferedImage i = new BufferedImage(64, 48, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = i.createGraphics(); g.setColor(new Color(0x3F51B5)); g.fillRect(0, 0, 64, 48); g.setColor(Color.WHITE); g.drawString("test", 18, 28); g.dispose();
            javax.imageio.ImageIO.write(i, name.endsWith(".png") ? "png" : "jpg", f);
        } catch (IOException e) { be.log("headless: test image failed " + e); }
        return f;
    }

    public void share(String text, String subject, List<File> files) {
        StringBuilder b = new StringBuilder("share sheet");
        if (subject != null) b.append(" subject=").append(subject);
        if (text != null) b.append(" text=").append(text.length() > 120 ? text.substring(0, 120) + "..." : text);
        if (files != null) for (File f : files) b.append(" file=").append(f.getName()).append(" (").append(f.length()).append(" bytes)");
        note(b.toString());
    }
    public void pickFiles(String[] mimes, boolean multiple, Done<List<File>> done) {
        note("Files picker " + (mimes == null ? "*/*" : Arrays.toString(mimes)) + (multiple ? " (several)" : "") + ": picked test.txt");
        File f = new File(cache(), "test.txt");
        try { Writer w = new FileWriter(f); w.write("Picked in the lab test run.\n"); w.close(); } catch (IOException e) { /* noted below */ }
        later(done, Collections.singletonList(f));
    }
    public void pickMedia(boolean images, boolean videos, boolean multiple, Done<List<File>> done) {
        note("Photos picker" + (images ? " images" : "") + (videos ? " videos" : "") + (multiple ? " (several)" : "") + ": picked test.png");
        later(done, Collections.singletonList(testImage("test.png")));
    }
    public void capture(boolean video, File out, Done<Boolean> done) {
        note("camera " + (video ? "video" : "photo") + " -> " + out.getName());
        if (video) { later(done, false); return; }
        try { out.getParentFile().mkdirs(); copy(testImage("camera.jpg"), out); later(done, true); } catch (IOException e) { later(done, false); }
    }
    static void copy(File a, File b) throws IOException {
        InputStream in = new FileInputStream(a); OutputStream o = new FileOutputStream(b);
        try { byte[] buf = new byte[8192]; int n; while ((n = in.read(buf)) > 0) o.write(buf, 0, n); } finally { in.close(); o.close(); }
    }
    public void exportFile(File f, Done<Boolean> done) { note("Save to Files " + f.getName() + " (" + f.length() + " bytes)"); later(done, true); }
    public void openSettings() { note("open Settings (this app's page)"); }
    public void open(String url, Done<Boolean> done) { note("open " + url); later(done, true); }
    public void browse(String url) { note("in-app browser " + url); }

    // a fixed spot: Westminster, London
    static final double[] HERE = { 51.50073, -0.12463, 12, 8, 0, -1, 4 };
    public int locationPermission() { return 1; }
    public void requestLocationPermission(Done<Boolean> done) { note("location permission asked (allowed)"); later(done, true); }
    public Object startLocation(final LocationSink sink, int accuracyMeters, final long intervalMs) {
        note("location updates started (accuracy " + accuracyMeters + " m, every " + intervalMs + " ms)");
        final boolean[] on = { true };
        be.post(new Runnable() {
            int n;
            public void run() {
                if (!on[0] || n++ > 30) return;
                sink.location(HERE.clone(), System.currentTimeMillis());
                be.post(this, Math.max(1000, intervalMs));
            }
        }, 500);
        return on;
    }
    public void stopLocation(Object handle) { if (handle instanceof boolean[]) ((boolean[]) handle)[0] = false; note("location updates stopped"); }
    public double[] lastLocation() { double[] r = Arrays.copyOf(HERE, 8); r[7] = System.currentTimeMillis(); return r; }
    public List<String[]> geocode(String query, double lat, double lon, int max) {
        note("geocode " + (query != null ? query : lat + "," + lon));
        List<String[]> out = new ArrayList<String[]>();
        if (max > 0) out.add(new String[] { "51.50073", "-0.12463", "Westminster, London, SW1A 0AA, United Kingdom", "London", "England", "GB", "United Kingdom", "SW1A 0AA", "Parliament Square", "Palace of Westminster" });
        return out;
    }

    public Object glContext(int version, Object share) { note("GL context ES " + version); return new Object(); }
    public void glDestroyContext(Object c) {}
    public GlSurface glWindow(final View owner, int depth, int stencil, int samples) {
        note("GL surface in " + owner.getClass().getSimpleName() + " (depth " + depth + ", stencil " + stencil + ")");
        return new GlSurface() {
            int frames;
            public int width() { return Math.max(1, owner.getWidth()); }
            public int height() { return Math.max(1, owner.getHeight()); }
            public void swap() { if (++frames == 1 || frames == 60) be.log("headless: GL frame " + frames + " (" + gl.calls + " GL calls so far)"); }
            public void release() { note("GL surface released after " + frames + " frames"); }
        };
    }
    public GlSurface glOffscreen(final int w, final int h, int depth, int stencil) {
        return new GlSurface() { public int width() { return w; } public int height() { return h; } public void swap() {} public void release() {} };
    }
    public boolean glMakeCurrent(Object context, GlSurface surface) { return true; }
    public Gl gl() { return gl; }
    public int[] pixels(android.graphics.Bitmap b) {
        int w = b.getWidth(), h = b.getHeight();
        if (w <= 0 || h <= 0) return null;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        try { b.lab$draw(new AwtCanvas(g, be), 0, 0, w, h, 255); } finally { g.dispose(); }
        return img.getRGB(0, 0, w, h, null, 0, w);
    }
}
