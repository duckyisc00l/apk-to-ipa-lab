package android.media;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import lab.droid.Audio;
import lab.droid.Droid;
import lab.droid.FdFiles;

/** Audio and video files and streams through the platform player (AVPlayer on iPhone; video shows in the SurfaceView or TextureView given). Listeners are called on the main thread. */
public class MediaPlayer {
    public static final int MEDIA_ERROR_UNKNOWN = 1, MEDIA_ERROR_SERVER_DIED = 100, MEDIA_ERROR_IO = -1004, MEDIA_ERROR_MALFORMED = -1007, MEDIA_ERROR_UNSUPPORTED = -1010, MEDIA_ERROR_TIMED_OUT = -110;
    public static final int MEDIA_INFO_VIDEO_RENDERING_START = 3, MEDIA_INFO_UNKNOWN = 1, MEDIA_INFO_BUFFERING_START = 701, MEDIA_INFO_BUFFERING_END = 702, MEDIA_INFO_NOT_SEEKABLE = 801;
    public static final int SEEK_PREVIOUS_SYNC = 0, SEEK_NEXT_SYNC = 1, SEEK_CLOSEST_SYNC = 2, SEEK_CLOSEST = 3;

    public interface OnPreparedListener { void onPrepared(MediaPlayer mp); }
    public interface OnCompletionListener { void onCompletion(MediaPlayer mp); }
    public interface OnErrorListener { boolean onError(MediaPlayer mp, int what, int extra); }
    public interface OnInfoListener { boolean onInfo(MediaPlayer mp, int what, int extra); }
    public interface OnBufferingUpdateListener { void onBufferingUpdate(MediaPlayer mp, int percent); }
    public interface OnSeekCompleteListener { void onSeekComplete(MediaPlayer mp); }
    public interface OnVideoSizeChangedListener { void onVideoSizeChanged(MediaPlayer mp, int w, int h); }

    private String mSrc; private Audio.Player mP;
    private boolean mPrepared, mLooping; private float mVol = 1f, mSpeed = 1f; private int mSession = 1;
    private OnPreparedListener mOnPrepared; private OnCompletionListener mOnCompletion; private OnErrorListener mOnError;
    private OnVideoSizeChangedListener mOnSize; private lab.droid.Av.Sink mSink; private int mVw, mVh;
    private OnInfoListener mOnInfo; private OnBufferingUpdateListener mOnBuffering; private OnSeekCompleteListener mOnSeek;

    public MediaPlayer() {}
    public MediaPlayer(Context c) {}
    public static MediaPlayer create(Context c, int resid) {
        try { MediaPlayer m = new MediaPlayer(); AssetFileDescriptor a = c.getResources().openRawResourceFd(resid); m.mSrc = a.lab$file().getAbsolutePath(); m.prepare(); return m; }
        catch (Throwable t) { Droid.log("MediaPlayer.create: " + t); return null; }
    }
    public static MediaPlayer create(Context c, Uri u) { try { MediaPlayer m = new MediaPlayer(); m.setDataSource(c, u); m.prepare(); return m; } catch (Throwable t) { Droid.log("MediaPlayer.create: " + t); return null; } }
    public static MediaPlayer create(Context c, Uri u, android.view.SurfaceHolder h) { MediaPlayer m = create(c, u); if (m != null && h != null) m.setDisplay(h); return m; }
    public static MediaPlayer create(Context c, int resid, AudioAttributes a, int session) { return create(c, resid); }

    // ---- data sources ----
    public void setDataSource(String path) throws IOException {
        if (path == null) throw new IllegalArgumentException();
        if (path.startsWith("file://")) path = path.substring(7);
        mSrc = path;
    }
    public void setDataSource(Context c, Uri u) throws IOException { setDataSource(c, u, null); }
    public void setDataSource(Context c, Uri u, Map<String, String> headers) throws IOException {
        String s = u.getScheme();
        if ("file".equals(s)) { mSrc = u.getPath(); return; }
        if ("http".equals(s) || "https".equals(s)) { mSrc = u.toString(); return; }
        if ("android.resource".equals(s)) {
            java.util.List<String> seg = u.getPathSegments(); int id = 0;
            if (seg.size() == 1) id = Integer.parseInt(seg.get(0)); else if (seg.size() >= 2) id = c.getResources().getIdentifier(seg.get(1), seg.get(0), u.getAuthority());
            mSrc = c.getResources().openRawResourceFd(id).lab$file().getAbsolutePath(); return;
        }
        if ("content".equals(s)) {
            android.os.ParcelFileDescriptor pfd = c.getContentResolver().openFileDescriptor(u, "r");
            if (pfd != null && pfd.lab$file() != null) { mSrc = pfd.lab$file().getAbsolutePath(); return; }
        }
        if (s == null) { mSrc = u.toString(); return; }
        throw new IOException("can't play " + u);
    }
    public void setDataSource(Context c, Uri u, Map<String, String> headers, java.util.List<java.net.HttpCookie> cookies) throws IOException { setDataSource(c, u, headers); }
    public void setDataSource(String path, Map<String, String> headers) throws IOException { setDataSource(path); }
    public void setDataSource(FileDescriptor fd) throws IOException { setDataSource(fd, 0, Long.MAX_VALUE); }
    public void setDataSource(FileDescriptor fd, long offset, long length) throws IOException {
        File f = FdFiles.of(fd);
        if (f == null) throw new IOException("MediaPlayer: file descriptor of unknown file");
        mSrc = f.getAbsolutePath();
    }
    public void setDataSource(AssetFileDescriptor a) throws IOException { mSrc = a.lab$file().getAbsolutePath(); }
    public void setDataSource(MediaDataSource d) throws IOException { throw new IOException("MediaDataSource is not supported"); }

