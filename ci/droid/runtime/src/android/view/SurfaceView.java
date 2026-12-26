package android.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.List;
import lab.droid.Av;
import lab.droid.Droid;

/**
 * A view whose picture comes from elsewhere: a video decoder, MediaPlayer, the camera (shown by the platform through
 * this view's Av.Sink: AVPlayerLayer, AVSampleBufferDisplayLayer, AVCaptureVideoPreviewLayer on iPhone), or drawings
 * an app's own thread makes with getHolder().lockCanvas() (games, custom renderers). OpenGL: GLSurfaceView and EGL
 * window surfaces put a GPU layer over it (lab.droid.gl).
 */
public class SurfaceView extends View {
    private final List<SurfaceHolder.Callback> mCallbacks = new ArrayList<SurfaceHolder.Callback>();
    private final Surface mSurface = new Surface(this);
    private boolean mCreated, mCreating;
    private int mW, mH, mFormat = -1;
    private int[] mFixed;
    private Av.Sink mSink;
    private volatile Bitmap mPosted;
    private volatile boolean mInvalidatePending;

    public SurfaceView(Context c) { super(c); }
    public SurfaceView(Context c, AttributeSet a) { super(c, a); }
    public SurfaceView(Context c, AttributeSet a, int s) { super(c, a, s); }
    public SurfaceView(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); }

    @Override protected String lab$kind() { return "surface"; }
    public synchronized Av.Sink lab$sink() {
        if (mSink == null) mSink = Droid.be.av().sink(nv());
        return mSink;
    }
    boolean lab$created() { return mCreated; }
    int[] lab$fixedSize() { return mFixed; }

    public SurfaceHolder getHolder() { return mHolder; }
    public void setZOrderOnTop(boolean onTop) {}
    public void setZOrderMediaOverlay(boolean isMediaOverlay) {}
    public void setSecure(boolean isSecure) {}
    public void setUseAlpha() {}

    // ---- the surface lives while the view is attached and has a size (as Android's) ----
    /** the surface came into being (attached and laid out with a size): GLSurfaceView starts its GPU surface here */
    protected void lab$surfaceCreated() {}
    protected void lab$surfaceDestroyed() {}
    @Override void lab$attach(boolean a) { super.lab$attach(a); lab$update(); }
    @Override public void layout(int l, int t, int r, int b) { super.layout(l, t, r, b); lab$update(); }
    private int mSaid;
    private boolean mCreateOnFrame, mFrameSeen;
    private void lab$update() {
        boolean want = isAttachedToWindow() && getWidth() > 0 && getHeight() > 0;
        int w = mFixed != null ? mFixed[0] : getWidth(), h = mFixed != null ? mFixed[1] : getHeight();
        if (mSaid < 4 && (want != mCreated || !want)) {   // a game's drawing surface that never comes is a black screen: say why
            mSaid++;
            Droid.log("droid: SurfaceView " + getWidth() + "x" + getHeight() + (isAttachedToWindow() ? " attached" : " not attached")
                      + ", " + mCallbacks.size() + " callbacks: surface " + (want ? "created" : "not yet"));
        }
        if (want && !mCreated) {
            // as Android, the surface comes with the next frame after the view is laid out, not inside the layout call:
            // Unity hands it to its game thread's Handler, which isn't made yet during the first layout (black screen)
            // and once threads that prepared a Looper are looping (up to 2 s), so their Handlers exist (iPhone SE Simulator)
            if (!mCreateOnFrame) {
                mCreateOnFrame = true; final long t0 = System.currentTimeMillis();
                lab.droid.Frames.post(new Runnable() { public void run() {
                    long waited = System.currentTimeMillis() - t0;   // 100 ms floor: a thread started in onCreate may not have reached Looper.prepare yet
                    // and while threads its activity started in onCreate are still running (Unity's game thread in a
                    // 32-bit game: 2 of 4 Flappy Bird runs in the Simulator never drew, Dec 26), as the focus waits
                    if (waited < 2000 && (waited < 150 || android.os.Looper.lab$preparing.get() > 0 || android.app.Activity.lab$threadsSettling())) { lab.droid.Frames.post(this); return; }
                    if (waited > 250) Droid.log("droid: SurfaceView surface held " + waited + " ms for the app's threads");
                    mCreateOnFrame = false; mFrameSeen = true; lab$update(); } });
            }
            if (!mFrameSeen) return;
            mCreated = true; mCreating = true; mW = w; mH = h;
            lab$surfaceCreated();
            for (SurfaceHolder.Callback c : new ArrayList<SurfaceHolder.Callback>(mCallbacks)) c.surfaceCreated(mHolder);
            for (SurfaceHolder.Callback c : new ArrayList<SurfaceHolder.Callback>(mCallbacks)) c.surfaceChanged(mHolder, mFormat < 0 ? android.graphics.PixelFormat.RGBA_8888 : mFormat, w, h);
            mCreating = false;
        } else if (want && (w != mW || h != mH)) {
            mW = w; mH = h;
            for (SurfaceHolder.Callback c : new ArrayList<SurfaceHolder.Callback>(mCallbacks)) c.surfaceChanged(mHolder, mFormat < 0 ? android.graphics.PixelFormat.RGBA_8888 : mFormat, w, h);
        } else if (!want && mCreated && !isAttachedToWindow()) {
            mCreated = false; mFrameSeen = false;
            for (SurfaceHolder.Callback c : new ArrayList<SurfaceHolder.Callback>(mCallbacks)) c.surfaceDestroyed(mHolder);
            lab$surfaceDestroyed();
        }
    }

    // ---- lockCanvas drawings: kept and painted by the native view (from any thread) ----
    void lab$post(Bitmap b) {
        mPosted = b;
        if (mInvalidatePending) return;
        mInvalidatePending = true;
        Runnable r = new Runnable() { public void run() { mInvalidatePending = false; if (lab$hasNative()) nv().invalidate(); } };
        if (Droid.be.isMainThread()) r.run(); else Droid.be.post(r, 0);
    }
    @Override public void draw(Canvas c) {
        Bitmap b = mPosted;
        if (b != null) { int w = getWidth(), h = getHeight(); c.drawBitmap(b, null, new Rect(0, 0, w, h), null); }
        super.draw(c);
    }
    /** Android's SurfaceView draws nothing of its own unless asked (setWillNotDraw(false)) */
    @Override protected void onDraw(Canvas c) {}

    private final SurfaceHolder mHolder = new SurfaceHolder() {
        public void addCallback(Callback c) {
            if (c == null || mCallbacks.contains(c)) return;
            mCallbacks.add(c);
            // a callback added after the surface exists hears of it, as on Android once the next traversal runs
            if (mCreated && !mCreating) { final Callback cb = c; post(new Runnable() { public void run() {
                if (mCreated && mCallbacks.contains(cb)) { cb.surfaceCreated(this$holder()); cb.surfaceChanged(this$holder(), android.graphics.PixelFormat.RGBA_8888, mW, mH); } } }); }
        }
        public void removeCallback(Callback c) { mCallbacks.remove(c); }
        public boolean isCreating() { return mCreating; }
        public void setType(int type) {}
        public void setFixedSize(int w, int h) { mFixed = new int[] { w, h }; if (mCreated) lab$update(); }
        public void setSizeFromLayout() { mFixed = null; if (mCreated) lab$update(); }
        public void setFormat(int format) { mFormat = format; }
        public void setKeepScreenOn(boolean on) { SurfaceView.this.setKeepScreenOn(on); }
        public Canvas lockCanvas() { return mSurface.lockCanvas(null); }
        public Canvas lockCanvas(Rect dirty) { return mSurface.lockCanvas(dirty); }
        public void unlockCanvasAndPost(Canvas c) { mSurface.unlockCanvasAndPost(c); }
        public Rect getSurfaceFrame() { return new Rect(0, 0, mCreated ? mW : getWidth(), mCreated ? mH : getHeight()); }
        public Surface getSurface() { return mSurface; }
    };
    private SurfaceHolder this$holder() { return mHolder; }
}
