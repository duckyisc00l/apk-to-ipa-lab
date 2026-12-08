package android.graphics;

public class PorterDuffColorFilter extends ColorFilter {
    private final int mColor; private final PorterDuff.Mode mMode;
    public PorterDuffColorFilter(int color, PorterDuff.Mode mode) { mColor = color; mMode = mode; }
    public int lab$color() { return mColor; }
    public PorterDuff.Mode lab$mode() { return mMode; }
}
