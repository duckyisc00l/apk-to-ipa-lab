package lab.droid.ios;

import org.robovm.apple.coreanimation.CADisplayLink;
import org.robovm.apple.foundation.NSRunLoop;
import org.robovm.apple.foundation.NSRunLoopMode;
import org.robovm.apple.uikit.UIScreen;

/**
 * The display's refresh as a clock for render threads (GLSurfaceView and the like): one CADisplayLink on the main run
 * loop at the screen's full rate (120 Hz on ProMotion iPhones), paused whenever nobody has waited on it for a second so it
 * costs nothing when idle. Waiting threads wake on the frame, the way Android's render threads are paced by vsync.
 */
final class IosVsync {
    private final IosBackend be;
    private final Object lock = new Object();
    private CADisplayLink link; private boolean starting;
    private long frame, frameNanos; private int idleFrames, waiters, rate;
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
            if (link == null || link.isPaused()) wake();
            long f = frame;
            try { while (frame == f) lock.wait(50); }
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
                if (link == null) {
                    link = new CADisplayLink(new CADisplayLink.OnUpdateListener() { public void onUpdate(CADisplayLink l) { tick(); } });
                    link.setPreferredFramesPerSecond(0);   // the screen's own maximum
                    link.addToRunLoop(NSRunLoop.getMain(), NSRunLoopMode.Common);
                }
                link.setPaused(false);
            }
        }}, 0);
    }
    private void tick() {
        synchronized (lock) {
            frame++; frameNanos = System.nanoTime();
            lock.notifyAll();
            if (waiters == 0 && ++idleFrames > rate()) { link.setPaused(true); idleFrames = 0; }
        }
    }
}
