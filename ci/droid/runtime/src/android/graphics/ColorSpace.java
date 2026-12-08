package android.graphics;

/**
 * Colour spaces. The iPhone draws in sRGB (Display P3 on wide-gamut screens, which iOS maps for us), so every named
 * space is an RGB space with its own name and id; conversions between them pass values through unchanged. That is
 * what Compose and image code need: a non-null space to tag bitmaps and colours with, and sRGB answering as sRGB.
 */
public abstract class ColorSpace {
    public enum Named { SRGB, LINEAR_SRGB, EXTENDED_SRGB, LINEAR_EXTENDED_SRGB, BT709, BT2020, DCI_P3, DISPLAY_P3, NTSC_1953, SMPTE_C, ADOBE_RGB, PRO_PHOTO_RGB, ACES, ACESCG, CIE_XYZ, CIE_LAB, BT2020_HLG, BT2020_PQ, OK_LAB }
    public enum Model {
        RGB(3), XYZ(3), LAB(3), CMYK(4);
        private final int n; Model(int n) { this.n = n; }
        public int getComponentCount() { return n; }
    }
    public enum RenderIntent { PERCEPTUAL, RELATIVE, SATURATION, ABSOLUTE }
    public static final float[] ILLUMINANT_D50 = { 0.345704f, 0.358540f }, ILLUMINANT_D65 = { 0.31271f, 0.32902f };
    public static final int MIN_ID = -1, MAX_ID = 63;

    private final String mName; private final Model mModel; private final int mId;
    ColorSpace(String name, Model model, int id) { mName = name; mModel = model; mId = id; }
    public String getName() { return mName; }
    public int getId() { return mId; }
    public Model getModel() { return mModel; }
    public int getComponentCount() { return mModel.getComponentCount(); }
    public boolean isSrgb() { return mId == Named.SRGB.ordinal(); }
    public boolean isWideGamut() { return false; }
    public abstract float getMinValue(int component);
    public abstract float getMaxValue(int component);
    public float[] toXyz(float r, float g, float b) { return toXyz(new float[] { r, g, b }); }
    public abstract float[] toXyz(float[] v);
    public float[] fromXyz(float x, float y, float z) { float[] v = new float[mModel.getComponentCount()]; v[0] = x; v[1] = y; v[2] = z; return fromXyz(v); }
    public abstract float[] fromXyz(float[] v);
    public String toString() { return mName + " (id=" + mId + ", model=" + mModel + ")"; }

    private static final ColorSpace[] sNamed = new ColorSpace[Named.values().length];
    public static ColorSpace get(Named n) {
        synchronized (sNamed) {
            ColorSpace c = sNamed[n.ordinal()];
            if (c == null) {
                Model m = n == Named.CIE_XYZ ? Model.XYZ : (n == Named.CIE_LAB || n == Named.OK_LAB) ? Model.LAB : Model.RGB;
                c = m == Model.RGB ? new Rgb(name(n), n.ordinal()) : new Plain(name(n), m, n.ordinal());
                sNamed[n.ordinal()] = c;
            }
            return c;
        }
    }
    public static ColorSpace getFromDataSpace(int dataSpace) { return get(Named.SRGB); }
    public int getDataSpace() { return 0; }
    public static ColorSpace match(float[] toXYZD50, Rgb.TransferParameters f) { return get(Named.SRGB); }
    public static ColorSpace adapt(ColorSpace c, float[] whitePoint) { return c; }
    public static Connector connect(ColorSpace src) { return connect(src, get(Named.SRGB)); }
    public static Connector connect(ColorSpace src, ColorSpace dst) { return new Connector(src, dst); }
    public static Connector connect(ColorSpace src, ColorSpace dst, RenderIntent i) { return new Connector(src, dst); }
    private static String name(Named n) {
        switch (n) {
            case SRGB: return "sRGB IEC61966-2.1";
            case DISPLAY_P3: return "Display P3";
            case LINEAR_SRGB: return "sRGB IEC61966-2.1 (Linear)";
            case EXTENDED_SRGB: return "scRGB-nl IEC 61966-2-2:2003";
            case LINEAR_EXTENDED_SRGB: return "scRGB IEC 61966-2-2:2003";
            case CIE_XYZ: return "Generic XYZ";
            case CIE_LAB: return "Generic L*a*b*";
            default: return n.name();
        }
    }

    public static class Rgb extends ColorSpace {
        public static class TransferParameters {
            public final double a, b, c, d, e, f, g;
            public TransferParameters(double a, double b, double c, double d, double g) { this(a, b, c, d, 0, 0, g); }
            public TransferParameters(double a, double b, double c, double d, double e, double f, double g) { this.a = a; this.b = b; this.c = c; this.d = d; this.e = e; this.f = f; this.g = g; }
        }
        private static final float[] SRGB_PRIMARIES = { 0.640f, 0.330f, 0.300f, 0.600f, 0.150f, 0.060f };
        Rgb(String name, int id) { super(name, Model.RGB, id); }
        public Rgb(String name, float[] toXYZ, TransferParameters f) { super(name, Model.RGB, MIN_ID); }
        public Rgb(String name, float[] primaries, float[] whitePoint, TransferParameters f) { super(name, Model.RGB, MIN_ID); }
        public Rgb(String name, float[] primaries, float[] whitePoint, double gamma) { super(name, Model.RGB, MIN_ID); }
        public float getMinValue(int c) { return 0f; }
        public float getMaxValue(int c) { return 1f; }
        public float[] toXyz(float[] v) { return v; }
        public float[] fromXyz(float[] v) { return v; }
        public float[] getPrimaries() { return SRGB_PRIMARIES.clone(); }
        public float[] getWhitePoint() { return ILLUMINANT_D65.clone(); }
        public float[] getTransform() { return new float[] { 0.4124f, 0.2126f, 0.0193f, 0.3576f, 0.7152f, 0.1192f, 0.1805f, 0.0722f, 0.9505f }; }
        public float[] getInverseTransform() { return new float[] { 3.2406f, -0.9689f, 0.0557f, -1.5372f, 1.8758f, -0.2040f, -0.4986f, 0.0415f, 1.0570f }; }
        public TransferParameters getTransferParameters() { return new TransferParameters(1 / 1.055, 0.055 / 1.055, 1 / 12.92, 0.04045, 2.4); }
        public double getOpto(double x) { return x; }
        public double getEotf(double x) { return x; }
        public float[] toLinear(float[] v) { return v; }
        public float[] fromLinear(float[] v) { return v; }
        public float[] toLinear(float r, float g, float b) { return new float[] { r, g, b }; }
        public float[] fromLinear(float r, float g, float b) { return new float[] { r, g, b }; }
    }
    static final class Plain extends ColorSpace {
        Plain(String name, Model m, int id) { super(name, m, id); }
        public float getMinValue(int c) { return getModel() == Model.LAB && c > 0 ? -128f : 0f; }
        public float getMaxValue(int c) { return getModel() == Model.LAB ? (c == 0 ? 100f : 128f) : 2f; }
        public float[] toXyz(float[] v) { return v; }
        public float[] fromXyz(float[] v) { return v; }
    }
    public static class Connector {
        private final ColorSpace mSrc, mDst;
        Connector(ColorSpace s, ColorSpace d) { mSrc = s; mDst = d; }
        public ColorSpace getSource() { return mSrc; }
        public ColorSpace getDestination() { return mDst; }
        public RenderIntent getRenderIntent() { return RenderIntent.RELATIVE; }
        public float[] transform(float r, float g, float b) { return new float[] { r, g, b }; }
        public float[] transform(float[] v) { return v; }
    }
}
