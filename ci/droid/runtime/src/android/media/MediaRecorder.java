package android.media;

import android.view.Surface;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import lab.droid.Audio;
import lab.droid.Av;
import lab.droid.Droid;
import lab.droid.FdFiles;

/**
 * Recording sound to a file (voice notes, dictaphones, messaging apps). The platform records AAC: on iPhone through
 * AVAudioRecorder, which asks the person for the microphone the first time. AMR and other old voice formats are
 * written as AAC too (every player on iPhone and Android reads it). Video comes from the camera (camera2 sends frames
 * to getSurface(); the old camera API is recorded while it streams) into the platform's video writer, H.264 in MP4.
 */
public class MediaRecorder {
    public static final class AudioSource {
        public static final int DEFAULT = 0, MIC = 1, VOICE_UPLINK = 2, VOICE_DOWNLINK = 3, VOICE_CALL = 4, CAMCORDER = 5,
            VOICE_RECOGNITION = 6, VOICE_COMMUNICATION = 7, REMOTE_SUBMIX = 8, UNPROCESSED = 9, VOICE_PERFORMANCE = 10;
        private AudioSource() {}
    }
    public static final class VideoSource { public static final int DEFAULT = 0, CAMERA = 1, SURFACE = 2; private VideoSource() {} }
    public static final class OutputFormat {
        public static final int DEFAULT = 0, THREE_GPP = 1, MPEG_4 = 2, RAW_AMR = 3, AMR_NB = 3, AMR_WB = 4, AAC_ADIF = 5, AAC_ADTS = 6,
            MPEG_2_TS = 8, WEBM = 9, HEIF = 10, OGG = 11;
        private OutputFormat() {}
    }
    public static final class AudioEncoder { public static final int DEFAULT = 0, AMR_NB = 1, AMR_WB = 2, AAC = 3, HE_AAC = 4, AAC_ELD = 5, VORBIS = 6, OPUS = 7; private AudioEncoder() {} }
    public static final class VideoEncoder { public static final int DEFAULT = 0, H263 = 1, H264 = 2, MPEG_4_SP = 3, VP8 = 4, HEVC = 5, VP9 = 6, DOLBY_VISION = 7, AV1 = 8; private VideoEncoder() {} }

    public interface OnInfoListener { void onInfo(MediaRecorder mr, int what, int extra); }
    public interface OnErrorListener { void onError(MediaRecorder mr, int what, int extra); }
    public static final int MEDIA_RECORDER_INFO_UNKNOWN = 1, MEDIA_RECORDER_INFO_MAX_DURATION_REACHED = 800, MEDIA_RECORDER_INFO_MAX_FILESIZE_REACHED = 801,
        MEDIA_RECORDER_INFO_MAX_FILESIZE_APPROACHING = 802, MEDIA_RECORDER_INFO_NEXT_OUTPUT_FILE_STARTED = 803;
    public static final int MEDIA_RECORDER_ERROR_UNKNOWN = 1, MEDIA_ERROR_SERVER_DIED = 100;

    private int mAudioSource = -1, mVideoSource = -1, mFormat = OutputFormat.DEFAULT, mAudioEncoder = AudioEncoder.DEFAULT, mVideoEncoder = VideoEncoder.DEFAULT;
    private int mRate, mChannels = 1, mAudioBitRate, mVideoBitRate, mFps = 30, mVw = 1280, mVh = 720, mOrientation, mMaxMs;
    private long mMaxBytes;
    private String mPath;
    private Audio.Recorder mAudio;
    private boolean mPrepared, mStarted, mPaused;
    private int mGen;
    private OnInfoListener mOnInfo; private OnErrorListener mOnError;
    Object lab$camera;   // android.hardware.Camera given with setCamera, for the camera's own video source

    /** camera frames for the video writer: camera2 sends them to getSurface(), the old camera API while recording */
    private final class Frames implements lab.droid.Av.Frames, lab.droid.FrameTarget {
        public void frame(lab.droid.Av.Frame f) { Av.VideoWriter w = mWriter; if (w != null && mStarted && !mPaused) w.frame(f); }
        public int width() { return mVw; }
        public int height() { return mVh; }
    }
    private Av.VideoWriter mWriter;
    private final Frames mFrames = new Frames();
    private Surface mSurface;

    /** whether this device can record video at all (CamcorderProfile asks) */
    static boolean lab$canRecordVideo() {
        Av.VideoWriter w = Droid.be.av().openVideoWriter(new File(System.getProperty("java.io.tmpdir", "/tmp"), "probe.mp4").getAbsolutePath(), 30, 0, false, 0);
        if (w == null) return false;
        w.release();
        return true;
    }

    public MediaRecorder() {}
    public MediaRecorder(android.content.Context c) {}

