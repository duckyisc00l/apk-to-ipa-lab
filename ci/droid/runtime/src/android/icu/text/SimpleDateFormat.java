package android.icu.text;

import java.util.Locale;

public class SimpleDateFormat extends DateFormat {
    public SimpleDateFormat() { super(new java.text.SimpleDateFormat()); }
    public SimpleDateFormat(String pattern) { super(new java.text.SimpleDateFormat(pattern)); }
    public SimpleDateFormat(String pattern, Locale l) { super(new java.text.SimpleDateFormat(pattern, l)); }
    public SimpleDateFormat(String pattern, android.icu.util.ULocale l) { this(pattern, l.toLocale()); }
    public String toPattern() { return ((java.text.SimpleDateFormat) j).toPattern(); }
    public String toLocalizedPattern() { return ((java.text.SimpleDateFormat) j).toLocalizedPattern(); }
    public void applyPattern(String p) { ((java.text.SimpleDateFormat) j).applyPattern(p); }
}
