package com.google.androidgamesdk.gametextinput;

/* JADX INFO: loaded from: classes.dex */
public class InputConnection extends android.view.inputmethod.BaseInputConnection implements android.view.View.OnKeyListener {
    private static final int MAX_LENGTH_FOR_SINGLE_LINE_EDIT_TEXT = 5000;
    private static final java.lang.String TAG = "gti.InputConnection";
    private static final int[] notInsertedKeyCodes = {23, 20, 19, 21, 22, 269, 268, 268, 270, 96, 97, 99, 100, androidx.core.location.LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, androidx.core.location.LocationRequestCompat.QUALITY_LOW_POWER, 103, 105, 106, 107, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 110, 130, androidx.constraintlayout.core.motion.utils.TypedValues.TYPE_TARGET, 98, 67, 112, 114, 59, 60, 4, 24, 25, 164, 57, 58, 113, 131, 140, 141, 142, 132, 133, 134, 135, 136, 137, 138, 139, 124, 122, 123, 92, 93, 0, 84, 85, 86, 87, 88, 89, 90, 126, kotlinx.coroutines.scheduling.WorkQueueKt.MASK, 128, 129, 130, 222, 226, 257, 272, 273, 274, 275};
    private final java.util.BitSet dontInsertChars;
    private final android.view.inputmethod.InputMethodManager imm;
    private com.google.androidgamesdk.gametextinput.Listener listener;
    private final android.text.Editable mEditable;
    private boolean mSoftKeyboardActive;
    private final com.google.androidgamesdk.gametextinput.Settings settings;
    private final android.view.View targetView;

    private class SingeLineFilter implements android.text.InputFilter {
        private SingeLineFilter() {
        }

