package android.media;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.File;
import java.io.FileDescriptor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lab.droid.Audio;
import lab.droid.Droid;
import lab.droid.FdFiles;

/**
 * Short sounds (shutter clicks, game effects) on the same player as MediaPlayer. Each loaded sound keeps one player
 * ready, so the first play starts at once; a sound played again while it still sounds gets a second player, up to
 * maxStreams at a time (the oldest stream stops first, as on Android). Load results arrive on the main thread.
 */
public class SoundPool {
    public interface OnLoadCompleteListener { void onLoadComplete(SoundPool soundPool, int sampleId, int status); }

    public static class Builder {
        private int mMax = 1;
        public Builder() {}
        public Builder setMaxStreams(int n) { if (n <= 0) throw new IllegalArgumentException("Strictly positive value required for the maximum number of streams"); mMax = n; return this; }
        public Builder setAudioAttributes(AudioAttributes a) { if (a == null) throw new IllegalArgumentException("Invalid null AudioAttributes"); return this; }
        public Builder setContext(Context c) { return this; }
        public SoundPool build() { return new SoundPool(mMax, AudioManager.STREAM_MUSIC, 0); }
    }

    private static final class Sound { String path; boolean loaded; Audio.Player idle; }
    private final class Stream {
        final int id, sound; final Audio.Player p; boolean paused;
        Stream(int id, int sound, Audio.Player p) { this.id = id; this.sound = sound; this.p = p; }
    }

    private final int mMax;
    private final Map<Integer, Sound> mSounds = new HashMap<Integer, Sound>();
    private final List<Stream> mStreams = new ArrayList<Stream>();
    private int mNextSound = 1, mNextStream = 1;
    private OnLoadCompleteListener mOnLoad;
    private boolean mReleased;

    public SoundPool(int maxStreams, int streamType, int srcQuality) { mMax = Math.max(1, maxStreams); }

    public void setOnLoadCompleteListener(OnLoadCompleteListener l) { mOnLoad = l; }

    // ---- loading ----
    public int load(Context c, int resId, int priority) {
        try { return load(c.getResources().openRawResourceFd(resId).lab$file(), priority); }
        catch (Throwable t) { Droid.log("SoundPool.load " + resId + ": " + t); return loadFailed(); }
    }
    public int load(String path, int priority) {
        if (path != null && path.startsWith("file://")) path = path.substring(7);
        return load(path == null ? null : new File(path), priority);
    }
    public int load(AssetFileDescriptor afd, int priority) { return load(afd == null ? null : afd.lab$file(), priority); }
    public int load(FileDescriptor fd, long offset, long length, int priority) { return load(FdFiles.of(fd), priority); }

    private int loadFailed() { final int id = mNextSound++; notifyLoad(id, 1); return id; }
    private synchronized int load(File f, int priority) {
        if (f == null || !f.isFile()) { Droid.log("SoundPool: no such sound file " + f); return loadFailed(); }
        final int id = mNextSound++;
        final Sound s = new Sound(); s.path = f.getAbsolutePath();
        mSounds.put(id, s);
        final Audio.Player p = Droid.be.audio().openPlayer(s.path);
        p.prepare(new Runnable() { public void run() {
            synchronized (SoundPool.this) { if (mReleased || mSounds.get(id) != s) { p.release(); return; } s.loaded = true; s.idle = p; }
            notifyLoad(id, 0);
        }}, new Audio.Failure() { public void failed(String why) {
            Droid.log("SoundPool: " + s.path + ": " + why); p.release(); notifyLoad(id, 1);
        }});
        return id;
    }
    private void notifyLoad(final int id, final int status) {
        final OnLoadCompleteListener l = mOnLoad;
        if (l != null) Droid.be.post(new Runnable() { public void run() { if (!mReleased) l.onLoadComplete(SoundPool.this, id, status); } }, 0);
    }
    public synchronized boolean unload(int soundId) {
        Sound s = mSounds.remove(soundId);
        if (s == null) return false;
        if (s.idle != null) { s.idle.release(); s.idle = null; }
        return true;
    }

    // ---- playing ----
    /** the stream's id, or 0 if the sound isn't loaded */
    public synchronized int play(final int soundId, float left, float right, int priority, int loop, float rate) {
        final Sound s = mSounds.get(soundId);
        if (s == null || !s.loaded || mReleased) return 0;
        while (mStreams.size() >= mMax) end(mStreams.get(0));
        Audio.Player p = s.idle; s.idle = null;
        if (p == null) p = Droid.be.audio().openPlayer(s.path);   // plays as soon as it has loaded
        else p.seek(0);
        final Stream st = new Stream(mNextStream++, soundId, p);
        mStreams.add(st);
        p.setVolume(Math.max(0f, Math.min(1f, Math.max(left, right))));
        p.setSpeed(rate <= 0 ? 1f : Math.max(0.5f, Math.min(2f, rate)));
        // Android repeats loop times more (-1 forever); the player knows only on or off, so any repeat loops until stopped
        p.setLooping(loop != 0);
        p.onEnd(new Runnable() { public void run() { synchronized (SoundPool.this) { if (mStreams.contains(st)) end(st); } } });
        p.play();
        return st.id;
    }
    /** stop a stream; the sound's ready player is kept for the next play when it has none */
    private void end(Stream st) {
        mStreams.remove(st);
        st.p.pause();
        Sound s = mSounds.get(st.sound);
        if (s != null && s.idle == null && !mReleased) { st.p.setLooping(false); st.p.seek(0); s.idle = st.p; }
        else st.p.release();
    }
    private Stream stream(int id) { for (Stream s : mStreams) if (s.id == id) return s; return null; }

    public synchronized void stop(int streamId) { Stream s = stream(streamId); if (s != null) end(s); }
    public synchronized void pause(int streamId) { Stream s = stream(streamId); if (s != null && !s.paused) { s.paused = true; s.p.pause(); } }
    public synchronized void resume(int streamId) { Stream s = stream(streamId); if (s != null && s.paused) { s.paused = false; s.p.play(); } }
    public synchronized void autoPause() { for (Stream s : mStreams) if (!s.paused) { s.paused = true; s.p.pause(); } }
    public synchronized void autoResume() { for (Stream s : mStreams) if (s.paused) { s.paused = false; s.p.play(); } }
    public synchronized void setVolume(int streamId, float left, float right) { Stream s = stream(streamId); if (s != null) s.p.setVolume(Math.max(0f, Math.min(1f, Math.max(left, right)))); }
    public void setVolume(int streamId, float volume) { setVolume(streamId, volume, volume); }
    public synchronized void setLoop(int streamId, int loop) { Stream s = stream(streamId); if (s != null) s.p.setLooping(loop != 0); }
    public synchronized void setRate(int streamId, float rate) { Stream s = stream(streamId); if (s != null) s.p.setSpeed(rate <= 0 ? 1f : Math.max(0.5f, Math.min(2f, rate))); }
    public void setPriority(int streamId, int priority) {}

    public synchronized void release() {
        if (mReleased) return;
        mReleased = true;
        for (Stream s : new ArrayList<Stream>(mStreams)) s.p.release();
        mStreams.clear();
        for (Sound s : mSounds.values()) if (s.idle != null) s.idle.release();
        mSounds.clear();
    }
    @Override protected void finalize() throws Throwable { try { release(); } finally { super.finalize(); } }
}
