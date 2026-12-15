package android.media;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import lab.droid.Audio;
import lab.droid.Droid;

/**
 * Raw sound from the microphone (voice notes, tuners, speech input). The platform's microphone gives float samples at
 * the asked rate; reads turn them into 8-bit, 16-bit or float PCM as the app asked. On iPhone the person is asked for
 * the microphone the first time recording starts.
 */
public class AudioRecord {
    public static final int STATE_UNINITIALIZED = 0, STATE_INITIALIZED = 1;
    public static final int RECORDSTATE_STOPPED = 1, RECORDSTATE_RECORDING = 3;
    public static final int SUCCESS = 0, ERROR = -1, ERROR_BAD_VALUE = -2, ERROR_INVALID_OPERATION = -3, ERROR_DEAD_OBJECT = -6;
    public static final int READ_BLOCKING = 0, READ_NON_BLOCKING = 1;

    public interface OnRecordPositionUpdateListener {
        void onMarkerReached(AudioRecord recorder);
        void onPeriodicNotification(AudioRecord recorder);
    }

    public static class Builder {
        private int mSource = MediaRecorder.AudioSource.DEFAULT, mBuffer;
        private AudioFormat mFormat;
        public Builder() {}
        public Builder setAudioSource(int s) { mSource = s; return this; }
        public Builder setAudioFormat(AudioFormat f) { mFormat = f; return this; }
        public Builder setBufferSizeInBytes(int n) { if (n <= 0) throw new IllegalArgumentException("Invalid buffer size " + n); mBuffer = n; return this; }
        public Builder setAudioAttributes(AudioAttributes a) { return this; }
        public Builder setAudioPlaybackCaptureConfig(Object c) { return this; }
        public Builder setContext(android.content.Context c) { return this; }
        public Builder setPrivacySensitive(boolean b) { return this; }
        public AudioRecord build() {
            AudioFormat f = mFormat != null ? mFormat : new AudioFormat.Builder().setSampleRate(44100).setChannelMask(AudioFormat.CHANNEL_IN_MONO).setEncoding(AudioFormat.ENCODING_PCM_16BIT).build();
            int rate = f.getSampleRate() > 0 ? f.getSampleRate() : 44100;
            int mask = f.getChannelMask() == AudioFormat.CHANNEL_OUT_STEREO ? AudioFormat.CHANNEL_IN_MONO : f.getChannelMask();
            int enc = f.getEncoding();
            int buf = mBuffer > 0 ? mBuffer : getMinBufferSize(rate, mask, enc);
            return new AudioRecord(mSource, rate, mask, enc, buf);
        }
    }

    private final int mSource, mRate, mChannels, mMask, mEncoding, mBufferBytes;
    private int mState, mRecState = RECORDSTATE_STOPPED, mSession = 1;
    private Audio.Mic mMic;
    private float[] mScratch = new float[0];
    private OnRecordPositionUpdateListener mListener;
    private int mPeriod, mMarker; private long mFramesRead;

    public AudioRecord(int audioSource, int sampleRateInHz, int channelConfig, int audioFormat, int bufferSizeInBytes) {
        mSource = audioSource;
        mRate = sampleRateInHz > 0 ? sampleRateInHz : 44100;
        mMask = channelConfig;
        mChannels = channelConfig == AudioFormat.CHANNEL_IN_DEFAULT ? 1 : AudioFormat.channels(channelConfig);
        mEncoding = audioFormat == AudioFormat.ENCODING_DEFAULT ? AudioFormat.ENCODING_PCM_16BIT : audioFormat;
        mBufferBytes = bufferSizeInBytes;
        if (mEncoding != AudioFormat.ENCODING_PCM_16BIT && mEncoding != AudioFormat.ENCODING_PCM_8BIT && mEncoding != AudioFormat.ENCODING_PCM_FLOAT) {
            Droid.log("AudioRecord: encoding " + audioFormat + " not supported"); return;
        }
        if (mChannels > 2 || bufferSizeInBytes <= 0) return;
        mMic = Droid.be.audio().openMic(mRate, mChannels);
        mState = STATE_INITIALIZED;
    }

