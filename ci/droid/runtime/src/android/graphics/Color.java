package android.graphics;

public class Color {
    public static final int BLACK = 0xFF000000, DKGRAY = 0xFF444444, GRAY = 0xFF888888, LTGRAY = 0xFFCCCCCC, WHITE = 0xFFFFFFFF, RED = 0xFFFF0000,
            GREEN = 0xFF00FF00, BLUE = 0xFF0000FF, YELLOW = 0xFFFFFF00, CYAN = 0xFF00FFFF, MAGENTA = 0xFFFF00FF, TRANSPARENT = 0;
    private final float[] mC;
    public Color() { mC = new float[] { 0, 0, 0, 1 }; }
    private Color(float r, float g, float b, float a) { mC = new float[] { r, g, b, a }; }
    public static int alpha(int c) { return c >>> 24; }
    public static int red(int c) { return (c >> 16) & 0xFF; }
    public static int green(int c) { return (c >> 8) & 0xFF; }
    public static int blue(int c) { return c & 0xFF; }
    public static int rgb(int r, int g, int b) { return 0xff000000 | (r << 16) | (g << 8) | b; }
    public static int rgb(float r, float g, float b) { return rgb(Math.round(r * 255), Math.round(g * 255), Math.round(b * 255)); }
    public static int argb(int a, int r, int g, int b) { return (a << 24) | (r << 16) | (g << 8) | b; }
    public static int argb(float a, float r, float g, float b) { return argb(Math.round(a * 255), Math.round(r * 255), Math.round(g * 255), Math.round(b * 255)); }
    public static float luminance(int c) { double r = lin(red(c) / 255.0), g = lin(green(c) / 255.0), b = lin(blue(c) / 255.0); return (float) (0.2126 * r + 0.7152 * g + 0.0722 * b); }
    private static double lin(double v) { return v <= 0.04045 ? v / 12.92 : Math.pow((v + 0.055) / 1.055, 2.4); }
    public static Color valueOf(int c) { return new Color(red(c) / 255f, green(c) / 255f, blue(c) / 255f, alpha(c) / 255f); }
    public static Color valueOf(float r, float g, float b) { return new Color(r, g, b, 1); }
    public static Color valueOf(float r, float g, float b, float a) { return new Color(r, g, b, a); }
    public int toArgb() { return argb(mC[3], mC[0], mC[1], mC[2]); }
    public float red() { return mC[0]; }
    public float green() { return mC[1]; }
    public float blue() { return mC[2]; }
    public float alpha() { return mC[3]; }
    public static long pack(int c) { return ((long) c) << 32; }
    /** a colour long: sRGB ones carry ARGB in the top half; others carry half-float R, G, B and a 10-bit alpha */
    public static int toArgb(long c) {
        if ((c & 0x3fL) == 0) return (int) (c >> 32);
        float r = half((short) (c >>> 48)), g = half((short) (c >>> 32)), b = half((short) (c >>> 16)), a = ((c >>> 6) & 0x3ff) / 1023f;
        return argb(clamp(a), clamp(r), clamp(g), clamp(b));
    }
    private static float clamp(float v) { return v < 0 ? 0 : v > 1 ? 1 : v; }
    private static float half(short h) { return android.util.Half.toFloat(h); }
    public static long pack(float r, float g, float b) { return pack(argb(1f, clamp(r), clamp(g), clamp(b))); }
    public static long pack(float r, float g, float b, float a) { return pack(argb(clamp(a), clamp(r), clamp(g), clamp(b))); }
    public static long pack(float r, float g, float b, float a, ColorSpace cs) { return pack(r, g, b, a); }
    public static long convert(int c, ColorSpace cs) { return pack(c); }
    public static long convert(long c, ColorSpace cs) { return c; }
    public static boolean isSrgb(long c) { return (c & 0x3fL) == 0; }
    public static boolean isInColorSpace(long c, ColorSpace cs) { return cs != null && cs.getId() == (int) (c & 0x3fL); }
    public static boolean isWideGamut(long c) { return false; }
    public static ColorSpace colorSpace(long c) { return ColorSpace.get(ColorSpace.Named.SRGB); }
    public static float red(long c) { return red(toArgb(c)) / 255f; }
    public static float green(long c) { return green(toArgb(c)) / 255f; }
    public static float blue(long c) { return blue(toArgb(c)) / 255f; }
    public static float alpha(long c) { return alpha(toArgb(c)) / 255f; }
    public static float luminance(long c) { return luminance(toArgb(c)); }
    public static Color valueOf(long c) { return valueOf(toArgb(c)); }
    public long pack() { return pack(toArgb()); }
    public ColorSpace getColorSpace() { return ColorSpace.get(ColorSpace.Named.SRGB); }
    public float[] getComponents() { return mC.clone(); }
    public int getComponentCount() { return 4; }
    public float getComponent(int i) { return mC[i]; }
    public boolean isSrgb() { return true; }
    public static int parseColor(String s) {
        if (s.startsWith("#")) { int c = lab.droid.Res.parseColor(s); if (c == 0 && !s.matches("#0+")) throw new IllegalArgumentException("Unknown color"); return c; }
        String n = s.toLowerCase();
        if (n.equals("black")) return BLACK; if (n.equals("white")) return WHITE; if (n.equals("red")) return RED; if (n.equals("green")) return GREEN; if (n.equals("blue")) return BLUE;
        if (n.equals("yellow")) return YELLOW; if (n.equals("cyan") || n.equals("aqua")) return CYAN; if (n.equals("magenta") || n.equals("fuchsia")) return MAGENTA;
        if (n.equals("gray") || n.equals("grey")) return GRAY; if (n.equals("lightgray") || n.equals("lightgrey")) return LTGRAY; if (n.equals("darkgray") || n.equals("darkgrey")) return DKGRAY;
        if (n.equals("lime")) return 0xFF00FF00; if (n.equals("maroon")) return 0xFF800000; if (n.equals("navy")) return 0xFF000080; if (n.equals("olive")) return 0xFF808000;
        if (n.equals("purple")) return 0xFF800080; if (n.equals("silver")) return 0xFFC0C0C0; if (n.equals("teal")) return 0xFF008080; if (n.equals("transparent")) return 0;
        throw new IllegalArgumentException("Unknown color");
    }
    public static void colorToHSV(int c, float[] hsv) { RGBToHSV(red(c), green(c), blue(c), hsv); }
    public static void RGBToHSV(int r, int g, int b, float[] hsv) {
        float rf = r / 255f, gf = g / 255f, bf = b / 255f, max = Math.max(rf, Math.max(gf, bf)), min = Math.min(rf, Math.min(gf, bf)), d = max - min, h;
        if (d == 0) h = 0; else if (max == rf) h = 60 * (((gf - bf) / d) % 6); else if (max == gf) h = 60 * ((bf - rf) / d + 2); else h = 60 * ((rf - gf) / d + 4);
        if (h < 0) h += 360;
        hsv[0] = h; hsv[1] = max == 0 ? 0 : d / max; hsv[2] = max;
    }
    public static int HSVToColor(float[] hsv) { return HSVToColor(255, hsv); }
    public static int HSVToColor(int alpha, float[] hsv) {
        float h = hsv[0], s = hsv[1], v = hsv[2], c = v * s, x = c * (1 - Math.abs((h / 60f) % 2 - 1)), m = v - c, r, g, b;
        if (h < 60) { r = c; g = x; b = 0; } else if (h < 120) { r = x; g = c; b = 0; } else if (h < 180) { r = 0; g = c; b = x; } else if (h < 240) { r = 0; g = x; b = c; } else if (h < 300) { r = x; g = 0; b = c; } else { r = c; g = 0; b = x; }
        return argb(alpha, Math.round((r + m) * 255), Math.round((g + m) * 255), Math.round((b + m) * 255));
    }
}
