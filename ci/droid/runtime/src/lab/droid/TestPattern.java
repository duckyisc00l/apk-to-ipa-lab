package lab.droid;

import java.nio.ByteBuffer;

/**
 * The moving picture that stands in for a camera where there is none (iPhone Simulator, Linux test bench): colour bars
 * with a white square sliding across, so apps that scan, preview or photograph get real changing frames.
 */
public final class TestPattern {
    private TestPattern() {}
    private static final int[] BARS = { 0xFFC0C0C0, 0xFFC0C000, 0xFF00C0C0, 0xFF00C000, 0xFFC000C0, 0xFFC00000, 0xFF0000C0, 0xFF202020 };

    /** a frame with NV12-style buffers (Y plane, then U and V interleaved; v starts one byte after u) */
    public static Av.Frame newFrame(int w, int h) {
        w &= ~1; h &= ~1;
        Av.Frame f = new Av.Frame();
        f.width = w; f.height = h; f.yRow = w; f.uvRow = w; f.uvPixel = 2;
        f.y = ByteBuffer.allocateDirect(w * h);
        ByteBuffer uv = ByteBuffer.allocateDirect(w * h / 2);
        f.u = uv.duplicate(); f.u.limit(w * h / 2 - 1);
        f.v = uv.duplicate(); f.v.position(1); f.v = f.v.slice();
        return f;
    }
    static int sq(int w, int h, long tNs) { int s = Math.max(8, h / 4); int span = Math.max(1, w - s); int x = (int) ((tNs / 8000000L) % (2L * span)); return x > span ? 2 * span - x : x; }

    public static void fill(Av.Frame f, long tNs) {
        int w = f.width, h = f.height, s = Math.max(8, h / 4), sx = sq(w, h, tNs), sy = (h - s) / 2;
        ByteBuffer y = f.y.duplicate(); y.clear();
        byte[] row = new byte[w];
        for (int j = 0; j < h; j++) {
            for (int i = 0; i < w; i++) {
                boolean in = j >= sy && j < sy + s && i >= sx && i < sx + s;
                row[i] = (byte) (in ? 235 : luma(BARS[i * 8 / w]));
            }
            y.put(row);
        }
        ByteBuffer uv = f.u.duplicate(); uv.clear();
        byte[] urow = new byte[w];
        for (int j = 0; j < h / 2; j++) {
            for (int i = 0; i < w; i += 2) {
                boolean in = j * 2 >= sy && j * 2 < sy + s && i >= sx && i < sx + s;
                int c = BARS[i * 8 / w];
                urow[i] = (byte) (in ? 128 : cb(c)); urow[i + 1] = (byte) (in ? 128 : cr(c));
            }
            uv.put(urow, 0, Math.min(w, uv.remaining()));
        }
        f.timeNs = tNs;
    }
    /** the same picture as ARGB pixels (previews, photos) */
    public static int[] argb(int w, int h, long tNs) {
        int[] p = new int[w * h]; int s = Math.max(8, h / 4), sx = sq(w, h, tNs), sy = (h - s) / 2;
        for (int j = 0; j < h; j++) for (int i = 0; i < w; i++) p[j * w + i] = j >= sy && j < sy + s && i >= sx && i < sx + s ? 0xFFFFFFFF : BARS[i * 8 / w];
        return p;
    }
    static int luma(int c) { int r = (c >> 16) & 255, g = (c >> 8) & 255, b = c & 255; return 16 + ((66 * r + 129 * g + 25 * b + 128) >> 8); }
    static int cb(int c) { int r = (c >> 16) & 255, g = (c >> 8) & 255, b = c & 255; return 128 + ((-38 * r - 74 * g + 112 * b + 128) >> 8); }
    static int cr(int c) { int r = (c >> 16) & 255, g = (c >> 8) & 255, b = c & 255; return 128 + ((112 * r - 94 * g - 18 * b + 128) >> 8); }

    /** a camera made of the test pattern: frames on its own thread at about 30 per second */
    public abstract static class Camera implements Av.Camera {
        private Thread mThread; private volatile boolean mRun; private volatile Av.Sink[] mPreviews = new Av.Sink[0];
        private volatile Av.Frames mFrames; private int mW = 640, mH = 480; protected volatile float zoom = 1;
        public synchronized void start(Av.Sink[] previews, int fw, int fh, Av.Frames frames) {
            mPreviews = previews == null ? new Av.Sink[0] : previews; mFrames = frames;
            if (fw > 0 && fh > 0) { mW = Math.min(fw, 1920); mH = Math.min(fh, 1080); }
            for (Av.Sink s : mPreviews) s.setContentSize(mW, mH);
            if (mRun) return;
            mRun = true;
            mThread = new Thread(new Runnable() { public void run() { loop(); } }, "lab-test-camera");
            mThread.setDaemon(true); mThread.start();
        }
        private void loop() {
            Av.Frame f = null; long t0 = System.nanoTime(), n = 0;
            while (mRun) {
                long now = System.nanoTime();
                Av.Frames fr = mFrames;
                if (fr != null) {
                    if (f == null || f.width != (mW & ~1) || f.height != (mH & ~1)) f = newFrame(mW, mH);
                    fill(f, now); try { fr.frame(f); } catch (Throwable t) { Droid.log("test camera: " + t); }
                }
                for (Av.Sink s : mPreviews) preview(s, now);
                n++;
                long next = t0 + n * 33333333L, wait = (next - System.nanoTime()) / 1000000L;
                if (wait > 0) try { Thread.sleep(wait); } catch (InterruptedException e) { break; }
            }
        }
        /** show the pattern in a preview sink (each platform its own way) */
        protected abstract void preview(Av.Sink s, long tNs);
        protected int width() { return mW; }
        protected int height() { return mH; }
        public synchronized void stop() { mRun = false; mFrames = null; if (mThread != null) mThread.interrupt(); mThread = null; }
        public void setTorch(boolean on) {}
        public void setPhotoFlash(int mode) {}
        public void setPhotoRotation(int degrees) {}
        protected volatile int photoW, photoH;
        public void setPhotoSize(int w, int h) { photoW = Math.min(w, 4032); photoH = Math.min(h, 3024); }
        /** {w, h} of a photo: the size asked for, else the frame size */
        protected int[] photoSize() { return photoW > 0 && photoH > 0 ? new int[] { photoW, photoH } : new int[] { width(), height() }; }
        public void setZoom(float r) { zoom = r; }
        public void focus(float x, float y) {}
        public void close() { stop(); for (Av.Sink s : mPreviews) s.clear(); mPreviews = new Av.Sink[0]; }
    }
}
