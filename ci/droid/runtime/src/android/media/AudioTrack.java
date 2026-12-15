package android.media;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import lab.droid.Audio;
import lab.droid.Droid;

/** PCM playback on the platform's audio output (AVAudioEngine on iPhone). Stream mode writes block as on Android; static mode keeps the data and plays (and loops) it on play(). */
public class AudioTrack {
    public static final int MODE_STATIC = 0, MODE_STREAM = 1;
    public static final int STATE_UNINITIALIZED = 0, STATE_INITIALIZED = 1, STATE_NO_STATIC_DATA = 2;
    public static final int PLAYSTATE_STOPPED = 1, PLAYSTATE_PAUSED = 2, PLAYSTATE_PLAYING = 3;
    public static final int WRITE_BLOCKING = 0, WRITE_NON_BLOCKING = 1;
    public static final int SUCCESS = 0, ERROR = -1, ERROR_BAD_VALUE = -2, ERROR_INVALID_OPERATION = -3, ERROR_DEAD_OBJECT = -6;
    public static final int PERFORMANCE_MODE_NONE = 0, PERFORMANCE_MODE_LOW_LATENCY = 1, PERFORMANCE_MODE_POWER_SAVING = 2;
    public static final int NATIVE_RATE = 48000;

    public interface OnPlaybackPositionUpdateListener { void onMarkerReached(AudioTrack t); void onPeriodicNotification(AudioTrack t); }

    private final int mRate, mChannels, mEncoding, mMask, mMode, mBufBytes, mStream;
    private final AudioAttributes mAttrs;
    private Audio.Pcm mPcm;
    private int mState = STATE_INITIALIZED, mPlay = PLAYSTATE_STOPPED;
    private long mHeadBase;
    private float mVol = 1f;
    private byte[] mStatic; private int mStaticLen, mLoopStart, mLoopEnd, mLoops;
    private Thread mStaticThread; private volatile boolean mStaticStop;
    private int mSession = 1;

    public AudioTrack(int streamType, int sampleRate, int channelConfig, int audioFormat, int bufferSizeInBytes, int mode) {
        this(streamType, null, sampleRate, channelConfig, audioFormat, bufferSizeInBytes, mode);
    }
    public AudioTrack(int streamType, int sampleRate, int channelConfig, int audioFormat, int bufferSizeInBytes, int mode, int sessionId) {
        this(streamType, sampleRate, channelConfig, audioFormat, bufferSizeInBytes, mode); mSession = sessionId;
    }
    public AudioTrack(AudioAttributes attributes, AudioFormat format, int bufferSizeInBytes, int mode, int sessionId) {
        this(3, attributes, format.getSampleRate(), format.getIndexMaskOr(), format.getEncoding(), bufferSizeInBytes, mode); mSession = sessionId;
    }
    private AudioTrack(int stream, AudioAttributes attrs, int rate, int mask, int enc, int bufBytes, int mode) {
        mStream = stream; mAttrs = attrs;
        mRate = rate <= 0 ? NATIVE_RATE : rate; mMask = mask; mChannels = AudioFormat.channels(mask);
        mEncoding = enc == AudioFormat.ENCODING_DEFAULT ? AudioFormat.ENCODING_PCM_16BIT : enc;
        mMode = mode; mBufBytes = bufBytes > 0 ? bufBytes : getMinBufferSize(mRate, mask, mEncoding);
        if (mode == MODE_STATIC) mState = STATE_NO_STATIC_DATA;
    }

    public static int getMinBufferSize(int sampleRate, int channelConfig, int audioFormat) {
        if (sampleRate <= 0) return ERROR_BAD_VALUE;
        int frames = Math.max(256, sampleRate / 25);   // about 40 ms, as phones report
        return frames * AudioFormat.channels(channelConfig) * AudioFormat.bytes(audioFormat == AudioFormat.ENCODING_DEFAULT ? AudioFormat.ENCODING_PCM_16BIT : audioFormat);
    }
    public static int getNativeOutputSampleRate(int streamType) { return NATIVE_RATE; }
    public static float getMinVolume() { return 0f; }
    public static float getMaxVolume() { return 1f; }

