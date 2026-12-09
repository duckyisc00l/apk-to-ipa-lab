package android.media;

public final class AudioAttributes implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<AudioAttributes> CREATOR = new android.os.Parcel.lab$Ref<AudioAttributes>(AudioAttributes.class);
    public static final int USAGE_UNKNOWN = 0, USAGE_MEDIA = 1, USAGE_VOICE_COMMUNICATION = 2, USAGE_ALARM = 4, USAGE_NOTIFICATION = 5, USAGE_GAME = 14, USAGE_ASSISTANCE_SONIFICATION = 13;
    public static final int CONTENT_TYPE_UNKNOWN = 0, CONTENT_TYPE_SPEECH = 1, CONTENT_TYPE_MUSIC = 2, CONTENT_TYPE_MOVIE = 3, CONTENT_TYPE_SONIFICATION = 4;
    private int mUsage, mContent;
    public int getUsage() { return mUsage; }
    public int getContentType() { return mContent; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
    public static class Builder {
        private final AudioAttributes a = new AudioAttributes();
        public Builder() {}
        public Builder(AudioAttributes o) { a.mUsage = o.mUsage; a.mContent = o.mContent; }
        public Builder setUsage(int u) { a.mUsage = u; return this; }
        public Builder setContentType(int c) { a.mContent = c; return this; }
        public Builder setLegacyStreamType(int s) { return this; }
        public Builder setFlags(int f) { return this; }
        public AudioAttributes build() { return a; }
    }
}
