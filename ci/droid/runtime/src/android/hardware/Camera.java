package android.hardware;

import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lab.droid.Av;
import lab.droid.Droid;
import lab.droid.Yuv;

/**
 * The old camera API (before camera2), still used by many scanners and simple camera apps. Runs on the platform camera
 * (lab.droid.Av): the preview shows in the SurfaceHolder or TextureView's texture, preview callbacks get NV21 frames,
 * takePicture gives a JPEG, autoFocus focuses on the focus area. Parameters keep Android's "key=value;" form.
 * Callbacks run on the looper of the thread that opened the camera (the main thread if it has none), as on Android.
 */
@SuppressWarnings("deprecation")
public class Camera {
    public static final int CAMERA_ERROR_UNKNOWN = 1, CAMERA_ERROR_EVICTED = 2, CAMERA_ERROR_SERVER_DIED = 100;
    public static final String ACTION_NEW_PICTURE = "android.hardware.action.NEW_PICTURE", ACTION_NEW_VIDEO = "android.hardware.action.NEW_VIDEO";

    public interface PreviewCallback { void onPreviewFrame(byte[] data, Camera camera); }
    public interface AutoFocusCallback { void onAutoFocus(boolean success, Camera camera); }
    public interface AutoFocusMoveCallback { void onAutoFocusMoving(boolean start, Camera camera); }
    public interface ShutterCallback { void onShutter(); }
    public interface PictureCallback { void onPictureTaken(byte[] data, Camera camera); }
    public interface OnZoomChangeListener { void onZoomChange(int zoomValue, boolean stopped, Camera camera); }
    public interface FaceDetectionListener { void onFaceDetection(Face[] faces, Camera camera); }
    public interface ErrorCallback { void onError(int error, Camera camera); }

    public static class CameraInfo {
        public static final int CAMERA_FACING_BACK = 0, CAMERA_FACING_FRONT = 1;
        public int facing, orientation;
        public boolean canDisableShutterSound = true;
        public CameraInfo() {}
    }
    public static class Face {
        public Rect rect; public int score, id = -1; public android.graphics.Point leftEye, rightEye, mouth;
        public Face() {}
    }
    public static class Area {
        public Rect rect; public int weight;
        public Area(Rect rect, int weight) { this.rect = rect; this.weight = weight; }
        public boolean equals(Object o) { return o instanceof Area && ((Area) o).weight == weight && (rect == null ? ((Area) o).rect == null : rect.equals(((Area) o).rect)); }
        public int hashCode() { return (rect == null ? 0 : rect.hashCode()) * 31 + weight; }
    }
    public class Size {
        public int width, height;
        public Size(int w, int h) { width = w; height = h; }
        public boolean equals(Object o) { return o instanceof Size && ((Size) o).width == width && ((Size) o).height == height; }
        public int hashCode() { return width * 32713 + height; }
    }

    static Av.CameraInfo[] infos() { Av.CameraInfo[] c = Droid.be.av().cameras(); return c == null ? new Av.CameraInfo[0] : c; }
    public static int getNumberOfCameras() { return infos().length; }
    public static void getCameraInfo(int id, CameraInfo info) {
        Av.CameraInfo[] c = infos();
        if (id < 0 || id >= c.length) throw new RuntimeException("Unknown camera ID");
        info.facing = c[id].front ? CameraInfo.CAMERA_FACING_FRONT : CameraInfo.CAMERA_FACING_BACK;
        info.orientation = c[id].front ? 270 : c[id].orientation;
        info.canDisableShutterSound = true;
    }
    public static Camera open() {
        Av.CameraInfo[] c = infos();
        for (int i = 0; i < c.length; i++) if (!c[i].front) return open(i);
        return null;
    }
    private static Camera sOpen;
    public static Camera open(int id) {
        Av.CameraInfo[] c = infos();
        if (id < 0 || id >= c.length) throw new RuntimeException("Fail to connect to camera service");
        if (sOpen != null && !sOpen.mReleased) throw new RuntimeException("Fail to connect to camera service");
        return sOpen = new Camera(c[id]);
    }

