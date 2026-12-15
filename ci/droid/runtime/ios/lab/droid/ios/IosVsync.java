package lab.droid.ios;

import org.robovm.apple.coreanimation.CADisplayLink;
import org.robovm.apple.uikit.UIScreen;

/**
 * The display's refresh as a clock for render threads (GLSurfaceView and the like): one CADisplayLink on the main run
 * loop at the screen's full rate (120 Hz on ProMotion iPhones), paused whenever nobody has waited on it for a second so it
 * costs nothing when idle. Waiting threads wake on the frame, the way Android's render threads are paced by vsync.
 */
final class IosVsync {
    private final IosBackend be;
    private final Object lock = new Object();
    private Vsync link; private boolean starting;   // Vsync: a display link whose callback RoboVM's tree shaker can't drop
    private long frame, frameNanos; private int idleFrames, waiters, rate;
    private long silentUntil; private boolean saidSilent;   // the display link gave no tick: callers pace themselves for a while
    IosVsync(IosBackend be) { this.be = be; }

    int rate() {
        if (rate == 0) { try { rate = (int) UIScreen.getMainScreen().getMaximumFramesPerSecond(); } catch (Throwable t) { rate = 60; } if (rate <= 0) rate = 60; }
        return rate;
    }

    /** blocks until the next refresh; the frame's time (System.nanoTime), or -1 on the main thread (which must not wait) */
    long await() {
        if (be.isMainThread()) return -1;
        synchronized (lock) {
            idleFrames = 0; waiters++;
            if (link == null || link.link.isPaused()) wake();
            long f = frame, t0 = System.nanoTime();
            if (t0 < silentUntil) { waiters--; return -1; }
            try {
                // the simulator (and a screen that is off) can leave the display link silent: a render thread that
                // waited for it forever drew one frame only (Pixel Wheels, Dec 15), so after 100 ms it paces itself
                while (frame == f) {
                    if (System.nanoTime() - t0 > 100_000_000L) {
                        silentUntil = System.nanoTime() + 2_000_000_000L;
                        if (!saidSilent) { saidSilent = true; lab.droid.Droid.log("frames: display link gave no tick in 100 ms, render threads use their own timer"); }
                        return -1;
                    }
                    lock.wait(20);
                }
            }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            finally { waiters--; }
            return frameNanos;
        }
    }
    private void wake() {   // under lock
        if (starting) return;
        starting = true;
        be.post(new Runnable() { public void run() {
            synchronized (lock) {
                starting = false;
                if (link == null) link = new Vsync(new Vsync.Tick() { public void tick(CADisplayLink l) { IosVsync.this.tick(); } });
                link.link.setPaused(false);
            }
        }}, 0);
    }
    private void tick() {
        synchronized (lock) {
            frame++; frameNanos = System.nanoTime();
            lock.notifyAll();
            if (waiters == 0 && ++idleFrames > rate()) { link.link.setPaused(true); idleFrames = 0; }
        }
    }
}