        @Override // android.text.InputFilter
        public java.lang.CharSequence filter(java.lang.CharSequence charSequence, int i, int i2, android.text.Spanned spanned, int i3, int i4) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(i2 - i);
            boolean z = true;
            for (int i5 = i; i5 < i2; i5++) {
                char cCharAt = charSequence.charAt(i5);
                if (cCharAt == '\n') {
                    z = false;
                } else {
                    sb.append(cCharAt);
                }
            }
            if (z) {
                return null;
            }
            if (!(charSequence instanceof android.text.Spanned)) {
                return sb;
            }
            android.text.SpannableString spannableString = new android.text.SpannableString(sb);
            android.text.TextUtils.copySpansFrom((android.text.Spanned) charSequence, i, sb.length(), null, spannableString, 0);
            return spannableString;
        }
    }

    public InputConnection(android.content.Context context, android.view.View view, com.google.androidgamesdk.gametextinput.Settings settings) {
        super(view, settings.mEditorInfo.inputType != 0);
        android.util.Log.d(TAG, "InputConnection created");
        this.targetView = view;
        this.settings = settings;
        java.lang.Object systemService = context.getSystemService("input_method");
        if (systemService == null) {
            throw new java.lang.RuntimeException("Can't get IMM");
        }
        this.imm = (android.view.inputmethod.InputMethodManager) systemService;
        this.mEditable = new android.text.SpannableStringBuilder();
        this.dontInsertChars = new java.util.BitSet();
        for (int i : notInsertedKeyCodes) {
            this.dontInsertChars.set(i);
        }
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(((android.app.Activity) view.getContext()).getWindow(), false);
        view.setOnKeyListener(this);
        setEditorInfo(settings.mEditorInfo);
    }

    public void restartInput() {
        this.imm.restartInput(this.targetView);
    }

    public final boolean getSoftKeyboardActive() {
        return this.mSoftKeyboardActive;
    }

    public final void setSoftKeyboardActive(boolean z, int i) {
        if (z) {
            this.targetView.setFocusableInTouchMode(true);
            this.targetView.requestFocus();
            this.imm.showSoftInput(this.targetView, i);
            return;
        }
        this.imm.hideSoftInputFromWindow(this.targetView.getWindowToken(), i);
    }

    public final android.view.inputmethod.EditorInfo getEditorInfo() {
        return this.settings.mEditorInfo;
    }

    public final void setEditorInfo(android.view.inputmethod.EditorInfo editorInfo) {
        this.settings.mEditorInfo = editorInfo;
        if ((this.settings.mEditorInfo.inputType & 131072) == 0) {
            this.mEditable.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(MAX_LENGTH_FOR_SINGLE_LINE_EDIT_TEXT), new com.google.androidgamesdk.gametextinput.InputConnection.SingeLineFilter()});
        } else {
            this.mEditable.setFilters(new android.text.InputFilter[0]);
        }
    }

    public final void setState(com.google.androidgamesdk.gametextinput.State state) {
        if (state == null) {
            return;
        }
        android.util.Log.d(TAG, "setState: '" + state.text + "', selection=(" + state.selectionStart + "," + state.selectionEnd + "), composing region=(" + state.composingRegionStart + "," + state.composingRegionEnd + ")");
        this.mEditable.clear();
        this.mEditable.insert(0, state.text);
        setSelectionInternal(state.selectionStart, state.selectionEnd);
        setComposingRegionInternal(state.composingRegionStart, state.composingRegionEnd);
        informIMM();
    }

    public final com.google.androidgamesdk.gametextinput.Listener getListener() {
        return this.listener;
    }

    public final com.google.androidgamesdk.gametextinput.InputConnection setListener(com.google.androidgamesdk.gametextinput.Listener listener) {
        this.listener = listener;
        return this;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(android.view.View view, int i, android.view.KeyEvent keyEvent) {
        return processKeyEvent(keyEvent);
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public android.text.Editable getEditable() {
        android.util.Log.d(TAG, "getEditable ");
        return this.mEditable;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean setSelection(int i, int i2) {
        android.util.Log.d(TAG, "setSelection: " + i + ":" + i2);
        setSelectionInternal(i, i2);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean setComposingText(java.lang.CharSequence charSequence, int i) {
        int iMax;
        android.util.Log.d(TAG, java.lang.String.format("setComposingText='%s' newCursorPosition=%d", charSequence, java.lang.Integer.valueOf(i)));
        if (charSequence == null) {
            return false;
        }
        com.google.androidgamesdk.gametextinput.GameTextInput.Pair composingRegion = getComposingRegion();
        if (composingRegion.first == -1) {
            composingRegion = getSelection();
            if (composingRegion.first == -1) {
                composingRegion = new com.google.androidgamesdk.gametextinput.GameTextInput.Pair(0, 0);
            }
        }
        this.mEditable.delete(composingRegion.first, composingRegion.second);
        this.mEditable.insert(composingRegion.first, charSequence);
        setComposingRegion(composingRegion.first, composingRegion.first + charSequence.length());
        com.google.androidgamesdk.gametextinput.GameTextInput.Pair composingRegion2 = getComposingRegion();
        if (i > 0) {
            iMax = java.lang.Math.min((composingRegion2.second + i) - 1, this.mEditable.length());
        } else {
            iMax = java.lang.Math.max(0, composingRegion2.first + i);
        }
        setSelection(iMax, iMax);
        stateUpdated(false);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i, int i2) {
        android.util.Log.d(TAG, "setComposingRegion: " + i + ":" + i2);
        setComposingRegionInternal(i, i2);
        stateUpdated(false);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        android.util.Log.d(TAG, "finishComposingText");
        setComposingRegion(-1, -1);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean commitText(java.lang.CharSequence charSequence, int i) {
        android.util.Log.d(TAG, "Commit: " + charSequence + ", new pos = " + i);
        setComposingText(charSequence, i);
        finishComposingText();
        informIMM();
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i, int i2) {
        int iMax;
        int iMin;
        android.util.Log.d(TAG, "deleteSurroundingText: " + i + ":" + i2);
        com.google.androidgamesdk.gametextinput.GameTextInput.Pair selection = getSelection();
        int iMin2 = java.lang.Math.min(selection.first, selection.second);
        int iMax2 = java.lang.Math.max(selection.first, selection.second);
        if (iMin2 < iMax2) {
            iMax = java.lang.Math.max(0, iMin2);
            iMin = java.lang.Math.min(iMax2, this.mEditable.length());
        } else {
            iMax = java.lang.Math.max(0, iMin2 - i);
            iMin = java.lang.Math.min(iMax2 + i2, this.mEditable.length());
        }
        android.util.Log.d(TAG, java.lang.String.format("deleteSurroundingText: deleting text from %d to %d", java.lang.Integer.valueOf(iMax), java.lang.Integer.valueOf(iMin)));
        this.mEditable.delete(iMax, iMin);
        stateUpdated(false);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        android.util.Log.d(TAG, "deleteSurroundingTextInCodePoints: " + i + ":" + i2);
        boolean zDeleteSurroundingTextInCodePoints = super.deleteSurroundingTextInCodePoints(i, i2);
        stateUpdated(false);
        return zDeleteSurroundingTextInCodePoints;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(android.view.KeyEvent keyEvent) {
        if (this.settings.mForwardKeyEvents && android.os.Build.VERSION.SDK_INT >= 24 && this.settings.mEditorInfo.inputType == 0 && keyEvent != null) {
            this.imm.dispatchKeyEventFromInputMethod(this.targetView, keyEvent);
        }
        return processKeyEvent(keyEvent);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public java.lang.CharSequence getSelectedText(int i) {
        android.util.Log.d(TAG, "getSelectedText: " + i);
        return super.getSelectedText(i);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public java.lang.CharSequence getTextAfterCursor(int i, int i2) {
        android.util.Log.d(TAG, "getTextAfterCursor: " + i + ":" + i2);
        if (i < 0) {
            android.util.Log.i(TAG, "getTextAfterCursor: returning null to due to an invalid length=" + i);
            return null;
        }
        return super.getTextAfterCursor(i, i2);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public java.lang.CharSequence getTextBeforeCursor(int i, int i2) {
        android.util.Log.d(TAG, "getTextBeforeCursor: " + i + ", flags=" + i2);
        if (i < 0) {
            android.util.Log.i(TAG, "getTextBeforeCursor: returning null to due to an invalid length=" + i);
            return null;
        }
        return super.getTextBeforeCursor(i, i2);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i) {
        android.util.Log.d(TAG, "Request cursor updates: " + i);
        return super.requestCursorUpdates(i);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public void closeConnection() {
        android.util.Log.d(TAG, "closeConnection");
        super.closeConnection();
    }

    private final void informIMM() {
        com.google.androidgamesdk.gametextinput.GameTextInput.Pair selection = getSelection();
        com.google.androidgamesdk.gametextinput.GameTextInput.Pair composingRegion = getComposingRegion();
        this.imm.updateSelection(this.targetView, selection.first, selection.second, composingRegion.first, composingRegion.second);
    }

    private final com.google.androidgamesdk.gametextinput.GameTextInput.Pair getSelection() {
        return com.google.androidgamesdk.gametextinput.GameTextInput.getSelection(this.mEditable);
    }

    private final com.google.androidgamesdk.gametextinput.GameTextInput.Pair getComposingRegion() {
        return com.google.androidgamesdk.gametextinput.GameTextInput.getComposingRegion(this.mEditable);
    }

    private final void setSelectionInternal(int i, int i2) {
        com.google.androidgamesdk.gametextinput.GameTextInput.setSelection(this.mEditable, i, i2);
    }

    private final void setComposingRegionInternal(int i, int i2) {
        int iMin = java.lang.Math.min(i, i2);
        int iMax = java.lang.Math.max(i, i2);
        if (iMin == -1) {
            com.google.androidgamesdk.gametextinput.GameTextInput.removeComposingRegion(this.mEditable);
            return;
        }
        com.google.androidgamesdk.gametextinput.GameTextInput.setComposingRegion(this.mEditable, java.lang.Math.min(this.mEditable.length(), java.lang.Math.max(0, iMin)), java.lang.Math.min(this.mEditable.length(), java.lang.Math.max(0, iMax)));
    }

    private boolean processKeyEvent(android.view.KeyEvent keyEvent) {
        boolean z;
        android.util.Log.d(TAG, java.lang.String.format("processKeyEvent(key=%d) text=%s", java.lang.Integer.valueOf(keyEvent.getKeyCode()), this.mEditable.toString()));
        if ((this.settings.mEditorInfo.inputType & 131072) == 0 && ((keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160) && keyEvent.hasNoModifiers())) {
            performEditorAction(this.settings.mEditorInfo.actionId);
            return true;
        }
        com.google.androidgamesdk.gametextinput.GameTextInput.Pair selection = getSelection();
        if (keyEvent == null) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (selection.first == -1) {
            selection.first = this.mEditable.length();
            selection.second = this.mEditable.length();
        }
        if (selection.first != selection.second) {
            android.util.Log.d(TAG, java.lang.String.format("processKeyEvent: deleting selection", new java.lang.Object[0]));
            this.mEditable.delete(selection.first, selection.second);
            z = true;
        } else {
            if (keyEvent.getKeyCode() == 67 && selection.first > 0) {
                this.mEditable.delete(selection.first - 1, selection.first);
                stateUpdated(false);
                android.util.Log.d(TAG, java.lang.String.format("processKeyEvent: exit after DEL, text=%s", this.mEditable.toString()));
                return true;
            }
            if (keyEvent.getKeyCode() == 112 && selection.first < this.mEditable.length()) {
                this.mEditable.delete(selection.first, selection.first + 1);
                stateUpdated(false);
                android.util.Log.d(TAG, java.lang.String.format("processKeyEvent: exit after FORWARD_DEL, text=%s", this.mEditable.toString()));
                return true;
            }
            z = false;
        }
        if (!this.dontInsertChars.get(keyEvent.getKeyCode())) {
            java.lang.String string = java.lang.Character.toString((char) keyEvent.getUnicodeChar());
            this.mEditable.insert(selection.first, string);
            int length = this.mEditable.length();
            com.google.androidgamesdk.gametextinput.GameTextInput.Pair composingRegion = getComposingRegion();
            if (composingRegion.first == -1) {
                composingRegion = getSelection();
                if (composingRegion.first == -1) {
                    composingRegion = new com.google.androidgamesdk.gametextinput.GameTextInput.Pair(0, 0);
                }
            }
            composingRegion.second = composingRegion.first + length;
            setComposingRegion(composingRegion.first, composingRegion.second);
            int length2 = selection.first + string.length();
            setSelectionInternal(length2, length2);
            informIMM();
            restartInput();
            z = true;
        }
        if (z) {
            android.util.Log.d(TAG, java.lang.String.format("processKeyEvent: exit, text=%s", this.mEditable.toString()));
            stateUpdated(false);
        }
        return z;
    }

    private final void stateUpdated(boolean z) {
        com.google.androidgamesdk.gametextinput.GameTextInput.Pair selection = getSelection();
        com.google.androidgamesdk.gametextinput.GameTextInput.Pair composingRegion = getComposingRegion();
        com.google.androidgamesdk.gametextinput.State state = new com.google.androidgamesdk.gametextinput.State(this.mEditable.toString(), selection.first, selection.second, composingRegion.first, composingRegion.second);
        com.google.androidgamesdk.gametextinput.Listener listener = this.listener;
        if (listener != null) {
            listener.stateChanged(state, z);
        }
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        android.util.Log.d(TAG, "onApplyWindowInsets" + isSoftwareKeyboardVisible());
        com.google.androidgamesdk.gametextinput.Listener listener = this.listener;
        if (listener != null) {
            listener.onImeInsetsChanged(windowInsetsCompat.getInsets(androidx.core.view.WindowInsetsCompat.Type.ime()));
        }
        boolean zIsSoftwareKeyboardVisible = isSoftwareKeyboardVisible();
        if (zIsSoftwareKeyboardVisible == this.mSoftKeyboardActive) {
            return windowInsetsCompat;
        }
        this.mSoftKeyboardActive = zIsSoftwareKeyboardVisible;
        if (!zIsSoftwareKeyboardVisible && android.os.Build.VERSION.SDK_INT >= 26) {
            this.targetView.clearFocus();
        }
        com.google.androidgamesdk.gametextinput.Listener listener2 = this.listener;
        if (listener2 != null) {
            listener2.onSoftwareKeyboardVisibilityChanged(zIsSoftwareKeyboardVisible);
        }
        return windowInsetsCompat;
    }

    public androidx.core.graphics.Insets getImeInsets() {
        android.view.View view = this.targetView;
        if (view == null) {
            return androidx.core.graphics.Insets.NONE;
        }
        androidx.core.view.WindowInsetsCompat rootWindowInsets = androidx.core.view.ViewCompat.getRootWindowInsets(view);
        if (rootWindowInsets == null) {
            return androidx.core.graphics.Insets.NONE;
        }
        return rootWindowInsets.getInsets(androidx.core.view.WindowInsetsCompat.Type.ime());
    }

    public boolean isSoftwareKeyboardVisible() {
        androidx.core.view.WindowInsetsCompat rootWindowInsets;
        android.view.View view = this.targetView;
        if (view == null || (rootWindowInsets = androidx.core.view.ViewCompat.getRootWindowInsets(view)) == null) {
            return false;
        }
        return rootWindowInsets.isVisible(androidx.core.view.WindowInsetsCompat.Type.ime());
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i) {
        com.google.androidgamesdk.gametextinput.Listener listener = this.listener;
        if (listener == null) {
            return false;
        }
        listener.onEditorAction(i);
        return true;
    }
}
