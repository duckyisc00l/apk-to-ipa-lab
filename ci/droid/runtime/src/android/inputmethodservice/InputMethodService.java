package android.inputmethodservice;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Region;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.*;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import lab.droid.Droid;
import lab.droid.Ime;

/**
 * A keyboard app's input method. On iPhone it runs inside the app's keyboard extension: its input view (and candidates
 * view, above it) fill the keyboard area, and its InputConnection types into the field the person is using (lab.droid.Ime).
 * There is no fullscreen extract mode: an iPhone keyboard always sits under the app it types into.
 */
public class InputMethodService extends AbstractInputMethodService {
    public static final int BACK_DISPOSITION_DEFAULT = 0, BACK_DISPOSITION_WILL_NOT_DISMISS = 1, BACK_DISPOSITION_WILL_DISMISS = 2, BACK_DISPOSITION_ADJUST_NOTHING = 3;
    public static final int IME_ACTIVE = 1, IME_VISIBLE = 2, IME_INVISIBLE = 4, IME_VISIBLE_IMPERCEPTIBLE = 8;

    public static final class Insets {
        public static final int TOUCHABLE_INSETS_FRAME = 0, TOUCHABLE_INSETS_CONTENT = 1, TOUCHABLE_INSETS_VISIBLE = 2, TOUCHABLE_INSETS_REGION = 3;
        public int contentTopInsets, visibleTopInsets, touchableInsets;
        public final Region touchableRegion = new Region();
    }

    // made when the extension starts the keyboard (Ime.start), not in a constructor: the runtime's resources come first
    LinearLayout lab$root; FrameLayout lab$candidates, lab$input; Dialog lab$window;
    View lab$inputView, lab$candidatesView, lab$extractView;
    EditorInfo lab$info; InputConnection lab$conn; boolean lab$started, lab$viewStarted, lab$shown, lab$candidatesShown, lab$extractShown;
    int lab$backDisposition;
    private final InputBinding lab$binding = new InputBinding(null, null, 0, 0);

    /** Ime.start: the window and its two areas, then the app's own views */
    /** Android's keyboard window (input_method.xml): parentPanel { fullscreenArea { extractArea, candidatesArea }, inputArea },
     *  as the content of the window getWindow() gives, so keyboards that look these areas up by id find them */
    public final void lab$build() {
        lab$window = new Dialog(this);
        android.view.Window w = lab$window.getWindow();
        w.setCallback(null);   // touches go to the keyboard's views, not to a dialog
        w.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        lab$root = new LinearLayout(this); lab$root.setOrientation(LinearLayout.VERTICAL);
        LinearLayout full = new LinearLayout(this); full.setOrientation(LinearLayout.VERTICAL);
        FrameLayout extract = new FrameLayout(this); extract.setId(0x0102001c); extract.setVisibility(View.GONE);
        lab$candidates = new FrameLayout(this); lab$candidates.setId(0x0102001d); lab$candidates.setVisibility(View.GONE);
        lab$input = new FrameLayout(this); lab$input.setId(0x0102001e);
        full.addView(extract, new LinearLayout.LayoutParams(-1, -2));
        full.addView(lab$candidates, new LinearLayout.LayoutParams(-1, -2));
        lab$root.addView(full, new LinearLayout.LayoutParams(-1, -2));
        lab$root.addView(lab$input, new LinearLayout.LayoutParams(-1, -2));
        w.setContentView(lab$root, new ViewGroup.LayoutParams(-1, -2));
        onInitializeInterface();
        lab$makeViews();
    }
    private void lab$makeViews() {
        View c = onCreateCandidatesView(); if (c != null) setCandidatesView(c);
        View v = onCreateInputView(); if (v != null) setInputView(v);
        lab$root.lab$copyKeyedTags(lab$window.getWindow().getDecorView());
    }
    /** what the keyboard area shows (the window's decor, which holds the keyboard's panels) */
    public final View lab$windowView() { return lab$window.getWindow().getDecorView(); }
    /** the panels themselves: their height is the keyboard's */
    public final View lab$root() { return lab$root; }

    public InputMethodService() { super(); }
    @Override public AbstractInputMethodImpl onCreateInputMethodInterface() { return new InputMethodImpl(); }
    @Override public AbstractInputMethodSessionImpl onCreateInputMethodSessionInterface() { return new InputMethodSessionImpl(); }
    public class InputMethodImpl extends AbstractInputMethodImpl {}
    public class InputMethodSessionImpl extends AbstractInputMethodSessionImpl {}

