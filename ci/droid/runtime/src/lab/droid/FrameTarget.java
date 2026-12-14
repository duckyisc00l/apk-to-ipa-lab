package lab.droid;

/** a camera2 output surface that takes camera frames itself (MediaRecorder's surface), at the size it asks for */
public interface FrameTarget extends Av.Frames {
    int width();
    int height();
}
