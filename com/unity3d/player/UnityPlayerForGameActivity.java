package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public class UnityPlayerForGameActivity extends com.unity3d.player.UnityPlayer {
    java.lang.Thread m_MainThread;
    private com.unity3d.player.I m_PersistentUnitySurface;
    android.view.SurfaceView m_SurfaceView;

    public UnityPlayerForGameActivity(android.app.Activity activity, android.widget.FrameLayout frameLayout, android.view.SurfaceView surfaceView) {
        this(activity, frameLayout, surfaceView, null);
    }

    public UnityPlayerForGameActivity(android.app.Activity activity, android.widget.FrameLayout frameLayout, android.view.SurfaceView surfaceView, com.unity3d.player.IUnityPlayerLifecycleEvents iUnityPlayerLifecycleEvents) {
        super(activity, com.unity3d.player.EnumC0066u.c, iUnityPlayerLifecycleEvents);
        this.m_SurfaceView = surfaceView;
        initialize(frameLayout);
        this.m_MainThread = null;
        nativeUnityPlayerForGameActivityInitialized(!com.unity3d.player.v1.d() ? 1 : 0);
        this.m_PersistentUnitySurface = new com.unity3d.player.I(activity);
        this.m_SurfaceView.getHolder().addCallback(new com.unity3d.player.q1(this));
    }

    public static int getUnityViewIdentifier(android.content.Context context) {
        return context.getResources().getIdentifier("unitySurfaceView", "id", context.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeOrientationChanged(int i, int i2);

    private final native void nativeUnityPlayerForGameActivityInitialized(int i);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeUnityPlayerSetRunning(boolean z);

    @Override // com.unity3d.player.UnityPlayer
    protected void cleanupResourcesForDestroy() {
    }

    @Override // com.unity3d.player.UnityPlayer
    public android.view.SurfaceView getSurfaceView() {
        return this.m_SurfaceView;
    }

    @Override // com.unity3d.player.UnityPlayer
    public android.view.SurfaceView getView() {
        return getSurfaceView();
    }

    @Override // com.unity3d.player.UnityPlayer
    boolean handleFocus(boolean z) {
        return true;
    }

    @Override // com.unity3d.player.UnityPlayer
    void hidePreservedContent() {
        runOnUiThread(new com.unity3d.player.u1(this));
    }

    @Override // com.unity3d.player.UnityPlayer
    void onOrientationChanged(int i, int i2) {
        invokeOnMainThread((java.lang.Runnable) new com.unity3d.player.r1(this, i, i2));
    }

    @Override // com.unity3d.player.UnityPlayer
    void pauseUnity() {
        super.pauseUnity();
        invokeOnMainThread((java.lang.Runnable) new com.unity3d.player.s1(this));
    }

    @Override // com.unity3d.player.UnityPlayer
    void resumeUnity() {
        super.resumeUnity();
        invokeOnMainThread((java.lang.Runnable) new com.unity3d.player.t1(this));
    }

    @Override // com.unity3d.player.UnityPlayer
    public boolean runningOnMainThread() {
        if (this.m_MainThread != null) {
            return java.lang.Thread.currentThread() == this.m_MainThread;
        }
        throw new java.lang.RuntimeException("Main Thread was not yet set.");
    }

    @Override // com.unity3d.player.UnityPlayer
    public void setMainSurfaceViewAspectRatio(float f) {
        com.unity3d.player.AbstractC0072x.Log(6, "setMainSurfaceViewAspectRatio is not supported for GameActivity");
    }

    protected void setMainThread() {
        if (this.m_MainThread != null) {
            throw new java.lang.RuntimeException("Main Thread was already set.");
        }
        this.m_MainThread = java.lang.Thread.currentThread();
    }
}