    private final Av.CameraInfo mInfo;
    private final Handler mHandler;
    private Av.Camera mCam; private volatile boolean mReleased, mPreviewing; private boolean mOpened;
    private final Parameters mParams;
    private Av.Sink mSink; private SurfaceTexture mTexture;
    private volatile PreviewCallback mPreviewCb; private volatile boolean mOneShot, mWithBuffer;
    private final ArrayDeque<byte[]> mBuffers = new ArrayDeque<byte[]>();
    private boolean mFramePosted;
    private ErrorCallback mError; private OnZoomChangeListener mZoomListener;
    private final List<Runnable> mWhenOpen = new ArrayList<Runnable>();

    Camera() { this(infos()[0]); }
    private Camera(Av.CameraInfo info) {
        mInfo = info;
        mHandler = new Handler(Looper.myLooper());
        mParams = new Parameters();
        mParams.defaults(info);
        mCam = Droid.be.av().openCamera(info.id, new Runnable() { public void run() {
            List<Runnable> w;
            synchronized (Camera.this) { mOpened = true; w = new ArrayList<Runnable>(mWhenOpen); mWhenOpen.clear(); }
            Droid.log("camera: camera " + mInfo.id + (mInfo.testPattern ? " (test pattern)" : "") + " opened (old camera API)");
            for (Runnable r : w) r.run();
        } }, new Av.Failure() { public void failed(String why) {
            Droid.log("camera: camera " + mInfo.id + " failed to open: " + why);
            final ErrorCallback e = mError;
            if (e != null) mHandler.post(new Runnable() { public void run() { e.onError(CAMERA_ERROR_UNKNOWN, Camera.this); } });
        } });
    }
    /** run now if the platform camera is open, else once it is */
    private void whenOpen(Runnable r) { synchronized (this) { if (!mOpened) { mWhenOpen.add(r); return; } } r.run(); }

    protected void finalize() { release(); }
    public final void release() {
        if (mReleased) return;
        mReleased = true; mPreviewing = false;
        Av.Camera c = mCam; mCam = null;
        if (c != null) c.close();
        if (sOpen == this) sOpen = null;
    }
    public final void unlock() {}
    public final void lock() {}
    public final void reconnect() throws IOException {}

    public final void setPreviewDisplay(SurfaceHolder holder) throws IOException {
        Surface s = holder == null ? null : holder.getSurface();
        mSink = s == null ? null : s.lab$sink(); mTexture = null;
        if (mPreviewing) restart();
    }
    public final void setPreviewTexture(SurfaceTexture st) throws IOException {
        mTexture = st;
        mSink = st == null ? null : new Surface(st).lab$sink();
        if (mPreviewing) restart();
    }
    public final void startPreview() {
        if (mReleased) throw new RuntimeException("Camera is being used after Camera.release() was called");
        mPreviewing = true; mRecStream = false;
        restart();
    }
    private boolean mRecStream;
    /** a MediaRecorder starts with this camera: Android's recorder streams it even when the app stopped its preview
     *  first (Open Camera does, before unlock()), so start it again for the recording, on the same display */
    public final void lab$recordingStarted() {
        if (mReleased || mPreviewing) return;
        mRecStream = true; mPreviewing = true;
        Droid.log("camera: streaming again for the recording (the app stopped its preview before recording)");
        restart();
    }
    /** the recording ended: stop the stream the recorder started (the app starts its own preview again) */
    public final void lab$recordingStopped() { if (mRecStream) { mRecStream = false; stopPreview(); } }
    private void restart() {
        whenOpen(new Runnable() { public void run() {
            Av.Camera c = mCam; if (c == null || !mPreviewing) return;
            Size p = mParams.getPreviewSize();
            Size pic = mParams.getPictureSize(); if (pic != null) c.setPhotoSize(pic.width, pic.height);
            Droid.log("camera: preview " + p.width + "x" + p.height + (mSink != null ? " on screen" : " (no display)"));
            c.start(mSink != null ? new Av.Sink[] { mSink } : new Av.Sink[0], p.width, p.height, new Av.Frames() { public void frame(Av.Frame f) { onFrame(f); } });
            applyParams();
        } });
    }
    public final void stopPreview() {
        mPreviewing = false;
        Av.Camera c = mCam; if (c != null) c.stop();
    }

