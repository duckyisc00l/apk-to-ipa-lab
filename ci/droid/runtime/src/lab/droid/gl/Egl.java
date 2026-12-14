package lab.droid.gl;

import android.opengl.EGL14;
import android.view.View;
import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import lab.droid.Droid;


/**
 * EGL for the runtime: one display, a fixed set of configs (8888 / 888 / 565 colour, depth 0/16/24, stencil 0/8, 0 or 4x
 * multisampling) and contexts and surfaces made by the platform (GlPlatform). EGL10 (javax.microedition.khronos.egl),
 * EGL14 (android.opengl) and GLSurfaceView all sit on this, so an app's own EGL code and its GLSurfaceView behave alike.
 */
public final class Egl {
    private Egl() {}

    public static final class Config {
        public final int id, r, g, b, a, depth, stencil, samples;
        Config(int id, int r, int g, int b, int a, int depth, int stencil, int samples) { this.id = id; this.r = r; this.g = g; this.b = b; this.a = a; this.depth = depth; this.stencil = stencil; this.samples = samples; }
        public int get(int attr) {
            switch (attr) {
                case EGL14.EGL_RED_SIZE: return r; case EGL14.EGL_GREEN_SIZE: return g; case EGL14.EGL_BLUE_SIZE: return b; case EGL14.EGL_ALPHA_SIZE: return a;
                case EGL14.EGL_BUFFER_SIZE: return r + g + b + a;
                case EGL14.EGL_DEPTH_SIZE: return depth; case EGL14.EGL_STENCIL_SIZE: return stencil;
                case EGL14.EGL_SAMPLES: return samples; case EGL14.EGL_SAMPLE_BUFFERS: return samples > 0 ? 1 : 0;
                case EGL14.EGL_CONFIG_ID: return id;
                case EGL14.EGL_RENDERABLE_TYPE: case EGL14.EGL_CONFORMANT: return ES_BITS;
                case EGL14.EGL_SURFACE_TYPE: return EGL14.EGL_WINDOW_BIT | EGL14.EGL_PBUFFER_BIT;
                case EGL14.EGL_CONFIG_CAVEAT: case EGL14.EGL_TRANSPARENT_TYPE: return EGL14.EGL_NONE;
                case EGL14.EGL_COLOR_BUFFER_TYPE: return EGL14.EGL_RGB_BUFFER;
                case EGL14.EGL_MAX_PBUFFER_WIDTH: case EGL14.EGL_MAX_PBUFFER_HEIGHT: return 4096;
                case EGL14.EGL_MAX_PBUFFER_PIXELS: return 4096 * 4096;
                case EGL14.EGL_MIN_SWAP_INTERVAL: return 0; case EGL14.EGL_MAX_SWAP_INTERVAL: return 1;
                case EGL14.EGL_NATIVE_RENDERABLE: return 1;
                case RECORDABLE_ANDROID: return 1;
                case EGL14.EGL_LEVEL: case EGL14.EGL_LUMINANCE_SIZE: case EGL14.EGL_ALPHA_MASK_SIZE: case EGL14.EGL_NATIVE_VISUAL_ID: case EGL14.EGL_NATIVE_VISUAL_TYPE:
                case EGL14.EGL_BIND_TO_TEXTURE_RGB: case EGL14.EGL_BIND_TO_TEXTURE_RGBA:
                case EGL14.EGL_TRANSPARENT_RED_VALUE: case EGL14.EGL_TRANSPARENT_GREEN_VALUE: case EGL14.EGL_TRANSPARENT_BLUE_VALUE: return 0;
                default: return Integer.MIN_VALUE;
            }
        }
        @Override public String toString() { return "EGLConfig" + id + "[" + r + g + b + a + " d" + depth + " s" + stencil + " x" + samples + "]"; }
    }
    public static final class Ctx { public final int version; final Object platform; final Config config; boolean destroyed; Ctx(int v, Object p, Config c) { version = v; platform = p; config = c; } }
    public static final class Surf {
        public final Config config; final GlPlatform.GlSurface s; final boolean window; final int pw, ph; boolean destroyed;
        Surf(Config c, GlPlatform.GlSurface s, boolean window, int w, int h) { config = c; this.s = s; this.window = window; pw = w; ph = h; }
        public int width() { return s != null ? s.width() : pw; }
        public int height() { return s != null ? s.height() : ph; }
    }

