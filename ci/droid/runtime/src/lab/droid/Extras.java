package lab.droid;

import java.io.File;
import java.util.List;

/**
 * Platform features beyond {@link Backend} that the optional parts (links to other apps, GMS-lite, location, OpenGL ES)
 * need. lab.droid.ios.IosExtras does them with UIKit, Core Location and OpenGL ES; lab.droid.headless.HeadlessExtras fakes
 * them for the Linux test bench. Kept apart from Backend so the core runtime and its two backends don't change.
 * Every callback runs on the main thread; a null result means the person cancelled.
 */
public interface Extras {
    interface Done<T> { void done(T result); }

    // ---- other apps ----
    /** the share sheet with text and/or files (AirDrop, Messages, Mail, Save to Files, other apps) */
    void share(String text, String subject, List<File> files);
    /** Files app picker: copies of the picked files (in the app's cache), filtered by MIME types (null = any) */
    void pickFiles(String[] mimeTypes, boolean multiple, Done<List<File>> done);
    /** photo library picker: images and/or videos, copied into the cache */
    void pickMedia(boolean images, boolean videos, boolean multiple, Done<List<File>> done);
    /** the camera: a photo (or video) written to out */
    void capture(boolean video, File out, Done<Boolean> done);
    /** "Save to Files" for a file the app wrote (ACTION_CREATE_DOCUMENT) */
    void exportFile(File f, Done<Boolean> done);
    /** this app's page in the Settings app */
    void openSettings();
    /** open a URL in another app (or Safari); done gets whether something opened it */
    void open(String url, Done<Boolean> done);
    /** an in-app browser sheet (Safari view) for http(s) links that should come back to the app (Custom Tabs) */
    void browse(String url);

    // ---- location ----
    interface LocationSink {
        /** values: latitude, longitude, altitude, horizontal accuracy m, speed m/s (-1 unknown), course degrees (-1 unknown), vertical accuracy (-1) */
        void location(double[] values, long timeMs);
        void error(String why);
    }
    /** 0 = not asked yet, 1 = allowed, -1 = refused or restricted */
    int locationPermission();
    void requestLocationPermission(Done<Boolean> done);
    /** start updates; returns a handle for stopLocation. accuracyMeters: 0 best, 100 block, 3000 city */
    Object startLocation(LocationSink sink, int accuracyMeters, long intervalMs);
    void stopLocation(Object handle);
    /** the last fix iPhone has, {lat, lon, alt, acc, speed, course, vacc, timeMs}, or null */
    double[] lastLocation();
    /** addresses for a place: each {lat, lon, line, locality, adminArea, countryCode, countryName, postalCode, thoroughfare, featureName} (blocking; not on main) */
    List<String[]> geocode(String query, double lat, double lon, int max);

    // ---- OpenGL ES (EGL, GLSurfaceView and android.opengl.* sit on these) ----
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
    lab.droid.gl.Gl gl();
    /** a GPU layer laid over owner for translated native code (ANativeWindow_fromSurface): its handle, or 0 where there is none; any thread */
    long nativeLayer(android.view.View owner);
    /** a bitmap's pixels as ARGB, width x height (for GLUtils.texImage2D), or null */
    int[] pixels(android.graphics.Bitmap bitmap);


