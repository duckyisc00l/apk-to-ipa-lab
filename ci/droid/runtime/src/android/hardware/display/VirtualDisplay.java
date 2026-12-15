package android.hardware.display;

/** Screen recording and casting surfaces: not available on iPhone (createVirtualDisplay gives null, as when it's refused). */
public final class VirtualDisplay {
    public static abstract class Callback { public void onPaused() {} public void onResumed() {} public void onStopped() {} }
    VirtualDisplay() {}
    public android.view.Display getDisplay() { return null; }
    public android.view.Surface getSurface() { return null; }
    public void setSurface(android.view.Surface s) {}
    public void resize(int w, int h, int dpi) {}
    public void release() {}
}
