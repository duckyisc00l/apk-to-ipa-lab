package android.app;

import android.content.Context;
import android.view.Gravity;
import android.widget.*;
import lab.droid.Droid;

public class ProgressDialog extends AlertDialog {
    public static final int STYLE_SPINNER = 0, STYLE_HORIZONTAL = 1;
    private int mStyle, mMax = 100, mProgress;
    private boolean mIndeterminate = true;
    private ProgressBar mBar;
    private TextView mText;
    private CharSequence mMsg;
    public ProgressDialog(Context c) { super(c); }
    public ProgressDialog(Context c, int theme) { super(c, theme); }
    public static ProgressDialog show(Context c, CharSequence title, CharSequence message) { return show(c, title, message, false, false, null); }
    public static ProgressDialog show(Context c, CharSequence title, CharSequence message, boolean ind) { return show(c, title, message, ind, false, null); }
    public static ProgressDialog show(Context c, CharSequence title, CharSequence message, boolean ind, boolean cancelable) { return show(c, title, message, ind, cancelable, null); }
    public static ProgressDialog show(Context c, CharSequence title, CharSequence message, boolean ind, boolean cancelable, OnCancelListener l) {
        ProgressDialog d = new ProgressDialog(c); d.setTitle(title); d.setMessage(message); d.setIndeterminate(ind); d.setCancelable(cancelable); d.setOnCancelListener(l); d.show(); return d;
    }
    @Override void lab$build() {
        float dd = Droid.res.density(); int p = Math.round(24 * dd);
        LinearLayout row = new LinearLayout(getContext()); row.setGravity(Gravity.CENTER_VERTICAL); row.setPadding(p, p, p, p);
        mBar = new ProgressBar(getContext());
        mBar.setIndeterminate(mStyle == STYLE_SPINNER || mIndeterminate); mBar.setMax(mMax); mBar.setProgress(mProgress);
        mText = new TextView(getContext()); mText.setText(mMsg); mText.setTextSize(16); mText.setPadding(Math.round(16 * dd), 0, 0, 0);
        row.addView(mBar, new LinearLayout.LayoutParams(mStyle == STYLE_HORIZONTAL ? 0 : -2, -2, mStyle == STYLE_HORIZONTAL ? 1 : 0));
        row.addView(mText, new LinearLayout.LayoutParams(mStyle == STYLE_HORIZONTAL ? -2 : 0, -2, mStyle == STYLE_HORIZONTAL ? 0 : 1));
        setView(row);
        super.lab$build();
    }
    @Override public void setMessage(CharSequence m) { mMsg = m; if (mText != null) mText.setText(m); }
    public void setProgressStyle(int s) { mStyle = s; }
    public void setMax(int m) { mMax = m; if (mBar != null) mBar.setMax(m); }
    public int getMax() { return mMax; }
    public void setProgress(int p) { mProgress = p; if (mBar != null) mBar.setProgress(p); }
    public int getProgress() { return mProgress; }
    public void incrementProgressBy(int d) { setProgress(mProgress + d); }
    public void setIndeterminate(boolean i) { mIndeterminate = i; if (mBar != null) mBar.setIndeterminate(i); }
    public boolean isIndeterminate() { return mIndeterminate; }
    public void setSecondaryProgress(int p) {}
    public void setProgressNumberFormat(String f) {}
    public void setProgressPercentFormat(java.text.NumberFormat f) {}
    public void setIndeterminateDrawable(android.graphics.drawable.Drawable d) {}
    public void setProgressDrawable(android.graphics.drawable.Drawable d) {}
}
