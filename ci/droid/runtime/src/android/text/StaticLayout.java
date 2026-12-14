package android.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;

/** Text laid out in lines at a fixed width: greedy word wrap with the paint's own measurements, as apps use it to count and draw lines. */
public class StaticLayout extends Layout {
    private final CharSequence mText; private final TextPaint mPaint; private final int mWidth; private final Alignment mAlign;
    private final float mMult, mAdd; private final int[] mStart, mEnd, mTop; private final float[] mLineW; private final int mEllipsisLine, mEllipsisCount;
    private final int mAscent, mDescent;

    public StaticLayout(CharSequence source, TextPaint paint, int width, Alignment align, float spacingmult, float spacingadd, boolean includepad) {
        this(source, 0, source == null ? 0 : source.length(), paint, width, align, spacingmult, spacingadd, includepad, null, width, Integer.MAX_VALUE);
    }
    public StaticLayout(CharSequence source, int bufstart, int bufend, TextPaint paint, int outerwidth, Alignment align, float spacingmult, float spacingadd, boolean includepad) {
        this(source, bufstart, bufend, paint, outerwidth, align, spacingmult, spacingadd, includepad, null, outerwidth, Integer.MAX_VALUE);
    }
    public StaticLayout(CharSequence source, int bufstart, int bufend, TextPaint paint, int outerwidth, Alignment align, float spacingmult, float spacingadd, boolean includepad, TextUtils.TruncateAt ellipsize, int ellipsizedWidth) {
        this(source, bufstart, bufend, paint, outerwidth, align, spacingmult, spacingadd, includepad, ellipsize, ellipsizedWidth, Integer.MAX_VALUE);
    }
    StaticLayout(CharSequence source, int bufstart, int bufend, TextPaint paint, int outerwidth, Alignment align, float spacingmult, float spacingadd, boolean includepad, TextUtils.TruncateAt ellipsize, int ellipsizedWidth, int maxLines) {
        if (source == null) source = "";
        mText = source.subSequence(Math.max(0, bufstart), Math.min(source.length(), Math.max(bufstart, bufend)));
        mPaint = paint == null ? new TextPaint() : paint; mWidth = Math.max(0, outerwidth); mAlign = align == null ? Alignment.ALIGN_NORMAL : align;
        mMult = spacingmult; mAdd = spacingadd;
        Paint.FontMetricsInt fm = mPaint.getFontMetricsInt(); mAscent = fm.ascent; mDescent = fm.descent;
        int lineH = Math.max(1, Math.round((mDescent - mAscent) * (mMult <= 0 ? 1 : mMult) + mAdd));
        ArrayList<int[]> lines = new ArrayList<int[]>(); ArrayList<Float> widths = new ArrayList<Float>();
        String s = mText.toString(); int n = s.length(), p = 0;
        do {
            int nl = s.indexOf('\n', p); int pe = nl < 0 ? n : nl;
            int ls = p;
            if (ls == pe) { lines.add(new int[] { ls, nl < 0 ? pe : pe + 1 }); widths.add(0f); }
            while (ls < pe) {
                int end = ls, lastFit = ls; float w = 0;
                while (end < pe) {
                    int next = end; while (next < pe && s.charAt(next) == ' ') next++; while (next < pe && s.charAt(next) != ' ') next++;
                    float nw = mPaint.measureText(s, ls, next);
                    if (nw > mWidth && end > ls) break;
                    end = next; w = nw;
                    if (nw > mWidth) break;
                }
                if (end == ls) end = ls + 1;
                if (w > mWidth && end - ls > 1) {   // one word wider than the line: break inside it
                    int k = ls + 1; while (k < end && mPaint.measureText(s, ls, k + 1) <= mWidth) k++; end = k; w = mPaint.measureText(s, ls, end);
                }
                int stop = end; while (stop < pe && s.charAt(stop) == ' ') stop++;
                boolean last = stop >= pe;
                lines.add(new int[] { ls, last && nl >= 0 ? pe + 1 : stop }); widths.add(w);
                ls = stop;
            }
            p = nl < 0 ? n : nl + 1;
            if (nl >= 0 && p == n) { lines.add(new int[] { n, n }); widths.add(0f); }
        } while (p < n);
        if (lines.isEmpty()) { lines.add(new int[] { 0, 0 }); widths.add(0f); }
        int count = Math.min(lines.size(), Math.max(1, maxLines));
        int el = -1, ec = 0;
        if (count < lines.size() && ellipsize != null) { el = count - 1; ec = n - lines.get(el)[0]; lines.get(el)[1] = n; }
        mStart = new int[count]; mEnd = new int[count]; mTop = new int[count + 1]; mLineW = new float[count];
        for (int i = 0; i < count; i++) { mStart[i] = lines.get(i)[0]; mEnd[i] = lines.get(i)[1]; mLineW[i] = widths.get(i); mTop[i + 1] = mTop[i] + lineH; }
        mEllipsisLine = el; mEllipsisCount = ec;
    }

