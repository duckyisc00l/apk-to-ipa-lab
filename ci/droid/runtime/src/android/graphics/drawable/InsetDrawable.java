package android.graphics.drawable;

import android.graphics.*;
import lab.droid.Bg;

public class InsetDrawable extends DrawableWrapper {
    private final int mL, mT, mR, mB;
    public InsetDrawable(Drawable d, int inset) { this(d, inset, inset, inset, inset); }
    public InsetDrawable(Drawable d, float fraction) { this(d, 0); }
    public InsetDrawable(Drawable d, int l, int t, int r, int b) { super(d); mL = l; mT = t; mR = r; mB = b; }
    @Override public void draw(Canvas c) { Drawable d = getDrawable(); if (d == null) return; Rect b = getBounds(); d.setBounds(b.left + mL, b.top + mT, b.right - mR, b.bottom - mB); d.draw(c); }
    @Override public boolean getPadding(Rect p) { p.set(mL, mT, mR, mB); return true; }
    @Override public int getIntrinsicWidth() { int w = super.getIntrinsicWidth(); return w < 0 ? -1 : w + mL + mR; }
    @Override public int getIntrinsicHeight() { int h = super.getIntrinsicHeight(); return h < 0 ? -1 : h + mT + mB; }
}
