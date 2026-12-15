package lab.droid.ios;

import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import lab.droid.Av;
import lab.droid.Droid;
import lab.droid.NView;
import lab.droid.TestPattern;
import lab.droid.VideoStream;
import org.robovm.apple.avfoundation.*;
import org.robovm.apple.coreanimation.CALayer;
import org.robovm.apple.coreanimation.CATransaction;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.corefoundation.CFString;
import org.robovm.apple.coremedia.*;
import org.robovm.apple.corevideo.CVPixelBuffer;
import org.robovm.apple.corevideo.CVPixelBufferLockFlags;
import org.robovm.apple.corevideo.CVPixelFormatType;
import org.robovm.apple.dispatch.DispatchQueue;
import org.robovm.apple.foundation.*;
import org.robovm.apple.uikit.*;
import org.robovm.objc.block.VoidBooleanBlock;
import org.robovm.rt.VM;
import org.robovm.rt.bro.ptr.BytePtr;
import org.robovm.rt.bro.ptr.VoidPtr;

/**
 * Video and camera on iPhone with AVFoundation. A SurfaceView or TextureView holds one host UIView under its painting;
 * whatever shows video in it (an AVPlayerLayer for MediaPlayer, an AVSampleBufferDisplayLayer fed by MediaCodec, a camera
 * preview layer) is a layer in that host, kept to its bounds. Apple decodes H.264 and HEVC in hardware, so frames cost the
 * app's threads almost nothing.
 */
final class IosAv implements Av {
    static void main(Runnable r) { if (NSThread.getCurrentThread().isMainThread()) r.run(); else DispatchQueue.getMainQueue().async(r); }

    /** keeps every layer in it the size of the view */
    static final class Host extends UIView {
        Host(CGRect r) { super(r); }
        @Override public void layoutSubviews() {
            super.layoutSubviews();
            CATransaction.begin(); CATransaction.setDisablesActions(true);
            NSArray<CALayer> ls = getLayer().getSublayers();
            if (ls != null) for (CALayer l : ls) l.setFrame(getBounds());
            CATransaction.commit();
        }
    }

    static final class ISink implements Sink {
        final INode n; Host host; final List<CALayer> layers = new ArrayList<CALayer>();
        volatile long frames; volatile int cw, ch;
        ISink(INode n) { this.n = n; }
        private void ensureHost() {
            if (host != null) return;
            host = new Host(n.real().getBounds());
            host.setAutoresizingMask(UIViewAutoresizing.FlexibleWidth.set(UIViewAutoresizing.FlexibleHeight));
            host.setUserInteractionEnabled(false);
            host.setBackgroundColor(UIColor.black());
            n.real().insertSubview(host, 0);
        }
        /** show this layer (on top of the ones already there) */
        void put(final CALayer l) { main(new Runnable() { public void run() {
            ensureHost(); if (layers.contains(l)) return;
            CATransaction.begin(); CATransaction.setDisablesActions(true);
            l.setFrame(host.getBounds()); host.getLayer().addSublayer(l); layers.add(l);
            CATransaction.commit();
        } }); }
        void remove(final CALayer l) { main(new Runnable() { public void run() { if (layers.remove(l)) l.removeFromSuperlayer(); if (layers.isEmpty() && host != null) { host.removeFromSuperview(); host = null; } } }); }
        public void setContentSize(int w, int h) { cw = w; ch = h; }
        public void clear() { main(new Runnable() { public void run() { for (CALayer l : layers) l.removeFromSuperlayer(); layers.clear(); if (host != null) { host.removeFromSuperview(); host = null; } } }); }
        public long frames() { return frames; }
        void shown() { long f = ++frames; if (f == 1 || f == 300 || f == 3000) Droid.log("av: surface showed " + f + " frames"); }
    }
    private final Map<NView, ISink> sinks = new WeakHashMap<NView, ISink>();
    public synchronized Sink sink(NView v) { ISink s = sinks.get(v); if (s == null) sinks.put(v, s = new ISink((INode) v)); return s; }

