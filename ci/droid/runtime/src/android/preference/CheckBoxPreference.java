package android.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;

/** An on/off row with a tick box at its end. */
public class CheckBoxPreference extends TwoStatePreference {
    public CheckBoxPreference(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) { super(context, attrs, defStyleAttr, defStyleRes); }
    public CheckBoxPreference(Context context, AttributeSet attrs, int defStyleAttr) { this(context, attrs, defStyleAttr, 0); }
    public CheckBoxPreference(Context context, AttributeSet attrs) { this(context, attrs, PrefAttrs.attr("checkBoxPreferenceStyle")); }
    public CheckBoxPreference(Context context) { this(context, null); }
    @Override View lab$widget() { CheckBox b = new CheckBox(getContext()); b.setId(PrefAttrs.id("checkbox")); return lab$passive(b); }
    protected void onBindView(View view) { super.onBindView(view); lab$bindCheckable(view, "checkbox"); syncSummaryView(view); }
}
