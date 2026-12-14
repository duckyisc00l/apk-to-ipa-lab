package lab.j8;

import java.util.Locale;

/** java.util.Locale.Builder, which MobiVM's runtime lacks (Rewrite points apps here). Language, region and variant are
 *  kept; a script or extension has no place in MobiVM's Locale and is accepted and dropped. */
public final class LocaleBuilder {
    private String language = "", region = "", variant = "";
    public LocaleBuilder() {}
    static boolean alpha(String s, int min, int max) {
        if (s.length() < min || s.length() > max) return false;
        for (int i = 0; i < s.length(); i++) { char c = s.charAt(i); if (!(c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z')) return false; }
        return true;
    }
    static boolean digits(String s, int n) {
        if (s.length() != n) return false;
        for (int i = 0; i < s.length(); i++) if (!Character.isDigit(s.charAt(i))) return false;
        return true;
    }
    static RuntimeException bad(String what, String v) { return new IllegalArgumentException("Ill-formed " + what + ": " + v); }   // IllformedLocaleException extends RuntimeException
    public LocaleBuilder setLocale(Locale l) { if (l == null) throw new NullPointerException(); language = l.getLanguage(); region = l.getCountry(); variant = l.getVariant(); return this; }
    public LocaleBuilder setLanguageTag(String tag) { Locale l = lab.Compat.java_util_Locale__forLanguageTag(tag == null ? "" : tag); return setLocale(l); }
    public LocaleBuilder setLanguage(String s) {
        if (s == null || s.isEmpty()) { language = ""; return this; }
        if (!alpha(s, 2, 8)) throw bad("language", s);
        language = s.toLowerCase(Locale.ROOT); return this;
    }
    public LocaleBuilder setScript(String s) { if (s != null && !s.isEmpty() && !alpha(s, 4, 4)) throw bad("script", s); return this; }
    public LocaleBuilder setRegion(String s) {
        if (s == null || s.isEmpty()) { region = ""; return this; }
        if (!alpha(s, 2, 2) && !digits(s, 3)) throw bad("region", s);
        region = s.toUpperCase(Locale.ROOT); return this;
    }
    public LocaleBuilder setVariant(String s) { variant = s == null ? "" : s.replace('-', '_'); return this; }
    public LocaleBuilder setExtension(char key, String value) { return this; }
    public LocaleBuilder setUnicodeLocaleKeyword(String key, String type) { if (key == null) throw new NullPointerException(); return this; }
    public LocaleBuilder addUnicodeLocaleAttribute(String a) { if (a == null) throw new NullPointerException(); return this; }
    public LocaleBuilder removeUnicodeLocaleAttribute(String a) { if (a == null) throw new NullPointerException(); return this; }
    public LocaleBuilder clear() { language = region = variant = ""; return this; }
    public LocaleBuilder clearExtensions() { return this; }
    public Locale build() { return new Locale(language, region, variant); }
}
