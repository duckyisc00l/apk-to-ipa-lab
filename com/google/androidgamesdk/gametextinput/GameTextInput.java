package com.google.androidgamesdk.gametextinput;

/* JADX INFO: loaded from: classes.dex */
public final class GameTextInput {
    private static final com.google.androidgamesdk.gametextinput.GameTextInput composingRegionKey;
    private static final java.lang.Class selectionKey;

    public static final void copyEditorInfo(android.view.inputmethod.EditorInfo editorInfo, android.view.inputmethod.EditorInfo editorInfo2) {
        if (editorInfo == null || editorInfo2 == null) {
            return;
        }
        if (editorInfo.hintText != null) {
            editorInfo2.hintText = editorInfo.hintText;
        }
        editorInfo2.inputType = editorInfo.inputType;
        editorInfo2.imeOptions = editorInfo.imeOptions;
        editorInfo2.label = editorInfo.label;
        editorInfo2.initialCapsMode = editorInfo.initialCapsMode;
        editorInfo2.privateImeOptions = editorInfo.privateImeOptions;
        if (editorInfo.packageName != null) {
            editorInfo2.packageName = editorInfo.packageName;
        }
        editorInfo2.fieldId = editorInfo.fieldId;
        if (editorInfo.fieldName != null) {
            editorInfo2.fieldName = editorInfo.fieldName;
        }
    }

    public static final class Pair {
        int first;
        int second;

        Pair(int i, int i2) {
            this.first = i;
            this.second = i2;
        }
    }

    public static final com.google.androidgamesdk.gametextinput.GameTextInput.Pair getSelection(android.text.Editable editable) {
        java.lang.Class cls = selectionKey;
        return new com.google.androidgamesdk.gametextinput.GameTextInput.Pair(editable.getSpanStart(cls), editable.getSpanEnd(cls));
    }

    public static final com.google.androidgamesdk.gametextinput.GameTextInput.Pair getComposingRegion(android.text.Editable editable) {
        com.google.androidgamesdk.gametextinput.GameTextInput gameTextInput = composingRegionKey;
        return new com.google.androidgamesdk.gametextinput.GameTextInput.Pair(editable.getSpanStart(gameTextInput), editable.getSpanEnd(gameTextInput));
    }

    public static final void setSelection(android.text.Editable editable, int i, int i2) {
        if (i > editable.length()) {
            i = editable.length();
        }
        if (i2 > editable.length()) {
            i2 = editable.length();
        }
        if (i > i2) {
            editable.setSpan(selectionKey, i2, i, 0);
        } else {
            editable.setSpan(selectionKey, i, i2, 0);
        }
    }

    public static final void setComposingRegion(android.text.Editable editable, int i, int i2) {
        if (i > editable.length()) {
            i = editable.length();
        }
        if (i2 > editable.length()) {
            i2 = editable.length();
        }
        if (i > i2) {
            editable.setSpan(composingRegionKey, i2, i, 256);
        } else {
            editable.setSpan(composingRegionKey, i, i2, 256);
        }
    }

    public static final void removeComposingRegion(android.text.Editable editable) {
        editable.removeSpan(composingRegionKey);
    }

    public static final com.google.androidgamesdk.gametextinput.GameTextInput getComposingRegionKey() {
        return composingRegionKey;
    }

    public static final java.lang.Class getSelectionKey() {
        return selectionKey;
    }

    private GameTextInput() {
    }

    static {
        com.google.androidgamesdk.gametextinput.GameTextInput gameTextInput = new com.google.androidgamesdk.gametextinput.GameTextInput();
        composingRegionKey = gameTextInput;
        selectionKey = gameTextInput.getClass();
    }
}
