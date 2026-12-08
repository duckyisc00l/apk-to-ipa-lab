package android.graphics;

import java.io.File;
import lab.droid.Droid;
import lab.droid.Fonts;
import lab.droid.Res;

/** Fonts: Roboto for the generic families, and the app's own font files (assets, res/font, font-family XML, files)
 *  drawn with their real faces. A face the family lacks (bold of a regular-only font) is made by the platform. */
public class Typeface {
    public static final int NORMAL = 0, BOLD = 1, ITALIC = 2, BOLD_ITALIC = 3;
    public static final Typeface DEFAULT = new Typeface(NORMAL, "sans-serif"), DEFAULT_BOLD = new Typeface(BOLD, "sans-serif"),
            SANS_SERIF = new Typeface(NORMAL, "sans-serif"), SERIF = new Typeface(NORMAL, "serif"), MONOSPACE = new Typeface(NORMAL, "monospace");
    private final int mStyle, mWeight; private final String mFamily;
    /** the family's own files by style (normal, bold, italic, bold italic), or null for a generic family */
    private final String[] mFaces;
    private final int mFont;
    private Typeface(int style, String family) { this(style, (style & BOLD) != 0 ? 700 : family != null && family.toLowerCase().endsWith("-medium") ? 500 : 400, family, null); }
    private Typeface(int style, int weight, String family, String[] faces) {
        mStyle = style & 3; mWeight = weight; mFamily = family == null ? "sans-serif" : family; mFaces = faces;
        mFont = pick();
    }
    private int pick() {
        int s = mStyle | (mWeight >= 600 ? BOLD : 0);
        if (mFaces == null) {
            int face = Fonts.face(mFamily);
            // weight 500 (Material's labels and titles) is Roboto Medium on Android, not regular and not bold
            if (face == Fonts.SANS && (s & BOLD) == 0 && mWeight >= 500 && mWeight < 600) face = Fonts.MEDIUM;
            if (face == Fonts.MEDIUM && (s & BOLD) != 0) face = Fonts.SANS;
            return face | s | (Fonts.boldName(mFamily) ? BOLD : 0);
        }
        int[] order = { s, s & ITALIC, s & BOLD, 0, 1, 2, 3 };
        for (int k : order) if (mFaces[k] != null) return Fonts.face(mFaces[k]) | (s & ~k);
        return Fonts.SANS | s;
    }
    public int getStyle() { return mStyle; }
    public final boolean isBold() { return (mStyle & BOLD) != 0; }
    public final boolean isItalic() { return (mStyle & ITALIC) != 0; }
    public int getWeight() { return mWeight; }
    public String getSystemFontFamilyName() { return mFaces == null ? mFamily : null; }

    public static Typeface create(String family, int style) { return new Typeface(style, family); }
    public static Typeface create(Typeface family, int style) {
        if (family == null) return defaultFromStyle(style);
        return new Typeface(style, (style & BOLD) != 0 ? Math.max(700, family.mWeight) : family.mWeight >= 600 ? 400 : family.mWeight, family.mFamily, family.mFaces);
    }
    public static Typeface create(Typeface family, int weight, boolean italic) {
        Typeface f = family == null ? DEFAULT : family;
        return new Typeface((weight >= 600 ? BOLD : 0) | (italic ? ITALIC : 0), weight, f.mFamily, f.mFaces);
    }
    public static Typeface defaultFromStyle(int style) { return new Typeface(style, "sans-serif"); }
    public static Typeface createFromAsset(android.content.res.AssetManager mgr, String path) {
        File f = (mgr != null ? mgr : new android.content.res.AssetManager()).lab$file(path);
        if (!f.isFile()) throw new RuntimeException("Font asset not found " + path);
        return lab$file(f, 400, false);
    }
    public static Typeface createFromFile(String path) { return createFromFile(new File(path)); }
    public static Typeface createFromFile(File path) {
        if (path == null || !path.isFile()) throw new RuntimeException("Font not found " + path);
        return lab$file(path, 400, false);
    }
    /** one font file as a family of one face */
    public static Typeface lab$file(File f, int weight, boolean italic) {
        String[] faces = new String[4]; faces[(weight >= 600 ? BOLD : 0) | (italic ? ITALIC : 0)] = f.getAbsolutePath();
        return new Typeface(italic ? ITALIC : NORMAL, weight, f.getName(), faces);
    }
    /** a family from faces gathered elsewhere (fonts.FontFamily, font-family XML) */
    static Typeface lab$faces(String name, String[] faces, int weight, boolean italic) {
        boolean any = false; for (String s : faces) any |= s != null;
        return any ? new Typeface((weight >= 600 ? BOLD : 0) | (italic ? ITALIC : 0), weight, name, faces) : create(DEFAULT, weight, italic);
    }

