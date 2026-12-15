package android.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Switch;

/** An on/off row with a switch at its end. */
public class SwitchPreference extends TwoStatePreference {
    private CharSequence mOn, mOff;
    public SwitchPreference(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        TypedArray a = PrefAttrs.read(context, attrs, defStyleAttr, defStyleRes, "switchTextOn", "switchTextOff");
        try { mOn = a.getText(0); mOff = a.getText(1); } finally { a.recycle(); }
    }
    public SwitchPreference(Context context, AttributeSet attrs, int defStyleAttr) { this(context, attrs, defStyleAttr, 0); }
    public SwitchPreference(Context context, AttributeSet attrs) { this(context, attrs, PrefAttrs.attr("switchPreferenceStyle")); }
    public SwitchPreference(Context context) { this(context, null); }
    @Override View lab$widget() { Switch s = new Switch(getContext()); s.setId(PrefAttrs.id("switch_widget")); return lab$passive(s); }
    protected void onBindView(View view) { super.onBindView(view); lab$bindCheckable(view, "switch_widget"); syncSummaryView(view); }
    public void setSwitchTextOn(CharSequence t) { mOn = t; notifyChanged(); }
    public void setSwitchTextOff(CharSequence t) { mOff = t; notifyChanged(); }
    public void setSwitchTextOn(int id) { setSwitchTextOn(getContext().getString(id)); }
    public void setSwitchTextOff(int id) { setSwitchTextOff(getContext().getString(id)); }
    public CharSequence getSwitchTextOn() { return mOn; }
    public CharSequence getSwitchTextOff() { return mOff; }
}