    public static int getMinBufferSize(int sampleRateInHz, int channelConfig, int audioFormat) {
        if (sampleRateInHz < 4000 || sampleRateInHz > 192000) return ERROR_BAD_VALUE;
        int ch = channelConfig == AudioFormat.CHANNEL_IN_DEFAULT ? 1 : AudioFormat.channels(channelConfig);
        if (ch > 2) return ERROR_BAD_VALUE;
        int enc = audioFormat == AudioFormat.ENCODING_DEFAULT ? AudioFormat.ENCODING_PCM_16BIT : audioFormat;
        if (enc != AudioFormat.ENCODING_PCM_16BIT && enc != AudioFormat.ENCODING_PCM_8BIT && enc != AudioFormat.ENCODING_PCM_FLOAT) return ERROR_BAD_VALUE;
        int frames = Math.max(256, sampleRateInHz / 25);   // 40 ms, close to what phones report
        return frames * ch * AudioFormat.bytes(enc);
    }

    // ---- recording ----
    public void startRecording() {
        if (mState != STATE_INITIALIZED) throw new IllegalStateException("startRecording() called on an uninitialized AudioRecord.");
        if (mMic.start()) mRecState = RECORDSTATE_RECORDING;
        else Droid.log("AudioRecord: the microphone did not start");
    }
    public void stop() {
        if (mState != STATE_INITIALIZED) throw new IllegalStateException("stop() called on an uninitialized AudioRecord.");
        mMic.stop(); mRecState = RECORDSTATE_STOPPED;
    }
    public void release() { if (mMic != null) mMic.release(); mMic = null; mState = STATE_UNINITIALIZED; mRecState = RECORDSTATE_STOPPED; }

    private int pull(int frames, boolean blocking) {
        if (mState != STATE_INITIALIZED) return ERROR_INVALID_OPERATION;
        if (mRecState != RECORDSTATE_RECORDING) return 0;
        if (mScratch.length < frames * mChannels) mScratch = new float[frames * mChannels];
        int got = 0;
        // a blocking read fills the whole request, as on Android
        while (got < frames) {
            int n = readInto(got, frames - got, blocking);
            if (n <= 0) break;
            got += n;
            if (!blocking) break;
        }
        mFramesRead += got;
        notifyPosition();
        return got;
    }
    private int readInto(int at, int frames, boolean blocking) {
        if (at == 0) return mMic.read(mScratch, frames, blocking);
        float[] tmp = new float[frames * mChannels];
        int n = mMic.read(tmp, frames, blocking);
        if (n > 0) System.arraycopy(tmp, 0, mScratch, at * mChannels, n * mChannels);
        return n;
    }
    private void notifyPosition() {
        final OnRecordPositionUpdateListener l = mListener; if (l == null) return;
        if (mPeriod > 0 && mFramesRead / mPeriod != (mFramesRead - 1) / mPeriod) Droid.be.post(new Runnable() { public void run() { l.onPeriodicNotification(AudioRecord.this); } }, 0);
        if (mMarker > 0 && mFramesRead >= mMarker) { mMarker = 0; Droid.be.post(new Runnable() { public void run() { l.onMarkerReached(AudioRecord.this); } }, 0); }
    }
    private static short s16(float v) { int x = Math.round(v * 32767f); return (short) (x > 32767 ? 32767 : x < -32768 ? -32768 : x); }

