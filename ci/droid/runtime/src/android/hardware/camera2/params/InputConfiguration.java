package android.hardware.camera2.params;

public final class InputConfiguration {
    private final int mW, mH, mFormat;
    public InputConfiguration(int width, int height, int format) { mW = width; mH = height; mFormat = format; }
    public int getWidth() { return mW; }
    public int getHeight() { return mH; }
    public int getFormat() { return mFormat; }
    public boolean isMultiResolution() { return false; }
}
