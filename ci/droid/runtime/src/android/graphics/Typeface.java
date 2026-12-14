package android.graphics;

/** Fonts: the iPhone system font in normal or bold (the app's own font files are a later step). */
public class Typeface {
    public static final int NORMAL = 0, BOLD = 1, ITALIC = 2, BOLD_ITALIC = 3;
    public static final Typeface DEFAULT = new Typeface(NORMAL, "sans-serif"), DEFAULT_BOLD = new Typeface(BOLD, "sans-serif"),
            SANS_SERIF = new Typeface(NORMAL, "sans-serif"), SERIF = new Typeface(NORMAL, "serif"), MONOSPACE = new Typeface(NORMAL, "monospace");
    private final int mStyle; private final String mFamily;
    private Typeface(int style, String family) { mStyle = style; mFamily = family; }
    public int getStyle() { return mStyle; }
    public final boolean isBold() { return (mStyle & BOLD) != 0; }
    public final boolean isItalic() { return (mStyle & ITALIC) != 0; }
    public int getWeight() { return isBold() ? 700 : 400; }
    public static Typeface create(String family, int style) { return new Typeface(style, family == null ? "sans-serif" : family); }
    public static Typeface create(Typeface family, int style) { return new Typeface(style, family == null ? "sans-serif" : family.mFamily); }
    public static Typeface create(Typeface family, int weight, boolean italic) { return new Typeface((weight >= 600 ? BOLD : 0) | (italic ? ITALIC : 0), family == null ? "sans-serif" : family.mFamily); }
    public static Typeface defaultFromStyle(int style) { return new Typeface(style, "sans-serif"); }
    public static Typeface createFromAsset(android.content.res.AssetManager mgr, String path) { lab.droid.Droid.missing("custom fonts (Typeface.createFromAsset)"); return new Typeface(NORMAL, path); }
    public static Typeface createFromFile(String path) { return new Typeface(NORMAL, path); }
    public static Typeface createFromFile(java.io.File path) { return new Typeface(NORMAL, path.getPath()); }
    public String lab$family() { return mFamily; }
    public boolean equals(Object o) { return o instanceof Typeface && ((Typeface) o).mStyle == mStyle && String.valueOf(mFamily).equals(String.valueOf(((Typeface) o).mFamily)); }
    public int hashCode() { return mStyle * 31 + String.valueOf(mFamily).hashCode(); }
    public static final class Builder {
        private int mWeight = 400; private boolean mItalic; private final String mPath;
        public Builder(java.io.File f) { mPath = f.getPath(); }
        public Builder(android.content.res.AssetManager m, String p) { mPath = p; }
        public Builder setWeight(int w) { mWeight = w; return this; }
        public Builder setItalic(boolean i) { mItalic = i; return this; }
        public Builder setFallback(String f) { return this; }
        public Typeface build() { return new Typeface((mWeight >= 600 ? BOLD : 0) | (mItalic ? ITALIC : 0), mPath); }
    }
}