    private static final java.util.Map<String, Typeface> sRes = new java.util.HashMap<String, Typeface>();
    /** res/font/<name>: a font file, or a font-family XML of faces; a downloadable family (no files) is Roboto at its weight */
    public static Typeface lab$fromRes(String name) {
        synchronized (sRes) { Typeface t = sRes.get(name); if (t != null) return t; }
        Typeface t = lab$loadRes(name);
        synchronized (sRes) { sRes.put(name, t); }
        return t;
    }
    private static Typeface lab$loadRes(String name) {
        java.util.Map<String, Object> files = Res.map(Droid.res.xml.get("files"));
        String file = Res.str(files.get("font/" + name));
        if (file != null && !file.endsWith(".xml")) { File f = new File(Droid.be.bundleDir(), file); if (f.isFile()) return lab$file(f, 400, false); }
        Object x = Droid.res.xml.get("font/" + name);
        if (!(x instanceof java.util.Map)) return DEFAULT;
        String[] faces = new String[4]; int[] dist = { Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE };
        Object kids = ((java.util.Map<?, ?>) x).get("children");
        if (kids instanceof java.util.List) for (Object k : (java.util.List<?>) kids) {
            if (!(k instanceof java.util.Map)) continue;
            java.util.Map<String, Object> a = Res.map(((java.util.Map<?, ?>) k).get("attrs"));
            String ref = attr(a, "font"); if (ref == null || !ref.startsWith("@")) continue;
            String w = attr(a, "fontWeight"), st = attr(a, "fontStyle");
            int weight = 400; try { if (w != null) weight = Integer.parseInt(w.trim()); } catch (NumberFormatException e) {}
            int slot = (weight >= 600 ? BOLD : 0) | ("italic".equals(st) || "1".equals(st) ? ITALIC : 0);
            String f = Res.str(files.get("font/" + ref.substring(ref.indexOf('/') + 1)));
            if (f == null || f.endsWith(".xml")) continue;
            File ff = new File(Droid.be.bundleDir(), f); if (!ff.isFile()) continue;
            int d = Math.abs(weight - ((slot & BOLD) != 0 ? 700 : 400));   // nearest to 400 for the plain face, to 700 for bold
            if (d < dist[slot]) { dist[slot] = d; faces[slot] = ff.getAbsolutePath(); }
        }
        if (faces[0] == null && faces[1] == null && faces[2] == null && faces[3] == null) {
            // a downloadable family: its query may name a weight ("name=Inter&weight=500")
            String q = attr(Res.map(((java.util.Map<?, ?>) x).get("attrs")), "fontProviderQuery");
            int weight = 400;
            if (q != null) { java.util.regex.Matcher m = java.util.regex.Pattern.compile("weight=(\\d+)").matcher(q); if (m.find()) weight = Integer.parseInt(m.group(1)); }
            return create(DEFAULT, weight, false);
        }
        return lab$faces(name, faces, 400, false);
    }
    private static String attr(java.util.Map<String, Object> a, String k) {
        Object v = a.get("android:" + k); if (v == null) v = a.get("app:" + k); if (v == null) v = a.get(k);
        return v == null ? null : v.toString();
    }

