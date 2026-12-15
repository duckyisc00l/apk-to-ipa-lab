package lab.droid;

import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Frames of the old camera API (android.hardware.Camera) for recorders. Each recorder listens to the camera it was
 * given (or any camera, null). If its camera sends nothing for half a second while another one streams (an app that
 * handed over a camera it later reopened), the recorder takes the streaming camera's frames, and says so once.
 */
public final class CameraFrames {
    private static final class L { final Object cam; final Av.Frames to; final long since = System.nanoTime(); volatile long last; volatile boolean any; L(Object c, Av.Frames t) { cam = c; to = t; } }
    private static final CopyOnWriteArrayList<L> sL = new CopyOnWriteArrayList<L>();
    private CameraFrames() {}
    /** start sending frames of camera (null: any) to a recorder */
    public static void listen(Object camera, Av.Frames to) { stop(to); if (to != null) sL.add(new L(camera, to)); }
    /** stop sending frames to this recorder */
    public static void stop(Av.Frames to) { for (L l : sL) if (l.to == to) sL.remove(l); }
    public static void offer(Object camera, Av.Frame f) {
        if (sL.isEmpty()) return;
        long now = System.nanoTime();
        for (L l : sL) {
            boolean mine = l.cam == null || l.cam == camera;
            if (!mine && !l.any && now - Math.max(l.since, l.last) > 500000000L) { l.any = true; Droid.log("camera: the recorder's camera sends no frames; recording the camera that does"); }
            if (mine || l.any) { if (mine) l.last = now; l.to.frame(f); }
        }
    }
}
