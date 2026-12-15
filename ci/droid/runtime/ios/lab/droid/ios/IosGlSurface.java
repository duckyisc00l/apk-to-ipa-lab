package lab.droid.ios;

import lab.droid.Droid;
import lab.droid.Extras;
import org.robovm.apple.coreanimation.CAEAGLLayer;
import org.robovm.apple.coregraphics.CGRect;
import org.robovm.apple.opengles.EAGLContext;
import org.robovm.apple.opengles.EAGLRenderingAPI;

/**
 * An EGL surface on iPhone: a framebuffer whose colour buffer is a CAEAGLLayer (window) or a plain renderbuffer
 * (pbuffer), with depth and stencil as asked. iOS has no default framebuffer, so this one stands in for framebuffer 0.
 */
final class IosGlSurface implements Extras.GlSurface {
    private static final int FB = 0x8D40, RB = 0x8D41, COLOR0 = 0x8CE0, DEPTH = 0x8D00, STENCIL = 0x8D20;
    private static final int RB_W = 0x8D42, RB_H = 0x8D43, D24S8 = 0x88F0, D16 = 0x81A5, RGBA8 = 0x8058;
    final IosExtras ex; final IosExtras.GlView view; final CAEAGLLayer layer; final int depth, stencil;
    private EAGLContext ctx; private boolean es1;
    private int fbo, color, ds, w, h, layerW, layerH;
    private volatile boolean released;

    IosGlSurface(IosExtras ex, IosExtras.GlView view, CAEAGLLayer layer, int w, int h, int depth, int stencil) {
        this.ex = ex; this.view = view; this.layer = layer; this.w = w; this.h = h; this.depth = depth; this.stencil = stencil;
    }
    public int width() { return w; }
    public int height() { return h; }

    /** attach to the current context c: make (or remake, after a resize) the framebuffer and bind it */
    boolean bind(EAGLContext c) {
        if (released) return false;
        IosGl g = ex.gl;
        if (ctx != c) { ctx = c; es1 = c.getAPI() == EAGLRenderingAPI.OpenGLES1; fbo = 0; }
        if (layer != null) {
            CGRect b = layer.getBounds(); double s = layer.getContentsScale();
            int lw = (int) Math.round(b.getWidth() * s), lh = (int) Math.round(b.getHeight() * s);
            if (fbo != 0 && (lw != layerW || lh != layerH)) storage(c, g);   // the view changed size
            layerW = lw; layerH = lh;
        }
        if (fbo == 0) {
            int[] id = new int[1];
            g.glGenFramebuffers(1, id, 0); fbo = id[0];
            g.glGenRenderbuffers(1, id, 0); color = id[0];
            if (depth > 0 || stencil > 0) { g.glGenRenderbuffers(1, id, 0); ds = id[0]; }
            if (!storage(c, g)) return false;
            g.glViewport(0, 0, w, h);   // EGL sets the viewport to the surface the first time it's made current
        }
        int[] d = IosGl.DEFAULT_FBO.get();   // this thread's default framebuffer (what binding 0 means), reused
        if (d == null) { d = new int[2]; IosGl.DEFAULT_FBO.set(d); }
        d[0] = fbo; d[1] = es1 ? 1 : 0;
        lab.natives.Lx.defaultFbo(fbo);   // the app's translated native code binds 0 for this surface too
        g.glBindFramebuffer(FB, fbo);
        return true;
    }
    private boolean storage(EAGLContext c, IosGl g) {
        g.glBindFramebuffer(FB, fbo); g.glBindRenderbuffer(RB, color);
        int[] v = new int[1];
        if (layer != null) {
            // the GL thread is not the main thread: with layer actions off, UIKit doesn't object to the layer changing here
            org.robovm.apple.coreanimation.CATransaction.begin();
            org.robovm.apple.coreanimation.CATransaction.setDisablesActions(true);
            boolean ok;
            try { ok = c.renderbufferStorage(RB, layer); } finally { org.robovm.apple.coreanimation.CATransaction.commit(); }
            if (!ok) { Droid.log("droid-gl: the GPU layer refused its colour buffer"); return false; }
            g.glGetRenderbufferParameteriv(RB, RB_W, v, 0); w = v[0];
            g.glGetRenderbufferParameteriv(RB, RB_H, v, 0); h = v[0];
        } else g.glRenderbufferStorage(RB, RGBA8, w, h);
        g.glFramebufferRenderbuffer(FB, COLOR0, RB, color);
        if (ds != 0) {
            int fmt = stencil > 0 || depth > 16 ? D24S8 : D16;
            g.glBindRenderbuffer(RB, ds); g.glRenderbufferStorage(RB, fmt, w, h); g.glFramebufferRenderbuffer(FB, DEPTH, RB, ds);
            if (fmt == D24S8) g.glFramebufferRenderbuffer(FB, STENCIL, RB, ds);
        }
        g.glBindRenderbuffer(RB, color);
        int st = g.glCheckFramebufferStatus(FB);
        if (st != 0x8CD5) Droid.log("droid-gl: framebuffer incomplete 0x" + Integer.toHexString(st) + " (" + w + "x" + h + ")");
        return true;
    }
    public void swap() {
        if (released || ctx == null || layer == null) { if (!released) ex.gl.glFlush(); return; }
        ex.gl.glBindRenderbuffer(RB, color);
        ctx.presentRenderbuffer(RB);
        if (Droid.perf) {   // how often the app's own GL drawing reaches the screen (games draw outside the runtime's frame count)
            long now = System.nanoTime(); if (shown++ == 0) firstShown = now;
            if (shown == 1 || shown == 10 || shown == 100 || shown % 1000 == 0)
                Droid.log("perf: GL frames shown " + shown + ", " + (shown > 1 ? String.format("%.1f fps since the first", (shown - 1) * 1e9 / (now - firstShown)) : "first one") + " (" + w + "x" + h + ")");
        }
    }
    private long shown, firstShown;
    public void release() {
        if (released) return;
        released = true;
        if (ctx != null && EAGLContext.getCurrentContext() == ctx && fbo != 0) {
            IosGl g = ex.gl;
            g.glDeleteFramebuffers(1, new int[] { fbo }, 0); g.glDeleteRenderbuffers(ds != 0 ? 2 : 1, new int[] { color, ds }, 0);
        }
        if (view != null) ex.be.post(new Runnable() { public void run() { view.removeFromSuperview(); } }, 0);
    }
}
