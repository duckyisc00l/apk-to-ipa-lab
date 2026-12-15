package android.preference;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import java.util.*;

/** A row whose tap opens a list of tick boxes; the ticked values are saved as a string set. */
public class MultiSelectListPreference extends DialogPreference {
    private CharSequence[] mEntries, mEntryValues;
    private final Set<String> mValues = new HashSet<String>();
    private final Set<String> mNewValues = new HashSet<String>();
    private boolean mPreferenceChanged;

    public MultiSelectListPreference(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        TypedArray a = PrefAttrs.read(context, attrs, defStyleAttr, defStyleRes, "entries", "entryValues");
        try { mEntries = a.getTextArray(0); mEntryValues = a.getTextArray(1); } finally { a.recycle(); }
    }
    public MultiSelectListPreference(Context context, AttributeSet attrs, int defStyleAttr) { this(context, attrs, defStyleAttr, 0); }
    public MultiSelectListPreference(Context context, AttributeSet attrs) { this(context, attrs, PrefAttrs.attr("dialogPreferenceStyle")); }
    public MultiSelectListPreference(Context context) { this(context, null); }

    public void setEntries(CharSequence[] e) { mEntries = e; }
    public void setEntries(int id) { setEntries(getContext().getResources().getTextArray(id)); }
    public CharSequence[] getEntries() { return mEntries; }
    public void setEntryValues(CharSequence[] v) { mEntryValues = v; }
    public void setEntryValues(int id) { setEntryValues(getContext().getResources().getTextArray(id)); }
    public CharSequence[] getEntryValues() { return mEntryValues; }
    public void setValues(Set<String> values) {
        mValues.clear(); if (values != null) mValues.addAll(values);
        persistStringSet(new HashSet<String>(mValues));
        notifyChanged();
    }
    public Set<String> getValues() { return mValues; }
    public int findIndexOfValue(String value) {
        if (value != null && mEntryValues != null) for (int i = mEntryValues.length - 1; i >= 0; i--) if (value.equals(String.valueOf(mEntryValues[i]))) return i;
        return -1;
    }
    protected void onPrepareDialogBuilder(AlertDialog.Builder builder) {
        super.onPrepareDialogBuilder(builder);
        if (mEntries == null || mEntryValues == null) throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        boolean[] checked = new boolean[mEntryValues.length];
        for (int i = 0; i < checked.length; i++) checked[i] = mValues.contains(mEntryValues[i].toString());
        builder.setMultiChoiceItems(mEntries, checked, new DialogInterface.OnMultiChoiceClickListener() {
            public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                String v = mEntryValues[which].toString();
                mPreferenceChanged |= isChecked ? mNewValues.add(v) : mNewValues.remove(v);
            }
        });
        mNewValues.clear(); mNewValues.addAll(mValues);
    }
    protected void onDialogClosed(boolean positiveResult) {
        super.onDialogClosed(positiveResult);
        if (positiveResult && mPreferenceChanged) {
            Set<String> values = new HashSet<String>(mNewValues);
            if (callChangeListener(values)) setValues(values);
        }
        mPreferenceChanged = false;
    }
    protected Object onGetDefaultValue(TypedArray a, int index) {
        CharSequence[] d = a.getTextArray(index);
        Set<String> r = new HashSet<String>();
        if (d != null) for (CharSequence c : d) r.add(c.toString());
        return r;
    }
    @SuppressWarnings("unchecked")
    protected void onSetInitialValue(boolean restore, Object defaultValue) { setValues(restore ? getPersistedStringSet(mValues) : (Set<String>) defaultValue); }
    protected Parcelable onSaveInstanceState() {
        Parcelable sup = super.onSaveInstanceState();
        if (isPersistent()) return sup;
        SavedState s = new SavedState(sup); s.values = new HashSet<String>(mValues); return s;
    }
    static class SavedState extends BaseSavedState { Set<String> values; SavedState(Parcelable sup) { super(sup); } }
}