    // ---- setup ----
    public void setAudioSource(int s) { mAudioSource = s; }
    public void setVideoSource(int s) { mVideoSource = s; }
    public void setOutputFormat(int f) { mFormat = f; }
    public void setAudioEncoder(int e) { mAudioEncoder = e; }
    public void setVideoEncoder(int e) { mVideoEncoder = e; }
    public void setAudioSamplingRate(int r) { mRate = r; }
    public void setAudioChannels(int n) { if (n <= 0) throw new IllegalArgumentException("Number of channels is not positive"); mChannels = n; }
    public void setAudioEncodingBitRate(int b) { if (b <= 0) throw new IllegalArgumentException("Audio encoding bit rate is not positive"); mAudioBitRate = b; }
    public void setVideoEncodingBitRate(int b) { if (b <= 0) throw new IllegalArgumentException("Video encoding bit rate is not positive"); mVideoBitRate = b; }
    public void setVideoFrameRate(int fps) { mFps = fps > 0 ? fps : 30; }
    public void setVideoSize(int w, int h) { mVw = w; mVh = h; }
    public void setVideoEncodingProfileLevel(int profile, int level) {}
    public void setCaptureRate(double fps) {}
    public void setOrientationHint(int degrees) { mOrientation = degrees; }
    public void setLocation(float lat, float lon) {}
    public void setMaxDuration(int ms) { mMaxMs = ms; }
    public void setMaxFileSize(long bytes) { mMaxBytes = bytes; }
    public void setPreviewDisplay(Surface s) {}
    public void setInputSurface(Surface s) {}
    public void setPrivacySensitive(boolean b) {}
    public boolean isPrivacySensitive() { return false; }
    public boolean setPreferredDevice(AudioDeviceInfo d) { return true; }
    public AudioDeviceInfo getRoutedDevice() { return null; }
    @SuppressWarnings("deprecation")
    public void setCamera(android.hardware.Camera c) { lab$camera = c; }
    public void setProfile(CamcorderProfile p) {
        setOutputFormat(p.fileFormat);
        if (mVideoSource >= 0) { setVideoFrameRate(p.videoFrameRate); setVideoSize(p.videoFrameWidth, p.videoFrameHeight); setVideoEncodingBitRate(p.videoBitRate); setVideoEncoder(p.videoCodec); }
        if (mAudioSource >= 0) { setAudioEncodingBitRate(p.audioBitRate); setAudioChannels(p.audioChannels); setAudioSamplingRate(p.audioSampleRate); setAudioEncoder(p.audioCodec); }
    }
    public void setOutputFile(String path) { mPath = path != null && path.startsWith("file://") ? path.substring(7) : path; }
    public void setOutputFile(File f) { mPath = f == null ? null : f.getAbsolutePath(); }
    public void setOutputFile(FileDescriptor fd) {
        File f = FdFiles.of(fd);
        if (f == null) Droid.log("MediaRecorder: file descriptor of unknown file");
        mPath = f == null ? null : f.getAbsolutePath();
    }
    public void setNextOutputFile(File f) {}
    public void setNextOutputFile(FileDescriptor fd) {}
    public void setOnInfoListener(OnInfoListener l) { mOnInfo = l; }
    public void setOnErrorListener(OnErrorListener l) { mOnError = l; }

    public static final int getAudioSourceMax() { return AudioSource.VOICE_PERFORMANCE; }

