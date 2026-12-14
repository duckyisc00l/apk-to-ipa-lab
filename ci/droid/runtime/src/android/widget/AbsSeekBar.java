package android.widget;

import android.content.Context;
import android.util.AttributeSet;

public abstract class AbsSeekBar extends ProgressBar {
    public AbsSeekBar(Context c) { super(c); }
    public AbsSeekBar(Context c, AttributeSet a) { super(c, a); }
    public AbsSeekBar(Context c, AttributeSet a, int s) { super(c, a, s); }
    public AbsSeekBar(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); }
    public void setSplitTrack(boolean s) {}
    public boolean getSplitTrack() { return false; }
    // the thumb apps read and tint (Android's default is a round accent dot); the slider on screen is the native one
    private android.graphics.drawable.Drawable mThumb, mTickMark;
    private android.content.res.ColorStateList mThumbTint;
    private int mThumbOffset = -1, mKeyProgressIncrement = 1;
    public void setThumb(android.graphics.drawable.Drawable d) { if (d != null) d.setCallback(this); mThumb = d; invalidate(); }
    public android.graphics.drawable.Drawable getThumb() {
        if (mThumb == null) {
            android.graphics.drawable.GradientDrawable g = new android.graphics.drawable.GradientDrawable();
            g.setShape(android.graphics.drawable.GradientDrawable.OVAL); g.setColor(lab.droid.Droid.accent());
            int sz = Math.round(20 * lab.droid.Droid.res.density()); g.setSize(sz, sz); g.setCallback(this); mThumb = g;
        }
        return mThumb;
    }
    public int getThumbOffset() { return mThumbOffset >= 0 ? mThumbOffset : getThumb().getIntrinsicWidth() / 2; }
    public void setThumbOffset(int o) { mThumbOffset = o; }
    public void setThumbTintList(android.content.res.ColorStateList t) { mThumbTint = t; if (t != null && mThumb != null) mThumb.setTintList(t); }
    public android.content.res.ColorStateList getThumbTintList() { return mThumbTint; }
    public void setTickMark(android.graphics.drawable.Drawable d) { mTickMark = d; }
    public android.graphics.drawable.Drawable getTickMark() { return mTickMark; }
    public void setKeyProgressIncrement(int i) { mKeyProgressIncrement = i < 0 ? -i : i; }
    public int getKeyProgressIncrement() { return mKeyProgressIncrement; }
    @Override protected boolean verifyDrawable(android.graphics.drawable.Drawable who) { return who == mThumb || who == mTickMark || super.verifyDrawable(who); }
}