    /** for the runtime: this typeface as the int every text call carries (face and the style still to apply) */
    public int lab$font() { return mFont; }
    public String lab$family() { return mFamily; }
    public boolean equals(Object o) {
        if (!(o instanceof Typeface)) return false; Typeface t = (Typeface) o;
        return t.mStyle == mStyle && t.mWeight == mWeight && t.mFont == mFont && t.mFamily.equals(mFamily);
    }
    public int hashCode() { return (mStyle * 31 + mWeight) * 31 + mFont; }

    public static final class Builder {
        public static final int NORMAL_WEIGHT = 400, BOLD_WEIGHT = 700;
        private int mWeight = -1; private int mItalic = -1; private final File mFile; private String mFallback;
        public Builder(File f) { mFile = f; }
        public Builder(java.io.FileDescriptor fd) { mFile = lab.droid.FdFiles.of(fd); }
        public Builder(String path) { mFile = new File(path); }
        public Builder(android.content.res.AssetManager m, String p) { mFile = (m != null ? m : new android.content.res.AssetManager()).lab$file(p); }
        public Builder(android.content.res.AssetManager m, String p, boolean isAsset, int cookie) { this(m, p); }
        public Builder setWeight(int w) { mWeight = w; return this; }
        public Builder setItalic(boolean i) { mItalic = i ? 1 : 0; return this; }
        public Builder setTtcIndex(int i) { return this; }
        public Builder setFontVariationSettings(String s) { return this; }
        public Builder setFontVariationSettings(android.graphics.fonts.FontVariationAxis[] a) { return this; }
        public Builder setFallback(String f) { mFallback = f; return this; }
        public Typeface build() {
            int w = mWeight < 0 ? 400 : mWeight; boolean it = mItalic == 1;
            if (mFile == null || !mFile.isFile()) return mFallback != null ? create(create(mFallback, NORMAL), w, it) : null;
            return lab$file(mFile, w, it);
        }
    }

    /** Typeface from font families (API 29), as androidx's TypefaceCompat builds app fonts */
    public static final class CustomFallbackBuilder {
        private final java.util.List<android.graphics.fonts.FontFamily> mFamilies = new java.util.ArrayList<android.graphics.fonts.FontFamily>();
        private android.graphics.fonts.FontStyle mStyle = new android.graphics.fonts.FontStyle(); private String mSystem;
        public static int getMaxCustomFallbackCount() { return 64; }
        public CustomFallbackBuilder(android.graphics.fonts.FontFamily family) { mFamilies.add(family); }
        public CustomFallbackBuilder setSystemFallback(String name) { mSystem = name; return this; }
        public CustomFallbackBuilder setStyle(android.graphics.fonts.FontStyle s) { mStyle = s; return this; }
        public CustomFallbackBuilder addCustomFallback(android.graphics.fonts.FontFamily f) { mFamilies.add(f); return this; }
        public Typeface build() {
            boolean italic = mStyle.getSlant() == android.graphics.fonts.FontStyle.FONT_SLANT_ITALIC;
            String[] faces = new String[4]; int[] dist = { Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE };
            for (android.graphics.fonts.FontFamily fam : mFamilies) for (int i = 0; i < fam.getSize(); i++) {
                android.graphics.fonts.Font f = fam.getFont(i); if (f.getFile() == null) continue;
                int w = f.getStyle().getWeight(); boolean it = f.getStyle().getSlant() == android.graphics.fonts.FontStyle.FONT_SLANT_ITALIC;
                int slot = (w >= 600 ? BOLD : 0) | (it ? ITALIC : 0);
                // the plain face nearest the asked weight (a 500 family stays 500), bold nearest 700
                int want = (slot & BOLD) != 0 ? Math.max(700, mStyle.getWeight()) : mStyle.getWeight() >= 600 ? 400 : mStyle.getWeight();
                int d = Math.abs(w - want);
                if (d < dist[slot]) { dist[slot] = d; faces[slot] = f.getFile().getAbsolutePath(); }
            }
            boolean any = false; for (String s : faces) any |= s != null;
            if (!any) return create(create(mSystem, NORMAL), mStyle.getWeight(), italic);
            return lab$faces(faces[0] != null ? new File(faces[0]).getName() : "custom", faces, mStyle.getWeight(), italic);
        }
    }
}
