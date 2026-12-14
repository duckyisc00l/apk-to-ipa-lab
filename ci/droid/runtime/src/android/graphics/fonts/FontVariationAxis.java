package android.graphics.fonts;

public final class FontVariationAxis {
    private final String mTag; private final float mValue;
    public FontVariationAxis(String tag, float value) { if (tag == null || tag.length() != 4) throw new IllegalArgumentException("Illegal tag pattern: " + tag); mTag = tag; mValue = value; }
    public String getOpenTypeTagValue() { return mTag; }
    public float getStyleValue() { return mValue; }
    public String toString() { return "'" + mTag + "' " + mValue; }
    public static FontVariationAxis[] fromFontVariationSettings(String s) {
        if (s == null || s.trim().isEmpty()) return null;
        java.util.List<FontVariationAxis> r = new java.util.ArrayList<FontVariationAxis>();
        for (String part : s.split(",")) {
            String p = part.trim(); if (p.length() < 6) throw new IllegalArgumentException("Illegal font variation settings: " + s);
            String tag = p.substring(1, 5); r.add(new FontVariationAxis(tag, Float.parseFloat(p.substring(6).trim())));
        }
        return r.toArray(new FontVariationAxis[0]);
    }
    public static String toFontVariationSettings(FontVariationAxis[] a) {
        if (a == null) return ""; StringBuilder b = new StringBuilder();
        for (FontVariationAxis x : a) { if (b.length() > 0) b.append(','); b.append(x); }
        return b.toString();
    }
}
