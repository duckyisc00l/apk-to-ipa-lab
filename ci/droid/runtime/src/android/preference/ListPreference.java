package android.preference;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;

/** A row whose tap opens a list of choices (one may be picked); the choice's value is saved as a string. */
public class ListPreference extends DialogPreference {
    private CharSequence[] mEntries, mEntryValues;
    private String mValue, mSummary;
    private int mClickedDialogEntryIndex;
    private boolean mValueSet;

    public ListPreference(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        TypedArray a = PrefAttrs.read(context, attrs, defStyleAttr, defStyleRes, "entries", "entryValues", "summary");
        try {
            mEntries = a.getTextArray(0);
            mEntryValues = a.getTextArray(1);
            CharSequence s = a.getText(2); mSummary = s == null ? null : s.toString();
        } finally { a.recycle(); }
    }
    public ListPreference(Context context, AttributeSet attrs, int defStyleAttr) { this(context, attrs, defStyleAttr, 0); }
    public ListPreference(Context context, AttributeSet attrs) { this(context, attrs, PrefAttrs.attr("dialogPreferenceStyle")); }
    public ListPreference(Context context) { this(context, null); }

    public void setEntries(CharSequence[] e) { mEntries = e; }
    public void setEntries(int id) { setEntries(getContext().getResources().getTextArray(id)); }
    public CharSequence[] getEntries() { return mEntries; }
    public void setEntryValues(CharSequence[] v) { mEntryValues = v; }
    public void setEntryValues(int id) { setEntryValues(getContext().getResources().getTextArray(id)); }
    public CharSequence[] getEntryValues() { return mEntryValues; }
    public void setValue(String value) {
        boolean changed = !TextUtils.equals(mValue, value);
        if (changed || !mValueSet) {
            mValue = value; mValueSet = true;
            persistString(value);
            if (changed) notifyChanged();
        }
    }
    /** like Android: the summary may hold %s, which shows the chosen entry */
    public CharSequence getSummary() {
        CharSequence entry = getEntry();
        if (mSummary == null) return super.getSummary();
        try { return String.format(mSummary, entry == null ? "" : entry); } catch (Exception e) { return mSummary; }
    }
    public void setSummary(CharSequence summary) {
        super.setSummary(summary);
        if (summary == null && mSummary != null) mSummary = null;
        else if (summary != null && !summary.equals(mSummary)) mSummary = summary.toString();
    }
    public void setValueIndex(int index) { if (mEntryValues != null) setValue(mEntryValues[index].toString()); }
    public String getValue() { return mValue; }
    public CharSequence getEntry() { int i = getValueIndex(); return i >= 0 && mEntries != null && i < mEntries.length ? mEntries[i] : null; }
    public int findIndexOfValue(String value) {
        if (value != null && mEntryValues != null) for (int i = mEntryValues.length - 1; i >= 0; i--) if (value.equals(String.valueOf(mEntryValues[i]))) return i;
        return -1;
    }
    private int getValueIndex() { return findIndexOfValue(mValue); }

    protected void onPrepareDialogBuilder(AlertDialog.Builder builder) {
        super.onPrepareDialogBuilder(builder);
        if (mEntries == null || mEntryValues == null) throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        mClickedDialogEntryIndex = getValueIndex();
        builder.setSingleChoiceItems(mEntries, mClickedDialogEntryIndex, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                mClickedDialogEntryIndex = which;
                ListPreference.this.onClick(dialog, DialogInterface.BUTTON_POSITIVE);
                dialog.dismiss();
            }
        });
        builder.setPositiveButton(null, null);
    }
    protected void onDialogClosed(boolean positiveResult) {
        super.onDialogClosed(positiveResult);
        if (positiveResult && mClickedDialogEntryIndex >= 0 && mEntryValues != null && mClickedDialogEntryIndex < mEntryValues.length) {
            String value = mEntryValues[mClickedDialogEntryIndex].toString();
            if (callChangeListener(value)) setValue(value);
        }
    }
    protected Object onGetDefaultValue(TypedArray a, int index) { return a.getString(index); }
    protected void onSetInitialValue(boolean restore, Object defaultValue) { setValue(restore ? getPersistedString(mValue) : (String) defaultValue); }
    protected Parcelable onSaveInstanceState() {
        Parcelable sup = super.onSaveInstanceState();
        if (isPersistent()) return sup;
        SavedState s = new SavedState(sup); s.value = getValue(); return s;
    }
    protected void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof SavedState)) { super.onRestoreInstanceState(state); return; }
        SavedState s = (SavedState) state; super.onRestoreInstanceState(s.getSuperState()); setValue(s.value);
    }
    static class SavedState extends BaseSavedState { String value; SavedState(Parcelable sup) { super(sup); } }
}
