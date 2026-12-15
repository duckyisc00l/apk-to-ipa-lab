package android.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

/** A row whose tap opens a dialog with a text box; the text is saved as a string. */
public class EditTextPreference extends DialogPreference {
    private EditText mEditText;
    private String mText;
    private boolean mTextSet;

    public EditTextPreference(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        // the element's own attributes (inputType, hint, singleLine...) go on the text box, as Android does
        mEditText = attrs != null ? new EditText(context, attrs) : new EditText(context);
        mEditText.setId(PrefAttrs.id("edit"));
        mEditText.setEnabled(true);
    }
    public EditTextPreference(Context context, AttributeSet attrs, int defStyleAttr) { this(context, attrs, defStyleAttr, 0); }
    public EditTextPreference(Context context, AttributeSet attrs) { this(context, attrs, PrefAttrs.attr("editTextPreferenceStyle")); }
    public EditTextPreference(Context context) { this(context, null); }

    public void setText(String text) {
        boolean wasBlocking = shouldDisableDependents();
        mText = text; mTextSet = true;
        persistString(text);
        boolean isBlocking = shouldDisableDependents();
        if (isBlocking != wasBlocking) notifyDependencyChange(isBlocking);
        notifyChanged();
    }
    public String getText() { return mText; }
    @Override protected View onCreateDialogView() {
        View v = super.onCreateDialogView();
        if (v != null) return v;
        Context c = getContext(); float d = c.getResources().getDisplayMetrics().density;
        LinearLayout l = new LinearLayout(c); l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(Math.round(24 * d), Math.round(8 * d), Math.round(24 * d), 0);
        TextView m = new TextView(c); m.setId(PrefAttrs.id("message"));
        l.addView(m, new LinearLayout.LayoutParams(-1, -2));
        return l;
    }
    protected void onBindDialogView(View view) {
        super.onBindDialogView(view);
        EditText edit = mEditText;
        edit.setText(getText());
        ViewParent old = edit.getParent();
        if (old != view) {
            if (old != null) ((ViewGroup) old).removeView(edit);
            onAddEditTextToDialogView(view, edit);
        }
    }
    protected void showDialog(Bundle state) { super.showDialog(state); mEditText.requestFocus(); }
    protected void onAddEditTextToDialogView(View dialogView, EditText editText) {
        View container = dialogView.findViewById(PrefAttrs.id("edittext_container"));
        ViewGroup g = container instanceof ViewGroup ? (ViewGroup) container : dialogView instanceof ViewGroup ? (ViewGroup) dialogView : null;
        if (g != null) g.addView(editText, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }
    protected void onDialogClosed(boolean positiveResult) {
        super.onDialogClosed(positiveResult);
        if (positiveResult) { String value = mEditText.getText().toString(); if (callChangeListener(value)) setText(value); }
    }
    protected Object onGetDefaultValue(TypedArray a, int index) { return a.getString(index); }
    protected void onSetInitialValue(boolean restore, Object defaultValue) { setText(restore ? getPersistedString(mText) : (String) defaultValue); }
    public boolean shouldDisableDependents() { return TextUtils.isEmpty(mText) || super.shouldDisableDependents(); }
    public EditText getEditText() { return mEditText; }
    protected Parcelable onSaveInstanceState() {
        Parcelable sup = super.onSaveInstanceState();
        if (isPersistent()) return sup;
        SavedState s = new SavedState(sup); s.text = getText(); return s;
    }
    protected void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof SavedState)) { super.onRestoreInstanceState(state); return; }
        SavedState s = (SavedState) state; super.onRestoreInstanceState(s.getSuperState()); setText(s.text);
    }
    static class SavedState extends BaseSavedState { String text; SavedState(Parcelable sup) { super(sup); } }
}