    @Override public void onCreate() { super.onCreate(); }
    @Override public void onDestroy() { super.onDestroy(); }
    public void onInitializeInterface() {}
    @Override public void onConfigurationChanged(Configuration c) {
        super.onConfigurationChanged(c);
        // as Android, a new configuration remakes the keyboard's views
        if (lab$root == null) return;
        boolean was = lab$viewStarted;
        if (was) onFinishInputView(false);
        onInitializeInterface();
        lab$makeViews();
        if (was && lab$info != null) onStartInputView(lab$info, false);
    }

    public Dialog getWindow() { return lab$window; }
    public LayoutInflater getLayoutInflater() { return LayoutInflater.from(this); }
    public int getMaxWidth() { return Droid.be.screenWidth(); }
    public InputBinding getCurrentInputBinding() { return lab$binding; }
    public InputConnection getCurrentInputConnection() { return lab$conn; }
    public final boolean getCurrentInputStarted() { return lab$started; }
    public EditorInfo getCurrentInputEditorInfo() { return lab$info; }
    public final void lab$setInput(EditorInfo info, InputConnection ic) { lab$info = info; lab$conn = ic; lab$started = info != null; }
    public final void lab$setViewStarted(boolean b) { lab$viewStarted = b; }

    // ---- the views ----
    public View onCreateInputView() { return null; }
    public View onCreateCandidatesView() { return null; }
    public View onCreateExtractTextView() { return null; }
    public void setInputView(View view) {
        lab$inputView = view; lab$input.removeAllViews();
        if (view != null) { if (view.getParent() != null) ((ViewGroup) view.getParent()).removeView(view); lab$input.addView(view, new FrameLayout.LayoutParams(-1, -2)); }
        Droid.requestLayout();
    }
    public void setCandidatesView(View view) {
        lab$candidatesView = view; lab$candidates.removeAllViews();
        if (view != null) { if (view.getParent() != null) ((ViewGroup) view.getParent()).removeView(view); lab$candidates.addView(view, new FrameLayout.LayoutParams(-1, -2)); }
        Droid.requestLayout();
    }
    public void setExtractView(View view) { lab$extractView = view; }
    public void setCandidatesViewShown(boolean shown) {
        lab$candidatesShown = shown && lab$candidatesView != null;
        lab$candidates.setVisibility(lab$candidatesShown ? View.VISIBLE : getCandidatesHiddenVisibility());
        Droid.requestLayout();
    }
    public int getCandidatesHiddenVisibility() { return View.GONE; }
    public void setExtractViewShown(boolean shown) { lab$extractShown = shown; }
    public boolean isExtractViewShown() { return false; }
    public boolean isInputViewShown() { return lab$shown && lab$viewStarted; }
    public boolean isShowInputRequested() { return lab$shown; }
    public final void lab$setShown(boolean s) { if (s == lab$shown) return; lab$shown = s; if (s) onWindowShown(); else onWindowHidden(); }
    public void updateInputViewShown() { if (lab$input != null) lab$input.setVisibility(onEvaluateInputViewShown() ? View.VISIBLE : View.GONE); }
    public boolean onEvaluateInputViewShown() { return true; }
    public boolean onEvaluateFullscreenMode() { return false; }
    public boolean isFullscreenMode() { return false; }
    public void updateFullscreenMode() {}
    public void onConfigureWindow(android.view.Window win, boolean isFullscreen, boolean isCandidatesOnly) {}
    public void onComputeInsets(Insets outInsets) {
        outInsets.contentTopInsets = outInsets.visibleTopInsets = 0;
        outInsets.touchableInsets = Insets.TOUCHABLE_INSETS_VISIBLE;
    }
    public void onUpdateExtractingVisibility(EditorInfo ei) { setExtractViewShown(false); }
    public void onUpdateExtractingViews(EditorInfo ei) {}
    public void onExtractedTextClicked() {}
    public void onExtractedCursorMovement(int dx, int dy) {}
    public boolean onExtractTextContextMenuItem(int id) { return false; }
    public void onWindowShown() {}
    public void onWindowHidden() {}
    public boolean onShowInputRequested(int flags, boolean configChange) { return true; }
    public void showWindow(boolean showInput) { lab$setShown(true); }
    public void hideWindow() { lab$setShown(false); }
    public void requestHideSelf(int flags) { Ime.hide(); }
    public final void requestShowSelf(int flags) {}
    public void setBackDisposition(int d) { lab$backDisposition = d; }
    public int getBackDisposition() { return lab$backDisposition; }
    public void enableHardwareAcceleration() {}
    public final boolean isUiContext() { return true; }

