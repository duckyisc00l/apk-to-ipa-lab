package android.preference;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/** A row whose tap opens a dialog (a list to pick from, a text box), as Android's DialogPreference. */
public abstract class DialogPreference extends Preference implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, PreferenceManager.OnActivityDestroyListener {
    private AlertDialog.Builder mBuilder;
    private CharSequence mDialogTitle, mDialogMessage, mPositiveButtonText, mNegativeButtonText;
    private Drawable mDialogIcon;
    private int mDialogLayoutResId;
    private Dialog mDialog;
    private int mWhichButtonClicked;

    public DialogPreference(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        TypedArray a = PrefAttrs.read(context, attrs, defStyleAttr, defStyleRes, "dialogTitle", "dialogMessage", "dialogIcon", "positiveButtonText", "negativeButtonText", "dialogLayout");
        try {
            mDialogTitle = a.getText(0); if (mDialogTitle == null) mDialogTitle = getTitle();
            mDialogMessage = a.getText(1);
            mDialogIcon = a.getDrawable(2);
            mPositiveButtonText = a.getText(3);
            mNegativeButtonText = a.getText(4);
            mDialogLayoutResId = a.getResourceId(5, 0);
        } finally { a.recycle(); }
        if (mPositiveButtonText == null) mPositiveButtonText = PrefAttrs.str("ok", "OK");
        if (mNegativeButtonText == null) mNegativeButtonText = PrefAttrs.str("cancel", "Cancel");
    }
    public DialogPreference(Context context, AttributeSet attrs, int defStyleAttr) { this(context, attrs, defStyleAttr, 0); }
    public DialogPreference(Context context, AttributeSet attrs) { this(context, attrs, PrefAttrs.attr("dialogPreferenceStyle")); }
    public DialogPreference(Context context) { this(context, null); }

    public void setDialogTitle(CharSequence t) { mDialogTitle = t; }
    public void setDialogTitle(int id) { setDialogTitle(getContext().getString(id)); }
    public CharSequence getDialogTitle() { return mDialogTitle; }
    public void setDialogMessage(CharSequence m) { mDialogMessage = m; }
    public void setDialogMessage(int id) { setDialogMessage(getContext().getString(id)); }
    public CharSequence getDialogMessage() { return mDialogMessage; }
    public void setDialogIcon(Drawable d) { mDialogIcon = d; }
    public void setDialogIcon(int id) { mDialogIcon = getContext().getDrawable(id); }
    public Drawable getDialogIcon() { return mDialogIcon; }
    public void setPositiveButtonText(CharSequence t) { mPositiveButtonText = t; }
    public void setPositiveButtonText(int id) { setPositiveButtonText(getContext().getString(id)); }
    public CharSequence getPositiveButtonText() { return mPositiveButtonText; }
    public void setNegativeButtonText(CharSequence t) { mNegativeButtonText = t; }
    public void setNegativeButtonText(int id) { setNegativeButtonText(getContext().getString(id)); }
    public CharSequence getNegativeButtonText() { return mNegativeButtonText; }
    public void setDialogLayoutResource(int id) { mDialogLayoutResId = id; }
    public int getDialogLayoutResource() { return mDialogLayoutResId; }

    protected void onPrepareDialogBuilder(AlertDialog.Builder builder) {}
    protected void onClick() { if (mDialog != null && mDialog.isShowing()) return; showDialog(null); }
    protected void showDialog(Bundle state) {
        Context c = getContext();
        mWhichButtonClicked = DialogInterface.BUTTON_NEGATIVE;
        mBuilder = new AlertDialog.Builder(c).setTitle(mDialogTitle).setIcon(mDialogIcon)
            .setPositiveButton(mPositiveButtonText, this).setNegativeButton(mNegativeButtonText, this);
        View content = onCreateDialogView();
        if (content != null) { onBindDialogView(content); mBuilder.setView(content); }
        else mBuilder.setMessage(mDialogMessage);
        onPrepareDialogBuilder(mBuilder);
        PreferenceManager pm = getPreferenceManager();
        if (pm != null) pm.registerOnActivityDestroyListener(this);
        Dialog d = mDialog = mBuilder.create();
        if (state != null) d.onRestoreInstanceState(state);
        d.setOnDismissListener(this);
        d.show();
    }
    protected View onCreateDialogView() {
        if (mDialogLayoutResId == 0) return null;
        return LayoutInflater.from(getContext()).inflate(mDialogLayoutResId, null);
    }
    protected void onBindDialogView(View view) {
        View m = view.findViewById(PrefAttrs.id("message"));
        if (m instanceof TextView) {
            CharSequence msg = getDialogMessage();
            ((TextView) m).setText(msg);
            m.setVisibility(TextUtils.isEmpty(msg) ? View.GONE : View.VISIBLE);
        }
    }
    public void onClick(DialogInterface dialog, int which) { mWhichButtonClicked = which; }
    public void onDismiss(DialogInterface dialog) {
        PreferenceManager pm = getPreferenceManager();
        if (pm != null) pm.unregisterOnActivityDestroyListener(this);
        mDialog = null;
        onDialogClosed(mWhichButtonClicked == DialogInterface.BUTTON_POSITIVE);
    }
    protected void onDialogClosed(boolean positiveResult) {}
    public Dialog getDialog() { return mDialog; }
    public void onActivityDestroy() { if (mDialog != null && mDialog.isShowing()) mDialog.dismiss(); }

    protected Parcelable onSaveInstanceState() {
        Parcelable sup = super.onSaveInstanceState();
        if (mDialog == null || !mDialog.isShowing()) return sup;
        SavedState s = new SavedState(sup); s.isDialogShowing = true; s.dialogBundle = mDialog.onSaveInstanceState(); return s;
    }
    protected void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof SavedState)) { super.onRestoreInstanceState(state); return; }
        SavedState s = (SavedState) state; super.onRestoreInstanceState(s.getSuperState());
        if (s.isDialogShowing) showDialog(s.dialogBundle);
    }
    static class SavedState extends BaseSavedState { boolean isDialogShowing; Bundle dialogBundle; SavedState(Parcelable sup) { super(sup); } }
}
