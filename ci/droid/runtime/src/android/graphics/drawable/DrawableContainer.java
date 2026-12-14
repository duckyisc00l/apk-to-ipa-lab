package android.graphics.drawable;

import android.graphics.*;
import java.util.*;
import lab.droid.Bg;

public class DrawableContainer extends Drawable implements Drawable.Callback {
    private final List<Drawable> mChildren = new ArrayList<Drawable>();
    private int mCurrent = -1;
    void lab$add(Drawable d) { mChildren.add(d); if (d != null) d.setCallback(this); if (mCurrent < 0) mCurrent = 0; }
    Drawable lab$child(int i) { return i >= 0 && i < mChildren.size() ? mChildren.get(i) : null; }
    public boolean selectDrawable(int i) { if (i == mCurrent) return false; mCurrent = i; Drawable d = getCurrent(); if (d != null) d.setBounds(getBounds()); invalidateSelf(); return true; }
    @Override public Drawable getCurrent() { return lab$child(mCurrent); }
    public int getCurrentIndex() { return mCurrent; }
    public void draw(Canvas c) { Drawable d = getCurrent(); if (d != null) { d.setBounds(getBounds()); d.draw(c); } }
    public void setAlpha(int a) { for (Drawable d : mChildren) if (d != null) d.setAlpha(a); lab$alpha(a); }
    public void setColorFilter(ColorFilter cf) { for (Drawable d : mChildren) if (d != null) d.setColorFilter(cf); }
    @Override public void setTint(int t) { super.setTint(t); for (Drawable d : mChildren) if (d != null) d.setTint(t); }
    public int getOpacity() { Drawable d = getCurrent(); return d == null ? PixelFormat.TRANSPARENT : d.getOpacity(); }
    public int getIntrinsicWidth() { Drawable d = getCurrent(); return d == null ? -1 : d.getIntrinsicWidth(); }
    public int getIntrinsicHeight() { Drawable d = getCurrent(); return d == null ? -1 : d.getIntrinsicHeight(); }
    @Override protected void onBoundsChange(Rect b) { Drawable d = getCurrent(); if (d != null) d.setBounds(b); }
    @Override public Bg lab$bg() { Drawable d = getCurrent(); return d == null ? null : d.lab$bg(); }
    public void invalidateDrawable(Drawable who) { if (who == getCurrent()) invalidateSelf(); }
    public void scheduleDrawable(Drawable who, Runnable what, long when) { scheduleSelf(what, when); }
    public void unscheduleDrawable(Drawable who, Runnable what) { unscheduleSelf(what); }
    public void setEnterFadeDuration(int ms) {}
    public void setExitFadeDuration(int ms) {}
    public int lab$count() { return mChildren.size(); }
}