    // ---- preview frames ----
    public final void setPreviewCallback(PreviewCallback cb) { mPreviewCb = cb; mOneShot = false; mWithBuffer = false; }
    public final void setOneShotPreviewCallback(PreviewCallback cb) { mPreviewCb = cb; mOneShot = true; mWithBuffer = false; }
    public final void setPreviewCallbackWithBuffer(PreviewCallback cb) { mPreviewCb = cb; mOneShot = false; mWithBuffer = true; }
    public final void addCallbackBuffer(byte[] buffer) { if (buffer != null) synchronized (mBuffers) { mBuffers.add(buffer); } }
    private void onFrame(Av.Frame f) {
        lab.droid.CameraFrames.offer(this, f);   // a MediaRecorder recording this camera
        if (mTexture != null) mTexture.lab$frameAvailable();
        final PreviewCallback cb = mPreviewCb;
        if (cb == null || mReleased) return;
        Size p = mParams.getPreviewSize();
        int w = p.width & ~1, h = p.height & ~1, n = w * h * 3 / 2;
        final byte[] b;
        synchronized (this) { if (mFramePosted) return; }          // the app hasn't taken the last frame yet: drop this one
        if (mWithBuffer) {
            byte[] got = null;
            synchronized (mBuffers) { while (!mBuffers.isEmpty()) { byte[] x = mBuffers.poll(); if (x.length >= n) { got = x; break; } } }
            if (got == null) return;
            b = got;
        } else b = new byte[n];
        Yuv.toNv21(f, b, w, h);
        final boolean once = mOneShot;
        if (once) mPreviewCb = null;
        synchronized (this) { mFramePosted = true; }
        mHandler.post(new Runnable() { public void run() {
            synchronized (Camera.this) { mFramePosted = false; }
            if (!mReleased) cb.onPreviewFrame(b, Camera.this);
        } });
    }

    // ---- focus, photos, zoom ----
    public final void autoFocus(final AutoFocusCallback cb) {
        final Av.Camera c = mCam;
        float x = 0.5f, y = 0.5f;
        List<Area> a = mParams.getFocusAreas();
        if (a != null && !a.isEmpty() && a.get(0).rect != null) { x = (a.get(0).rect.centerX() + 1000) / 2000f; y = (a.get(0).rect.centerY() + 1000) / 2000f; }
        if (c != null) c.focus(Math.max(0, Math.min(1, x)), Math.max(0, Math.min(1, y)));
        if (cb != null) mHandler.postDelayed(new Runnable() { public void run() { if (!mReleased) cb.onAutoFocus(true, Camera.this); } }, 300);
    }
    public final void cancelAutoFocus() {}
    public void setAutoFocusMoveCallback(AutoFocusMoveCallback cb) {}
    public final void takePicture(ShutterCallback shutter, PictureCallback raw, PictureCallback jpeg) { takePicture(shutter, raw, null, jpeg); }
    public final void takePicture(final ShutterCallback shutter, final PictureCallback raw, final PictureCallback postview, final PictureCallback jpeg) {
        final Av.Camera c = mCam;
        if (c == null || !mPreviewing) throw new RuntimeException("takePicture failed");
        mPreviewing = false;   // Android stops the preview for a photo; the app calls startPreview again
        final long t0 = System.currentTimeMillis();
        c.takePicture(new Av.Jpeg() { public void taken(final byte[] data, int w, int h) {
            Droid.log("perf: camera photo " + w + "x" + h + " in " + (System.currentTimeMillis() - t0) + " ms");
            mHandler.post(new Runnable() { public void run() {
                if (mReleased) return;
                if (shutter != null) shutter.onShutter();
                if (raw != null) raw.onPictureTaken(null, Camera.this);
                if (postview != null) postview.onPictureTaken(null, Camera.this);
                if (jpeg != null) jpeg.onPictureTaken(data, Camera.this);
            } });
        } }, new Av.Failure() { public void failed(String why) {
            Droid.log("camera: photo failed: " + why);
            final ErrorCallback e = mError;
            if (e != null) mHandler.post(new Runnable() { public void run() { e.onError(CAMERA_ERROR_UNKNOWN, Camera.this); } });
        } });
    }
    public final void startSmoothZoom(final int value) {
        mParams.setZoom(value); applyParams();
        final OnZoomChangeListener l = mZoomListener;
        if (l != null) mHandler.post(new Runnable() { public void run() { l.onZoomChange(value, true, Camera.this); } });
    }
    public final void stopSmoothZoom() {}
    public final void setDisplayOrientation(int degrees) {}
    public final boolean enableShutterSound(boolean enabled) { return true; }
    public final void setZoomChangeListener(OnZoomChangeListener l) { mZoomListener = l; }
    public final void setFaceDetectionListener(FaceDetectionListener l) {}
    public final void startFaceDetection() { throw new IllegalArgumentException("face detection is not supported"); }
    public final void stopFaceDetection() {}
    public final void setErrorCallback(ErrorCallback cb) { mError = cb; }

