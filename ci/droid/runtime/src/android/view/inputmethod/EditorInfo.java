package android.view.inputmethod;

public class EditorInfo implements android.text.InputType {
    public static final int IME_MASK_ACTION = 255, IME_ACTION_UNSPECIFIED = 0, IME_ACTION_NONE = 1, IME_ACTION_GO = 2, IME_ACTION_SEARCH = 3, IME_ACTION_SEND = 4,
            IME_ACTION_NEXT = 5, IME_ACTION_DONE = 6, IME_ACTION_PREVIOUS = 7, IME_FLAG_NO_EXTRACT_UI = 0x10000000, IME_FLAG_NO_FULLSCREEN = 0x2000000,
            IME_FLAG_NO_ENTER_ACTION = 0x40000000, IME_FLAG_NAVIGATE_NEXT = 0x8000000, IME_FLAG_NO_PERSONALIZED_LEARNING = 0x1000000, IME_NULL = 0;
    public int inputType, imeOptions, actionId, initialSelStart = -1, initialSelEnd = -1, initialCapsMode, fieldId;
    public CharSequence actionLabel, hintText, label;
    public String packageName, privateImeOptions, fieldName;
    public android.os.Bundle extras;
    // the text around the cursor an input method may read (iPhone keyboards ask the field itself)
    private CharSequence mSurrounding; private int mSurroundingOffset;
    public void setInitialSurroundingText(CharSequence t) { setInitialSurroundingSubText(t, 0); }
    public void setInitialSurroundingSubText(CharSequence t, int offset) { mSurrounding = t; mSurroundingOffset = offset; }
    public SurroundingText getInitialSurroundingText(int beforeLength, int afterLength, int flags) {
        if (mSurrounding == null || initialSelStart < 0 || initialSelEnd < initialSelStart) return null;
        int a = Math.max(0, initialSelStart - mSurroundingOffset), b = Math.min(mSurrounding.length(), initialSelEnd - mSurroundingOffset);
        int s = Math.max(0, a - beforeLength), e = Math.min(mSurrounding.length(), b + afterLength);
        return new SurroundingText(mSurrounding.subSequence(s, e), a - s, b - s, s + mSurroundingOffset);
    }
    public android.os.LocaleList hintLocales;
    public CharSequence getInitialTextBeforeCursor(int len, int flags) { if (mSurrounding == null || initialSelStart < 0) return null; int e = Math.min(mSurrounding.length(), Math.max(0, initialSelStart - mSurroundingOffset)); return mSurrounding.subSequence(Math.max(0, e - len), e); }
    public CharSequence getInitialSelectedText(int flags) { if (mSurrounding == null || initialSelStart < 0 || initialSelEnd < initialSelStart) return null; int a = initialSelStart - mSurroundingOffset, b = initialSelEnd - mSurroundingOffset; return a < 0 || b > mSurrounding.length() ? null : mSurrounding.subSequence(a, b); }
    public CharSequence getInitialTextAfterCursor(int len, int flags) { if (mSurrounding == null || initialSelEnd < 0) return null; int s = Math.max(0, Math.min(mSurrounding.length(), initialSelEnd - mSurroundingOffset)); return mSurrounding.subSequence(s, Math.min(mSurrounding.length(), s + len)); }
    // the stylus gestures a text field accepts (iPhone's Scribble handles writing itself): kept and read back
    private java.util.List<Class<?>> lab$hwGestures = new java.util.ArrayList<Class<?>>();
    private java.util.Set<Class<?>> lab$hwPreviews = new java.util.HashSet<Class<?>>();
    public void setSupportedHandwritingGestures(java.util.List<Class<?>> g) { lab$hwGestures = new java.util.ArrayList<Class<?>>(g); }
    public java.util.List<Class<?>> getSupportedHandwritingGestures() { return new java.util.ArrayList<Class<?>>(lab$hwGestures); }
    public void setSupportedHandwritingGesturePreviews(java.util.Set<Class<?>> g) { lab$hwPreviews = new java.util.HashSet<Class<?>>(g); }
    public java.util.Set<Class<?>> getSupportedHandwritingGesturePreviews() { return new java.util.HashSet<Class<?>>(lab$hwPreviews); }
}
