package lab.droid.ios;

import android.view.View;
import java.io.*;
import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import lab.droid.Droid;
import lab.droid.Extras;
import lab.droid.gl.Gl;
import lab.droid.gl.GlHolder;
import org.robovm.apple.coreanimation.CAEAGLLayer;
import org.robovm.apple.coreanimation.CALayer;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.corelocation.*;
import org.robovm.apple.foundation.*;
import org.robovm.apple.opengles.*;
import org.robovm.apple.photosui.*;
import org.robovm.apple.safariservices.SFSafariViewController;
import org.robovm.apple.uikit.*;
import org.robovm.objc.annotation.Method;
import org.robovm.objc.block.VoidBlock2;
import org.robovm.objc.block.VoidBooleanBlock;

/** {@link Extras} with UIKit, Photos, Core Location and OpenGL ES: what the optional runtime parts reach on iPhone */
public final class IosExtras implements Extras {
    /** tried at launch by lab.droid.Extensions */
    public static void install() {
        if (!(Droid.be instanceof IosBackend) || Extras.Holder.extras != null) return;
        IosExtras x = new IosExtras((IosBackend) Droid.be);
        Extras.Holder.extras = x;
        GlHolder.set(x.gl);
    }

    final IosBackend be; final IosGl gl = new IosGl();
    /** UIKit only holds delegates weakly: keep them while their screen is up */
    private final Set<Object> keep = Collections.synchronizedSet(new HashSet<Object>());
    IosExtras(IosBackend be) { this.be = be; }

    private UIViewController top() {
        UIViewController c = be.vc;
        while (c.getPresentedViewController() != null && !c.getPresentedViewController().isBeingDismissed()) c = c.getPresentedViewController();
        return c;
    }
    private void present(UIViewController c) {
        UIViewController t = top();
        if (c.getPopoverPresentationController() != null) {   // iPad: anchor popovers in the middle
            c.getPopoverPresentationController().setSourceView(t.getView());
            CGRect b = t.getView().getBounds();
            c.getPopoverPresentationController().setSourceRect(new CGRect(b.getWidth() / 2, b.getHeight() / 2, 1, 1));
        }
        t.presentViewController(c, true, null);
    }
    private File cache(String sub) { File d = new File(new File(be.dataDir(), "cache"), sub); d.mkdirs(); return d; }
    private static void copy(File from, File to) throws IOException {
        InputStream in = new FileInputStream(from); OutputStream out = new FileOutputStream(to);
        try { byte[] b = new byte[65536]; int n; while ((n = in.read(b)) > 0) out.write(b, 0, n); } finally { in.close(); out.close(); }
    }
    private File keepCopy(NSURL url, String sub) {
        if (url == null || url.getPath() == null) return null;
        boolean scoped = url.startAccessingSecurityScopedResource();
        try {
            File src = new File(url.getPath());
            File dst = new File(cache(sub), System.nanoTime() + "-" + src.getName());
            copy(src, dst); return dst;
        } catch (IOException e) { Droid.log("droid-extras: copy failed " + e); return null; }
        finally { if (scoped) url.stopAccessingSecurityScopedResource(); }
    }
    private <T> void main(final Done<T> d, final T v) { be.post(new Runnable() { public void run() { d.done(v); } }, 0); }

