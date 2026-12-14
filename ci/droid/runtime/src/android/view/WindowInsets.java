package android.view;

import android.graphics.Insets;

/** The runtime already keeps apps clear of the notch and home bar, so insets are zero. */
public final class WindowInsets {
    public static final WindowInsets CONSUMED = new WindowInsets();
    public WindowInsets() {}
    public WindowInsets(WindowInsets src) {}
    public int getSystemWindowInsetLeft() { return 0; }
    public int getSystemWindowInsetTop() { return 0; }
    public int getSystemWindowInsetRight() { return 0; }
    public int getSystemWindowInsetBottom() { return 0; }
    public int getStableInsetTop() { return 0; }
    public int getStableInsetBottom() { return 0; }
    public Insets getSystemWindowInsets() { return Insets.NONE; }
    public int getStableInsetLeft() { return 0; }
    public int getStableInsetRight() { return 0; }
    public Insets getStableInsets() { return Insets.NONE; }
    public Insets getSystemGestureInsets() { return Insets.NONE; }
    public Insets getMandatorySystemGestureInsets() { return Insets.NONE; }
    public Insets getTappableElementInsets() { return Insets.NONE; }
    public boolean hasStableInsets() { return false; }
    public WindowInsets consumeSystemWindowInsets(boolean l, boolean t, boolean r, boolean b) { return this; }
    public WindowInsets replaceSystemWindowInsets(android.graphics.Rect r) { return this; }
    public WindowInsets inset(Insets i) { return this; }
    public Insets getInsets(int typeMask) { return Insets.NONE; }
    public Insets getInsetsIgnoringVisibility(int typeMask) { return Insets.NONE; }
    public boolean isVisible(int typeMask) { return true; }
    public boolean hasSystemWindowInsets() { return false; }
    public boolean hasInsets() { return false; }
    public boolean isConsumed() { return true; }
    public boolean isRound() { return false; }
    public WindowInsets consumeSystemWindowInsets() { return this; }
    public WindowInsets consumeStableInsets() { return this; }
    public WindowInsets consumeDisplayCutout() { return this; }
    public WindowInsets replaceSystemWindowInsets(int l, int t, int r, int b) { return this; }
    public WindowInsets inset(int l, int t, int r, int b) { return this; }
    public DisplayCutout getDisplayCutout() { return null; }
    public static final class Type {
        public static int statusBars() { return 1; } public static int navigationBars() { return 2; } public static int captionBar() { return 4; } public static int ime() { return 8; }
        public static int systemGestures() { return 16; } public static int mandatorySystemGestures() { return 32; } public static int tappableElement() { return 64; } public static int displayCutout() { return 128; }
        public static int systemBars() { return 7; } public static int systemOverlays() { return 256; }
    }
    public static final class Builder { public Builder() {} public Builder(WindowInsets w) {} public Builder setInsets(int t, Insets i) { return this; } public Builder setSystemWindowInsets(Insets i) { return this; } public Builder setStableInsets(Insets i) { return this; } public Builder setTappableElementInsets(Insets i) { return this; } public Builder setSystemGestureInsets(Insets i) { return this; } public Builder setMandatorySystemGestureInsets(Insets i) { return this; } public Builder setInsetsIgnoringVisibility(int t, Insets i) { return this; } public Builder setVisible(int t, boolean v) { return this; } public Builder setDisplayCutout(DisplayCutout c) { return this; } public Builder setPrivacyIndicatorBounds(android.graphics.Rect r) { return this; } public WindowInsets build() { return new WindowInsets(); } }
}
