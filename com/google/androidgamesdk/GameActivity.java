package com.google.androidgamesdk;

/* JADX INFO: loaded from: classes.dex */
public class GameActivity extends androidx.appcompat.app.AppCompatActivity implements android.view.SurfaceHolder.Callback2, com.google.androidgamesdk.gametextinput.Listener, androidx.core.view.OnApplyWindowInsetsListener, android.view.ViewTreeObserver.OnGlobalLayoutListener {
    private static final java.lang.String DEFAULT_NATIVE_LIB_NAME = "main";
    private static final java.lang.String KEY_NATIVE_SAVED_STATE = "android:native_state";
    private static final java.lang.String LOG_TAG = "GameActivity";
    public static final java.lang.String META_DATA_LIB_NAME = "android.app.lib_name";
    protected int contentViewId;
    private android.view.inputmethod.EditorInfo imeEditorInfo;
    private android.view.SurfaceHolder mCurSurfaceHolder;
    protected boolean mDestroyed;
    protected int mLastContentHeight;
    protected int mLastContentWidth;
    protected int mLastContentX;
    protected int mLastContentY;
    protected final int[] mLocation = new int[2];
    private long mNativeHandle;
    protected com.google.androidgamesdk.GameActivity.InputEnabledSurfaceView mSurfaceView;

    protected native java.lang.String getDlError();

    protected native long initializeNativeCode(java.lang.String str, java.lang.String str2, java.lang.String str3, android.content.res.AssetManager assetManager, byte[] bArr, android.content.res.Configuration configuration);

    protected native void onConfigurationChangedNative(long j, android.content.res.Configuration configuration);

    protected native void onContentRectChangedNative(long j, int i, int i2, int i3, int i4);

    protected native void onEditorActionNative(long j, int i);

    protected native boolean onKeyDownNative(long j, android.view.KeyEvent keyEvent);

    protected native boolean onKeyUpNative(long j, android.view.KeyEvent keyEvent);

    protected native void onPauseNative(long j);

    protected native void onResumeNative(long j);

    protected native byte[] onSaveInstanceStateNative(long j);

    protected native void onSoftwareKeyboardVisibilityChangedNative(long j, boolean z);

    protected native void onStartNative(long j);

    protected native void onStopNative(long j);

    protected native void onSurfaceChangedNative(long j, android.view.Surface surface, int i, int i2, int i3);

    protected native void onSurfaceCreatedNative(long j, android.view.Surface surface);

    protected native void onSurfaceDestroyedNative(long j);

    protected native void onSurfaceRedrawNeededNative(long j, android.view.Surface surface);

    protected native void onTextInputEventNative(long j, com.google.androidgamesdk.gametextinput.State state);

    protected native boolean onTouchEventNative(long j, android.view.MotionEvent motionEvent, int i, int i2, int i3, int i4, int i5, long j2, long j3, int i6, int i7, int i8, int i9, int i10, int i11, float f, float f2);

    protected native void onTrimMemoryNative(long j, int i);

    protected native void onWindowFocusChangedNative(long j, boolean z);

    protected native void onWindowInsetsChangedNative(long j);

    protected native void setInputConnectionNative(long j, com.google.androidgamesdk.gametextinput.InputConnection inputConnection);

    protected native void terminateNativeCode(long j);

