package android.text;

import android.graphics.Canvas;
import java.util.ArrayList;
import java.util.List;

/**
 * A paragraph broken into lines for a width: greedy word wrap measured with the paint, honouring newlines,
 * max lines and end ellipsis. Apps use it to measure and draw text in custom views.
 */
public class StaticLayout extends Layout {
    private final CharSequence mText; private final TextPaint mPaint; private final int mWidth, mStart, mEnd;
    private final Alignment mAlign; private final float mMult, mAdd; private final boolean mPad;
    private final int[] mStarts; private final float[] mWidths; private int mLineH, mAscent, mDescent, mEllipsisLine = -1, mEllipsisStart, mEllipsisCount;

    public static final class Builder {
        CharSequence text; int start, end, width, maxLines = Integer.MAX_VALUE, ellipsizedWidth; TextPaint paint; Alignment align = Alignment.ALIGN_NORMAL;
        float mult = 1f, add = 0f; boolean pad = true; TextUtils.TruncateAt ellipsize;
        Builder() {}
        public static Builder obtain(CharSequence source, int start, int end, TextPaint paint, int width) {
            Builder b = new Builder(); b.text = source; b.start = start; b.end = end; b.paint = paint; b.width = width; b.ellipsizedWidth = width; return b;
        }
        public Builder setText(CharSequence s) { return setText(s, 0, s.length()); }
        public Builder setText(CharSequence s, int start, int end) { text = s; this.start = start; this.end = end; return this; }
        public Builder setPaint(TextPaint p) { paint = p; return this; }
        public Builder setWidth(int w) { width = w; if (ellipsizedWidth == 0) ellipsizedWidth = w; return this; }
        public Builder setAlignment(Alignment a) { if (a != null) align = a; return this; }
        public Builder setTextDirection(TextDirectionHeuristic d) { return this; }
        public Builder setLineSpacing(float spacingAdd, float spacingMult) { add = spacingAdd; mult = spacingMult; return this; }
        public Builder setIncludePad(boolean p) { pad = p; return this; }
        public Builder setUseLineSpacingFromFallbacks(boolean b) { return this; }
        public Builder setEllipsizedWidth(int w) { ellipsizedWidth = w; return this; }
        public Builder setEllipsize(TextUtils.TruncateAt t) { ellipsize = t; return this; }
        public Builder setMaxLines(int m) { maxLines = m; return this; }
        public Builder setLineBreakConfig(android.graphics.text.LineBreakConfig c) { return this; }
        public Builder setBreakStrategy(int s) { return this; }
        public Builder setHyphenationFrequency(int f) { return this; }
        public Builder setIndents(int[] left, int[] right) { return this; }
        public Builder setJustificationMode(int m) { return this; }
        public Builder setUseBoundsForWidth(boolean b) { return this; }
        public Builder setShiftDrawingOffsetForStartOverhang(boolean b) { return this; }
        public Builder setMinimumFontMetrics(android.graphics.Paint.FontMetrics m) { return this; }
        public StaticLayout build() { return new StaticLayout(this); }
    }

    StaticLayout(Builder b) {
        mText = b.text == null ? "" : b.text; mPaint = b.paint == null ? new TextPaint() : b.paint; mWidth = Math.max(1, b.width);
        mStart = Math.max(0, b.start); mEnd = Math.min(mText.length(), Math.max(mStart, b.end)); mAlign = b.align; mMult = b.mult; mAdd = b.add; mPad = b.pad;
        List<Integer> starts = new ArrayList<Integer>(); List<Float> widths = new ArrayList<Float>();
        String s = mText.toString();
        int i = mStart;
        while (true) {
            starts.add(i);
            int nl = s.indexOf('\n', i); int para = nl < 0 || nl >= mEnd ? mEnd : nl;
            int e = fit(s, i, para);
            widths.add(mPaint.measureText(s, i, trimEnd(s, i, e)));
            if (starts.size() >= b.maxLines && e < mEnd) {
                if (b.ellipsize != null) { mEllipsisLine = starts.size() - 1; mEllipsisStart = 0; mEllipsisCount = Math.max(0, e - i); }
                i = e; break;
            }
            if (e >= mEnd) { i = mEnd; break; }
            i = e < para ? e : para + 1;
            if (i >= mEnd && nl >= 0 && nl < mEnd) { starts.add(mEnd); widths.add(0f); i = mEnd; break; }
        }
        mStarts = new int[starts.size() + 1]; mWidths = new float[widths.size()];
        for (int k = 0; k < starts.size(); k++) mStarts[k] = starts.get(k);
        mStarts[starts.size()] = i;
        for (int k = 0; k < widths.size(); k++) mWidths[k] = widths.get(k);
        mAscent = (int) Math.floor(mPaint.ascent()); mDescent = (int) Math.ceil(mPaint.descent());
        mLineH = Math.max(1, Math.round((mDescent - mAscent) * mMult + mAdd));
    }
    // end of the longest run from a that fits the width, breaking after a space where it can
    private int fit(String s, int a, int para) {
        if (a >= para) return para;
        if (mPaint.measureText(s, a, para) <= mWidth) return para;
        int lo = a + 1, hi = para;
        while (lo < hi) { int mid = (lo + hi + 1) >>> 1; if (mPaint.measureText(s, a, mid) <= mWidth) lo = mid; else hi = mid - 1; }
        for (int k = lo; k > a; k--) if (Character.isWhitespace(s.charAt(k - 1))) return k;
        return Math.max(lo, a + 1);
    }
    private static int trimEnd(String s, int a, int e) { while (e > a && Character.isWhitespace(s.charAt(e - 1))) e--; return e; }

