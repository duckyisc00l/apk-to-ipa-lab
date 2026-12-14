package lab.droid.headless;

import android.view.View;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import lab.droid.Droid;
import lab.droid.gl.Gl;
import lab.droid.gl.GlHolder;
import lab.droid.gl.GlPlatform;

/** {@link GlPlatform} on the Linux test bench: GL counts calls without drawing, so a converted app's 3D views run their normal path in CI */
public final class HeadlessGlPlatform implements GlPlatform {
    /** tried at launch by lab.droid.Extensions */
    public static void install() {
        if (!(Droid.be instanceof HeadlessBackend) || GlPlatform.Holder.platform != null) return;
        HeadlessGlPlatform x = new HeadlessGlPlatform((HeadlessBackend) Droid.be);
        GlPlatform.Holder.platform = x;
        GlHolder.set(x.gl);
    }
    final HeadlessBackend be; final HeadlessGl gl = new HeadlessGl();
    HeadlessGlPlatform(HeadlessBackend be) { this.be = be; }
    private void note(String s) { synchronized (be.notes) { be.notes.add(s); } be.log("headless: " + s); }

    public Object glContext(int version, Object share) { note("GL context ES " + version); return new Object(); }
    public void glDestroyContext(Object c) {}
    public GlSurface glWindow(final View owner, int depth, int stencil, int samples) {
        note("GL surface in " + owner.getClass().getSimpleName() + " (depth " + depth + ", stencil " + stencil + ")");
        return new GlSurface() {
            int frames;
            public int width() { return Math.max(1, owner.getWidth()); }
            public int height() { return Math.max(1, owner.getHeight()); }
            public void swap() { if (++frames == 1 || frames == 60) be.log("headless: GL frame " + frames + " (" + gl.calls + " GL calls so far)"); }
            public void release() { note("GL surface released after " + frames + " frames"); }
        };
    }
    public GlSurface glOffscreen(final int w, final int h, int depth, int stencil) {
        return new GlSurface() { public int width() { return w; } public int height() { return h; } public void swap() {} public void release() {} };
    }
    public boolean glMakeCurrent(Object context, GlSurface surface) { return true; }
    public Gl gl() { return gl; }
    public long waitVsync() { return -1; }   // the bench has no display: render threads pace themselves
    public int refreshRate() { return 60; }
    public long nativeLayer(View owner) { return 0; }   // no translated native code runs on the bench
    public int[] pixels(android.graphics.Bitmap b) {
        int w = b.getWidth(), h = b.getHeight();
        if (w <= 0 || h <= 0) return null;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        try { b.lab$draw(new AwtCanvas(g, be), 0, 0, w, h, 255); } finally { g.dispose(); }
        return img.getRGB(0, 0, w, h, null, 0, w);
    }
}