    private int frameBytes() { return mChannels * AudioFormat.bytes(mEncoding); }
    private synchronized Audio.Pcm pcm() {
        if (mPcm == null) { mPcm = Droid.be.audio().openPcm(mRate, mChannels, Math.max(1024, mBufBytes / Math.max(1, frameBytes()))); mPcm.setVolume(mVol); }
        return mPcm;
    }

    public int getState() { return mState; }
    public int getPlayState() { return mPlay; }
    public int getSampleRate() { return mRate; }
    public int getPlaybackRate() { return mRate; }
    public int setPlaybackRate(int r) { return SUCCESS; }
    public int getChannelCount() { return mChannels; }
    public int getChannelConfiguration() { return mMask; }
    public int getAudioFormat() { return mEncoding; }
    public AudioFormat getFormat() { return new AudioFormat.Builder().setEncoding(mEncoding).setSampleRate(mRate).setChannelMask(mMask).build(); }
    public int getStreamType() { return mStream; }
    public int getAudioSessionId() { return mSession; }
    public int getBufferSizeInFrames() { return mBufBytes / Math.max(1, frameBytes()); }
    public int getBufferCapacityInFrames() { return getBufferSizeInFrames(); }
    public int setBufferSizeInFrames(int f) { return getBufferSizeInFrames(); }
    public int getUnderrunCount() { return 0; }
    public int getPerformanceMode() { return PERFORMANCE_MODE_NONE; }
    public int getPlaybackHeadPosition() { return mPcm == null ? 0 : (int) (mPcm.framesPlayed() - mHeadBase); }
    public boolean getTimestamp(AudioTimestamp ts) { if (mPcm == null) return false; ts.framePosition = getPlaybackHeadPosition(); ts.nanoTime = System.nanoTime(); return true; }
    public int setVolume(float v) { mVol = Math.max(0f, Math.min(1f, v)); if (mPcm != null) mPcm.setVolume(mVol); return SUCCESS; }
    @Deprecated public int setStereoVolume(float l, float r) { return setVolume(Math.max(l, r)); }
    public int setNotificationMarkerPosition(int f) { return SUCCESS; }
    public int setPositionNotificationPeriod(int f) { return SUCCESS; }
    public void setPlaybackPositionUpdateListener(OnPlaybackPositionUpdateListener l) {}
    public void setPlaybackPositionUpdateListener(OnPlaybackPositionUpdateListener l, android.os.Handler h) {}
    public PlaybackParams getPlaybackParams() { return new PlaybackParams(); }
    public void setPlaybackParams(PlaybackParams p) {}
    public int attachAuxEffect(int id) { return SUCCESS; }
    public AudioDeviceInfo getRoutedDevice() { return new AudioDeviceInfo(AudioDeviceInfo.TYPE_BUILTIN_SPEAKER); }
    public boolean setPreferredDevice(AudioDeviceInfo d) { return true; }
    public AudioDeviceInfo getPreferredDevice() { return null; }
    public void setOffloadDelayPadding(int delay, int padding) {}
    public boolean isOffloadedPlayback() { return false; }
    public int setAuxEffectSendLevel(float l) { return SUCCESS; }

