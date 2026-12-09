package android.widget;

import android.content.Context;
import android.util.AttributeSet;

public class RadioButton extends CompoundButton {
    public RadioButton(Context c) { this(c, null); }
    public RadioButton(Context c, AttributeSet a) { this(c, a, 0); }
    public RadioButton(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public RadioButton(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); setAllCaps(false); setTypeface(android.graphics.Typeface.DEFAULT); }
    @Override protected String lab$kind() { return "radio"; }
    /** tapping a checked radio button leaves it checked */
    @Override public void toggle() { if (!isChecked()) super.toggle(); }
    @Override protected void lab$userSet(boolean c) { if (!c) { if (lab$hasNative()) nv().setChecked(true); return; } setChecked(true); }
    void lab$uncheck() { super.setChecked(false); }
}
