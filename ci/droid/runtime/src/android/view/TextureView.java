package android.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import lab.droid.Av;
import lab.droid.Droid;

/**
 * A view showing a stream of frames: camera preview (CameraX's PreviewView), video, or lockCanvas drawings. The picture
 * is put on screen by the platform through this view's Av.Sink; the SurfaceTexture is the handle apps pass around.
 */
public class TextureView extends View {
    public interface SurfaceTextureListener {
        void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height);
        void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height);
        boolean onSurfaceTextureDestroyed(SurfaceTexture surface);
        void onSurfaceTextureUpdated(SurfaceTexture surface);
    }
    private SurfaceTextureListener mListener;
    private SurfaceTexture mTexture;
    private boolean mAvailable, mOpaque = true;
    private int mW, mH;
    private Av.Sink mSink;
    private final Matrix mMatrix = new Matrix();
    private volatile Bitmap mPosted;
    private volatile boolean mUpdatePending, mInvalidatePending;
    private Surface mCanvasSurface;

    public TextureView(Context c) { super(c); }
    public TextureView(Context c, AttributeSet a) { super(c, a); }
    public TextureView(Context c, AttributeSet a, int s) { super(c, a, s); }
    public TextureView(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); }

    @Override protected String lab$kind() { return "surface"; }
    public synchronized Av.Sink lab$sink() {
        if (mSink == null) mSink = Droid.be.av().sink(nv());
        return mSink;
    }

    public void setSurfaceTextureListener(SurfaceTextureListener l) { mListener = l; }
    public SurfaceTextureListener getSurfaceTextureListener() { return mListener; }
    public SurfaceTexture getSurfaceTexture() { return mTexture; }
    public void setSurfaceTexture(SurfaceTexture st) { mTexture = st; }
    public boolean isAvailable() { return mAvailable; }
    public void setOpaque(boolean o) { mOpaque = o; }
    public boolean isOpaque() { return mOpaque; }
    public void setTransform(Matrix m) { mMatrix.set(m); }
    public Matrix getTransform(Matrix m) { if (m == null) m = new Matrix(); m.set(mMatrix); return m; }
    public Bitmap getBitmap() { return getBitmap(getWidth(), getHeight()); }
    public Bitmap getBitmap(int w, int h) { return getBitmap(Bitmap.createBitmap(Math.max(1, w), Math.max(1, h), Bitmap.Config.ARGB_8888)); }
    public Bitmap getBitmap(Bitmap b) {
        Bitmap p = mPosted;
        if (p != null && b != null) new Canvas(b).drawBitmap(p, null, new Rect(0, 0, b.getWidth(), b.getHeight()), null);
        return b;
    }
    public Canvas lockCanvas() { return lockCanvas(null); }
    public Canvas lockCanvas(Rect dirty) { if (mCanvasSurface == null) mCanvasSurface = new Surface(this); return mCanvasSurface.lockCanvas(dirty); }
    public void unlockCanvasAndPost(Canvas c) { if (mCanvasSurface != null) mCanvasSurface.unlockCanvasAndPost(c); }

    @Override void lab$attach(boolean a) { super.lab$attach(a); lab$update(); }
    @Override public void layout(int l, int t, int r, int b) { super.layout(l, t, r, b); lab$update(); }
    private void lab$update() {
        boolean want = isAttachedToWindow() && getWidth() > 0 && getHeight() > 0;
        if (want && !mAvailable) {
            if (mTexture == null || mTexture.isReleased()) mTexture = SurfaceTexture.lab$forView(this);
            mAvailable = true; mW = getWidth(); mH = getHeight();
            if (mListener != null) mListener.onSurfaceTextureAvailable(mTexture, mW, mH);
        } else if (want && (getWidth() != mW || getHeight() != mH)) {
            mW = getWidth(); mH = getHeight();
            if (mListener != null) mListener.onSurfaceTextureSizeChanged(mTexture, mW, mH);
        } else if (!want && mAvailable && !isAttachedToWindow()) {
            mAvailable = false;
            boolean release = mListener == null || mListener.onSurfaceTextureDestroyed(mTexture);
            if (release && mTexture != null) { mTexture.release(); mTexture = null; }
            if (mSink != null) mSink.clear();
        }
    }

    /** a frame arrived (camera, video or a drawing): onSurfaceTextureUpdated on the main thread, coalesced */
    public void lab$frameAvailable() {
        final SurfaceTextureListener l = mListener;
        if (l == null || mUpdatePending) return;
        mUpdatePending = true;
        Droid.be.post(new Runnable() { public void run() { mUpdatePending = false; if (mAvailable && mTexture != null) l.onSurfaceTextureUpdated(mTexture); } }, 0);
    }
    void lab$post(Bitmap b) {
        mPosted = b;
        if (mInvalidatePending) return;
        mInvalidatePending = true;
        Runnable r = new Runnable() { public void run() { mInvalidatePending = false; if (lab$hasNative()) nv().invalidate(); } };
        if (Droid.be.isMainThread()) r.run(); else Droid.be.post(r, 0);
    }
    @Override public void draw(Canvas c) {
        Bitmap b = mPosted;
        if (b != null) c.drawBitmap(b, null, new Rect(0, 0, getWidth(), getHeight()), null);
        super.draw(c);
    }
}
