package com.google.android.gms.ads;

/** compile-time stand-in only (never built into an app): the app's own copy of Google's class is used */
public final class AdSize {
    public static final AdSize BANNER = null, FULL_BANNER = null, LARGE_BANNER = null, LEADERBOARD = null, MEDIUM_RECTANGLE = null,
        WIDE_SKYSCRAPER = null, SMART_BANNER = null, FLUID = null, INVALID = null;
    public static final int FULL_WIDTH = -1, AUTO_HEIGHT = -2;
    public AdSize(int w, int h) {}
    public int getWidth() { return 0; } public int getHeight() { return 0; }
    public boolean isFullWidth() { return false; } public boolean isAutoHeight() { return false; } public boolean isFluid() { return false; }
    public int getWidthInPixels(android.content.Context c) { return 0; } public int getHeightInPixels(android.content.Context c) { return 0; }
}
