package android.media;

public final class AudioFormat implements android.os.Parcelable {
    public static final int ENCODING_INVALID = 0, ENCODING_DEFAULT = 1, ENCODING_PCM_16BIT = 2, ENCODING_PCM_8BIT = 3, ENCODING_PCM_FLOAT = 4,
        ENCODING_AC3 = 5, ENCODING_E_AC3 = 6, ENCODING_MP3 = 9, ENCODING_AAC_LC = 10, ENCODING_PCM_24BIT_PACKED = 21, ENCODING_PCM_32BIT = 22;
    public static final int CHANNEL_INVALID = 0, CHANNEL_OUT_DEFAULT = 1, CHANNEL_OUT_FRONT_LEFT = 4, CHANNEL_OUT_FRONT_RIGHT = 8,
        CHANNEL_OUT_MONO = 4, CHANNEL_OUT_STEREO = 12, CHANNEL_OUT_QUAD = 204, CHANNEL_OUT_5POINT1 = 252, CHANNEL_OUT_7POINT1_SURROUND = 6396,
        CHANNEL_IN_DEFAULT = 1, CHANNEL_IN_LEFT = 4, CHANNEL_IN_RIGHT = 8, CHANNEL_IN_MONO = 16, CHANNEL_IN_STEREO = 12,
        CHANNEL_CONFIGURATION_DEFAULT = 1, CHANNEL_CONFIGURATION_MONO = 2, CHANNEL_CONFIGURATION_STEREO = 3, CHANNEL_CONFIGURATION_INVALID = 0;
    public static final int SAMPLE_RATE_UNSPECIFIED = 0;
    int mEncoding = ENCODING_PCM_16BIT, mRate, mMask = CHANNEL_OUT_STEREO, mIndexMask;
    public AudioFormat() {}
    public int getEncoding() { return mEncoding; }
    public int getSampleRate() { return mRate; }
    public int getChannelMask() { return mMask; }
    public int getChannelIndexMask() { return mIndexMask; }
    /** the output mask, or for an index mask a legacy mask with the same channel count */
    int getIndexMaskOr() { return mIndexMask != 0 ? (Integer.bitCount(mIndexMask) == 1 ? CHANNEL_OUT_MONO : Integer.bitCount(mIndexMask) == 2 ? CHANNEL_OUT_STEREO : (1 << (2 + Integer.bitCount(mIndexMask))) - 4) : mMask; }
    public int getChannelCount() { return mIndexMask != 0 ? Integer.bitCount(mIndexMask) : channels(mMask); }
    public int getFrameSizeInBytes() { return getChannelCount() * bytes(mEncoding); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
    /** channel count of an output mask or a legacy channel configuration */
    public static int channels(int mask) {
        if (mask == CHANNEL_CONFIGURATION_MONO || mask == CHANNEL_OUT_DEFAULT || mask == CHANNEL_IN_MONO) return mask == CHANNEL_OUT_DEFAULT ? 2 : 1;
        if (mask == CHANNEL_CONFIGURATION_STEREO) return 2;
        int n = Integer.bitCount(mask); return n <= 0 ? 2 : n;
    }
    public static int bytes(int enc) { return enc == ENCODING_PCM_8BIT ? 1 : enc == ENCODING_PCM_FLOAT || enc == ENCODING_PCM_32BIT ? 4 : enc == ENCODING_PCM_24BIT_PACKED ? 3 : 2; }
    public static class Builder {
        private final AudioFormat f = new AudioFormat();
        public Builder() {}
        public Builder(AudioFormat o) { f.mEncoding = o.mEncoding; f.mRate = o.mRate; f.mMask = o.mMask; f.mIndexMask = o.mIndexMask; }
        public Builder setEncoding(int e) { f.mEncoding = e == ENCODING_DEFAULT ? ENCODING_PCM_16BIT : e; return this; }
        public Builder setSampleRate(int r) { f.mRate = r; return this; }
        public Builder setChannelMask(int m) { f.mMask = m; return this; }
        public Builder setChannelIndexMask(int m) { f.mIndexMask = m; return this; }
        public AudioFormat build() { AudioFormat r = new AudioFormat(); r.mEncoding = f.mEncoding; r.mRate = f.mRate; r.mMask = f.mMask; r.mIndexMask = f.mIndexMask; return r; }
    }
}
