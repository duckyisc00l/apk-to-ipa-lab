package lab.droid.ios;

import android.view.View;
import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import lab.droid.Droid;
import lab.droid.gl.Gl;
import lab.droid.gl.GlHolder;
import lab.droid.gl.GlPlatform;
import org.robovm.apple.coreanimation.CAEAGLLayer;
import org.robovm.apple.coreanimation.CALayer;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.opengles.*;
import org.robovm.apple.uikit.*;
import org.robovm.objc.annotation.Method;

/** {@link GlPlatform} on iPhone: EAGLContext for contexts, a CAEAGLLayer view laid over the Android view for window surfaces */
public final class IosGlPlatform implements GlPlatform {
    /** tried at launch by lab.droid.Extensions */
    public static void install() {
        if (!(Droid.be instanceof IosBackend) || GlPlatform.Holder.platform != null) return;
        IosGlPlatform x = new IosGlPlatform((IosBackend) Droid.be);
        GlPlatform.Holder.platform = x;
        GlHolder.set(x.gl);
    }

    final IosBackend be; final IosGl gl = new IosGl();
    IosGlPlatform(IosBackend be) { this.be = be; }

    public Object glContext(int version, Object share) {
        try {
            EAGLRenderingAPI api = version >= 3 ? EAGLRenderingAPI.OpenGLES3 : version == 2 ? EAGLRenderingAPI.OpenGLES2 : EAGLRenderingAPI.OpenGLES1;
            EAGLContext c = share instanceof EAGLContext ? new EAGLContext(api, ((EAGLContext) share).getSharegroup()) : new EAGLContext(api);
            return c.getHandle() == 0 ? null : c;
        } catch (Throwable t) { return null; }
    }
    public void glDestroyContext(Object context) {
        if (context != null && EAGLContext.getCurrentContext() == context) EAGLContext.setCurrentContext(null);
    }
    /** a view whose backing layer is a CAEAGLLayer, laid over the Android view's own UIView and sized with it */
    static final class GlView extends UIView {
        GlView(CGRect r) { super(r); }
        @Method(selector = "layerClass") public static Class<? extends CALayer> getLayerClass() { return CAEAGLLayer.class; }
    }
    private GlView overlay(View owner) {   // main thread
        INode n = (INode) owner.nv();
        GlView v = new GlView(n.real().getBounds());
        v.setAutoresizingMask(UIViewAutoresizing.with(UIViewAutoresizing.FlexibleWidth, UIViewAutoresizing.FlexibleHeight));
        v.setUserInteractionEnabled(false);   // touches go to the Android view underneath
        v.setContentScaleFactor(be.density);
        CAEAGLLayer layer = (CAEAGLLayer) v.getLayer();
        layer.setOpaque(true);
        layer.setDrawableProperties(new EAGLDrawableProperties().setRetainedBacking(false).setColorFormat(EAGLColorFormat.RGBA8));
        n.view.addSubview(v);
        return v;
    }
    public GlSurface glWindow(View owner, int depth, int stencil, int samples) {
        GlView v = overlay(owner);
        if (samples > 0) Droid.missing("GL multisampling (drawn without it)");
        return new IosGlSurface(this, v, (CAEAGLLayer) v.getLayer(), 0, 0, depth, stencil);
    }
    /** one layer per view for translated native code, kept for the view's life (its ANativeWindow holds the layer) */
    private final Map<View, GlView> nativeLayers = Collections.synchronizedMap(new WeakHashMap<View, GlView>());
    public long nativeLayer(final View owner) {
        GlView v = nativeLayers.get(owner);
        if (v == null) {
            final GlView[] made = new GlView[1];
            final CountDownLatch done = new CountDownLatch(1);
            Runnable make = new Runnable() { public void run() {
                try { if (owner.nv() != null) made[0] = overlay(owner); } catch (Throwable t) { Droid.log("droid-gl: no layer for native code: " + t); }
                finally { done.countDown(); }
            }};
            if (be.isMainThread()) make.run(); else be.post(make, 0);
            try { done.await(3, TimeUnit.SECONDS); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            v = made[0];
            if (v == null) return 0;
            nativeLayers.put(owner, v);
        }
        return v.getLayer().getHandle();
    }
    public GlSurface glOffscreen(int w, int h, int depth, int stencil) { return new IosGlSurface(this, null, null, w, h, depth, stencil); }
    public boolean glMakeCurrent(Object context, GlSurface surface) {
        EAGLContext c = (EAGLContext) context;
        if (!EAGLContext.setCurrentContext(c)) return false;
        IosGl.DEFAULT_FBO.remove();
        if (c == null) { IosGl.ES1.remove(); return true; }
        if (c.getAPI() == EAGLRenderingAPI.OpenGLES1) IosGl.ES1.set(Boolean.TRUE); else IosGl.ES1.remove();
        return surface == null || ((IosGlSurface) surface).bind(c);
    }
    public Gl gl() { return gl; }
    private IosVsync vsync;
    private synchronized IosVsync vsync() { if (vsync == null) vsync = new IosVsync(be); return vsync; }
    public long waitVsync() { return vsync().await(); }
    public int refreshRate() { return vsync().rate(); }
    public int[] pixels(android.graphics.Bitmap b) {
        int w = b.getWidth(), h = b.getHeight();
        if (w <= 0 || h <= 0) return null;
        UIGraphics.beginImageContext(new CGSize(w, h), false, 1);
        UIImage img;
        try {
            CGContext g = UIGraphics.getCurrentContext();
            b.lab$draw(new CgCanvas(g, 1), 0, 0, w, h, 255);
            img = UIGraphics.getImageFromCurrentImageContext();
        } finally { UIGraphics.endImageContext(); }
        if (img == null || img.getCGImage() == null) return null;
        int[] px = new int[w * h];
        CGBitmapContext bc = CGBitmapContext.create(px, w, h, 8, w * 4, CGColorSpace.createDeviceRGB(),
            new CGBitmapInfo(CGImageAlphaInfo.PremultipliedFirst.value() | CGBitmapInfo.ByteOrder32Little.value()));
        bc.drawImage(new CGRect(0, 0, w, h), img.getCGImage());
        for (int i = 0; i < px.length; i++) {   // Core Graphics keeps premultiplied pixels; Android's getPixels doesn't
            int c = px[i], a = c >>> 24;
            if (a != 0 && a != 255) {
                int r = Math.min(255, ((c >> 16) & 255) * 255 / a), gg = Math.min(255, ((c >> 8) & 255) * 255 / a), bb = Math.min(255, (c & 255) * 255 / a);
                px[i] = (a << 24) | (r << 16) | (gg << 8) | bb;
            }
        }
        return px;
    }
}
