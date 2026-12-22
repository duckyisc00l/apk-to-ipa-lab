package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public class UnityPlayerGameActivity extends com.google.androidgamesdk.GameActivity implements com.unity3d.player.IUnityPlayerLifecycleEvents, com.unity3d.player.IUnityPermissionRequestSupport, com.unity3d.player.IUnityPlayerSupport {
    protected com.unity3d.player.UnityPlayerForGameActivity mUnityPlayer;

    @Override // com.unity3d.player.IUnityPlayerLifecycleEvents
    public void onUnityPlayerQuitted() {
    }

    @Override // com.unity3d.player.IUnityPlayerLifecycleEvents
    public void onUnityPlayerUnloaded() {
    }

    protected java.lang.String updateUnityCommandLineArguments(java.lang.String str) {
        return str;
    }

    static {
        java.lang.System.loadLibrary("game");
    }

    @Override // com.google.androidgamesdk.GameActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(true);
        }
    }

    @Override // com.unity3d.player.IUnityPlayerSupport
    public com.unity3d.player.UnityPlayerForGameActivity getUnityPlayerConnection() {
        return this.mUnityPlayer;
    }

    private void applyInsetListener(final android.view.SurfaceView surfaceView) {
        surfaceView.getViewTreeObserver().addOnGlobalLayoutListener(new android.view.ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.unity3d.player.UnityPlayerGameActivity$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f$0.lambda$applyInsetListener$0(surfaceView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyInsetListener$0(android.view.SurfaceView surfaceView) {
        onApplyWindowInsets(surfaceView, androidx.core.view.ViewCompat.getRootWindowInsets(getWindow().getDecorView()));
    }

    @Override // com.google.androidgamesdk.GameActivity
    protected void onCreateSurfaceView() {
        super.onCreateSurfaceView();
        android.widget.FrameLayout frameLayout = (android.widget.FrameLayout) findViewById(this.contentViewId);
        applyInsetListener(this.mSurfaceView);
        this.mSurfaceView.setId(com.unity3d.player.UnityPlayerForGameActivity.getUnityViewIdentifier(this));
        getIntent().putExtra("unity", updateUnityCommandLineArguments(getIntent().getStringExtra("unity")));
        this.mUnityPlayer = new com.unity3d.player.UnityPlayerForGameActivity(this, frameLayout, this.mSurfaceView, this);
    }

    @Override // com.google.androidgamesdk.GameActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        this.mUnityPlayer.destroy();
        super.onDestroy();
    }

    @Override // com.google.androidgamesdk.GameActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        this.mUnityPlayer.onStop();
        super.onStop();
    }

    @Override // com.google.androidgamesdk.GameActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        this.mUnityPlayer.onStart();
        super.onStart();
    }

    @Override // com.google.androidgamesdk.GameActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        this.mUnityPlayer.onPause();
        super.onPause();
    }

    @Override // com.google.androidgamesdk.GameActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        this.mUnityPlayer.onResume();
        super.onResume();
    }

    @Override // com.google.androidgamesdk.GameActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration configuration) {
        this.mUnityPlayer.configurationChanged(configuration);
        super.onConfigurationChanged(configuration);
    }

    @Override // com.google.androidgamesdk.GameActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        this.mUnityPlayer.windowFocusChanged(z);
        super.onWindowFocusChanged(z);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.mUnityPlayer.newIntent(intent);
    }

    @Override // com.unity3d.player.IUnityPermissionRequestSupport
    public void requestPermissions(com.unity3d.player.PermissionRequest permissionRequest) {
        this.mUnityPlayer.addPermissionRequest(permissionRequest);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, java.lang.String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        this.mUnityPlayer.permissionResponse(this, i, strArr, iArr);
    }
}
