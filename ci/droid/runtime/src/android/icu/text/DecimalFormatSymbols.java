package android.icu.text;

import java.util.Locale;

/** ICU's number symbols, read from the JDK's for the locale. */
public class DecimalFormatSymbols implements Cloneable, java.io.Serializable {
    final java.text.DecimalFormatSymbols j;
    public DecimalFormatSymbols() { this(Locale.getDefault()); }
    public DecimalFormatSymbols(Locale l) { j = java.text.DecimalFormatSymbols.getInstance(l); }
    public static DecimalFormatSymbols getInstance() { return new DecimalFormatSymbols(); }
    public static DecimalFormatSymbols getInstance(Locale l) { return new DecimalFormatSymbols(l); }
    public static Locale[] getAvailableLocales() { return Locale.getAvailableLocales(); }
    public char getZeroDigit() { return j.getZeroDigit(); }
    public String[] getDigitStrings() { String[] d = new String[10]; for (int i = 0; i < 10; i++) d[i] = String.valueOf((char) (j.getZeroDigit() + i)); return d; }
    public char getDecimalSeparator() { return j.getDecimalSeparator(); }
    public String getDecimalSeparatorString() { return String.valueOf(j.getDecimalSeparator()); }
    public char getGroupingSeparator() { return j.getGroupingSeparator(); }
    public String getGroupingSeparatorString() { return String.valueOf(j.getGroupingSeparator()); }
    public char getMonetaryDecimalSeparator() { return j.getMonetaryDecimalSeparator(); }
    public char getMinusSign() { return j.getMinusSign(); }
    public String getMinusSignString() { return String.valueOf(j.getMinusSign()); }
    public char getPlusSign() { return '+'; }
    public String getPlusSignString() { return "+"; }
    public char getPercent() { return j.getPercent(); }
    public char getPerMill() { return j.getPerMill(); }
    public String getInfinity() { return j.getInfinity(); }
    public String getNaN() { return j.getNaN(); }
    public String getExponentSeparator() { return j.getExponentSeparator(); }
    public String getCurrencySymbol() { return j.getCurrencySymbol(); }
    public String getInternationalCurrencySymbol() { return j.getInternationalCurrencySymbol(); }
    public void setDecimalSeparator(char c) { j.setDecimalSeparator(c); }
    public void setGroupingSeparator(char c) { j.setGroupingSeparator(c); }
    public void setMinusSign(char c) { j.setMinusSign(c); }
    public void setZeroDigit(char c) { j.setZeroDigit(c); }
    public Locale getLocale() { return Locale.getDefault(); }
    @Override public Object clone() { DecimalFormatSymbols d = new DecimalFormatSymbols(); d.j.setDecimalSeparator(j.getDecimalSeparator()); d.j.setGroupingSeparator(j.getGroupingSeparator()); d.j.setMinusSign(j.getMinusSign()); d.j.setZeroDigit(j.getZeroDigit()); return d; }
}
