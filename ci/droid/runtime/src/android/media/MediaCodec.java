package android.media;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.*;
import lab.droid.Audio;
import lab.droid.Droid;

/**
 * Decoding for players such as ExoPlayer / Media3. Audio: compressed packets go to the platform decoder (AudioToolbox on
 * iPhone) and come back as 16-bit PCM output buffers, each decoded on the thread that queues it. Video (H.264, HEVC): see
 * {@link VideoCodec}, pictures shown in the Surface's view by the platform's hardware decoder. Both the synchronous
 * (dequeue) and asynchronous (setCallback) APIs work.
 */
public final class MediaCodec {
    public static final int BUFFER_FLAG_KEY_FRAME = 1, BUFFER_FLAG_SYNC_FRAME = 1, BUFFER_FLAG_CODEC_CONFIG = 2, BUFFER_FLAG_END_OF_STREAM = 4, BUFFER_FLAG_PARTIAL_FRAME = 8, BUFFER_FLAG_DECODE_ONLY = 32;
    public static final int CONFIGURE_FLAG_ENCODE = 1, CONFIGURE_FLAG_USE_BLOCK_MODEL = 2;
    public static final int INFO_TRY_AGAIN_LATER = -1, INFO_OUTPUT_FORMAT_CHANGED = -2, INFO_OUTPUT_BUFFERS_CHANGED = -3;
    public static final int VIDEO_SCALING_MODE_SCALE_TO_FIT = 1, VIDEO_SCALING_MODE_SCALE_TO_FIT_WITH_CROPPING = 2;
    public static final int CRYPTO_MODE_UNENCRYPTED = 0, CRYPTO_MODE_AES_CTR = 1, CRYPTO_MODE_AES_CBC = 2;
    public static final String PARAMETER_KEY_VIDEO_BITRATE = "video-bitrate", PARAMETER_KEY_SUSPEND = "drop-input-frames", PARAMETER_KEY_REQUEST_SYNC_FRAME = "request-sync",
        PARAMETER_KEY_LOW_LATENCY = "low-latency", PARAMETER_KEY_OFFSET_TIME = "time-offset-us", PARAMETER_KEY_HDR10_PLUS_INFO = "hdr10-plus-info";

    public static final class BufferInfo {
        public int offset, size, flags; public long presentationTimeUs;
        public BufferInfo() {}
        public void set(int newOffset, int newSize, long newTimeUs, int newFlags) { offset = newOffset; size = newSize; presentationTimeUs = newTimeUs; flags = newFlags; }
    }
    public static final class CryptoInfo {
        public int mode, numSubSamples; public int[] numBytesOfClearData, numBytesOfEncryptedData; public byte[] key, iv;
        public CryptoInfo() {}
        public void set(int n, int[] clear, int[] enc, byte[] k, byte[] i, int m) { numSubSamples = n; numBytesOfClearData = clear; numBytesOfEncryptedData = enc; key = k; iv = i; mode = m; }
        public void setPattern(Pattern p) {}
        public static final class Pattern { public Pattern(int encrypt, int skip) {} public int getEncryptBlocks() { return 0; } public int getSkipBlocks() { return 0; } }
    }
    public static final class CodecException extends IllegalStateException {
        public static final int ERROR_INSUFFICIENT_RESOURCE = 1100, ERROR_RECLAIMED = 1101;
        private final int mCode;
        public CodecException(int code, int actionCode, String detail) { super(detail); mCode = code; }
        public boolean isTransient() { return false; }
        public boolean isRecoverable() { return false; }
        public int getErrorCode() { return mCode; }
        public String getDiagnosticInfo() { return "android.media.MediaCodec.error_" + mCode; }
    }
    public static final class CryptoException extends RuntimeException {
        public static final int ERROR_NO_KEY = 1, ERROR_KEY_EXPIRED = 2, ERROR_RESOURCE_BUSY = 3, ERROR_INSUFFICIENT_OUTPUT_PROTECTION = 4, ERROR_SESSION_NOT_OPENED = 5, ERROR_UNSUPPORTED_OPERATION = 6;
        private final int mCode;
        public CryptoException(int code, String detail) { super(detail); mCode = code; }
        public int getErrorCode() { return mCode; }
    }
    public static abstract class Callback {
        public Callback() {}
        public abstract void onInputBufferAvailable(MediaCodec codec, int index);
        public abstract void onOutputBufferAvailable(MediaCodec codec, int index, BufferInfo info);
        public abstract void onError(MediaCodec codec, CodecException e);
        public abstract void onOutputFormatChanged(MediaCodec codec, MediaFormat format);
    }
    public interface OnFrameRenderedListener { void onFrameRendered(MediaCodec codec, long presentationTimeUs, long nanoTime); }

