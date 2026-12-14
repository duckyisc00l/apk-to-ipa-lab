package android.graphics.drawable;

import android.graphics.*;
import lab.droid.Bg;

public class ColorDrawable extends Drawable {
    private int mColor;
    public ColorDrawable() {}
    public ColorDrawable(int color) { mColor = color; }
    public int getColor() { return lab$tint != 0 ? lab$tint : mColor; }
    public void setColor(int color) { mColor = color; invalidateSelf(); }
    private Paint mPaint;   // one paint, not one per frame
    public void draw(Canvas c) { int col = getColor(); if ((col >>> 24) == 0) return; if (mPaint == null) mPaint = new Paint(); mPaint.setColor(col); c.drawRect(getBounds(), mPaint); }
    public void setAlpha(int a) { mColor = (mColor & 0xFFFFFF) | ((((mColor >>> 24) * a) / 255) << 24); lab$alpha(a); }
    public int getAlpha() { return mColor >>> 24; }
    public void setColorFilter(ColorFilter cf) {}
    public int getOpacity() { int a = getColor() >>> 24; return a == 255 ? PixelFormat.OPAQUE : a == 0 ? PixelFormat.TRANSPARENT : PixelFormat.TRANSLUCENT; }
    @Override public Bg lab$bg() { return new Bg(getColor()); }
}
