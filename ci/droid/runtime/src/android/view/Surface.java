package android.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import lab.droid.Av;

/**
 * Where a producer (video decoder, camera, MediaPlayer, lockCanvas drawing) sends pictures. It belongs to a
 * SurfaceView or TextureView on screen (shown through its Av.Sink), to an ImageReader (frames handed to the app),
 * or to a SurfaceTexture the app made itself for OpenGL (frames are counted, not shown).
 */
public class Surface implements android.os.Parcelable {
    public static final int ROTATION_0 = 0, ROTATION_90 = 1, ROTATION_180 = 2, ROTATION_270 = 3;
    public static final int FRAME_RATE_COMPATIBILITY_DEFAULT = 0, FRAME_RATE_COMPATIBILITY_FIXED_SOURCE = 1;
    public static final int CHANGE_FRAME_RATE_ONLY_IF_SEAMLESS = 0, CHANGE_FRAME_RATE_ALWAYS = 1;
    public static final android.os.Parcelable.Creator<Surface> CREATOR = new android.os.Parcelable.Creator<Surface>() {
        public Surface createFromParcel(android.os.Parcel p) { return new Surface(); }
        public Surface[] newArray(int n) { return new Surface[n]; }
    };
    public static class OutOfResourcesException extends RuntimeException {
        public OutOfResourcesException() {}
        public OutOfResourcesException(String s) { super(s); }
    }

    /** the SurfaceView or TextureView this surface shows in (EGL window surfaces draw there, the video and camera picture shows there) */
    public View lab$view;
    /** for translated native code (ANativeWindow_fromSurface): the handle of a GPU layer over the view, or 0 */
    public long lab$nativeLayer() {
        lab.droid.gl.GlPlatform p = lab.droid.gl.GlPlatform.Holder.platform;
        return p == null || lab$view == null ? 0 : p.nativeLayer(lab$view);
    }
    private SurfaceTexture mTexture;
    private Object mReader;                     // android.media.ImageReader
    private boolean mReleased;
    private Bitmap mLocked;

    public Surface() {}
    public Surface(SurfaceTexture st) { mTexture = st; if (st != null) lab$view = (View) st.lab$view(); }
    Surface(View owner) { lab$view = owner; }
    /** a surface that hands frames to an ImageReader */
    public static Surface lab$forReader(Object reader) { Surface s = new Surface(); s.mReader = reader; return s; }

    /** the sink that shows this surface's picture on screen, or null (an ImageReader's, or an off-screen texture) */
    public Av.Sink lab$sink() {
        if (mReleased) return null;
        if (lab$view instanceof SurfaceView) return ((SurfaceView) lab$view).lab$sink();
        if (lab$view instanceof TextureView) return ((TextureView) lab$view).lab$sink();
        return null;
    }
    public Object lab$reader() { return mReleased ? null : mReader; }
    /** the picture size the app asked this surface for (SurfaceHolder.setFixedSize, SurfaceTexture.setDefaultBufferSize), or null */
    public int[] lab$bufferSize() {
        if (mTexture != null && mTexture.lab$bufferSize() != null) return mTexture.lab$bufferSize();
        if (lab$view instanceof SurfaceView) return ((SurfaceView) lab$view).lab$fixedSize();
        return null;
    }
    public SurfaceTexture lab$texture() { return mTexture; }
    /** a frame went to this surface (a TextureView's listener hears of it) */
    public void lab$frameShown() { if (mTexture != null) mTexture.lab$frameAvailable(); }
    private int mTickGen; private boolean mTicking;
    /** a player whose pictures the platform draws itself (AVPlayer): announce frames at 30 a second while it plays, so a
     *  TextureView's onSurfaceTextureUpdated and a SurfaceTexture's onFrameAvailable keep coming as on Android */
    public void lab$tick(boolean on) {
        if (mTexture == null) return;
        final int gen;
        synchronized (this) { if (mTicking == on) return; mTicking = on; gen = ++mTickGen; }
        if (!on) return;
        final android.os.Handler h = new android.os.Handler(android.os.Looper.getMainLooper());
        h.post(new Runnable() { public void run() {
            synchronized (Surface.this) { if (gen != mTickGen) return; }
            if (mReleased || mTexture.isReleased()) { synchronized (Surface.this) { if (gen == mTickGen) mTicking = false; } return; }
            lab$frameShown();
            h.postDelayed(this, 33);
        } });
    }

    public boolean isValid() {
        if (mReleased) return false;
        if (mTexture != null) return !mTexture.isReleased();
        if (lab$view instanceof SurfaceView) return ((SurfaceView) lab$view).lab$created();
        return true;
    }
    public void release() { mReleased = true; lab$tick(false); }

    public Canvas lockCanvas(Rect dirty) {
        if (mLocked != null) throw new IllegalArgumentException("Surface was already locked");
        int w = 1, h = 1;
        if (lab$view != null) { w = Math.max(1, lab$view.getWidth()); h = Math.max(1, lab$view.getHeight()); }
        if (lab$view instanceof SurfaceView) { int[] f = ((SurfaceView) lab$view).lab$fixedSize(); if (f != null) { w = f[0]; h = f[1]; } }
        if (mTexture != null && mTexture.lab$bufferSize() != null) { int[] b = mTexture.lab$bufferSize(); w = b[0]; h = b[1]; }
        mLocked = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        return new Canvas(mLocked);
    }
    public Canvas lockHardwareCanvas() { return lockCanvas(null); }
    public void unlockCanvasAndPost(Canvas c) {
        Bitmap b = mLocked; mLocked = null;
        if (b == null) throw new IllegalArgumentException("canvas object must be the same instance that was previously returned by lockCanvas");
        if (lab$view instanceof SurfaceView) ((SurfaceView) lab$view).lab$post(b);
        else if (lab$view instanceof TextureView) ((TextureView) lab$view).lab$post(b);
        lab$frameShown();
    }
    @Deprecated public void unlockCanvas(Canvas c) { unlockCanvasAndPost(c); }
    public void setFrameRate(float rate, int compatibility) {}
    public void setFrameRate(float rate, int compatibility, int strategy) {}
    public void clearFrameRate() {}
    public void readFromParcel(android.os.Parcel p) {}
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int flags) {}
    @Override public String toString() { return "Surface(" + (lab$view != null ? lab$view.getClass().getSimpleName() : mReader != null ? "ImageReader" : mTexture != null ? "texture" : "none") + ")"; }
}