    // ---- MediaCodec video: compressed frames into an AVSampleBufferDisplayLayer, shown when the app releases them ----
    public boolean canDecodeVideo(String mime) { return "video/avc".equals(mime) || "video/hevc".equals(mime); }
    public VideoDecoder openVideoDecoder(String mime, byte[][] csd, Sink sink) {
        if (!canDecodeVideo(mime)) return null;
        try { return new Decoder(mime, csd, (ISink) sink); }
        catch (Throwable t) { Droid.log("av: no video decoder: " + t); return null; }
    }
    static final class Decoder extends VideoStream {
        final AVSampleBufferDisplayLayer layer = new AVSampleBufferDisplayLayer();
        final CMTimebase clock; CMVideoFormatDescription fmt; ISink sink;
        final ArrayDeque<CMSampleBuffer> pending = new ArrayDeque<CMSampleBuffer>(); boolean waiting, released, failedLogged;
        long queued; long t0 = System.nanoTime(); boolean firstShown;
        Decoder(String mime, byte[][] csd, ISink s) throws Exception {
            super(mime, csd);
            layer.setVideoGravity(AVLayerVideoGravity.ResizeAspect);
            clock = CMTimebase.create(CMClock.getHostTimeClock());
            clock.setRate(0); clock.setTime(CMTime.create(-1000000L, 1000000));
            layer.setControlTimebase(clock);
            setSink(s);
            if (sps.size() > 0) onFormat();
        }
        protected void onFormat() {
            try {
                byte[] box = hevc ? hvcC() : avcC(); int[] sz = size();
                if (box == null || sz == null) return;
                NSMutableDictionary<NSString, NSObject> atoms = new NSMutableDictionary<NSString, NSObject>();
                atoms.put(new NSString(hevc ? "hvcC" : "avcC"), new NSData(box));
                CMVideoFormatDescriptionExtension ext = new CMVideoFormatDescriptionExtension();
                ext.set(new CFString("SampleDescriptionExtensionAtoms"), atoms);
                fmt = CMVideoFormatDescription.create(hevc ? CMVideoCodecType.HEVC : CMVideoCodecType.H264, sz[0], sz[1], ext);
                if (sink != null) sink.setContentSize(sz[0], sz[1]);
                Droid.log("av: " + (hevc ? "HEVC" : "H.264") + " video " + sz[0] + "x" + sz[1]);
            } catch (Throwable t) { Droid.log("av: video format: " + t); fmt = null; }
        }
        protected void onSample(byte[] data, long ptsUs, boolean key) {
            if (fmt == null || released) return;
            try {
                int len = data.length;
                if (len == 0) return;   // an empty buffer (end of stream): nothing to show
                CMBlockBuffer bb = CMBlockBuffer.create((VoidPtr) null, len, null, null, 0, len, CMBlockBufferFlags.AssureMemoryNow);
                BytePtr p = bb.accessDataBytes(0, len, null);
                VM.newDirectByteBuffer(p.getHandle(), len).put(data, 0, len);
                CMSampleTimingInfo ti = new CMSampleTimingInfo(CMTime.Invalid(), CMTime.create(ptsUs, 1000000), CMTime.Invalid());
                CMSampleBuffer sb = CMSampleBuffer.create(bb, true, null, fmt, 1, new CMSampleTimingInfo[] { ti }, new long[] { len });
                pending.add(sb); queued++;
                drain();
            } catch (Throwable t) { if (!failedLogged) { failedLogged = true; Droid.log("av: video sample: " + t); } }
        }
        private synchronized void drain() {
            if (released) return;
            if (layer.getStatus() == AVQueuedSampleBufferRenderingStatus.Failed) {
                if (!failedLogged) { failedLogged = true; NSError e = layer.getError(); Droid.log("av: video decoding failed: " + (e == null ? "?" : e.getLocalizedDescription())); }
                layer.flush();   // try again from the next key frame
            }
            while (!pending.isEmpty() && layer.isReadyForMoreMediaData()) layer.enqueueSampleBuffer(pending.poll());
            if (!pending.isEmpty() && !waiting) {
                waiting = true;
                layer.requestMediaDataWhenReadyOnQueue(DispatchQueue.getGlobalQueue(DispatchQueue.PRIORITY_DEFAULT, 0), new Runnable() { public void run() {
                    synchronized (Decoder.this) { waiting = false; layer.stopRequestingMediaData(); }
                    drain();
                } });
            }
        }
        public void show(long ptsUs) {
            try { clock.setTime(CMTime.create(ptsUs, 1000000)); } catch (Throwable t) {}
            if (!firstShown) { firstShown = true; Droid.log("av: first video frame " + (System.nanoTime() - t0) / 1000000 + " ms after the decoder opened"); }
            if (sink != null) sink.shown();
        }
        public synchronized void flush() { pending.clear(); layer.flush(); }
        public synchronized void setSink(Sink s) {
            if (sink == s) return;
            if (sink != null) sink.remove(layer);
            sink = (ISink) s;
            if (sink != null) { sink.put(layer); int[] z = size(); if (z != null) sink.setContentSize(z[0], z[1]); }
        }
        public synchronized void release() {
            if (released) return; released = true; pending.clear();
            final ISink s = sink; sink = null;
            main(new Runnable() { public void run() { layer.flushAndRemoveImage(); if (s != null) s.remove(layer); } });
        }
    }