    private static final int INPUTS = 4;
    private final String mName, mMime;
    private Audio.Decoder mDec;
    private MediaFormat mInFormat, mOutFormat;
    private byte[] mCsd;
    private final ByteBuffer[] mIn = new ByteBuffer[INPUTS];
    private final boolean[] mInFree = new boolean[INPUTS];
    private final List<ByteBuffer> mOut = new ArrayList<ByteBuffer>();
    private final List<Boolean> mOutFree = new ArrayList<Boolean>();
    private final ArrayDeque<Object[]> mPending = new ArrayDeque<Object[]>();   // {index, BufferInfo} or {INFO_OUTPUT_FORMAT_CHANGED}
    private boolean mFormatSent, mStarted, mReleased;
    private Callback mCb; private Handler mCbHandler;
    private int mInSize = 256 * 1024;
    private VideoCodec mV;   // set for video decoders

    private MediaCodec(String name, String mime) { mName = name; mMime = mime; }
    public static MediaCodec createByCodecName(String name) throws java.io.IOException {
        String mime = MediaCodecList.mimeOf(name);
        if (mime == null) throw new IllegalArgumentException("unknown codec " + name);
        return new MediaCodec(name, mime);
    }
    public static MediaCodec createDecoderByType(String type) throws java.io.IOException {
        for (MediaCodecInfo c : MediaCodecList.CODECS) for (String t : c.getSupportedTypes()) if (t.equalsIgnoreCase(type)) return new MediaCodec(c.getName(), t);
        throw new java.io.IOException("no decoder for " + type);
    }
    public static MediaCodec createEncoderByType(String type) throws java.io.IOException { throw new java.io.IOException("no encoder for " + type); }
    public static Surface createPersistentInputSurface() { return null; }

    public String getName() { return mName; }
    public String getCanonicalName() { return mName; }
    public MediaCodecInfo getCodecInfo() { for (MediaCodecInfo c : MediaCodecList.CODECS) if (c.getName().equals(mName)) return c; return null; }

