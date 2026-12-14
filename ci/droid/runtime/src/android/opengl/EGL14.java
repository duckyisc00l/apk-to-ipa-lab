package android.opengl;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import lab.droid.gl.Egl;

/** EGL 1.4 for apps that set up GL themselves (video, camera and engine code), on the runtime's EGL (lab.droid.gl.Egl) */
public class EGL14 {
    public static final int EGL_ALPHA_MASK_SIZE = 12350;
    public static final int EGL_ALPHA_SIZE = 12321;
    public static final int EGL_BACK_BUFFER = 12420;
    public static final int EGL_BAD_ACCESS = 12290;
    public static final int EGL_BAD_ALLOC = 12291;
    public static final int EGL_BAD_ATTRIBUTE = 12292;
    public static final int EGL_BAD_CONFIG = 12293;
    public static final int EGL_BAD_CONTEXT = 12294;
    public static final int EGL_BAD_CURRENT_SURFACE = 12295;
    public static final int EGL_BAD_DISPLAY = 12296;
    public static final int EGL_BAD_MATCH = 12297;
    public static final int EGL_BAD_NATIVE_PIXMAP = 12298;
    public static final int EGL_BAD_NATIVE_WINDOW = 12299;
    public static final int EGL_BAD_PARAMETER = 12300;
    public static final int EGL_BAD_SURFACE = 12301;
    public static final int EGL_BIND_TO_TEXTURE_RGB = 12345;
    public static final int EGL_BIND_TO_TEXTURE_RGBA = 12346;
    public static final int EGL_BLUE_SIZE = 12322;
    public static final int EGL_BUFFER_DESTROYED = 12437;
    public static final int EGL_BUFFER_PRESERVED = 12436;
    public static final int EGL_BUFFER_SIZE = 12320;
    public static final int EGL_CLIENT_APIS = 12429;
    public static final int EGL_COLOR_BUFFER_TYPE = 12351;
    public static final int EGL_CONFIG_CAVEAT = 12327;
    public static final int EGL_CONFIG_ID = 12328;
    public static final int EGL_CONFORMANT = 12354;
    public static final int EGL_CONTEXT_CLIENT_TYPE = 12439;
    public static final int EGL_CONTEXT_CLIENT_VERSION = 12440;
    public static final int EGL_CONTEXT_LOST = 12302;
    public static final int EGL_CORE_NATIVE_ENGINE = 12379;
    public static final int EGL_DEFAULT_DISPLAY = 0;
    public static final int EGL_DEPTH_SIZE = 12325;
    public static final int EGL_DISPLAY_SCALING = 10000;
    public static final int EGL_DRAW = 12377;
    public static final int EGL_EXTENSIONS = 12373;
    public static final int EGL_FALSE = 0;
    public static final int EGL_GREEN_SIZE = 12323;
    public static final int EGL_HEIGHT = 12374;
    public static final int EGL_HORIZONTAL_RESOLUTION = 12432;
    public static final int EGL_LARGEST_PBUFFER = 12376;
    public static final int EGL_LEVEL = 12329;
    public static final int EGL_LUMINANCE_BUFFER = 12431;
    public static final int EGL_LUMINANCE_SIZE = 12349;
    public static final int EGL_MATCH_NATIVE_PIXMAP = 12353;
    public static final int EGL_MAX_PBUFFER_HEIGHT = 12330;
    public static final int EGL_MAX_PBUFFER_PIXELS = 12331;
    public static final int EGL_MAX_PBUFFER_WIDTH = 12332;
    public static final int EGL_MAX_SWAP_INTERVAL = 12348;
    public static final int EGL_MIN_SWAP_INTERVAL = 12347;
    public static final int EGL_MIPMAP_LEVEL = 12419;
    public static final int EGL_MIPMAP_TEXTURE = 12418;
    public static final int EGL_MULTISAMPLE_RESOLVE = 12441;
    public static final int EGL_MULTISAMPLE_RESOLVE_BOX = 12443;
    public static final int EGL_MULTISAMPLE_RESOLVE_BOX_BIT = 512;
    public static final int EGL_MULTISAMPLE_RESOLVE_DEFAULT = 12442;
    public static final int EGL_NATIVE_RENDERABLE = 12333;
    public static final int EGL_NATIVE_VISUAL_ID = 12334;
    public static final int EGL_NATIVE_VISUAL_TYPE = 12335;
    public static final int EGL_NONE = 12344;
    public static final int EGL_NON_CONFORMANT_CONFIG = 12369;
    public static final int EGL_NOT_INITIALIZED = 12289;
    public static final int EGL_NO_TEXTURE = 12380;
    public static final int EGL_OPENGL_API = 12450;
    public static final int EGL_OPENGL_BIT = 8;
    public static final int EGL_OPENGL_ES2_BIT = 4;
    public static final int EGL_OPENGL_ES_API = 12448;
    public static final int EGL_OPENGL_ES_BIT = 1;
    public static final int EGL_OPENVG_API = 12449;
    public static final int EGL_OPENVG_BIT = 2;
    public static final int EGL_OPENVG_IMAGE = 12438;
    public static final int EGL_PBUFFER_BIT = 1;
    public static final int EGL_PIXEL_ASPECT_RATIO = 12434;
    public static final int EGL_PIXMAP_BIT = 2;
    public static final int EGL_READ = 12378;
    public static final int EGL_RED_SIZE = 12324;
    public static final int EGL_RENDERABLE_TYPE = 12352;
    public static final int EGL_RENDER_BUFFER = 12422;
    public static final int EGL_RGB_BUFFER = 12430;
    public static final int EGL_SAMPLES = 12337;
    public static final int EGL_SAMPLE_BUFFERS = 12338;
    public static final int EGL_SINGLE_BUFFER = 12421;
    public static final int EGL_SLOW_CONFIG = 12368;
    public static final int EGL_STENCIL_SIZE = 12326;
    public static final int EGL_SUCCESS = 12288;
    public static final int EGL_SURFACE_TYPE = 12339;
    public static final int EGL_SWAP_BEHAVIOR = 12435;
    public static final int EGL_SWAP_BEHAVIOR_PRESERVED_BIT = 1024;
    public static final int EGL_TEXTURE_2D = 12383;
    public static final int EGL_TEXTURE_FORMAT = 12416;
    public static final int EGL_TEXTURE_RGB = 12381;
    public static final int EGL_TEXTURE_RGBA = 12382;
    public static final int EGL_TEXTURE_TARGET = 12417;
    public static final int EGL_TRANSPARENT_BLUE_VALUE = 12341;
    public static final int EGL_TRANSPARENT_GREEN_VALUE = 12342;
    public static final int EGL_TRANSPARENT_RED_VALUE = 12343;
    public static final int EGL_TRANSPARENT_RGB = 12370;
    public static final int EGL_TRANSPARENT_TYPE = 12340;
    public static final int EGL_TRUE = 1;
    public static final int EGL_VENDOR = 12371;
    public static final int EGL_VERSION = 12372;
    public static final int EGL_VERTICAL_RESOLUTION = 12433;
    public static final int EGL_VG_ALPHA_FORMAT = 12424;
    public static final int EGL_VG_ALPHA_FORMAT_NONPRE = 12427;
    public static final int EGL_VG_ALPHA_FORMAT_PRE = 12428;
    public static final int EGL_VG_ALPHA_FORMAT_PRE_BIT = 64;
    public static final int EGL_VG_COLORSPACE = 12423;
    public static final int EGL_VG_COLORSPACE_LINEAR = 12426;
    public static final int EGL_VG_COLORSPACE_LINEAR_BIT = 32;
    public static final int EGL_VG_COLORSPACE_sRGB = 12425;
    public static final int EGL_WIDTH = 12375;
    public static final int EGL_WINDOW_BIT = 4;
    public static EGLContext EGL_NO_CONTEXT = new EGLContext(0, null);
    public static EGLDisplay EGL_NO_DISPLAY = new EGLDisplay(0, null);
    public static EGLSurface EGL_NO_SURFACE = new EGLSurface(0, null);
    public EGL14() {}

