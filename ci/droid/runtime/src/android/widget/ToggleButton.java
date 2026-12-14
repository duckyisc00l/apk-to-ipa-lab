package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import lab.droid.Attrs;

public class ToggleButton extends CompoundButton {
    private CharSequence mOn = "ON", mOff = "OFF";
    public ToggleButton(Context c) { this(c, null); }
    public ToggleButton(Context c, AttributeSet a) { this(c, a, 0); }
    public ToggleButton(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public ToggleButton(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (a instanceof Attrs) { String on = ((Attrs) a).text("textOn"), off = ((Attrs) a).text("textOff"); if (on != null) mOn = on; if (off != null) mOff = off; }
        setText(isChecked() ? mOn : mOff);
        lab$defaultBackground(a instanceof Attrs ? (Attrs) a : null);
    }
    @Override protected String lab$kind() { return "button"; }
    @Override protected int lab$boxWidth() { return 0; }
    @Override public boolean performClick() { toggle(); return super.performClick(); }
    @Override public void setChecked(boolean c) { super.setChecked(c); if (mOn != null) setText(c ? mOn : mOff); }
    public void setTextOn(CharSequence t) { mOn = t; setChecked(isChecked()); }
    public void setTextOff(CharSequence t) { mOff = t; setChecked(isChecked()); }
    public CharSequence getTextOn() { return mOn; }
    public CharSequence getTextOff() { return mOff; }
}
