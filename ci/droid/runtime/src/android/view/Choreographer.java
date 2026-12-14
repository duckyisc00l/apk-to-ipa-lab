package android.view;

import java.util.ArrayList;
import lab.droid.Droid;
import lab.droid.Frames;

/** Android's per-frame clock: callbacks run on the main thread at the display's next refresh (lab.droid.Frames). */
public final class Choreographer {
    public interface FrameCallback { void doFrame(long frameTimeNanos); }
    public interface VsyncCallback { void onVsync(FrameData data); }
    public static class FrameData { public long getFrameTimeNanos() { return Frames.frameNanos; } }
    private static Choreographer sInstance;
    private final ArrayList<Entry> mPending = new ArrayList<Entry>();
    private Choreographer() {}
    public static Choreographer getInstance() { if (sInstance == null) sInstance = new Choreographer(); return sInstance; }
    public static long getFrameDelay() { return 16; }
    public static void setFrameDelay(long d) {}
    public long getFrameTime() { return android.os.SystemClock.uptimeMillis() - (System.nanoTime() - Frames.frameNanos) / 1000000; }
    public long getFrameTimeNanos() { return Frames.frameNanos; }
    public void postFrameCallback(FrameCallback cb) { postFrameCallbackDelayed(cb, 0); }
    public void postFrameCallbackDelayed(FrameCallback cb, long delayMillis) {
        if (cb == null) throw new IllegalArgumentException("callback must not be null");
        final Entry e = new Entry(cb, null);
        synchronized (mPending) { mPending.add(e); }
        if (delayMillis <= 0) Frames.post(e);
        else Droid.be.post(new Runnable() { public void run() { Frames.post(e); } }, delayMillis);   // no frames while waiting
    }
    public void removeFrameCallback(FrameCallback cb) { remove(cb); }
    public void postVsyncCallback(VsyncCallback cb) {
        if (cb == null) throw new IllegalArgumentException("callback must not be null");
        Entry e = new Entry(null, cb);
        synchronized (mPending) { mPending.add(e); }
        Frames.post(e);
    }
    public void removeVsyncCallback(VsyncCallback cb) { remove(cb); }
    private void remove(Object cb) {
        synchronized (mPending) { for (int i = mPending.size() - 1; i >= 0; i--) { Entry e = mPending.get(i); if (e.frame == cb || e.vsync == cb) { mPending.remove(i); Frames.remove(e); } } }
    }
    /** one posted callback; runs at the next display frame with that frame's time */
    private final class Entry implements Runnable {
        final FrameCallback frame; final VsyncCallback vsync;
        Entry(FrameCallback f, VsyncCallback v) { frame = f; vsync = v; }
        public void run() {
            synchronized (mPending) { if (!mPending.remove(this)) return; }
            try { if (frame != null) frame.doFrame(Frames.frameNanos); else vsync.onVsync(FRAME); }
            catch (Throwable t) { Droid.report(frame != null ? "doFrame" : "onVsync", t); }
        }
    }
    private static final FrameData FRAME = new FrameData();
}
