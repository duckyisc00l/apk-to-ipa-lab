package android.opengl;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGL11;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;
import lab.droid.Droid;

/**
 * A view drawn with OpenGL ES by a Renderer on its own thread, as on Android. EGL is the runtime's (lab.droid.gl.Egl):
 * on iPhone the drawing goes to a GPU layer in the view; on the Linux test bench GL calls are counted, not drawn.
 */
public class GLSurfaceView extends SurfaceView implements SurfaceHolder.Callback2 {
    public static final int DEBUG_CHECK_GL_ERROR = 1;
    public static final int DEBUG_LOG_GL_CALLS = 2;
    public static final int RENDERMODE_CONTINUOUSLY = 1;
    public static final int RENDERMODE_WHEN_DIRTY = 0;

    public interface GLWrapper { GL wrap(GL gl); }
    public interface Renderer {
        void onSurfaceCreated(GL10 gl, EGLConfig config);
        void onSurfaceChanged(GL10 gl, int width, int height);
        void onDrawFrame(GL10 gl);
    }
    public interface EGLContextFactory {
        EGLContext createContext(EGL10 egl, EGLDisplay display, EGLConfig eglConfig);
        void destroyContext(EGL10 egl, EGLDisplay display, EGLContext context);
    }
    public interface EGLWindowSurfaceFactory {
        EGLSurface createWindowSurface(EGL10 egl, EGLDisplay display, EGLConfig config, Object nativeWindow);
        void destroySurface(EGL10 egl, EGLDisplay display, EGLSurface surface);
    }
    public interface EGLConfigChooser { EGLConfig chooseConfig(EGL10 egl, EGLDisplay display); }

    private Renderer mRenderer;
    private EGLConfigChooser mChooser;
    private EGLContextFactory mContextFactory;
    private EGLWindowSurfaceFactory mSurfaceFactory;
    private GLWrapper mWrapper;
    private int mVersion = 1, mDebug, mRenderMode = RENDERMODE_CONTINUOUSLY;
    private boolean mPreserve;
    private GLThread mThread;

    public GLSurfaceView(Context c) { super(c); getHolder().addCallback(this); }
    public GLSurfaceView(Context c, AttributeSet a) { super(c, a); getHolder().addCallback(this); }

    @Override protected String lab$kind() { return "view"; }   // the GPU layer covers it; nothing for the canvas to paint

    public void setGLWrapper(GLWrapper w) { mWrapper = w; }
    public void setDebugFlags(int f) { mDebug = f; }
    public int getDebugFlags() { return mDebug; }
    public void setPreserveEGLContextOnPause(boolean p) { mPreserve = p; }
    public boolean getPreserveEGLContextOnPause() { return mPreserve; }
    public void setRenderer(Renderer r) {
        if (mThread != null) throw new IllegalStateException("setRenderer has already been called for this instance.");
        if (mChooser == null) mChooser = new ComponentChooser(8, 8, 8, 0, 16, 0);
        if (mContextFactory == null) mContextFactory = new DefaultContextFactory();
        if (mSurfaceFactory == null) mSurfaceFactory = new DefaultSurfaceFactory();
        mRenderer = r;
        mThread = new GLThread();
        mThread.start();
    }
    private void beforeRenderer() { if (mThread != null) throw new IllegalStateException("setRenderer has already been called for this instance."); }
    public void setEGLContextFactory(EGLContextFactory f) { beforeRenderer(); mContextFactory = f; }
    public void setEGLWindowSurfaceFactory(EGLWindowSurfaceFactory f) { beforeRenderer(); mSurfaceFactory = f; }
    public void setEGLConfigChooser(EGLConfigChooser c) { beforeRenderer(); mChooser = c; }
    public void setEGLConfigChooser(boolean needDepth) { setEGLConfigChooser(new ComponentChooser(8, 8, 8, 0, needDepth ? 16 : 0, 0)); }
    public void setEGLConfigChooser(int r, int g, int b, int a, int depth, int stencil) { setEGLConfigChooser(new ComponentChooser(r, g, b, a, depth, stencil)); }
    public void setEGLContextClientVersion(int v) { beforeRenderer(); mVersion = v; }
    public void setRenderMode(int mode) {
        if (mode != RENDERMODE_WHEN_DIRTY && mode != RENDERMODE_CONTINUOUSLY) throw new IllegalArgumentException("renderMode");
        mRenderMode = mode; if (mThread != null) mThread.wake();
    }
    public int getRenderMode() { return mRenderMode; }
    public void requestRender() { if (mThread != null) mThread.request(); }

