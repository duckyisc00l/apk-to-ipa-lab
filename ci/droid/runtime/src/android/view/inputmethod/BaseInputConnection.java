package android.view.inputmethod;

import android.os.Bundle;
import android.text.Editable;
import android.text.NoCopySpan;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;

/** As Android: a keyboard connection over an Editable. A "full editor" edits its own Editable (getEditable);
 *  otherwise the typed text is turned into key presses sent to the view, which is how terminals and games
 *  take typing. Composing text is marked with a span, as on Android. */
public class BaseInputConnection implements InputConnection {
    private static final class Composing implements NoCopySpan {}
    static final Object COMPOSING = new Composing();
    protected final InputMethodManager mIMM;
    final View mTargetView; final boolean mFullEditor;
    private Editable mEditable; private KeyCharacterMap mKeyCharacterMap;
    private int mBatch;

    BaseInputConnection(InputMethodManager imm, boolean fullEditor) { mIMM = imm; mTargetView = null; mFullEditor = fullEditor; }
    public BaseInputConnection(View targetView, boolean fullEditor) {
        mIMM = targetView == null ? new InputMethodManager() : (InputMethodManager) targetView.getContext().getSystemService(android.content.Context.INPUT_METHOD_SERVICE);
        mTargetView = targetView; mFullEditor = fullEditor;
    }