    public void play() {
        if (mState == STATE_UNINITIALIZED) throw new IllegalStateException("play() called on uninitialized AudioTrack.");
        pcm().play(); mPlay = PLAYSTATE_PLAYING;
        if (mMode == MODE_STATIC && mStatic != null && (mStaticThread == null || !mStaticThread.isAlive())) startStatic();
    }
    public void pause() { if (mPcm != null) mPcm.pause(); mPlay = PLAYSTATE_PAUSED; }
    public void stop() {
        mStaticStop = true;
        if (mPcm != null) { mPcm.pause(); mPcm.flush(); mHeadBase = mPcm.framesPlayed(); }
        mPlay = PLAYSTATE_STOPPED;
    }
    public void flush() { if (mPcm != null && mPlay != PLAYSTATE_PLAYING) mPcm.flush(); }
    public void release() { mStaticStop = true; if (mPcm != null) mPcm.release(); mPcm = null; mState = STATE_UNINITIALIZED; mPlay = PLAYSTATE_STOPPED; }
    public int setLoopPoints(int startFrame, int endFrame, int loopCount) { mLoopStart = startFrame; mLoopEnd = endFrame; mLoops = loopCount; return SUCCESS; }
    public int reloadStaticData() { return SUCCESS; }
    /** every block of sound goes through the app's audio effects (lab.droid.AudioFx) on its way to the speaker */
    private final lab.droid.AudioFx.Chain mFx = new lab.droid.AudioFx.Chain();
    private void out(float[] f, int frames) { mFx.process(f, frames, mChannels, mRate, mSession); pcm().write(f, frames); }

    // ---- writes ----
    public int write(byte[] d, int off, int size) { return write(d, off, size, WRITE_BLOCKING); }
    public int write(byte[] d, int off, int size, int mode) {
        if (mState == STATE_UNINITIALIZED) return ERROR_INVALID_OPERATION;
        if (d == null || off < 0 || size < 0 || off + size > d.length) return ERROR_BAD_VALUE;
        if (mMode == MODE_STATIC) return keepStatic(d, off, size);
        int bps = AudioFormat.bytes(mEncoding), frames = allow(size / frameBytes(), mode);
        float[] f = new float[frames * mChannels];
        ByteBuffer b = ByteBuffer.wrap(d, off, size).order(ByteOrder.LITTLE_ENDIAN);
        for (int i = 0; i < f.length; i++) f[i] = sample(b, bps);
        if (frames > 0) out(f, frames);
        return frames * frameBytes();
    }
    public int write(short[] d, int off, int size) { return write(d, off, size, WRITE_BLOCKING); }
    public int write(short[] d, int off, int size, int mode) {
        if (mState == STATE_UNINITIALIZED) return ERROR_INVALID_OPERATION;
        if (d == null || off < 0 || size < 0 || off + size > d.length) return ERROR_BAD_VALUE;
        if (mMode == MODE_STATIC) { byte[] b = new byte[size * 2]; for (int i = 0; i < size; i++) { b[2 * i] = (byte) d[off + i]; b[2 * i + 1] = (byte) (d[off + i] >> 8); } keepStatic(b, 0, b.length); return size; }
        int frames = allow(size / mChannels, mode);
        float[] f = new float[frames * mChannels];
        for (int i = 0; i < f.length; i++) f[i] = d[off + i] / 32768f;
        if (frames > 0) out(f, frames);
        return frames * mChannels;
    }
    public int write(float[] d, int off, int size, int mode) {
        if (mState == STATE_UNINITIALIZED) return ERROR_INVALID_OPERATION;
        if (d == null || off < 0 || size < 0 || off + size > d.length) return ERROR_BAD_VALUE;
        if (mMode == MODE_STATIC) { byte[] b = new byte[size * 2]; for (int i = 0; i < size; i++) { short s = (short) Math.max(-32768, Math.min(32767, Math.round(d[off + i] * 32767f))); b[2 * i] = (byte) s; b[2 * i + 1] = (byte) (s >> 8); } keepStatic(b, 0, b.length); return size; }
        int frames = allow(size / mChannels, mode);
        float[] f = new float[frames * mChannels];
        System.arraycopy(d, off, f, 0, f.length);
        if (frames > 0) out(f, frames);
        return frames * mChannels;
    }
    public int write(ByteBuffer buf, int size, int mode) {
        if (buf == null || size < 0 || size > buf.remaining()) return ERROR_BAD_VALUE;
        byte[] b = new byte[size]; buf.duplicate().get(b);
        int n = write(b, 0, size, mode);
        if (n > 0) buf.position(buf.position() + n);   // only what was taken, as Android: a non-blocking write may take part
        return n;
    }
    /** how many of these frames a write takes now: all for a blocking write, only what fits for a non-blocking one */
    /** a non-blocking write takes what fits, but not crumbs: under 10 ms of room it takes nothing, so the sound system isn't fed thousands of tiny buffers */
    private int allow(int frames, int mode) {
        if (mode != WRITE_NON_BLOCKING) return frames;
        int room = Math.max(0, pcm().space()), least = Math.max(1, mRate / 100);
        if (room < frames && room < least) return 0;
        return Math.min(frames, room);
    }
    public int write(ByteBuffer buf, int size, int mode, long timestamp) { return write(buf, size, mode); }

