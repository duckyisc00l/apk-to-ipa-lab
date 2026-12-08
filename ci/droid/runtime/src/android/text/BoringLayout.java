package android.text;

import android.graphics.Canvas;
import android.graphics.Paint;

/**
 * A one-line layout. isBoring always answers no, so callers (Compose's text among them) use StaticLayout for
 * everything, which handles one line just as well; a BoringLayout made directly still lays out by StaticLayout.
 */
public class BoringLayout extends Layout implements TextUtils.EllipsizeCallback {
    public static class Metrics extends Paint.FontMetricsInt {
        public int width;
        public Metrics() {}
        public android.graphics.RectF getDrawingBoundingBox() { return new android.graphics.RectF(0, top, width, bottom); }
    }
    public static Metrics isBoring(CharSequence text, TextPaint paint) { return null; }
    public static Metrics isBoring(CharSequence text, TextPaint paint, Metrics metrics) { return null; }
    public static Metrics isBoring(CharSequence text, TextPaint paint, TextDirectionHeuristic dir, Metrics metrics) { return null; }
    public static Metrics isBoring(CharSequence text, TextPaint paint, TextDirectionHeuristic dir, boolean fallbackSpacing, Metrics metrics) { return null; }
    public static BoringLayout make(CharSequence s, TextPaint p, int w, Alignment a, float mult, float add, Metrics m, boolean pad) { return new BoringLayout(s, p, w, a, mult, add, m, pad); }
    public static BoringLayout make(CharSequence s, TextPaint p, int w, Alignment a, float mult, float add, Metrics m, boolean pad, TextUtils.TruncateAt e, int ew) { return new BoringLayout(s, p, w, a, mult, add, m, pad, e, ew); }
    public static BoringLayout make(CharSequence s, TextPaint p, int w, Alignment a, Metrics m, boolean pad, TextUtils.TruncateAt e, int ew, boolean fallback) { return new BoringLayout(s, p, w, a, 1f, 0f, m, pad, e, ew, fallback); }

    private StaticLayout mL;
    public BoringLayout(CharSequence s, TextPaint p, int w, Alignment a, float mult, float add, Metrics m, boolean pad) { this(s, p, w, a, mult, add, m, pad, null, w); }
    public BoringLayout(CharSequence s, TextPaint p, int w, Alignment a, float mult, float add, Metrics m, boolean pad, TextUtils.TruncateAt e, int ew) { this(s, p, w, a, mult, add, m, pad, e, ew, false); }
    public BoringLayout(CharSequence s, TextPaint p, int w, Alignment a, float mult, float add, Metrics m, boolean pad, TextUtils.TruncateAt e, int ew, boolean fallback) { init(s, p, w, a, mult, add, pad, e); }
    private void init(CharSequence s, TextPaint p, int w, Alignment a, float mult, float add, boolean pad, TextUtils.TruncateAt e) {
        mL = StaticLayout.Builder.obtain(s, 0, s.length(), p, w).setAlignment(a).setLineSpacing(add, mult).setIncludePad(pad).setEllipsize(e).setMaxLines(1).build();
    }
    public BoringLayout replaceOrMake(CharSequence s, TextPaint p, int w, Alignment a, float mult, float add, Metrics m, boolean pad) { init(s, p, w, a, mult, add, pad, null); return this; }
    public BoringLayout replaceOrMake(CharSequence s, TextPaint p, int w, Alignment a, float mult, float add, Metrics m, boolean pad, TextUtils.TruncateAt e, int ew) { init(s, p, w, a, mult, add, pad, e); return this; }
    public void ellipsized(int start, int end) {}
    public int getLineCount() { return mL.getLineCount(); }
    public int getLineTop(int l) { return mL.getLineTop(l); }
    public int getLineStart(int l) { return mL.getLineStart(l); }
    public int getLineEnd(int l) { return mL.getLineEnd(l); }
    public int getEllipsisCount(int l) { return mL.getEllipsisCount(l); }
    public int getEllipsisStart(int l) { return mL.getEllipsisStart(l); }
    public int getWidth() { return mL.getWidth(); }
    public int getHeight() { return mL.getHeight(); }
    public float getLineWidth(int l) { return mL.getLineWidth(l); }
    public float getLineMax(int l) { return mL.getLineMax(l); }
    public float getLineLeft(int l) { return mL.getLineLeft(l); }
    public float getLineRight(int l) { return mL.getLineRight(l); }
    public int getLineAscent(int l) { return mL.getLineAscent(l); }
    public int getLineDescent(int l) { return mL.getLineDescent(l); }
    public int getLineBaseline(int l) { return mL.getLineBaseline(l); }
    public int getLineForOffset(int o) { return mL.getLineForOffset(o); }
    public float getPrimaryHorizontal(int o) { return mL.getPrimaryHorizontal(o); }
    public int getOffsetForHorizontal(int l, float h) { return mL.getOffsetForHorizontal(l, h); }
    public TextPaint getPaint() { return mL.getPaint(); }
    public CharSequence getText() { return mL.getText(); }
    public Alignment getAlignment() { return mL.getAlignment(); }
    public void draw(Canvas c) { mL.draw(c); }
}
