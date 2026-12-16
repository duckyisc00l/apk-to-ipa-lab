package android.media;

import android.graphics.ImageFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import lab.droid.Av;
import lab.droid.Droid;
import lab.droid.Yuv;

/**
 * Camera frames handed to the app as Images. YUV_420_888 (and PRIVATE) images are laid out as on most phones: a Y
 * plane, then V and U planes with pixel stride 2 over one NV21 buffer, so code that reads planes either way works.
 * JPEG images hold the photo. At most maxImages are out at once; frames that come while the app holds them all are
 * dropped, as a real camera would. Buffers are reused once images are closed.
 */
public class ImageReader implements AutoCloseable {
    public interface OnImageAvailableListener { void onImageAvailable(ImageReader reader); }

    private final int mW, mH, mFormat, mMax; private final long mUsage;
    private final Surface mSurface;
    private final ArrayDeque<LabImage> mQueue = new ArrayDeque<LabImage>();
    private final ArrayList<byte[]> mFree = new ArrayList<byte[]>();
    private int mOut; private boolean mClosed;
    private OnImageAvailableListener mListener; private Handler mHandler; private Executor mExecutor;
    private boolean mPosted;

    protected ImageReader(int width, int height, int format, int maxImages, long usage) {
        if (width < 1 || height < 1) throw new IllegalArgumentException("The image dimensions must be positive");
        if (maxImages < 1) throw new IllegalArgumentException("Maximum outstanding image count must be at least 1");
        mW = width; mH = height; mFormat = format; mMax = maxImages; mUsage = usage;
        mSurface = Surface.lab$forReader(this);
    }
    public static ImageReader newInstance(int width, int height, int format, int maxImages) { return new ImageReader(width, height, format, maxImages, 3); }
    public static ImageReader newInstance(int width, int height, int format, int maxImages, long usage) { return new ImageReader(width, height, format, maxImages, usage); }

    public int getWidth() { return mW; }
    public int getHeight() { return mH; }
    public int getImageFormat() { return mFormat; }
    public int getMaxImages() { return mMax; }
    public long getUsage() { return mUsage; }
    public int getHardwareBufferFormat() { return mFormat; }
    public int getDataSpace() { return 0; }
    public Surface getSurface() { return mSurface; }

    public Image acquireLatestImage() {
        synchronized (this) {
            LabImage last = null;
            while (!mQueue.isEmpty()) { if (last != null) recycle(last); last = mQueue.poll(); }
            if (last != null) { mOut++; last.mOpen = true; }
            return last;
        }
    }
    public Image acquireNextImage() {
        synchronized (this) {
            LabImage i = mQueue.poll();
            if (i != null) { mOut++; i.mOpen = true; }
            return i;
        }
    }
    public void setOnImageAvailableListener(OnImageAvailableListener l, Handler h) {
        synchronized (this) { mListener = l; mExecutor = null; mHandler = l == null ? null : h != null ? h : new Handler(Looper.myLooper()); }
    }
    public void setOnImageAvailableListenerWithExecutor(OnImageAvailableListener l, Executor e) {
        synchronized (this) { mListener = l; mHandler = null; mExecutor = e; }
    }
    public void discardFreeBuffers() { synchronized (this) { mFree.clear(); mFreeD.clear(); } }
    public void close() {
        synchronized (this) { mClosed = true; mListener = null; mQueue.clear(); mFree.clear(); mFreeD.clear(); }
        mSurface.release();
    }
    public void detachImage(Image image) {}

