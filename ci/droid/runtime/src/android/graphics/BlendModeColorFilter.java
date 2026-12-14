package android.graphics;

public final class BlendModeColorFilter extends PorterDuffColorFilter {
    public BlendModeColorFilter(int color, BlendMode mode) { super(color, PorterDuff.Mode.SRC_IN); }
}
