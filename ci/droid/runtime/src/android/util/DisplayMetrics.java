package android.util;

public class DisplayMetrics {
    public static final int DENSITY_LOW = 120, DENSITY_MEDIUM = 160, DENSITY_DEFAULT = 160, DENSITY_TV = 213, DENSITY_HIGH = 240, DENSITY_XHIGH = 320,
            DENSITY_XXHIGH = 480, DENSITY_XXXHIGH = 640, DENSITY_420 = 420, DENSITY_440 = 440, DENSITY_560 = 560, DENSITY_DEVICE_STABLE = 480;
    public int widthPixels, heightPixels, densityDpi = 480;
    public float density = 3, scaledDensity = 3, xdpi = 480, ydpi = 480;
    public void setTo(DisplayMetrics o) { widthPixels = o.widthPixels; heightPixels = o.heightPixels; densityDpi = o.densityDpi; density = o.density; scaledDensity = o.scaledDensity; xdpi = o.xdpi; ydpi = o.ydpi; }
    public void setToDefaults() {}
    public boolean equals(DisplayMetrics o) { return o != null && o.widthPixels == widthPixels && o.heightPixels == heightPixels && o.density == density; }
    public String toString() { return "DisplayMetrics{density=" + density + ", width=" + widthPixels + ", height=" + heightPixels + "}"; }
}