    // ---- maps (Google Maps views shown with Apple Maps) ----
    /** what the person does on a map; all on the main thread */
    interface MapSink {
        void tapped(double lat, double lng, boolean longPress);
        void markerTapped(int id);
        /** phase 0 started, 1 moving, 2 ended */
        void markerDragged(int id, int phase, double lat, double lng);
        void infoTapped(int id);
        /** the camera began moving: by the person's fingers, or by the app (camera() calls) */
        void cameraStarted(boolean gesture);
        void cameraMoved();
        void cameraIdle();
        /** the map's tiles finished loading */
        void loaded();
    }
    /** a map shown inside a view (MapKit on iPhone); sizes and points are in pixels, zoom is Google's (256-dp tiles); main thread */
    interface MapSurface {
        /** move the camera so (lat, lng) is in the middle of the view; animateMs 0 jumps */
        void camera(double lat, double lng, double zoom, double tilt, double bearing, int animateMs);
        /** the camera now: {lat, lng, zoom, tilt, bearing} of the view's middle */
        void camera(double[] out);
        /** Google's map types: 0 none, 1 normal, 2 satellite, 3 terrain, 4 hybrid */
        void type(int googleType);
        void gestures(boolean scroll, boolean zoom, boolean rotate, boolean tilt);
        void options(boolean compass, boolean myLocation, boolean traffic, boolean buildings, boolean pointsOfInterest);
        void zoomRange(double min, double max);
        /** add or change a marker; icon is an android.graphics.Bitmap or null for the standard pin in color (ARGB) */
        void marker(int id, double lat, double lng, String title, String snippet, int color, Object icon, float anchorU, float anchorV,
                    float alpha, float rotation, boolean visible, boolean draggable, float z);
        /** add or change a line through {lat0, lng0, lat1, lng1, ...} */
        void line(int id, double[] points, int color, float widthPx, boolean geodesic, boolean visible, float z);
        void polygon(int id, double[] points, double[][] holes, int strokeColor, int fillColor, float widthPx, boolean geodesic, boolean visible, float z);
        void circle(int id, double lat, double lng, double radiusMeters, int strokeColor, int fillColor, float widthPx, boolean visible, float z);
        void remove(int id);
        void info(int id, boolean show);
        /** pixel of a place in the view; false if the map can't say yet */
        boolean toScreen(double lat, double lng, float[] out);
        boolean fromScreen(float x, float y, double[] out);
        void release();
    }
    /** a map inside owner (a laid-out view): the platform's map, or null where there is none */
    MapSurface map(android.view.View owner, MapSink sink);

    // ---- Apple services that stand in for Google Play services ----
    /** push notifications (APNs, standing in for Firebase Cloud Messaging) */
    interface PushSink {
        /** the device token as hex, or an error (no push entitlement, no network, notifications refused) */
        void token(String hex, String error);
        /** a push arrived: its custom keys (the "data" of an FCM message) and the alert's title and body if any */
        void message(java.util.Map<String, String> data, String title, String body);
    }
    /** ask to show notifications, then register with APNs; the sink also hears pushes from then on */
    void pushRegister(PushSink sink);
    /** Sign in with Apple (standing in for Google Sign-In): {userId, identityToken (a JWT from Apple), authorizationCode,
     *  email, givenName, familyName} or null if cancelled; failures give {null, null, null, null, null, null, error} */
    void appleSignIn(boolean wantEmail, boolean wantName, Done<String[]> done);
    /** StoreKit (standing in for Google Play Billing) */
    interface StoreSink {
        /** a payment changed: state 0 purchasing, 1 purchased, 2 failed (error set; cancelled = "cancelled"), 3 restored, 4 deferred */
        void transaction(String productId, int quantity, String transactionId, String originalTransactionId, long timeMs, int state, String error);
        void restoreFinished(String error);
    }
    /** start hearing transactions (including ones left unfinished from before) */
    void storeObserve(StoreSink sink);
    boolean storeCanPay();
    /** product details from App Store Connect, each {id, title, description, priceText, priceMicros, currencyCode, subscriptionPeriod (ISO 8601, null if not a subscription)}; error -> null */
    void storeProducts(String[] ids, Done<List<String[]>> done);
    void storeBuy(String productId, int quantity, String accountId);
    void storeFinish(String transactionId);
    void storeRestore();
    /** Apple's "rate this app" prompt (shown or not as iPhone decides) */
    void storeReview();
    /** the app's App Store receipt, base64 (for the developer's server to check with Apple), or null */
    String storeReceipt();

    /** set by the platform part at startup */
    final class Holder { public static Extras extras; private Holder() {} }
}