    public static final class Builder {
        private final CharSequence text; private final int start, end, width; private final TextPaint paint;
        private Alignment align = Alignment.ALIGN_NORMAL; private float mult = 1, add = 0; private boolean pad = true; private TextUtils.TruncateAt ell; private int ellW, max = Integer.MAX_VALUE;
        private Builder(CharSequence t, int s, int e, TextPaint p, int w) { text = t; start = s; end = e; paint = p; width = w; ellW = w; }
        public static Builder obtain(CharSequence source, int start, int end, TextPaint paint, int width) { return new Builder(source, start, end, paint, width); }
        public Builder setAlignment(Alignment a) { align = a; return this; }
        public Builder setLineSpacing(float spacingAdd, float spacingMult) { add = spacingAdd; mult = spacingMult; return this; }
        public Builder setIncludePad(boolean p) { pad = p; return this; }
        public Builder setEllipsize(TextUtils.TruncateAt e) { ell = e; return this; }
        public Builder setEllipsizedWidth(int w) { ellW = w; return this; }
        public Builder setMaxLines(int m) { max = m; return this; }
        public Builder setTextDirection(TextDirectionHeuristic d) { return this; }
        public Builder setBreakStrategy(int s) { return this; }
        public Builder setHyphenationFrequency(int f) { return this; }
        public Builder setJustificationMode(int m) { return this; }
        public Builder setIndents(int[] l, int[] r) { return this; }
        public Builder setUseLineSpacingFromFallbacks(boolean b) { return this; }
        public Builder setLineBreakConfig(Object c) { return this; }
        public Builder setText(CharSequence t) { return new Builder(t, 0, t == null ? 0 : t.length(), paint, width).setAlignment(align).setLineSpacing(add, mult).setMaxLines(max).setEllipsize(ell); }
        public StaticLayout build() { return new StaticLayout(text, start, end, paint, width, align, mult, add, pad, ell, ellW, max); }
    }

    @Override public int getLineCount() { return mStart.length; }
    @Override public int getLineTop(int line) { return mTop[Math.max(0, Math.min(line, mTop.length - 1))]; }
    @Override public int getLineStart(int line) { return line >= mStart.length ? (mStart.length == 0 ? 0 : mEnd[mEnd.length - 1]) : mStart[Math.max(0, line)]; }
    @Override public int getLineEnd(int line) { return mEnd[Math.max(0, Math.min(line, mEnd.length - 1))]; }
    @Override public int getEllipsisCount(int line) { return line == mEllipsisLine ? mEllipsisCount : 0; }
    public int getEllipsisStart(int line) { return line == mEllipsisLine ? getLineEnd(line) - mEllipsisCount : 0; }
    @Override public int getWidth() { return mWidth; }
    public int getEllipsizedWidth() { return mWidth; }
    @Override public float getLineWidth(int line) { return mLineW[Math.max(0, Math.min(line, mLineW.length - 1))]; }
    public float getLineMax(int line) { return getLineWidth(line); }
    public float getLineLeft(int line) { float w = getLineWidth(line); return mAlign == Alignment.ALIGN_CENTER ? (mWidth - w) / 2f : mAlign == Alignment.ALIGN_OPPOSITE ? mWidth - w : 0; }
    public float getLineRight(int line) { return getLineLeft(line) + getLineWidth(line); }
    @Override public int getLineBaseline(int line) { return getLineTop(line) - mAscent; }
    public int getLineAscent(int line) { return mAscent; }
    public int getLineDescent(int line) { return mDescent; }
    public int getTopPadding() { return 0; }
    public int getBottomPadding() { return 0; }
    @Override public int getLineForOffset(int o) { for (int i = mStart.length - 1; i >= 0; i--) if (o >= mStart[i]) return i; return 0; }
    public int getLineForVertical(int v) { for (int i = mStart.length - 1; i >= 0; i--) if (v >= mTop[i]) return i; return 0; }
    public int getOffsetForHorizontal(int line, float x) { int s = getLineStart(line), e = getLineEnd(line); for (int k = s; k < e; k++) if (mPaint.measureText(mText, s, k + 1) > x - getLineLeft(line)) return k; return e; }
    public float getPrimaryHorizontal(int offset) { int l = getLineForOffset(offset); return getLineLeft(l) + mPaint.measureText(mText, getLineStart(l), Math.max(getLineStart(l), Math.min(offset, mText.length()))); }
    public float getSecondaryHorizontal(int offset) { return getPrimaryHorizontal(offset); }
    public int getParagraphDirection(int line) { return 1; }
    public final TextPaint getPaint() { return mPaint; }
    public final Alignment getAlignment() { return mAlign; }
    public final float getSpacingMultiplier() { return mMult; }
    public final float getSpacingAdd() { return mAdd; }
    @Override public CharSequence getText() { return mText; }
    public void draw(Canvas c) {
        for (int i = 0; i < mStart.length; i++) {
            int s = mStart[i], e = mEnd[i]; while (e > s && (mText.charAt(e - 1) == '\n' || mText.charAt(e - 1) == ' ')) e--;
            String line = mText.subSequence(s, e).toString();
            if (i == mEllipsisLine && mEllipsisCount > 0) line = TextUtils.ellipsize(line, mPaint, mWidth, TextUtils.TruncateAt.END).toString();
            c.drawText(line, getLineLeft(i), getLineBaseline(i), mPaint);
        }
    }
}