    public int read(short[] audioData, int offsetInShorts, int sizeInShorts) { return read(audioData, offsetInShorts, sizeInShorts, READ_BLOCKING); }
    public int read(short[] audioData, int offsetInShorts, int sizeInShorts, int readMode) {
        if (audioData == null || offsetInShorts < 0 || sizeInShorts < 0 || offsetInShorts + sizeInShorts > audioData.length) return ERROR_BAD_VALUE;
        if (mEncoding != AudioFormat.ENCODING_PCM_16BIT) return ERROR_INVALID_OPERATION;
        int n = pull(sizeInShorts / mChannels, readMode == READ_BLOCKING); if (n <= 0) return n;
        for (int i = 0; i < n * mChannels; i++) audioData[offsetInShorts + i] = s16(mScratch[i]);
        return n * mChannels;
    }
    public int read(byte[] audioData, int offsetInBytes, int sizeInBytes) { return read(audioData, offsetInBytes, sizeInBytes, READ_BLOCKING); }
    public int read(byte[] audioData, int offsetInBytes, int sizeInBytes, int readMode) {
        if (audioData == null || offsetInBytes < 0 || sizeInBytes < 0 || offsetInBytes + sizeInBytes > audioData.length) return ERROR_BAD_VALUE;
        int bps = AudioFormat.bytes(mEncoding);
        int n = pull(sizeInBytes / (bps * mChannels), readMode == READ_BLOCKING); if (n <= 0) return n;
        int o = offsetInBytes;
        for (int i = 0; i < n * mChannels; i++) {
            float v = mScratch[i];
            if (bps == 1) audioData[o++] = (byte) (Math.round(Math.max(-1f, Math.min(1f, v)) * 127f) + 128);
            else if (bps == 2) { short s = s16(v); audioData[o++] = (byte) s; audioData[o++] = (byte) (s >> 8); }
            else { int b = Float.floatToIntBits(v); audioData[o++] = (byte) b; audioData[o++] = (byte) (b >> 8); audioData[o++] = (byte) (b >> 16); audioData[o++] = (byte) (b >> 24); }
        }
        return n * mChannels * bps;
    }
    public int read(float[] audioData, int offsetInFloats, int sizeInFloats, int readMode) {
        if (audioData == null || offsetInFloats < 0 || sizeInFloats < 0 || offsetInFloats + sizeInFloats > audioData.length) return ERROR_BAD_VALUE;
        if (mEncoding != AudioFormat.ENCODING_PCM_FLOAT) return ERROR_INVALID_OPERATION;
        int n = pull(sizeInFloats / mChannels, readMode == READ_BLOCKING); if (n <= 0) return n;
        System.arraycopy(mScratch, 0, audioData, offsetInFloats, n * mChannels);
        return n * mChannels;
    }
    public int read(ByteBuffer audioBuffer, int sizeInBytes) { return read(audioBuffer, sizeInBytes, READ_BLOCKING); }
    public int read(ByteBuffer audioBuffer, int sizeInBytes, int readMode) {
        if (audioBuffer == null || sizeInBytes < 0) return ERROR_BAD_VALUE;
        int len = Math.min(sizeInBytes, audioBuffer.remaining());
        byte[] tmp = new byte[len];
        int n = read(tmp, 0, len, readMode);
        if (n > 0) { int p = audioBuffer.position(); ByteBuffer d = audioBuffer.duplicate().order(ByteOrder.nativeOrder()); d.put(tmp, 0, n); audioBuffer.position(p); }
        return n;
    }

    // ---- state ----
    public int getState() { return mState; }
    public int getRecordingState() { return mRecState; }
    public int getSampleRate() { return mRate; }
    public int getChannelCount() { return mChannels; }
    public int getChannelConfiguration() { return mMask; }
    public int getAudioFormat() { return mEncoding; }
    public int getAudioSource() { return mSource; }
    public int getAudioSessionId() { return mSession; }
    public int getBufferSizeInFrames() { return mBufferBytes / Math.max(1, mChannels * AudioFormat.bytes(mEncoding)); }
    public AudioFormat getFormat() { return new AudioFormat.Builder().setSampleRate(mRate).setChannelMask(mMask).setEncoding(mEncoding).build(); }
    public int getNotificationMarkerPosition() { return mMarker; }
    public int getPositionNotificationPeriod() { return mPeriod; }
    public int setNotificationMarkerPosition(int frames) { mMarker = frames; return SUCCESS; }
    public int setPositionNotificationPeriod(int frames) { mPeriod = frames; return SUCCESS; }
    public void setRecordPositionUpdateListener(OnRecordPositionUpdateListener l) { mListener = l; }
    public void setRecordPositionUpdateListener(OnRecordPositionUpdateListener l, android.os.Handler h) { mListener = l; }
    public boolean setPreferredDevice(AudioDeviceInfo d) { return true; }
    public AudioDeviceInfo getRoutedDevice() { return null; }
    public boolean isPrivacySensitive() { return false; }
    @Override protected void finalize() throws Throwable { try { release(); } finally { super.finalize(); } }
}
