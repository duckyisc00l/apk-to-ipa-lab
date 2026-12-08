package android.icu.text;

import java.util.Locale;

/** ICU's number formatting, backed by java.text. */
public class NumberFormat extends java.text.Format {
    public static final int NUMBERSTYLE = 0, CURRENCYSTYLE = 1, PERCENTSTYLE = 2, SCIENTIFICSTYLE = 3, INTEGERSTYLE = 4, ISOCURRENCYSTYLE = 5, PLURALCURRENCYSTYLE = 6,
        ACCOUNTINGCURRENCYSTYLE = 7, CASHCURRENCYSTYLE = 8, STANDARDCURRENCYSTYLE = 9, INTEGER_FIELD = 0, FRACTION_FIELD = 1;
    protected java.text.NumberFormat j;
    protected NumberFormat() { this(java.text.NumberFormat.getInstance()); }
    NumberFormat(java.text.NumberFormat j) { this.j = j; }
    public static NumberFormat getInstance() { return getInstance(Locale.getDefault()); }
    public static NumberFormat getInstance(Locale l) { return new DecimalFormat(java.text.NumberFormat.getInstance(l)); }
    public static NumberFormat getInstance(Locale l, int style) {
        switch (style) {
            case CURRENCYSTYLE: case ISOCURRENCYSTYLE: case ACCOUNTINGCURRENCYSTYLE: case CASHCURRENCYSTYLE: case STANDARDCURRENCYSTYLE: case PLURALCURRENCYSTYLE: return getCurrencyInstance(l);
            case PERCENTSTYLE: return getPercentInstance(l);
            case INTEGERSTYLE: return getIntegerInstance(l);
            default: return getInstance(l);
        }
    }
    public static NumberFormat getNumberInstance() { return getInstance(); }
    public static NumberFormat getNumberInstance(Locale l) { return getInstance(l); }
    public static NumberFormat getIntegerInstance() { return getIntegerInstance(Locale.getDefault()); }
    public static NumberFormat getIntegerInstance(Locale l) { return new DecimalFormat(java.text.NumberFormat.getIntegerInstance(l)); }
    public static NumberFormat getCurrencyInstance() { return getCurrencyInstance(Locale.getDefault()); }
    public static NumberFormat getCurrencyInstance(Locale l) { return new DecimalFormat(java.text.NumberFormat.getCurrencyInstance(l)); }
    public static NumberFormat getPercentInstance() { return getPercentInstance(Locale.getDefault()); }
    public static NumberFormat getPercentInstance(Locale l) { return new DecimalFormat(java.text.NumberFormat.getPercentInstance(l)); }
    public final String format(long n) { return format((Object) Long.valueOf(n), new StringBuffer(), new java.text.FieldPosition(0)).toString(); }
    public final String format(double n) { return format((Object) Double.valueOf(n), new StringBuffer(), new java.text.FieldPosition(0)).toString(); }
    public final String format(java.math.BigDecimal n) { return format((Object) n, new StringBuffer(), new java.text.FieldPosition(0)).toString(); }
    public final String format(java.math.BigInteger n) { return format((Object) n, new StringBuffer(), new java.text.FieldPosition(0)).toString(); }
    @Override public StringBuffer format(Object o, StringBuffer b, java.text.FieldPosition p) { return j.format(o, b, p); }
    public Number parse(String s) throws java.text.ParseException { return j.parse(s); }
    @Override public Object parseObject(String s, java.text.ParsePosition p) { return j.parseObject(s, p); }
    public void setMaximumFractionDigits(int n) { j.setMaximumFractionDigits(n); } public int getMaximumFractionDigits() { return j.getMaximumFractionDigits(); }
    public void setMinimumFractionDigits(int n) { j.setMinimumFractionDigits(n); } public int getMinimumFractionDigits() { return j.getMinimumFractionDigits(); }
    public void setMaximumIntegerDigits(int n) { j.setMaximumIntegerDigits(n); } public int getMaximumIntegerDigits() { return j.getMaximumIntegerDigits(); }
    public void setMinimumIntegerDigits(int n) { j.setMinimumIntegerDigits(n); } public int getMinimumIntegerDigits() { return j.getMinimumIntegerDigits(); }
    public void setGroupingUsed(boolean b) { j.setGroupingUsed(b); } public boolean isGroupingUsed() { return j.isGroupingUsed(); }
    public void setParseIntegerOnly(boolean b) { j.setParseIntegerOnly(b); } public boolean isParseIntegerOnly() { return j.isParseIntegerOnly(); }
    public void setRoundingMode(int m) { j.setRoundingMode(java.math.RoundingMode.valueOf(m)); }
    public void setCurrency(android.icu.util.Currency c) { if (c != null) j.setCurrency(java.util.Currency.getInstance(c.getCurrencyCode())); }
    public void setContext(DisplayContext c) {}
}
