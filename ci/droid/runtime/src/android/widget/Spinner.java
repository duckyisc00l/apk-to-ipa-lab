package android.widget;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.*;
import lab.droid.*;

/** A drop-down: shows the selected item; a tap opens a list to pick from. */
public class Spinner extends AbsSpinner {
    public static final int MODE_DIALOG = 0, MODE_DROPDOWN = 1;
    private CharSequence mPrompt;
    public Spinner(Context c) { this(c, (AttributeSet) null); }
    public Spinner(Context c, int mode) { this(c, null); }
    public Spinner(Context c, AttributeSet a) { this(c, a, 0); }
    public Spinner(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public Spinner(Context c, AttributeSet a, int s, int r) { this(c, a, s, r, MODE_DROPDOWN); }
    public Spinner(Context c, AttributeSet a, int s, int r, int mode) {
        super(c, a, s, r);
        if (a instanceof Attrs) mPrompt = ((Attrs) a).text("prompt");
        setClickable(true);
    }
    @Override public boolean performClick() {
        final SpinnerAdapter ad = getAdapter();
        if (ad == null || ad.getCount() == 0) return false;
        CharSequence[] items = new CharSequence[ad.getCount()];
        for (int i = 0; i < items.length; i++) { Object o = ad.getItem(i); items[i] = o == null ? "" : o.toString(); }
        AlertDialog.Builder b = new AlertDialog.Builder(getContext());
        if (mPrompt != null) b.setTitle(mPrompt);
        b.setSingleChoiceItems(items, getSelectedItemPosition(), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) { setSelection(which); d.dismiss(); }
        });
        b.show();
        return true;
    }
    public void setPrompt(CharSequence p) { mPrompt = p; }
    public void setPromptId(int id) { mPrompt = getContext().getText(id); }
    public CharSequence getPrompt() { return mPrompt; }
    private Drawable mPopupBg; private int mDropW = -2, mDropV, mDropH;
    public void setPopupBackgroundDrawable(Drawable d) { mPopupBg = d; }
    public void setPopupBackgroundResource(int r) { mPopupBg = r == 0 ? null : getContext().getDrawable(r); }
    public Drawable getPopupBackground() { return mPopupBg; }
    public void setDropDownWidth(int w) { mDropW = w; }
    public void setDropDownVerticalOffset(int o) { mDropV = o; }
    public void setDropDownHorizontalOffset(int o) { mDropH = o; }
    public int getDropDownVerticalOffset() { return mDropV; }
    public int getDropDownHorizontalOffset() { return mDropH; }
    public int getDropDownWidth() { return mDropW; }
    public void setGravity(int g) {}
    @Override public void setOnItemClickListener(OnItemClickListener l) { throw new RuntimeException("setOnItemClickListener cannot be used with a spinner."); }
}
