package lab.droid;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/**
 * The keyboard for views that take typing through their own InputConnection, as an Android keyboard app would
 * drive them: Compose text fields, terminals, games and other hand-drawn editors. (An EditText is a native UIKit
 * field and never comes here.) The platform's keyboard calls insert, deleteBackward and the return key; this
 * turns them into commitText, deleteSurroundingText, sendKeyEvent and performEditorAction the way Android's own
 * keyboard does, so the app sees what it would on a phone.
 */
public final class TextInput {
    private static TextInput current;
    /** the view the app last pointed the keyboard at (InputMethodManager.restartInput / showSoftInput) */
    private static View served;

    public final View view;
    public final EditorInfo info = new EditorInfo();
    private InputConnection ic;

    private TextInput(View v) { view = v; }

    /** a view the native backend types into itself (EditText's UIKit field) needs none of this */
    static boolean nativeField(View v) { return v instanceof android.widget.TextView; }

    public static void serve(View v) { if (v != null && !nativeField(v)) served = v; }

    /** InputMethodManager.showSoftInput, WindowInsetsController.show(ime): bring up the keyboard for v, or for the
     *  view the app last served or focused when v is null */
    public static void show(View v) {
        if (v == null) v = served != null && served.isAttachedToWindow() ? served : Droid.focused;
        if (v == null || nativeField(v) || !v.onCheckIsTextEditor()) return;
        served = v;
        if (current != null && current.view == v && current.ic != null) { Droid.be.startTextInput(current); return; }
        start(v);
    }
    /** InputMethodManager.restartInput: the editor changed (another field, new keyboard kind): connect again */
    public static void restart(View v) {
        if (v == null || nativeField(v)) return;
        served = v;
        if (current != null && current.view == v) start(v);
    }
    public static void hide() {
        TextInput t = current; current = null;
        if (t == null) return;
        Droid.be.stopTextInput(t);
        t.close();
    }
    public static TextInput current() { return current; }

    private static void start(View v) {
        TextInput old = current;
        TextInput t = new TextInput(v);
        t.info.packageName = v.getContext() != null ? v.getContext().getPackageName() : null;
        t.info.fieldId = v.getId();
        try { t.ic = v.onCreateInputConnection(t.info); }
        catch (Throwable e) { Droid.log("keyboard: the app's text connection failed: " + e); t.ic = null; }
        if (old != null && old != t) old.close();
        if (t.ic == null) { current = null; if (old != null) Droid.be.stopTextInput(old); return; }
        current = t;
        Droid.be.startTextInput(t);
    }
    private void close() {
        if (ic == null) return;
        final InputConnection c = ic; ic = null;
        Droid.guard("closeConnection", new Runnable() { public void run() { c.closeConnection(); } });
    }
    public boolean active() { return current == this && ic != null; }

    // ---- what the keyboard asks: keyboard kind and whether there is text to delete ----
    public int inputType() { return info.inputType; }
    public int imeOptions() { return info.imeOptions; }
    public boolean nullType() { return (info.inputType & 0xF) == 0; }
    public boolean hasText() {
        if (!active()) return false;
        try { CharSequence b = ic.getTextBeforeCursor(1, 0), a = ic.getTextAfterCursor(1, 0); return nullType() || (b != null && b.length() > 0) || (a != null && a.length() > 0); }
        catch (Throwable e) { return true; }
    }

    // ---- what the keyboard does ----
    /** a key or a run of text from the keyboard; "\n" is the return key, as iOS sends it */
    public void insert(final String s) {
        if (!active() || s == null || s.isEmpty()) return;
        if (s.equals("\n")) { pressReturn(); return; }
        Droid.guard("commitText", new Runnable() { public void run() {
            if (nullType()) { sendKeys(s); return; }
            ic.beginBatchEdit();
            try { ic.commitText(s, 1); } finally { ic.endBatchEdit(); }
        } });
    }
    /** as Android's keyboard: a selection or a field with no text model gets the Delete key, otherwise the
     *  character before the cursor (both halves of an emoji) is deleted through the connection */
    public void deleteBackward() {
        if (!active()) return;
        Droid.guard("deleteSurroundingText", new Runnable() { public void run() {
            CharSequence sel = nullType() ? null : ic.getSelectedText(0);
            if (nullType() || (sel != null && sel.length() > 0)) { key(KeyEvent.KEYCODE_DEL); return; }
            CharSequence b = ic.getTextBeforeCursor(2, 0);
            if (b == null) { key(KeyEvent.KEYCODE_DEL); return; }
            if (b.length() == 0) { key(KeyEvent.KEYCODE_DEL); return; }   // nothing before the cursor: the app may want the key (joining lines, chips)
            int n = b.length() == 2 && Character.isLowSurrogate(b.charAt(1)) && Character.isHighSurrogate(b.charAt(0)) ? 2 : 1;
            ic.deleteSurroundingText(n, 0);
        } });
    }
    /** as Android's keyboard: the field's action (Search, Send, Done...) when it has one, otherwise a new line,
     *  or an Enter press for a field with no text model */
    public void pressReturn() {
        if (!active()) return;
        Droid.guard("performEditorAction", new Runnable() { public void run() {
            int action = info.imeOptions & EditorInfo.IME_MASK_ACTION;
            boolean noEnterAction = (info.imeOptions & EditorInfo.IME_FLAG_NO_ENTER_ACTION) != 0;
            if (nullType()) key(KeyEvent.KEYCODE_ENTER);
            else if (!noEnterAction && action != EditorInfo.IME_ACTION_UNSPECIFIED && action != EditorInfo.IME_ACTION_NONE) ic.performEditorAction(action);
            else ic.commitText("\n", 1);
        } });
    }
    /** the kind of return key to show: one of EditorInfo's IME_ACTION_ values, or 0 for a plain return */
    public int returnAction() {
        int action = info.imeOptions & EditorInfo.IME_MASK_ACTION;
        if ((info.imeOptions & EditorInfo.IME_FLAG_NO_ENTER_ACTION) != 0 || action == EditorInfo.IME_ACTION_NONE) return 0;
        return action;
    }
    private void key(int code) {
        long now = android.os.SystemClock.uptimeMillis();
        ic.sendKeyEvent(new KeyEvent(now, now, KeyEvent.ACTION_DOWN, code, 0, 0, -1, 0, KeyEvent.FLAG_SOFT_KEYBOARD));
        ic.sendKeyEvent(new KeyEvent(android.os.SystemClock.uptimeMillis(), now, KeyEvent.ACTION_UP, code, 0, 0, -1, 0, KeyEvent.FLAG_SOFT_KEYBOARD));
    }
    private void sendKeys(String s) {
        android.view.KeyEvent[] ev = android.view.KeyCharacterMap.load(-1).getEvents(s.toCharArray());
        if (ev != null) { for (KeyEvent e : ev) ic.sendKeyEvent(e); return; }
        ic.commitText(s, 1);   // a character no key types: as Android, the text itself
    }
}
