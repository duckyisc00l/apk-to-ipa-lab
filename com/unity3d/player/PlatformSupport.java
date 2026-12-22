package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public class PlatformSupport {
    static final boolean MARSHMALLOW_SUPPORT;
    static final boolean NOUGAT_SUPPORT;

    static {
        MARSHMALLOW_SUPPORT = android.os.Build.VERSION.SDK_INT >= 23;
        NOUGAT_SUPPORT = android.os.Build.VERSION.SDK_INT >= 24;
    }
}
