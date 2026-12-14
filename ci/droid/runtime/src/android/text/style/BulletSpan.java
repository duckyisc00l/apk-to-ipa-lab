package android.text.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;

public class BulletSpan implements LeadingMarginSpan, android.text.ParcelableSpan {
    public static final int STANDARD_GAP_WIDTH = 2;
    private final int gap, color, radius; private final boolean wantColor;
    public BulletSpan() { this(STANDARD_GAP_WIDTH, 0, false, 4); }
    public BulletSpan(int gapWidth) { this(gapWidth, 0, false, 4); }
    public BulletSpan(int gapWidth, int color) { this(gapWidth, color, true, 4); }
    public BulletSpan(int gapWidth, int color, int bulletRadius) { this(gapWidth, color, true, bulletRadius); }
    private BulletSpan(int gapWidth, int color, boolean wantColor, int radius) { gap = gapWidth; this.color = color; this.wantColor = wantColor; this.radius = radius; }
    public int getGapWidth() { return gap; } public int getBulletRadius() { return radius; } public int getColor() { return color; }
    public int getLeadingMargin(boolean first) { return 2 * radius + gap; }
    public void drawLeadingMargin(Canvas c, Paint p, int x, int dir, int top, int baseline, int bottom, CharSequence text, int start, int end, boolean first, Layout l) {
        if (!first) return;
        int old = p.getColor(); Paint.Style style = p.getStyle(); if (wantColor) p.setColor(color); p.setStyle(Paint.Style.FILL);
        c.drawCircle(x + dir * radius, (top + bottom) / 2f, radius, p); p.setColor(old); p.setStyle(style);
    }
    public int getSpanTypeId() { return 8; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