    // SurfaceHolder.Callback2: the view's surface came and went (SurfaceView calls these on the main thread)
    public void surfaceCreated(SurfaceHolder h) { if (mThread != null) mThread.surface(true); }
    public void surfaceDestroyed(SurfaceHolder h) { if (mThread != null) mThread.surface(false); }
    public void surfaceChanged(SurfaceHolder h, int format, int w, int hgt) { if (mThread != null) mThread.size(w, hgt); }
    public void surfaceRedrawNeededAsync(SurfaceHolder h, Runnable done) { requestRender(); if (done != null) post(done); }
    @Deprecated public void surfaceRedrawNeeded(SurfaceHolder h) { requestRender(); }

    public void onPause() { if (mThread != null) mThread.paused(true); }
    public void onResume() { if (mThread != null) mThread.paused(false); }
    public void queueEvent(Runnable r) {
        if (r == null) throw new IllegalArgumentException("r must not be null");
        if (mThread != null) mThread.queue(r);
    }
    @Override protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (mThread != null && mThread.exited && mRenderer != null) { mThread = new GLThread(); mThread.start(); }
    }
    @Override protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (mThread != null) mThread.quit();
    }

    /** the render thread: owns the EGL context and surface, calls the Renderer */
    private final class GLThread extends Thread {
        private final Object lock = new Object();
        private final ArrayList<Runnable> events = new ArrayList<Runnable>();
        private boolean hasSurface, paused, quit, requested = true, sizeChanged = true, current;
        private final int[] sizeOut = new int[1];
        volatile boolean exited;
        private int width, height;
        private EGL10 egl; private EGLDisplay display; private EGLConfig config; private EGLContext context; private EGLSurface surface;
        private GL10 gl;

        GLThread() { super("GLThread"); setDaemon(true); }
        void wake() { synchronized (lock) { lock.notifyAll(); } }
        void request() { synchronized (lock) { requested = true; lock.notifyAll(); } }
        void surface(boolean has) { synchronized (lock) { hasSurface = has; if (has) { requested = true; sizeChanged = true; } lock.notifyAll(); } }
        void size(int w, int h) { synchronized (lock) { width = w; height = h; sizeChanged = true; requested = true; lock.notifyAll(); } }
        void paused(boolean p) { synchronized (lock) { paused = p; if (!p) requested = true; lock.notifyAll(); } }
        void queue(Runnable r) { synchronized (lock) { events.add(r); lock.notifyAll(); } }
        void quit() { synchronized (lock) { quit = true; lock.notifyAll(); } }

        @Override public void run() {
            try { loop(); }
            catch (Throwable t) { Droid.report(t); }
            finally { destroySurface(); destroyContext(); exited = true; }
        }
        private boolean ready() { return hasSurface && !paused && width > 0 && height > 0 && (requested || mRenderMode == RENDERMODE_CONTINUOUSLY); }
        private void loop() throws InterruptedException {
            long last = 0;
            while (true) {
                Runnable event = null; boolean changed = false; int w, h;
                synchronized (lock) {
                    while (!quit && events.isEmpty() && !ready()) {
                        if (!hasSurface && surface != null) break;   // let go of the surface below
                        lock.wait();
                    }
                    if (quit) return;
                    if (!events.isEmpty()) event = events.remove(0);
                    w = width; h = height;
                    if (event == null) {
                        if (!hasSurface) { /* fall through to release */ }
                        else { changed = sizeChanged; sizeChanged = false; requested = false; }
                    }
                }
                if (event != null) { current = false; event.run(); continue; }   // queueEvent work may switch contexts
                if (!hasSurface) { destroySurface(); if (!mPreserve) destroyContext(); continue; }
                if (context == null && !makeContext()) return;
                if (surface == null) {
                    surface = mSurfaceFactory.createWindowSurface(egl, display, config, getHolder());
                    if (surface == null || surface == EGL10.EGL_NO_SURFACE) { Droid.log("droid-gl: no window surface (" + GLUtils.getEGLErrorString(egl.eglGetError()) + ")"); surface = null; Thread.sleep(100); continue; }
                    if (!egl.eglMakeCurrent(display, surface, surface, context)) { Droid.log("droid-gl: eglMakeCurrent failed"); return; }
                    created();
                    changed = true;
                } else if (!current && !egl.eglMakeCurrent(display, surface, surface, context)) { Droid.log("droid-gl: eglMakeCurrent failed"); return; }
                current = true;   // stays current on this thread until an event or the surface changes it
                if (changed) {
                    int[] v = sizeOut;
                    if (egl.eglQuerySurface(display, surface, EGL10.EGL_WIDTH, v) && v[0] > 0) w = v[0];
                    if (egl.eglQuerySurface(display, surface, EGL10.EGL_HEIGHT, v) && v[0] > 0) h = v[0];
                    mRenderer.onSurfaceChanged(gl, w, h);
                }
                mRenderer.onDrawFrame(gl);
                egl.eglSwapBuffers(display, surface);
                if (mRenderMode == RENDERMODE_CONTINUOUSLY) {   // paced by the screen's refresh (60 or 120 Hz), as Android's vsync does
                    lab.droid.gl.GlPlatform x = lab.droid.gl.GlPlatform.Holder.platform;
                    if (x == null || x.waitVsync() < 0) {
                        long now = System.nanoTime(), wait = 16_666_667L - (now - last);
                        if (wait > 1_000_000L) Thread.sleep(wait / 1_000_000L);
                        last = System.nanoTime();
                    }
                }
            }
        }
        private boolean makeContext() {
            egl = (EGL10) EGLContext.getEGL();
            display = egl.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            egl.eglInitialize(display, new int[2]);
            if (config == null) config = mChooser.chooseConfig(egl, display);
            context = mContextFactory.createContext(egl, display, config);
            if (context == null || context == EGL10.EGL_NO_CONTEXT) { context = null; Droid.log("droid-gl: no GL context (" + GLUtils.getEGLErrorString(egl.eglGetError()) + ")"); return false; }
            GL g = context.getGL();
            if (mWrapper != null) g = mWrapper.wrap(g);
            gl = (GL10) g;
            return true;
        }
        private boolean createdOnce;
        private void created() {
            // a context kept over a pause (iPhone keeps them) doesn't need its textures made again; a new one does
            if (!createdOnce || !mPreserve) mRenderer.onSurfaceCreated(gl, config);
            createdOnce = true;
        }
        private void destroySurface() {
            current = false;
            if (surface == null) return;
            egl.eglMakeCurrent(display, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
            mSurfaceFactory.destroySurface(egl, display, surface);
            surface = null;
        }
        private void destroyContext() {
            current = false;
            if (context == null) return;
            mContextFactory.destroyContext(egl, display, context);
            context = null; createdOnce = false;
        }
    }

    private final class DefaultContextFactory implements EGLContextFactory {
        public EGLContext createContext(EGL10 egl, EGLDisplay d, EGLConfig c) {
            int[] attribs = { 0x3098 /* EGL_CONTEXT_CLIENT_VERSION */, mVersion, EGL10.EGL_NONE };
            return egl.eglCreateContext(d, c, EGL10.EGL_NO_CONTEXT, mVersion != 0 ? attribs : null);
        }
        public void destroyContext(EGL10 egl, EGLDisplay d, EGLContext c) { egl.eglDestroyContext(d, c); }
    }
    private static final class DefaultSurfaceFactory implements EGLWindowSurfaceFactory {
        public EGLSurface createWindowSurface(EGL10 egl, EGLDisplay d, EGLConfig c, Object win) { return egl.eglCreateWindowSurface(d, c, win, null); }
        public void destroySurface(EGL10 egl, EGLDisplay d, EGLSurface s) { egl.eglDestroySurface(d, s); }
    }
    /** Android's default: the first config with exactly these colour sizes and at least this depth and stencil */
    private final class ComponentChooser implements EGLConfigChooser {
        final int r, g, b, a, depth, stencil;
        ComponentChooser(int r, int g, int b, int a, int depth, int stencil) { this.r = r; this.g = g; this.b = b; this.a = a; this.depth = depth; this.stencil = stencil; }
        public EGLConfig chooseConfig(EGL10 egl, EGLDisplay d) {
            int rt = mVersion >= 3 ? 0x40 : mVersion == 2 ? 4 : 1;
            int[] spec = { EGL10.EGL_RED_SIZE, r, EGL10.EGL_GREEN_SIZE, g, EGL10.EGL_BLUE_SIZE, b, EGL10.EGL_ALPHA_SIZE, a,
                EGL10.EGL_DEPTH_SIZE, depth, EGL10.EGL_STENCIL_SIZE, stencil, EGL10.EGL_RENDERABLE_TYPE, rt, EGL10.EGL_NONE };
            int[] num = new int[1];
            egl.eglChooseConfig(d, spec, null, 0, num);
            if (num[0] <= 0) throw new IllegalArgumentException("No configs match configSpec");
            EGLConfig[] all = new EGLConfig[num[0]];
            egl.eglChooseConfig(d, spec, all, all.length, num);
            int[] v = new int[1];
            for (EGLConfig c : all) {
                int dd = get(egl, d, c, EGL10.EGL_DEPTH_SIZE, v), ss = get(egl, d, c, EGL10.EGL_STENCIL_SIZE, v);
                if (dd >= depth && ss >= stencil && get(egl, d, c, EGL10.EGL_RED_SIZE, v) == r && get(egl, d, c, EGL10.EGL_GREEN_SIZE, v) == g
                    && get(egl, d, c, EGL10.EGL_BLUE_SIZE, v) == b && get(egl, d, c, EGL10.EGL_ALPHA_SIZE, v) == a) return c;
            }
            throw new IllegalArgumentException("No config chosen");
        }
        private int get(EGL10 egl, EGLDisplay d, EGLConfig c, int attr, int[] v) { return egl.eglGetConfigAttrib(d, c, attr, v) ? v[0] : 0; }
    }
}
