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
        final long wall = System.currentTimeMillis(), virt = be.now;   // fixes carry the bench's virtual time
        be.post(new Runnable() {
            int n;
            public void run() {
                if (!on[0] || n++ > 30) return;
                sink.location(HERE.clone(), wall + be.now - virt);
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

    public Object glContext(int version, Object share) {
        note("GL context ES " + version); if (!NativeBench.on) return new Object();
        long c = NativeBench.ctx0(version, share instanceof Long ? (Long) share : 0L); return c == 0 ? null : (Object) c;
    }
    public void glDestroyContext(Object c) { if (c instanceof Long) NativeBench.free0(0, (Long) c); }
    private static final ThreadLocal<Long> CTX = new ThreadLocal<Long>();
    /** a surface native code draws into: the view's window picture, or an off-screen one; made again when the view's size changes */
    private final class RealSurface implements GlSurface {
        final View view; final int pw, ph; long surf; int w, h, frames;
        RealSurface(View v, int w, int h) { view = v; pw = w; ph = h; }
        public int width() { return view == null ? pw : Math.max(1, view.getWidth()); }
        public int height() { return view == null ? ph : Math.max(1, view.getHeight()); }
        long get() {
            if (surf == 0 || w != width() || h != height()) {
                if (surf != 0) { NativeBench.cur0(0, 0); NativeBench.free0(surf, 0); }
                w = width(); h = height(); long win = view == null ? 0 : NativeBench.layer(view); surf = view != null && win == 0 ? 0 : NativeBench.surf0(win, w, h);
            }
            return surf;
        }
        public void swap() {
            if (surf == 0) return;
            NativeBench.swap0(surf); if (++frames == 1) be.log("headless: GL frame 1, " + w + "x" + h);
            if (w != width() || h != height()) { Long c = CTX.get(); if (c != null) NativeBench.cur0(get(), c); }
        }
        public void release() { note("GL surface released after " + frames + " frames"); if (surf != 0) NativeBench.free0(surf, 0); surf = 0; }
    }
    public GlSurface glWindow(final View owner, int depth, int stencil, int samples) {
        note("GL surface in " + owner.getClass().getSimpleName() + " (depth " + depth + ", stencil " + stencil + ")");
        if (NativeBench.on) return new RealSurface(owner, 0, 0);
        return new GlSurface() {
            int frames;
            public int width() { return Math.max(1, owner.getWidth()); }
            public int height() { return Math.max(1, owner.getHeight()); }
            public void swap() { if (++frames == 1 || frames == 60) be.log("headless: GL frame " + frames + " (" + gl.calls + " GL calls so far)"); }
            public void release() { note("GL surface released after " + frames + " frames"); }
        };
    }
    public GlSurface glOffscreen(final int w, final int h, int depth, int stencil) {
        if (NativeBench.on) return new RealSurface(null, w, h);
        return new GlSurface() { public int width() { return w; } public int height() { return h; } public void swap() {} public void release() {} };
    }
    public boolean glMakeCurrent(Object context, GlSurface surface) {
        if (!NativeBench.on) return true;
        long c = context instanceof Long ? (Long) context : 0L; if (c == 0) CTX.remove(); else CTX.set(c);
        return NativeBench.cur0(surface instanceof RealSurface ? ((RealSurface) surface).get() : 0L, c) || c == 0;
    }
    public Gl gl() { return gl; }
    public long waitVsync() { return -1; }   // the bench has no display: render threads pace themselves
    public MapSurface map(android.view.View owner, MapSink sink) { return new HeadlessMap(be, owner, sink); }
    public int refreshRate() { return 60; }
    public long nativeLayer(android.view.View owner) { return NativeBench.layer(owner); }   // 0 unless the app's native code runs here (arm64 Linux)
    public int[] pixels(android.graphics.Bitmap b) {
        int w = b.getWidth(), h = b.getHeight();
        if (w <= 0 || h <= 0) return null;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        try { b.lab$draw(new AwtCanvas(g, be), 0, 0, w, h, 255); } finally { g.dispose(); }
        return img.getRGB(0, 0, w, h, null, 0, w);
    }

    // ---- Apple services, faked so the converted app's Play Services paths run in CI ----
    // LAB_TEST_PUSH="key=value;key2=value2" sends one push 2 seconds after the app registers.
    // The steps line "push key=value;key2=value2" (Main) sends one through testPush once the app has registered.
    private static PushSink sPushSink;
    public static boolean testPush(String kv) {
        if (sPushSink == null) return false;
        Map<String, String> m = new LinkedHashMap<String, String>();
        for (String p : kv.split(";")) { int i = p.indexOf('='); if (i > 0) m.put(p.substring(0, i), p.substring(i + 1)); }
        sPushSink.message(m, "Test push", "Sent by the test bench");
        return true;
    }
    public void pushRegister(final PushSink sink) {
        sPushSink = sink;
        note("push: asked for notifications (allowed), APNs token issued");
        be.post(new Runnable() { public void run() { sink.token("1abpus4700000000000000000000000000000000000000000000000000000001", null); } }, 300);
        final String t = System.getenv("LAB_TEST_PUSH");
        if (t != null && t.length() > 0) be.post(new Runnable() { public void run() {
            Map<String, String> m = new LinkedHashMap<String, String>();
            for (String kv : t.split(";")) { int i = kv.indexOf('='); if (i > 0) m.put(kv.substring(0, i), kv.substring(i + 1)); }
            note("push: test message delivered " + m.keySet());
            sink.message(m, "Test push", "Sent by the test bench");
        }}, 2000);
    }
    public void appleSignIn(boolean wantEmail, boolean wantName, Done<String[]> done) {
        if (System.getenv("LAB_SIGNIN_FAIL") != null) {   // the failure path an unsigned iPhone build takes (no Sign in with Apple entitlement)
            note("Sign in with Apple shown, failed (test bench: LAB_SIGNIN_FAIL)");
            later(done, new String[] { null, null, null, null, null, null, "AuthorizationError 1000 (test bench)" }); return;
        }
        note("Sign in with Apple shown (email " + wantEmail + ", name " + wantName + "), test user signed in");
        later(done, new String[] { "000123.labtestuser.0001", "eyJhbGciOiJub25lIn0.eyJpc3MiOiJodHRwczovL2FwcGxlaWQuYXBwbGUuY29tIiwic3ViIjoiMDAwMTIzLmxhYnRlc3R1c2VyLjAwMDEifQ.",
                "labtestauthcode", wantEmail ? "test@privaterelay.appleid.com" : null, wantName ? "Test" : null, wantName ? "User" : null });
    }
    private StoreSink store; private int txn = 1000;
    private final Map<String, String[]> fakeProducts = new LinkedHashMap<String, String[]>();
    public void storeObserve(StoreSink sink) { store = sink; note("StoreKit observer added"); }
    public boolean storeCanPay() { return true; }
    public void storeProducts(String[] ids, Done<List<String[]>> done) {
        List<String[]> out = new ArrayList<String[]>();
        for (String id : ids) {
            boolean sub = id.contains("sub") || id.contains("month") || id.contains("year") || id.contains("premium");
            String[] p = { id, "Test " + id, "Test product " + id, "\u00a31.99", "1990000", "GBP", sub ? (id.contains("year") ? "P1Y" : "P1M") : null };
            fakeProducts.put(id, p); out.add(p);
        }
        note("StoreKit products asked " + Arrays.toString(ids));
        later(done, out);
    }
    public void storeBuy(final String productId, final int quantity, String accountId) {
        note("StoreKit purchase sheet for " + productId + " x" + quantity + " (test bench buys it)");
        final String id = "2000000" + (txn++);
        final StoreSink s = store;
        if (s == null) return;
        be.post(new Runnable() { public void run() { s.transaction(productId, quantity, null, null, System.currentTimeMillis(), 0, null); } }, 200);
        be.post(new Runnable() { public void run() { s.transaction(productId, quantity, id, id, System.currentTimeMillis(), 1, null); } }, 600);
    }
    public void storeFinish(String transactionId) { note("StoreKit transaction finished " + transactionId); }
    public void storeRestore() { note("StoreKit restore"); final StoreSink s = store; if (s != null) be.post(new Runnable() { public void run() { s.restoreFinished(null); } }, 300); }
    public void storeReview() { Droid.log("droid-headless: rating prompt asked for"); }
    public String storeReceipt() { return "TEST_RECEIPT"; }
}
