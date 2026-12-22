package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
final class f {
    protected static boolean a = false;

    protected static void Log(int i, java.lang.String str) {
        if (a) {
            return;
        }
        if (i == 6) {
            android.util.Log.e("Unity", str);
        }
        if (i == 5) {
            android.util.Log.w("Unity", str);
        }
    }
}
