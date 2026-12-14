package lab.droid.gl;

/**
 * What OpenGL ES needs from the platform: contexts, drawables shown in views, the display clock and the GL functions.
 * lab.droid.ios.IosGlPlatform does it with EAGLContext and CAEAGLLayer; lab.droid.headless.HeadlessGlPlatform fakes it
 * for the Linux test bench. EGL, GLSurfaceView and android.opengl.* sit on this.
 */
public interface GlPlatform {
    /** a GL context (EAGLContext on iPhone), version 1, 2 or 3, sharing textures and buffers with share if not null; any thread */
    Object glContext(int version, Object share);
    void glDestroyContext(Object context);
    /** a drawable shown inside a view (GLSurfaceView, SurfaceView, TextureView), sized with it; main thread */
    GlSurface glWindow(android.view.View owner, int depthBits, int stencilBits, int samples);
    /** an off-screen drawable (EGL pbuffer); any thread */
    GlSurface glOffscreen(int width, int height, int depthBits, int stencilBits);
    /** make context current on this thread, drawing into surface (null: none); false if that failed */
    boolean glMakeCurrent(Object context, GlSurface surface);
    interface GlSurface {
        /** size in pixels (follows the view) */
        int width();
        int height();
        /** show what was drawn (the surface's context must be current) */
        void swap();
        void release();
    }
    /**
     * the display's refresh clock for render threads: blocks until the next refresh and returns its time (System.nanoTime),
     * or -1 where there is no display clock (the caller paces itself)
     */
    long waitVsync();
    /** how many times a second the screen refreshes (60, or 120 on ProMotion iPhones) */
    int refreshRate();
    /** the GL functions (android.opengl.GLES10..32 and GL10 call these) */
    Gl gl();
    /** a GPU layer laid over owner for translated native code (ANativeWindow_fromSurface): its handle, or 0 where there is none; any thread */
    long nativeLayer(android.view.View owner);
    /** a bitmap's pixels as ARGB, width x height (for GLUtils.texImage2D), or null */
    int[] pixels(android.graphics.Bitmap bitmap);

    /** set by the platform part at startup (lab.droid.Extensions tries both) */
    final class Holder { public static GlPlatform platform; private Holder() {} }
}
