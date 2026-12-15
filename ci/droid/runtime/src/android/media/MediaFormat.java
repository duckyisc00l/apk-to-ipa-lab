package android.media;

import java.nio.ByteBuffer;
import java.util.*;

public final class MediaFormat {
    public static final String MIMETYPE_AUDIO_AAC = "audio/mp4a-latm", MIMETYPE_AUDIO_MPEG = "audio/mpeg", MIMETYPE_AUDIO_RAW = "audio/raw", MIMETYPE_AUDIO_FLAC = "audio/flac",
        MIMETYPE_AUDIO_OPUS = "audio/opus", MIMETYPE_AUDIO_VORBIS = "audio/vorbis", MIMETYPE_AUDIO_AMR_NB = "audio/3gpp", MIMETYPE_AUDIO_AMR_WB = "audio/amr-wb",
        MIMETYPE_AUDIO_AC3 = "audio/ac3", MIMETYPE_AUDIO_EAC3 = "audio/eac3", MIMETYPE_AUDIO_G711_ALAW = "audio/g711-alaw", MIMETYPE_AUDIO_G711_MLAW = "audio/g711-mlaw",
        MIMETYPE_VIDEO_RAW = "video/raw", MIMETYPE_VIDEO_AVC = "video/avc", MIMETYPE_VIDEO_HEVC = "video/hevc", MIMETYPE_VIDEO_VP8 = "video/x-vnd.on2.vp8", MIMETYPE_VIDEO_VP9 = "video/x-vnd.on2.vp9",
        MIMETYPE_VIDEO_AV1 = "video/av01", MIMETYPE_VIDEO_MPEG4 = "video/mp4v-es", MIMETYPE_VIDEO_H263 = "video/3gpp", MIMETYPE_TEXT_VTT = "text/vtt", MIMETYPE_TEXT_CEA_608 = "text/cea-608";
    public static final String KEY_MIME = "mime", KEY_SAMPLE_RATE = "sample-rate", KEY_CHANNEL_COUNT = "channel-count", KEY_CHANNEL_MASK = "channel-mask",
        KEY_PCM_ENCODING = "pcm-encoding", KEY_MAX_INPUT_SIZE = "max-input-size", KEY_BIT_RATE = "bitrate", KEY_DURATION = "durationUs", KEY_LANGUAGE = "language",
        KEY_AAC_PROFILE = "aac-profile", KEY_IS_ADTS = "is-adts", KEY_ENCODER_DELAY = "encoder-delay", KEY_ENCODER_PADDING = "encoder-padding",
        KEY_WIDTH = "width", KEY_HEIGHT = "height", KEY_MAX_WIDTH = "max-width", KEY_MAX_HEIGHT = "max-height", KEY_FRAME_RATE = "frame-rate", KEY_COLOR_FORMAT = "color-format",
        KEY_I_FRAME_INTERVAL = "i-frame-interval", KEY_ROTATION = "rotation-degrees", KEY_PRIORITY = "priority", KEY_OPERATING_RATE = "operating-rate",
        KEY_PROFILE = "profile", KEY_LEVEL = "level", KEY_LOW_LATENCY = "low-latency", KEY_TRACK_ID = "track-id", KEY_IS_DEFAULT = "is-default",
        KEY_IS_AUTOSELECT = "is-autoselect", KEY_IS_FORCED_SUBTITLE = "is-forced-subtitle", KEY_MAX_OUTPUT_CHANNEL_COUNT = "max-output-channel_count",
        KEY_COLOR_STANDARD = "color-standard", KEY_COLOR_RANGE = "color-range", KEY_COLOR_TRANSFER = "color-transfer", KEY_HDR_STATIC_INFO = "hdr-static-info",
        KEY_PIXEL_ASPECT_RATIO_WIDTH = "sar-width", KEY_PIXEL_ASPECT_RATIO_HEIGHT = "sar-height", KEY_FLAC_COMPRESSION_LEVEL = "flac-compression-level",
        KEY_AAC_SBR_MODE = "aac-sbr-mode", KEY_AAC_DRC_TARGET_REFERENCE_LEVEL = "aac-target-ref-level", KEY_AAC_ENCODED_TARGET_LEVEL = "aac-encoded-target-level",
        KEY_AAC_MAX_OUTPUT_CHANNEL_COUNT = "aac-max-output-channel_count", KEY_CAPTURE_RATE = "capture-rate", KEY_BITRATE_MODE = "bitrate-mode", KEY_COMPLEXITY = "complexity",
        KEY_QUALITY = "quality", KEY_INTRA_REFRESH_PERIOD = "intra-refresh-period", KEY_STRIDE = "stride", KEY_SLICE_HEIGHT = "slice-height", KEY_PUSH_BLANK_BUFFERS_ON_STOP = "push-blank-buffers-on-shutdown",
        KEY_REPEAT_PREVIOUS_FRAME_AFTER = "repeat-previous-frame-after", KEY_TEMPORAL_LAYERING = "ts-schema", KEY_PREPEND_HEADER_TO_SYNC_FRAMES = "prepend-sps-pps-to-idr-frames",
        KEY_CROP_LEFT = "crop-left", KEY_CROP_RIGHT = "crop-right", KEY_CROP_TOP = "crop-top", KEY_CROP_BOTTOM = "crop-bottom", KEY_FEATURE_ = "feature-",
        KEY_ALLOW_FRAME_DROP = "allow-frame-drop", KEY_MAX_B_FRAMES = "max-bframes", KEY_LATENCY = "latency", KEY_MAX_PTS_GAP_TO_ENCODER = "max-pts-gap-to-encoder",
        KEY_CAPTION_SERVICE_NUMBER = "caption-service-number", KEY_TILE_WIDTH = "tile-width", KEY_TILE_HEIGHT = "tile-height", KEY_GRID_ROWS = "grid-rows", KEY_GRID_COLUMNS = "grid-cols";
    public static final int COLOR_STANDARD_BT709 = 1, COLOR_STANDARD_BT601_PAL = 2, COLOR_STANDARD_BT601_NTSC = 4, COLOR_STANDARD_BT2020 = 6,
        COLOR_RANGE_FULL = 1, COLOR_RANGE_LIMITED = 2, COLOR_TRANSFER_LINEAR = 1, COLOR_TRANSFER_SDR_VIDEO = 3, COLOR_TRANSFER_ST2084 = 6, COLOR_TRANSFER_HLG = 7;
    public static final int TYPE_NULL = 0, TYPE_INTEGER = 1, TYPE_LONG = 2, TYPE_FLOAT = 3, TYPE_STRING = 4, TYPE_BYTE_BUFFER = 5;

