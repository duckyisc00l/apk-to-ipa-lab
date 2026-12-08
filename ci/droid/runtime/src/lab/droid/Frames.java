package lab.droid;

import android.view.View;
import java.util.ArrayList;

/**
 * Android's vsync. Everything that wants the next frame (Choreographer callbacks, animators, postOnAnimation, views
 * that scroll in computeScroll, and layout) is queued here and run together on the main thread at the display's next
 * refresh, in Android's order: animation callbacks, then computeScroll, then layout. The backend is asked once per
 * frame (iPhone: a CADisplayLink at the screen's full rate, paused when nothing waits; headless: every 16 ms), so an
 * idle app costs nothing and a busy one does one pass per refresh, with no per-callback timers.
 */
public final class Frames {
    private static final Object LOCK = new Object();
    private static ArrayList<Runnable> queued = new ArrayList<Runnable>(), running = new ArrayList<Runnable>();
    private static ArrayList<View> scrolls = new ArrayList<View>(), scrolling = new ArrayList<View>();
    private static boolean requested;
    /** the current frame's time, System.nanoTime() at its start (Choreographer's frameTimeNanos) */
    public static volatile long frameNanos = System.nanoTime();
    /** frames run so far */
    public static long count;
    /** optional per-frame observer (the iPhone perf probe); null costs nothing */
    public static Runnable probe;

    private Frames() {}

    /** run r at the next frame, on the main thread */
    public static void post(Runnable r) { synchronized (LOCK) { queued.add(r); request(); } }
    public static void remove(Runnable r) { synchronized (LOCK) { while (queued.remove(r)) {} } }
    /** a view that overrides computeScroll was invalidated: call computeScroll at the next frame, as Android's draw pass does */
    public static void scroll(View v) { synchronized (LOCK) { if (!scrolls.contains(v)) scrolls.add(v); request(); } }
    /** lay the screen out at the next frame */
    public static void layout() { synchronized (LOCK) { request(); } }

    private static void request() {   // under LOCK
        if (requested || Droid.be == null) return;
        requested = true;
        Droid.be.nextFrame(TICK);
    }

    private static final Runnable TICK = new Runnable() { public void run() { frame(); } };

    static void frame() {
        ArrayList<Runnable> run; ArrayList<View> sc;
        synchronized (LOCK) {
            requested = false;
            run = queued; queued = running; running = run;
            sc = scrolls; scrolls = scrolling; scrolling = sc;
        }
        frameNanos = System.nanoTime(); count++;
        for (int i = 0, n = run.size(); i < n; i++) {
            try { run.get(i).run(); } catch (Throwable t) { Droid.report("frame", t); }
        }
        run.clear();
        for (int i = 0, n = sc.size(); i < n; i++) {
            View v = sc.get(i);
            try { v.computeScroll(); } catch (Throwable t) { Droid.report("computeScroll", t); }
        }
        sc.clear();
        if (Droid.layoutPending()) Droid.layoutNow();   // a layout asked for by this frame's callbacks happens in this frame, as on Android
        Runnable p = probe;
        if (p != null) p.run();
    }
}
