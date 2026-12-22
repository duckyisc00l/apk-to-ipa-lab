package com.google.androidgamesdk.gametextinput;

/* JADX INFO: loaded from: classes.dex */
public final class Settings {
    android.view.inputmethod.EditorInfo mEditorInfo;
    boolean mForwardKeyEvents;

    public Settings(android.view.inputmethod.EditorInfo editorInfo, boolean z) {
        this.mEditorInfo = editorInfo;
        this.mForwardKeyEvents = z;
    }
}