    private static final EGLDisplay DISPLAY = new EGLDisplay(1, "display");
    private static final AtomicLong NEXT = new AtomicLong(0x1000);
    private static final EGLConfig[] CFGS = new EGLConfig[Egl.CONFIGS.size()];
    static { for (int i = 0; i < CFGS.length; i++) CFGS[i] = new EGLConfig(0x100 + i, Egl.CONFIGS.get(i)); }
    private static final ThreadLocal<Object[]> CUR = new ThreadLocal<Object[]>();
    private static Egl.Config c(EGLConfig x) { return x == null ? null : (Egl.Config) x.lab$obj; }
    private static Egl.Ctx c(EGLContext x) { return x == null ? null : (Egl.Ctx) x.lab$obj; }
    private static Egl.Surf s(EGLSurface x) { return x == null ? null : (Egl.Surf) x.lab$obj; }

    public static int eglGetError() { return Egl.error(); }
    public static EGLDisplay eglGetDisplay(int which) { return DISPLAY; }
    public static EGLDisplay eglGetDisplay(long which) { return DISPLAY; }
    public static boolean eglInitialize(EGLDisplay d, int[] major, int majorOff, int[] minor, int minorOff) {
        if (major != null) major[majorOff] = 1; if (minor != null) minor[minorOff] = 4; return true;
    }
    public static boolean eglTerminate(EGLDisplay d) { return true; }
    public static String eglQueryString(EGLDisplay d, int name) { return Egl.queryString(name); }
    public static boolean eglGetConfigs(EGLDisplay d, EGLConfig[] out, int off, int size, int[] num, int numOff) {
        int n = out == null ? CFGS.length : Math.min(size, CFGS.length);
        if (out != null) for (int i = 0; i < n; i++) out[off + i] = CFGS[i];
        if (num != null) num[numOff] = n;
        return true;
    }
    public static boolean eglChooseConfig(EGLDisplay d, int[] attribs, int attribOff, EGLConfig[] out, int off, int size, int[] num, int numOff) {
        List<Egl.Config> l = Egl.choose(attribs, attribOff);
        int n = out == null ? l.size() : Math.min(size, l.size());
        if (out != null) for (int i = 0; i < n; i++) out[off + i] = CFGS[l.get(i).id - 1];
        if (num != null) num[numOff] = n;
        return true;
    }
    public static boolean eglGetConfigAttrib(EGLDisplay d, EGLConfig config, int attr, int[] value, int off) {
        Egl.Config c = c(config); if (c == null) { return false; }
        int v = c.get(attr); if (v == Integer.MIN_VALUE) return false;
        value[off] = v; return true;
    }
    public static EGLSurface eglCreateWindowSurface(EGLDisplay d, EGLConfig config, Object win, int[] attribs, int off) {
        Egl.Surf s = Egl.createWindow(c(config), win);
        return s == null ? EGL_NO_SURFACE : new EGLSurface(NEXT.incrementAndGet(), s);
    }
    public static EGLSurface eglCreatePbufferSurface(EGLDisplay d, EGLConfig config, int[] attribs, int off) {
        Egl.Surf s = Egl.createPbuffer(c(config), attribs, off);
        return s == null ? EGL_NO_SURFACE : new EGLSurface(NEXT.incrementAndGet(), s);
    }
    @Deprecated public static EGLSurface eglCreatePixmapSurface(EGLDisplay d, EGLConfig config, int pixmap, int[] attribs, int off) { lab.droid.Droid.missing("EGL pixmap surfaces"); return EGL_NO_SURFACE; }
    public static EGLSurface eglCreatePbufferFromClientBuffer(EGLDisplay d, int type, int buffer, EGLConfig config, int[] attribs, int off) { lab.droid.Droid.missing("eglCreatePbufferFromClientBuffer"); return EGL_NO_SURFACE; }
    public static EGLSurface eglCreatePbufferFromClientBuffer(EGLDisplay d, int type, long buffer, EGLConfig config, int[] attribs, int off) { return eglCreatePbufferFromClientBuffer(d, type, (int) buffer, config, attribs, off); }
    public static boolean eglDestroySurface(EGLDisplay d, EGLSurface s) { return Egl.destroySurface(s(s)); }
    public static boolean eglQuerySurface(EGLDisplay d, EGLSurface s, int attr, int[] value, int off) { return Egl.querySurface(s(s), attr, value, off); }
    public static boolean eglBindAPI(int api) { return api == EGL_OPENGL_ES_API; }
    public static int eglQueryAPI() { return EGL_OPENGL_ES_API; }
    public static boolean eglWaitClient() { lab.droid.gl.GlHolder.gl.glFinish(); return true; }
    public static boolean eglReleaseThread() { CUR.remove(); return Egl.makeCurrent(null, null, null); }
    public static boolean eglSurfaceAttrib(EGLDisplay d, EGLSurface s, int attr, int value) { return true; }
    public static boolean eglBindTexImage(EGLDisplay d, EGLSurface s, int buffer) { lab.droid.Droid.missing("eglBindTexImage"); return false; }
    public static boolean eglReleaseTexImage(EGLDisplay d, EGLSurface s, int buffer) { return false; }
    public static boolean eglSwapInterval(EGLDisplay d, int interval) { return true; }
    public static EGLContext eglCreateContext(EGLDisplay d, EGLConfig config, EGLContext share, int[] attribs, int off) {
        Egl.Ctx x = Egl.createContext(c(config), c(share), attribs, off);
        return x == null ? EGL_NO_CONTEXT : new EGLContext(NEXT.incrementAndGet(), x);
    }
    public static boolean eglDestroyContext(EGLDisplay d, EGLContext ctx) { return Egl.destroyContext(c(ctx)); }
    public static boolean eglMakeCurrent(EGLDisplay d, EGLSurface draw, EGLSurface read, EGLContext ctx) {
        boolean r = Egl.makeCurrent(s(draw), s(read), c(ctx));
        if (r) { if (c(ctx) == null) CUR.remove(); else CUR.set(new Object[] { ctx, draw, read }); }
        return r;
    }
    public static EGLContext eglGetCurrentContext() { Object[] c = CUR.get(); return c == null ? EGL_NO_CONTEXT : (EGLContext) c[0]; }
    public static EGLSurface eglGetCurrentSurface(int which) { Object[] c = CUR.get(); return c == null ? EGL_NO_SURFACE : (EGLSurface) c[which == EGL_READ ? 2 : 1]; }
    public static EGLDisplay eglGetCurrentDisplay() { return CUR.get() == null ? EGL_NO_DISPLAY : DISPLAY; }
    public static boolean eglQueryContext(EGLDisplay d, EGLContext ctx, int attr, int[] value, int off) { return Egl.queryContext(c(ctx), attr, value, off); }
    public static boolean eglWaitGL() { lab.droid.gl.GlHolder.gl.glFinish(); return true; }
    public static boolean eglWaitNative(int engine) { return true; }
    public static boolean eglSwapBuffers(EGLDisplay d, EGLSurface s) { return Egl.swap(s(s)); }
    public static boolean eglCopyBuffers(EGLDisplay d, EGLSurface s, int target) { lab.droid.Droid.missing("eglCopyBuffers"); return false; }
}
