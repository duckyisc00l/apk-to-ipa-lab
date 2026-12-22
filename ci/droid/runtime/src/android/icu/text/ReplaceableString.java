package android.icu.text;

public class ReplaceableString implements Replaceable {
    private StringBuilder b;
    public ReplaceableString(String s) { b = new StringBuilder(s); }
    public ReplaceableString() { this(""); }
    void set(String s) { b = new StringBuilder(s); }
    public int length() { return b.length(); }
    public char charAt(int i) { return b.charAt(i); }
    @Override public String toString() { return b.toString(); }
}
