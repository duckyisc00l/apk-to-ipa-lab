package android.icu.util;

public class Currency implements java.io.Serializable {
    private final java.util.Currency c;
    Currency(java.util.Currency c) { this.c = c; }
    public static Currency getInstance(String code) { return new Currency(java.util.Currency.getInstance(code)); }
    public static Currency getInstance(java.util.Locale l) { return new Currency(java.util.Currency.getInstance(l)); }
    public String getCurrencyCode() { return c.getCurrencyCode(); }
    public String getSymbol() { return c.getSymbol(); }
    public String getSymbol(java.util.Locale l) { return c.getSymbol(l); }
    public String getDisplayName() { return c.getDisplayName(); }
    public String getDisplayName(java.util.Locale l) { return c.getDisplayName(l); }
    public int getDefaultFractionDigits() { return c.getDefaultFractionDigits(); }
    @Override public String toString() { return c.getCurrencyCode(); }
}