    // ---- other apps ----
    public void share(String text, String subject, List<File> files) {
        NSArray<NSObject> items = new NSMutableArray<NSObject>();
        if (text != null && text.length() > 0) ((NSMutableArray<NSObject>) items).add(new NSString(text));
        if (files != null) for (File f : files) ((NSMutableArray<NSObject>) items).add(new NSURL(f));
        if (items.isEmpty()) return;
        present(new UIActivityViewController(items, null));
    }
    static String uti(String mime) {
        if (mime == null || mime.equals("*/*") || mime.equals("*")) return "public.item";
        String m = mime.toLowerCase(Locale.ROOT);
        if (m.equals("image/*")) return "public.image"; if (m.equals("video/*")) return "public.movie"; if (m.equals("audio/*")) return "public.audio";
        if (m.equals("text/*")) return "public.text";
        if (m.equals("application/pdf")) return "com.adobe.pdf"; if (m.equals("text/plain")) return "public.plain-text";
        if (m.equals("text/csv") || m.equals("text/comma-separated-values")) return "public.comma-separated-values-text";
        if (m.equals("application/json")) return "public.json"; if (m.equals("application/zip")) return "public.zip-archive";
        if (m.equals("text/html")) return "public.html"; if (m.equals("application/xml") || m.equals("text/xml")) return "public.xml";
        if (m.equals("image/jpeg")) return "public.jpeg"; if (m.equals("image/png")) return "public.png"; if (m.equals("image/gif")) return "com.compuserve.gif";
        if (m.equals("audio/mpeg")) return "public.mp3"; if (m.equals("video/mp4")) return "public.mpeg-4";
        if (m.startsWith("image/")) return "public.image"; if (m.startsWith("video/")) return "public.movie"; if (m.startsWith("audio/")) return "public.audio";
        if (m.startsWith("text/")) return "public.text";
        return "public.data";
    }
    public void pickFiles(String[] mimes, boolean multiple, final Done<List<File>> done) {
        List<String> types = new ArrayList<String>();
        if (mimes == null || mimes.length == 0) types.add("public.item"); else for (String m : mimes) { String u = uti(m); if (!types.contains(u)) types.add(u); }
        final UIDocumentPickerViewController p = new UIDocumentPickerViewController(types, UIDocumentPickerMode.Import);
        p.setAllowsMultipleSelection(multiple);
        UIDocumentPickerDelegateAdapter d = new UIDocumentPickerDelegateAdapter() {
            @Override public void didPickDocuments(UIDocumentPickerViewController c, NSArray<NSURL> urls) {
                keep.remove(this);
                List<File> out = new ArrayList<File>();
                for (NSURL u : urls) { File f = keepCopy(u, "picked"); if (f != null) out.add(f); }
                done.done(out.isEmpty() ? null : out);
            }
            @Override public void wasCancelled(UIDocumentPickerViewController c) { keep.remove(this); done.done(null); }
        };
        keep.add(d); p.setDelegate(d);
        present(p);
    }
    public void pickMedia(boolean images, boolean videos, boolean multiple, final Done<List<File>> done) {
        PHPickerConfiguration conf = new PHPickerConfiguration();
        conf.setSelectionLimit(multiple ? 0 : 1);
        if (images && !videos) conf.setFilter(PHPickerFilter.getImagesFilter());
        else if (videos && !images) conf.setFilter(PHPickerFilter.getVideosFilter());
        PHPickerViewController p = new PHPickerViewController(conf);
        PHPickerViewControllerDelegateAdapter d = new PHPickerViewControllerDelegateAdapter() {
            @Override public void didFinishPicking(PHPickerViewController c, NSArray<PHPickerResult> results) {
                keep.remove(this);
                c.dismissViewController(true, null);
                if (results == null || results.isEmpty()) { done.done(null); return; }
                final List<File> out = Collections.synchronizedList(new ArrayList<File>());
                final int[] left = { results.size() };
                for (PHPickerResult r : results) {
                    NSItemProvider ip = r.getItemProvider();
                    String type = ip.hasItemConformingToTypeIdentifier("public.movie") ? "public.movie" : "public.image";
                    ip.loadFileRepresentationForTypeIdentifier(type, new VoidBlock2<NSURL, NSError>() {
                        public void invoke(NSURL url, NSError err) {
                            File f = keepCopy(url, "picked");   // the file is gone once this block returns
                            if (f != null) out.add(f);
                            synchronized (left) { if (--left[0] == 0) main(done, out.isEmpty() ? null : new ArrayList<File>(out)); }
                        }
                    });
                }
            }
        };
        keep.add(d); p.setDelegate(d);
        present(p);
    }
    public void capture(final boolean video, final File out, final Done<Boolean> done) {
        if (!UIImagePickerController.isSourceTypeAvailable(UIImagePickerControllerSourceType.Camera)) {
            Droid.log("droid-extras: no camera here (Simulator?)"); done.done(false); return;
        }
        UIImagePickerController p = new UIImagePickerController();
        p.setSourceType(UIImagePickerControllerSourceType.Camera);
        p.setMediaTypes(Arrays.asList(video ? "public.movie" : "public.image"));
        UIImagePickerControllerDelegateAdapter d = new UIImagePickerControllerDelegateAdapter() {
            @Override public void didFinishPickingMedia(UIImagePickerController c, UIImagePickerControllerEditingInfo info) {
                keep.remove(this); c.dismissViewController(true, null);
                boolean ok = false;
                try {
                    out.getParentFile().mkdirs();
                    if (video) { File f = keepCopy(info.getMediaURL(), "camera"); if (f != null) { IosExtras.copy(f, out); f.delete(); ok = true; } }
                    else { UIImage img = info.getOriginalImage(); if (img != null) { NSData data = img.toJPEGData(0.9); FileOutputStream o = new FileOutputStream(out); o.write(data.getBytes()); o.close(); ok = true; } }
                } catch (IOException e) { Droid.log("droid-extras: camera save failed " + e); }
                done.done(ok);
            }
            @Override public void didCancel(UIImagePickerController c) { keep.remove(this); c.dismissViewController(true, null); done.done(false); }
        };
        keep.add(d); p.setDelegate(d);
        present(p);
    }
    public void exportFile(File f, final Done<Boolean> done) {
        UIDocumentPickerViewController p = new UIDocumentPickerViewController(new NSURL(f), UIDocumentPickerMode.ExportToService);
        UIDocumentPickerDelegateAdapter d = new UIDocumentPickerDelegateAdapter() {
            @Override public void didPickDocuments(UIDocumentPickerViewController c, NSArray<NSURL> urls) { keep.remove(this); if (done != null) done.done(true); }
            @Override public void wasCancelled(UIDocumentPickerViewController c) { keep.remove(this); if (done != null) done.done(false); }
        };
        keep.add(d); p.setDelegate(d);
        present(p);
    }
    public void openSettings() { open(UIApplication.getOpenSettingsURLString(), null); }
    public void open(String url, final Done<Boolean> done) {
        NSURL u; try { u = new NSURL(url); } catch (Throwable t) { if (done != null) done.done(false); return; }
        UIApplication.getSharedApplication().openURL(u, new UIApplicationOpenURLOptions(), new VoidBooleanBlock() {
            public void invoke(boolean ok) { if (done != null) done.done(ok); }
        });
    }
    public void browse(String url) {
        try { present(new SFSafariViewController(new NSURL(url))); }
        catch (Throwable t) { open(url, null); }
    }

