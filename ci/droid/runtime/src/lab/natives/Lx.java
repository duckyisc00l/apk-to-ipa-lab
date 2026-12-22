package lab.natives;

/**
 * The app's own Android native libraries (lib/arm64-v8a/*.so), translated into the iPhone app by ci/natives/lx.
 * {@link #start} runs their constructors and each library's JNI_OnLoad once, before the app's code, because MobiVM
 * treats them as linked-in libraries and so System.loadLibrary does nothing for them. Returns how many libraries
 * had a JNI_OnLoad, or -1 when the app has no translated libraries.
 */
public final class Lx {
    private Lx() {}
    private static native int start0();
    private static native void fbo0(int fbo);
    private static native long frames0();
    /** how many frames translated code has put on the screen (0 when the app has none) */
    public static long framesShown() { if (started < 0) return 0; try { return frames0(); } catch (UnsatisfiedLinkError e) { return 0; } }
    /**
     * the framebuffer that stands for "framebuffer 0" on this thread, for translated code: the runtime's EGL (an app's
     * GLSurfaceView, Godot's renderer) makes the surface current on the Java side, and the engine then binds 0 to draw
     */
    public static void defaultFbo(int fbo) {
        if (started < 0) return;
        try { fbo0(fbo); } catch (UnsatisfiedLinkError e) { started = -1; }
    }
    private static volatile int started = -2;
    public static synchronized int start() {
        if (started != -2) return started;
        try { started = start0(); }
        catch (UnsatisfiedLinkError e) { started = -1; }
        return started;
    }
}
