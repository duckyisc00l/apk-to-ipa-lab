package android.media;

import android.util.Range;

/** The runtime's own codecs: audio decoders backed by the platform (AudioToolbox on iPhone). No video codecs. */
public final class MediaCodecInfo {
    private final String mName; private final String[] mTypes;
    MediaCodecInfo(String name, String... types) { mName = name; mTypes = types; }
    public String getName() { return mName; }
    public String getCanonicalName() { return mName; }
    public boolean isAlias() { return false; }
    public boolean isEncoder() { return false; }
    public boolean isHardwareAccelerated() { return false; }
    public boolean isSoftwareOnly() { return true; }
    public boolean isVendor() { return false; }
    public String[] getSupportedTypes() { return mTypes.clone(); }
    public CodecCapabilities getCapabilitiesForType(String type) {
        for (String t : mTypes) if (t.equalsIgnoreCase(type)) return new CodecCapabilities(t);
        throw new IllegalArgumentException("codec does not support type " + type);
    }

    public static final class CodecProfileLevel {
        public static final int AACObjectMain = 1, AACObjectLC = 2, AACObjectSSR = 3, AACObjectLTP = 4, AACObjectHE = 5, AACObjectScalable = 6, AACObjectERLC = 17, AACObjectERScalable = 20, AACObjectLD = 23, AACObjectHE_PS = 29, AACObjectELD = 39, AACObjectXHE = 42;
        public static final int AVCProfileBaseline = 1, AVCProfileMain = 2, AVCProfileExtended = 4, AVCProfileHigh = 8, AVCProfileHigh10 = 16, AVCProfileConstrainedBaseline = 65536, AVCProfileConstrainedHigh = 524288;
        public static final int AVCLevel1 = 1, AVCLevel31 = 512, AVCLevel4 = 2048, AVCLevel51 = 32768, AVCLevel52 = 65536;
        public static final int HEVCProfileMain = 1, HEVCProfileMain10 = 2, HEVCMainTierLevel1 = 1, HEVCMainTierLevel51 = 16384;
        public static final int VP9Profile0 = 1, VP9Level1 = 1, AV1ProfileMain8 = 1, AV1Level2 = 1;
        public int profile, level;
        public CodecProfileLevel() {}
        @Override public boolean equals(Object o) { return o instanceof CodecProfileLevel && ((CodecProfileLevel) o).profile == profile && ((CodecProfileLevel) o).level == level; }
        @Override public int hashCode() { return profile * 31 + level; }
    }

    public static final class CodecCapabilities {
        public static final String FEATURE_AdaptivePlayback = "adaptive-playback", FEATURE_SecurePlayback = "secure-playback", FEATURE_TunneledPlayback = "tunneled-playback",
            FEATURE_PartialFrame = "partial-frame", FEATURE_LowLatency = "low-latency", FEATURE_FrameParsing = "frame-parsing", FEATURE_MultipleFrames = "multiple-frames",
            FEATURE_DynamicTimestamp = "dynamic-timestamp", FEATURE_IntraRefresh = "intra-refresh", FEATURE_QpBounds = "qp-bounds", FEATURE_EncodingStatistics = "encoding-statistics",
            FEATURE_HdrEditing = "hdr-editing", FEATURE_DynamicColorAspects = "dynamic-color-aspects", FEATURE_DetachedSurface = "detached-surface";
        public static final int COLOR_FormatYUV420Flexible = 2135033992, COLOR_FormatSurface = 2130708361, COLOR_FormatYUV420Planar = 19, COLOR_FormatYUV420SemiPlanar = 21;
        public int[] colorFormats = new int[0];
        public CodecProfileLevel[] profileLevels;
        private final String mMime;
        CodecCapabilities(String mime) {
            mMime = mime;
            if (MediaFormat.MIMETYPE_AUDIO_AAC.equals(mime)) {
                int[] ps = { CodecProfileLevel.AACObjectLC, CodecProfileLevel.AACObjectHE, CodecProfileLevel.AACObjectHE_PS, CodecProfileLevel.AACObjectLD, CodecProfileLevel.AACObjectELD };
                profileLevels = new CodecProfileLevel[ps.length];
                for (int i = 0; i < ps.length; i++) { profileLevels[i] = new CodecProfileLevel(); profileLevels[i].profile = ps[i]; }
            } else profileLevels = new CodecProfileLevel[0];
        }
        public CodecCapabilities() { this(MediaFormat.MIMETYPE_AUDIO_AAC); }
        public String getMimeType() { return mMime; }
        public AudioCapabilities getAudioCapabilities() { return mMime.startsWith("audio/") ? new AudioCapabilities() : null; }
        public VideoCapabilities getVideoCapabilities() { return null; }
        public EncoderCapabilities getEncoderCapabilities() { return null; }
        public boolean isFeatureSupported(String f) { return false; }
        public boolean isFeatureRequired(String f) { return false; }
        public int getMaxSupportedInstances() { return 16; }
        public MediaFormat getDefaultFormat() { return MediaFormat.createAudioFormat(mMime, 44100, 2); }
        public boolean isFormatSupported(MediaFormat f) { return f != null && mMime.equals(f.getString(MediaFormat.KEY_MIME)); }
        public static CodecCapabilities createFromProfileLevel(String mime, int profile, int level) { return new CodecCapabilities(mime); }
    }

    public static final class AudioCapabilities {
        AudioCapabilities() {}
        public Range<Integer> getBitrateRange() { return new Range<Integer>(8000, 510000); }
        public int[] getSupportedSampleRates() { return new int[] { 8000, 11025, 12000, 16000, 22050, 24000, 32000, 44100, 48000, 88200, 96000 }; }
        @SuppressWarnings("unchecked") public Range<Integer>[] getSupportedSampleRateRanges() { return new Range[] { new Range<Integer>(7350, 96000) }; }
        public boolean isSampleRateSupported(int r) { return r >= 7350 && r <= 96000; }
        public int getMaxInputChannelCount() { return 8; }
        public int getMinInputChannelCount() { return 1; }
        @SuppressWarnings("unchecked") public Range<Integer>[] getInputChannelCountRanges() { return new Range[] { new Range<Integer>(1, 8) }; }
    }

    public static final class VideoCapabilities {
        VideoCapabilities() {}
        public Range<Integer> getBitrateRange() { return new Range<Integer>(0, 0); }
        public Range<Integer> getSupportedWidths() { return new Range<Integer>(0, 0); }
        public Range<Integer> getSupportedHeights() { return new Range<Integer>(0, 0); }
        public Range<Integer> getSupportedFrameRates() { return new Range<Integer>(0, 0); }
        public int getWidthAlignment() { return 2; }
        public int getHeightAlignment() { return 2; }
        public boolean isSizeSupported(int w, int h) { return false; }
        public boolean areSizeAndRateSupported(int w, int h, double r) { return false; }
        public Range<Double> getAchievableFrameRatesFor(int w, int h) { return null; }
        public Range<Double> getSupportedFrameRatesFor(int w, int h) { return new Range<Double>(0.0, 0.0); }
    }

    public static final class EncoderCapabilities {
        public static final int BITRATE_MODE_CQ = 0, BITRATE_MODE_VBR = 1, BITRATE_MODE_CBR = 2;
        EncoderCapabilities() {}
        public boolean isBitrateModeSupported(int m) { return false; }
        public Range<Integer> getComplexityRange() { return new Range<Integer>(0, 0); }
    }
}
