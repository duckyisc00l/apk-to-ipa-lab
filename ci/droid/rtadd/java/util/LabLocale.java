package java.util;

/**
 * java.util.Locale's members that Android has and MobiVM's class library (Android 4.4's) lacks: ../../../RtAdd.java
 * puts them into Locale itself, so native code finds them by name too (Unity asks for toLanguageTag and getScript
 * through JNI to learn the phone's language). A method whose first parameter is a Locale becomes an instance method.
 */
public final class LabLocale {
    private LabLocale() {}
    private static final String HANT = "TW HK MO";

    /** Android names the script of the phone's own language where it matters (zh-Hans-CN, zh-Hant-TW), and none otherwise */
    public static String getScript(Locale l) {
        if (!"zh".equals(l.getLanguage())) return "";
        String v = l.getVariant();
        if (v.startsWith("#") && v.length() >= 5) return v.substring(1, 5);
        return l.equals(Locale.getDefault()) ? (!l.getCountry().isEmpty() && HANT.contains(l.getCountry()) ? "Hant" : "Hans") : "";
    }
    public static String toLanguageTag(Locale l) {
        String lang = l.getLanguage(), script = getScript(l), v = l.getVariant(); if (v.startsWith("#")) v = "";
        // the old codes Java keeps for Hebrew, Indonesian and Yiddish
        if (lang.equals("iw")) lang = "he"; else if (lang.equals("in")) lang = "id"; else if (lang.equals("ji")) lang = "yi";
        StringBuilder b = new StringBuilder(lang.isEmpty() ? "und" : lang);
        if (!script.isEmpty()) b.append('-').append(script);
        if (!l.getCountry().isEmpty()) b.append('-').append(l.getCountry());
        if (!v.isEmpty()) b.append('-').append(v.replace('_', '-'));
        return b.toString();
    }
    public static Locale forLanguageTag(String tag) {
        String[] p = tag.replace('_', '-').split("-");
        String lang = "", script = "", country = "", variant = ""; int i = 0;
        if (i < p.length && p[i].length() >= 2 && p[i].length() <= 8 && letters(p[i])) { if (!p[i].equalsIgnoreCase("und")) lang = p[i].toLowerCase(Locale.US); i++; }
        if (i < p.length && p[i].length() == 4 && letters(p[i])) { script = p[i].substring(0, 1).toUpperCase(Locale.US) + p[i].substring(1).toLowerCase(Locale.US); i++; }
        if (i < p.length && (p[i].length() == 2 && letters(p[i]) || p[i].length() == 3 && Character.isDigit(p[i].charAt(0)))) country = p[i++].toUpperCase(Locale.US);
        StringBuilder v = new StringBuilder();
        while (i < p.length && p[i].length() >= 4) { if (v.length() > 0) v.append('_'); v.append(p[i++]); }
        variant = v.toString(); if (variant.isEmpty() && lang.equals("zh") && !script.isEmpty()) variant = "#" + script;
        return new Locale(lang, country, variant);
    }
    private static boolean letters(String s) { for (int i = 0; i < s.length(); i++) { char c = s.charAt(i); if (!(c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z')) return false; } return !s.isEmpty(); }
    public static String getDisplayScript(Locale l) { String s = getScript(l); return s.equals("Hans") ? "Simplified Han" : s.equals("Hant") ? "Traditional Han" : s; }
    public static String getDisplayScript(Locale l, Locale in) { return getDisplayScript(l); }
    public static boolean hasExtensions(Locale l) { return false; }
    public static Locale stripExtensions(Locale l) { return l; }
    public static String getExtension(Locale l, char key) { return null; }
    public static Set<Character> getExtensionKeys(Locale l) { return Collections.<Character>emptySet(); }
    public static Set<String> getUnicodeLocaleAttributes(Locale l) { return Collections.<String>emptySet(); }
    public static Set<String> getUnicodeLocaleKeys(Locale l) { return Collections.<String>emptySet(); }
    public static String getUnicodeLocaleType(Locale l, String key) { if (key == null) throw new NullPointerException(); return null; }
}
