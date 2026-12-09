package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import lab.droid.Droid;

/** A switch: the text on the left, the native switch on the right (like Android). */
public class Switch extends CompoundButton {
    public Switch(Context c) { this(c, null); }
    public Switch(Context c, AttributeSet a) { this(c, a, 0); }
    public Switch(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public Switch(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); setAllCaps(false); setTypeface(android.graphics.Typeface.DEFAULT); }
    @Override protected String lab$kind() { return "switch"; }
    @Override protected int lab$boxWidth() { return 0; }
    @Override public int getPaddingRight() { return super.getPaddingRight() + Math.round(60 * Droid.res.density()); }
    public void setTextOn(CharSequence t) {}
    public void setTextOff(CharSequence t) {}
    public void setShowText(boolean s) {}
    public void setThumbTintList(android.content.res.ColorStateList t) {}
    public void setTrackTintList(android.content.res.ColorStateList t) {}
    public void setSwitchMinWidth(int w) {}
}