    static final int ES_BITS = EGL14.EGL_OPENGL_ES_BIT | EGL14.EGL_OPENGL_ES2_BIT | 0x40 /* EGL_OPENGL_ES3_BIT_KHR */;
    static final int RECORDABLE_ANDROID = 0x3142;
    public static final List<Config> CONFIGS = new ArrayList<Config>();
    static {
        int id = 1;
        int[][] colours = { {8, 8, 8, 8}, {8, 8, 8, 0}, {5, 6, 5, 0} };
        for (int[] c : colours) for (int d : new int[] {0, 16, 24}) for (int s : new int[] {0, 8}) for (int m : new int[] {0, 4})
            CONFIGS.add(new Config(id++, c[0], c[1], c[2], c[3], d, s, m));
    }

    private static final ThreadLocal<Integer> ERROR = new ThreadLocal<Integer>();
    private static final ThreadLocal<Object[]> CURRENT = new ThreadLocal<Object[]>();
    static boolean fail(int code) { ERROR.set(code); return false; }
    static boolean ok() { ERROR.set(EGL14.EGL_SUCCESS); return true; }
    public static int error() { Integer e = ERROR.get(); ERROR.set(EGL14.EGL_SUCCESS); return e == null ? EGL14.EGL_SUCCESS : e; }
    static GlPlatform ex() { return GlPlatform.Holder.platform; }

    public static String queryString(int name) {
        ok();
        switch (name) {
            case EGL14.EGL_VENDOR: return "Android-lite";
            case EGL14.EGL_VERSION: return "1.4 Android-lite";
            case EGL14.EGL_EXTENSIONS: return "EGL_KHR_create_context EGL_ANDROID_recordable EGL_ANDROID_presentation_time";
            case EGL14.EGL_CLIENT_APIS: return "OpenGL_ES";
            default: fail(EGL14.EGL_BAD_PARAMETER); return null;
        }
    }

    /** eglChooseConfig: attribs is a key/value list ending with EGL_NONE */
    public static List<Config> choose(int[] attribs, int off) {
        final Map<Integer, Integer> want = new HashMap<Integer, Integer>();
        if (attribs != null) for (int i = off; i + 1 < attribs.length && attribs[i] != EGL14.EGL_NONE; i += 2) want.put(attribs[i], attribs[i + 1]);
        List<Config> out = new ArrayList<Config>();
        for (Config c : CONFIGS) {
            boolean match = true;
            for (Map.Entry<Integer, Integer> e : want.entrySet()) {
                int k = e.getKey(), v = e.getValue();
                if (v == -1 /* EGL_DONT_CARE */) continue;
                switch (k) {
                    case EGL14.EGL_RED_SIZE: case EGL14.EGL_GREEN_SIZE: case EGL14.EGL_BLUE_SIZE: case EGL14.EGL_ALPHA_SIZE: case EGL14.EGL_BUFFER_SIZE:
                    case EGL14.EGL_DEPTH_SIZE: case EGL14.EGL_STENCIL_SIZE: case EGL14.EGL_SAMPLES: case EGL14.EGL_SAMPLE_BUFFERS:
                        if (c.get(k) < v) match = false; break;
                    case EGL14.EGL_RENDERABLE_TYPE: case EGL14.EGL_SURFACE_TYPE: case EGL14.EGL_CONFORMANT:
                        if ((c.get(k) & v) != v) match = false; break;
                    case EGL14.EGL_CONFIG_ID: if (c.id != v) match = false; break;
                    case EGL14.EGL_CONFIG_CAVEAT: if (v != EGL14.EGL_NONE) match = false; break;
                    case EGL14.EGL_COLOR_BUFFER_TYPE: if (v != EGL14.EGL_RGB_BUFFER) match = false; break;
                    default: break;   // levels, native renderable, recordable, transparent: every config is fine
                }
                if (!match) break;
            }
            if (match) out.add(c);
        }
        // EGL's sort: more of the asked-for colour first, then smaller buffers, fewer samples, less depth and stencil
        final boolean askA = want.containsKey(EGL14.EGL_ALPHA_SIZE) && want.get(EGL14.EGL_ALPHA_SIZE) > 0;
        final boolean askRgb = want.containsKey(EGL14.EGL_RED_SIZE) || want.containsKey(EGL14.EGL_GREEN_SIZE) || want.containsKey(EGL14.EGL_BLUE_SIZE);
        Collections.sort(out, new Comparator<Config>() {
            int colour(Config c) { return (askRgb ? c.r + c.g + c.b : 0) + (askA ? c.a : 0); }
            public int compare(Config x, Config y) {
                if (colour(x) != colour(y)) return colour(y) - colour(x);
                if (x.get(EGL14.EGL_BUFFER_SIZE) != y.get(EGL14.EGL_BUFFER_SIZE)) return x.get(EGL14.EGL_BUFFER_SIZE) - y.get(EGL14.EGL_BUFFER_SIZE);
                if (x.samples != y.samples) return x.samples - y.samples;
                if (x.depth != y.depth) return x.depth - y.depth;
                if (x.stencil != y.stencil) return x.stencil - y.stencil;
                return x.id - y.id;
            }
        });
        ok();
        return out;
    }