    // ---- the field ----
    public void onBindInput() {}
    public void onUnbindInput() {}
    public void onStartInput(EditorInfo attribute, boolean restarting) {}
    public void onStartInputView(EditorInfo info, boolean restarting) {}
    public void onFinishInputView(boolean finishingInput) {}
    public void onFinishInput() {}
    public void onFinishCandidatesView(boolean finishingInput) {}
    public void onUpdateSelection(int oldSelStart, int oldSelEnd, int newSelStart, int newSelEnd, int candidatesStart, int candidatesEnd) {}
    public void onViewClicked(boolean focusChanged) {}
    @Deprecated public void onUpdateCursor(android.graphics.Rect newCursor) {}
    public void onUpdateCursorAnchorInfo(CursorAnchorInfo info) {}
    public void onUpdateExtractedText(int token, ExtractedText text) {}
    public void onDisplayCompletions(CompletionInfo[] completions) {}
    public void onCurrentInputMethodSubtypeChanged(InputMethodSubtype newSubtype) {}
    public void onUpdateEditorToolType(int toolType) {}
    public void onPrepareStylusHandwriting() {}
    public boolean onStartStylusHandwriting() { return false; }
    public void onFinishStylusHandwriting() {}

    // ---- sending ----
    public void sendDownUpKeyEvents(int keyEventCode) {
        InputConnection ic = getCurrentInputConnection(); if (ic == null) return;
        long t = android.os.SystemClock.uptimeMillis();
        ic.sendKeyEvent(new KeyEvent(t, t, KeyEvent.ACTION_DOWN, keyEventCode, 0, 0, -1, 0, KeyEvent.FLAG_SOFT_KEYBOARD | KeyEvent.FLAG_KEEP_TOUCH_MODE));
        ic.sendKeyEvent(new KeyEvent(t, t, KeyEvent.ACTION_UP, keyEventCode, 0, 0, -1, 0, KeyEvent.FLAG_SOFT_KEYBOARD | KeyEvent.FLAG_KEEP_TOUCH_MODE));
    }
    public boolean sendDefaultEditorAction(boolean fromEnterKey) {
        EditorInfo ei = getCurrentInputEditorInfo(); InputConnection ic = getCurrentInputConnection();
        if (ei == null || ic == null) return false;
        if (fromEnterKey && (ei.imeOptions & EditorInfo.IME_FLAG_NO_ENTER_ACTION) != 0) return false;
        int a = ei.imeOptions & EditorInfo.IME_MASK_ACTION;
        if (a == EditorInfo.IME_ACTION_NONE) return false;
        ic.performEditorAction(a); return true;
    }
    public void sendKeyChar(char c) {
        InputConnection ic = getCurrentInputConnection(); if (ic == null) return;
        if (c == '\n') { if (!sendDefaultEditorAction(true)) sendDownUpKeyEvents(KeyEvent.KEYCODE_ENTER); return; }
        if (c >= '0' && c <= '9') { sendDownUpKeyEvents(c - '0' + KeyEvent.KEYCODE_0); return; }
        ic.commitText(String.valueOf(c), 1);
    }
    public CharSequence getTextForImeAction(int imeOptions) {
        switch (imeOptions & EditorInfo.IME_MASK_ACTION) {
            case EditorInfo.IME_ACTION_NONE: return null;
            case EditorInfo.IME_ACTION_GO: return "Go";
            case EditorInfo.IME_ACTION_SEARCH: return "Search";
            case EditorInfo.IME_ACTION_SEND: return "Send";
            case EditorInfo.IME_ACTION_NEXT: return "Next";
            case EditorInfo.IME_ACTION_DONE: return "Done";
            case EditorInfo.IME_ACTION_PREVIOUS: return "Previous";
            default: return "Enter";
        }
    }

    // ---- switching keyboards: iPhone's globe key ----
    public final boolean switchToNextInputMethod(boolean onlyCurrentIme) { Ime.nextKeyboard(); return true; }
    public final boolean switchToPreviousInputMethod() { Ime.nextKeyboard(); return true; }
    public final boolean shouldOfferSwitchingToNextInputMethod() { return Ime.offersSwitch(); }
    public final void switchInputMethod(String id) { Ime.nextKeyboard(); }
    public final void switchInputMethod(String id, InputMethodSubtype subtype) { Ime.nextKeyboard(); }

    // ---- keys from a hardware keyboard reach the field directly on iPhone ----
    @Override public boolean onKeyDown(int keyCode, KeyEvent event) { return false; }
    @Override public boolean onKeyUp(int keyCode, KeyEvent event) { return false; }
    @Override public boolean onKeyLongPress(int keyCode, KeyEvent event) { return false; }
    @Override public boolean onKeyMultiple(int keyCode, int count, KeyEvent event) { return false; }
    public void onAppPrivateCommand(String action, Bundle data) {}
}
