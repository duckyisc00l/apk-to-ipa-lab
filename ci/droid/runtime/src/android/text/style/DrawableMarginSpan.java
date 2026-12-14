package android.text.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;

public class DrawableMarginSpan implements LeadingMarginSpan, LineHeightSpan {
    private final Drawable drawable; private final int pad;
    public DrawableMarginSpan(Drawable d) { this(d, 0); }
    public DrawableMarginSpan(Drawable d, int pad) { drawable = d; this.pad = pad; }
    public int getLeadingMargin(boolean first) { return drawable.getIntrinsicWidth() + pad; }
    public void drawLeadingMargin(Canvas c, Paint p, int x, int dir, int top, int baseline, int bottom, CharSequence text, int start, int end, boolean first, Layout layout) {
        drawable.setBounds(x, top, x + drawable.getIntrinsicWidth(), top + drawable.getIntrinsicHeight()); drawable.draw(c);
    }
    public void chooseHeight(CharSequence text, int start, int end, int istartv, int v, Paint.FontMetricsInt fm) {
        int need = drawable.getIntrinsicHeight() - (v + fm.descent - fm.ascent - istartv);
        if (need > 0) fm.descent += need;
    }
}
