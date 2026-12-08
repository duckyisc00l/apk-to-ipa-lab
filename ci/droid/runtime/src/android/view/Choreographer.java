package android.view;

import java.util.ArrayList;
import lab.droid.Droid;

/** Android's per-frame clock: callbacks run on the main thread at the next 60 Hz frame (as at vsync). */
public final class Choreographer {
    public interface FrameCallback { void doFrame(long frameTimeNanos); }
    public interface VsyncCallback { void onVsync(FrameData data); }
    public static class FrameData { public long getFrameTimeNanos() { return System.nanoTime(); } }
    private static Choreographer sInstance;
    private final ArrayList<Object[]> mPending = new ArrayList<Object[]>();
    private Choreographer() {}
    public static Choreographer getInstance() { if (sInstance == null) sInstance = new Choreographer(); return sInstance; }
    public static long getFrameDelay() { return 16; }
    public static void setFrameDelay(long d) {}
    public long getFrameTime() { return android.os.SystemClock.uptimeMillis(); }
    public long getFrameTimeNanos() { return System.nanoTime(); }
    public void postFrameCallback(FrameCallback cb) { postFrameCallbackDelayed(cb, 0); }
    public void postFrameCallbackDelayed(final FrameCallback cb, long delayMillis) {
        if (cb == null) throw new IllegalArgumentException("callback must not be null");
        final Object[] entry = { cb };
        synchronized (mPending) { mPending.add(entry); }
        Droid.be.post(new Runnable() { public void run() {
            synchronized (mPending) { if (!mPending.remove(entry)) return; }
            final long t = System.nanoTime();
            Droid.guard("doFrame", new Runnable() { public void run() { cb.doFrame(t); } });
        }}, 16 + Math.max(0, delayMillis));
    }
    public void removeFrameCallback(FrameCallback cb) { synchronized (mPending) { for (int i = mPending.size() - 1; i >= 0; i--) if (mPending.get(i)[0] == cb) mPending.remove(i); } }
    public void postVsyncCallback(final VsyncCallback cb) {
        Droid.be.post(new Runnable() { public void run() { Droid.guard("onVsync", new Runnable() { public void run() { cb.onVsync(new FrameData()); } }); } }, 16);
    }
    public void removeVsyncCallback(VsyncCallback cb) {}
}