    // ---- recording ----
    public void prepare() throws IOException {
        if (mPath == null) throw new IOException("No valid output file");
        if (mAudioSource < 0 && mVideoSource < 0) throw new IllegalStateException("no audio or video source set");
        if (mVideoSource >= 0) {
            mWriter = Droid.be.av().openVideoWriter(mPath, mFps, mVideoBitRate, mAudioSource >= 0, mOrientation);
            if (mWriter == null) throw new IOException("video recording is not available on this device");
            if (mVideoSource == VideoSource.SURFACE) mSurface = Surface.lab$forReader(mFrames);
            else if (!(lab$camera instanceof android.hardware.Camera)) Droid.log("MediaRecorder: camera video source without setCamera: the next camera that streams is recorded");
        } else {
            int rate = mRate > 0 ? mRate : mAudioEncoder == AudioEncoder.AMR_NB || mFormat == OutputFormat.AMR_NB ? 8000 : mAudioEncoder == AudioEncoder.AMR_WB || mFormat == OutputFormat.AMR_WB ? 16000 : 44100;
            if (mAudioEncoder == AudioEncoder.AMR_NB || mAudioEncoder == AudioEncoder.AMR_WB || mAudioEncoder == AudioEncoder.OPUS || mAudioEncoder == AudioEncoder.VORBIS)
                Droid.log("droid-note: MediaRecorder writes AAC in place of audio encoder " + mAudioEncoder);
            try { mAudio = Droid.be.audio().openRecorder(mPath, rate, Math.min(2, mChannels), mAudioBitRate); }
            catch (RuntimeException e) { throw new IOException("prepare failed: " + e.getMessage()); }
        }
        mPrepared = true;
    }
    public Surface getSurface() {
        if (!mPrepared) throw new IllegalStateException("getSurface called before prepare");
        if (mVideoSource != VideoSource.SURFACE || mSurface == null) throw new IllegalStateException("getSurface needs the surface video source");
        return mSurface;
    }
    public void start() {
        if (!mPrepared || mStarted) throw new IllegalStateException("start called in an invalid state");
        if (mWriter == null && !mAudio.start()) throw new RuntimeException("start failed.");
        mStarted = true; mPaused = false;
        if (mWriter != null && mVideoSource != VideoSource.SURFACE) { lab.droid.CameraFrames.listen(lab$camera, mFrames); if (lab$camera instanceof android.hardware.Camera) ((android.hardware.Camera) lab$camera).lab$recordingStarted(); Droid.log("MediaRecorder: recording " + (lab$camera != null ? "its camera" : "the next camera that streams") + " to " + mPath); }
        final int gen = ++mGen;
        if (mMaxMs > 0) Droid.be.post(new Runnable() { public void run() {
            if (gen != mGen || !mStarted) return;
            Droid.log("MediaRecorder: max duration reached");
            final OnInfoListener l = mOnInfo;
            if (l != null) l.onInfo(MediaRecorder.this, MEDIA_RECORDER_INFO_MAX_DURATION_REACHED, 0);
            else try { stop(); } catch (RuntimeException e) {}
        }}, mMaxMs);
    }
    public void pause() {
        if (!mStarted) throw new IllegalStateException("pause called before start");
        if (mPaused) return;
        mPaused = true;
        if (mWriter != null) mWriter.pause(); else mAudio.pause();
    }
    public void resume() {
        if (!mStarted) throw new IllegalStateException("resume called before start");
        if (!mPaused) return;
        mPaused = false;
        if (mWriter != null) mWriter.resume(); else mAudio.resume();
    }
    public void stop() {
        if (!mStarted) throw new IllegalStateException("stop called before start");
        mStarted = false; mGen++;
        if (mWriter != null) {
            if (mVideoSource != VideoSource.SURFACE) { lab.droid.CameraFrames.stop(mFrames); if (lab$camera instanceof android.hardware.Camera) ((android.hardware.Camera) lab$camera).lab$recordingStopped(); }
            // Android's stop returns with the file complete: wait for the writer (it finishes off the main thread)
            final java.util.concurrent.CountDownLatch done = new java.util.concurrent.CountDownLatch(1);
            final String[] why = { null };
            mWriter.finish(new Av.Failure() { public void failed(String w) { why[0] = w; done.countDown(); } });
            try { done.await(10, java.util.concurrent.TimeUnit.SECONDS); } catch (InterruptedException e) {}
            mWriter = null;
            mPrepared = false;
            if (why[0] != null) { Droid.log("MediaRecorder: " + why[0]); throw new RuntimeException("stop failed."); }
            return;
        }
        mAudio.stop();
        mPrepared = false;
    }
    public void reset() {
        if (mStarted) try { stop(); } catch (RuntimeException e) {}
        if (mAudio != null) mAudio.release();
        if (mWriter != null) mWriter.release();
        if (mVideoSource >= 0 && mVideoSource != VideoSource.SURFACE) { lab.droid.CameraFrames.stop(mFrames); if (lab$camera instanceof android.hardware.Camera) ((android.hardware.Camera) lab$camera).lab$recordingStopped(); }
        if (mSurface != null) mSurface.release();
        mAudio = null; mWriter = null; mSurface = null; mPrepared = mStarted = mPaused = false;
        mAudioSource = mVideoSource = -1; mFormat = OutputFormat.DEFAULT; mAudioEncoder = AudioEncoder.DEFAULT; mVideoEncoder = VideoEncoder.DEFAULT;
        mRate = 0; mChannels = 1; mAudioBitRate = mVideoBitRate = 0; mFps = 30; mVw = 1280; mVh = 720; mOrientation = 0; mMaxMs = 0; mMaxBytes = 0; mPath = null; lab$camera = null;
    }
    public void release() { reset(); mOnInfo = null; mOnError = null; }
    public int getMaxAmplitude() {
        if (!mPrepared) throw new IllegalStateException("getMaxAmplitude called before prepare");
        return mAudio == null ? 0 : mAudio.maxAmplitude();
    }
    public android.os.PersistableBundle getMetrics() { return new android.os.PersistableBundle(); }
    /** the camera code reports a failed video recording here */
    public void lab$error(String why) {
        Droid.log("MediaRecorder error: " + why);
        final OnErrorListener l = mOnError;
        if (l != null) Droid.be.post(new Runnable() { public void run() { l.onError(MediaRecorder.this, MEDIA_RECORDER_ERROR_UNKNOWN, 0); } }, 0);
    }
    @Override protected void finalize() throws Throwable { try { if (mAudio != null) mAudio.release(); if (mWriter != null) mWriter.release(); } finally { super.finalize(); } }
}
