package android.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.TextView;

/** A row that is on or off (tick box or switch), saved as a boolean. */
public abstract class TwoStatePreference extends Preference {
    private CharSequence mSummaryOn, mSummaryOff;
    boolean mChecked;
    private boolean mCheckedSet, mDisableDependentsState;

    public TwoStatePreference(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        TypedArray a = PrefAttrs.read(context, attrs, defStyleAttr, defStyleRes, "summaryOn", "summaryOff", "disableDependentsState");
        try { mSummaryOn = a.getText(0); mSummaryOff = a.getText(1); mDisableDependentsState = a.getBoolean(2, false); } finally { a.recycle(); }
    }
    public TwoStatePreference(Context context, AttributeSet attrs, int defStyleAttr) { this(context, attrs, defStyleAttr, 0); }
    public TwoStatePreference(Context context, AttributeSet attrs) { this(context, attrs, 0); }
    public TwoStatePreference(Context context) { this(context, null); }

    protected void onClick() {
        super.onClick();
        boolean v = !isChecked();
        if (callChangeListener(v)) setChecked(v);
    }
    public void setChecked(boolean checked) {
        boolean changed = mChecked != checked;
        if (changed || !mCheckedSet) {
            mChecked = checked; mCheckedSet = true;
            persistBoolean(checked);
            if (changed) { notifyDependencyChange(shouldDisableDependents()); notifyChanged(); }
        }
    }
    public boolean isChecked() { return mChecked; }
    public boolean shouldDisableDependents() { boolean off = mDisableDependentsState ? mChecked : !mChecked; return off || super.shouldDisableDependents(); }
    public void setSummaryOn(CharSequence s) { mSummaryOn = s; if (isChecked()) notifyChanged(); }
    public void setSummaryOn(int id) { setSummaryOn(getContext().getString(id)); }
    public CharSequence getSummaryOn() { return mSummaryOn; }
    public void setSummaryOff(CharSequence s) { mSummaryOff = s; if (!isChecked()) notifyChanged(); }
    public void setSummaryOff(int id) { setSummaryOff(getContext().getString(id)); }
    public CharSequence getSummaryOff() { return mSummaryOff; }
    public boolean getDisableDependentsState() { return mDisableDependentsState; }
    public void setDisableDependentsState(boolean s) { mDisableDependentsState = s; }
    protected Object onGetDefaultValue(TypedArray a, int index) { return a.getBoolean(index, false); }
    protected void onSetInitialValue(boolean restore, Object defaultValue) {
        setChecked(restore ? getPersistedBoolean(mChecked) : defaultValue instanceof Boolean ? (Boolean) defaultValue : "true".equals(String.valueOf(defaultValue)));
    }
    /** the summary for the state, as Android's syncSummaryView */
    void syncSummaryView(View view) {
        View s = view.findViewById(PrefAttrs.id("summary"));
        if (!(s instanceof TextView)) return;
        CharSequence text = null;
        if (mChecked && !TextUtils.isEmpty(mSummaryOn)) text = mSummaryOn;
        else if (!mChecked && !TextUtils.isEmpty(mSummaryOff)) text = mSummaryOff;
        if (text == null) text = getSummary();
        ((TextView) s).setText(text);
        s.setVisibility(TextUtils.isEmpty(text) ? View.GONE : View.VISIBLE);
    }
    /** puts the state on the row's tick box or switch */
    void lab$bindCheckable(View view, String idName) {
        View c = view.findViewById(PrefAttrs.id(idName));
        if (c == null) c = lab$firstCheckable(view.findViewById(PrefAttrs.id("widget_frame")));
        if (c instanceof Checkable) ((Checkable) c).setChecked(mChecked);
    }
    private static View lab$firstCheckable(View v) {
        if (v instanceof Checkable) return v;
        if (v instanceof android.view.ViewGroup) { android.view.ViewGroup g = (android.view.ViewGroup) v; for (int i = 0; i < g.getChildCount(); i++) { View r = lab$firstCheckable(g.getChildAt(i)); if (r != null) return r; } }
        return null;
    }
    static View lab$passive(View w) { w.setClickable(false); w.setFocusable(false); w.setDuplicateParentStateEnabled(true); return w; }

    protected Parcelable onSaveInstanceState() {
        Parcelable sup = super.onSaveInstanceState();
        if (isPersistent()) return sup;
        SavedState s = new SavedState(sup); s.checked = isChecked(); return s;
    }
    protected void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof SavedState)) { super.onRestoreInstanceState(state); return; }
        SavedState s = (SavedState) state; super.onRestoreInstanceState(s.getSuperState()); setChecked(s.checked);
    }
    static class SavedState extends BaseSavedState { boolean checked; SavedState(Parcelable sup) { super(sup); } }
}
