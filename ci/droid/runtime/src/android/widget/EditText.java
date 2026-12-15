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
    @Override protected boolean lab$focus() { lab$requestKeyboard(); nv().focusField(); return true; }
    void lab$requestKeyboard() { Droid.log("droid: focus " + this); }
    @Override public boolean onCheckIsTextEditor() { return true; }

    // ---- keys sent to the field (a hardware keyboard, or an app's own key pad dispatching DEL and digits) ----
    private int[] lab$sel() { int a = getSelectionStart(), b = getSelectionEnd(); return new int[] { Math.max(0, Math.min(a, b)), Math.max(0, Math.max(a, b)) }; }
    private void lab$put(CharSequence s) {
        int[] r = lab$sel(); Editable t = getText(); int hi = Math.min(r[1], t.length()), lo = Math.min(r[0], hi);
        t.replace(lo, hi, s); setSelection(Math.min(lo + s.length(), getText().length()));
    }
    @Override public boolean onKeyDown(int code, android.view.KeyEvent e) {
        if (!isEnabled()) return super.onKeyDown(code, e);
        Editable t = getText(); int[] r = lab$sel();
        switch (code) {
            case android.view.KeyEvent.KEYCODE_DEL:
                if (r[0] != r[1]) { t.delete(r[0], Math.min(r[1], t.length())); setSelection(r[0]); }
                else if (r[0] > 0 && r[0] <= t.length()) { int n = r[0] > 1 && Character.isLowSurrogate(t.charAt(r[0] - 1)) ? 2 : 1; t.delete(r[0] - n, r[0]); setSelection(r[0] - n); }
                return true;
            case android.view.KeyEvent.KEYCODE_FORWARD_DEL:
                if (r[0] != r[1]) { t.delete(r[0], Math.min(r[1], t.length())); setSelection(r[0]); }
                else if (r[0] < t.length()) { t.delete(r[0], r[0] + 1); setSelection(r[0]); }
                return true;
            case android.view.KeyEvent.KEYCODE_DPAD_LEFT: if (r[0] > 0) setSelection(r[0] - 1); return true;
            case android.view.KeyEvent.KEYCODE_DPAD_RIGHT: if (r[1] < t.length()) setSelection(r[1] + 1); return true;
            case android.view.KeyEvent.KEYCODE_MOVE_HOME: setSelection(0); return true;
            case android.view.KeyEvent.KEYCODE_MOVE_END: setSelection(t.length()); return true;
            case android.view.KeyEvent.KEYCODE_ENTER: case android.view.KeyEvent.KEYCODE_NUMPAD_ENTER:
                if ((getInputType() & 0x20000) != 0) { lab$put("\n"); return true; }
                return true;   // a one-line field acts on the key's release, as Android
        }
        int ch = e.getUnicodeChar();
        if (ch != 0 && ch != '\n') { lab$put(String.valueOf((char) ch)); return true; }
        return super.onKeyDown(code, e);
    }
    @Override public boolean onKeyUp(int code, android.view.KeyEvent e) {
        if ((code == android.view.KeyEvent.KEYCODE_ENTER || code == android.view.KeyEvent.KEYCODE_NUMPAD_ENTER) && isEnabled() && (getInputType() & 0x20000) == 0) {
            lab$editorAction(android.view.inputmethod.EditorInfo.IME_NULL, e); return true;
        }
        return super.onKeyUp(code, e);
    }
    @Override public boolean onKeyMultiple(int code, int count, android.view.KeyEvent e) {
        if (code == android.view.KeyEvent.KEYCODE_UNKNOWN && e.getCharacters() != null && isEnabled()) { lab$put(e.getCharacters()); return true; }
        return super.onKeyMultiple(code, count, e);
    }
}
