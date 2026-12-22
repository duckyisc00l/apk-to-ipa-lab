package android.view;

import android.graphics.*;
import android.util.DisplayMetrics;
import lab.droid.Droid;

public final class Display {
    public static final int DEFAULT_DISPLAY = 0, STATE_ON = 2, STATE_OFF = 1, INVALID_DISPLAY = -1;
    public static final int FLAG_SUPPORTS_PROTECTED_BUFFERS = 1, FLAG_SECURE = 2, FLAG_PRIVATE = 4, FLAG_PRESENTATION = 8, FLAG_ROUND = 16;
    /** the phone's own screen: secure and protected-buffer capable, not round, not a presentation screen */
    public int getFlags() { return FLAG_SUPPORTS_PROTECTED_BUFFERS | FLAG_SECURE; }
    // the runtime draws in standard colour (sRGB) without HDR headroom, so apps are told that, and pick their sRGB paths
    public boolean isWideColorGamut() { return false; }
    public boolean isHdrSdrRatioAvailable() { return false; }
    public float getHdrSdrRatio() { return 1f; }
    /** the name and maker of a plugged-in screen; the built-in screen has none, as on Android */
    public android.hardware.display.DeviceProductInfo getDeviceProductInfo() { return null; }
    public int getDisplayId() { return DEFAULT_DISPLAY; }
    public String getName() { return "iPhone"; }
    public int getWidth() { return Droid.be.screenWidth(); }
    public int getHeight() { return Droid.be.screenHeight(); }
    public void getSize(Point out) { out.x = getWidth(); out.y = getHeight(); }
    public void getRealSize(Point out) { getSize(out); }
    public void getRectSize(Rect out) { out.set(0, 0, getWidth(), getHeight()); }
    public void getCurrentSizeRange(Point smallest, Point largest) { int a = Math.min(getWidth(), getHeight()), b = Math.max(getWidth(), getHeight()); smallest.set(a, a); largest.set(b, b); }
    public void getMetrics(DisplayMetrics m) { m.setTo(Droid.app.getResources().getDisplayMetrics()); }
    public void getRealMetrics(DisplayMetrics m) { getMetrics(m); }
    public int getRotation() { return Droid.be.isLandscape() ? Surface.ROTATION_90 : Surface.ROTATION_0; }
    @Deprecated public int getOrientation() { return getRotation(); }
    public float getRefreshRate() { return Droid.be.refreshRate(); }
    /** frame pacing (Swappy, Unity 2022+): no offset from the screen's refresh, and the frame must be ready one refresh ahead */
    public long getAppVsyncOffsetNanos() { return 0; }
    public long getPresentationDeadlineNanos() { return (long) (1e9 / Math.max(1f, getRefreshRate())); }
    public float[] getSupportedRefreshRates() { float r = Droid.be.refreshRate(); return r > 60 ? new float[] { 60, r } : new float[] { r }; }
    public Mode getMode() { return new Mode(); }
    public Mode[] getSupportedModes() { return new Mode[] { new Mode() }; }
    public int getState() { return STATE_ON; }
    public boolean isValid() { return true; }
    public int getPixelFormat() { return PixelFormat.RGBA_8888; }
    public DisplayCutout getCutout() { return null; }
    public boolean isHdr() { return false; }
    public static final class Mode { public int getModeId() { return 1; } public int getPhysicalWidth() { return Droid.be.screenWidth(); } public int getPhysicalHeight() { return Droid.be.screenHeight(); } public float getRefreshRate() { return Droid.be.refreshRate(); } }
}