    // ---- cameras ----
    private CameraInfo[] cams;
    private static AVCaptureDevice device(boolean front) {
        try { return AVCaptureDevice.getDefaultDevice("AVCaptureDeviceTypeBuiltInWideAngleCamera", AVMediaType.Video, front ? AVCaptureDevicePosition.Front : AVCaptureDevicePosition.Back); }
        catch (Throwable t) { return null; }
    }
    public synchronized CameraInfo[] cameras() {
        if (cams != null) return cams;
        List<CameraInfo> l = new ArrayList<CameraInfo>();
        AVCaptureDevice b = device(false), f = device(true);
        if (b == null && f == null) {   // the Simulator: two test-pattern cameras so apps still get a picture
            CameraInfo back = new CameraInfo(); back.id = "0"; back.testPattern = true; back.maxZoom = 4; l.add(back);
            CameraInfo front = new CameraInfo(); front.id = "1"; front.front = true; front.orientation = 270; front.testPattern = true; l.add(front);
        } else {
            if (b != null) { CameraInfo c = new CameraInfo(); c.id = "0"; c.flash = b.hasTorch(); c.maxZoom = (float) Math.min(10, b.getMaxAvailableVideoZoomFactor()); l.add(c); }
            if (f != null) { CameraInfo c = new CameraInfo(); c.id = "1"; c.front = true; c.orientation = 270; l.add(c); }
        }
        return cams = l.toArray(new CameraInfo[0]);
    }
    private CameraInfo info(String id) { for (CameraInfo c : cameras()) if (c.id.equals(id)) return c; return null; }

    public Camera openCamera(final String id, final Runnable opened, final Failure failed) {
        final CameraInfo ci = info(id);
        if (ci == null) { failed.failed("no camera " + id); return null; }
        if (ci.testPattern) { Droid.log("av: camera " + id + " opened (test pattern, no camera here)"); Droid.be.post(opened, 0); return new PatternCamera(); }
        final RealCamera cam = new RealCamera(ci);
        AVAuthorizationStatus st = AVCaptureDevice.getAuthorizationStatusForMediaType(AVMediaType.Video);
        if (st == AVAuthorizationStatus.Authorized) { cam.open(opened, failed); return cam; }
        if (st != AVAuthorizationStatus.NotDetermined) { Droid.be.post(new Runnable() { public void run() { failed.failed("camera access is off for this app in Settings"); } }, 0); return cam; }
        AVCaptureDevice.requestAccessForMediaType(AVMediaType.Video, new VoidBooleanBlock() { public void invoke(final boolean ok) {
            Droid.be.post(new Runnable() { public void run() { if (ok) cam.open(opened, failed); else failed.failed("camera access refused"); } }, 0);
        } });
        return cam;
    }

    /** the test pattern shown in a layer, as images about 30 times a second */
    /** a still from a video through AVAssetImageGenerator, upright as the video's track says */
    public byte[] videoFrame(String path, long timeUs, int maxW, int maxH) {
        try {
            NSURL u = path.startsWith("http:") || path.startsWith("https:") ? new NSURL(path) : new NSURL(new File(path));
            AVAssetImageGenerator g = new AVAssetImageGenerator(new AVURLAsset(u, null));
            g.setAppliesPreferredTrackTransform(true);
            if (maxW > 0 && maxH > 0) g.setMaximumSize(new CGSize(maxW, maxH));
            CMTime tol = CMTime.create(0.5, 600);
            g.setRequestedTimeToleranceBefore(tol); g.setRequestedTimeToleranceAfter(tol);
            org.robovm.apple.coregraphics.CGImage img = g.getCGImageAtTime(CMTime.create(Math.max(0, timeUs) / 1e6, 600), null);
            if (img == null) return null;
            NSData d = new UIImage(img).toJPEGData(0.9);
            return d == null ? null : d.getBytes();
        } catch (Throwable t) { Droid.log("av: video frame: " + t); return null; }
    }
    public VideoWriter openVideoWriter(String path, int fps, int bitRate, boolean sound, int rotation) { return new IWriter(path, fps, bitRate, sound, rotation); }

