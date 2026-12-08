package android.graphics;

/** Recorded drawing calls that can be drawn again (kept as the same call list a Bitmap canvas uses). */
public class Picture {
    private lab.droid.Recorder rec; private int w, h;
    public Picture() {}
    public Picture(Picture src) { if (src != null) { rec = src.rec; w = src.w; h = src.h; } }
    public Canvas beginRecording(int width, int height) { rec = new lab.droid.Recorder(); w = width; h = height; return new Canvas(rec, width, height); }
    public void endRecording() {}
    public int getWidth() { return w; }
    public int getHeight() { return h; }
    public boolean requiresHardwareAcceleration() { return false; }
    public void draw(Canvas c) { if (rec == null) return; final lab.droid.Recorder r = rec; lab.droid.NCanvas n = c.lab$native();
        if (n instanceof lab.droid.Recorder) ((lab.droid.Recorder) n).op(new lab.droid.Recorder.Op() { public void run(lab.droid.NCanvas x) { r.replay(x); } }); else r.replay(n); }
}
