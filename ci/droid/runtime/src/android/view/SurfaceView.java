package android.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.List;
import lab.droid.Recorder;

/**
 * A view whose pixels come from elsewhere. Canvas drawing (lockCanvas/unlockCanvasAndPost, often from a game thread)
 * is recorded and replayed on the main thread; GLSurfaceView puts a GPU surface in it instead.
 */
public class SurfaceView extends View {
    private final List<SurfaceHolder.Callback> mCallbacks = new ArrayList<SurfaceHolder.Callback>();
    private boolean mCreated, mCreating;
    private int mFixedW = -1, mFixedH = -1, mFormat = -1;
    private Recorder mShown, mDrawing;
    private final Surface mSurface = new Surface() { @Override public boolean isValid() { return mCreated; } };

    { mSurface.lab$view = this; }
    public SurfaceView(Context c) { super(c); }
    public SurfaceView(Context c, AttributeSet a) { super(c, a); }
    public SurfaceView(Context c, AttributeSet a, int s) { super(c, a, s); }
    public SurfaceView(Context c, AttributeSet a, int s, int r) { super(c, a, s); }

    @Override protected String lab$kind() { return "canvas"; }

    private final SurfaceHolder mHolder = new SurfaceHolder() {
        public void addCallback(Callback cb) { synchronized (mCallbacks) { if (!mCallbacks.contains(cb)) mCallbacks.add(cb); } }
        public void removeCallback(Callback cb) { synchronized (mCallbacks) { mCallbacks.remove(cb); } }
        public boolean isCreating() { return mCreating; }
        public void setType(int t) {}
        public void setFixedSize(int w, int h) { mFixedW = w; mFixedH = h; if (mCreated) changed(); }
        public void setSizeFromLayout() { mFixedW = mFixedH = -1; if (mCreated) changed(); }
        public void setFormat(int f) { mFormat = f; }
        public void setKeepScreenOn(boolean on) { SurfaceView.this.setKeepScreenOn(on); }
        public Canvas lockCanvas() { return lockCanvas(null); }
        public Canvas lockCanvas(Rect dirty) {
            if (!mCreated) return null;
            mDrawing = new Recorder();
            // Android keeps the old pixels when only part is redrawn; replay the last frame first so a dirty-rect draw keeps them
            if (dirty != null && mShown != null) mShown.replay(mDrawing);
            return new Canvas(mDrawing, surfaceW(), surfaceH());
        }
        public void unlockCanvasAndPost(Canvas c) {
            final Recorder r = mDrawing; mDrawing = null; if (r == null) return;
            post(new Runnable() { public void run() { mShown = r; invalidate(); } });
        }
        public Rect getSurfaceFrame() { return new Rect(0, 0, surfaceW(), surfaceH()); }
        public Surface getSurface() { return mSurface; }
    };
    public SurfaceHolder getHolder() { return mHolder; }
    int surfaceW() { return mFixedW > 0 ? mFixedW : getWidth(); }
    int surfaceH() { return mFixedH > 0 ? mFixedH : getHeight(); }
    public void setZOrderOnTop(boolean onTop) {}
    public void setZOrderMediaOverlay(boolean overlay) {}
    public void setSecure(boolean secure) {}

    private List<SurfaceHolder.Callback> callbacks() { synchronized (mCallbacks) { return new ArrayList<SurfaceHolder.Callback>(mCallbacks); } }
    /** the surface came into being (attached and laid out with a size) */
    protected void lab$surfaceCreated() {}
    protected void lab$surfaceDestroyed() {}
    private void create() {
        if (mCreated || !isAttachedToWindow() || getWidth() <= 0 || getHeight() <= 0) return;
        mCreated = true; mCreating = true;
        lab$surfaceCreated();
        for (SurfaceHolder.Callback cb : callbacks()) cb.surfaceCreated(mHolder);
        changed();
        mCreating = false;
    }
    private void changed() {
        for (SurfaceHolder.Callback cb : callbacks()) cb.surfaceChanged(mHolder, mFormat < 0 ? 1 /* RGBA_8888 */ : mFormat, surfaceW(), surfaceH());
        for (SurfaceHolder.Callback cb : callbacks()) if (cb instanceof SurfaceHolder.Callback2) ((SurfaceHolder.Callback2) cb).surfaceRedrawNeeded(mHolder);
    }
    private void destroy() {
        if (!mCreated) return;
        for (SurfaceHolder.Callback cb : callbacks()) cb.surfaceDestroyed(mHolder);
        lab$surfaceDestroyed();
        mCreated = false; mShown = null;
    }
    @Override protected void onAttachedToWindow() { super.onAttachedToWindow(); post(new Runnable() { public void run() { create(); } }); }
    @Override protected void onDetachedFromWindow() { destroy(); super.onDetachedFromWindow(); }
    @Override protected void onSizeChanged(int w, int h, int ow, int oh) {
        super.onSizeChanged(w, h, ow, oh);
        if (!mCreated) create(); else if (mFixedW <= 0) changed();
    }
    @Override protected void onDraw(Canvas c) { Recorder r = mShown; if (r != null) r.replay(c.lab$native()); }
}
