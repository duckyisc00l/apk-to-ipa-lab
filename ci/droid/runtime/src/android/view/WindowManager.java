package android.view;

import java.util.*;
import lab.droid.Droid;

/** The window manager adds floating views as overlays on the app's own screen (iPhone has no system-wide overlays). */
public interface WindowManager extends ViewManager {
    class BadTokenException extends RuntimeException { public BadTokenException() {} public BadTokenException(String m) { super(m); } }
    Display getDefaultDisplay();
    void removeViewImmediate(View view);
    WindowMetrics getCurrentWindowMetrics();
    WindowMetrics getMaximumWindowMetrics();

    class LayoutParams extends ViewGroup.LayoutParams implements android.os.Parcelable {
        public static final int FIRST_APPLICATION_WINDOW = 1, TYPE_BASE_APPLICATION = 1, TYPE_APPLICATION = 2, TYPE_APPLICATION_STARTING = 3, TYPE_APPLICATION_PANEL = 1000,
                TYPE_APPLICATION_SUB_PANEL = 1002, TYPE_APPLICATION_ATTACHED_DIALOG = 1003, TYPE_SYSTEM_ALERT = 2003, TYPE_TOAST = 2005, TYPE_PHONE = 2002, TYPE_SYSTEM_OVERLAY = 2006,
                TYPE_APPLICATION_OVERLAY = 2038, LAST_APPLICATION_WINDOW = 99;
        public static final int FLAG_ALLOW_LOCK_WHILE_SCREEN_ON = 1, FLAG_DIM_BEHIND = 2, FLAG_BLUR_BEHIND = 4, FLAG_NOT_FOCUSABLE = 8, FLAG_NOT_TOUCHABLE = 16, FLAG_NOT_TOUCH_MODAL = 32,
                FLAG_KEEP_SCREEN_ON = 128, FLAG_LAYOUT_IN_SCREEN = 256, FLAG_LAYOUT_NO_LIMITS = 512, FLAG_FULLSCREEN = 1024, FLAG_FORCE_NOT_FULLSCREEN = 2048, FLAG_SECURE = 8192,
                FLAG_SCALED = 16384, FLAG_SHOW_WHEN_LOCKED = 524288, FLAG_TURN_SCREEN_ON = 2097152, FLAG_DISMISS_KEYGUARD = 4194304, FLAG_HARDWARE_ACCELERATED = 16777216,
                FLAG_LAYOUT_INSET_DECOR = 65536, FLAG_ALT_FOCUSABLE_IM = 131072, FLAG_WATCH_OUTSIDE_TOUCH = 262144, FLAG_TRANSLUCENT_STATUS = 67108864, FLAG_TRANSLUCENT_NAVIGATION = 134217728,
                FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS = Integer.MIN_VALUE, FLAG_LAYOUT_IN_OVERSCAN = 33554432, FLAG_LOCAL_FOCUS_MODE = 268435456;
        public static final int SOFT_INPUT_STATE_UNSPECIFIED = 0, SOFT_INPUT_STATE_UNCHANGED = 1, SOFT_INPUT_STATE_HIDDEN = 2, SOFT_INPUT_STATE_ALWAYS_HIDDEN = 3, SOFT_INPUT_STATE_VISIBLE = 4,
                SOFT_INPUT_STATE_ALWAYS_VISIBLE = 5, SOFT_INPUT_ADJUST_UNSPECIFIED = 0, SOFT_INPUT_ADJUST_RESIZE = 16, SOFT_INPUT_ADJUST_PAN = 32, SOFT_INPUT_ADJUST_NOTHING = 48, SOFT_INPUT_MASK_ADJUST = 240;
        public static final int LAYOUT_IN_DISPLAY_CUTOUT_MODE_DEFAULT = 0, LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES = 1, LAYOUT_IN_DISPLAY_CUTOUT_MODE_NEVER = 2, LAYOUT_IN_DISPLAY_CUTOUT_MODE_ALWAYS = 3;
        public static final float BRIGHTNESS_OVERRIDE_NONE = -1, BRIGHTNESS_OVERRIDE_OFF = 0, BRIGHTNESS_OVERRIDE_FULL = 1;
        public static final int ROTATION_ANIMATION_ROTATE = 0;
        public int x, y, type = TYPE_APPLICATION, flags, softInputMode, gravity, windowAnimations, format, systemUiVisibility, layoutInDisplayCutoutMode, rotationAnimation, preferredDisplayModeId;
        public float horizontalMargin, verticalMargin, dimAmount = -1, alpha = 1, screenBrightness = -1, buttonBrightness = -1, horizontalWeight, verticalWeight, preferredRefreshRate;
        public android.os.IBinder token;
        public String packageName;
        public int screenOrientation = -1;
        public LayoutParams() { super(-1, -1); }
        public LayoutParams(int type) { super(-1, -1); this.type = type; }
        public LayoutParams(int type, int flags) { this(type); this.flags = flags; }
        public LayoutParams(int type, int flags, int format) { this(type, flags); this.format = format; }
        public LayoutParams(int w, int h, int type, int flags, int format) { super(w, h); this.type = type; this.flags = flags; this.format = format; }
        public LayoutParams(int w, int h, int x, int y, int type, int flags, int format) { this(w, h, type, flags, format); this.x = x; this.y = y; }
        public final void setTitle(CharSequence t) {}
        public final CharSequence getTitle() { return ""; }
        public final int copyFrom(LayoutParams o) { width = o.width; height = o.height; x = o.x; y = o.y; type = o.type; flags = o.flags; softInputMode = o.softInputMode; gravity = o.gravity; dimAmount = o.dimAmount; alpha = o.alpha; screenBrightness = o.screenBrightness; return 0; }
        public void setFitInsetsTypes(int t) {}
        public void setFitInsetsSides(int s) {}
        public void setFitInsetsIgnoringVisibility(boolean i) {}
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
    }

    /** the WindowManager the runtime hands out */
    final class Lab implements WindowManager {
        private final Map<View, View> mOverlays = new HashMap<View, View>();
        public Display getDefaultDisplay() { return new Display(); }
        public WindowMetrics getCurrentWindowMetrics() { return new WindowMetrics(new android.graphics.Rect(0, 0, Droid.be.screenWidth(), Droid.be.screenHeight()), new WindowInsets()); }
        public WindowMetrics getMaximumWindowMetrics() { return getCurrentWindowMetrics(); }
        private static android.widget.FrameLayout.LayoutParams lab$frame(ViewGroup.LayoutParams p) {
            int g = p instanceof LayoutParams ? ((LayoutParams) p).gravity : 0;
            android.widget.FrameLayout.LayoutParams lp = new android.widget.FrameLayout.LayoutParams(p.width, p.height, g == 0 ? android.view.Gravity.TOP | android.view.Gravity.START : g);
            if (p instanceof LayoutParams) { lp.leftMargin = ((LayoutParams) p).x; lp.topMargin = ((LayoutParams) p).y; }
            return lp;
        }
        public void addView(View v, ViewGroup.LayoutParams p) { mOverlays.put(v, v); Droid.addOverlay(v, lab$frame(p)); }
        // as Android, moving or resizing a window keeps it attached: taking it off and on again ran its detach code
        // (a Compose pop-up dropped its content mid-layout)
        public void updateViewLayout(View v, ViewGroup.LayoutParams p) { if (mOverlays.containsKey(v)) { v.setLayoutParams(lab$frame(p)); Droid.requestLayout(); } }
        public void removeView(View v) { if (mOverlays.remove(v) != null) Droid.removeOverlay(v); }
        public void removeViewImmediate(View v) { removeView(v); }
    }
}