    private static int attr(int[] attribs, int off, int key, int dflt) {
        if (attribs != null) for (int i = off; i + 1 < attribs.length && attribs[i] != EGL14.EGL_NONE; i += 2) if (attribs[i] == key) return attribs[i + 1];
        return dflt;
    }
    public static Ctx createContext(Config c, Ctx share, int[] attribs, int off) {
        int version = attr(attribs, off, EGL14.EGL_CONTEXT_CLIENT_VERSION, 1);
        if (version < 1 || version > 3) { fail(EGL14.EGL_BAD_ATTRIBUTE); return null; }
        GlPlatform e = ex();
        Object p = e == null ? new Object() : e.glContext(version, share == null ? null : share.platform);
        if (p == null && version == 3) p = e.glContext(2, share == null ? null : share.platform);   // older GPUs: ES 2 is all there is
        if (p == null) { fail(EGL14.EGL_BAD_MATCH); return null; }
        ok();
        return new Ctx(version, p, c);
    }
    public static boolean destroyContext(Ctx c) {
        if (c == null || c.destroyed) return fail(EGL14.EGL_BAD_CONTEXT);
        c.destroyed = true;
        Object[] cur = CURRENT.get();
        if (cur == null || cur[0] != c) { GlPlatform e = ex(); if (e != null) e.glDestroyContext(c.platform); }
        return ok();
    }