    private float sample(ByteBuffer b, int bps) {
        switch (mEncoding) {
            case AudioFormat.ENCODING_PCM_8BIT: return ((b.get() & 0xff) - 128) / 128f;
            case AudioFormat.ENCODING_PCM_FLOAT: return b.getFloat();
            case AudioFormat.ENCODING_PCM_32BIT: return b.getInt() / 2147483648f;
            case AudioFormat.ENCODING_PCM_24BIT_PACKED: { int lo = b.get() & 0xff, mid = b.get() & 0xff, hi = b.get(); return ((hi << 16) | (mid << 8) | lo) / 8388608f; }
            default: return b.getShort() / 32768f;
        }
    }
    private int keepStatic(byte[] d, int off, int size) {
        if (mStatic == null) mStatic = new byte[Math.max(mBufBytes, size)];
        int n = Math.min(size, mStatic.length - mStaticLen);
        System.arraycopy(d, off, mStatic, mStaticLen, n); mStaticLen += n;
        mState = STATE_INITIALIZED;
        return n;
    }
    private void playStatic(int from, int to) {
        if (mStaticStop || to <= from) return;
        int fb = frameBytes(), bps = AudioFormat.bytes(mEncoding);
        ByteBuffer b = ByteBuffer.wrap(mStatic, from * fb, (to - from) * fb).order(ByteOrder.LITTLE_ENDIAN);
        float[] f = new float[(to - from) * mChannels];
        for (int i = 0; i < f.length; i++) f[i] = sample(b, bps);
        out(f, to - from);
    }
    private void startStatic() {
        mStaticStop = false;
        mStaticThread = new Thread("AudioTrack static") { public void run() {
            int total = mStaticLen / frameBytes();
            if (mLoops == 0) { playStatic(0, total); return; }
            int ls = Math.max(0, Math.min(mLoopStart, total)), le = mLoopEnd > ls ? Math.min(mLoopEnd, total) : total;
            playStatic(0, le);
            for (int n = mLoops; !mStaticStop && (n < 0 || n > 0); n = n < 0 ? n : n - 1) playStatic(ls, le);
            playStatic(le, total);
        }};
        mStaticThread.setDaemon(true);
        mStaticThread.start();
    }

    public static class Builder {
        private AudioAttributes mA; private AudioFormat mF = new AudioFormat(); private int mBuf, mMode = MODE_STREAM, mSession = 1;
        public Builder() {}
        public Builder setAudioAttributes(AudioAttributes a) { mA = a; return this; }
        public Builder setAudioFormat(AudioFormat f) { mF = f; return this; }
        public Builder setBufferSizeInBytes(int b) { mBuf = b; return this; }
        public Builder setTransferMode(int m) { mMode = m; return this; }
        public Builder setSessionId(int s) { mSession = s; return this; }
        public Builder setPerformanceMode(int m) { return this; }
        public Builder setOffloadedPlayback(boolean o) { return this; }
        public AudioTrack build() { return new AudioTrack(mA, mF, mBuf, mMode, mSession); }
    }
}
