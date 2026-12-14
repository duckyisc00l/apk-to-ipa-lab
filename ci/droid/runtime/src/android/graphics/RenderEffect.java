package android.graphics;

/**
 * A view effect (blur, colour filter, offset, shader). Apps make these for frosted backgrounds and dimmed
 * screens; the runtime keeps what was asked for so a backend can draw it, and a view without one looks as it
 * does on Android versions before 12, which most of these apps already handle.
 */
public final class RenderEffect {
    public final String lab$kind; public final float lab$x, lab$y; public final Object lab$what; public final RenderEffect lab$input;
    private RenderEffect(String kind, float x, float y, Object what, RenderEffect input) { lab$kind = kind; lab$x = x; lab$y = y; lab$what = what; lab$input = input; }
    public static RenderEffect createOffsetEffect(float dx, float dy) { return new RenderEffect("offset", dx, dy, null, null); }
    public static RenderEffect createOffsetEffect(float dx, float dy, RenderEffect input) { return new RenderEffect("offset", dx, dy, null, input); }
    public static RenderEffect createBlurEffect(float rx, float ry, RenderEffect input, Shader.TileMode mode) { return new RenderEffect("blur", rx, ry, mode, input); }
    public static RenderEffect createBlurEffect(float rx, float ry, Shader.TileMode mode) { return new RenderEffect("blur", rx, ry, mode, null); }
    public static RenderEffect createBitmapEffect(Bitmap b) { return new RenderEffect("bitmap", 0, 0, b, null); }
    public static RenderEffect createBitmapEffect(Bitmap b, Rect src, Rect dst) { return new RenderEffect("bitmap", 0, 0, b, null); }
    public static RenderEffect createColorFilterEffect(ColorFilter f, RenderEffect input) { return new RenderEffect("colorFilter", 0, 0, f, input); }
    public static RenderEffect createColorFilterEffect(ColorFilter f) { return new RenderEffect("colorFilter", 0, 0, f, null); }
    public static RenderEffect createBlendModeEffect(RenderEffect dst, RenderEffect src, BlendMode mode) { return new RenderEffect("blend", 0, 0, mode, src); }
    public static RenderEffect createChainEffect(RenderEffect outer, RenderEffect inner) { return new RenderEffect("chain", 0, 0, outer, inner); }
    public static RenderEffect createShaderEffect(Shader s) { return new RenderEffect("shader", 0, 0, s, null); }
}
