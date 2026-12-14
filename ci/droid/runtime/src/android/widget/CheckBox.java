package android.widget;

import android.content.Context;
import android.util.AttributeSet;

public class CheckBox extends CompoundButton {
    public CheckBox(Context c) { this(c, null); }
    public CheckBox(Context c, AttributeSet a) { this(c, a, 0); }
    public CheckBox(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public CheckBox(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); setAllCaps(false); setTypeface(android.graphics.Typeface.DEFAULT); }
    @Override protected String lab$kind() { return "check"; }
}