    /**
     * Video recording: frames go through AVAssetWriter (H.264 in MP4, the size of the first frame) while AVAudioRecorder
     * records the microphone beside it; on finish the two are put together without re-encoding (passthrough export).
     */
    static final class IWriter implements VideoWriter {
        final File out, video, sound; final int fps, bitRate, rotation;
        // the microphone is made ready beside the app (it can take seconds, and the audio session may need the main
        // thread), so nothing here ever waits for it: it starts when it is ready, and its sound is placed where it began
        IosAudio.IRecorder mic; boolean micReady, micWanted, micStarted; long micAt = -1;
        IosAudio.IRecorder mic() { return micReady ? mic : null; }
        private void micStart() {   // with the lock held
            if (!micReady || micStarted || !micWanted || finished || failed) return;
            if (mic == null) return;
            if (mic.start()) { micStarted = true; micAt = System.nanoTime(); if (paused) mic.pause(); }
            else Droid.log("av: microphone did not start; video without sound");
        }
        AVAssetWriter w; AVAssetWriterInput in; AVAssetWriterInputPixelBufferAdaptor ad;
        long t0 = -1, pausedAt = -1, pausedTotal, lastPts = -1; int frames, dropped; boolean paused, failed, finished;
        IWriter(String path, int fps, int bitRate, boolean withSound, int rotation) {
            out = new File(path); this.fps = fps > 0 ? fps : 30; this.bitRate = bitRate; this.rotation = rotation;
            video = withSound ? new File(out.getParentFile(), out.getName() + ".video.mp4") : out;
            sound = withSound ? new File(out.getParentFile(), out.getName() + ".sound.m4a") : null;
            if (withSound) {
                sound.delete();
                Thread prep = new Thread(new Runnable() { public void run() {
                    IosAudio.IRecorder m = null; long t = System.nanoTime();
                    try { m = new IosAudio.IRecorder(sound.getAbsolutePath(), 44100, 1, 128000); }
                    catch (Throwable e) { Droid.log("av: video sound: " + e); }
                    synchronized (IWriter.this) {
                        mic = m; micReady = true;
                        if (finished && m != null) { m.release(); mic = null; Droid.log("av: the microphone was ready only after the recording ended (" + (System.nanoTime() - t) / 1000000 + " ms); video without sound"); return; }
                        micStart();
                    }
                } }, "lab-video-mic");
                prep.setDaemon(true); prep.start();
            }
        }
        private boolean setup(int width, int height) {
            video.delete(); out.delete();
            try { w = new AVAssetWriter(new NSURL(video), AVFileType.MPEG4.value().toString()); }
            catch (NSErrorException e) { Droid.log("av: video writer: " + e.getError()); return false; }
            AVVideoSettings vs = new AVVideoSettings().setCodec(AVVideoCodecType.AVVideoCodecTypeH264).setWidth(width).setHeight(height);
            AVVideoCompressionSettings cs = new AVVideoCompressionSettings().setAverageBitRate(bitRate > 0 ? bitRate : width * height * 6).setMaxKeyFrameInterval(fps);
            vs.set(new NSString("AVVideoCompressionPropertiesKey"), cs.getDictionary());
            in = new AVAssetWriterInput(AVMediaType.Video, vs);
            in.setExpectsMediaDataInRealTime(true);
            if (rotation % 360 != 0) in.setTransform(CGAffineTransform.createRotation(rotation * Math.PI / 180));
            ad = new AVAssetWriterInputPixelBufferAdaptor(in, new org.robovm.apple.corevideo.CVPixelBufferAttributes()
                .setPixelFormatType(CVPixelFormatType._420YpCbCr8BiPlanarFullRange).setWidth(width).setHeight(height));
            if (!w.canAddInput(in)) { Droid.log("av: video writer refused " + width + "x" + height); return false; }
            w.addInput(in);
            if (!w.startWriting()) { Droid.log("av: video writer: " + w.getError()); return false; }
            w.startSession(CMTime.Zero());
            Droid.log("av: recording " + width + "x" + height + " at " + fps + " fps" + (sound != null ? " with sound" : ""));
            return true;
        }
        public synchronized void frame(Frame f) {
            if (failed || finished || paused) return;
            int width = f.width & ~1, height = f.height & ~1;
            if (w == null && !(failed = !setup(width, height))) { t0 = System.nanoTime(); micWanted = sound != null; micStart(); }
            if (failed) return;
            long pts = System.nanoTime() - t0 - pausedTotal;
            if (pts <= lastPts) return;
            if (!in.isReadyForMoreMediaData()) { dropped++; return; }
            org.robovm.apple.corevideo.CVPixelBufferPool pool = ad.getPixelBufferPool();
            CVPixelBuffer pb = pool != null ? pool.createPixelBuffer() : CVPixelBuffer.create(width, height, CVPixelFormatType._420YpCbCr8BiPlanarFullRange, null);
            if (pb == null) { dropped++; return; }
            pb.lockBaseAddress(new CVPixelBufferLockFlags(0));
            try {
                int yr = (int) pb.getBytesPerRowOfPlane(0), uvr = (int) pb.getBytesPerRowOfPlane(1);
                long ya = addr(f.y), ua = addr(f.u), va = addr(f.v);
                if (ya != 0 && ua != 0 && f.uvPixel == 2 && va == ua + 1) {   // NV12 in, NV12 out: copy whole rows natively
                    long dya = pb.getBaseAddressOfPlane(0).getHandle(), duva = pb.getBaseAddressOfPlane(1).getHandle();
                    if (yr == f.yRow) VM.memcpy(dya, ya, (long) yr * height); else for (int r = 0; r < height; r++) VM.memcpy(dya + (long) r * yr, ya + (long) r * f.yRow, width);
                    if (uvr == f.uvRow) VM.memcpy(duva, ua, (long) uvr * (height / 2)); else for (int r = 0; r < height / 2; r++) VM.memcpy(duva + (long) r * uvr, ua + (long) r * f.uvRow, width);
                } else {
                ByteBuffer dy = VM.newDirectByteBuffer(pb.getBaseAddressOfPlane(0).getHandle(), (long) yr * height);
                ByteBuffer duv = VM.newDirectByteBuffer(pb.getBaseAddressOfPlane(1).getHandle(), (long) uvr * (height / 2));
                ByteBuffer sy = f.y.duplicate();
                for (int r = 0; r < height; r++) {
                    sy.limit(Math.min(sy.capacity(), r * f.yRow + width)); sy.position(r * f.yRow);
                    dy.position(r * yr); dy.put(sy);
                }
                ByteBuffer su = f.u, sv = f.v;
                byte[] row = new byte[width];
                for (int r = 0; r < height / 2; r++) {
                    int base = r * f.uvRow;
                    for (int x = 0, o = 0; x < width / 2; x++, o += 2) { int k = base + x * f.uvPixel; row[o] = su.get(k); row[o + 1] = sv.get(k); }
                    duv.position(r * uvr); duv.put(row, 0, width);
                }
                }
            } catch (Throwable t) { Droid.log("av: video frame: " + t); }
            finally { pb.unlockBaseAddress(new CVPixelBufferLockFlags(0)); }
            if (ad.appendPixelBuffer(pb, CMTime.create(pts / 1e9, 600))) { frames++; lastPts = pts; }
            else { Droid.log("av: video writer: " + w.getError()); failed = true; }
        }
        /** where a direct buffer's first byte is, or 0 */
        private static long addr(ByteBuffer b) {
            if (b == null || !b.isDirect()) return 0;
            try { ByteBuffer d = b.duplicate(); d.clear(); return org.robovm.rt.bro.BufferMarshalers.BufferMarshaler.getBufferAddress(d); } catch (Throwable t) { return 0; }
        }
        public synchronized void pause() { if (!paused) { paused = true; pausedAt = System.nanoTime(); if (micStarted) mic.pause(); } }
        public synchronized void resume() { if (paused) { paused = false; if (t0 >= 0) pausedTotal += System.nanoTime() - pausedAt; if (micStarted) mic.resume(); } }
        public void finish(final Failure done) {
            synchronized (this) {
                if (finished) return;
                finished = true;
                if (micStarted) mic.stop(); else if (micReady && mic != null) { mic.release(); mic = null; }
                if (w == null) { done.failed("no camera frames were recorded"); return; }
                in.markAsFinished();
            }
            final long secs = (lastPts < 0 ? 0 : lastPts) / 1000000;
            w.finishWriting(new Runnable() { public void run() {
                if (w.getStatus() != AVAssetWriterStatus.Completed) { done.failed("video writer: " + w.getError()); return; }
                Droid.log("av: recorded " + frames + " frames in " + secs + " ms" + (dropped > 0 ? ", " + dropped + " dropped while the encoder was busy" : ""));
                if (sound == null || !micStarted || !sound.isFile()) { if (sound != null) { sound.delete(); video.renameTo(out); } done.failed(null); return; }
                // The picture is complete now, so stop() can return at once with a playable file; the sound is put in
                // afterwards and swapped in only if the app has left the file where it was.
                out.delete(); video.renameTo(out);
                final long len = out.length(), mod = out.lastModified();
                done.failed(null);
                merge(len, mod);
            }});
        }
        private void merge(final long len0, final long mod0) {
            final File tmp = new File(out.getPath() + ".lab-sound.mp4");
            final long m0 = System.nanoTime();
            try {
                tmp.delete();
                AVURLAsset va = new AVURLAsset(new NSURL(out), null), aa = new AVURLAsset(new NSURL(sound), null);
                AVMutableComposition comp = new AVMutableComposition();
                AVAssetTrack vt = va.getTracksWithType(AVMediaType.Video).first();
                CMTime len = va.getDuration();
                AVMutableCompositionTrack cv = comp.addMutableTrack(AVMediaType.Video, 0);
                cv.insertTimeRange(new CMTimeRange(CMTime.Zero(), len), vt, CMTime.Zero());
                cv.setPreferredTransform(vt.getPreferredTransform());
                NSArray<AVAssetTrack> at = aa.getTracksWithType(AVMediaType.Audio);
                if (at.size() > 0) {
                    CMTime alen = aa.getDuration();
                    AVMutableCompositionTrack ca = comp.addMutableTrack(AVMediaType.Audio, 0);
                    double lag = Math.max(0, Math.min(len.getSeconds(), (micAt - t0) / 1e9));   // the microphone started this late
                    double room = len.getSeconds() - lag, take = Math.min(alen.getSeconds(), room);
                    if (take > 0) ca.insertTimeRange(new CMTimeRange(CMTime.Zero(), CMTime.create(take, 600)), at.first(), CMTime.create(lag, 600));
                }
                final AVAssetExportSession ex = new AVAssetExportSession(comp, AVAssetExportPreset.Passthrough);
                ex.setOutputURL(new NSURL(tmp));
                ex.setOutputFileType(AVFileType.MPEG4.value().toString());
                ex.exportAsynchronously(new Runnable() { public void run() {
                    sound.delete();
                    long ms = (System.nanoTime() - m0) / 1000000;
                    if (ex.getStatus() != AVAssetExportSessionStatus.Completed) { Droid.log("av: putting sound with the video failed (" + ex.getError() + "); keeping the picture alone"); tmp.delete(); return; }
                    if (out.length() != len0 || out.lastModified() != mod0) { Droid.log("av: the app moved or changed the video before its sound was in; keeping the picture alone"); tmp.delete(); return; }
                    if (!tmp.renameTo(out)) { tmp.delete(); return; }
                    Droid.log("av: sound put with the video in " + ms + " ms after stop");
                }});
            } catch (Throwable t) { Droid.log("av: video sound: " + t); tmp.delete(); sound.delete(); }
        }
        public synchronized void release() { if (!finished) { finished = true; if (mic != null) mic.release(); if (w != null) w.cancelWriting(); video.delete(); if (sound != null) sound.delete(); } }
    }

