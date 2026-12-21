package android.view.inputmethod;

import android.view.View;
import lab.droid.Droid;

public final class InputMethodManager {
    public static final int SHOW_IMPLICIT = 1, SHOW_FORCED = 2, HIDE_IMPLICIT_ONLY = 1, HIDE_NOT_ALWAYS = 2, RESULT_UNCHANGED_SHOWN = 0, RESULT_UNCHANGED_HIDDEN = 1, RESULT_SHOWN = 2, RESULT_HIDDEN = 3;
    public boolean showSoftInput(View v, int flags) { if (v != null) { v.requestFocus(); lab.droid.TextInput.show(v); } return true; }
    public boolean showSoftInput(View v, int flags, android.os.ResultReceiver r) { return showSoftInput(v, flags); }
    public boolean hideSoftInputFromWindow(android.os.IBinder token, int flags) { lab.droid.TextInput.hide(); Droid.be.hideKeyboard(); return true; }
    public boolean hideSoftInputFromWindow(android.os.IBinder token, int flags, android.os.ResultReceiver r) { return hideSoftInputFromWindow(token, flags); }
    public void toggleSoftInput(int show, int hide) { if (lab.droid.TextInput.current() != null) hideSoftInputFromWindow(null, 0); else lab.droid.TextInput.show(null); }
    public void toggleSoftInputFromWindow(android.os.IBinder t, int s, int h) {}
    public boolean isActive() { return true; }
    public boolean isActive(View v) { return v != null && (v.isFocused() || (lab.droid.TextInput.current() != null && lab.droid.TextInput.current().view == v)); }
    public boolean isAcceptingText() { return true; }
    public boolean isAcceptingText(View v) { return isActive(v); }
    public void displayCompletions(View v, CompletionInfo[] completions) {}
    public void sendAppPrivateCommand(View v, String action, android.os.Bundle data) {}
    public void hideSoftInputFromInputMethod(android.os.IBinder t, int f) { hideSoftInputFromWindow(t, f); }
    public void showSoftInputFromInputMethod(android.os.IBinder t, int f) { lab.droid.TextInput.show(null); }
    public void restartInput(View v) { lab.droid.TextInput.restart(v); }
    public void updateSelection(View v, int a, int b, int c, int d) {}
    /** iOS's keyboard places itself and its suggestions from the native text field, so these reports are taken and dropped */
    public void updateCursorAnchorInfo(View v, CursorAnchorInfo info) {}
    public void updateExtractedText(View v, int token, ExtractedText text) {}
    public boolean isFullscreenMode() { return false; }
    public void invalidateInput(View v) {}
    /** iPhone has no keyboard picker an app can open: the person picks a keyboard with the globe key */
    public void showInputMethodPicker() { if (lab.droid.Ime.active()) lab.droid.Ime.nextKeyboard(); }
    public void viewClicked(View v) {}
    /** the app's own keyboard is the one keyboard an iPhone app can know about: listed once the person added it in Settings */
    public java.util.List<InputMethodInfo> getEnabledInputMethodList() { java.util.List<InputMethodInfo> l = new java.util.ArrayList<InputMethodInfo>(); InputMethodInfo i = lab.droid.Ime.info(); if (i != null && (lab.droid.Ime.active() || lab.droid.Ime.added())) l.add(i); return l; }
    public java.util.List<InputMethodInfo> getInputMethodList() { java.util.List<InputMethodInfo> l = new java.util.ArrayList<InputMethodInfo>(); InputMethodInfo i = lab.droid.Ime.info(); if (i != null) l.add(i); return l; }
    public java.util.List<InputMethodSubtype> getEnabledInputMethodSubtypeList(InputMethodInfo imi, boolean allowsImplicitlySelectedSubtypes) { return new java.util.ArrayList<InputMethodSubtype>(); }
    public InputMethodSubtype getLastInputMethodSubtype() { return null; }
    public void setAdditionalInputMethodSubtypes(String imiId, InputMethodSubtype[] subtypes) {}
    public void setInputMethod(android.os.IBinder token, String id) {}
    public void setInputMethodAndSubtype(android.os.IBinder token, String id, InputMethodSubtype subtype) {}
    public boolean setCurrentInputMethodSubtype(InputMethodSubtype subtype) { return false; }
    public boolean switchToNextInputMethod(android.os.IBinder token, boolean onlyCurrentIme) { lab.droid.Ime.nextKeyboard(); return lab.droid.Ime.active(); }
    public boolean switchToLastInputMethod(android.os.IBinder token) { return switchToNextInputMethod(token, false); }
    public boolean shouldOfferSwitchingToNextInputMethod(android.os.IBinder token) { return lab.droid.Ime.offersSwitch(); }
    public void showStatusIcon(android.os.IBinder token, String pkg, int iconId) {}
    public void hideStatusIcon(android.os.IBinder token) {}
    public void showInputMethodAndSubtypeEnabler(String imiId) { lab.droid.Extras x = lab.droid.Extras.Holder.extras; if (x != null) x.openSettings(); }
    public InputMethodSubtype getCurrentInputMethodSubtype() { return null; }
    /** keyboards reachable by a shortcut key: the iPhone's keyboard switcher isn't one, so none */
    public java.util.Map<InputMethodInfo, java.util.List<InputMethodSubtype>> getShortcutInputMethodsAndSubtypes() { return new java.util.HashMap<InputMethodInfo, java.util.List<InputMethodSubtype>>(); }
}
