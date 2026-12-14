package android.util;

public class TypedValue {
    public static final int TYPE_NULL = 0, TYPE_REFERENCE = 1, TYPE_ATTRIBUTE = 2, TYPE_STRING = 3, TYPE_FLOAT = 4, TYPE_DIMENSION = 5, TYPE_FRACTION = 6,
            TYPE_FIRST_INT = 16, TYPE_INT_DEC = 16, TYPE_INT_HEX = 17, TYPE_INT_BOOLEAN = 18, TYPE_FIRST_COLOR_INT = 28, TYPE_INT_COLOR_ARGB8 = 28,
            TYPE_INT_COLOR_RGB8 = 29, TYPE_INT_COLOR_ARGB4 = 30, TYPE_INT_COLOR_RGB4 = 31, TYPE_LAST_COLOR_INT = 31, TYPE_LAST_INT = 31;
    public static final int COMPLEX_UNIT_PX = 0, COMPLEX_UNIT_DIP = 1, COMPLEX_UNIT_SP = 2, COMPLEX_UNIT_PT = 3, COMPLEX_UNIT_IN = 4, COMPLEX_UNIT_MM = 5,
            COMPLEX_UNIT_SHIFT = 0, COMPLEX_UNIT_MASK = 15, COMPLEX_UNIT_FRACTION = 0, COMPLEX_UNIT_FRACTION_PARENT = 1;
    public static final int DENSITY_DEFAULT = 0, DENSITY_NONE = 65535, DATA_NULL_UNDEFINED = 0, DATA_NULL_EMPTY = 1;
    public int type, data, assetCookie, resourceId, changingConfigurations, density, sourceResourceId;
    public CharSequence string;
    /** pixels for dimension values (exact, before rounding) */
    public float lab$px;
    public static float applyDimension(int unit, float value, DisplayMetrics m) {
        switch (unit) {
            case COMPLEX_UNIT_PX: return value;
            case COMPLEX_UNIT_DIP: return value * m.density;
            case COMPLEX_UNIT_SP: return value * m.scaledDensity;
            case COMPLEX_UNIT_PT: return value * m.xdpi * (1.0f / 72);
            case COMPLEX_UNIT_IN: return value * m.xdpi;
            case COMPLEX_UNIT_MM: return value * m.xdpi * (1.0f / 25.4f);
        }
        return 0;
    }
    public static float deriveDimension(int unit, float px, DisplayMetrics m) { float one = applyDimension(unit, 1, m); return one == 0 ? 0 : px / one; }
    public static float convertPixelsToDimension(int unit, float px, DisplayMetrics m) { return deriveDimension(unit, px, m); }
    public static float complexToFloat(int complex) { return complex; }
    public static float complexToDimension(int data, DisplayMetrics m) { return data; }
    public static int complexToDimensionPixelSize(int data, DisplayMetrics m) { return data; }
    public static int complexToDimensionPixelOffset(int data, DisplayMetrics m) { return data; }
    public static float complexToFraction(int data, float base, float pbase) { return 0; }
    public final float getFloat() { return Float.intBitsToFloat(data); }
    public float getDimension(DisplayMetrics m) { return lab$px != 0 ? lab$px : data; }
    public int getComplexUnit() { return COMPLEX_UNIT_PX; }
    /** fractions ("50%", "25%p"): lab$px holds the fraction (0.5), lab$parentFraction says %p */
    public boolean lab$parentFraction;
    public float getFraction(float base, float pbase) { return type == TYPE_FRACTION ? lab$px * (lab$parentFraction ? pbase : base) : 0; }
    public final CharSequence coerceToString() { return string != null ? string : String.valueOf(data); }
    public boolean isColorType() { return type >= TYPE_FIRST_COLOR_INT && type <= TYPE_LAST_COLOR_INT; }
    public void setTo(TypedValue o) { type = o.type; data = o.data; string = o.string; resourceId = o.resourceId; lab$px = o.lab$px; lab$parentFraction = o.lab$parentFraction; }
    public String toString() { return "TypedValue{t=0x" + Integer.toHexString(type) + "/d=0x" + Integer.toHexString(data) + (string != null ? " \"" + string + "\"" : "") + "}"; }
}
