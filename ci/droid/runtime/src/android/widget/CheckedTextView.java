package android.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import lab.droid.*;

/** A list row with a tick on the right when checked. */
public class CheckedTextView extends TextView implements Checkable {
    private boolean mChecked;
    private CharSequence mBase = "";
    public CheckedTextView(Context c) { this(c, null); }
    public CheckedTextView(Context c, AttributeSet a) { this(c, a, 0); }
    public CheckedTextView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public CheckedTextView(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); if (a instanceof Attrs) mChecked = ((Attrs) a).bool("checked", false); mBase = super.getText(); lab$show(); }
    @Override public void setText(CharSequence text, BufferType type) { mBase = text == null ? "" : text; super.setText(lab$decorated(), type); }
    private CharSequence lab$decorated() { return mChecked ? mBase + "  ✓" : mBase; }
    private void lab$show() { super.setText(lab$decorated(), BufferType.NORMAL); }
    @Override public CharSequence getText() { return mBase; }
    public boolean isChecked() { return mChecked; }
    public void setChecked(boolean c) { if (mChecked == c) return; mChecked = c; lab$show(); refreshDrawableState(); }
    public void toggle() { setChecked(!mChecked); }
    public void setCheckMarkDrawable(int r) {}
    public void setCheckMarkDrawable(Drawable d) {}
    public Drawable getCheckMarkDrawable() { return null; }
    private android.content.res.ColorStateList mCheckTint; private android.graphics.PorterDuff.Mode mCheckTintMode;
    public void setCheckMarkTintList(android.content.res.ColorStateList t) { mCheckTint = t; }
    public android.content.res.ColorStateList getCheckMarkTintList() { return mCheckTint; }
    public void setCheckMarkTintMode(android.graphics.PorterDuff.Mode m) { mCheckTintMode = m; }
    public android.graphics.PorterDuff.Mode getCheckMarkTintMode() { return mCheckTintMode; }
}