    // ---- from the camera (its own thread) ----
    /** whether this reader takes camera frames (YUV) rather than photos (JPEG) */
    public boolean lab$wantsFrames() { return mFormat != ImageFormat.JPEG && mFormat != ImageFormat.HEIC && mFormat != ImageFormat.DEPTH_JPEG; }
    /** a camera frame for this reader; dropped when the app holds every image */
    public void lab$offer(Av.Frame f, long timeNs) {
        LabImage img;
        synchronized (this) {
            if (mClosed || mOut + mQueue.size() >= mMax) return;
            int n = (mW & ~1) * (mH & ~1) * 3 / 2;
            byte[] b = null;
            for (int i = mFree.size() - 1; i >= 0; i--) if (mFree.get(i).length == n) { b = mFree.remove(i); break; }
            if (b == null) b = new byte[n];
            img = new LabImage(b, timeNs);
        }
        try { Yuv.toNv21(f, img.mData, mW & ~1, mH & ~1); } catch (Throwable t) { Droid.log("camera frame copy: " + t); return; }
        enqueue(img);
    }
    /** a photo for a JPEG reader */
    public void lab$offerJpeg(byte[] jpeg, long timeNs) {
        synchronized (this) { if (mClosed || mOut + mQueue.size() >= mMax) { Droid.log("camera: photo dropped, the app holds every image of its reader"); return; } }
        LabImage i = new LabImage(jpeg, timeNs); i.mJpeg = true;
        enqueue(i);
    }
    private void enqueue(LabImage img) {
        final OnImageAvailableListener l; Handler h; Executor e;
        synchronized (this) {
            if (mClosed) return;
            mQueue.add(img);
            l = mListener; h = mHandler; e = mExecutor;
        }
        if (l == null) return;
        Runnable r = new Runnable() { public void run() {
            int n; synchronized (ImageReader.this) { n = mQueue.size(); if (mClosed || mListener != l) return; }
            for (int i = 0; i < n; i++) {
                synchronized (ImageReader.this) { if (mQueue.isEmpty() || mClosed) return; }
                l.onImageAvailable(ImageReader.this);
            }
        } };
        if (e != null) e.execute(r); else h.post(r);
    }
    private void recycle(LabImage i) {
        if (!i.mJpeg && mFree.size() < mMax + 2) mFree.add(i.mData);
        if (i.mDirect != null && mFreeD.size() < mMax + 2) { mFreeD.add(i.mDirect); i.mDirect = null; }
    }
    private final java.util.ArrayList<ByteBuffer> mFreeD = new java.util.ArrayList<ByteBuffer>();

    final class LabImage extends Image {
        final byte[] mData; final long mTs; boolean mJpeg, mOpen; Plane[] mPlanes; long mTime;
        LabImage(byte[] data, long ts) { mData = data; mTs = ts; mTime = ts; }
        public int getFormat() { return mFormat; }
        public int getWidth() { return mW; }
        public int getHeight() { return mH; }
        public long getTimestamp() { return mTime; }
        public void setTimestamp(long t) { mTime = t; }
        public Plane[] getPlanes() {
            if (mPlanes != null) return mPlanes;
            if (mJpeg) return mPlanes = new Plane[] { new P(ByteBuffer.wrap(mData), 0, 0) };
            int w = mW & ~1, h = mH & ~1, ys = w * h, uv = ys / 2;
            // direct buffers, as on Android: native scanners (zxing-cpp in BinaryEye, Dec 16) read the planes through
            // GetDirectBufferAddress, which gives null for a wrapped array, and then read address 0 + offset
            synchronized (ImageReader.this) {
                for (int i = mFreeD.size() - 1; i >= 0 && mDirect == null; i--) if (mFreeD.get(i).capacity() == mData.length) mDirect = mFreeD.remove(i);
            }
            if (mDirect == null) mDirect = ByteBuffer.allocateDirect(mData.length);
            mDirect.clear(); mDirect.put(mData); mDirect.clear();
            return mPlanes = new Plane[] { new P(part(0, ys), w, 1), new P(part(ys + 1, uv - 1), w, 2), new P(part(ys, uv - 1), w, 2) };
        }
        ByteBuffer mDirect;
        private ByteBuffer part(int at, int n) {
            ByteBuffer d = mDirect.duplicate(); d.position(at); d.limit(at + n); return d.slice();
        }
        public void close() {
            synchronized (ImageReader.this) { if (!mOpen) return; mOpen = false; mOut--; recycle(this); }
        }
    }
    static final class P extends Image.Plane {
        final ByteBuffer b; final int row, px;
        P(ByteBuffer b, int row, int px) { this.b = b; this.row = row; this.px = px; }
        public int getRowStride() { return row; }
        public int getPixelStride() { return px; }
        public ByteBuffer getBuffer() { return b; }
    }
}
