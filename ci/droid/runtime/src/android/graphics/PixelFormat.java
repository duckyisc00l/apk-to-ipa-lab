package android.graphics;

public class PixelFormat {
    public static final int UNKNOWN = 0, TRANSLUCENT = -3, TRANSPARENT = -2, OPAQUE = -1, RGBA_8888 = 1, RGBX_8888 = 2, RGB_888 = 3, RGB_565 = 4, RGBA_F16 = 22;
    public static boolean formatHasAlpha(int f) { return f == TRANSLUCENT || f == TRANSPARENT || f == RGBA_8888 || f == RGBA_F16; }
}