    static final class PatternCamera extends TestPattern.Camera {
        final Map<Sink, UIImageView> shown = new WeakHashMap<Sink, UIImageView>();
        protected void preview(final Sink s, long tNs) {
            if (!(s instanceof ISink)) return;
            final int w = 320, h = Math.max(2, 320 * height() / Math.max(1, width()));
            final UIImage img = new UIImage(image(TestPattern.argb(w, h, tNs), w, h));
            main(new Runnable() { public void run() {
                UIImageView v = shown.get(s);
                if (v == null) { v = new UIImageView(); v.setContentMode(UIViewContentMode.ScaleAspectFill); v.getLayer().setMasksToBounds(true); shown.put(s, v); ((ISink) s).put(v.getLayer()); }
                CATransaction.begin(); CATransaction.setDisablesActions(true); v.setImage(img); CATransaction.commit();
                ((ISink) s).shown();
            } });
        }
        @Override public void close() { super.close(); }
        public void takePicture(final Jpeg done, final Failure failed) {
            final int[] ps = photoSize(); final int w = ps[0], h = ps[1];
            DispatchQueue.getGlobalQueue(DispatchQueue.PRIORITY_DEFAULT, 0).async(new Runnable() { public void run() {
                try {
                    NSData d = new UIImage(image(TestPattern.argb(w, h, System.nanoTime()), w, h)).toJPEGData(0.9);
                    done.taken(d.getBytes(), w, h);
                } catch (Throwable t) { failed.failed(String.valueOf(t)); }
            } });
        }
    }
    static CGImage image(int[] argb, int w, int h) {
        CGBitmapContext c = CGBitmapContext.create(argb, w, h, 8, w * 4L, CGColorSpace.createDeviceRGB(),
            new CGBitmapInfo(CGImageAlphaInfo.NoneSkipFirst.value() | CGBitmapInfo.ByteOrder32Little.value()));
        return c.toImage();
    }

