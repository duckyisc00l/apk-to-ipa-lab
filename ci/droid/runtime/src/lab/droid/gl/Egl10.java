package lab.droid.gl;

import java.util.List;
import javax.microedition.khronos.egl.*;
import javax.microedition.khronos.opengles.GL;

/** javax.microedition.khronos.egl (EGL10/EGL11, used by GLSurfaceView and older apps) on {@link Egl} */
public final class Egl10 implements EGL11 {
    static final class Display extends EGLDisplay { final boolean real; Display(boolean r) { real = r; } }
    static final class Cfg extends EGLConfig { final Egl.Config c; Cfg(Egl.Config c) { this.c = c; } @Override public String toString() { return c.toString(); } }
    static final class Ctx extends EGLContext {
        final Egl.Ctx c; private GL gl;
        Ctx(Egl.Ctx c) { this.c = c; }
        public GL getGL() { if (gl == null) gl = new GL10Impl(); return gl; }
    }
    static final class Surf extends EGLSurface { final Egl.Surf s; Surf(Egl.Surf s) { this.s = s; } }

    public static final EGLDisplay NO_DISPLAY = new Display(false);
    public static final EGLContext NO_CONTEXT = new Ctx(null);
    public static final EGLSurface NO_SURFACE = new Surf(null);
    static final Display DISPLAY = new Display(true);
    private static final Cfg[] CFGS = new Cfg[Egl.CONFIGS.size()];
    static { for (int i = 0; i < CFGS.length; i++) CFGS[i] = new Cfg(Egl.CONFIGS.get(i)); }
    static Cfg cfg(Egl.Config c) { return CFGS[c.id - 1]; }
    private static final ThreadLocal<Object[]> CUR = new ThreadLocal<Object[]>();

    private static Egl.Config c(EGLConfig x) { return x instanceof Cfg ? ((Cfg) x).c : null; }
    private static Egl.Ctx c(EGLContext x) { return x instanceof Ctx ? ((Ctx) x).c : null; }
    private static Egl.Surf s(EGLSurface x) { return x instanceof Surf ? ((Surf) x).s : null; }
    private static boolean bad(EGLDisplay d) { return d != DISPLAY && !Egl.fail(EGL_BAD_DISPLAY); }

    public EGLDisplay eglGetDisplay(Object nativeDisplay) { return DISPLAY; }
    public boolean eglInitialize(EGLDisplay d, int[] mm) { if (bad(d)) return false; if (mm != null && mm.length >= 2) { mm[0] = 1; mm[1] = 4; } return Egl.ok(); }
    public boolean eglTerminate(EGLDisplay d) { return Egl.ok(); }
    public String eglQueryString(EGLDisplay d, int name) { return Egl.queryString(name); }
    public int eglGetError() { return Egl.error(); }

    public boolean eglGetConfigs(EGLDisplay d, EGLConfig[] out, int size, int[] num) {
        if (bad(d)) return false;
        int n = out == null ? CFGS.length : Math.min(size, CFGS.length);
        if (out != null) for (int i = 0; i < n; i++) out[i] = CFGS[i];
        if (num != null && num.length > 0) num[0] = n;
        return Egl.ok();
    }
    public boolean eglChooseConfig(EGLDisplay d, int[] attribs, EGLConfig[] out, int size, int[] num) {
        if (bad(d)) return false;
        List<Egl.Config> l = Egl.choose(attribs, 0);
        int n = out == null ? l.size() : Math.min(size, l.size());
        if (out != null) for (int i = 0; i < n; i++) out[i] = cfg(l.get(i));
        if (num != null && num.length > 0) num[0] = n;
        return Egl.ok();
    }
    public boolean eglGetConfigAttrib(EGLDisplay d, EGLConfig config, int attr, int[] value) {
        Egl.Config c = c(config);
        if (c == null) return Egl.fail(EGL_BAD_CONFIG);
        int v = c.get(attr);
        if (v == Integer.MIN_VALUE) return Egl.fail(EGL_BAD_ATTRIBUTE);
        value[0] = v; return Egl.ok();
    }
    public EGLContext eglCreateContext(EGLDisplay d, EGLConfig config, EGLContext share, int[] attribs) {
        if (bad(d)) return NO_CONTEXT;
        Egl.Ctx x = Egl.createContext(c(config), c(share), attribs, 0);
        return x == null ? NO_CONTEXT : new Ctx(x);
    }
    public boolean eglDestroyContext(EGLDisplay d, EGLContext ctx) { return Egl.destroyContext(c(ctx)); }
    public EGLSurface eglCreateWindowSurface(EGLDisplay d, EGLConfig config, Object window, int[] attribs) {
        if (bad(d)) return NO_SURFACE;
        Egl.Surf x = Egl.createWindow(c(config), window);
        return x == null ? NO_SURFACE : new Surf(x);
    }
    public EGLSurface eglCreatePbufferSurface(EGLDisplay d, EGLConfig config, int[] attribs) {
        if (bad(d)) return NO_SURFACE;
        Egl.Surf x = Egl.createPbuffer(c(config), attribs, 0);
        return x == null ? NO_SURFACE : new Surf(x);
    }
    public EGLSurface eglCreatePixmapSurface(EGLDisplay d, EGLConfig config, Object pixmap, int[] attribs) { lab.droid.Droid.missing("EGL pixmap surfaces"); Egl.fail(EGL_BAD_NATIVE_PIXMAP); return NO_SURFACE; }
    public boolean eglDestroySurface(EGLDisplay d, EGLSurface s) { return Egl.destroySurface(s(s)); }
    public boolean eglMakeCurrent(EGLDisplay d, EGLSurface draw, EGLSurface read, EGLContext ctx) {
        boolean r = Egl.makeCurrent(s(draw), s(read), c(ctx));
        if (r) { if (c(ctx) == null) CUR.remove(); else CUR.set(new Object[] { ctx, draw, read }); }
        return r;
    }
    public EGLContext eglGetCurrentContext() { Object[] c = CUR.get(); return c == null ? NO_CONTEXT : (EGLContext) c[0]; }
    public EGLSurface eglGetCurrentSurface(int which) { Object[] c = CUR.get(); return c == null ? NO_SURFACE : (EGLSurface) c[which == EGL_READ ? 2 : 1]; }
    public EGLDisplay eglGetCurrentDisplay() { return CUR.get() == null ? NO_DISPLAY : DISPLAY; }
    public boolean eglQueryContext(EGLDisplay d, EGLContext ctx, int attr, int[] value) { return Egl.queryContext(c(ctx), attr, value, 0); }
    public boolean eglQuerySurface(EGLDisplay d, EGLSurface s, int attr, int[] value) { return Egl.querySurface(s(s), attr, value, 0); }
    public boolean eglSwapBuffers(EGLDisplay d, EGLSurface s) { return Egl.swap(s(s)); }
    public boolean eglCopyBuffers(EGLDisplay d, EGLSurface s, Object pixmap) { lab.droid.Droid.missing("eglCopyBuffers"); return Egl.fail(EGL_BAD_NATIVE_PIXMAP); }
    public boolean eglWaitGL() { GlHolder.gl.glFinish(); return Egl.ok(); }
    public boolean eglWaitNative(int engine, Object target) { return Egl.ok(); }
}