    public void configure(MediaFormat format, Surface surface, MediaCrypto crypto, int flags) {
        if ((flags & CONFIGURE_FLAG_ENCODE) != 0) throw new IllegalArgumentException("encoding is not supported");
        mInFormat = format;
        if (mMime.startsWith("video/")) { mV = new VideoCodec(this, mMime); if (mCb != null) mV.setCallback(mCb, mCbHandler); if (mOnRendered != null) mV.setOnFrameRendered(mOnRendered, mOnRenderedH); mV.configure(format, surface); return; }
        mInSize = Math.max(64 * 1024, format.getInteger(MediaFormat.KEY_MAX_INPUT_SIZE, 0));
        ByteBuffer csd = format.getByteBuffer("csd-0");
        if (csd != null) { mCsd = new byte[csd.remaining()]; csd.get(mCsd); }
        openDecoder();
        for (int i = 0; i < INPUTS; i++) { mIn[i] = ByteBuffer.allocateDirect(mInSize); mInFree[i] = true; }
    }
    public void configure(MediaFormat format, Surface surface, int flags, android.media.MediaDescrambler d) { configure(format, surface, (MediaCrypto) null, flags); }
    private void openDecoder() {
        int rate = mInFormat.getInteger(MediaFormat.KEY_SAMPLE_RATE, 44100), ch = mInFormat.getInteger(MediaFormat.KEY_CHANNEL_COUNT, 2);
        if (mDec != null) mDec.release();
        mDec = Droid.be.audio().openDecoder(mMime, rate, ch, mCsd);
        if (mDec == null) throw new CodecException(-1, 0, "this device can't decode " + mMime);
    }
    public void setCallback(Callback cb, Handler h) { mCb = cb; mCbHandler = cb == null ? null : h != null ? h : new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()); if (mV != null) mV.setCallback(mCb, mCbHandler); }
    public void setCallback(Callback cb) { setCallback(cb, null); }
    private OnFrameRenderedListener mOnRendered; private Handler mOnRenderedH;
    public void setOnFrameRenderedListener(OnFrameRenderedListener l, Handler h) { mOnRendered = l; mOnRenderedH = h; if (mV != null) mV.setOnFrameRendered(l, h); }
    public void setOutputSurface(Surface s) { if (mV != null) mV.setOutputSurface(s); }
    public void setVideoScalingMode(int m) {}
    public void setParameters(Bundle b) {}
    public void setAudioPresentation(Object p) {}
    public Surface createInputSurface() { throw new IllegalStateException("no encoder"); }
    public void signalEndOfInputStream() {}

    public synchronized void start() {
        if (mV != null) { mV.start(); mStarted = true; return; }
        if (mDec == null) throw new IllegalStateException("start() before configure()");
        mStarted = true;
        if (mCb != null) for (int i = 0; i < INPUTS; i++) if (mInFree[i]) postInput(i);
    }
    public synchronized void stop() { mStarted = false; if (mV != null) { mV.stop(); return; } clear(); }
    public synchronized void flush() {
        if (mV != null) { mV.flush(); return; }
        clear();
        if (mDec != null) mDec.reset();
        mFormatSent = false;   // the format goes out again before the next output, as a flushed player expects
        if (mCb != null) mStarted = false;   // async: start() resumes, as on Android
    }
    public synchronized void reset() { if (mV != null) { mV.release(); mV = null; } stop(); if (mDec != null) mDec.release(); mDec = null; mFormatSent = false; mCb = null; }
    public synchronized void release() { if (mV != null) { mV.release(); mV = null; mReleased = true; return; } stop(); if (mDec != null) mDec.release(); mDec = null; mReleased = true; }
    private void clear() {
        mPending.clear();
        for (int i = 0; i < INPUTS; i++) mInFree[i] = true;
        for (int i = 0; i < mOutFree.size(); i++) mOutFree.set(i, true);
    }

    // ---- input ----
    public int dequeueInputBuffer(long timeoutUs) { VideoCodec v = mV; return v != null ? v.dequeueInputBuffer(timeoutUs) : dequeueAudioInput(); }
    private synchronized int dequeueAudioInput() {
        for (int i = 0; i < INPUTS; i++) if (mInFree[i]) { mInFree[i] = false; mIn[i].clear(); return i; }
        return INFO_TRY_AGAIN_LATER;
    }
    public synchronized ByteBuffer getInputBuffer(int i) { if (mV != null) return mV.getInputBuffer(i); if (i < 0 || i >= INPUTS) return null; mInFree[i] = false; mIn[i].clear(); return mIn[i]; }
    @Deprecated public synchronized ByteBuffer[] getInputBuffers() { return mV != null ? mV.inputBuffers() : mIn.clone(); }
    public void queueSecureInputBuffer(int index, int offset, CryptoInfo info, long ptsUs, int flags) {
        if (info != null && info.mode != CRYPTO_MODE_UNENCRYPTED) throw new CryptoException(CryptoException.ERROR_UNSUPPORTED_OPERATION, "encrypted media is not supported");
        int size = 0; if (info != null && info.numBytesOfClearData != null) for (int n : info.numBytesOfClearData) size += n;
        queueInputBuffer(index, offset, size, ptsUs, flags);
    }
    public void queueInputBuffer(int index, int offset, int size, long ptsUs, int flags) {
        VideoCodec v = mV; if (v != null) { v.queueInputBuffer(index, offset, size, ptsUs, flags); return; }
        byte[] data;
        synchronized (this) {
            if (index < 0 || index >= INPUTS) throw new IllegalArgumentException("bad input index " + index);
            ByteBuffer b = mIn[index].duplicate(); b.clear(); b.position(offset); b.limit(offset + size);
            data = new byte[size]; b.get(data);
        }
        short[] pcm = null; CodecException err = null;
        if ((flags & BUFFER_FLAG_CODEC_CONFIG) != 0) {
            synchronized (this) { mCsd = data; try { openDecoder(); } catch (CodecException e) { err = e; } }
        } else if (size > 0) {
            try { pcm = mDec.decode(data, 0, size); }
            catch (Throwable t) { err = new CodecException(-1, 0, "decode failed: " + t); }
        }
        synchronized (this) {
            if (err != null) { if (mCb != null) postError(err); else throw err; }
            if (pcm != null && pcm.length > 0) {
                if (!mFormatSent) addFormat();
                int o = outBuffer(pcm.length * 2);
                ByteBuffer ob = mOut.get(o); ob.clear(); ob.asShortBuffer().put(pcm); ob.limit(pcm.length * 2);
                BufferInfo bi = new BufferInfo(); bi.set(0, pcm.length * 2, ptsUs, flags & BUFFER_FLAG_DECODE_ONLY);
                addOutput(o, bi);
            }
            if ((flags & BUFFER_FLAG_END_OF_STREAM) != 0) {
                if (!mFormatSent) addFormat();
                int o = outBuffer(0); mOut.get(o).clear().limit(0);
                BufferInfo bi = new BufferInfo(); bi.set(0, 0, ptsUs, BUFFER_FLAG_END_OF_STREAM);
                addOutput(o, bi);
            }
            mInFree[index] = true;
            if (mCb != null && mStarted) { mInFree[index] = false; postInput(index); }
            notifyAll();
        }
    }
    private void addFormat() {
        mFormatSent = true;
        mOutFormat = MediaFormat.createAudioFormat(MediaFormat.MIMETYPE_AUDIO_RAW, mDec.sampleRate(), mDec.channels());
        mOutFormat.setInteger(MediaFormat.KEY_PCM_ENCODING, AudioFormat.ENCODING_PCM_16BIT);
        if (mCb != null) { final MediaFormat f = mOutFormat; final Callback cb = mCb; mCbHandler.post(new Runnable() { public void run() { if (!mReleased) cb.onOutputFormatChanged(MediaCodec.this, f); } }); }
        else mPending.add(new Object[] { INFO_OUTPUT_FORMAT_CHANGED });
    }
    private int outBuffer(int bytes) {
        for (int i = 0; i < mOut.size(); i++) if (mOutFree.get(i) && mOut.get(i).capacity() >= bytes) { mOutFree.set(i, false); return i; }
        for (int i = 0; i < mOut.size(); i++) if (mOutFree.get(i)) { mOut.set(i, ByteBuffer.allocateDirect(Math.max(bytes, 16384)).order(ByteOrder.nativeOrder())); mOutFree.set(i, false); return i; }
        mOut.add(ByteBuffer.allocateDirect(Math.max(bytes, 16384)).order(ByteOrder.nativeOrder())); mOutFree.add(false);
        return mOut.size() - 1;
    }
    private void addOutput(final int index, final BufferInfo bi) {
        if (mCb != null) { final Callback cb = mCb; mCbHandler.post(new Runnable() { public void run() { if (!mReleased) cb.onOutputBufferAvailable(MediaCodec.this, index, bi); } }); }
        else mPending.add(new Object[] { index, bi });
    }
    private void postInput(final int index) { final Callback cb = mCb; mCbHandler.post(new Runnable() { public void run() { if (!mReleased && cb == mCb) cb.onInputBufferAvailable(MediaCodec.this, index); } }); }
    private void postError(final CodecException e) { final Callback cb = mCb; mCbHandler.post(new Runnable() { public void run() { if (!mReleased) cb.onError(MediaCodec.this, e); } }); }

    // ---- output ----
    public int dequeueOutputBuffer(BufferInfo info, long timeoutUs) { VideoCodec v = mV; return v != null ? v.dequeueOutputBuffer(info, timeoutUs) : dequeueAudioOutput(info, timeoutUs); }
    private synchronized int dequeueAudioOutput(BufferInfo info, long timeoutUs) {
        if (mPending.isEmpty() && timeoutUs != 0) { try { wait(timeoutUs < 0 ? 100 : Math.max(1, Math.min(100, timeoutUs / 1000))); } catch (InterruptedException e) {} }
        Object[] p = mPending.poll();
        if (p == null) return INFO_TRY_AGAIN_LATER;
        if (p.length == 1) return INFO_OUTPUT_FORMAT_CHANGED;
        BufferInfo b = (BufferInfo) p[1]; info.set(b.offset, b.size, b.presentationTimeUs, b.flags);
        return (Integer) p[0];
    }
    public synchronized ByteBuffer getOutputBuffer(int i) { if (mV != null) return mV.getOutputBuffer(i); if (i < 0 || i >= mOut.size()) return null; ByteBuffer b = mOut.get(i).duplicate().order(ByteOrder.nativeOrder()); return b; }
    @Deprecated public synchronized ByteBuffer[] getOutputBuffers() { return mV != null ? new ByteBuffer[VideoCodec.OUTPUTS] : mOut.toArray(new ByteBuffer[0]); }
    public synchronized MediaFormat getOutputFormat() { if (mV != null) return mV.getOutputFormat(); return mOutFormat != null ? mOutFormat : MediaFormat.createAudioFormat(MediaFormat.MIMETYPE_AUDIO_RAW, mDec == null ? 44100 : mDec.sampleRate(), mDec == null ? 2 : mDec.channels()); }
    public MediaFormat getOutputFormat(int index) { return getOutputFormat(); }
    public synchronized MediaFormat getInputFormat() { return mInFormat; }
    public void releaseOutputBuffer(int i, boolean render) { VideoCodec v = mV; if (v != null) { v.releaseOutputBuffer(i, render, 0); return; } synchronized (this) { if (i >= 0 && i < mOutFree.size()) mOutFree.set(i, true); } }
    public void releaseOutputBuffer(int i, long renderTimestampNs) { VideoCodec v = mV; if (v != null) { v.releaseOutputBuffer(i, true, renderTimestampNs); return; } releaseOutputBuffer(i, true); }
    public android.os.PersistableBundle getMetrics() { return new android.os.PersistableBundle(); }
}