    protected boolean processMotionEvent(android.view.MotionEvent motionEvent) {
        return onTouchEventNative(this.mNativeHandle, motionEvent, motionEvent.getPointerCount(), motionEvent.getHistorySize(), motionEvent.getDeviceId(), motionEvent.getSource(), motionEvent.getAction(), motionEvent.getEventTime(), motionEvent.getDownTime(), motionEvent.getFlags(), motionEvent.getMetaState(), motionEvent.getActionButton(), motionEvent.getButtonState(), android.os.Build.VERSION.SDK_INT >= 29 ? motionEvent.getClassification() : 0, motionEvent.getEdgeFlags(), motionEvent.getXPrecision(), motionEvent.getYPrecision());
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(android.view.MotionEvent motionEvent) {
        if (processMotionEvent(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public boolean onGenericMotionEvent(android.view.MotionEvent motionEvent) {
        if (processMotionEvent(motionEvent)) {
            return true;
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, android.view.KeyEvent keyEvent) {
        if (onKeyUpNative(this.mNativeHandle, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, android.view.KeyEvent keyEvent) {
        if (onKeyDownNative(this.mNativeHandle, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.google.androidgamesdk.gametextinput.Listener
    public void stateChanged(com.google.androidgamesdk.gametextinput.State state, boolean z) {
        onTextInputEventNative(this.mNativeHandle, state);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.mSurfaceView.getLocationInWindow(this.mLocation);
        int width = this.mSurfaceView.getWidth();
        int height = this.mSurfaceView.getHeight();
        int[] iArr = this.mLocation;
        int i = iArr[0];
        if (i == this.mLastContentX && iArr[1] == this.mLastContentY && width == this.mLastContentWidth && height == this.mLastContentHeight) {
            return;
        }
        this.mLastContentX = i;
        int i2 = iArr[1];
        this.mLastContentY = i2;
        this.mLastContentWidth = width;
        this.mLastContentHeight = height;
        if (this.mDestroyed) {
            return;
        }
        onContentRectChangedNative(this.mNativeHandle, i, i2, width, height);
    }

    public void setTextInputState(com.google.androidgamesdk.gametextinput.State state) {
        com.google.androidgamesdk.GameActivity.InputEnabledSurfaceView inputEnabledSurfaceView = this.mSurfaceView;
        if (inputEnabledSurfaceView == null) {
            return;
        }
        if (inputEnabledSurfaceView.mInputConnection == null) {
            android.util.Log.w(LOG_TAG, "No input connection has been set yet");
        } else {
            this.mSurfaceView.mInputConnection.setState(state);
        }
    }

    public long getGameActivityNativeHandle() {
        return this.mNativeHandle;
    }

    protected com.google.androidgamesdk.GameActivity.InputEnabledSurfaceView createSurfaceView() {
        return new com.google.androidgamesdk.GameActivity.InputEnabledSurfaceView(this);
    }

    protected void onCreateSurfaceView() {
        com.google.androidgamesdk.GameActivity.InputEnabledSurfaceView inputEnabledSurfaceViewCreateSurfaceView = createSurfaceView();
        this.mSurfaceView = inputEnabledSurfaceViewCreateSurfaceView;
        if (inputEnabledSurfaceViewCreateSurfaceView == null) {
            return;
        }
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(this);
        int iGenerateViewId = androidx.core.view.ViewCompat.generateViewId();
        this.contentViewId = iGenerateViewId;
        frameLayout.setId(iGenerateViewId);
        frameLayout.addView(this.mSurfaceView);
        setContentView(frameLayout);
        frameLayout.requestFocus();
        this.mSurfaceView.getHolder().addCallback(this);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(this.mSurfaceView, this);
    }

    protected void onSetUpWindow() {
        getWindow().setFormat(4);
        getWindow().setSoftInputMode(16);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        java.lang.String string;
        onCreateSurfaceView();
        com.google.androidgamesdk.GameActivity.InputEnabledSurfaceView inputEnabledSurfaceView = this.mSurfaceView;
        if (inputEnabledSurfaceView != null) {
            inputEnabledSurfaceView.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }
        onSetUpWindow();
        java.lang.String str = new java.lang.String(DEFAULT_NATIVE_LIB_NAME);
        try {
            android.content.pm.ActivityInfo activityInfo = getPackageManager().getActivityInfo(getIntent().getComponent(), 128);
            if (activityInfo.metaData != null && (string = activityInfo.metaData.getString(META_DATA_LIB_NAME)) != null) {
                str = string;
            }
            java.lang.String str2 = "lib" + str + ".so";
            android.util.Log.i(LOG_TAG, "Looking for library " + str2);
            dalvik.system.BaseDexClassLoader baseDexClassLoader = (dalvik.system.BaseDexClassLoader) getClassLoader();
            java.lang.String strFindLibrary = baseDexClassLoader.findLibrary(str);
            if (strFindLibrary != null) {
                android.util.Log.i(LOG_TAG, "Found library " + str2 + ". Loading...");
                java.lang.System.loadLibrary(str);
            } else {
                if (!str.equals(DEFAULT_NATIVE_LIB_NAME)) {
                    throw new java.lang.IllegalArgumentException("unable to find native library " + str2 + " using classloader: " + baseDexClassLoader.toString());
                }
                android.util.Log.i(LOG_TAG, "Application should have loaded the native library " + str2 + " explicitly by now. ");
            }
            long jInitializeNativeCode = initializeNativeCode(getAbsolutePath(getFilesDir()), getAbsolutePath(getObbDir()), getAbsolutePath(getExternalFilesDir(null)), getAssets(), bundle != null ? bundle.getByteArray(KEY_NATIVE_SAVED_STATE) : null, getResources().getConfiguration());
            this.mNativeHandle = jInitializeNativeCode;
            if (jInitializeNativeCode == 0) {
                throw new java.lang.UnsatisfiedLinkError("Unable to initialize native code \"" + strFindLibrary + "\": " + getDlError());
            }
            com.google.androidgamesdk.GameActivity.InputEnabledSurfaceView inputEnabledSurfaceView2 = this.mSurfaceView;
            if (inputEnabledSurfaceView2 != null) {
                setInputConnectionNative(jInitializeNativeCode, inputEnabledSurfaceView2.mInputConnection);
            }
            super.onCreate(bundle);
        } catch (android.content.pm.PackageManager.NameNotFoundException e) {
            throw new java.lang.RuntimeException("Error getting activity info", e);
        }
    }

    private static java.lang.String getAbsolutePath(java.io.File file) {
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        this.mDestroyed = true;
        if (this.mCurSurfaceHolder != null) {
            onSurfaceDestroyedNative(this.mNativeHandle);
            this.mCurSurfaceHolder = null;
        }
        terminateNativeCode(this.mNativeHandle);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        onPauseNative(this.mNativeHandle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        onResumeNative(this.mNativeHandle);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        byte[] bArrOnSaveInstanceStateNative = onSaveInstanceStateNative(this.mNativeHandle);
        if (bArrOnSaveInstanceStateNative != null) {
            bundle.putByteArray(KEY_NATIVE_SAVED_STATE, bArrOnSaveInstanceStateNative);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        onStartNative(this.mNativeHandle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        onStopNative(this.mNativeHandle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.mDestroyed) {
            return;
        }
        onConfigurationChangedNative(this.mNativeHandle, configuration);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (this.mDestroyed) {
            return;
        }
        onTrimMemoryNative(this.mNativeHandle, i);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.mDestroyed) {
            return;
        }
        onWindowFocusChangedNative(this.mNativeHandle, z);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(android.view.SurfaceHolder surfaceHolder) {
        if (this.mDestroyed) {
            return;
        }
        this.mCurSurfaceHolder = surfaceHolder;
        onSurfaceCreatedNative(this.mNativeHandle, surfaceHolder.getSurface());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(android.view.SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (this.mDestroyed) {
            return;
        }
        this.mCurSurfaceHolder = surfaceHolder;
        onSurfaceChangedNative(this.mNativeHandle, surfaceHolder.getSurface(), i, i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(android.view.SurfaceHolder surfaceHolder) {
        if (this.mDestroyed) {
            return;
        }
        this.mCurSurfaceHolder = surfaceHolder;
        onSurfaceRedrawNeededNative(this.mNativeHandle, surfaceHolder.getSurface());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(android.view.SurfaceHolder surfaceHolder) {
        this.mCurSurfaceHolder = null;
        if (this.mDestroyed) {
            return;
        }
        onSurfaceDestroyedNative(this.mNativeHandle);
    }

    void setWindowFlags(int i, int i2) {
        getWindow().setFlags(i, i2);
    }

    void setWindowFormat(int i) {
        getWindow().setFormat(i);
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        this.mSurfaceView.mInputConnection.onApplyWindowInsets(view, windowInsetsCompat);
        onWindowInsetsChangedNative(this.mNativeHandle);
        view.onApplyWindowInsets(windowInsetsCompat.toWindowInsets());
        return windowInsetsCompat;
    }

    public androidx.core.graphics.Insets getWindowInsets(int i) {
        androidx.core.graphics.Insets insets;
        androidx.core.view.WindowInsetsCompat rootWindowInsets = androidx.core.view.ViewCompat.getRootWindowInsets(this.mSurfaceView);
        if (rootWindowInsets == null || (insets = rootWindowInsets.getInsets(i)) == androidx.core.graphics.Insets.NONE) {
            return null;
        }
        return insets;
    }

    public androidx.core.graphics.Insets getWaterfallInsets() {
        androidx.core.view.DisplayCutoutCompat displayCutout;
        androidx.core.view.WindowInsetsCompat rootWindowInsets = androidx.core.view.ViewCompat.getRootWindowInsets(this.mSurfaceView);
        if (rootWindowInsets == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) {
            return null;
        }
        return displayCutout.getWaterfallInsets();
    }

    @Override // com.google.androidgamesdk.gametextinput.Listener
    public void onImeInsetsChanged(androidx.core.graphics.Insets insets) {
        android.util.Log.v(LOG_TAG, "onImeInsetsChanged from Text Listener");
    }

    @Override // com.google.androidgamesdk.gametextinput.Listener
    public void onSoftwareKeyboardVisibilityChanged(boolean z) {
        onSoftwareKeyboardVisibilityChangedNative(this.mNativeHandle, z);
    }

    @Override // com.google.androidgamesdk.gametextinput.Listener
    public void onEditorAction(int i) {
        onEditorActionNative(this.mNativeHandle, i);
    }

    public android.view.inputmethod.EditorInfo getImeEditorInfo() {
        if (this.imeEditorInfo == null) {
            android.view.inputmethod.EditorInfo editorInfo = new android.view.inputmethod.EditorInfo();
            this.imeEditorInfo = editorInfo;
            editorInfo.inputType = 1;
            this.imeEditorInfo.actionId = 6;
            this.imeEditorInfo.imeOptions = 33554438;
        }
        return this.imeEditorInfo;
    }

    public void setImeEditorInfo(android.view.inputmethod.EditorInfo editorInfo) {
        this.imeEditorInfo = editorInfo;
        this.mSurfaceView.mInputConnection.setEditorInfo(editorInfo);
    }

    public void setImeEditorInfoFields(int i, int i2, int i3) {
        android.view.inputmethod.EditorInfo imeEditorInfo = getImeEditorInfo();
        imeEditorInfo.inputType = i;
        imeEditorInfo.actionId = i2;
        imeEditorInfo.imeOptions = i3;
        this.mSurfaceView.mInputConnection.setEditorInfo(imeEditorInfo);
    }

    protected class InputEnabledSurfaceView extends android.view.SurfaceView {
        com.google.androidgamesdk.gametextinput.InputConnection mInputConnection;

        public InputEnabledSurfaceView(com.google.androidgamesdk.GameActivity gameActivity) {
            super(gameActivity);
            android.view.inputmethod.EditorInfo imeEditorInfo = gameActivity.getImeEditorInfo();
            this.mInputConnection = new com.google.androidgamesdk.gametextinput.InputConnection(gameActivity, this, new com.google.androidgamesdk.gametextinput.Settings(imeEditorInfo, imeEditorInfo.inputType == 0)).setListener(gameActivity);
        }

        @Override // android.view.View
        public com.google.androidgamesdk.gametextinput.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo editorInfo) {
            if (editorInfo != null) {
                com.google.androidgamesdk.gametextinput.GameTextInput.copyEditorInfo(this.mInputConnection.getEditorInfo(), editorInfo);
            }
            return this.mInputConnection;
        }

        public android.view.inputmethod.EditorInfo getEditorInfo() {
            return this.mInputConnection.getEditorInfo();
        }

        public void setEditorInfo(android.view.inputmethod.EditorInfo editorInfo) {
            this.mInputConnection.setEditorInfo(editorInfo);
        }
    }
}