    /** a real iPhone camera: AVCaptureSession with a preview layer per surface, YUV frames, JPEG photos */
    static final class RealCamera implements Camera {
        final CameraInfo ci; final DispatchQueue q = DispatchQueue.create("lab.camera", null);
        AVCaptureSession session; AVCaptureDevice dev; AVCaptureVideoDataOutput vout; AVCapturePhotoOutput pout;
        final List<ISink> previews = new ArrayList<ISink>(); final List<CALayer> layers = new ArrayList<CALayer>();
        volatile Frames frames; final Frame frame = new Frame(); Object keep; volatile int photoW, photoH;
        public void setPhotoSize(int w, int h) { photoW = w; photoH = h; }
        RealCamera(CameraInfo ci) { this.ci = ci; }
        void open(final Runnable opened, final Failure failed) {
            q.async(new Runnable() { public void run() {
                try {
                    dev = device(ci.front);
                    session = new AVCaptureSession();
                    session.beginConfiguration();
                    session.addInput(new AVCaptureDeviceInput(dev));
                    pout = new AVCapturePhotoOutput(); if (session.canAddOutput(pout)) session.addOutput(pout);
                    session.commitConfiguration();
                    Droid.log("av: camera " + ci.id + " opened");
                    Droid.be.post(opened, 0);
                } catch (final Throwable t) { Droid.be.post(new Runnable() { public void run() { failed.failed("camera: " + t.getMessage()); } }, 0); }
            } });
        }
        public void start(final Sink[] pv, final int fw, final int fh, final Frames fr) {
            frames = fr;
            q.async(new Runnable() { public void run() {
                if (session == null) return;
                session.beginConfiguration();
                // photos bigger than the frames (an app's 12 MP JPEG beside a small analysis stream): Apple's photo mode
                // gives full-size photos and its own stream size, which the frame copy scales to what the app asked
                // a 4:3 picture on screen likewise (Apple's video modes are 16:9 above 640x480); a preview on screen is
                // never shown below 1280x720, whatever small frames the app analyses
                boolean shown = pv.length > 0, fourThree = (long) fw * 3 == (long) fh * 4;
                boolean photo = (long) photoW * photoH > Math.max((long) fw * fh, 1920L * 1080) || (shown && fourThree && fw > 640);
                session.setSessionPreset(photo ? AVCaptureSessionPreset.Photo : fw >= 1920 || fh >= 1080 ? AVCaptureSessionPreset.Size1920x1080
                        : fw >= 1280 || fh >= 720 || shown ? AVCaptureSessionPreset.Size1280x720 : AVCaptureSessionPreset.Size640x480);
                if (fr != null && vout == null) {
                    vout = new AVCaptureVideoDataOutput();
                    AVPixelBufferAttributes a = new AVPixelBufferAttributes(); a.setPixelFormatType(CVPixelFormatType._420YpCbCr8BiPlanarFullRange);
                    vout.setPixelBufferSettings(a);
                    vout.setAlwaysDiscardsLateVideoFrames(true);
                    AVCaptureVideoDataOutputSampleBufferDelegateAdapter del = new AVCaptureVideoDataOutputSampleBufferDelegateAdapter() {
                        @Override public void didOutputSampleBuffer(AVCaptureOutput o, CMSampleBuffer sb, AVCaptureConnection c) { deliver(sb); }
                    };
                    keep = del;
                    vout.setSampleBufferDelegate(del, q);
                    if (session.canAddOutput(vout)) session.addOutput(vout);
                }
                session.commitConfiguration();
                if (!session.isRunning()) session.startRunning();
                final AVCaptureSession s = session;
                main(new Runnable() { public void run() {
                    for (int i = 0; i < pv.length; i++) {
                        if (!(pv[i] instanceof ISink) || previews.contains(pv[i])) continue;
                        AVCaptureVideoPreviewLayer l = new AVCaptureVideoPreviewLayer(s);
                        l.setVideoGravity(AVLayerVideoGravity.ResizeAspectFill);
                        try { AVCaptureConnection c = l.getConnection(); if (c != null) c.setVideoOrientation(AVCaptureVideoOrientation.Portrait); } catch (Throwable t) {}
                        ((ISink) pv[i]).put(l); previews.add((ISink) pv[i]); layers.add(l);
                    }
                } });
            } });
        }
        void deliver(CMSampleBuffer sb) {
            Frames fr = frames; if (fr == null) return;
            CVPixelBuffer pb = sb.getPixelBuffer(); if (pb == null) return;
            pb.lockBaseAddress(CVPixelBufferLockFlags.ReadOnly);
            try {
                int w = (int) pb.getWidth(), h = (int) pb.getHeight();
                int yr = (int) pb.getBytesPerRowOfPlane(0), uvr = (int) pb.getBytesPerRowOfPlane(1);
                Frame f = frame; f.width = w; f.height = h; f.yRow = yr; f.uvRow = uvr; f.uvPixel = 2;
                f.y = VM.newDirectByteBuffer(pb.getBaseAddressOfPlane(0).getHandle(), (long) yr * h);
                ByteBuffer uv = VM.newDirectByteBuffer(pb.getBaseAddressOfPlane(1).getHandle(), (long) uvr * (h / 2));
                f.u = uv.duplicate(); uv.position(1); f.v = uv.slice();
                CMTime t = sb.getPresentationTimeStamp(); f.timeNs = (long) (t.getSeconds() * 1e9);
                fr.frame(f);
                for (ISink s : previews) s.shown();
            } catch (Throwable t) { Droid.log("av: camera frame: " + t); }
            finally { pb.unlockBaseAddress(CVPixelBufferLockFlags.ReadOnly); }
        }
        public void stop() {
            frames = null;
            q.async(new Runnable() { public void run() { if (session != null && session.isRunning()) session.stopRunning(); } });
        }
        public void takePicture(final Jpeg done, final Failure failed) {
            q.async(new Runnable() { public void run() {
                if (pout == null) { failed.failed("no photo output"); return; }
                NSMutableDictionary<NSString, NSObject> fmt = new NSMutableDictionary<NSString, NSObject>();
                fmt.put(new NSString("codec"), new NSString("jpeg"));   // AVVideoCodecKey: AVVideoCodecTypeJPEG (Android apps expect JPEG, not HEIC)
                final AVCapturePhotoCaptureDelegateAdapter del = new AVCapturePhotoCaptureDelegateAdapter() {
                    @Override public void didFinishProcessingPhoto(AVCapturePhotoOutput o, AVCapturePhoto p, NSError e) {
                        keep = null;
                        if (e != null || p == null) { failed.failed(e == null ? "no photo" : e.getLocalizedDescription()); return; }
                        NSData d = p.fileDataRepresentation();
                        if (d == null) { failed.failed("no photo data"); return; }
                        byte[] b = d.getBytes(); int[] sz = jpegSize(b);
                        Droid.log("av: photo " + sz[0] + "x" + sz[1] + ", " + b.length + " bytes");
                        done.taken(b, sz[0], sz[1]);
                    }
                };
                keep = del;
                try {
                    AVCapturePhotoSettings ps = new AVCapturePhotoSettings(fmt);
                    AVCaptureFlashMode fm = flashMode == 2 ? AVCaptureFlashMode.On : flashMode == 1 ? AVCaptureFlashMode.Auto : AVCaptureFlashMode.Off;
                    NSArray<NSNumber> ok = pout.getSupportedFlashModes();
                    boolean can = false; if (ok != null) for (NSNumber n : ok) if (n.longValue() == fm.value()) can = true;
                    if (can) ps.setFlashMode(fm);
                    int rot = rotation; AVCaptureConnection pc = pout.getConnection(AVMediaType.Video);
                    if (rot >= 0 && pc != null && pc.supportsVideoOrientation()) pc.setVideoOrientation(orientation(rot));   // the photo's EXIF says which way is up, as the app asked
                    pout.capturePhotoWithSettings(ps, del);
                }
                catch (Throwable t) { failed.failed(String.valueOf(t)); }
            } });
        }
        private void configure(final Runnable r) { q.async(new Runnable() { public void run() {
            if (dev == null) return;
            try { if (dev.lockForConfiguration()) { try { r.run(); } finally { dev.unlockForConfiguration(); } } } catch (Throwable t) { Droid.log("av: camera setting: " + t); }
        } }); }
        volatile int flashMode, rotation = -1;
        public void setPhotoFlash(int mode) { flashMode = mode; }
        public void setPhotoRotation(int degrees) { rotation = degrees; }
        /** Android's photo rotation (from the sensor: back 90, front 270 in portrait) as the way the phone is held */
        private AVCaptureVideoOrientation orientation(int rot) {
            int held = ci.front ? (rot - 270 + 360) % 360 : (90 - rot + 360) % 360;
            return held == 90 ? AVCaptureVideoOrientation.LandscapeRight : held == 180 ? AVCaptureVideoOrientation.PortraitUpsideDown
                : held == 270 ? AVCaptureVideoOrientation.LandscapeLeft : AVCaptureVideoOrientation.Portrait;
        }
        public void setTorch(final boolean on) { configure(new Runnable() { public void run() { if (dev.hasTorch()) dev.setTorchMode(on ? AVCaptureTorchMode.On : AVCaptureTorchMode.Off); } }); }
        public void setZoom(final float r) { configure(new Runnable() { public void run() { dev.setVideoZoomFactor(Math.max(1, Math.min(r, dev.getMaxAvailableVideoZoomFactor()))); } }); }
        public void focus(final float x, final float y) { configure(new Runnable() { public void run() {
            if (dev.isFocusPointOfInterestSupported()) { dev.setFocusPointOfInterest(new CGPoint(x, y)); dev.setFocusMode(AVCaptureFocusMode.AutoFocus); }
        } }); }
        public void close() {
            stop();
            main(new Runnable() { public void run() { for (int i = 0; i < previews.size(); i++) previews.get(i).remove(layers.get(i)); previews.clear(); layers.clear(); } });
        }
    }
    /** width and height from a JPEG's frame header */
    static int[] jpegSize(byte[] b) {
        int i = 2;
        while (i + 9 < b.length) {
            if ((b[i] & 255) != 0xFF) { i++; continue; }
            int m = b[i + 1] & 255;
            if (m >= 0xC0 && m <= 0xCF && m != 0xC4 && m != 0xC8 && m != 0xCC)
                return new int[] { ((b[i + 7] & 255) << 8) | (b[i + 8] & 255), ((b[i + 5] & 255) << 8) | (b[i + 6] & 255) };
            i += 2 + (((b[i + 2] & 255) << 8) | (b[i + 3] & 255));
        }
        return new int[] { 0, 0 };
    }
}