    // ---- lifecycle ----
    private Audio.Player open() {
        if (mSrc == null) throw new IllegalStateException("no data source");
        if (mP == null) {
            mP = Droid.be.audio().openPlayer(mSrc);
            mP.setVolume(mVol); mP.setLooping(mLooping); mP.setSpeed(mSpeed);
            if (mSink != null) mP.setVideo(mSink);
            mP.onEnd(new Runnable() { public void run() { tick(false); if (mOnCompletion != null) mOnCompletion.onCompletion(MediaPlayer.this); } });
        }
        return mP;
    }
    /** Android prepares synchronously; here the file is opened and the player gets ready in the background, so position and duration may read 0 until it does */
    public void prepare() throws IOException {
        if (mSrc != null && !mSrc.startsWith("http") && !new File(mSrc).isFile()) throw new IOException("Prepare failed.: status=0x1 (" + mSrc + ")");
        open().prepare(new Runnable() { public void run() { videoReady(); } }, new Audio.Failure() { public void failed(String why) { error(why); } });
        mPrepared = true;
    }
    public void prepareAsync() {
        open().prepare(new Runnable() { public void run() {
            mPrepared = true;
            videoReady();
            if (mOnBuffering != null) mOnBuffering.onBufferingUpdate(MediaPlayer.this, 100);
            if (mOnPrepared != null) mOnPrepared.onPrepared(MediaPlayer.this);
        }}, new Audio.Failure() { public void failed(String why) { error(why); } });
    }
    private void error(String why) {
        Droid.log("MediaPlayer error: " + why);
        boolean handled = mOnError != null && mOnError.onError(this, MEDIA_ERROR_UNKNOWN, MEDIA_ERROR_IO);
        if (!handled && mOnCompletion != null) mOnCompletion.onCompletion(this);
    }
    /** the video's size is known once the player is ready: tell the app, as Android does before onPrepared */
    private void videoReady() {
        int[] z = mP == null ? null : mP.videoSize();
        if (z == null || (z[0] == mVw && z[1] == mVh)) return;
        mVw = z[0]; mVh = z[1];
        if (mSink != null) mSink.setContentSize(mVw, mVh);
        if (mOnSize != null) mOnSize.onVideoSizeChanged(this, mVw, mVh);
    }
    private boolean mRendered;
    public void start() {
        open().play();
        tick(true);
        if (!mRendered && mVw > 0 && mSink != null) { mRendered = true; final OnInfoListener l = mOnInfo; if (l != null) Droid.be.post(new Runnable() { public void run() { l.onInfo(MediaPlayer.this, MEDIA_INFO_VIDEO_RENDERING_START, 0); } }, 50); }
    }
    public void pause() { if (mP != null) mP.pause(); tick(false); }
    public void stop() { if (mP != null) { mP.pause(); mP.seek(0); } mPrepared = false; tick(false); }
    public void reset() { tick(false); if (mP != null) mP.release(); mP = null; mSrc = null; mPrepared = false; mVw = mVh = 0; mRendered = false; }
    public void release() { reset(); mOnPrepared = null; mOnCompletion = null; mOnError = null; }
    public void seekTo(int ms) { if (mP != null) mP.seek(ms); if (mOnSeek != null) { final OnSeekCompleteListener l = mOnSeek; Droid.be.post(new Runnable() { public void run() { l.onSeekComplete(MediaPlayer.this); } }, 0); } }
    public void seekTo(long ms, int mode) { seekTo((int) ms); }
    public int getCurrentPosition() { return mP == null ? 0 : mP.position(); }
    public int getDuration() { return mP == null ? -1 : mP.duration(); }
    public boolean isPlaying() { return mP != null && mP.playing(); }
    public boolean isLooping() { return mLooping; }
    public void setLooping(boolean l) { mLooping = l; if (mP != null) mP.setLooping(l); }
    public void setVolume(float l, float r) { mVol = Math.max(l, r); if (mP != null) mP.setVolume(mVol); }
    public void setVolume(float v) { setVolume(v, v); }
    public void setPlaybackParams(PlaybackParams p) { mSpeed = p.getSpeed(); if (mP != null) mP.setSpeed(mSpeed); }
    public PlaybackParams getPlaybackParams() { return new PlaybackParams().setSpeed(mSpeed); }
    public int getAudioSessionId() { return mSession; }
    public void setAudioSessionId(int id) { mSession = id; }
    public void setAudioStreamType(int t) {}
    public void setAudioAttributes(AudioAttributes a) {}
    public void setWakeMode(Context c, int mode) {}
    public void setScreenOnWhilePlaying(boolean on) {}
    public void setDisplay(android.view.SurfaceHolder h) { setSurface(h == null ? null : h.getSurface()); }
    private android.view.Surface mSurface; private boolean mTicking;
    /** frames for a TextureView (onSurfaceTextureUpdated) while the video plays: the platform draws them itself */
    private void tick(boolean on) { mTicking = on; if (mSurface != null) mSurface.lab$tick(on); }
    public void setSurface(android.view.Surface s) { if (mSurface != null && mSurface != s) mSurface.lab$tick(false); mSurface = s; if (s != null && mTicking) s.lab$tick(true); mSink = s == null ? null : s.lab$sink(); if (mP != null) mP.setVideo(mSink); if (mSink != null && mVw > 0) mSink.setContentSize(mVw, mVh); }
    public void setNextMediaPlayer(MediaPlayer next) {}
    /** a track of what is playing. iPhone's player picks among a file's tracks itself, so there is one of each kind here
     *  (Unreal looks selectTrack up as it starts, and logs a critical error without it) */
    public static class TrackInfo implements android.os.Parcelable {
        public static final int MEDIA_TRACK_TYPE_UNKNOWN = 0, MEDIA_TRACK_TYPE_VIDEO = 1, MEDIA_TRACK_TYPE_AUDIO = 2, MEDIA_TRACK_TYPE_TIMEDTEXT = 3, MEDIA_TRACK_TYPE_SUBTITLE = 4, MEDIA_TRACK_TYPE_METADATA = 5;
        private final int mType; private final MediaFormat mFormat;
        TrackInfo(int type, MediaFormat f) { mType = type; mFormat = f; }
        public int getTrackType() { return mType; }
        public String getLanguage() { return "und"; }
        public MediaFormat getFormat() { return mFormat; }
        public boolean hasHapticChannels() { return false; }
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel out, int flags) { out.writeInt(mType); out.writeString(getLanguage()); }
        public String toString() { return "TrackInfo{" + (mType == MEDIA_TRACK_TYPE_VIDEO ? "VIDEO" : "AUDIO") + "}"; }
    }
    public TrackInfo[] getTrackInfo() {
        if (mP == null) return new TrackInfo[0];
        TrackInfo sound = new TrackInfo(TrackInfo.MEDIA_TRACK_TYPE_AUDIO, null);
        return getVideoWidth() <= 0 ? new TrackInfo[] { sound } : new TrackInfo[] { new TrackInfo(TrackInfo.MEDIA_TRACK_TYPE_VIDEO, null), sound };
    }
    public int getSelectedTrack(int type) { TrackInfo[] t = getTrackInfo(); for (int i = 0; i < t.length; i++) if (t[i].mType == type) return i; return -1; }
    public void selectTrack(int index) {}
    public void deselectTrack(int index) {}
    public void setAuxEffectSendLevel(float l) {}
    public void attachAuxEffect(int id) {}
    public int getVideoWidth() { if (mVw == 0 && mP != null) videoReady(); return mVw; }
    public int getVideoHeight() { if (mVh == 0 && mP != null) videoReady(); return mVh; }
    public void setOnPreparedListener(OnPreparedListener l) { mOnPrepared = l; }
    public void setOnCompletionListener(OnCompletionListener l) { mOnCompletion = l; }
    public void setOnErrorListener(OnErrorListener l) { mOnError = l; }
    public void setOnInfoListener(OnInfoListener l) { mOnInfo = l; }
    public void setOnBufferingUpdateListener(OnBufferingUpdateListener l) { mOnBuffering = l; }
    public void setOnSeekCompleteListener(OnSeekCompleteListener l) { mOnSeek = l; }
    public void setOnVideoSizeChangedListener(OnVideoSizeChangedListener l) { mOnSize = l; }
}
