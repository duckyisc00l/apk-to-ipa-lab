package android.graphics;

/** The canvas a RenderNode records into. */
public class RecordingCanvas extends Canvas {
    RecordingCanvas(lab.droid.Recorder r, int w, int h) { super(r, w, h); }
    @Override public boolean isHardwareAccelerated() { return true; }
}
