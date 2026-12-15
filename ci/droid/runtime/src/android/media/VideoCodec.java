package android.media;

import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.*;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import lab.droid.Av;
import lab.droid.Droid;

/**
 * MediaCodec's video decoder: H.264 and HEVC handed to the platform (hardware decoding into an AVSampleBufferDisplayLayer
 * on iPhone). Output buffers stand for decoded pictures, in presentation order; releasing one with render shows it in the
 * Surface's view at the time the app asked. Like a real codec it has a fixed number of output slots, so input waits while
 * the app holds them all (players then pace themselves as on Android).
 */
final class VideoCodec {
    static final int INPUTS = 8, OUTPUTS = 8;
    private static final ScheduledThreadPoolExecutor SHOW = new ScheduledThreadPoolExecutor(1);
    static { SHOW.setRemoveOnCancelPolicy(true); }

    private final MediaCodec mc; private final String mime; private final int reorder;
    private Av.VideoDecoder dec; private Surface surface; private Av.Sink sink;
    private final ByteBuffer[] in = new ByteBuffer[INPUTS]; private final boolean[] inFree = new boolean[INPUTS];
    private final ArrayDeque<Integer> parked = new ArrayDeque<Integer>();
    private final long[] outPts = new long[OUTPUTS]; private final boolean[] outBusy = new boolean[OUTPUTS];
    private final PriorityQueue<Long> waiting = new PriorityQueue<Long>();   // decoded-to-be pictures not yet handed out, by time
    private final ArrayDeque<Object[]> pending = new ArrayDeque<Object[]>();   // sync mode: {index, info} or {format}
    private boolean started, released, eosIn, fmtSent; private long eosPts;   // fmtSent: the output format went out since the last start or flush
    private int fw, fh; private MediaFormat outFormat, inFormat;
    private MediaCodec.Callback cb; private Handler cbH; private MediaCodec.OnFrameRenderedListener onRendered; private Handler onRenderedH;
    private ByteBuffer grey; private long shown, t0 = System.nanoTime();

    VideoCodec(MediaCodec mc, String mime) { this.mc = mc; this.mime = mime; reorder = 3; }

    void configure(MediaFormat f, Surface s) {
        inFormat = f;
        int max = Math.max(f.getInteger(MediaFormat.KEY_MAX_INPUT_SIZE, 0), 1 << 20);
        for (int i = 0; i < INPUTS; i++) { in[i] = ByteBuffer.allocateDirect(max); inFree[i] = true; }
        List<byte[]> csd = new ArrayList<byte[]>();
        for (int i = 0; ; i++) { ByteBuffer b = f.getByteBuffer("csd-" + i); if (b == null) break; b = b.duplicate(); byte[] d = new byte[b.remaining()]; b.get(d); csd.add(d); }
        surface = s; sink = s == null ? null : s.lab$sink();
        dec = Droid.be.av().openVideoDecoder(mime, csd.toArray(new byte[0][]), sink);
        if (dec == null) throw new MediaCodec.CodecException(-1, 0, "this device can't decode " + mime);
        fw = f.getInteger(MediaFormat.KEY_WIDTH, 0); fh = f.getInteger(MediaFormat.KEY_HEIGHT, 0);
        if (s != null && sink == null) Droid.log("MediaCodec: video to " + s + " has no view to show in (frames are decoded but not drawn)");
        Droid.log("MediaCodec: " + mime + " decoder " + fw + "x" + fh + (sink != null ? " to the screen" : ""));
    }
    void setCallback(MediaCodec.Callback c, Handler h) { cb = c; cbH = h; }
    void setOnFrameRendered(MediaCodec.OnFrameRenderedListener l, Handler h) { onRendered = l; onRenderedH = h; }
    synchronized void setOutputSurface(Surface s) {
        surface = s; sink = s == null ? null : s.lab$sink();
        if (dec != null) dec.setSink(sink);
    }

    synchronized void start() {
        started = true;
        if (cb != null) for (int i = 0; i < INPUTS; i++) if (inFree[i]) { inFree[i] = false; postInput(i); }
    }
    synchronized void stop() { started = false; clear(); }
    synchronized void flush() { clear(); if (dec != null) dec.flush(); if (cb != null) started = false; }
    synchronized void release() { stop(); released = true; if (dec != null) dec.release(); dec = null; }
    private void clear() {
        pending.clear(); waiting.clear(); parked.clear(); eosIn = false; fmtSent = false;
        for (int i = 0; i < INPUTS; i++) inFree[i] = true;
        Arrays.fill(outBusy, false);
        notifyAll();
    }

