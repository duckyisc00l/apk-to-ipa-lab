package com.google.androidgamesdk.gametextinput;

/* JADX INFO: loaded from: classes.dex */
public interface Listener {
    void onEditorAction(int i);

    void onImeInsetsChanged(androidx.core.graphics.Insets insets);

    void onSoftwareKeyboardVisibilityChanged(boolean z);

    void stateChanged(com.google.androidgamesdk.gametextinput.State state, boolean z);
}
