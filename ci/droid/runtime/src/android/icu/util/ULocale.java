package android.icu.util;

import java.util.Locale;

public final class ULocale implements java.io.Serializable, Comparable<ULocale> {
    public static final ULocale ROOT = new ULocale(""), ENGLISH = new ULocale("en"), US = new ULocale("en_US"), UK = new ULocale("en_GB");
    private final Locale l;
    public ULocale(String id) { l = parse(id); }
    private static Locale parse(String id) {
        String[] p = id == null ? new String[0] : id.replace('-', '_').split("_");
        String lang = p.length > 0 ? p[0] : "", c = "";
        for (int i = 1; i < p.length; i++) if (p[i].length() == 2 || p[i].length() == 3 && Character.isDigit(p[i].charAt(0))) { c = p[i]; break; }
        return new Locale(lang, c);
    }
    private ULocale(Locale l) { this.l = l; }
    public static ULocale getDefault() { return new ULocale(Locale.getDefault()); }
    public static ULocale forLocale(Locale l) { return new ULocale(l); }
    public static ULocale forLanguageTag(String t) { return new ULocale(parse(t)); }
    public Locale toLocale() { return l; }
    public static ULocale addLikelySubtags(ULocale l) { return l; }
    public static ULocale minimizeSubtags(ULocale l) { return l; }
    public ULocale setKeywordValue(String k, String v) { return this; }   // keywords (calendar=, numbers=) are not kept
    public String getKeywordValue(String k) { return null; }
    public String getLanguage() { return l.getLanguage(); }
    public String getCountry() { return l.getCountry(); }
    public String getScript() { return ""; }
    public String getVariant() { return l.getVariant(); }
    public String getName() { return l.toString(); }
    public String getBaseName() { return l.toString(); }
    public String toLanguageTag() { return l.getCountry().isEmpty() ? l.getLanguage() : l.getLanguage() + "-" + l.getCountry(); }
    public String getDisplayName() { return l.getDisplayName(); }
    public String getDisplayLanguage() { return l.getDisplayLanguage(); }
    public String getDisplayCountry() { return l.getDisplayCountry(); }
    public int compareTo(ULocale o) { return toString().compareTo(o.toString()); }
    @Override public String toString() { return l.toString(); }
    @Override public boolean equals(Object o) { return o instanceof ULocale && ((ULocale) o).l.equals(l); }
    @Override public int hashCode() { return l.hashCode(); }
}
