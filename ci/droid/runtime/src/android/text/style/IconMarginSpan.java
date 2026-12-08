package android.text.style;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;

public class IconMarginSpan implements LeadingMarginSpan, LineHeightSpan {
    private final Bitmap bitmap; private final int pad;
    public IconMarginSpan(Bitmap b) { this(b, 0); }
    public IconMarginSpan(Bitmap b, int pad) { bitmap = b; this.pad = pad; }
    public int getLeadingMargin(boolean first) { return bitmap.getWidth() + pad; }
    public void drawLeadingMargin(Canvas c, Paint p, int x, int dir, int top, int baseline, int bottom, CharSequence text, int start, int end, boolean first, Layout layout) {
        if (first) c.drawBitmap(bitmap, dir < 0 ? x - bitmap.getWidth() : x, top, p);
    }
    public void chooseHeight(CharSequence text, int start, int end, int istartv, int v, Paint.FontMetricsInt fm) {
        int need = bitmap.getHeight() - (v + fm.descent - fm.ascent - istartv);
        if (need > 0) fm.descent += need;
    }
}