    @Deprecated public StaticLayout(CharSequence source, TextPaint paint, int width, Alignment align, float spacingMult, float spacingAdd, boolean includePad) {
        this(source, 0, source.length(), paint, width, align, spacingMult, spacingAdd, includePad);
    }
    @Deprecated public StaticLayout(CharSequence source, int start, int end, TextPaint paint, int width, Alignment align, float spacingMult, float spacingAdd, boolean includePad) {
        this(Builder.obtain(source, start, end, paint, width).setAlignment(align).setLineSpacing(spacingAdd, spacingMult).setIncludePad(includePad));
    }
    @Deprecated public StaticLayout(CharSequence source, int start, int end, TextPaint paint, int width, Alignment align, float spacingMult, float spacingAdd, boolean includePad, TextUtils.TruncateAt ellipsize, int ellipsizedWidth) {
        this(Builder.obtain(source, start, end, paint, width).setAlignment(align).setLineSpacing(spacingAdd, spacingMult).setIncludePad(includePad).setEllipsize(ellipsize).setEllipsizedWidth(ellipsizedWidth).setMaxLines(ellipsize == null ? Integer.MAX_VALUE : 1));
    }

    public int getLineCount() { return mWidths.length; }
    public int getLineTop(int line) { return Math.max(0, Math.min(line, mWidths.length)) * mLineH; }
    public int getLineStart(int line) { return mStarts[Math.max(0, Math.min(line, mWidths.length))]; }
    public int getLineEnd(int line) { return mStarts[Math.max(0, Math.min(line + 1, mWidths.length))]; }
    public int getEllipsisCount(int line) { return line == mEllipsisLine ? mEllipsisCount : 0; }
    public int getEllipsisStart(int line) { return line == mEllipsisLine ? mEllipsisStart : 0; }
    public int getWidth() { return mWidth; }
    public int getEllipsizedWidth() { return mWidth; }
    public float getLineWidth(int line) { return line >= 0 && line < mWidths.length ? mWidths[line] : 0; }
    public float getLineMax(int line) { return getLineWidth(line); }
    public float getLineLeft(int line) { return mAlign == Alignment.ALIGN_CENTER ? (mWidth - getLineWidth(line)) / 2f : mAlign == Alignment.ALIGN_OPPOSITE ? mWidth - getLineWidth(line) : 0; }
    public float getLineRight(int line) { return getLineLeft(line) + getLineWidth(line); }
    public int getLineBaseline(int line) { return getLineTop(line) - mAscent; }
    public int getLineBottom(int line) { return getLineTop(line + 1); }
    public int getLineAscent(int line) { return mAscent; }
    public int getLineDescent(int line) { return mDescent; }
    public int getTopPadding() { return 0; }
    public int getBottomPadding() { return 0; }
    public int getLineForOffset(int o) { for (int k = mWidths.length - 1; k >= 0; k--) if (o >= mStarts[k]) return k; return 0; }
    public int getLineForVertical(int v) { return Math.max(0, Math.min(mWidths.length - 1, v / mLineH)); }
    public float getPrimaryHorizontal(int o) { int l = getLineForOffset(o); return getLineLeft(l) + mPaint.measureText(mText, getLineStart(l), Math.max(getLineStart(l), Math.min(o, getLineEnd(l)))); }
    public float getSecondaryHorizontal(int o) { return getPrimaryHorizontal(o); }
    public int getOffsetForHorizontal(int line, float h) {
        int a = getLineStart(line), b = getLineEnd(line); float x = h - getLineLeft(line);
        for (int k = a; k < b; k++) if (mPaint.measureText(mText, a, k + 1) > x) return k;
        return b;
    }
    public int getParagraphDirection(int line) { return 1; }
    public boolean isRtlCharAt(int o) { return false; }
    public Alignment getAlignment() { return mAlign; }
    public float getSpacingMultiplier() { return mMult; }
    public float getSpacingAdd() { return mAdd; }
    public TextPaint getPaint() { return mPaint; }
    public CharSequence getText() { return mText; }
    public void draw(Canvas c) {
        String s = mText.toString();
        for (int l = 0; l < mWidths.length; l++) {
            int a = getLineStart(l), e = getLineEnd(l);
            if (l == mEllipsisLine && mEllipsisCount > 0) { String t = s.substring(a, trimEnd(s, a, e)); while (t.length() > 0 && mPaint.measureText(t + "…") > mWidth) t = t.substring(0, t.length() - 1); c.drawText(t + "…", getLineLeft(l), getLineBaseline(l), mPaint); continue; }
            e = trimEnd(s, a, e);
            if (e > a) c.drawText(s, a, e, getLineLeft(l), getLineBaseline(l), mPaint);
        }
    }
}
