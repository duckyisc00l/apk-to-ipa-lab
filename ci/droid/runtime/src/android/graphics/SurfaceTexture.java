package android.graphics;

import android.os.Handler;
import android.os.Looper;

/**
 * A stream of frames. A TextureView's own SurfaceTexture shows its frames on screen (through the view's sink); one an app
 * makes for OpenGL (new SurfaceTexture(texName)) receives frames that are counted and announced but not drawn into GL.
 */
public class SurfaceTexture {
    public interface OnFrameAvailableListener { void onFrameAvailable(SurfaceTexture surfaceTexture); }
    public static class OutOfResourcesException extends Exception {
        public OutOfResourcesException() {}
        public OutOfResourcesException(String s) { super(s); }
    }

    private Object mView;                 // the TextureView this belongs to, if any
    private OnFrameAvailableListener mListener; private Handler mHandler;
    private int[] mBufferSize; private boolean mReleased; private long mTimestamp;
    private volatile boolean mPosted;

    public SurfaceTexture(int texName) {}
    public SurfaceTexture(int texName, boolean singleBufferMode) {}
    public SurfaceTexture(boolean singleBufferMode) {}
    public static SurfaceTexture lab$forView(Object textureView) { SurfaceTexture s = new SurfaceTexture(false); s.mView = textureView; return s; }
    public Object lab$view() { return mView; }
    public int[] lab$bufferSize() { return mBufferSize; }

    public void setOnFrameAvailableListener(OnFrameAvailableListener l) { setOnFrameAvailableListener(l, null); }
    public void setOnFrameAvailableListener(OnFrameAvailableListener l, Handler h) { mListener = l; mHandler = h; }
    public void setDefaultBufferSize(int w, int h) { mBufferSize = new int[] { w, h }; }
    /** a producer put a frame in: tell the listener (once per pending frame, as Android coalesces them) */
    public void lab$frameAvailable() {
        mTimestamp = System.nanoTime();
        if (mView instanceof android.view.TextureView) ((android.view.TextureView) mView).lab$frameAvailable();
        final OnFrameAvailableListener l = mListener;
        if (l == null || mPosted) return;
        mPosted = true;
        Runnable r = new Runnable() { public void run() { mPosted = false; if (!mReleased) l.onFrameAvailable(SurfaceTexture.this); } };
        if (mHandler != null) mHandler.post(r); else new Handler(Looper.getMainLooper()).post(r);
    }
    public void updateTexImage() {}
    public void releaseTexImage() {}
    public void getTransformMatrix(float[] m) {
        if (m == null || m.length < 16) return;
        for (int i = 0; i < 16; i++) m[i] = 0;
        // Android's usual matrix for camera/video textures: identity with a vertical flip
        m[0] = 1; m[5] = -1; m[10] = 1; m[13] = 1; m[15] = 1;
    }
    public long getTimestamp() { return mTimestamp; }
    public int getDataSpace() { return 0; }
    public void attachToGLContext(int texName) {}
    public void detachFromGLContext() {}
    public boolean isSingleBuffered() { return false; }
    public void release() { mReleased = true; }
    public boolean isReleased() { return mReleased; }
}
