package android.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import lab.droid.*;

public class ProgressBar extends View {
    int mProgress, mMax = 100, mMin, mSecondary;
    boolean mIndeterminate, mHorizontal;

    public ProgressBar(Context c) { this(c, null); }
    public ProgressBar(Context c, AttributeSet a) { this(c, a, 0); }
    public ProgressBar(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public ProgressBar(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        mIndeterminate = true;
        if (a == null && lab$defAttrs != null) a = lab$defAttrs;
        if (a instanceof Attrs) {
            Attrs at = (Attrs) a;
            String style = at.map.get("style");
            mHorizontal = style != null && style.toLowerCase().contains("horizontal");
            if (mHorizontal) mIndeterminate = false;
            if (at.has("indeterminate")) mIndeterminate = at.bool("indeterminate", mIndeterminate);
            mMax = at.integer("max", 100); mProgress = at.integer("progress", 0); mMin = at.integer("min", 0);
        }
    }
    @Override protected String lab$kind() { return mHorizontal || !mIndeterminate ? "hprogress" : "progress"; }
    @Override protected void lab$initNative(NView n) { super.lab$initNative(n);  n.setTint(Droid.accent());n.setProgress(mIndeterminate ? -1 : mProgress - mMin, mMax - mMin); }
    void lab$push() { if (lab$hasNative()) nv().setProgress(mIndeterminate ? -1 : mProgress - mMin, mMax - mMin); }
    public synchronized void setProgress(int p) { mProgress = Math.max(mMin, Math.min(mMax, p)); Droid.runOnMain(new Runnable() { public void run() { lab$push(); } }); }
    public void setProgress(int p, boolean animate) { setProgress(p); }
    public synchronized int getProgress() { return mIndeterminate ? 0 : mProgress; }
    public synchronized void setMax(int m) { mMax = m; if (mProgress > m) mProgress = m; lab$push(); }
    public synchronized int getMax() { return mMax; }
    public synchronized void setMin(int m) { mMin = m; lab$push(); }
    public synchronized int getMin() { return mMin; }
    public synchronized void setSecondaryProgress(int p) { mSecondary = p; }
    public synchronized int getSecondaryProgress() { return mSecondary; }
    public final synchronized void incrementProgressBy(int d) { setProgress(mProgress + d); }
    public final synchronized void incrementSecondaryProgressBy(int d) { mSecondary += d; }
    public synchronized void setIndeterminate(boolean i) { mIndeterminate = i; lab$push(); }
    public synchronized boolean isIndeterminate() { return mIndeterminate; }
    // kept as set (custom indicators such as Material's draw through them); the bar itself is the native one
    private Drawable mProgressDrawable, mIndeterminateDrawable;
    private ColorStateList mProgressTint, mIndeterminateTint;
    public void setIndeterminateDrawable(Drawable d) { mIndeterminateDrawable = d; }
    public void setIndeterminateDrawableTiled(Drawable d) { setIndeterminateDrawable(d); }
    public void setProgressDrawable(Drawable d) { mProgressDrawable = d; }
    public void setProgressDrawableTiled(Drawable d) { setProgressDrawable(d); }
    public Drawable getProgressDrawable() { return mProgressDrawable; }
    public Drawable getIndeterminateDrawable() { return mIndeterminateDrawable; }
    public Drawable getCurrentDrawable() { return mIndeterminate ? mIndeterminateDrawable : mProgressDrawable; }
    public void setProgressTintList(ColorStateList t) { mProgressTint = t; if (t != null && lab$hasNative()) nv().setTint(t.getDefaultColor()); }
    public ColorStateList getProgressTintList() { return mProgressTint; }
    public void setIndeterminateTintList(ColorStateList t) { mIndeterminateTint = t; if (t != null && lab$hasNative()) nv().setTint(t.getDefaultColor()); }
    public ColorStateList getIndeterminateTintList() { return mIndeterminateTint; }
    public void setProgressBackgroundTintList(ColorStateList t) {}
    public void setSecondaryProgressTintList(ColorStateList t) {}
    @Override protected void onMeasure(int w, int h) {
        float d = Droid.res.density();
        int dw = Math.round((lab$kind().equals("progress") ? 48 : 160) * d), dh = Math.round((lab$kind().equals("progress") ? 48 : 16) * d);
        setMeasuredDimension(resolveSize(dw + getPaddingLeft() + getPaddingRight(), w), resolveSize(dh + getPaddingTop() + getPaddingBottom(), h));
    }
}
