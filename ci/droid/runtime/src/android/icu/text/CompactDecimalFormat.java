package android.icu.text;

import java.util.Locale;

/** Short numbers like "1.2K" and "3M" (or "1.2 thousand"), the way ICU writes them for English; other languages get the
 *  same shapes with their own decimal separator. */
public class CompactDecimalFormat extends DecimalFormat {
    public enum CompactStyle { SHORT, LONG }
    private final CompactStyle style; private final Locale locale;
    private CompactDecimalFormat(Locale l, CompactStyle s) { super(java.text.NumberFormat.getInstance(l)); locale = l; style = s; j.setMaximumFractionDigits(1); j.setGroupingUsed(false); }
    public static CompactDecimalFormat getInstance(Locale l, CompactStyle s) { return new CompactDecimalFormat(l == null ? Locale.getDefault() : l, s == null ? CompactStyle.SHORT : s); }
    public static CompactDecimalFormat getInstance(android.icu.util.ULocale l, CompactStyle s) { return getInstance(l == null ? null : l.toLocale(), s); }
    private static final String[] SHORT = { "", "K", "M", "B", "T" }, LONG = { "", " thousand", " million", " billion", " trillion" };
    private String compact(double v) {
        boolean neg = v < 0; double a = Math.abs(v); int k = 0;
        while (a >= 999.95 && k < 4) { a /= 1000; k++; }
        if (a >= 100 || k == 0 && a == Math.rint(a)) j.setMaximumFractionDigits(0); else j.setMaximumFractionDigits(a >= 10 ? 0 : 1);
        String n = j.format(a);
        return (neg ? "-" : "") + n + (style == CompactStyle.LONG ? LONG[k] : SHORT[k]);
    }
    @Override public StringBuffer format(Object o, StringBuffer b, java.text.FieldPosition p) {
        if (o instanceof Number) return b.append(compact(((Number) o).doubleValue()));
        return super.format(o, b, p);
    }
}
