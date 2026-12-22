package com.google.androidgamesdk.gametextinput;

/* JADX INFO: loaded from: classes.dex */
public final class State {
    public int composingRegionEnd;
    public int composingRegionStart;
    public int selectionEnd;
    public int selectionStart;
    public java.lang.String text;

    public State(java.lang.String str, int i, int i2, int i3, int i4) {
        this.text = str;
        this.selectionStart = i;
        this.selectionEnd = i2;
        this.composingRegionStart = i3;
        this.composingRegionEnd = i4;
    }
}
