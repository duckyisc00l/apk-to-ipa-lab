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
import org.robovm.apple.authservices.*;
import org.robovm.apple.storekit.*;
import org.robovm.apple.usernotifications.*;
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
        if (Ext.inExtension()) { Droid.missing("opening a link from a keyboard or share sheet (iPhone extensions can't open other apps): " + url); if (done != null) done.done(false); return; }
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
        if (!be.isMainThread()) { be.post(new Runnable() { public void run() { requestLocationPermission(done); } }, 0); return; }   // its answer comes on the maker's run loop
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
    /**
     * Core Location answers a manager's delegate on the run loop of the thread that made it, and only the main thread
     * has one here (Play services calls arrive on the app's worker threads): so every manager is made, started and
     * stopped on the main thread, or it would sit silent.
     */
    public Object startLocation(final LocationSink sink, final int accuracyMeters, final long intervalMs) {
        final Object[] handle = new Object[3];   // manager, delegate, stopped
        keep.add(handle);
        Runnable go = new Runnable() { public void run() {
            synchronized (handle) { if (handle[2] != null) return; }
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
            synchronized (handle) { handle[0] = m; handle[1] = d; }
            if (locationPermission() == 0) m.requestWhenInUseAuthorization(); else m.startUpdatingLocation();
        }};
        if (be.isMainThread()) go.run(); else be.post(go, 0);
        return handle;
    }
    public void stopLocation(Object handle) {
        if (!(handle instanceof Object[])) return;
        final Object[] h = (Object[]) handle;
        Runnable stop = new Runnable() { public void run() {
            CLLocationManager m;
            synchronized (h) { h[2] = Boolean.TRUE; m = (CLLocationManager) h[0]; }
            if (m != null) { m.stopUpdatingLocation(); m.setDelegate(null); }
            keep.remove(h);
        }};
        if (be.isMainThread()) stop.run(); else be.post(stop, 0);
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

    // ---- push notifications (APNs, in place of Firebase Cloud Messaging) ----
    private static volatile PushSink sPush; private static String sToken, sTokenError;
    private static final List<Object[]> sPending = new ArrayList<Object[]>();
    public void pushRegister(final PushSink sink) {
        sPush = sink;
        synchronized (sPending) {   // pushes that came before the app asked (a tap that launched it)
            for (final Object[] m : sPending) be.post(new Runnable() { @SuppressWarnings("unchecked") public void run() { sink.message((Map<String, String>) m[0], (String) m[1], (String) m[2]); } }, 0);
            sPending.clear();
        }
        if (sToken != null || sTokenError != null) { final String t = sToken, e = sTokenError; be.post(new Runnable() { public void run() { sink.token(t, e); } }, 0); return; }
        be.post(new Runnable() { public void run() {
            try {
                UNUserNotificationCenter.currentNotificationCenter().requestAuthorization(UNAuthorizationOptions.with(UNAuthorizationOptions.Alert, UNAuthorizationOptions.Sound, UNAuthorizationOptions.Badge),
                    new VoidBlock2<Boolean, NSError>() { public void invoke(Boolean ok, NSError e) { Droid.log("droid-extras: notifications " + (ok ? "allowed" : "not allowed")); } });
            } catch (Throwable t) { Droid.log("droid-extras: notification permission " + t); }
            // a token comes even if alerts are refused (silent data pushes still arrive)
            if (!Ext.inExtension()) UIApplication.getSharedApplication().registerForRemoteNotifications();   // the app registers; its extensions can't
        }}, 0);
    }
    /** from Main: APNs gave a token (or failed) */
    static void pushRegistered(byte[] token, final String error) {
        if (token != null) { StringBuilder b = new StringBuilder(); for (byte x : token) b.append(String.format("%02x", x & 255)); sToken = b.toString(); sTokenError = null; }
        else { sTokenError = error == null ? "push registration failed" : error; }
        Droid.log("droid-extras: push token " + (sToken != null ? "received" : "failed: " + sTokenError));
        final PushSink p = sPush; final String t = sToken, e = sTokenError;
        if (p != null && Droid.be != null) Droid.be.post(new Runnable() { public void run() { p.token(t, e); } }, 0);
    }
    static void pushReceived(UNNotificationContent c) { pushReceived(c.getUserInfo(), c.getTitle(), c.getBody(), false); }
    /** the person tapped a push: on Android that opens the app with the message's data */
    static void pushOpened(UNNotificationContent c) { pushReceived(c.getUserInfo(), c.getTitle(), c.getBody(), true); }
    static void pushReceived(NSDictionary<?, ?> info) { pushReceived(info, null, null, false); }
    static void pushReceived(NSDictionary<?, ?> info, String title, String body, boolean opened) {
        final Map<String, String> data = new LinkedHashMap<String, String>();
        if (info != null) for (Map.Entry<?, ?> e : info.entrySet()) {
            String k = String.valueOf(e.getKey());
            if (k.equals("aps")) {
                Object aps = e.getValue();
                if (aps instanceof NSDictionary && title == null) {
                    Object alert = ((NSDictionary<?, ?>) aps).get("alert");
                    if (alert instanceof NSDictionary) { Object t = ((NSDictionary<?, ?>) alert).get("title"), b = ((NSDictionary<?, ?>) alert).get("body"); title = t == null ? null : t.toString(); body = b == null ? null : b.toString(); }
                    else if (alert != null) body = alert.toString();
                }
                continue;
            }
            data.put(k, String.valueOf(e.getValue()));
        }
        if (opened) data.put("lab.opened", "1");
        final String ft = title == null || title.length() == 0 ? null : title, fb = body == null || body.length() == 0 ? null : body;
        final PushSink p = sPush;
        Droid.log("droid-extras: push " + (opened ? "tapped" : "message") + " with " + data.size() + " data keys");
        if (p != null) Droid.be.post(new Runnable() { public void run() { p.message(data, ft, fb); } }, 0);
        else synchronized (sPending) { sPending.add(new Object[] { data, ft, fb }); }
    }

    // ---- Sign in with Apple (in place of Google Sign-In) ----
    public void appleSignIn(final boolean wantEmail, final boolean wantName, final Done<String[]> done) {
        be.post(new Runnable() { public void run() {
            try {
                ASAuthorizationAppleIDRequest r = new ASAuthorizationAppleIDProvider().createRequest();
                NSMutableArray<NSString> scopes = new NSMutableArray<NSString>();
                if (wantEmail) scopes.add(ASAuthorizationScope.Email.value());
                if (wantName) scopes.add(ASAuthorizationScope.FullName.value());
                r.setRequestedScopes(scopes);
                NSArray<ASAuthorizationRequest> rs = new NSArray<ASAuthorizationRequest>(r);
                final ASAuthorizationController c = new ASAuthorizationController(rs);
                ASAuthorizationControllerDelegateAdapter d = new ASAuthorizationControllerDelegateAdapter() {
                    @Override public void didComplete(ASAuthorizationController cc, ASAuthorization a) {
                        keep.remove(this); keep.remove(cc);
                        if (!(a.getCredential() instanceof ASAuthorizationAppleIDCredential)) { done.done(new String[] { null, null, null, null, null, null, "unexpected credential" }); return; }
                        ASAuthorizationAppleIDCredential k = (ASAuthorizationAppleIDCredential) a.getCredential();
                        NSPersonNameComponents n = k.getFullName();
                        done.done(new String[] { k.getUser(), utf8(k.getIdentityToken()), utf8(k.getAuthorizationCode()), k.getEmail(),
                                n == null ? null : n.getGivenName(), n == null ? null : n.getFamilyName() });
                    }
                    @Override public void didComplete(ASAuthorizationController cc, NSError e) {
                        keep.remove(this); keep.remove(cc);
                        if (e != null && e.getCode() == 1001) { done.done(null); return; }   // ASAuthorizationErrorCanceled
                        done.done(new String[] { null, null, null, null, null, null, e == null ? "failed" : e.getLocalizedDescription() + " (" + e.getCode() + ")" });
                    }
                };
                ASAuthorizationControllerPresentationContextProvidingAdapter anchor = new ASAuthorizationControllerPresentationContextProvidingAdapter() {
                    @Override public UIWindow presentationAnchorForAuthorizationController(ASAuthorizationController cc) { return be.vc.getView().getWindow(); }
                };
                keep.add(d); keep.add(anchor); keep.add(c);
                c.setDelegate(d); c.setPresentationContextProvider(anchor);
                c.performRequests();
            } catch (Throwable t) { Droid.log("droid-extras: Sign in with Apple " + t); done.done(new String[] { null, null, null, null, null, null, String.valueOf(t) }); }
        }}, 0);
    }
    static String utf8(NSData d) { if (d == null) return null; try { return new String(d.getBytes(), "UTF-8"); } catch (Exception e) { return null; } }

    // ---- StoreKit (in place of Google Play Billing) ----
    private SKPaymentTransactionObserverAdapter observer;
    private final Map<String, SKProduct> products = Collections.synchronizedMap(new HashMap<String, SKProduct>());
    private final Map<String, SKPaymentTransaction> open = Collections.synchronizedMap(new HashMap<String, SKPaymentTransaction>());
    private static StoreSink sStoreSink;
    public void storeObserve(final StoreSink sink) {
        sStoreSink = sink;
        be.post(new Runnable() { public void run() {
            if (observer != null) SKPaymentQueue.getDefaultQueue().removeTransactionObserver(observer);
            observer = new SKPaymentTransactionObserverAdapter() {
                @Override public void updatedTransactions(SKPaymentQueue q, NSArray<SKPaymentTransaction> ts) {
                    for (SKPaymentTransaction t : ts) {
                        SKPaymentTransactionState st = t.getTransactionState();
                        int state = st == SKPaymentTransactionState.Purchased ? 1 : st == SKPaymentTransactionState.Failed ? 2 : st == SKPaymentTransactionState.Restored ? 3 : st == SKPaymentTransactionState.Deferred ? 4 : 0;
                        String id = t.getTransactionIdentifier();
                        if (id != null && (state == 1 || state == 3)) open.put(id, t);
                        String err = null;
                        if (state == 2) {
                            NSError e = t.getError();
                            err = e != null && e.getCode() == 2 ? "cancelled" : e == null ? "failed" : e.getLocalizedDescription() + " (" + e.getCode() + ")";   // SKErrorPaymentCancelled
                            q.finishTransaction(t);   // a failed payment is finished at once
                        }
                        SKPaymentTransaction orig = t.getOriginalTransaction();
                        long when = t.getTransactionDate() == null ? System.currentTimeMillis() : (long) (t.getTransactionDate().getTimeIntervalSince1970() * 1000);
                        sink.transaction(t.getPayment().getProductIdentifier(), (int) t.getPayment().getQuantity(), id, orig == null ? id : orig.getTransactionIdentifier(), when, state, err);
                    }
                }
                @Override public void restoreCompletedTransactionsFinished(SKPaymentQueue q) { sink.restoreFinished(null); }
                @Override public void restoreCompletedTransactionsFailed(SKPaymentQueue q, NSError e) { sink.restoreFinished(e == null ? "failed" : e.getLocalizedDescription()); }
            };
            SKPaymentQueue.getDefaultQueue().addTransactionObserver(observer);
        }}, 0);
    }
    public boolean storeCanPay() { return SKPaymentQueue.canMakePayments(); }
    public void storeProducts(final String[] ids, final Done<List<String[]>> done) {
        be.post(new Runnable() { public void run() {
            final SKProductsRequest r = new SKProductsRequest(new HashSet<String>(Arrays.asList(ids)));
            SKProductsRequestDelegateAdapter d = new SKProductsRequestDelegateAdapter() {
                @Override public void didReceiveResponse(SKProductsRequest rr, SKProductsResponse res) {
                    List<String[]> out = new ArrayList<String[]>();
                    for (SKProduct p : res.getProducts()) {
                        products.put(p.getProductIdentifier(), p);
                        NSNumberFormatter f = new NSNumberFormatter(); f.setNumberStyle(NSNumberFormatterStyle.Currency); f.setLocale(p.getPriceLocale());
                        String text = f.format(p.getPrice());
                        long micros = Math.round(p.getPrice().doubleValue() * 1000000.0);
                        SKProductSubscriptionPeriod sp = p.getSubscriptionPeriod();
                        String period = null;
                        if (sp != null && sp.getNumberOfUnits() > 0) {
                            SKProductPeriodUnit u = sp.getUnit();
                            period = "P" + sp.getNumberOfUnits() + (u == SKProductPeriodUnit.Day ? "D" : u == SKProductPeriodUnit.Week ? "W" : u == SKProductPeriodUnit.Month ? "M" : "Y");
                        }
                        out.add(new String[] { p.getProductIdentifier(), p.getLocalizedTitle(), p.getLocalizedDescription(), text, String.valueOf(micros), p.getPriceLocale().getCurrencyCode(), period });
                    }
                    if (res.getInvalidProductIdentifiers() != null && !res.getInvalidProductIdentifiers().isEmpty())
                        Droid.log("droid-extras: not in App Store Connect: " + res.getInvalidProductIdentifiers());
                    keep.remove(this); keep.remove(rr);
                    done.done(out);
                }
                @Override public void didFail(SKRequest rr, NSError e) { keep.remove(this); keep.remove(rr); Droid.log("droid-extras: products " + (e == null ? "" : e.getLocalizedDescription())); done.done(null); }
            };
            keep.add(d); keep.add(r); r.setDelegate(d); r.start();
        }}, 0);
    }
    public void storeBuy(final String productId, final int quantity, final String accountId) {
        if (products.get(productId) == null) {   // a payment needs the SKProduct: load it first
            storeProducts(new String[] { productId }, new Done<List<String[]>>() { public void done(List<String[]> r) {
                if (products.get(productId) != null) storeBuy(productId, quantity, accountId);
                else if (sStoreSink != null) sStoreSink.transaction(productId, quantity, null, null, System.currentTimeMillis(), 2, "This product isn't set up in App Store Connect");
            }});
            return;
        }
        be.post(new Runnable() { public void run() {
            SKProduct p = products.get(productId);
            SKMutablePayment pay = new SKMutablePayment(p);
            pay.setQuantity(Math.max(1, quantity));
            if (accountId != null) pay.setApplicationUsername(accountId);
            SKPaymentQueue.getDefaultQueue().addPayment(pay);
        }}, 0);
    }
    public void storeFinish(final String transactionId) {
        be.post(new Runnable() { public void run() {
            SKPaymentTransaction t = open.remove(transactionId);
            if (t != null) SKPaymentQueue.getDefaultQueue().finishTransaction(t);
            else for (SKPaymentTransaction x : SKPaymentQueue.getDefaultQueue().getTransactions()) if (transactionId.equals(x.getTransactionIdentifier())) SKPaymentQueue.getDefaultQueue().finishTransaction(x);
        }}, 0);
    }
    public void storeRestore() { be.post(new Runnable() { public void run() { SKPaymentQueue.getDefaultQueue().restoreCompletedTransactions(); } }, 0); }
    public void storeReview() {
        UIWindow w = be.vc.getView().getWindow();
        if (w != null && w.getWindowScene() != null) org.robovm.apple.storekit.SKStoreReviewController.requestReviewInScene(w.getWindowScene());
        else org.robovm.apple.storekit.SKStoreReviewController.requestReview();
    }
    public String storeReceipt() {
        try {
            NSURL u = NSBundle.getMainBundle().getAppStoreReceiptURL();
            if (u == null || u.getPath() == null || !new File(u.getPath()).exists()) return null;
            NSData d = NSData.read(new File(u.getPath()));
            return d == null ? null : d.toBase64EncodedString(NSDataBase64EncodingOptions.None);
        } catch (Throwable t) { return null; }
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
    private GlView overlay(View owner) {   // main thread
        INode n = (INode) owner.nv();
        GlView v = new GlView(n.real().getBounds());
        v.setAutoresizingMask(UIViewAutoresizing.with(UIViewAutoresizing.FlexibleWidth, UIViewAutoresizing.FlexibleHeight));
        v.setUserInteractionEnabled(false);   // touches go to the Android view underneath
        v.setContentScaleFactor(be.density);
        CAEAGLLayer layer = (CAEAGLLayer) v.getLayer();
        layer.setOpaque(true);
        layer.setDrawableProperties(new EAGLDrawableProperties().setRetainedBacking(false).setColorFormat(EAGLColorFormat.RGBA8));
        n.real().addSubview(v);
        return v;
    }
    public GlSurface glWindow(View owner, int depth, int stencil, int samples) {
        GlView v = overlay(owner);
        if (samples > 0) Droid.missing("GL multisampling (drawn without it)");
        return new IosGlSurface(this, v, (CAEAGLLayer) v.getLayer(), 0, 0, depth, stencil);
    }
    /** In the Simulator, OpenGL ES is Apple's software renderer on the Mac's processor: Flappy Bird filled 1206x2334
     *  five times a frame and got 3 frames a second (Dec 26). A game's own layer is drawn there at 1x (LabSimGlScale in
     *  Info.plist, or LAB_SIM_GL_SCALE, sets another; 0 keeps the screen's). The window keeps its full size, so touches
     *  line up, as on Android when a game draws into smaller buffers. Real iPhones draw on the GPU and are unchanged. */
    static double simGlScale() {
        if (System.getenv("SIMULATOR_DEVICE_NAME") == null && System.getenv("SIMULATOR_UDID") == null) return 0;
        String v = System.getenv("LAB_SIM_GL_SCALE");
        if (v == null) { try { org.robovm.apple.foundation.NSObject o = org.robovm.apple.foundation.NSBundle.getMainBundle().getInfoDictionary().get(new org.robovm.apple.foundation.NSString("LabSimGlScale")); if (o != null) v = o.toString(); } catch (Throwable t) { } }
        if (v == null) return 1;
        try { return Double.parseDouble(v.trim()); } catch (NumberFormatException e) { return 1; }
    }
    /** one layer per view for translated native code, kept for the view's life (its ANativeWindow holds the layer) */
    private final Map<View, GlView> nativeLayers = Collections.synchronizedMap(new WeakHashMap<View, GlView>());
    public long nativeLayer(final View owner) {
        GlView v = nativeLayers.get(owner);
        if (v == null) {
            final GlView[] made = new GlView[1];
            final CountDownLatch done = new CountDownLatch(1);
            Runnable make = new Runnable() { public void run() {
                try {
                    if (owner.nv() != null) {
                        made[0] = overlay(owner);
                        double d = simGlScale();   // the Simulator only: see simGlScale
                        if (d > 0 && d < be.density) { made[0].setContentScaleFactor(d); Droid.log("droid-gl: Simulator draws this game's picture at " + d + "x, not " + be.density + "x (its OpenGL ES draws on the Mac's processor)"); }
                    }
                } catch (Throwable t) { Droid.log("droid-gl: no layer for native code: " + t); }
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
        lab.natives.Lx.defaultFbo(0);
        if (c == null) { IosGl.ES1.remove(); return true; }
        if (c.getAPI() == EAGLRenderingAPI.OpenGLES1) IosGl.ES1.set(Boolean.TRUE); else IosGl.ES1.remove();
        return surface == null || ((IosGlSurface) surface).bind(c);
    }
    public Gl gl() { return gl; }
    private IosVsync vsync;
    private synchronized IosVsync vsync() { if (vsync == null) vsync = new IosVsync(be); return vsync; }
    public long waitVsync() { return vsync().await(); }
    public MapSurface map(android.view.View owner, MapSink sink) { return new IosMap(be, owner, sink); }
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
