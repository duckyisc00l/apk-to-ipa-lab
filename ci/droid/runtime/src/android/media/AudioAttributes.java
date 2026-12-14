package android.media;

public final class AudioAttributes implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<AudioAttributes> CREATOR = new android.os.Parcel.lab$Ref<AudioAttributes>(AudioAttributes.class);
    public static final int USAGE_UNKNOWN = 0, USAGE_MEDIA = 1, USAGE_VOICE_COMMUNICATION = 2, USAGE_ALARM = 4, USAGE_NOTIFICATION = 5, USAGE_GAME = 14, USAGE_ASSISTANCE_SONIFICATION = 13;
    public static final int CONTENT_TYPE_UNKNOWN = 0, CONTENT_TYPE_SPEECH = 1, CONTENT_TYPE_MUSIC = 2, CONTENT_TYPE_MOVIE = 3, CONTENT_TYPE_SONIFICATION = 4;
    public static final int USAGE_VOICE_COMMUNICATION_SIGNALLING = 3, USAGE_NOTIFICATION_RINGTONE = 6, USAGE_NOTIFICATION_COMMUNICATION_REQUEST = 7, USAGE_NOTIFICATION_COMMUNICATION_INSTANT = 8,
        USAGE_NOTIFICATION_COMMUNICATION_DELAYED = 9, USAGE_NOTIFICATION_EVENT = 10, USAGE_ASSISTANCE_ACCESSIBILITY = 11, USAGE_ASSISTANCE_NAVIGATION_GUIDANCE = 12, USAGE_ASSISTANT = 16;
    public static final int FLAG_AUDIBILITY_ENFORCED = 1, FLAG_HW_AV_SYNC = 16, FLAG_LOW_LATENCY = 256, ALLOW_CAPTURE_BY_ALL = 1, ALLOW_CAPTURE_BY_SYSTEM = 2, ALLOW_CAPTURE_BY_NONE = 3,
        SPATIALIZATION_BEHAVIOR_AUTO = 0, SPATIALIZATION_BEHAVIOR_NEVER = 1;
    private int mUsage, mContent, mFlags, mCapture = ALLOW_CAPTURE_BY_ALL, mSpatialBehavior; private boolean mHapticsMuted = true, mSpatialized;
    public int getFlags() { return mFlags; }
    public int getAllowedCapturePolicy() { return mCapture; }
    public boolean areHapticChannelsMuted() { return mHapticsMuted; }
    public boolean isContentSpatialized() { return mSpatialized; }
    public int getSpatializationBehavior() { return mSpatialBehavior; }
    public int getVolumeControlStream() { return mUsage == USAGE_ALARM ? AudioManager.STREAM_ALARM : mUsage == USAGE_NOTIFICATION ? AudioManager.STREAM_NOTIFICATION : AudioManager.STREAM_MUSIC; }
    public int getUsage() { return mUsage; }
    public int getContentType() { return mContent; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
    public static class Builder {
        private final AudioAttributes a = new AudioAttributes();
        public Builder() {}
        public Builder(AudioAttributes o) { a.mUsage = o.mUsage; a.mContent = o.mContent; a.mFlags = o.mFlags; a.mCapture = o.mCapture; a.mHapticsMuted = o.mHapticsMuted; a.mSpatialized = o.mSpatialized; a.mSpatialBehavior = o.mSpatialBehavior; }
        public Builder setUsage(int u) { a.mUsage = u; return this; }
        public Builder setContentType(int c) { a.mContent = c; return this; }
        public Builder setLegacyStreamType(int s) { return this; }
        public Builder setFlags(int f) { a.mFlags |= f; return this; }
        public Builder setAllowedCapturePolicy(int p) { a.mCapture = p; return this; }
        public Builder setHapticChannelsMuted(boolean m) { a.mHapticsMuted = m; return this; }
        public Builder setIsContentSpatialized(boolean s) { a.mSpatialized = s; return this; }
        public Builder setSpatializationBehavior(int b) { a.mSpatialBehavior = b; return this; }
        public AudioAttributes build() { return new Builder(a).a; }
    }
}
