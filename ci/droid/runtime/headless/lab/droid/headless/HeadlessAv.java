package lab.droid.headless;

import java.util.Map;
import java.util.WeakHashMap;

import lab.droid.Av;
import lab.droid.Droid;
import lab.droid.NView;
import lab.droid.TestPattern;
import lab.droid.VideoStream;

/** Video and camera on the Linux bench: nothing is seen, but frames are counted and logged, decoders parse the real stream, and two test-pattern cameras give moving frames. */
final class HeadlessAv implements Av {
    static final class HSink implements Sink {
        volatile int w, h; volatile long frames; final String name;
        HSink(String name) { this.name = name; }
        public void setContentSize(int w, int h) { if (w != this.w || h != this.h) Droid.log("av: " + name + " shows " + w + "x" + h); this.w = w; this.h = h; }
        public void clear() { w = h = 0; }
        public long frames() { return frames; }
        void shown() { long n = ++frames; if (n == 1 || n == 30 || n == 300 || n == 3000) Droid.log("av: " + name + " showed " + n + " frames"); }
    }
    private final Map<NView, HSink> sinks = new WeakHashMap<NView, HSink>();
    public synchronized Sink sink(NView v) { HSink s = sinks.get(v); if (s == null) sinks.put(v, s = new HSink("surface " + sinks.size())); return s; }

    public boolean canDecodeVideo(String mime) { return "video/avc".equals(mime) || "video/hevc".equals(mime); }
    public VideoDecoder openVideoDecoder(final String mime, byte[][] csd, Sink sink) {
        if (!canDecodeVideo(mime)) return null;
        Droid.log("av: video decoder " + mime);
        final HSink[] to = { (HSink) sink };
        return new VideoStream(mime, csd) {
            int n;
            protected void onFormat() { int[] s = size(); Droid.log("av: " + mime + " stream " + (s == null ? "?" : s[0] + "x" + s[1])); if (s != null && to[0] != null) to[0].setContentSize(s[0], s[1]); }
            protected void onSample(byte[] sample, long ptsUs, boolean key) { if (++n == 1 || n == 100) Droid.log("av: decoded " + n + " samples" + (key ? " (key)" : "")); }
            public void show(long ptsUs) { if (to[0] != null) to[0].shown(); }
            public void flush() {}
            public void setSink(Sink s) { to[0] = (HSink) s; int[] z = size(); if (s != null && z != null) s.setContentSize(z[0], z[1]); }
            public void release() {}
        };
    }

    private final CameraInfo[] cams;
    HeadlessAv() {
        CameraInfo back = new CameraInfo(); back.id = "0"; back.testPattern = true; back.flash = true; back.maxZoom = 4;
        CameraInfo front = new CameraInfo(); front.id = "1"; front.front = true; front.orientation = 270; front.testPattern = true;
        cams = new CameraInfo[] { back, front };
    }
    /** the bench can't encode H.264: it counts the frames it would write and leaves a note in the file */
    /** the bench has no video decoder: a test-pattern picture the video's size stands in for the frame */
    public byte[] videoFrame(String path, long timeUs, int maxW, int maxH) {
        int w = 320, h = 240;
        try {
            for (lab.droid.Demux.Track t : lab.droid.Demux.open(lab.droid.Demux.file(new java.io.File(path), 0, -1)))
                if (t.format.containsKey(android.media.MediaFormat.KEY_WIDTH)) { w = t.format.getInteger(android.media.MediaFormat.KEY_WIDTH); h = t.format.getInteger(android.media.MediaFormat.KEY_HEIGHT); break; }
        } catch (Throwable e) { return null; }
        if (maxW > 0 && maxH > 0 && (w > maxW || h > maxH)) { float k = Math.min(maxW / (float) w, maxH / (float) h); w = Math.max(2, Math.round(w * k)); h = Math.max(2, Math.round(h * k)); }
        try {
            java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(w, h, java.awt.image.BufferedImage.TYPE_INT_RGB);
            img.setRGB(0, 0, w, h, lab.droid.TestPattern.argb(w, h, timeUs * 1000), 0, w);
            java.io.ByteArrayOutputStream o = new java.io.ByteArrayOutputStream();
            javax.imageio.ImageIO.write(img, "jpg", o);
            Droid.log("av: video frame " + w + "x" + h + " at " + timeUs / 1000 + " ms (bench test pattern)");
            return o.toByteArray();
        } catch (Throwable e) { return null; }
    }
    public VideoWriter openVideoWriter(final String path, final int fps, final int bitRate, final boolean sound, final int rotation) {
        Droid.log("av: video writer " + path + " " + fps + " fps" + (sound ? " with sound" : "") + ", turned " + rotation);
        return new VideoWriter() {
            int n, w, h; long first = -1, last; boolean paused;
            public synchronized void frame(Frame f) { if (paused) return; if (n++ == 0) { w = f.width; h = f.height; first = System.nanoTime(); Droid.log("av: recording " + w + "x" + h); } last = System.nanoTime(); }
            public synchronized void pause() { paused = true; }
            public synchronized void resume() { paused = false; }
            public void finish(Failure done) {
                String note; synchronized (this) { note = "bench video: " + n + " frames " + w + "x" + h + " over " + (first < 0 ? 0 : (last - first) / 1000000) + " ms\n"; }
                try (java.io.FileOutputStream o = new java.io.FileOutputStream(path)) { o.write(note.getBytes("UTF-8")); } catch (java.io.IOException e) { done.failed(e.toString()); return; }
                Droid.log("av: " + note.trim());
                done.failed(null);
            }
            public void release() {}
        };
    }
    public CameraInfo[] cameras() { return cams; }
    public Camera openCamera(final String id, Runnable opened, Failure failed) {
        if (!"0".equals(id) && !"1".equals(id)) { failed.failed("no camera " + id); return null; }
        Droid.log("av: camera " + id + " opened (test pattern)");
        Droid.be.post(opened, 0);
        return new TestPattern.Camera() {
            protected void preview(Sink s, long tNs) { if (s instanceof HSink) ((HSink) s).shown(); }
            public void takePicture(final Jpeg done, final Failure failed) {
                final int[] ps = photoSize(); final int w = ps[0], h = ps[1];
                new Thread(new Runnable() { public void run() {
                    try {
                        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(w, h, java.awt.image.BufferedImage.TYPE_INT_RGB);
                        img.setRGB(0, 0, w, h, TestPattern.argb(w, h, System.nanoTime()), 0, w);
                        java.io.ByteArrayOutputStream o = new java.io.ByteArrayOutputStream();
                        javax.imageio.ImageIO.write(img, "jpg", o);
                        Droid.log("av: camera " + id + " photo " + w + "x" + h + ", " + o.size() + " bytes");
                        done.taken(o.toByteArray(), w, h);
                    } catch (Throwable t) { failed.failed(String.valueOf(t)); }
                } }, "lab-photo").start();
            }
        };
    }
}