    public static final void removeComposingSpans(Spannable text) {
        text.removeSpan(COMPOSING);
        for (Object o : text.getSpans(0, text.length(), Object.class)) if ((text.getSpanFlags(o) & Spanned.SPAN_COMPOSING) != 0) text.removeSpan(o);
    }
    public static void setComposingSpans(Spannable text) { setComposingSpans(text, 0, text.length()); }
    public static void setComposingSpans(Spannable text, int start, int end) {
        for (Object o : text.getSpans(start, end, Object.class)) {
            if (o == COMPOSING) { text.removeSpan(o); continue; }
            int f = text.getSpanFlags(o);
            if ((f & (Spanned.SPAN_COMPOSING | Spanned.SPAN_POINT_MARK_MASK)) != (Spanned.SPAN_COMPOSING | Spanned.SPAN_EXCLUSIVE_EXCLUSIVE))
                text.setSpan(o, text.getSpanStart(o), text.getSpanEnd(o), (f & ~Spanned.SPAN_POINT_MARK_MASK) | Spanned.SPAN_COMPOSING | Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        text.setSpan(COMPOSING, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE | Spanned.SPAN_COMPOSING);
    }
    public static int getComposingSpanStart(Spannable text) { return text.getSpanStart(COMPOSING); }
    public static int getComposingSpanEnd(Spannable text) { return text.getSpanEnd(COMPOSING); }

    /** the text being edited; a view that isn't a full editor gets a scratch one whose text becomes key presses */
    public Editable getEditable() {
        if (mEditable == null) { mEditable = Editable.Factory.getInstance().newEditable(""); Selection.setSelection(mEditable, 0); }
        return mEditable;
    }
    public boolean beginBatchEdit() { return false; }
    public boolean endBatchEdit() { return false; }
    public void endComposingRegionEditInternal() {}
    public void closeConnection() { finishComposingText(); }
    public boolean clearMetaKeyStates(int states) { return false; }
    public boolean commitCompletion(CompletionInfo text) { return false; }
    public boolean commitCorrection(CorrectionInfo info) { return false; }
    public boolean commitText(CharSequence text, int newCursorPosition) { replaceText(text, newCursorPosition, false); sendCurrentText(); return true; }

    private int[] sel(Editable c) {
        int a = Selection.getSelectionStart(c), b = Selection.getSelectionEnd(c);
        if (a < 0) a = b = c.length();
        if (a > b) { int t = a; a = b; b = t; }
        return new int[] { a, b };
    }
    public boolean deleteSurroundingText(int beforeLength, int afterLength) {
        Editable c = getEditable(); if (c == null) return false;
        beginBatchEdit();
        int[] s = sel(c); int a = s[0], b = s[1];
        int ca = getComposingSpanStart(c), cb = getComposingSpanEnd(c);
        if (cb < ca) { int t = ca; ca = cb; cb = t; }
        if (ca != -1 && cb != -1) { if (ca < a) a = ca; if (cb > b) b = cb; }
        int deleted = 0;
        if (beforeLength > 0) { int start = Math.max(0, a - beforeLength); c.delete(start, a); deleted = a - start; }
        if (afterLength > 0) { b -= deleted; int end = Math.min(c.length(), b + afterLength); c.delete(b, end); }
        endBatchEdit();
        return true;
    }
    public boolean deleteSurroundingTextInCodePoints(int beforeLength, int afterLength) {
        Editable c = getEditable(); if (c == null) return false;
        int[] s = sel(c);
        int before = 0, i = s[0];
        for (int n = 0; n < beforeLength && i > 0; n++) { int k = Character.isLowSurrogate(c.charAt(i - 1)) && i > 1 && Character.isHighSurrogate(c.charAt(i - 2)) ? 2 : 1; i -= k; before += k; }
        int after = 0, j = s[1];
        for (int n = 0; n < afterLength && j < c.length(); n++) { int k = Character.isHighSurrogate(c.charAt(j)) && j + 1 < c.length() && Character.isLowSurrogate(c.charAt(j + 1)) ? 2 : 1; j += k; after += k; }
        return deleteSurroundingText(before, after);
    }
    public boolean finishComposingText() {
        Editable c = getEditable();
        if (c != null) { beginBatchEdit(); removeComposingSpans(c); sendCurrentText(); endBatchEdit(); }
        return true;
    }
    public int getCursorCapsMode(int reqModes) {
        if (mFullEditor) return 0;   // as Android: a scratch editable says nothing about the real text
        Editable c = getEditable(); if (c == null) return 0;
        int[] s = sel(c);
        return TextUtils.getCapsMode(c, s[0], reqModes);
    }
    public ExtractedText getExtractedText(ExtractedTextRequest request, int flags) { return null; }
    public CharSequence getTextBeforeCursor(int length, int flags) {
        Editable c = getEditable(); if (c == null) return null;
        int[] s = sel(c); int a = s[0];
        if (length > a) length = a;
        return (flags & GET_TEXT_WITH_STYLES) != 0 ? c.subSequence(a - length, a) : TextUtils.substring(c, a - length, a);
    }
    public CharSequence getSelectedText(int flags) {
        Editable c = getEditable(); if (c == null) return null;
        int[] s = sel(c);
        if (s[0] == s[1]) return null;
        return (flags & GET_TEXT_WITH_STYLES) != 0 ? c.subSequence(s[0], s[1]) : TextUtils.substring(c, s[0], s[1]);
    }
    public CharSequence getTextAfterCursor(int length, int flags) {
        Editable c = getEditable(); if (c == null) return null;
        int[] s = sel(c); int b = s[1];
        if (length > c.length() - b) length = c.length() - b;
        return (flags & GET_TEXT_WITH_STYLES) != 0 ? c.subSequence(b, b + length) : TextUtils.substring(c, b, b + length);
    }
    /** as Android: an editor action is an Enter press and release marked as coming from the keyboard's action key */
    public boolean performEditorAction(int actionCode) {
        long now = android.os.SystemClock.uptimeMillis();
        sendKeyEvent(new KeyEvent(now, now, KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_ENTER, 0, 0, KeyCharacterMap.VIRTUAL_KEYBOARD, 0, KeyEvent.FLAG_SOFT_KEYBOARD | KeyEvent.FLAG_EDITOR_ACTION));
        sendKeyEvent(new KeyEvent(android.os.SystemClock.uptimeMillis(), now, KeyEvent.ACTION_UP, KeyEvent.KEYCODE_ENTER, 0, 0, KeyCharacterMap.VIRTUAL_KEYBOARD, 0, KeyEvent.FLAG_SOFT_KEYBOARD | KeyEvent.FLAG_EDITOR_ACTION));
        return true;
    }
    public boolean performContextMenuAction(int id) { return false; }
    public boolean performPrivateCommand(String action, Bundle data) { return false; }
    public boolean requestCursorUpdates(int cursorUpdateMode) { return false; }
    public android.os.Handler getHandler() { return null; }
    public boolean setComposingText(CharSequence text, int newCursorPosition) { replaceText(text, newCursorPosition, true); return true; }
    public boolean setComposingRegion(int start, int end) {
        Editable c = getEditable(); if (c == null) return true;
        beginBatchEdit(); removeComposingSpans(c);
        int a = Math.max(0, Math.min(start, end)), b = Math.min(c.length(), Math.max(start, end));
        if (a != b) setComposingSpans(c, a, b);
        sendCurrentText(); endBatchEdit();
        return true;
    }
    public boolean setSelection(int start, int end) {
        Editable c = getEditable(); if (c == null) return false;
        int len = c.length();
        if (start > len || end > len || start < 0 || end < 0) return true;
        Selection.setSelection(c, start, end);
        return true;
    }
    /** as Android: the key goes to the window the target view is in, as if typed on a hardware keyboard */
    public boolean sendKeyEvent(KeyEvent event) {
        if (mTargetView == null) return false;
        android.content.Context ctx = mTargetView.getContext();
        for (int i = 0; i < 10 && ctx instanceof android.content.ContextWrapper && !(ctx instanceof android.app.Activity); i++) ctx = ((android.content.ContextWrapper) ctx).getBaseContext();
        if (ctx instanceof android.app.Activity && mTargetView.getRootView() == ((android.app.Activity) ctx).getWindow().getDecorView()) ((android.app.Activity) ctx).dispatchKeyEvent(event);
        else mTargetView.getRootView().dispatchKeyEvent(event);
        return false;
    }
    public boolean reportFullscreenMode(boolean enabled) { return true; }
    public boolean commitContent(InputContentInfo inputContentInfo, int flags, Bundle opts) { return false; }

    /** not a full editor: what the keyboard typed into the scratch text becomes key presses, then the scratch text is emptied */
    private void sendCurrentText() {
        if (mFullEditor) return;
        Editable c = getEditable(); if (c == null) return;
        int n = c.length(); if (n == 0) return;
        if (n == 1) {
            if (mKeyCharacterMap == null) mKeyCharacterMap = KeyCharacterMap.load(KeyCharacterMap.VIRTUAL_KEYBOARD);
            char[] chars = new char[1]; c.getChars(0, 1, chars, 0);
            KeyEvent[] events = mKeyCharacterMap.getEvents(chars);
            if (events != null) { for (KeyEvent e : events) sendKeyEvent(e); c.clear(); return; }
        }
        sendKeyEvent(new KeyEvent(android.os.SystemClock.uptimeMillis(), c.toString(), KeyCharacterMap.VIRTUAL_KEYBOARD, 0));
        c.clear();
    }
    private void replaceText(CharSequence text, int newCursorPosition, boolean composing) {
        Editable c = getEditable(); if (c == null) return;
        beginBatchEdit();
        int a = getComposingSpanStart(c), b = getComposingSpanEnd(c);
        if (b < a) { int t = a; a = b; b = t; }
        if (a != -1 && b != -1) removeComposingSpans(c);
        else { int[] s = sel(c); a = s[0]; b = s[1]; }
        if (composing) {
            Spannable sp;
            if (!(text instanceof Spannable)) { sp = new android.text.SpannableStringBuilder(text); text = sp; } else sp = (Spannable) text;
            setComposingSpans(sp);
        }
        if (newCursorPosition > 0) newCursorPosition += b - 1; else newCursorPosition += a;
        if (newCursorPosition < 0) newCursorPosition = 0;
        if (newCursorPosition > c.length()) newCursorPosition = c.length();
        Selection.setSelection(c, newCursorPosition);   // as Android: placed first, then carried along by the change
        c.replace(a, b, text);
        endBatchEdit();
    }
}
