package android.hardware.camera2.params;

import android.graphics.ImageFormat;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.ArrayList;

/** Picture sizes per format: frames (YUV, private, preview surfaces) at the camera's video sizes, JPEG at its photo sizes too. */
public final class StreamConfigurationMap {
    private final Size[] mFrames, mPhotos;
    /** sizes as {w, h} pairs, largest first */
    public StreamConfigurationMap(int[] frameSizes, int[] photoSizes) {
        mFrames = sizes(frameSizes);
        ArrayList<Size> p = new ArrayList<Size>();
        for (Size s : sizes(photoSizes)) if (!p.contains(s)) p.add(s);
        for (Size s : mFrames) if (!p.contains(s)) p.add(s);
        mPhotos = p.toArray(new Size[0]);
    }
    private static Size[] sizes(int[] a) { Size[] s = new Size[a.length / 2]; for (int i = 0; i < s.length; i++) s[i] = new Size(a[2 * i], a[2 * i + 1]); return s; }
    static boolean photo(int f) { return f == ImageFormat.JPEG; }
    static boolean frames(int f) { return f == ImageFormat.YUV_420_888 || f == ImageFormat.PRIVATE || f == ImageFormat.NV21 || f == ImageFormat.YV12; }
    public int[] getOutputFormats() { return new int[] { ImageFormat.PRIVATE, ImageFormat.YUV_420_888, ImageFormat.JPEG }; }
    public int[] getValidOutputFormatsForInput(int inputFormat) { return new int[0]; }
    public int[] getInputFormats() { return new int[0]; }
    public Size[] getInputSizes(int format) { return null; }
    public boolean isOutputSupportedFor(int format) { return photo(format) || format == ImageFormat.YUV_420_888 || format == ImageFormat.PRIVATE; }
    public static <T> boolean isOutputSupportedFor(Class<T> klass) {
        String n = klass.getName();
        return n.equals("android.graphics.SurfaceTexture") || n.equals("android.view.SurfaceHolder") || n.equals("android.media.ImageReader") || n.equals("android.media.MediaCodec") || n.equals("android.media.MediaRecorder");
    }
    public boolean isOutputSupportedFor(Surface surface) { return surface != null; }
    public <T> Size[] getOutputSizes(Class<T> klass) { return isOutputSupportedFor(klass) ? mFrames.clone() : null; }
    public Size[] getOutputSizes(int format) { return photo(format) ? mPhotos.clone() : isOutputSupportedFor(format) ? mFrames.clone() : null; }
    public Size[] getHighSpeedVideoSizes() { return new Size[0]; }
    public Range<Integer>[] getHighSpeedVideoFpsRangesFor(Size size) { throw new IllegalArgumentException("no high speed video at " + size); }
    @SuppressWarnings("unchecked") public Range<Integer>[] getHighSpeedVideoFpsRanges() { return new Range[0]; }
    public Size[] getHighSpeedVideoSizesFor(Range<Integer> fpsRange) { throw new IllegalArgumentException("no high speed video at " + fpsRange); }
    public Size[] getHighResolutionOutputSizes(int format) { return new Size[0]; }
    public long getOutputMinFrameDuration(int format, Size size) { return 33333333L; }
    public <T> long getOutputMinFrameDuration(Class<T> klass, Size size) { return 33333333L; }
    public long getOutputStallDuration(int format, Size size) { return photo(format) ? 200000000L : 0; }
    public <T> long getOutputStallDuration(Class<T> klass, Size size) { return 0; }
    public String toString() { return "StreamConfiguration(frames " + java.util.Arrays.toString(mFrames) + ", photos " + java.util.Arrays.toString(mPhotos) + ")"; }
}
