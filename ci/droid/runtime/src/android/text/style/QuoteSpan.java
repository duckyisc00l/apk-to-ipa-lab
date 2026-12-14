package android.text.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;

public class QuoteSpan implements LeadingMarginSpan, android.text.ParcelableSpan {
    public static final int STANDARD_COLOR = 0xff0000ff, STANDARD_STRIPE_WIDTH_PX = 2, STANDARD_GAP_WIDTH_PX = 2;
    private final int color, stripe, gap;
    public QuoteSpan() { this(STANDARD_COLOR); }
    public QuoteSpan(int color) { this(color, STANDARD_STRIPE_WIDTH_PX, STANDARD_GAP_WIDTH_PX); }
    public QuoteSpan(int color, int stripeWidth, int gapWidth) { this.color = color; stripe = stripeWidth; gap = gapWidth; }
    public int getColor() { return color; } public int getStripeWidth() { return stripe; } public int getGapWidth() { return gap; }
    public int getLeadingMargin(boolean first) { return stripe + gap; }
    public void drawLeadingMargin(Canvas c, Paint p, int x, int dir, int top, int baseline, int bottom, CharSequence text, int start, int end, boolean first, Layout layout) {
        Paint.Style style = p.getStyle(); int old = p.getColor(); p.setStyle(Paint.Style.FILL); p.setColor(color);
        c.drawRect(x, top, x + dir * stripe, bottom, p); p.setStyle(style); p.setColor(old);
    }
    public int getSpanTypeId() { return 9; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
