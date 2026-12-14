package android.graphics.drawable;

import android.graphics.*;
import lab.droid.Bg;

public abstract class DrawableWrapper extends Drawable implements Drawable.Callback {
    private Drawable mDrawable;
    public DrawableWrapper(Drawable d) { setDrawable(d); }
    public void setDrawable(Drawable d) { mDrawable = d; if (d != null) d.setCallback(this); invalidateSelf(); }
    public Drawable getDrawable() { return mDrawable; }
    public void draw(Canvas c) { if (mDrawable != null) { mDrawable.setBounds(getBounds()); mDrawable.draw(c); } }
    public void setAlpha(int a) { if (mDrawable != null) mDrawable.setAlpha(a); lab$alpha(a); }
    public void setColorFilter(ColorFilter cf) { if (mDrawable != null) mDrawable.setColorFilter(cf); }
    @Override public void setTint(int t) { if (mDrawable != null) mDrawable.setTint(t); super.setTint(t); }
    public int getOpacity() { return mDrawable == null ? PixelFormat.TRANSPARENT : mDrawable.getOpacity(); }
    public int getIntrinsicWidth() { return mDrawable == null ? -1 : mDrawable.getIntrinsicWidth(); }
    public int getIntrinsicHeight() { return mDrawable == null ? -1 : mDrawable.getIntrinsicHeight(); }
    @Override public boolean isStateful() { return mDrawable != null && mDrawable.isStateful(); }
    @Override protected boolean onStateChange(int[] s) { return mDrawable != null && mDrawable.setState(s); }
    @Override protected boolean onLevelChange(int l) { return mDrawable != null && mDrawable.setLevel(l); }
    @Override public int lab$tintColor() { return lab$tint != 0 || mDrawable == null ? lab$tint : mDrawable.lab$tintColor(); }
    @Override public Bg lab$bg() { return mDrawable == null ? null : mDrawable.lab$bg(); }
    public void invalidateDrawable(Drawable who) { invalidateSelf(); }
    public void scheduleDrawable(Drawable who, Runnable what, long when) { scheduleSelf(what, when); }
    public void unscheduleDrawable(Drawable who, Runnable what) { unscheduleSelf(what); }
}
