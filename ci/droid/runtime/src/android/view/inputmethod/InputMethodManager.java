package android.view.inputmethod;

import android.view.View;
import lab.droid.Droid;

public final class InputMethodManager {
    public static final int SHOW_IMPLICIT = 1, SHOW_FORCED = 2, HIDE_IMPLICIT_ONLY = 1, HIDE_NOT_ALWAYS = 2, RESULT_UNCHANGED_SHOWN = 0, RESULT_UNCHANGED_HIDDEN = 1, RESULT_SHOWN = 2, RESULT_HIDDEN = 3;
    public boolean showSoftInput(View v, int flags) { if (v != null) v.requestFocus(); return true; }
    public boolean showSoftInput(View v, int flags, android.os.ResultReceiver r) { return showSoftInput(v, flags); }
    public boolean hideSoftInputFromWindow(android.os.IBinder token, int flags) { Droid.be.hideKeyboard(); return true; }
    public boolean hideSoftInputFromWindow(android.os.IBinder token, int flags, android.os.ResultReceiver r) { return hideSoftInputFromWindow(token, flags); }
    public void toggleSoftInput(int show, int hide) {}
    public void toggleSoftInputFromWindow(android.os.IBinder t, int s, int h) {}
    public boolean isActive() { return true; }
    public boolean isActive(View v) { return v != null && v.isFocused(); }
    public boolean isAcceptingText() { return true; }
    public void restartInput(View v) {}
    public void updateSelection(View v, int a, int b, int c, int d) {}
    /** iOS's keyboard places itself and its suggestions from the native text field, so these reports are taken and dropped */
    public void updateCursorAnchorInfo(View v, CursorAnchorInfo info) {}
    public void updateExtractedText(View v, int token, ExtractedText text) {}
    public boolean isFullscreenMode() { return false; }
    public void invalidateInput(View v) {}
    public void showInputMethodPicker() {}
    public void viewClicked(View v) {}
    public java.util.List<InputMethodInfo> getEnabledInputMethodList() { return new java.util.ArrayList<InputMethodInfo>(); }
    public java.util.List<InputMethodInfo> getInputMethodList() { return new java.util.ArrayList<InputMethodInfo>(); }
    public InputMethodSubtype getCurrentInputMethodSubtype() { return null; }
    public static final class InputMethodInfo {}
}
