package lab.droid;

/** A font as one int, so text calls stay allocation-free: the low two bits are a style still to apply on top of the face
 *  (1 bold, 2 italic), the rest picks the face: a generic family (sans-serif, serif, monospace) or an app font file. */
public final class Fonts {
    public static final int BOLD = 1, ITALIC = 2;
    public static final int SANS = 0, SERIF = 1 << 2, MONO = 2 << 2, MEDIUM = 3 << 2;
    private static final int GENERIC = 4;
    private static volatile String[] sFaces = { "sans-serif", "serif", "monospace", "sans-serif-medium" };

    /** the face number for a family name or an absolute font file path, shifted into place */
    public static int face(String family) {
        if (family == null) return SANS;
        String f = family.trim();
        if (!f.startsWith("/")) {
            String l = f.toLowerCase();
            if (l.contains("mono") || l.equals("courier")) return MONO;
            if (l.startsWith("serif") || l.equals("times") || l.equals("georgia") || l.contains("serif") && !l.contains("sans")) return SERIF;
            if (l.endsWith("-medium")) return MEDIUM;
            return SANS;
        }
        String[] a = sFaces;
        for (int i = GENERIC; i < a.length; i++) if (a[i].equals(f)) return i << 2;
        synchronized (Fonts.class) {
            a = sFaces;
            for (int i = GENERIC; i < a.length; i++) if (a[i].equals(f)) return i << 2;
            String[] b = java.util.Arrays.copyOf(a, a.length + 1); b[a.length] = f; sFaces = b;
            return a.length << 2;
        }
    }
    public static boolean bold(int font) { return (font & BOLD) != 0; }
    public static boolean italic(int font) { return (font & ITALIC) != 0; }
    /** the app font file behind this font, or null for a generic family */
    public static String file(int font) { int i = font >>> 2; String[] a = sFaces; return i >= GENERIC && i < a.length ? a[i] : null; }
    /** 0 sans-serif, 1 serif, 2 monospace, 3 sans-serif medium (Roboto Medium); 0 for an app font, as its fallback */
    public static int generic(int font) { int i = font >>> 2; return i < GENERIC ? i : 0; }
    /** a family name's weight words, as Android's sans-serif-medium and friends mean them */
    public static boolean boldName(String family) {
        if (family == null) return false; String l = family.toLowerCase();
        return l.endsWith("-bold") || l.endsWith("-black") || l.contains("semibold");
    }
    /** a fontFamily attribute value: @font/name, ?attr/..., or a family name like sans-serif-medium */
    public static android.graphics.Typeface typeface(String v) {
        if (v == null) return null;
        for (int i = 0; i < 4 && v.startsWith("?"); i++) { Object r = Droid.res.themeAttr(v.substring(v.indexOf('/') + 1).replace("?", "")); if (r == null) return null; v = r.toString(); }
        if (v.startsWith("@") && v.contains("font/")) return android.graphics.Typeface.lab$fromRes(v.substring(v.lastIndexOf('/') + 1));
        if (v.startsWith("@")) { Object r = Droid.res.resolve(v); if (r == null || r.toString().equals(v)) return null; return typeface(r.toString()); }
        return android.graphics.Typeface.create(v, android.graphics.Typeface.NORMAL);
    }
}