    /** the view behind a native window: SurfaceView, its SurfaceHolder or Surface, or a TextureView */
    public static View viewOf(Object w) {
        if (w instanceof View) return (View) w;
        if (w instanceof android.view.SurfaceHolder) w = ((android.view.SurfaceHolder) w).getSurface();
        if (w instanceof android.view.Surface) return ((android.view.Surface) w).lab$view;
        return null;
    }
    public static Surf createWindow(final Config c, Object nativeWindow) {
        final View v = viewOf(nativeWindow);
        if (v == null) { Droid.missing("EGL window surface on " + (nativeWindow == null ? "null" : nativeWindow.getClass().getName())); fail(EGL14.EGL_BAD_NATIVE_WINDOW); return null; }
        final GlPlatform e = ex();
        if (e == null) { ok(); return new Surf(c, null, true, v.getWidth(), v.getHeight()); }
        final GlPlatform.GlSurface[] s = new GlPlatform.GlSurface[1];
        onMain(new Runnable() { public void run() { s[0] = e.glWindow(v, c.depth, c.stencil, c.samples); } });
        if (s[0] == null) { fail(EGL14.EGL_BAD_ALLOC); return null; }
        ok();
        return new Surf(c, s[0], true, 0, 0);
    }
    public static Surf createPbuffer(Config c, int[] attribs, int off) {
        int w = Math.max(1, attr(attribs, off, EGL14.EGL_WIDTH, 1)), h = Math.max(1, attr(attribs, off, EGL14.EGL_HEIGHT, 1));
        GlPlatform e = ex();
        GlPlatform.GlSurface s = e == null ? null : e.glOffscreen(w, h, c.depth, c.stencil);
        if (e != null && s == null) { fail(EGL14.EGL_BAD_ALLOC); return null; }
        ok();
        return new Surf(c, s, false, w, h);
    }
    public static boolean destroySurface(final Surf s) {
        if (s == null || s.destroyed) return fail(EGL14.EGL_BAD_SURFACE);
        s.destroyed = true;
        if (s.s != null) s.s.release();
        return ok();
    }
    public static boolean makeCurrent(Surf draw, Surf read, Ctx ctx) {
        if (ctx == null) {   // release
            CURRENT.remove();
            GlPlatform e = ex(); if (e != null) e.glMakeCurrent(null, null);
            return ok();
        }
        if (ctx.destroyed) return fail(EGL14.EGL_BAD_CONTEXT);
        if (draw != null && draw.destroyed) return fail(EGL14.EGL_BAD_SURFACE);
        GlPlatform e = ex();
        if (e != null && !e.glMakeCurrent(ctx.platform, draw == null ? null : draw.s)) return fail(EGL14.EGL_BAD_ALLOC);
        CURRENT.set(new Object[] { ctx, draw, read == null ? draw : read });
        return ok();
    }
    public static Ctx currentContext() { Object[] c = CURRENT.get(); return c == null ? null : (Ctx) c[0]; }
    public static Surf currentSurface(boolean draw) { Object[] c = CURRENT.get(); return c == null ? null : (Surf) c[draw ? 1 : 2]; }
    public static boolean swap(Surf s) {
        if (s == null || s.destroyed) return fail(EGL14.EGL_BAD_SURFACE);
        if (s.s != null) s.s.swap();
        return ok();
    }
    public static boolean querySurface(Surf s, int attr, int[] out, int off) {
        if (s == null) return fail(EGL14.EGL_BAD_SURFACE);
        switch (attr) {
            case EGL14.EGL_WIDTH: out[off] = s.width(); break;
            case EGL14.EGL_HEIGHT: out[off] = s.height(); break;
            case EGL14.EGL_CONFIG_ID: out[off] = s.config.id; break;
            case EGL14.EGL_RENDER_BUFFER: out[off] = s.window ? EGL14.EGL_BACK_BUFFER : EGL14.EGL_SINGLE_BUFFER; break;
            case EGL14.EGL_SWAP_BEHAVIOR: out[off] = EGL14.EGL_BUFFER_DESTROYED; break;
            case EGL14.EGL_HORIZONTAL_RESOLUTION: case EGL14.EGL_VERTICAL_RESOLUTION: case EGL14.EGL_PIXEL_ASPECT_RATIO: out[off] = -1 /* EGL_UNKNOWN */; break;
            default: out[off] = 0;
        }
        return ok();
    }
    public static boolean queryContext(Ctx c, int attr, int[] out, int off) {
        if (c == null) return fail(EGL14.EGL_BAD_CONTEXT);
        switch (attr) {
            case EGL14.EGL_CONTEXT_CLIENT_VERSION: out[off] = c.version; break;
            case EGL14.EGL_CONFIG_ID: out[off] = c.config == null ? 0 : c.config.id; break;
            case EGL14.EGL_CONTEXT_CLIENT_TYPE: out[off] = EGL14.EGL_OPENGL_ES_API; break;
            case EGL14.EGL_RENDER_BUFFER: Surf s = currentSurface(true); out[off] = s != null && s.window ? EGL14.EGL_BACK_BUFFER : EGL14.EGL_NONE; break;
            default: return fail(EGL14.EGL_BAD_ATTRIBUTE);
        }
        return ok();
    }

    /** run on the main thread and wait (UIKit views are made there); straight away if this is the main thread */
    static void onMain(final Runnable r) {
        if (Droid.be == null || Droid.be.isMainThread()) { r.run(); return; }
        final CountDownLatch done = new CountDownLatch(1);
        Droid.be.post(new Runnable() { public void run() { try { r.run(); } finally { done.countDown(); } } }, 0);
        try { if (!done.await(5, TimeUnit.SECONDS)) Droid.log("droid-gl: main thread busy, window surface late"); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
