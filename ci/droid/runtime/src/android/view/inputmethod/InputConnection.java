package android.view.inputmethod;

import android.os.Bundle;
import android.view.KeyEvent;

/** Android's link between a keyboard and the text box it types into. The runtime's keyboard (lab.droid.TextInput)
 *  talks to apps' own connections through this: Compose text fields, terminals and other hand-drawn editors.
 *  The methods Android added after 7.0 are default methods, as on Android. */
public interface InputConnection {
    int GET_TEXT_WITH_STYLES = 1, GET_EXTRACTED_TEXT_MONITOR = 1;
    int CURSOR_UPDATE_IMMEDIATE = 1, CURSOR_UPDATE_MONITOR = 2, CURSOR_UPDATE_FILTER_EDITOR_BOUNDS = 4, CURSOR_UPDATE_FILTER_CHARACTER_BOUNDS = 8,
        CURSOR_UPDATE_FILTER_INSERTION_MARKER = 16, CURSOR_UPDATE_FILTER_VISIBLE_LINE_BOUNDS = 32, CURSOR_UPDATE_FILTER_TEXT_APPEARANCE = 64;
    int INPUT_CONTENT_GRANT_READ_URI_PERMISSION = 1;
    int HANDWRITING_GESTURE_RESULT_UNKNOWN = 0, HANDWRITING_GESTURE_RESULT_SUCCESS = 1, HANDWRITING_GESTURE_RESULT_UNSUPPORTED = 2,
        HANDWRITING_GESTURE_RESULT_FAILED = 3, HANDWRITING_GESTURE_RESULT_CANCELLED = 4, HANDWRITING_GESTURE_RESULT_FALLBACK = 5;

    CharSequence getTextBeforeCursor(int n, int flags);
    CharSequence getTextAfterCursor(int n, int flags);
    CharSequence getSelectedText(int flags);
    default SurroundingText getSurroundingText(int beforeLength, int afterLength, int flags) {
        CharSequence before = getTextBeforeCursor(beforeLength, flags);
        if (before == null) return null;
        CharSequence after = getTextAfterCursor(afterLength, flags);
        if (after == null) return null;
        CharSequence sel = getSelectedText(flags);
        if (sel == null) sel = "";
        CharSequence all = new StringBuilder().append(before).append(sel).append(after);
        return new SurroundingText(all, before.length(), before.length() + sel.length(), -1);
    }
    int getCursorCapsMode(int reqModes);
    ExtractedText getExtractedText(ExtractedTextRequest request, int flags);
    boolean deleteSurroundingText(int beforeLength, int afterLength);
    boolean deleteSurroundingTextInCodePoints(int beforeLength, int afterLength);
    boolean setComposingText(CharSequence text, int newCursorPosition);
    default boolean setComposingText(CharSequence text, int newCursorPosition, TextAttribute a) { return setComposingText(text, newCursorPosition); }
    boolean setComposingRegion(int start, int end);
    default boolean setComposingRegion(int start, int end, TextAttribute a) { return setComposingRegion(start, end); }
    boolean finishComposingText();
    boolean commitText(CharSequence text, int newCursorPosition);
    default boolean commitText(CharSequence text, int newCursorPosition, TextAttribute a) { return commitText(text, newCursorPosition); }
    boolean commitCompletion(CompletionInfo text);
    boolean commitCorrection(CorrectionInfo correctionInfo);
    boolean setSelection(int start, int end);
    boolean performEditorAction(int editorAction);
    boolean performContextMenuAction(int id);
    boolean beginBatchEdit();
    boolean endBatchEdit();
    boolean sendKeyEvent(KeyEvent event);
    boolean clearMetaKeyStates(int states);
    boolean reportFullscreenMode(boolean enabled);
    default boolean performSpellCheck() { return false; }
    boolean performPrivateCommand(String action, Bundle data);
    default boolean setImeConsumesInput(boolean imeConsumesInput) { return false; }
    boolean requestCursorUpdates(int cursorUpdateMode);
    default boolean requestCursorUpdates(int cursorUpdateMode, int cursorUpdateFilter) { return requestCursorUpdates(cursorUpdateMode | cursorUpdateFilter); }
    android.os.Handler getHandler();
    void closeConnection();
    boolean commitContent(InputContentInfo inputContentInfo, int flags, Bundle opts);
    default boolean replaceText(int start, int end, CharSequence text, int newCursorPosition, TextAttribute a) {
        beginBatchEdit(); finishComposingText(); setSelection(start, end); commitText(text, newCursorPosition, a); endBatchEdit(); return true;
    }
}
