package android.text;

/** Editable text. When it belongs to an EditText, changes made by the app show in the native field. */
public class SpannableStringBuilder extends SpannableStringInternal implements CharSequence, GetChars, Spannable, Editable, Appendable {
    public android.widget.TextView lab$owner;
    private InputFilter[] mFilters = new InputFilter[0];
    private static final int MARK = 1;
    public SpannableStringBuilder() { super(""); }
    public SpannableStringBuilder(CharSequence text) { super(text); }
    public SpannableStringBuilder(CharSequence text, int start, int end) { super(text.subSequence(start, end)); }
    public static SpannableStringBuilder valueOf(CharSequence s) { return s instanceof SpannableStringBuilder ? (SpannableStringBuilder) s : new SpannableStringBuilder(s); }
    /** the native field changed: take its text without echoing back */
    public void lab$setSilently(String s) { mText.setLength(0); mText.append(s); mSpans.clear(); }
    private void changed(CharSequence before) {
        if (lab$owner == null) return;
        android.widget.TextView o = lab$owner;
        lab$owner = null;
        try { o.setText(this); } finally { lab$owner = o; }
    }
    public SpannableStringBuilder replace(int st, int en, CharSequence source, int start, int end) {
        CharSequence src = source.subSequence(start, end);
        for (InputFilter f : mFilters) { CharSequence r = f.filter(src, 0, src.length(), this, st, en); if (r != null) src = r; }
        String before = mText.toString();
        mText.replace(st, en, src.toString());
        int delta = src.length() - (en - st);
        for (Object[] s : mSpans) {
            int a = (Integer) s[1], b = (Integer) s[2], f = (Integer) s[3];
            // a pure insertion at a span's edge: a MARK edge stays put, a POINT edge moves past the new text (Spanned.SPAN_* flags)
            if (st == en && a == st) { if (((f >> 4) & 3) != MARK) s[1] = a + delta; }
            else if (a >= en) s[1] = a + delta; else if (a > st) s[1] = st;
            if (st == en && b == st) { if ((f & 3) != MARK) s[2] = b + delta; }
            else if (b >= en) s[2] = b + delta; else if (b > st) s[2] = st + src.length();
            if ((Integer) s[1] > (Integer) s[2]) s[1] = s[2];
        }
        if (src instanceof Spanned) lab$copySpans((Spanned) src, 0, src.length(), this, st, true);
        changed(before);
        return this;
    }
    public SpannableStringBuilder replace(int st, int en, CharSequence text) { return replace(st, en, text, 0, text.length()); }
    public SpannableStringBuilder insert(int where, CharSequence text, int start, int end) { return replace(where, where, text, start, end); }
    public SpannableStringBuilder insert(int where, CharSequence text) { return replace(where, where, text, 0, text.length()); }
    public SpannableStringBuilder delete(int st, int en) { return replace(st, en, "", 0, 0); }
    public SpannableStringBuilder append(CharSequence text) { int l = length(); return replace(l, l, text, 0, text.length()); }
    public SpannableStringBuilder append(CharSequence text, Object what, int flags) { int s = length(); append(text); setSpan(what, s, length(), flags); return this; }
    public SpannableStringBuilder append(CharSequence text, int start, int end) { int l = length(); return replace(l, l, text, start, end); }
    public SpannableStringBuilder append(char text) { return append(String.valueOf(text)); }
    public void clear() { replace(0, length(), "", 0, 0); }
    public void clearSpans() { mSpans.clear(); }
    public void setFilters(InputFilter[] filters) { mFilters = filters == null ? new InputFilter[0] : filters; }
    public InputFilter[] getFilters() { return mFilters; }
    @Override public CharSequence subSequence(int s, int e) { SpannableStringBuilder r = new SpannableStringBuilder(mText.substring(s, e)); lab$copySpans(this, s, e, r, 0); return r; }
    public int getTextWatcherDepth() { return 0; }
}
