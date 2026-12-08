package android.widget;

import android.content.Context;
import android.text.*;
import android.util.AttributeSet;
import lab.droid.Droid;

public class EditText extends TextView {
    public EditText(Context c) { this(c, null); }
    public EditText(Context c, AttributeSet a) { this(c, a, 0); }
    public EditText(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public EditText(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); }
    @Override protected void lab$defaults() {
        float d = Droid.res.density();
        setPadding(Math.round(4 * d), Math.round(12 * d), Math.round(4 * d), Math.round(12 * d));
        setMinimumHeight(Math.round(48 * d));
        setFocusable(true);
    }
    @Override protected float lab$defaultSizeSp() { return 18; }
    @Override protected String lab$kind() { return "edit"; }
    @Override protected CharSequence lab$wrap(CharSequence t) {
        if (t instanceof Editable) return t;
        SpannableStringBuilder b = new SpannableStringBuilder(t == null ? "" : t);
        b.lab$owner = this;
        return b;
    }
    @Override protected void lab$initNative(lab.droid.NView n) {
        super.lab$initNative(n);
        n.setOnChange(new Runnable() { public void run() {
            final String s = nv().getText();
            if (s == null || s.equals(mText.toString())) return;
            Droid.guard("onTextChanged", new Runnable() { public void run() { lab$nativeChanged(s); } });
        }});
    }
    @Override public Editable getText() { return (Editable) mText; }
    public void setSelection(int start, int stop) { CharSequence t = getText(); if (t instanceof android.text.Spannable) android.text.Selection.setSelection((android.text.Spannable) t, start, stop); }
    public void setSelection(int index) { setSelection(index, index); }
    public void selectAll() { setSelection(0, getText().length()); }
    public void extendSelection(int index) { CharSequence t = getText(); if (t instanceof android.text.Spannable) android.text.Selection.extendSelection((android.text.Spannable) t, index); }
    @Override protected boolean lab$focus() { nv().setEnabled(true); lab$requestKeyboard(); return true; }
    void lab$requestKeyboard() { Droid.log("droid: focus " + this); }
    @Override public boolean onCheckIsTextEditor() { return true; }
}
