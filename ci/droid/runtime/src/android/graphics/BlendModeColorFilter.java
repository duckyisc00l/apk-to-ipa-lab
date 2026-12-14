package android.graphics;

public final class BlendModeColorFilter extends PorterDuffColorFilter {
    private final BlendMode mBlend;
    public BlendModeColorFilter(int color, BlendMode mode) { super(color, mode == BlendMode.SRC_ATOP ? PorterDuff.Mode.SRC_ATOP : mode == BlendMode.SRC ? PorterDuff.Mode.SRC : mode == BlendMode.MODULATE ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_IN); mBlend = mode; }
    public int getColor() { return lab$color(); }
    public BlendMode getMode() { return mBlend; }
}
