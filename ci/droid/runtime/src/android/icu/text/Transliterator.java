package android.icu.text;

import java.text.Normalizer;
import java.util.*;

/**
 * ICU's transliterator, for the IDs apps use to fold text for search (Kvaesitso builds "Any-Latin; Latin-ASCII" from
 * the IDs this lists, Dec 22): accents removed, case changed, Unicode normal forms. Scripts are not converted from
 * one alphabet to another: such a step leaves the text as it is.
 */
public abstract class Transliterator {
    public static final int FORWARD = 0, REVERSE = 1;
    private static final List<String> IDS = Arrays.asList("Any-Latin", "Latin-ASCII", "Any-Lower", "Any-Upper", "Any-Title", "Any-NFD", "Any-NFC", "Any-NFKD", "Any-NFKC", "Any-Null");
    private final String id;
    protected Transliterator(String id, UnicodeFilter filter) { this.id = id; }

    public static Enumeration<String> getAvailableIDs() { return Collections.enumeration(IDS); }
    public static Enumeration<String> getAvailableSources() { return Collections.enumeration(Arrays.asList("Any", "Latin")); }
    public static Enumeration<String> getAvailableTargets(String source) { return Collections.enumeration(Arrays.asList("Latin", "ASCII", "Lower", "Upper")); }
    public static Transliterator getInstance(String id) { return getInstance(id, FORWARD); }
    public static Transliterator getInstance(String id, int dir) { return new Steps(id); }
    public static Transliterator createFromRules(String id, String rules, int dir) { return new Steps(id); }
    public final String getID() { return id; }
    public static String getDisplayName(String id) { return id; }
    public Transliterator getInverse() { return new Steps("Any-Null"); }
    public final String transliterate(String s) { return s == null ? null : run(s); }
    public final void transliterate(Replaceable text) {
        if (text instanceof ReplaceableString) { ReplaceableString r = (ReplaceableString) text; r.set(run(r.toString())); }
    }
    abstract String run(String s);
    /** an ID like "Any-Latin; Latin-ASCII; Lower" or "NFD; [:Nonspacing Mark:] Remove; NFC", step by step */
    static final class Steps extends Transliterator {
        private final String[] steps;
        Steps(String id) { super(id, null); steps = id == null ? new String[0] : id.split(";"); }
        String run(String s) {
            for (String raw : steps) {
                String t = raw.trim(); if (t.startsWith("::")) t = t.substring(2).trim();
                String l = t.toLowerCase(Locale.ROOT);
                if (l.isEmpty()) continue;
                if (l.endsWith("ascii") || l.contains("remove")) s = Normalizer.normalize(s, Normalizer.Form.NFD).replaceAll("\\p{Mn}+", "");
                else if (l.endsWith("lower")) s = s.toLowerCase(Locale.ROOT);
                else if (l.endsWith("upper")) s = s.toUpperCase(Locale.ROOT);
                else if (l.endsWith("nfd")) s = Normalizer.normalize(s, Normalizer.Form.NFD);
                else if (l.endsWith("nfc")) s = Normalizer.normalize(s, Normalizer.Form.NFC);
                else if (l.endsWith("nfkd")) s = Normalizer.normalize(s, Normalizer.Form.NFKD);
                else if (l.endsWith("nfkc")) s = Normalizer.normalize(s, Normalizer.Form.NFKC);
                // Any-Latin and other script changes: the text stays as it is
            }
            if (Arrays.asList(steps).toString().toLowerCase(Locale.ROOT).contains("ascii")) {
                StringBuilder b = new StringBuilder(s.length());
                for (int i = 0; i < s.length(); i++) {
                    char c = s.charAt(i);
                    switch (c) { case 'ß': b.append("ss"); break; case 'Æ': b.append("AE"); break; case 'æ': b.append("ae"); break; case 'Ø': b.append('O'); break; case 'ø': b.append('o'); break;
                        case 'Œ': b.append("OE"); break; case 'œ': b.append("oe"); break; case 'Ł': b.append('L'); break; case 'ł': b.append('l'); break; case 'Đ': b.append('D'); break; case 'đ': b.append('d'); break;
                        default: b.append(c); }
                }
                s = b.toString();
            }
            return s;
        }
    }
}
