package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
final class l implements java.lang.Thread.UncaughtExceptionHandler {
    private volatile java.lang.Thread.UncaughtExceptionHandler a;

    l() {
    }

    final synchronized boolean a() {
        boolean z;
        java.lang.Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = java.lang.Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler == this) {
            z = false;
        } else {
            this.a = defaultUncaughtExceptionHandler;
            java.lang.Thread.setDefaultUncaughtExceptionHandler(this);
            z = true;
        }
        return z;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(java.lang.Thread thread, java.lang.Throwable th) {
        try {
            java.lang.Error error = new java.lang.Error(java.lang.String.format("FATAL EXCEPTION [%s]\n", thread.getName()) + java.lang.String.format("Unity version     : %s\n", "2021.3.16f1") + java.lang.String.format("Device model      : %s %s\n", android.os.Build.MANUFACTURER, android.os.Build.MODEL) + java.lang.String.format("Device fingerprint: %s\n", android.os.Build.FINGERPRINT) + java.lang.String.format("Build Type        : %s\n", "Release") + java.lang.String.format("Scripting Backend : %s\n", "IL2CPP") + java.lang.String.format("ABI               : %s\n", android.os.Build.CPU_ABI) + java.lang.String.format("Strip Engine Code : %s\n", true));
            error.setStackTrace(new java.lang.StackTraceElement[0]);
            error.initCause(th);
            this.a.uncaughtException(thread, error);
        } catch (java.lang.Throwable unused) {
            this.a.uncaughtException(thread, th);
        }
    }
}
