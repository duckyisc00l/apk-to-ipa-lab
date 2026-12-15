package android.view.inputmethod;

import android.os.Bundle;
import android.view.KeyEvent;

/** As Android: passes every call to the connection it wraps (AppCompat and Compose wrap their own connections in one). */
public class InputConnectionWrapper implements InputConnection {
    private InputConnection mTarget; final boolean mMutable;
    public InputConnectionWrapper(InputConnection target, boolean mutable) { mMutable = mutable; mTarget = target; }
    public void setTarget(InputConnection target) {
        if (mTarget != null && !mMutable) throw new SecurityException("not mutable");
        mTarget = target;
    }
    public CharSequence getTextBeforeCursor(int n, int flags) { return mTarget.getTextBeforeCursor(n, flags); }
    public CharSequence getTextAfterCursor(int n, int flags) { return mTarget.getTextAfterCursor(n, flags); }
    public CharSequence getSelectedText(int flags) { return mTarget.getSelectedText(flags); }
    public SurroundingText getSurroundingText(int b, int a, int flags) { return mTarget.getSurroundingText(b, a, flags); }
    public int getCursorCapsMode(int reqModes) { return mTarget.getCursorCapsMode(reqModes); }
    public ExtractedText getExtractedText(ExtractedTextRequest request, int flags) { return mTarget.getExtractedText(request, flags); }
    public boolean deleteSurroundingText(int b, int a) { return mTarget.deleteSurroundingText(b, a); }
    public boolean deleteSurroundingTextInCodePoints(int b, int a) { return mTarget.deleteSurroundingTextInCodePoints(b, a); }
    public boolean setComposingText(CharSequence text, int pos) { return mTarget.setComposingText(text, pos); }
    public boolean setComposingText(CharSequence text, int pos, TextAttribute a) { return mTarget.setComposingText(text, pos, a); }
    public boolean setComposingRegion(int start, int end) { return mTarget.setComposingRegion(start, end); }
    public boolean setComposingRegion(int start, int end, TextAttribute a) { return mTarget.setComposingRegion(start, end, a); }
    public boolean finishComposingText() { return mTarget.finishComposingText(); }
    public boolean commitText(CharSequence text, int pos) { return mTarget.commitText(text, pos); }
    public boolean commitText(CharSequence text, int pos, TextAttribute a) { return mTarget.commitText(text, pos, a); }
    public boolean commitCompletion(CompletionInfo text) { return mTarget.commitCompletion(text); }
    public boolean commitCorrection(CorrectionInfo info) { return mTarget.commitCorrection(info); }
    public boolean setSelection(int start, int end) { return mTarget.setSelection(start, end); }
    public boolean performEditorAction(int action) { return mTarget.performEditorAction(action); }
    public boolean performContextMenuAction(int id) { return mTarget.performContextMenuAction(id); }
    public boolean beginBatchEdit() { return mTarget.beginBatchEdit(); }
    public boolean endBatchEdit() { return mTarget.endBatchEdit(); }
    public boolean sendKeyEvent(KeyEvent event) { return mTarget.sendKeyEvent(event); }
    public boolean clearMetaKeyStates(int states) { return mTarget.clearMetaKeyStates(states); }
    public boolean reportFullscreenMode(boolean enabled) { return mTarget.reportFullscreenMode(enabled); }
    public boolean performSpellCheck() { return mTarget.performSpellCheck(); }
    public boolean performPrivateCommand(String action, Bundle data) { return mTarget.performPrivateCommand(action, data); }
    public boolean setImeConsumesInput(boolean c) { return mTarget.setImeConsumesInput(c); }
    public boolean requestCursorUpdates(int mode) { return mTarget.requestCursorUpdates(mode); }
    public boolean requestCursorUpdates(int mode, int filter) { return mTarget.requestCursorUpdates(mode, filter); }
    public android.os.Handler getHandler() { return mTarget.getHandler(); }
    public void closeConnection() { mTarget.closeConnection(); }
    public boolean commitContent(InputContentInfo info, int flags, Bundle opts) { return mTarget.commitContent(info, flags, opts); }
    public boolean replaceText(int start, int end, CharSequence text, int pos, TextAttribute a) { return mTarget.replaceText(start, end, text, pos, a); }
}
