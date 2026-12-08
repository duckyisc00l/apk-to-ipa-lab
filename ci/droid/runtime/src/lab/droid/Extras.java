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
    /** the GL functions (android.opengl.GLES10..32 and GL10 call these) */
    lab.droid.gl.Gl gl();
    /** a bitmap's pixels as ARGB, width x height (for GLUtils.texImage2D), or null */
    int[] pixels(android.graphics.Bitmap bitmap);

    /** set by the platform part at startup */
    final class Holder { public static Extras extras; private Holder() {} }
}
