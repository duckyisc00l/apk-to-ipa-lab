package android.text;

public final class SpannedString extends SpannableStringInternal implements CharSequence, GetChars, Spanned {
    public SpannedString(CharSequence source) { super(source); }
    public static SpannedString valueOf(CharSequence source) { return source instanceof SpannedString ? (SpannedString) source : new SpannedString(source); }
    @Override public CharSequence subSequence(int s, int e) { SpannedString r = new SpannedString(mText.substring(s, e)); lab$copySpans(this, s, e, r, 0); return r; }
}
