package android.media;

import android.util.Range;

/** The runtime's own codecs: decoders backed by the platform (AudioToolbox for audio, hardware H.264 and HEVC for video on iPhone). No encoders. */
public final class MediaCodecInfo {
    private final String mName; private final String[] mTypes;
    MediaCodecInfo(String name, String... types) { mName = name; mTypes = types; }
    public String getName() { return mName; }
    public String getCanonicalName() { return mName; }
    public boolean isAlias() { return false; }
    public boolean isEncoder() { return false; }
    private boolean video() { return mTypes[0].startsWith("video/"); }
    public boolean isHardwareAccelerated() { return video(); }
    public boolean isSoftwareOnly() { return !video(); }
    public boolean isVendor() { return false; }
    public String[] getSupportedTypes() { return mTypes.clone(); }
    public CodecCapabilities getCapabilitiesForType(String type) {
        for (String t : mTypes) if (t.equalsIgnoreCase(type)) return new CodecCapabilities(t);
        throw new IllegalArgumentException("codec does not support type " + type);
    }

    public static final class CodecProfileLevel {
        public static final int AACObjectMain = 1, AACObjectLC = 2, AACObjectSSR = 3, AACObjectLTP = 4, AACObjectHE = 5, AACObjectScalable = 6, AACObjectERLC = 17, AACObjectERScalable = 20, AACObjectLD = 23, AACObjectHE_PS = 29, AACObjectELD = 39, AACObjectXHE = 42;
        public static final int AVCProfileBaseline = 1, AVCProfileMain = 2, AVCProfileExtended = 4, AVCProfileHigh = 8, AVCProfileHigh10 = 16, AVCProfileConstrainedBaseline = 65536, AVCProfileConstrainedHigh = 524288;
        public static final int AVCProfileHigh422 = 32, AVCProfileHigh444 = 64;
        public static final int AVCLevel1 = 1, AVCLevel1b = 2, AVCLevel11 = 4, AVCLevel12 = 8, AVCLevel13 = 16, AVCLevel2 = 32, AVCLevel21 = 64, AVCLevel22 = 128, AVCLevel3 = 256, AVCLevel31 = 512,
            AVCLevel32 = 1024, AVCLevel4 = 2048, AVCLevel41 = 4096, AVCLevel42 = 8192, AVCLevel5 = 16384, AVCLevel51 = 32768, AVCLevel52 = 65536, AVCLevel6 = 131072, AVCLevel61 = 262144, AVCLevel62 = 524288;
        public static final int HEVCProfileMain = 1, HEVCProfileMain10 = 2, HEVCProfileMainStill = 4, HEVCProfileMain10HDR10 = 4096, HEVCProfileMain10HDR10Plus = 8192;
        public static final int HEVCMainTierLevel1 = 1, HEVCHighTierLevel1 = 2, HEVCMainTierLevel2 = 4, HEVCHighTierLevel2 = 8, HEVCMainTierLevel21 = 16, HEVCHighTierLevel21 = 32,
            HEVCMainTierLevel3 = 64, HEVCHighTierLevel3 = 128, HEVCMainTierLevel31 = 256, HEVCHighTierLevel31 = 512, HEVCMainTierLevel4 = 1024, HEVCHighTierLevel4 = 2048,
            HEVCMainTierLevel41 = 4096, HEVCHighTierLevel41 = 8192, HEVCMainTierLevel5 = 16384, HEVCHighTierLevel5 = 32768, HEVCMainTierLevel51 = 65536, HEVCHighTierLevel51 = 131072,
            HEVCMainTierLevel52 = 262144, HEVCHighTierLevel52 = 524288, HEVCMainTierLevel6 = 1048576, HEVCHighTierLevel6 = 2097152, HEVCMainTierLevel61 = 4194304, HEVCHighTierLevel61 = 8388608,
            HEVCMainTierLevel62 = 16777216, HEVCHighTierLevel62 = 33554432;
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
            } else if (MediaFormat.MIMETYPE_VIDEO_AVC.equals(mime)) {
                profileLevels = pl(new int[] { CodecProfileLevel.AVCProfileConstrainedBaseline, CodecProfileLevel.AVCProfileBaseline, CodecProfileLevel.AVCProfileMain, CodecProfileLevel.AVCProfileHigh, CodecProfileLevel.AVCProfileConstrainedHigh }, CodecProfileLevel.AVCLevel52);
                colorFormats = new int[] { COLOR_FormatSurface, COLOR_FormatYUV420Flexible, COLOR_FormatYUV420SemiPlanar };
            } else if (MediaFormat.MIMETYPE_VIDEO_HEVC.equals(mime)) {
                profileLevels = pl(new int[] { CodecProfileLevel.HEVCProfileMain, CodecProfileLevel.HEVCProfileMain10, CodecProfileLevel.HEVCProfileMain10HDR10 }, CodecProfileLevel.HEVCMainTierLevel52);
                colorFormats = new int[] { COLOR_FormatSurface, COLOR_FormatYUV420Flexible, COLOR_FormatYUV420SemiPlanar };
            } else profileLevels = new CodecProfileLevel[0];
        }
        private static CodecProfileLevel[] pl(int[] profiles, int level) {
            CodecProfileLevel[] r = new CodecProfileLevel[profiles.length];
            for (int i = 0; i < r.length; i++) { r[i] = new CodecProfileLevel(); r[i].profile = profiles[i]; r[i].level = level; }
            return r;
        }
        private boolean video() { return mMime.startsWith("video/"); }
        public CodecCapabilities() { this(MediaFormat.MIMETYPE_AUDIO_AAC); }
        public String getMimeType() { return mMime; }
        public AudioCapabilities getAudioCapabilities() { return mMime.startsWith("audio/") ? new AudioCapabilities() : null; }
        public VideoCapabilities getVideoCapabilities() { return video() ? new VideoCapabilities() : null; }
        public EncoderCapabilities getEncoderCapabilities() { return null; }
        public boolean isFeatureSupported(String f) { return video() && FEATURE_AdaptivePlayback.equals(f); }
        public boolean isFeatureRequired(String f) { return false; }
        public int getMaxSupportedInstances() { return 16; }
        public MediaFormat getDefaultFormat() { return video() ? MediaFormat.createVideoFormat(mMime, 1920, 1080) : MediaFormat.createAudioFormat(mMime, 44100, 2); }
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
        // what iPhones decode in hardware: up to 4096 wide, 4K at 60 frames a second (and smaller sizes faster)
        static final long MAX_PIXEL_RATE = 4096L * 2304 * 60;
        public Range<Integer> getBitrateRange() { return new Range<Integer>(1, 160000000); }
        public Range<Integer> getSupportedWidths() { return new Range<Integer>(2, 4096); }
        public Range<Integer> getSupportedHeights() { return new Range<Integer>(2, 4096); }
        public Range<Integer> getSupportedWidthsFor(int h) { return new Range<Integer>(2, 4096); }
        public Range<Integer> getSupportedHeightsFor(int w) { return new Range<Integer>(2, 4096); }
        public Range<Integer> getSupportedFrameRates() { return new Range<Integer>(1, 240); }
        public int getWidthAlignment() { return 2; }
        public int getHeightAlignment() { return 2; }
        public boolean isSizeSupported(int w, int h) { return w >= 2 && h >= 2 && w <= 4096 && h <= 4096 && (long) w * h <= 4096L * 2304; }
        public boolean areSizeAndRateSupported(int w, int h, double r) { return isSizeSupported(w, h) && r <= 240 && (long) w * h * r <= MAX_PIXEL_RATE * 1.01; }
        public Range<Double> getAchievableFrameRatesFor(int w, int h) { return isSizeSupported(w, h) ? new Range<Double>(1.0, Math.min(240.0, (double) MAX_PIXEL_RATE / ((long) w * h))) : null; }
        public Range<Double> getSupportedFrameRatesFor(int w, int h) { return isSizeSupported(w, h) ? new Range<Double>(1.0, Math.min(240.0, (double) MAX_PIXEL_RATE / ((long) w * h))) : new Range<Double>(0.0, 0.0); }
        public java.util.List<PerformancePoint> getSupportedPerformancePoints() {
            return java.util.Arrays.asList(new PerformancePoint(3840, 2160, 60), new PerformancePoint(1920, 1080, 120), new PerformancePoint(1280, 720, 240));
        }
        public static final class PerformancePoint {
            private final int mW, mH, mRate;
            public PerformancePoint(int w, int h, int rate) { mW = w; mH = h; mRate = rate; }
            public int getMaxFrameRate() { return mRate; }
            public long getMaxMacroBlockRate() { return (long) ((mW + 15) / 16) * ((mH + 15) / 16) * mRate; }
            public int getMaxMacroBlocks() { return ((mW + 15) / 16) * ((mH + 15) / 16); }
            public boolean covers(MediaFormat f) { return covers(new PerformancePoint(f.getInteger(MediaFormat.KEY_WIDTH, 0), f.getInteger(MediaFormat.KEY_HEIGHT, 0), (int) Math.ceil(frameRate(f)))); }
            public boolean covers(PerformancePoint o) { return o.getMaxMacroBlocks() <= getMaxMacroBlocks() && o.mRate <= mRate || o.getMaxMacroBlockRate() <= getMaxMacroBlockRate() && o.getMaxMacroBlocks() <= getMaxMacroBlocks(); }
            private static float frameRate(MediaFormat f) { try { return f.getFloat(MediaFormat.KEY_FRAME_RATE); } catch (Throwable t) { return f.getInteger(MediaFormat.KEY_FRAME_RATE, 30); } }
            @Override public boolean equals(Object o) { return o instanceof PerformancePoint && ((PerformancePoint) o).mW == mW && ((PerformancePoint) o).mH == mH && ((PerformancePoint) o).mRate == mRate; }
            @Override public int hashCode() { return (mW * 31 + mH) * 31 + mRate; }
            @Override public String toString() { return mW + "x" + mH + "@" + mRate; }
        }
    }

    public static final class EncoderCapabilities {
        public static final int BITRATE_MODE_CQ = 0, BITRATE_MODE_VBR = 1, BITRATE_MODE_CBR = 2;
        EncoderCapabilities() {}
        public boolean isBitrateModeSupported(int m) { return false; }
        public Range<Integer> getComplexityRange() { return new Range<Integer>(0, 0); }
    }
}