    private final Map<String, Object> mMap = new HashMap<String, Object>();
    public MediaFormat() {}
    public MediaFormat(MediaFormat other) { mMap.putAll(other.mMap); }
    public static MediaFormat createAudioFormat(String mime, int rate, int channels) { MediaFormat f = new MediaFormat(); f.setString(KEY_MIME, mime); f.setInteger(KEY_SAMPLE_RATE, rate); f.setInteger(KEY_CHANNEL_COUNT, channels); return f; }
    public static MediaFormat createVideoFormat(String mime, int w, int h) { MediaFormat f = new MediaFormat(); f.setString(KEY_MIME, mime); f.setInteger(KEY_WIDTH, w); f.setInteger(KEY_HEIGHT, h); return f; }
    public static MediaFormat createSubtitleFormat(String mime, String lang) { MediaFormat f = new MediaFormat(); f.setString(KEY_MIME, mime); f.setString(KEY_LANGUAGE, lang); return f; }
    public boolean containsKey(String k) { return mMap.containsKey(k); }
    public boolean containsFeature(String f) { return mMap.containsKey(KEY_FEATURE_ + f); }
    public int getValueTypeForKey(String k) { Object v = mMap.get(k); return v == null ? TYPE_NULL : v instanceof Integer ? TYPE_INTEGER : v instanceof Long ? TYPE_LONG : v instanceof Float ? TYPE_FLOAT : v instanceof String ? TYPE_STRING : TYPE_BYTE_BUFFER; }
    private Object need(String k) { Object v = mMap.get(k); if (v == null) throw new NullPointerException("No value for " + k); return v; }
    public int getInteger(String k) { return ((Number) need(k)).intValue(); }
    public int getInteger(String k, int d) { Object v = mMap.get(k); return v instanceof Number ? ((Number) v).intValue() : d; }
    public long getLong(String k) { return ((Number) need(k)).longValue(); }
    public long getLong(String k, long d) { Object v = mMap.get(k); return v instanceof Number ? ((Number) v).longValue() : d; }
    public float getFloat(String k) { return ((Number) need(k)).floatValue(); }
    public float getFloat(String k, float d) { Object v = mMap.get(k); return v instanceof Number ? ((Number) v).floatValue() : d; }
    public String getString(String k) { Object v = mMap.get(k); return v == null ? null : v.toString(); }
    public String getString(String k, String d) { String v = getString(k); return v == null ? d : v; }
    public ByteBuffer getByteBuffer(String k) { Object v = mMap.get(k); return v instanceof ByteBuffer ? ((ByteBuffer) v).duplicate() : null; }
    public ByteBuffer getByteBuffer(String k, ByteBuffer d) { ByteBuffer v = getByteBuffer(k); return v == null ? d : v; }
    public Number getNumber(String k) { Object v = mMap.get(k); return v instanceof Number ? (Number) v : null; }
    public Number getNumber(String k, Number d) { Number v = getNumber(k); return v == null ? d : v; }
    public boolean getFeatureEnabled(String f) { Object v = mMap.get(KEY_FEATURE_ + f); if (v == null) throw new IllegalArgumentException("feature is not specified"); return ((Number) v).intValue() != 0; }
    public void setInteger(String k, int v) { mMap.put(k, v); }
    public void setLong(String k, long v) { mMap.put(k, v); }
    public void setFloat(String k, float v) { mMap.put(k, v); }
    public void setString(String k, String v) { mMap.put(k, v); }
    public void setByteBuffer(String k, ByteBuffer v) { mMap.put(k, v); }
    public void setKey(String k) { mMap.put(k, null); }
    public void setFeatureEnabled(String f, boolean on) { mMap.put(KEY_FEATURE_ + f, on ? 1 : 0); }
    public void removeKey(String k) { mMap.remove(k); }
    public void removeFeature(String f) { mMap.remove(KEY_FEATURE_ + f); }
    public Set<String> getKeys() { return mMap.keySet(); }
    public Set<String> getFeatures() { Set<String> s = new HashSet<String>(); for (String k : mMap.keySet()) if (k.startsWith(KEY_FEATURE_)) s.add(k.substring(KEY_FEATURE_.length())); return s; }
    @Override public String toString() { return mMap.toString(); }
}
