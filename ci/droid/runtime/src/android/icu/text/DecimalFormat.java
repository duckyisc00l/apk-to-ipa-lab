package android.icu.text;

public class DecimalFormat extends NumberFormat {
    public DecimalFormat() { super(new java.text.DecimalFormat()); }
    public DecimalFormat(String pattern) { super(new java.text.DecimalFormat(pattern)); }
    public DecimalFormat(String pattern, DecimalFormatSymbols s) { super(new java.text.DecimalFormat(pattern, s.j)); }
    DecimalFormat(java.text.NumberFormat j) { super(j); }
    private java.text.DecimalFormat d() { return j instanceof java.text.DecimalFormat ? (java.text.DecimalFormat) j : new java.text.DecimalFormat(); }
    public void applyPattern(String p) { d().applyPattern(p); }
    public String toPattern() { return d().toPattern(); }
    public void setPositivePrefix(String s) { d().setPositivePrefix(s); } public String getPositivePrefix() { return d().getPositivePrefix(); }
    public void setNegativePrefix(String s) { d().setNegativePrefix(s); } public String getNegativePrefix() { return d().getNegativePrefix(); }
    public void setPositiveSuffix(String s) { d().setPositiveSuffix(s); } public String getPositiveSuffix() { return d().getPositiveSuffix(); }
    public void setNegativeSuffix(String s) { d().setNegativeSuffix(s); } public String getNegativeSuffix() { return d().getNegativeSuffix(); }
    public void setDecimalSeparatorAlwaysShown(boolean b) { d().setDecimalSeparatorAlwaysShown(b); }
    public void setMultiplier(int m) { d().setMultiplier(m); }
    public void setGroupingSize(int n) { d().setGroupingSize(n); } public int getGroupingSize() { return d().getGroupingSize(); }
    public DecimalFormatSymbols getDecimalFormatSymbols() { return new DecimalFormatSymbols(); }
    public void setDecimalFormatSymbols(DecimalFormatSymbols s) { d().setDecimalFormatSymbols(s.j); }
    public void setParseBigDecimal(boolean b) { d().setParseBigDecimal(b); }
}
