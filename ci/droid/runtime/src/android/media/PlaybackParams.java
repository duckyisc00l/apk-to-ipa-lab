package android.media;

public final class PlaybackParams implements android.os.Parcelable {
    public static final int AUDIO_FALLBACK_MODE_DEFAULT = 0, AUDIO_FALLBACK_MODE_MUTE = 1, AUDIO_FALLBACK_MODE_FAIL = 2;
    private float mSpeed = 1f, mPitch = 1f; private int mFallback;
    public PlaybackParams() {}
    public PlaybackParams allowDefaults() { return this; }
    public PlaybackParams setSpeed(float s) { mSpeed = s; return this; }
    public float getSpeed() { return mSpeed; }
    public PlaybackParams setPitch(float p) { mPitch = p; return this; }
    public float getPitch() { return mPitch; }
    public PlaybackParams setAudioFallbackMode(int m) { mFallback = m; return this; }
    public int getAudioFallbackMode() { return mFallback; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
