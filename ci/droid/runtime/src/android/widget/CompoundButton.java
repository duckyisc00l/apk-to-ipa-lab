package android.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import lab.droid.*;

/** A checkable button: CheckBox, Switch, RadioButton, ToggleButton. A native switch/checkbox draws the box; the text sits beside it. */
public abstract class CompoundButton extends Button implements Checkable {
    public interface OnCheckedChangeListener { void onCheckedChanged(CompoundButton b, boolean isChecked); }
    private boolean mChecked, mBroadcasting;
    private OnCheckedChangeListener mListener, mInternal;

    public CompoundButton(Context c) { this(c, null); }
    public CompoundButton(Context c, AttributeSet a) { this(c, a, 0); }
    public CompoundButton(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public CompoundButton(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (a instanceof Attrs) mChecked = ((Attrs) a).bool("checked", false);
        setBackground(a instanceof Attrs && ((Attrs) a).has("background") ? getBackground() : null);
        setTextColor(a instanceof Attrs && ((Attrs) a).has("textColor") ? getCurrentTextColor() : 0xDE000000);
    }
    @Override protected void lab$defaults() {
        float d = Droid.res.density();
        setPadding(Math.round(4 * d), Math.round(8 * d), Math.round(4 * d), Math.round(8 * d));
        setMinimumHeight(Math.round(48 * d));
        setGravity(android.view.Gravity.CENTER_VERTICAL | android.view.Gravity.START);
        setClickable(true);
    }
    @Override protected float lab$defaultSizeSp() { return 14; }
    @Override protected void lab$initNative(NView n) {
        super.lab$initNative(n);
        n.setChecked(mChecked);
        n.setTint(Droid.accent());
        n.setOnChange(new Runnable() { public void run() { final boolean c = nv().isChecked(); Droid.guard("onCheckedChanged", new Runnable() { public void run() { lab$userSet(c); performClick(); } }); } });
    }
    /** the user flipped the native control */
    protected void lab$userSet(boolean c) { setChecked(c); }
    /** the native box takes this much room before the text */
    protected int lab$boxWidth() { return Math.round(40 * Droid.res.density()); }
    @Override public int getPaddingLeft() { return super.getPaddingLeft() + lab$boxWidth(); }
    @Override protected void onMeasure(int w, int h) {
        super.onMeasure(w, h);
        if (getText().length() == 0 && MeasureSpec.getMode(w) != MeasureSpec.EXACTLY)
            setMeasuredDimension(Math.max(lab$boxWidth() + super.getPaddingLeft() + getPaddingRight(), getMinimumWidth() > 0 ? lab$boxWidth() + super.getPaddingLeft() : 0), getMeasuredHeight());
    }

    public boolean isChecked() { return mChecked; }
    public void setChecked(boolean checked) {
        if (mChecked == checked) return;
        mChecked = checked;
        if (lab$hasNative() && nv().isChecked() != checked) nv().setChecked(checked);
        refreshDrawableState();
        if (mBroadcasting) return;
        mBroadcasting = true;
        if (mListener != null) mListener.onCheckedChanged(this, checked);
        if (mInternal != null) mInternal.onCheckedChanged(this, checked);
        mBroadcasting = false;
    }
    public void toggle() { setChecked(!mChecked); }
    @Override public boolean performClick() { return super.performClick(); }
    public void setOnCheckedChangeListener(OnCheckedChangeListener l) { mListener = l; }
    void lab$setInternalListener(OnCheckedChangeListener l) { mInternal = l; }
    public void setButtonDrawable(int resId) {}
    public void setButtonDrawable(Drawable d) {}
    public Drawable getButtonDrawable() { return null; }
    private ColorStateList mButtonTint; private android.graphics.PorterDuff.Mode mButtonTintMode;
    /** the native check box / switch takes one accent colour: the tint's colour for the checked state */
    public void setButtonTintList(ColorStateList t) { mButtonTint = t; if (t != null) nv().setTint(t.getColorForState(new int[] { 16842910, 16842912 }, t.getDefaultColor())); }
    public ColorStateList getButtonTintList() { return mButtonTint; }
    public void setButtonTintMode(android.graphics.PorterDuff.Mode m) { mButtonTintMode = m; }
    public android.graphics.PorterDuff.Mode getButtonTintMode() { return mButtonTintMode; }
    public void setButtonTintBlendMode(android.graphics.BlendMode m) {}
    @Override public int[] getDrawableState() { int[] s = super.getDrawableState(); if (!mChecked) return s; int[] r = java.util.Arrays.copyOf(s, s.length + 1); r[s.length] = 16842912; return r; }
}
