package android.media;

/** Decoders the platform can run: MP3 and AAC audio through AudioToolbox, H.264 and HEVC video in hardware (iPhone). */
public final class MediaCodecList {
    public static final int REGULAR_CODECS = 0, ALL_CODECS = 1;
    static final MediaCodecInfo[] CODECS = {
        new MediaCodecInfo("c2.lab.mp3.decoder", MediaFormat.MIMETYPE_AUDIO_MPEG),
        new MediaCodecInfo("c2.lab.aac.decoder", MediaFormat.MIMETYPE_AUDIO_AAC),
        new MediaCodecInfo("c2.lab.avc.decoder", MediaFormat.MIMETYPE_VIDEO_AVC),
        new MediaCodecInfo("c2.lab.hevc.decoder", MediaFormat.MIMETYPE_VIDEO_HEVC),
    };
    public MediaCodecList(int kind) {}
    public static int getCodecCount() { return CODECS.length; }
    public static MediaCodecInfo getCodecInfoAt(int i) { if (i < 0 || i >= CODECS.length) throw new IllegalArgumentException(); return CODECS[i]; }
    public MediaCodecInfo[] getCodecInfos() { return CODECS.clone(); }
    public String findDecoderForFormat(MediaFormat f) { String m = f.getString(MediaFormat.KEY_MIME); for (MediaCodecInfo c : CODECS) for (String t : c.getSupportedTypes()) if (t.equals(m)) return c.getName(); return null; }
    public String findEncoderForFormat(MediaFormat f) { return null; }
    static String mimeOf(String name) { for (MediaCodecInfo c : CODECS) if (c.getName().equals(name)) return c.getSupportedTypes()[0]; return null; }
}
