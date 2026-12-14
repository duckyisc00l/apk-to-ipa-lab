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
            String th = c == null || c.getTheme() == null ? null : c.getTheme().lab$style;
            if (at.has("progressDrawable")) { Drawable d = Drawables.from(at.get("progressDrawable"), th); if (d != null) { d.setCallback(this); mProgressDrawable = d; } }
            if (at.has("indeterminateDrawable")) { Drawable d = Drawables.from(at.get("indeterminateDrawable"), th); if (d != null) { d.setCallback(this); mIndeterminateDrawable = d; } }
        }
        // as Android's themes: a bar always has drawables to read and tint (the bar on screen is still the native one)
        if (mProgressDrawable == null) { mProgressDrawable = lab$defaultProgress(); mProgressDrawable.setCallback(this); }
        if (mIndeterminateDrawable == null) { mIndeterminateDrawable = new android.graphics.drawable.ColorDrawable(Droid.accent()); mIndeterminateDrawable.setCallback(this); }
        // the level only: no invalidate() from the constructor, as on Android. A subclass's invalidate() runs before its
        // own fields and drawables exist (Material's BaseProgressIndicator casts the current drawable to its own
        // IndeterminateDrawable there, which threw ClassCastException in 13 apps in round 6)
        lab$setLevel();
    }
    /** Android's progress_horizontal: background, secondary progress and progress layers, found by android.R.id */
    static Drawable lab$defaultProgress() {
        int accent = Droid.accent();
        android.graphics.drawable.LayerDrawable l = new android.graphics.drawable.LayerDrawable(new Drawable[] {
            new android.graphics.drawable.ColorDrawable((accent & 0x00ffffff) | 0x42000000),
            new android.graphics.drawable.ClipDrawable(new android.graphics.drawable.ColorDrawable((accent & 0x00ffffff) | 0x80000000), android.view.Gravity.START, android.graphics.drawable.ClipDrawable.HORIZONTAL),
            new android.graphics.drawable.ClipDrawable(new android.graphics.drawable.ColorDrawable(accent), android.view.Gravity.START, android.graphics.drawable.ClipDrawable.HORIZONTAL) });
        l.setId(0, 0x01020000 /* android.R.id.background */); l.setId(1, 0x0102000f /* secondaryProgress */); l.setId(2, 0x0102000d /* progress */);
        return l;
    }
    // a bar that draws itself (Material's LinearProgressIndicator, CircularProgressIndicator) draws through its own drawables, as on Android
    @Override protected String lab$kind() { return lab$drawsItself() ? "canvas" : mHorizontal || !mIndeterminate ? "hprogress" : "progress"; }
    @Override protected void lab$initNative(NView n) { super.lab$initNative(n); if (lab$kind().equals("canvas")) return; n.setTint(Droid.accent()); n.setProgress(mIndeterminate ? -1 : mProgress - mMin, mMax - mMin); }
    /** Android's doRefreshProgress: the progress drawable's level is the fraction (0..10000); a self-drawn bar redraws */
    void lab$level() { if (lab$setLevel()) invalidate(); }
    private boolean lab$setLevel() {
        Drawable d = mProgressDrawable;
        if (d == null) return false;
        int range = mMax - mMin;
        int level = range > 0 ? Math.round((mProgress - mMin) * 10000f / range) : 0;
        Drawable p = d instanceof android.graphics.drawable.LayerDrawable ? ((android.graphics.drawable.LayerDrawable) d).findDrawableByLayerId(0x0102000d /* android.R.id.progress */) : null;
        (p != null ? p : d).setLevel(level);
        return true;
    }
    void lab$push() { lab$level(); if (lab$hasNative() && !lab$kind().equals("canvas")) nv().setProgress(mIndeterminate ? -1 : mProgress - mMin, mMax - mMin); }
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
    /** as Android: the redraw is posted, not done now; Material's bars set this drawable in their constructor before the
     *  progress one, and an immediate redraw read the other drawable before it was theirs (ClassCastException, AntennaPod) */
    public void setIndeterminateDrawable(Drawable d) {
        if (d == mIndeterminateDrawable) return;
        if (mIndeterminateDrawable != null) mIndeterminateDrawable.setCallback(null);
        if (d != null) d.setCallback(this);
        mIndeterminateDrawable = d;
        if (mIndeterminate) postInvalidate();
    }
    public void setIndeterminateDrawableTiled(Drawable d) { setIndeterminateDrawable(d); }
    public void setProgressDrawable(Drawable d) {
        if (d == mProgressDrawable) return;
        if (mProgressDrawable != null) mProgressDrawable.setCallback(null);
        if (d != null) d.setCallback(this);
        mProgressDrawable = d;
        if (lab$setLevel() && !mIndeterminate) postInvalidate();
    }
    @Override protected boolean verifyDrawable(Drawable who) { return who == mProgressDrawable || who == mIndeterminateDrawable || super.verifyDrawable(who); }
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