    public void setParameters(Parameters p) {
        if (p != mParams) { mParams.unflatten(p.flatten()); mParams.mFocusAreas = p.mFocusAreas; mParams.mMeteringAreas = p.mMeteringAreas; }
        if (mPreviewing) restart(); else applyParams();
    }
    public Parameters getParameters() { Parameters p = new Parameters(); p.unflatten(mParams.flatten()); p.mFocusAreas = mParams.mFocusAreas; p.mMeteringAreas = mParams.mMeteringAreas; return p; }
    private void applyParams() {
        Av.Camera c = mCam; if (c == null) return;
        String flash = mParams.getFlashMode();
        if (mInfo.flash) c.setTorch(Parameters.FLASH_MODE_TORCH.equals(flash));
        c.setPhotoRotation(mParams.getInt("rotation"));
        c.setPhotoFlash(!mInfo.flash || flash == null ? 0 : flash.equals(Parameters.FLASH_MODE_ON) ? 2 : flash.equals(Parameters.FLASH_MODE_AUTO) || flash.equals(Parameters.FLASH_MODE_RED_EYE) ? 1 : 0);
        List<Integer> r = mParams.getZoomRatios();
        int z = mParams.getZoom();
        if (r != null && z >= 0 && z < r.size()) c.setZoom(r.get(z) / 100f);
    }

    public class Parameters {
        public static final String WHITE_BALANCE_AUTO = "auto", EFFECT_NONE = "none", ANTIBANDING_AUTO = "auto", ANTIBANDING_OFF = "off",
                SCENE_MODE_AUTO = "auto", FLASH_MODE_OFF = "off", FLASH_MODE_AUTO = "auto", FLASH_MODE_ON = "on", FLASH_MODE_RED_EYE = "red-eye", FLASH_MODE_TORCH = "torch",
                FOCUS_MODE_AUTO = "auto", FOCUS_MODE_INFINITY = "infinity", FOCUS_MODE_MACRO = "macro", FOCUS_MODE_FIXED = "fixed", FOCUS_MODE_EDOF = "edof",
                FOCUS_MODE_CONTINUOUS_VIDEO = "continuous-video", FOCUS_MODE_CONTINUOUS_PICTURE = "continuous-picture";
        public static final int FOCUS_DISTANCE_NEAR_INDEX = 0, FOCUS_DISTANCE_OPTIMAL_INDEX = 1, FOCUS_DISTANCE_FAR_INDEX = 2, PREVIEW_FPS_MIN_INDEX = 0, PREVIEW_FPS_MAX_INDEX = 1;
        private final LinkedHashMap<String, String> m = new LinkedHashMap<String, String>();
        private List<Area> mFocusAreas, mMeteringAreas;
        Parameters() {}

