package android.text;

/**
 * Text measured ahead of time for a TextView. The iPhone lays text out when it is drawn, so here this keeps the text
 * (with its styling) and its settings; a TextView shows it as any other text.
 */
public class PrecomputedText implements Spannable {
    public static final class Params {
        final TextPaint mPaint; final TextDirectionHeuristic mDir; final int mBreak, mHyph;
        Params(TextPaint p, TextDirectionHeuristic d, int b, int h) { mPaint = p; mDir = d; mBreak = b; mHyph = h; }
        public TextPaint getTextPaint() { return mPaint; }
        public TextDirectionHeuristic getTextDirection() { return mDir; }
        public int getBreakStrategy() { return mBreak; }
        public int getHyphenationFrequency() { return mHyph; }
        public int getLineBreakConfig() { return 0; }
        @Override public boolean equals(Object o) {
            if (!(o instanceof Params)) return false;
            Params q = (Params) o;
            return mBreak == q.mBreak && mHyph == q.mHyph && mDir == q.mDir && (mPaint == q.mPaint || (mPaint != null && q.mPaint != null && mPaint.getTextSize() == q.mPaint.getTextSize() && mPaint.getTypeface() == q.mPaint.getTypeface()));
        }
        @Override public int hashCode() { return 31 * (31 * mBreak + mHyph) + (mPaint == null ? 0 : Float.floatToIntBits(mPaint.getTextSize())); }
        public static final class Builder {
            private final TextPaint mPaint; private TextDirectionHeuristic mDir = TextDirectionHeuristics.FIRSTSTRONG_LTR; private int mBreak = 1, mHyph = 0;
            public Builder(TextPaint p) { mPaint = p; }
            public Builder(Params p) { mPaint = p.mPaint; mDir = p.mDir; mBreak = p.mBreak; mHyph = p.mHyph; }
            public Builder setBreakStrategy(int s) { mBreak = s; return this; }
            public Builder setHyphenationFrequency(int f) { mHyph = f; return this; }
            public Builder setTextDirection(TextDirectionHeuristic d) { mDir = d; return this; }
            public Params build() { return new Params(mPaint, mDir, mBreak, mHyph); }
        }
    }

    private final SpannableString mText; private final Params mParams;
    private PrecomputedText(CharSequence t, Params p) { mText = new SpannableString(t == null ? "" : t); mParams = p; }
    public static PrecomputedText create(CharSequence text, Params params) { return new PrecomputedText(text, params); }
    public CharSequence getText() { return mText; }
    public Params getParams() { return mParams; }
    public int getParagraphCount() { int n = 1; for (int i = 0; i < mText.length() - 1; i++) if (mText.charAt(i) == '\n') n++; return n; }
    public int getParagraphStart(int i) { int n = 0; for (int k = 0; k < mText.length(); k++) { if (n == i) return k; if (mText.charAt(k) == '\n') n++; } return mText.length(); }
    public int getParagraphEnd(int i) { int s = getParagraphStart(i); int e = s; while (e < mText.length() && mText.charAt(e) != '\n') e++; return e < mText.length() ? e + 1 : e; }
    public float getWidth(int start, int end) { return mParams == null || mParams.mPaint == null ? 0 : mParams.mPaint.measureText(mText, start, end); }

    public void setSpan(Object what, int start, int end, int flags) { mText.setSpan(what, start, end, flags); }
    public void removeSpan(Object what) { mText.removeSpan(what); }
    public <T> T[] getSpans(int start, int end, Class<T> type) { return mText.getSpans(start, end, type); }
    public int getSpanStart(Object tag) { return mText.getSpanStart(tag); }
    public int getSpanEnd(Object tag) { return mText.getSpanEnd(tag); }
    public int getSpanFlags(Object tag) { return mText.getSpanFlags(tag); }
    public int nextSpanTransition(int start, int limit, Class type) { return mText.nextSpanTransition(start, limit, type); }
    public int length() { return mText.length(); }
    public char charAt(int i) { return mText.charAt(i); }
    public CharSequence subSequence(int s, int e) { return create(mText.subSequence(s, e), mParams).getText(); }
    @Override public String toString() { return mText.toString(); }
}
