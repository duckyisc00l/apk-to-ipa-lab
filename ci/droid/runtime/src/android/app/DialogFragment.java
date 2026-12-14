package android.app;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.*;

/** The old framework DialogFragment: a Fragment that shows its view (or its own Dialog) in a Dialog. */
public class DialogFragment extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public static final int STYLE_NORMAL = 0, STYLE_NO_TITLE = 1, STYLE_NO_FRAME = 2, STYLE_NO_INPUT = 3;
    int mStyle, mTheme; boolean mCancelable = true, mShowsDialog = true, mDismissed;
    Dialog mDialog;
    public DialogFragment() {}
    public void setStyle(int style, int theme) { mStyle = style; mTheme = theme; }
    public void show(FragmentManager fm, String tag) { mDismissed = false; fm.beginTransaction().add(this, tag).commit(); }
    public int show(FragmentTransaction ft, String tag) { mDismissed = false; ft.add(this, tag); return ft.commit(); }
    public void dismiss() { dismissInternal(); }
    public void dismissAllowingStateLoss() { dismissInternal(); }
    void dismissInternal() {
        if (mDismissed) return; mDismissed = true;
        if (mDialog != null) { mDialog.setOnDismissListener(null); mDialog.dismiss(); }
        FragmentManager fm = getFragmentManager();
        if (fm != null && isAdded()) fm.beginTransaction().remove(this).commit();
    }
    public Dialog getDialog() { return mDialog; }
    public int getTheme() { return mTheme; }
    public void setCancelable(boolean c) { mCancelable = c; if (mDialog != null) mDialog.setCancelable(c); }
    public boolean isCancelable() { return mCancelable; }
    public void setShowsDialog(boolean s) { mShowsDialog = s; }
    public boolean getShowsDialog() { return mShowsDialog; }
    public Dialog onCreateDialog(Bundle b) { return new Dialog(getActivity(), getTheme()); }
    public void onCancel(DialogInterface d) {}
    public void onDismiss(DialogInterface d) { if (!mDismissed) dismissInternal(); }
    @Override public LayoutInflater getLayoutInflater() {
        if (!mShowsDialog || getActivity() == null) return super.getLayoutInflater();
        if (mDialog == null) makeDialog();
        return mDialog.getLayoutInflater();
    }
    void makeDialog() {
        mDialog = onCreateDialog(getArguments());
        if (mStyle == STYLE_NO_TITLE || mStyle == STYLE_NO_FRAME || mStyle == STYLE_NO_INPUT) mDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        mDialog.setCancelable(mCancelable);
        mDialog.setOnCancelListener(this);
        mDialog.setOnDismissListener(this);
    }
    @Override public void onActivityCreated(Bundle b) {
        super.onActivityCreated(b);
        if (!mShowsDialog) return;
        if (mDialog == null) makeDialog();
        View v = getView();
        if (v != null) { if (v.getParent() instanceof ViewGroup) ((ViewGroup) v.getParent()).removeView(v); mDialog.setContentView(v); }
        mDialog.setOwnerActivity(getActivity());
    }
    @Override public void onStart() { super.onStart(); if (mDialog != null && !mDismissed) mDialog.show(); }
    @Override public void onStop() { super.onStop(); if (mDialog != null) mDialog.hide(); }
    @Override public void onDestroyView() { super.onDestroyView(); if (mDialog != null) { mDialog.setOnDismissListener(null); mDialog.dismiss(); mDialog = null; } }
}