        void defaults(Av.CameraInfo i) {
            StringBuilder ps = new StringBuilder(), pic = new StringBuilder();
            for (int k = 0; k + 1 < i.sizes.length; k += 2) ps.append(ps.length() > 0 ? "," : "").append(i.sizes[k]).append('x').append(i.sizes[k + 1]);
            int[] ph = i.photoSizes != null ? i.photoSizes : i.sizes;
            for (int k = 0; k + 1 < ph.length; k += 2) pic.append(pic.length() > 0 ? "," : "").append(ph[k]).append('x').append(ph[k + 1]);
            String def = i.sizes.length >= 4 ? i.sizes[2] + "x" + i.sizes[3] : i.sizes[0] + "x" + i.sizes[1];
            set("preview-size", def); set("preview-size-values", ps.toString());
            set("video-size", def); set("video-size-values", ps.toString()); set("preferred-preview-size-for-video", def);
            set("picture-size", ph[0] + "x" + ph[1]); set("picture-size-values", pic.toString());
            set("preview-format", "yuv420sp"); set("preview-format-values", "yuv420sp,yuv420p");
            set("picture-format", "jpeg"); set("picture-format-values", "jpeg");
            set("preview-frame-rate", 30); set("preview-frame-rate-values", "15,24,30");
            set("preview-fps-range", "15000,30000"); set("preview-fps-range-values", "(15000,30000),(30000,30000)");
            set("jpeg-quality", 95); set("jpeg-thumbnail-width", 320); set("jpeg-thumbnail-height", 240); set("jpeg-thumbnail-quality", 90);
            set("jpeg-thumbnail-size-values", "320x240,0x0");
            set("whitebalance", WHITE_BALANCE_AUTO); set("whitebalance-values", WHITE_BALANCE_AUTO);
            set("effect", EFFECT_NONE); set("effect-values", EFFECT_NONE);
            set("antibanding", ANTIBANDING_AUTO); set("antibanding-values", "auto,off");
            set("scene-mode", SCENE_MODE_AUTO); set("scene-mode-values", SCENE_MODE_AUTO);
            if (i.flash) { set("flash-mode", FLASH_MODE_OFF); set("flash-mode-values", "off,auto,on,torch"); }
            if (i.front) { set("focus-mode", FOCUS_MODE_FIXED); set("focus-mode-values", FOCUS_MODE_FIXED); set("max-num-focus-areas", 0); }
            else { set("focus-mode", FOCUS_MODE_AUTO); set("focus-mode-values", "auto,continuous-picture,continuous-video,infinity,macro"); set("max-num-focus-areas", 1); }
            set("focal-length", String.valueOf(i.focalLength)); set("horizontal-view-angle", "65.0"); set("vertical-view-angle", "51.0");
            set("exposure-compensation", 0); set("max-exposure-compensation", 0); set("min-exposure-compensation", 0); set("exposure-compensation-step", "0.333333");
            set("auto-exposure-lock-supported", "false"); set("auto-whitebalance-lock-supported", "false");
            set("max-num-metering-areas", 0); set("max-num-detected-faces-hw", 0); set("max-num-detected-faces-sw", 0);
            set("focus-distances", "0.10,1.20,Infinity");
            set("video-snapshot-supported", "false"); set("video-stabilization-supported", "false");
            float mz = Math.max(1, i.maxZoom);
            if (mz > 1) {
                StringBuilder zr = new StringBuilder(); int steps = 30;
                for (int k = 0; k <= steps; k++) zr.append(k > 0 ? "," : "").append((int) (100 + (mz * 100 - 100) * k / steps));
                set("zoom-supported", "true"); set("smooth-zoom-supported", "true"); set("max-zoom", steps); set("zoom-ratios", zr.toString()); set("zoom", 0);
            } else { set("zoom-supported", "false"); set("max-zoom", 0); set("zoom-ratios", "100"); set("zoom", 0); }
            set("rotation", 0); set("recording-hint", "false");
        }

        public String flatten() {
            StringBuilder b = new StringBuilder();
            for (Map.Entry<String, String> e : m.entrySet()) { if (b.length() > 0) b.append(';'); b.append(e.getKey()).append('=').append(e.getValue()); }
            return b.toString();
        }
        public void unflatten(String s) {
            m.clear();
            if (s == null) return;
            for (String kv : s.split(";")) { int i = kv.indexOf('='); if (i > 0) m.put(kv.substring(0, i), kv.substring(i + 1)); }
        }
        public void remove(String key) { m.remove(key); }
        public void set(String key, String value) { if (key.indexOf('=') >= 0 || key.indexOf(';') >= 0 || value == null || value.indexOf('=') >= 0 || value.indexOf(';') >= 0) return; m.put(key, value); }
        public void set(String key, int value) { m.put(key, Integer.toString(value)); }
        public String get(String key) { return m.get(key); }
        public int getInt(String key) { try { return Integer.parseInt(m.get(key)); } catch (Exception e) { return -1; } }
        private float getFloat(String key, float d) { try { return Float.parseFloat(m.get(key)); } catch (Exception e) { return d; } }
        private List<String> list(String key) { String v = m.get(key); List<String> l = new ArrayList<String>(); if (v == null) return null; for (String s : v.split(",")) if (s.length() > 0) l.add(s); return l; }
        private Size size(String key) {
            String v = m.get(key); if (v == null) return null;
            int x = v.indexOf('x'); if (x < 0) return null;
            try { return new Size(Integer.parseInt(v.substring(0, x)), Integer.parseInt(v.substring(x + 1))); } catch (Exception e) { return null; }
        }
        private List<Size> sizes(String key) {
            List<String> l = list(key); if (l == null) return null;
            List<Size> r = new ArrayList<Size>();
            for (String s : l) { int x = s.indexOf('x'); if (x > 0) r.add(new Size(Integer.parseInt(s.substring(0, x)), Integer.parseInt(s.substring(x + 1)))); }
            return r;
        }
        private List<Integer> ints(String key) { List<String> l = list(key); if (l == null) return null; List<Integer> r = new ArrayList<Integer>(); for (String s : l) r.add(Integer.parseInt(s.trim())); return r; }

