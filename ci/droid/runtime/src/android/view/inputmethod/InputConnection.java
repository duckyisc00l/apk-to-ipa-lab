package android.view.inputmethod;

public interface InputConnection {
    CharSequence getTextBeforeCursor(int n, int flags);
    CharSequence getTextAfterCursor(int n, int flags);
    boolean commitText(CharSequence text, int newCursorPosition);
    boolean deleteSurroundingText(int before, int after);
    boolean sendKeyEvent(android.view.KeyEvent event);
    boolean finishComposingText();
    boolean setComposingText(CharSequence text, int newCursorPosition);
    boolean performEditorAction(int editorAction);
}
