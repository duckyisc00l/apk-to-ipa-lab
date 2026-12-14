package android.view;

import android.content.Context;
import lab.droid.Droid;

/** Touch and scroll constants, in pixels at the screen's density (Android's defaults). */
public class ViewConfiguration {
    private static ViewConfiguration sInstance;
    private final float d;
    @Deprecated public ViewConfiguration() { d = Droid.res == null ? 1 : Droid.res.density(); }
    public static ViewConfiguration get(Context c) { if (sInstance == null) sInstance = new ViewConfiguration(); return sInstance; }
    private int px(float dp) { return (int) (dp * d + 0.5f); }
    public int getScaledTouchSlop() { return px(8); }
    public int getScaledPagingTouchSlop() { return px(16); }
    public int getScaledDoubleTapSlop() { return px(100); }
    public int getScaledWindowTouchSlop() { return px(16); }
    public int getScaledMinimumFlingVelocity() { return px(50); }
    public int getScaledMaximumFlingVelocity() { return px(8000); }
    public int getScaledMinimumFlingVelocity(int inputDeviceId, int axis, int source) { return getScaledMinimumFlingVelocity(); }
    public int getScaledMaximumFlingVelocity(int inputDeviceId, int axis, int source) { return getScaledMaximumFlingVelocity(); }
    public int getScaledMinimumScalingSpan() { return px(170); }
    public int getScaledEdgeSlop() { return px(12); }
    public int getScaledFadingEdgeLength() { return px(12); }
    public int getScaledScrollBarSize() { return px(4); }
    public int getScaledOverscrollDistance() { return 0; }
    public int getScaledOverflingDistance() { return px(6); }
    public int getScaledHoverSlop() { return px(4); }
    public float getScaledHorizontalScrollFactor() { return px(64); }
    public float getScaledVerticalScrollFactor() { return px(64); }
    public int getScaledAmbiguousGestureMultiplier() { return 2; }
    public boolean hasPermanentMenuKey() { return false; }
    public boolean shouldShowMenuShortcutsWhenKeyboardPresent() { return false; }
    public int getScaledMaximumDrawingCacheSize() { return 4 * 1170 * 2532; }
    public static int getTouchSlop() { return 8; }
    public static int getDoubleTapSlop() { return 100; }
    public static int getEdgeSlop() { return 12; }
    public static int getMinimumFlingVelocity() { return 50; }
    public static int getMaximumFlingVelocity() { return 8000; }
    public static int getScrollBarSize() { return 4; }
    public static int getScrollBarFadeDuration() { return 250; }
    public static int getScrollDefaultDelay() { return 300; }
    public static int getFadingEdgeLength() { return 12; }
    public static int getPressedStateDuration() { return 64; }
    public static int getLongPressTimeout() { return 400; }
    public static int getMultiPressTimeout() { return 300; }
    public static int getKeyRepeatTimeout() { return 400; }
    public static int getKeyRepeatDelay() { return 50; }
    public static int getTapTimeout() { return 100; }
    public static int getJumpTapTimeout() { return 500; }
    public static int getDoubleTapTimeout() { return 300; }
    public static int getWindowTouchSlop() { return 16; }
    public static long getZoomControlsTimeout() { return 3000; }
    public static long getGlobalActionKeyTimeout() { return 500; }
    public static float getScrollFriction() { return 0.015f; }
    public static long getDefaultActionModeHideDuration() { return 2000; }
    public static int getMaximumDrawingCacheSize() { return 4 * 1170 * 2532; }
}
