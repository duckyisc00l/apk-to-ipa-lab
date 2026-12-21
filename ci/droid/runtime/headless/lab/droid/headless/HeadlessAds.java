package lab.droid.headless;

import lab.droid.Droid;
import lab.droid.gms.AdsHost;

/**
 * Google's ads kit on the Linux test bench: nothing is fetched. Every ad "loads" a moment later and full-screen ads
 * open, count an impression and close again (rewarded ones grant 10 coins first), so an app's ad code runs its normal
 * path in CI. Each call is written to the run's notes.
 */
public final class HeadlessAds implements AdsHost {
    /** tried at launch by lab.droid.Extensions */
    public static void install() {
        if (!(Droid.be instanceof HeadlessBackend) || AdsHost.Holder.host != null) return;
        if (!new java.io.File(Droid.be.bundleDir(), "lab-ads.properties").isFile()) return;
        AdsHost.Holder.host = new HeadlessAds((HeadlessBackend) Droid.be);
    }
    final HeadlessBackend be; Sink sink;
    HeadlessAds(HeadlessBackend be) { this.be = be; }
    private void note(String s) { synchronized (be.notes) { be.notes.add("ads " + s); } be.log("headless: ads " + s); }
    private void later(final int id, final int what, final String text, final double a, final double b, long ms) {
        be.post(new Runnable() { public void run() { Sink s = sink; if (s != null) s.event(id, what, text, a, b); } }, ms);
    }
    private final java.util.Map<Integer, Integer> kinds = new java.util.HashMap<Integer, Integer>();

    public void sink(Sink s) { sink = s; }
    public void start(String devices, int child, int underAge, String rating, boolean consent, boolean att) {
        note("start (test devices " + devices + ", child " + child + ", under age " + underAge + ", rating " + rating + ", consent " + consent + ", tracking prompt " + att + ")");
        later(0, 1, "", 0, 0, 200);
    }
    public void banner(Object owner, int id, String unit, int kind, float w, float h) {
        note("banner " + id + " " + unit + " kind " + kind + " " + w + "x" + h);
        later(id, 10, null, w, h <= 0 ? 50 : h, 300); later(id, 12, null, 0, 0, 400);
    }
    public void place(int id) {}
    public void load(int id, int kind, String unit) {
        note("load " + new String[] { "interstitial", "rewarded", "rewarded interstitial", "app open" }[kind & 3] + " " + id + " " + unit);
        kinds.put(id, kind); later(id, 10, kind == 1 || kind == 2 ? "coins" : null, 10, 0, 300);
    }
    public void show(int id) {
        Integer k = kinds.get(id); note("show " + id);
        later(id, 14, null, 0, 0, 50); later(id, 12, null, 0, 0, 100);
        if (k != null && (k == 1 || k == 2)) later(id, 17, "coins", 10, 0, 300);
        later(id, 15, null, 0, 0, 500);
    }
    public void free(int id) { kinds.remove(id); }
    public void volume(float v, int muted) { note("volume " + v + " muted " + muted); }
    public void inspector() { note("ad inspector"); later(0, 4, null, 0, 0, 100); }
    public void consent(int id, int op, boolean underAge, int geography, String devices) {
        note("consent op " + op);
        if (op == 0) later(id, 30, null, 0, 0, 100);
        else if (op == 1 || op == 2 || op == 5) later(id, 32, null, 0, 0, 100);
        else if (op == 4) later(id, 33, null, 0, 0, 100);
    }
    public int state(int what) { return what == 0 ? 2 : what == 1 ? 1 : what == 2 ? 2 : 0; }
}