        public void setPreviewSize(int w, int h) { set("preview-size", w + "x" + h); }
        public Size getPreviewSize() { Size s = size("preview-size"); return s != null ? s : new Size(640, 480); }
        public List<Size> getSupportedPreviewSizes() { return sizes("preview-size-values"); }
        public List<Size> getSupportedVideoSizes() { return sizes("video-size-values"); }
        public Size getPreferredPreviewSizeForVideo() { return size("preferred-preview-size-for-video"); }
        public void setJpegThumbnailSize(int w, int h) { set("jpeg-thumbnail-width", w); set("jpeg-thumbnail-height", h); }
        public Size getJpegThumbnailSize() { return new Size(getInt("jpeg-thumbnail-width"), getInt("jpeg-thumbnail-height")); }
        public List<Size> getSupportedJpegThumbnailSizes() { return sizes("jpeg-thumbnail-size-values"); }
        public void setJpegThumbnailQuality(int q) { set("jpeg-thumbnail-quality", q); }
        public int getJpegThumbnailQuality() { return getInt("jpeg-thumbnail-quality"); }
        public void setJpegQuality(int q) { set("jpeg-quality", q); }
        public int getJpegQuality() { return getInt("jpeg-quality"); }
        public void setPreviewFrameRate(int fps) { set("preview-frame-rate", fps); }
        public int getPreviewFrameRate() { return getInt("preview-frame-rate"); }
        public List<Integer> getSupportedPreviewFrameRates() { return ints("preview-frame-rate-values"); }
        public void setPreviewFpsRange(int min, int max) { set("preview-fps-range", min + "," + max); }
        public void getPreviewFpsRange(int[] range) {
            if (range == null || range.length != 2) throw new IllegalArgumentException("range must be an array with two elements.");
            String[] p = m.get("preview-fps-range").split(","); range[0] = Integer.parseInt(p[0].trim()); range[1] = Integer.parseInt(p[1].trim());
        }
        public List<int[]> getSupportedPreviewFpsRange() { List<int[]> l = new ArrayList<int[]>(); l.add(new int[] { 15000, 30000 }); l.add(new int[] { 30000, 30000 }); return l; }
        public void setPreviewFormat(int f) { set("preview-format", f == ImageFormat.YV12 ? "yuv420p" : "yuv420sp"); }
        public int getPreviewFormat() { return "yuv420p".equals(m.get("preview-format")) ? ImageFormat.YV12 : ImageFormat.NV21; }
        public List<Integer> getSupportedPreviewFormats() { List<Integer> l = new ArrayList<Integer>(); l.add(ImageFormat.NV21); return l; }
        public void setPictureSize(int w, int h) { set("picture-size", w + "x" + h); }
        public Size getPictureSize() { return size("picture-size"); }
        public List<Size> getSupportedPictureSizes() { return sizes("picture-size-values"); }
        public void setPictureFormat(int f) { if (f != ImageFormat.JPEG) throw new IllegalArgumentException("Invalid pixel_format=" + f); }
        public int getPictureFormat() { return ImageFormat.JPEG; }
        public List<Integer> getSupportedPictureFormats() { List<Integer> l = new ArrayList<Integer>(); l.add(ImageFormat.JPEG); return l; }
        public void setRotation(int r) { if (r == 0 || r == 90 || r == 180 || r == 270) set("rotation", r); else throw new IllegalArgumentException("Invalid rotation=" + r); }
        public void setGpsLatitude(double v) { set("gps-latitude", Double.toString(v)); }
        public void setGpsLongitude(double v) { set("gps-longitude", Double.toString(v)); }
        public void setGpsAltitude(double v) { set("gps-altitude", Double.toString(v)); }
        public void setGpsTimestamp(long v) { set("gps-timestamp", Long.toString(v)); }
        public void setGpsProcessingMethod(String v) { set("gps-processing-method", v); }
        public void removeGpsData() { remove("gps-latitude"); remove("gps-longitude"); remove("gps-altitude"); remove("gps-timestamp"); remove("gps-processing-method"); }
        public String getWhiteBalance() { return get("whitebalance"); }
        public void setWhiteBalance(String v) { set("whitebalance", v); }
        public List<String> getSupportedWhiteBalance() { return list("whitebalance-values"); }
        public String getColorEffect() { return get("effect"); }
        public void setColorEffect(String v) { set("effect", v); }
        public List<String> getSupportedColorEffects() { return list("effect-values"); }
        public String getAntibanding() { return get("antibanding"); }
        public void setAntibanding(String v) { set("antibanding", v); }
        public List<String> getSupportedAntibanding() { return list("antibanding-values"); }
        public String getSceneMode() { return get("scene-mode"); }
        public void setSceneMode(String v) { set("scene-mode", v); }
        public List<String> getSupportedSceneModes() { return list("scene-mode-values"); }
        public String getFlashMode() { return get("flash-mode"); }
        public void setFlashMode(String v) { set("flash-mode", v); }
        public List<String> getSupportedFlashModes() { return list("flash-mode-values"); }
        public String getFocusMode() { return get("focus-mode"); }
        public void setFocusMode(String v) { set("focus-mode", v); }
        public List<String> getSupportedFocusModes() { return list("focus-mode-values"); }
        public float getFocalLength() { return getFloat("focal-length", 4.25f); }
        public float getHorizontalViewAngle() { return getFloat("horizontal-view-angle", 65); }
        public float getVerticalViewAngle() { return getFloat("vertical-view-angle", 51); }
        public int getExposureCompensation() { return getInt("exposure-compensation"); }
        public void setExposureCompensation(int v) { set("exposure-compensation", v); }
        public int getMaxExposureCompensation() { return getInt("max-exposure-compensation"); }
        public int getMinExposureCompensation() { return getInt("min-exposure-compensation"); }
        public float getExposureCompensationStep() { return getFloat("exposure-compensation-step", 0); }
        public void setAutoExposureLock(boolean b) { set("auto-exposure-lock", String.valueOf(b)); }
        public boolean getAutoExposureLock() { return "true".equals(get("auto-exposure-lock")); }
        public boolean isAutoExposureLockSupported() { return "true".equals(get("auto-exposure-lock-supported")); }
        public void setAutoWhiteBalanceLock(boolean b) { set("auto-whitebalance-lock", String.valueOf(b)); }
        public boolean getAutoWhiteBalanceLock() { return "true".equals(get("auto-whitebalance-lock")); }
        public boolean isAutoWhiteBalanceLockSupported() { return "true".equals(get("auto-whitebalance-lock-supported")); }
        public int getZoom() { return getInt("zoom"); }
        public void setZoom(int v) { set("zoom", Math.max(0, Math.min(v, getMaxZoom()))); }
        public boolean isZoomSupported() { return "true".equals(get("zoom-supported")); }
        public int getMaxZoom() { return getInt("max-zoom"); }
        public List<Integer> getZoomRatios() { return ints("zoom-ratios"); }
        public boolean isSmoothZoomSupported() { return "true".equals(get("smooth-zoom-supported")); }
        public void getFocusDistances(float[] out) {
            if (out == null || out.length != 3) throw new IllegalArgumentException("output must be a float array with three elements.");
            out[0] = 0.10f; out[1] = 1.20f; out[2] = Float.POSITIVE_INFINITY;
        }
        public int getMaxNumFocusAreas() { return getInt("max-num-focus-areas"); }
        public List<Area> getFocusAreas() { return mFocusAreas; }
        public void setFocusAreas(List<Area> a) { mFocusAreas = a; }
        public int getMaxNumMeteringAreas() { return getInt("max-num-metering-areas"); }
        public List<Area> getMeteringAreas() { return mMeteringAreas; }
        public void setMeteringAreas(List<Area> a) { mMeteringAreas = a; }
        public int getMaxNumDetectedFaces() { return 0; }
        public void setRecordingHint(boolean hint) { set("recording-hint", String.valueOf(hint)); }
        public boolean isVideoSnapshotSupported() { return false; }
        public void setVideoStabilization(boolean on) {}
        public boolean getVideoStabilization() { return false; }
        public boolean isVideoStabilizationSupported() { return false; }
    }
}
