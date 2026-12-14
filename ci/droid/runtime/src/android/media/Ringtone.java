package android.media;

import android.content.Context;
import android.net.Uri;

/** A default sound plays nothing (iPhone apps cannot use the phone's ringtones); a file or resource address plays through MediaPlayer. */
public class Ringtone {
    private final Uri mUri; private MediaPlayer mP; private boolean mLoop; private float mVol = 1;
    Ringtone(Uri u) { mUri = u; }
    public String getTitle(Context c) { return RingtoneManager.isDefault(mUri) ? "Default" : mUri == null ? "Silent" : mUri.getLastPathSegment(); }
    public Uri lab$uri() { return mUri; }
    public void play() {
        if (mUri == null) return;
        if (RingtoneManager.isDefault(mUri)) { lab.droid.Droid.missing("Ringtone.play default sound"); return; }
        try { stop(); mP = new MediaPlayer(); mP.setDataSource(lab.droid.Droid.app, mUri); mP.setLooping(mLoop); mP.setVolume(mVol); mP.prepare(); mP.start(); }
        catch (Throwable t) { lab.droid.Droid.log("Ringtone: " + t); mP = null; }
    }
    public void stop() { if (mP != null) { mP.release(); mP = null; } }
    public boolean isPlaying() { return mP != null && mP.isPlaying(); }
    public void setStreamType(int t) {}
    public int getStreamType() { return AudioManager.STREAM_RING; }
    public void setAudioAttributes(AudioAttributes a) {}
    public AudioAttributes getAudioAttributes() { return new AudioAttributes.Builder().build(); }
    public void setLooping(boolean l) { mLoop = l; if (mP != null) mP.setLooping(l); }
    public boolean isLooping() { return mLoop; }
    public void setVolume(float v) { mVol = v; if (mP != null) mP.setVolume(v); }
    public float getVolume() { return mVol; }
    public boolean isHapticGeneratorEnabled() { return false; }
    public boolean setHapticGeneratorEnabled(boolean b) { return false; }
}
