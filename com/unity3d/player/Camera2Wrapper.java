package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public class Camera2Wrapper implements com.unity3d.player.e {
    private android.content.Context a;
    private com.unity3d.player.c b = null;
    private final int c = 100;

    public Camera2Wrapper(android.content.Context context) {
        this.a = context;
        initCamera2Jni();
    }

    private static int a(float f) {
        return (int) java.lang.Math.min(java.lang.Math.max((f * 2000.0f) - 1000.0f, -900.0f), 900.0f);
    }

    private final native void deinitCamera2Jni();

    private final native void initCamera2Jni();

    private final native void nativeFrameReady(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, int i, int i2, int i3);

    private final native void nativeSurfaceTextureReady(java.lang.Object obj);

    public final void a() {
        deinitCamera2Jni();
        closeCamera2();
    }

    @Override // com.unity3d.player.e
    public final void a(java.lang.Object obj) {
        nativeSurfaceTextureReady(obj);
    }

    @Override // com.unity3d.player.e
    public final void a(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, int i, int i2, int i3) {
        nativeFrameReady(obj, obj2, obj3, i, i2, i3);
    }

    protected void closeCamera2() {
        com.unity3d.player.c cVar = this.b;
        if (cVar != null) {
            cVar.b();
        }
        this.b = null;
    }

    protected int getCamera2Count() {
        return com.unity3d.player.c.a(this.a);
    }

    protected int getCamera2FocalLengthEquivalent(int i) {
        return com.unity3d.player.c.d(this.a, i);
    }

    protected int[] getCamera2Resolutions(int i) {
        return com.unity3d.player.c.e(this.a, i);
    }

    protected int getCamera2SensorOrientation(int i) {
        return com.unity3d.player.c.a(this.a, i);
    }

    protected java.lang.Object getCameraFocusArea(float f, float f2) {
        int iA = a(f);
        int iA2 = a(1.0f - f2);
        return new android.hardware.Camera.Area(new android.graphics.Rect(iA - 100, iA2 - 100, iA + 100, iA2 + 100), 1000);
    }

    protected android.graphics.Rect getFrameSizeCamera2() {
        com.unity3d.player.c cVar = this.b;
        return cVar != null ? cVar.a() : new android.graphics.Rect();
    }

    protected boolean initializeCamera2(int i, int i2, int i3, int i4, int i5) {
        if (this.b != null || com.unity3d.player.UnityPlayer.currentActivity == null) {
            return false;
        }
        com.unity3d.player.c cVar = new com.unity3d.player.c(this);
        this.b = cVar;
        return cVar.a(this.a, i, i2, i3, i4, i5);
    }

    protected boolean isCamera2AutoFocusPointSupported(int i) {
        return com.unity3d.player.c.c(this.a, i);
    }

    protected boolean isCamera2FrontFacing(int i) {
        return com.unity3d.player.c.b(this.a, i);
    }

    protected void pauseCamera2() {
        com.unity3d.player.c cVar = this.b;
        if (cVar != null) {
            cVar.d();
        }
    }

    protected boolean setAutoFocusPoint(float f, float f2) {
        com.unity3d.player.c cVar = this.b;
        if (cVar != null) {
            return cVar.a(f, f2);
        }
        return false;
    }

    protected void startCamera2() {
        com.unity3d.player.c cVar = this.b;
        if (cVar != null) {
            cVar.c();
        }
    }

    protected void stopCamera2() {
        com.unity3d.player.c cVar = this.b;
        if (cVar != null) {
            cVar.e();
        }
    }
}
