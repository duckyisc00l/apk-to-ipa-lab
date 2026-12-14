package lab.j8;

/** java.util.StringJoiner, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public final class StringJoiner {
    private final String prefix, delimiter, suffix;
    private StringBuilder value;
    private String emptyValue;
    public StringJoiner(CharSequence delimiter) { this(delimiter, "", ""); }
    public StringJoiner(CharSequence delimiter, CharSequence prefix, CharSequence suffix) {
        if (delimiter == null || prefix == null || suffix == null) throw new NullPointerException();
        this.prefix = prefix.toString(); this.delimiter = delimiter.toString(); this.suffix = suffix.toString();
        emptyValue = this.prefix + this.suffix;
    }
    public StringJoiner setEmptyValue(CharSequence e) { if (e == null) throw new NullPointerException(); emptyValue = e.toString(); return this; }
    public StringJoiner add(CharSequence s) { builder().append(s); return this; }
    public StringJoiner merge(StringJoiner o) { if (o.value != null) builder().append(o.value, o.prefix.length(), o.value.length()); return this; }
    private StringBuilder builder() { if (value != null) value.append(delimiter); else value = new StringBuilder().append(prefix); return value; }
    public int length() { return value != null ? value.length() + suffix.length() : emptyValue.length(); }
    @Override public String toString() { return value == null ? emptyValue : suffix.isEmpty() ? value.toString() : value.toString() + suffix; }
}
