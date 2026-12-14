package lab.droid;

/** frames of the old camera API (android.hardware.Camera) for a recorder: one listener, for one camera or any (null) */
public final class CameraFrames {
    private static volatile Object sCam;
    private static volatile Av.Frames sTo;
    private CameraFrames() {}
    public static void listen(Object camera, Av.Frames to) { sCam = camera; sTo = to; }
    public static void offer(Object camera, Av.Frame f) { Av.Frames t = sTo; Object c = sCam; if (t != null && (c == null || c == camera)) t.frame(f); }
}