    // ---- input ----
    synchronized int dequeueInputBuffer(long timeoutUs) {
        long until = System.currentTimeMillis() + (timeoutUs < 0 ? 100 : Math.min(100, timeoutUs / 1000));
        while (true) {
            for (int i = 0; i < INPUTS; i++) if (inFree[i]) { inFree[i] = false; in[i].clear(); return i; }
            long w = until - System.currentTimeMillis(); if (timeoutUs == 0 || w <= 0) return MediaCodec.INFO_TRY_AGAIN_LATER;
            try { wait(w); } catch (InterruptedException e) { return MediaCodec.INFO_TRY_AGAIN_LATER; }
        }
    }
    synchronized ByteBuffer getInputBuffer(int i) { if (i < 0 || i >= INPUTS) return null; inFree[i] = false; in[i].clear(); return in[i]; }
    ByteBuffer[] inputBuffers() { return in.clone(); }
    void queueInputBuffer(int index, int offset, int size, long pts, int flags) {
        byte[] data;
        synchronized (this) {
            if (index < 0 || index >= INPUTS) throw new IllegalArgumentException("bad input index " + index);
            ByteBuffer b = in[index].duplicate(); b.clear(); b.position(offset); b.limit(offset + size);
            data = new byte[size]; b.get(data);
        }
        Av.VideoDecoder d = dec;
        boolean picture = false;
        if (d != null && size > 0) {
            if ((flags & MediaCodec.BUFFER_FLAG_CODEC_CONFIG) != 0) d.queue(data, 0, size, -1);
            else { d.queue(data, 0, size, pts); picture = true; }
        }
        synchronized (this) {
            if (picture) waiting.add(pts);
            if ((flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) { eosIn = true; eosPts = pts; }
            pump();
            // the input slot comes back at once unless every output slot is taken and pictures wait: then it waits for a release
            if (waiting.size() > reorder + OUTPUTS) parked.add(index);
            else freeInput(index);
            notifyAll();
        }
    }
    private void freeInput(int i) { if (cb != null && started) postInput(i); else inFree[i] = true; }
    /** hand out pictures in time order, keeping a few back so B-frames sort; all of them once the stream ended */
    private void pump() {
        while (!waiting.isEmpty() && (waiting.size() > reorder || eosIn)) {
            int slot = freeSlot(); if (slot < 0) return;
            long pts = waiting.poll();
            formatIfChanged();
            outPts[slot] = pts; outBusy[slot] = true;
            MediaCodec.BufferInfo bi = new MediaCodec.BufferInfo(); bi.set(0, Math.max(1, fw * fh * 3 / 2), pts, 0);
            output(slot, bi);
        }
        if (eosIn && waiting.isEmpty()) {
            int slot = freeSlot(); if (slot < 0) return;
            eosIn = false; outBusy[slot] = true; outPts[slot] = eosPts;
            MediaCodec.BufferInfo bi = new MediaCodec.BufferInfo(); bi.set(0, 0, eosPts, MediaCodec.BUFFER_FLAG_END_OF_STREAM);
            output(slot, bi);
        }
    }
    private int freeSlot() { for (int i = 0; i < OUTPUTS; i++) if (!outBusy[i]) return i; return -1; }
    private void formatIfChanged() {
        int[] z = dec == null ? null : dec.size();
        int w = z != null ? z[0] : fw, h = z != null ? z[1] : fh;
        // again after a flush too: a player that dropped the format with the flushed buffers must see it before the next picture
        if (outFormat != null && w == fw && h == fh && fmtSent) return;
        fmtSent = true;
        fw = w; fh = h;
        MediaFormat f = MediaFormat.createVideoFormat(MediaFormat.MIMETYPE_VIDEO_RAW, w, h);
        f.setInteger(MediaFormat.KEY_COLOR_FORMAT, sink != null ? MediaCodecInfo.CodecCapabilities.COLOR_FormatSurface : MediaCodecInfo.CodecCapabilities.COLOR_FormatYUV420SemiPlanar);
        f.setInteger("stride", w); f.setInteger("slice-height", h);
        f.setInteger("crop-left", 0); f.setInteger("crop-top", 0); f.setInteger("crop-right", w - 1); f.setInteger("crop-bottom", h - 1);
        if (inFormat != null && inFormat.containsKey(MediaFormat.KEY_ROTATION)) f.setInteger(MediaFormat.KEY_ROTATION, inFormat.getInteger(MediaFormat.KEY_ROTATION));
        outFormat = f;
        if (cb != null) { final MediaCodec.Callback c = cb; cbH.post(new Runnable() { public void run() { if (!released && c == cb) c.onOutputFormatChanged(mc, f); } }); }
        else pending.add(new Object[] { f });
    }
    private void output(final int slot, final MediaCodec.BufferInfo bi) {
        if (cb != null) { final MediaCodec.Callback c = cb; cbH.post(new Runnable() { public void run() { if (!released && c == cb) c.onOutputBufferAvailable(mc, slot, bi); } }); }
        else pending.add(new Object[] { slot, bi });
    }
    private void postInput(final int i) { final MediaCodec.Callback c = cb; cbH.post(new Runnable() { public void run() { if (!released && c == cb) c.onInputBufferAvailable(mc, i); } }); }

    // ---- output ----
    synchronized int dequeueOutputBuffer(MediaCodec.BufferInfo info, long timeoutUs) {
        if (pending.isEmpty() && timeoutUs != 0) { try { wait(timeoutUs < 0 ? 100 : Math.max(1, Math.min(100, timeoutUs / 1000))); } catch (InterruptedException e) {} }
        Object[] p = pending.poll();
        if (p == null) return MediaCodec.INFO_TRY_AGAIN_LATER;
        if (p.length == 1) return MediaCodec.INFO_OUTPUT_FORMAT_CHANGED;
        MediaCodec.BufferInfo b = (MediaCodec.BufferInfo) p[1]; info.set(b.offset, b.size, b.presentationTimeUs, b.flags);
        return (Integer) p[0];
    }
    /** null when the pictures go to a Surface (as on Android); else a grey picture: the pixels stay inside Apple's decoder */
    synchronized ByteBuffer getOutputBuffer(int i) {
        if (sink != null || surface != null) return null;
        int n = Math.max(1, fw * fh * 3 / 2);
        if (grey == null || grey.capacity() < n) {
            grey = ByteBuffer.allocateDirect(n);
            for (int k = 0; k < n; k++) grey.put(k, (byte) (k < fw * fh ? 128 : 128));
        }
        ByteBuffer b = grey.duplicate(); b.clear(); b.limit(n); return b;
    }
    synchronized MediaFormat getOutputFormat() { return outFormat != null ? outFormat : MediaFormat.createVideoFormat(MediaFormat.MIMETYPE_VIDEO_RAW, fw, fh); }
    MediaFormat getInputFormat() { return inFormat; }
    void releaseOutputBuffer(int i, boolean render, long atNs) {
        final long pts;
        synchronized (this) {
            if (i < 0 || i >= OUTPUTS || !outBusy[i]) return;
            pts = outPts[i]; outBusy[i] = false;
            if (!parked.isEmpty()) freeInput(parked.poll());
            pump();
            notifyAll();
        }
        if (!render || dec == null) return;
        long delay = atNs > 0 ? atNs - System.nanoTime() : 0;
        Runnable show = new Runnable() { public void run() { shown(pts); } };
        if (delay > 1000000L && delay < 1000000000L) SHOW.schedule(show, delay, TimeUnit.NANOSECONDS); else show.run();
    }
    private void shown(final long pts) {
        Av.VideoDecoder d = dec; if (d == null) return;
        d.show(pts);
        Surface s = surface; if (s != null) s.lab$frameShown();
        if (++shown == 1) Droid.log("perf: first video frame shown " + (System.nanoTime() - t0) / 1000000 + " ms after the codec was made");
        final MediaCodec.OnFrameRenderedListener l = onRendered;
        if (l != null) {
            final long now = System.nanoTime();
            Runnable r = new Runnable() { public void run() { l.onFrameRendered(mc, pts, now); } };
            if (onRenderedH != null) onRenderedH.post(r); else Droid.be.post(r, 0);
        }
    }
}
