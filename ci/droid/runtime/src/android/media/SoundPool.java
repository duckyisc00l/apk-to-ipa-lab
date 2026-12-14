package android.media;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.util.*;

/** Short sounds through MediaPlayer: one ready player per sound, and a fresh one when it is already playing. */
public class SoundPool {
    public interface OnLoadCompleteListener { void onLoadComplete(SoundPool pool, int sampleId, int status); }
    public static class Builder {
        private int mMax = 1;
        public Builder setMaxStreams(int n) { mMax = Math.max(1, n); return this; }
        public Builder setAudioAttributes(AudioAttributes a) { return this; }
        public Builder setContext(Context c) { return this; }
        public SoundPool build() { return new SoundPool(mMax, AudioManager.STREAM_MUSIC, 0); }
    }
    private interface Source { MediaPlayer open() throws Exception; }
    private final Map<Integer, Source> mSounds = new HashMap<Integer, Source>();
    private final Map<Integer, MediaPlayer> mReady = new HashMap<Integer, MediaPlayer>();
    private final Map<Integer, MediaPlayer> mStreams = new LinkedHashMap<Integer, MediaPlayer>();
    private final int mMax; private int mNextSound = 1, mNextStream = 1; private OnLoadCompleteListener mListener;
    public SoundPool(int maxStreams, int streamType, int quality) { mMax = Math.max(1, maxStreams); }
    public void setOnLoadCompleteListener(OnLoadCompleteListener l) { mListener = l; }
    public int load(final Context c, final int resId, int priority) { return add(new Source() { public MediaPlayer open() { return MediaPlayer.create(c, resId); } }); }
    public int load(final String path, int priority) { return add(new Source() { public MediaPlayer open() throws Exception { MediaPlayer m = new MediaPlayer(); m.setDataSource(path); m.prepare(); return m; } }); }
    public int load(final AssetFileDescriptor a, int priority) { return add(new Source() { public MediaPlayer open() throws Exception { MediaPlayer m = new MediaPlayer(); m.setDataSource(a); m.prepare(); return m; } }); }
    public int load(final java.io.FileDescriptor fd, final long off, final long len, int priority) { return add(new Source() { public MediaPlayer open() throws Exception { MediaPlayer m = new MediaPlayer(); m.setDataSource(fd, off, len); m.prepare(); return m; } }); }
    private synchronized int add(Source s) {
        final int id = mNextSound++;
        mSounds.put(id, s);
        int status = 0;
        try { MediaPlayer m = s.open(); if (m != null) mReady.put(id, m); else status = 1; } catch (Throwable t) { lab.droid.Droid.log("SoundPool load: " + t); status = 1; }
        final int st = status;
        if (mListener != null) lab.droid.Droid.be.post(new Runnable() { public void run() { OnLoadCompleteListener l = mListener; if (l != null) l.onLoadComplete(SoundPool.this, id, st); } }, 0);
        return id;
    }
    public synchronized boolean unload(int soundId) { mSounds.remove(soundId); MediaPlayer m = mReady.remove(soundId); if (m != null) m.release(); return true; }
    public synchronized int play(int soundId, float left, float right, int priority, int loop, float rate) {
        Source s = mSounds.get(soundId);
        if (s == null) return 0;
        MediaPlayer m = mReady.remove(soundId);
        try { if (m == null || m.isPlaying()) m = s.open(); } catch (Throwable t) { lab.droid.Droid.log("SoundPool play: " + t); return 0; }
        if (m == null) return 0;
        while (mStreams.size() >= mMax) { Integer oldest = mStreams.keySet().iterator().next(); MediaPlayer o = mStreams.remove(oldest); o.release(); }
        final int stream = mNextStream++;
        mStreams.put(stream, m);
        m.setVolume(left, right); m.setLooping(loop != 0);
        if (rate != 1f) m.setPlaybackParams(new PlaybackParams().setSpeed(rate));
        m.seekTo(0); m.start();
        return stream;
    }
    public synchronized void pause(int stream) { MediaPlayer m = mStreams.get(stream); if (m != null) m.pause(); }
    public synchronized void resume(int stream) { MediaPlayer m = mStreams.get(stream); if (m != null) m.start(); }
    public synchronized void stop(int stream) { MediaPlayer m = mStreams.remove(stream); if (m != null) m.release(); }
    public synchronized void autoPause() { for (MediaPlayer m : mStreams.values()) m.pause(); }
    public synchronized void autoResume() { for (MediaPlayer m : mStreams.values()) m.start(); }
    public synchronized void setVolume(int stream, float l, float r) { MediaPlayer m = mStreams.get(stream); if (m != null) m.setVolume(l, r); }
    public synchronized void setLoop(int stream, int loop) { MediaPlayer m = mStreams.get(stream); if (m != null) m.setLooping(loop != 0); }
    public synchronized void setRate(int stream, float rate) { MediaPlayer m = mStreams.get(stream); if (m != null) m.setPlaybackParams(new PlaybackParams().setSpeed(rate)); }
    public void setPriority(int stream, int p) {}
    public synchronized void release() { for (MediaPlayer m : mStreams.values()) m.release(); for (MediaPlayer m : mReady.values()) m.release(); mStreams.clear(); mReady.clear(); mSounds.clear(); }
}
