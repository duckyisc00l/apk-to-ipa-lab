package android.text.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

public abstract class DynamicDrawableSpan extends ReplacementSpan {
    public static final int ALIGN_BOTTOM = 0, ALIGN_BASELINE = 1, ALIGN_CENTER = 2;
    protected final int mVerticalAlignment;
    private java.lang.ref.WeakReference<Drawable> cache;
    public DynamicDrawableSpan() { mVerticalAlignment = ALIGN_BOTTOM; }
    protected DynamicDrawableSpan(int align) { mVerticalAlignment = align; }
    public int getVerticalAlignment() { return mVerticalAlignment; }
    public abstract Drawable getDrawable();
    private Drawable cached() { Drawable d = cache == null ? null : cache.get(); if (d == null) { d = getDrawable(); cache = new java.lang.ref.WeakReference<Drawable>(d); } return d; }
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm) {
        Drawable d = cached(); if (d == null) return 0; Rect r = d.getBounds();
        if (fm != null) { fm.ascent = -r.bottom; fm.descent = 0; fm.top = fm.ascent; fm.bottom = 0; }
        return r.right;
    }
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
        Drawable d = cached(); if (d == null) return;
        canvas.save();
        int transY = bottom - d.getBounds().bottom;
        if (mVerticalAlignment == ALIGN_BASELINE) transY -= paint.getFontMetricsInt().descent;
        else if (mVerticalAlignment == ALIGN_CENTER) transY = top + (bottom - top) / 2 - d.getBounds().height() / 2;
        canvas.translate(x, transY); d.draw(canvas); canvas.restore();
    }
}
