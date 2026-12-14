package android.view;

public final class DisplayCutout {
    public int getSafeInsetTop() { return 0; }
    public int getSafeInsetBottom() { return 0; }
    public int getSafeInsetLeft() { return 0; }
    public int getSafeInsetRight() { return 0; }
    public android.graphics.Insets getWaterfallInsets() { return android.graphics.Insets.NONE; }
    public android.graphics.Rect getBoundingRectTop() { return new android.graphics.Rect(); }
    public android.graphics.Rect getBoundingRectBottom() { return new android.graphics.Rect(); }
    public android.graphics.Rect getBoundingRectLeft() { return new android.graphics.Rect(); }
    public android.graphics.Rect getBoundingRectRight() { return new android.graphics.Rect(); }
    public java.util.List<android.graphics.Rect> getBoundingRects() { return new java.util.ArrayList<android.graphics.Rect>(); }
}
