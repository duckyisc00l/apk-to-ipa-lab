package android.media;

/**
 * Video recording presets. Profiles exist only where the runtime can record video (Av.openVideoWriter);
 * sizes are the ones iPhone cameras record (480p, 720p, 1080p, 4K), H.264 with AAC sound in MPEG-4.
 */
public class CamcorderProfile {
    public static final int QUALITY_LOW = 0, QUALITY_HIGH = 1, QUALITY_QCIF = 2, QUALITY_CIF = 3, QUALITY_480P = 4, QUALITY_720P = 5,
        QUALITY_1080P = 6, QUALITY_QVGA = 7, QUALITY_2160P = 8, QUALITY_VGA = 9, QUALITY_4KDCI = 10, QUALITY_QHD = 11, QUALITY_2K = 12, QUALITY_8KUHD = 13;
    public static final int QUALITY_TIME_LAPSE_LOW = 1000, QUALITY_TIME_LAPSE_HIGH = 1001, QUALITY_HIGH_SPEED_LOW = 2000, QUALITY_HIGH_SPEED_HIGH = 2001;

    public int duration = 30, quality, fileFormat = MediaRecorder.OutputFormat.MPEG_4, videoCodec = MediaRecorder.VideoEncoder.H264,
        videoBitRate, videoFrameRate = 30, videoFrameWidth, videoFrameHeight,
        audioCodec = MediaRecorder.AudioEncoder.AAC, audioBitRate = 96000, audioSampleRate = 48000, audioChannels = 1;

    private static int[] size(int q) {
        switch (q) {
            case QUALITY_LOW: case QUALITY_480P: case QUALITY_TIME_LAPSE_LOW: return new int[] { 720, 480 };
            case QUALITY_VGA: return new int[] { 640, 480 };
            case QUALITY_720P: return new int[] { 1280, 720 };
            case QUALITY_HIGH: case QUALITY_1080P: case QUALITY_TIME_LAPSE_HIGH: return new int[] { 1920, 1080 };
            default: return null;   // CIF, QCIF, QVGA, 4K and high-speed modes aren't offered
        }
    }
    private static Boolean sCan;
    private static synchronized boolean can() { if (sCan == null) sCan = MediaRecorder.lab$canRecordVideo(); return sCan; }
    public static boolean hasProfile(int quality) { return hasProfile(0, quality); }
    public static boolean hasProfile(int cameraId, int quality) { return can() && size(quality) != null; }
    public static CamcorderProfile get(int quality) { return get(0, quality); }
    public static CamcorderProfile get(int cameraId, int quality) {
        int[] s = size(quality);
        if (s == null || !can()) throw new RuntimeException("no camcorder profile for quality " + quality);
        CamcorderProfile p = new CamcorderProfile();
        p.quality = quality; p.videoFrameWidth = s[0]; p.videoFrameHeight = s[1];
        p.videoBitRate = s[0] * s[1] * 6;   // about 12 Mbit/s at 1080p, like the iPhone camera
        return p;
    }
}
