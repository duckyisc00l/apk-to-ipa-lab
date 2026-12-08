package android.text;

public class SpannableString extends SpannableStringInternal implements CharSequence, GetChars, Spannable {
    public SpannableString(CharSequence source) { super(source); }
    public static SpannableString valueOf(CharSequence source) { return source instanceof SpannableString ? (SpannableString) source : new SpannableString(source); }
    @Override public final CharSequence subSequence(int s, int e) { SpannableString r = new SpannableString(mText.substring(s, e)); lab$copySpans(this, s, e, r, 0); return r; }
}