    // ---- location ----
    public int locationPermission() {
        CLAuthorizationStatus s = CLLocationManager.getAuthorizationStatus();
        if (s == CLAuthorizationStatus.NotDetermined) return 0;
        return s == CLAuthorizationStatus.AuthorizedWhenInUse || s == CLAuthorizationStatus.AuthorizedAlways ? 1 : -1;
    }
    public void requestLocationPermission(final Done<Boolean> done) {
        if (locationPermission() != 0) { if (done != null) done.done(locationPermission() == 1); return; }
        final CLLocationManager m = new CLLocationManager();
        CLLocationManagerDelegateAdapter d = new CLLocationManagerDelegateAdapter() {
            @Override public void didChangeAuthorizationStatus(CLLocationManager mm, CLAuthorizationStatus s) {
                if (s == CLAuthorizationStatus.NotDetermined) return;
                keep.remove(this); keep.remove(m);
                if (done != null) done.done(s == CLAuthorizationStatus.AuthorizedWhenInUse || s == CLAuthorizationStatus.AuthorizedAlways);
            }
        };
        keep.add(d); keep.add(m); m.setDelegate(d);
        m.requestWhenInUseAuthorization();
    }
    static double[] values(CLLocation l) {
        CLLocationCoordinate2D c = l.getCoordinate();
        return new double[] { c.getLatitude(), c.getLongitude(), l.getAltitude(), l.getHorizontalAccuracy(), l.getSpeed(), l.getCourse(), l.getVerticalAccuracy() };
    }
    static long time(CLLocation l) { return l.getTimestamp() == null ? System.currentTimeMillis() : (long) (l.getTimestamp().getTimeIntervalSince1970() * 1000); }
    public Object startLocation(final LocationSink sink, final int accuracyMeters, final long intervalMs) {
        final CLLocationManager m = new CLLocationManager();
        m.setDesiredAccuracy(accuracyMeters <= 10 ? -1 /* best */ : accuracyMeters <= 100 ? 10 : accuracyMeters <= 1000 ? 100 : 1000);
        final long[] last = { 0 };
        CLLocationManagerDelegateAdapter d = new CLLocationManagerDelegateAdapter() {
            @Override public void didUpdateLocations(CLLocationManager mm, NSArray<CLLocation> locs) {
                if (locs == null || locs.isEmpty()) return;
                CLLocation l = locs.get(locs.size() - 1);
                long t = time(l);
                if (intervalMs > 0 && t - last[0] < intervalMs / 2) return;   // Android's interval, roughly
                last[0] = t;
                sink.location(values(l), t);
            }
            @Override public void didFail(CLLocationManager mm, NSError e) { sink.error(e == null ? "location failed" : e.getLocalizedDescription()); }
            @Override public void didChangeAuthorizationStatus(CLLocationManager mm, CLAuthorizationStatus s) {
                if (s == CLAuthorizationStatus.AuthorizedWhenInUse || s == CLAuthorizationStatus.AuthorizedAlways) mm.startUpdatingLocation();
                else if (s != CLAuthorizationStatus.NotDetermined) sink.error("location permission refused");
            }
        };
        m.setDelegate(d);
        Object[] handle = { m, d };
        keep.add(handle);
        if (locationPermission() == 0) m.requestWhenInUseAuthorization(); else m.startUpdatingLocation();
        return handle;
    }
    public void stopLocation(Object handle) {
        if (!(handle instanceof Object[])) return;
        CLLocationManager m = (CLLocationManager) ((Object[]) handle)[0];
        m.stopUpdatingLocation(); m.setDelegate(null);
        keep.remove(handle);
    }
    public double[] lastLocation() {
        CLLocation l = new CLLocationManager().getLocation();
        if (l == null) return null;
        double[] v = values(l), r = Arrays.copyOf(v, 8); r[7] = time(l); return r;
    }
    public List<String[]> geocode(String query, double lat, double lon, final int max) {
        final List<String[]> out = new ArrayList<String[]>();
        if (be.isMainThread()) { Droid.log("droid-extras: geocoding on the main thread would freeze the app; Android apps do it in the background"); return out; }
        final CountDownLatch done = new CountDownLatch(1);
        final VoidBlock2<NSArray<CLPlacemark>, NSError> block = new VoidBlock2<NSArray<CLPlacemark>, NSError>() {
            public void invoke(NSArray<CLPlacemark> marks, NSError err) {
                if (marks != null) for (CLPlacemark p : marks) {
                    if (out.size() >= max) break;
                    CLLocation l = p.getLocation(); CLLocationCoordinate2D c = l == null ? null : l.getCoordinate();
                    String street = p.getThoroughfare() == null ? null : (p.getSubThoroughfare() == null ? "" : p.getSubThoroughfare() + " ") + p.getThoroughfare();
                    String line = join(street, p.getLocality(), p.getAdministrativeArea(), p.getPostalCode(), p.getCountry());
                    out.add(new String[] { c == null ? "" : String.valueOf(c.getLatitude()), c == null ? "" : String.valueOf(c.getLongitude()), line,
                        p.getLocality(), p.getAdministrativeArea(), p.getISOcountryCode(), p.getCountry(), p.getPostalCode(), p.getThoroughfare(), p.getName() });
                }
                done.countDown();
            }
        };
        final CLGeocoder g = new CLGeocoder();
        final String q = query; final double la = lat, lo = lon;
        be.post(new Runnable() { public void run() { if (q != null) g.geocodeAddress(q, block); else g.reverseGeocodeLocation(new CLLocation(la, lo), block); } }, 0);
        try { done.await(15, TimeUnit.SECONDS); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        return out;
    }
    private static String join(String... parts) {
        StringBuilder b = new StringBuilder();
        for (String p : parts) if (p != null && p.length() > 0) { if (b.length() > 0) b.append(", "); b.append(p); }
        return b.toString();
    }

    // ---- OpenGL ES ----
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
    public GlSurface glWindow(View owner, int depth, int stencil, int samples) {
        INode n = (INode) owner.nv();
        GlView v = new GlView(n.view.getBounds());
        v.setAutoresizingMask(UIViewAutoresizing.with(UIViewAutoresizing.FlexibleWidth, UIViewAutoresizing.FlexibleHeight));
        v.setUserInteractionEnabled(false);   // touches go to the Android view underneath
        v.setContentScaleFactor(be.density);
        CAEAGLLayer layer = (CAEAGLLayer) v.getLayer();
        layer.setOpaque(true);
        layer.setDrawableProperties(new EAGLDrawableProperties().setRetainedBacking(false).setColorFormat(EAGLColorFormat.RGBA8));
        n.view.addSubview(v);
        if (samples > 0) Droid.missing("GL multisampling (drawn without it)");
        return new IosGlSurface(this, v, layer, 0, 0, depth, stencil);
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
