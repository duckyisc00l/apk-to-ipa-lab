package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public abstract class UnityPlayer implements com.unity3d.player.IUnityPlayerLifecycleEvents {
    private static final java.lang.String ARCORE_ENABLE_METADATA_NAME = "unity.arcore-enable";
    private static final java.lang.String AUTO_REPORT_FULLY_DRAWN_ENABLE_METADATA_NAME = "unity.auto-report-fully-drawn";
    private static final java.lang.String AUTO_SET_GAME_STATE_ENABLE_METADATA_NAME = "unity.auto-set-game-state";
    private static final java.lang.String LAUNCH_FULLSCREEN = "unity.launch-fullscreen";
    private static final java.lang.String SPLASH_ENABLE_METADATA_NAME = "unity.splash-enable";
    private static final java.lang.String SPLASH_MODE_METADATA_NAME = "unity.splash-mode";
    public static android.app.Activity currentActivity;
    public static android.content.Context currentContext;
    android.app.Activity mActivity;
    android.content.Context mContext;
    private com.unity3d.player.EnumC0066u mContextType;
    private int mInitialScreenOrientation;
    int mNaturalOrientation;
    boolean mQuitting;
    private com.unity3d.player.H1 mVideoPlayerProxy;
    private android.content.ClipboardManager m_ClipboardManager;
    private android.widget.FrameLayout m_FrameLayout;
    private java.util.HashMap m_PermissionRequests;
    private com.unity3d.player.a.g m_SplashScreen;
    android.telephony.TelephonyManager m_TelephonyManager;
    protected com.unity3d.player.IUnityPlayerLifecycleEvents m_UnityPlayerLifecycleEvents;
    android.view.Window m_Window;
    private android.content.res.Configuration prevConfig;
    android.os.Handler mHandler = new android.os.Handler();
    private boolean mIsFullscreen = true;
    com.unity3d.player.v1 mState = new com.unity3d.player.v1();
    private android.view.OrientationEventListener mOrientationListener = null;
    boolean m_AddPhoneCallListener = false;
    com.unity3d.player.P0 m_PhoneCallListener = new com.unity3d.player.P0(this);
    private com.unity3d.player.GoogleARCoreApi m_ARCoreApi = null;
    private com.unity3d.player.M0 m_FakeListener = new com.unity3d.player.M0();
    private com.unity3d.player.Camera2Wrapper m_Camera2Wrapper = null;
    private com.unity3d.player.HFPStatus m_HFPStatus = null;
    private com.unity3d.player.AudioVolumeHandler m_AudioVolumeHandler = null;
    private com.unity3d.player.OrientationLockListener m_OrientationLockListener = null;
    private org.fmod.FmodAndroidAudioManager m_FmodAndroidAudioManager = null;
    private com.unity3d.player.C0074y m_NetworkConnectivity = null;
    private com.unity3d.player.A m_OnBackPressedDispatcher = null;
    private com.unity3d.player.C0069v0 m_Cursor = null;
    private com.unity3d.player.UnityAccessibilityDelegate m_AccessibilityDelegate = null;
    private final java.util.concurrent.ConcurrentLinkedQueue m_MainThreadJobs = new java.util.concurrent.ConcurrentLinkedQueue();
    private java.lang.Thread m_UIThread = java.lang.Thread.currentThread();

    static {
        new com.unity3d.player.C0071w0().a();
    }

    protected UnityPlayer(android.content.Context context, com.unity3d.player.EnumC0066u enumC0066u, com.unity3d.player.IUnityPlayerLifecycleEvents iUnityPlayerLifecycleEvents) {
        this.mInitialScreenOrientation = -1;
        this.m_UnityPlayerLifecycleEvents = null;
        this.mContext = context;
        this.mContextType = enumC0066u;
        this.m_UnityPlayerLifecycleEvents = iUnityPlayerLifecycleEvents == null ? this : iUnityPlayerLifecycleEvents;
        com.unity3d.player.C0071w0.a(getUnityNativeLibraryPath(context));
        currentContext = context;
        if (context instanceof android.app.Activity) {
            android.app.Activity activity = (android.app.Activity) context;
            this.mActivity = activity;
            currentActivity = activity;
            this.mInitialScreenOrientation = activity.getRequestedOrientation();
        }
    }

    private void EarlyEnableFullScreenIfEnabled() {
        android.view.View decorView;
        android.app.Activity activity = this.mActivity;
        if (activity != null && activity.getWindow() != null && ((getLaunchFullscreen() || this.mActivity.getIntent().getBooleanExtra("android.intent.extra.VR_LAUNCH", false)) && (decorView = this.mActivity.getWindow().getDecorView()) != null)) {
            decorView.setSystemUiVisibility(7);
        }
        com.unity3d.player.AbstractC0068v.a(this.mActivity);
    }

    private java.lang.String GetGlViewContentDescription(android.content.Context context) {
        return context.getResources().getString(context.getResources().getIdentifier("game_view_content_description", androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_STRING, context.getPackageName()));
    }

    private boolean IsWindowTranslucent() {
        android.app.Activity activity = this.mActivity;
        if (activity == null) {
            return false;
        }
        android.content.res.TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowIsTranslucent});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    public static void UnitySendMessage(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        byte[] bytes;
        if (com.unity3d.player.v1.d()) {
            if (str3 == null) {
                bytes = null;
            } else {
                try {
                    bytes = str3.getBytes("UTF-8");
                } catch (java.io.UnsupportedEncodingException unused) {
                    return;
                }
            }
            nativeUnitySendMessage(str, str2, bytes);
            return;
        }
        com.unity3d.player.AbstractC0072x.Log(5, "Native libraries not loaded - dropping message for " + str + "." + str2);
    }

    private void developmentPlayerInitialize() {
    }

    private boolean getARCoreEnabled() {
        try {
            return getApplicationInfo().metaData.getBoolean(ARCORE_ENABLE_METADATA_NAME);
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    private android.content.pm.ActivityInfo getActivityInfo() {
        return this.mActivity.getPackageManager().getActivityInfo(this.mActivity.getComponentName(), 128);
    }

    private boolean getLaunchFullscreen() {
        try {
            return getApplicationInfo().metaData.getBoolean(LAUNCH_FULLSCREEN);
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    private int getNaturalOrientation(int i) {
        int rotation = ((android.view.WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay().getRotation();
        if ((rotation == 0 || rotation == 2) && i == 2) {
            return 0;
        }
        return ((rotation == 1 || rotation == 3) && i == 1) ? 0 : 1;
    }

    private java.lang.String getProcessName() {
        int iMyPid = android.os.Process.myPid();
        java.util.List<android.app.ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((android.app.ActivityManager) this.mContext.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        for (android.app.ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    private float getScreenBrightness() {
        android.view.Window window = this.m_Window;
        if (window == null) {
            return 1.0f;
        }
        float f = window.getAttributes().screenBrightness;
        if (f >= 0.0f) {
            return f;
        }
        int i = android.provider.Settings.System.getInt(getContext().getContentResolver(), "screen_brightness", 255);
        return com.unity3d.player.PlatformSupport.PIE_SUPPORT ? (float) java.lang.Math.max(0.0d, java.lang.Math.min(1.0d, ((java.lang.Math.log(i) * 19.811d) - 9.411d) / 100.0d)) : i / 255.0f;
    }

    private static java.lang.String getUnityNativeLibraryPath(android.content.Context context) {
        return context.getApplicationInfo().nativeLibraryDir;
    }

    private void hideStatusBar() {
        android.app.Activity activity = this.mActivity;
        if (activity != null) {
            activity.getWindow().setFlags(1024, 1024);
        }
    }

    private final native void initJni(android.content.Context context, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeOnMainThread(com.unity3d.player.Q0 q0) {
        if (isFinishing()) {
            return;
        }
        invokeOnMainThread((java.lang.Runnable) q0);
    }

    private static java.lang.String loadNative(java.lang.String str) {
        java.lang.String str2 = str + "/libmain.so";
        try {
            try {
                try {
                    java.lang.System.load(str2);
                } catch (java.lang.SecurityException e) {
                    return logLoadLibMainError(str2, e.toString());
                }
            } catch (java.lang.UnsatisfiedLinkError e2) {
                return logLoadLibMainError(str2, e2.toString());
            }
        } catch (java.lang.UnsatisfiedLinkError unused) {
            java.lang.System.loadLibrary("main");
        }
        if (com.unity3d.player.NativeLoader.load(str)) {
            com.unity3d.player.v1.e();
            return "";
        }
        com.unity3d.player.AbstractC0072x.Log(6, "NativeLoader.load failure, Unity libraries were not loaded.");
        return "NativeLoader.load failure, Unity libraries were not loaded.";
    }

    private static java.lang.String logLoadLibMainError(java.lang.String str, java.lang.String str2) {
        java.lang.String str3 = "Failed to load 'libmain.so'\n\n" + str2;
        com.unity3d.player.AbstractC0072x.Log(6, str3);
        return str3;
    }

    private final native void nativeApplicationUnload();

    private final native void nativeHidePreservedContent();

    private final native boolean nativeInjectEvent(android.view.InputEvent inputEvent);

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean nativeIsAutorotationOn();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeMuteMasterAudio(boolean z);

    private final native void nativeRestartActivityIndicator();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeSetLaunchURL(java.lang.String str);

    private static native void nativeUnitySendMessage(java.lang.String str, java.lang.String str2, byte[] bArr);

    private void pauseJavaAndCallUnloadCallback() {
        runOnUiThread(new com.unity3d.player.C0(this));
    }

    static native void permissionResponseToNative(long j, boolean z);

    private static void preloadJavaPlugins() {
        try {
            java.lang.Class.forName("com.unity3d.JavaPluginPreloader");
        } catch (java.lang.ClassNotFoundException unused) {
        } catch (java.lang.LinkageError e) {
            com.unity3d.player.AbstractC0072x.Log(6, "Java class preloading failed: " + e.getMessage());
        }
    }

    private void releasePointerCapture() {
        this.m_Cursor.a();
    }

    private void requestPointerCapture() {
        this.m_Cursor.b();
    }

    private void requestUserAuthorization(java.lang.String str, long j) {
        android.app.Activity activity;
        if (str == null || str.isEmpty() || (activity = this.mActivity) == null) {
            return;
        }
        com.unity3d.player.UnityPermissions.requestUserPermissions(activity, new java.lang.String[]{str}, j != 0 ? new com.unity3d.player.O0(this, j) : null);
    }

    private boolean runningOnUIThread() {
        return java.lang.Thread.currentThread() == this.m_UIThread;
    }

    private void setBackButtonLeavesApp(boolean z) {
        com.unity3d.player.A a = this.m_OnBackPressedDispatcher;
        if (a != null) {
            if (!z) {
                a.registerOnBackPressedCallback();
            } else {
                a.unregisterOnBackPressedCallback();
            }
        }
    }

    private void setScreenBrightness(float f) {
        float fMax = java.lang.Math.max(0.04f, f);
        if (this.m_Window == null || getScreenBrightness() == fMax) {
            return;
        }
        runOnUiThread(new com.unity3d.player.L0(this, fMax));
    }

    private void swapViews(android.view.View view, android.view.View view2) {
        boolean z;
        android.view.ViewParent parent;
        if (this.mState.b()) {
            z = false;
        } else {
            setupUnityToBePaused();
            z = true;
        }
        android.widget.FrameLayout frameLayout = getFrameLayout();
        if (view != null && (parent = view.getParent()) != frameLayout) {
            if (parent instanceof android.view.ViewGroup) {
                ((android.view.ViewGroup) parent).removeView(view);
            }
            frameLayout.addView(view);
            frameLayout.bringChildToFront(view);
            view.setVisibility(0);
        }
        if (view2 != null && view2.getParent() == frameLayout) {
            view2.setVisibility(8);
            frameLayout.removeView(view2);
        }
        if (z) {
            setupUnityToBeResumed();
        }
    }

    private static void unloadNative() {
        if (com.unity3d.player.v1.d()) {
            if (!com.unity3d.player.NativeLoader.unload()) {
                throw new java.lang.UnsatisfiedLinkError("Unable to unload libraries from libmain.so");
            }
            com.unity3d.player.v1.f();
        }
    }

    public synchronized void addPermissionRequest(com.unity3d.player.PermissionRequest permissionRequest) {
        java.lang.Integer numValueOf;
        if (this.m_PermissionRequests == null) {
            this.m_PermissionRequests = new java.util.HashMap();
        }
        int i = 1;
        while (true) {
            numValueOf = java.lang.Integer.valueOf(i);
            if (!this.m_PermissionRequests.containsKey(numValueOf)) {
                break;
            } else {
                i++;
            }
        }
        this.m_PermissionRequests.put(numValueOf, permissionRequest);
        if (this.m_PermissionRequests.size() == 1) {
            java.lang.String[] permissionNames = permissionRequest.getPermissionNames();
            numValueOf.getClass();
            requestPermissionsFromActivity(permissionNames, i);
        }
    }

    protected void addPhoneCallListener() {
        this.m_AddPhoneCallListener = true;
        this.m_TelephonyManager.listen(this.m_PhoneCallListener, 32);
    }

    public boolean addViewToPlayer(android.view.View view, boolean z) {
        android.view.View view2 = getView();
        swapViews(view, z ? view2 : null);
        android.widget.FrameLayout frameLayout = getFrameLayout();
        boolean z2 = true;
        boolean z3 = view.getParent() == frameLayout;
        boolean z4 = z && view2.getParent() == null;
        boolean z5 = view2.getParent() == frameLayout;
        if (!z3 || (!z4 && !z5)) {
            z2 = false;
        }
        if (!z2) {
            if (!z3) {
                com.unity3d.player.AbstractC0072x.Log(6, "addViewToPlayer: Failure adding view to hierarchy");
            }
            if (!z4 && !z5) {
                com.unity3d.player.AbstractC0072x.Log(6, "addViewToPlayer: Failure removing old view from hierarchy");
            }
        }
        return z2;
    }

    protected boolean canPauseUnity() {
        return this.mState.c() || !this.mState.b();
    }

    protected boolean canResumeUnity() {
        android.app.Activity activity = this.mActivity;
        return this.mState.a(activity != null ? com.unity3d.player.MultiWindowSupport.isInMultiWindowMode(activity) : false);
    }

    abstract void cleanupResourcesForDestroy();

    public void configurationChanged(android.content.res.Configuration configuration) {
        int iDiff = this.prevConfig.diff(configuration);
        if ((iDiff & 256) != 0 || (iDiff & 1024) != 0 || (iDiff & 2048) != 0 || (iDiff & 128) != 0) {
            nativeHidePreservedContent();
        }
        this.prevConfig = new android.content.res.Configuration(configuration);
        com.unity3d.player.H1 h1 = this.mVideoPlayerProxy;
        if (h1 != null) {
            h1.a();
        }
        com.unity3d.player.UnityAccessibilityDelegate unityAccessibilityDelegate = this.m_AccessibilityDelegate;
        if (unityAccessibilityDelegate != null) {
            unityAccessibilityDelegate.a(configuration);
        }
    }

    public void destroy() {
        com.unity3d.player.Camera2Wrapper camera2Wrapper = this.m_Camera2Wrapper;
        if (camera2Wrapper != null) {
            camera2Wrapper.closeCamera2();
            this.m_Camera2Wrapper = null;
        }
        com.unity3d.player.HFPStatus hFPStatus = this.m_HFPStatus;
        if (hFPStatus != null) {
            hFPStatus.b();
            this.m_HFPStatus = null;
        }
        org.fmod.FmodAndroidAudioManager fmodAndroidAudioManager = this.m_FmodAndroidAudioManager;
        if (fmodAndroidAudioManager != null) {
            fmodAndroidAudioManager.setActivity(null);
        }
        com.unity3d.player.C0074y c0074y = this.m_NetworkConnectivity;
        if (c0074y != null) {
            c0074y.a();
            this.m_NetworkConnectivity = null;
        }
        com.unity3d.player.A a = this.m_OnBackPressedDispatcher;
        if (a != null) {
            a.unregisterOnBackPressedCallback();
            this.m_OnBackPressedDispatcher = null;
        }
        this.mQuitting = true;
        if (!this.mState.b()) {
            setupUnityToBePaused();
        }
        cleanupResourcesForDestroy();
        unloadNative();
    }

    protected void disableLogger() {
        com.unity3d.player.AbstractC0072x.a = true;
    }

    void disableStaticSplashScreen() {
        runOnUiThread(new com.unity3d.player.F0(this));
    }

    protected void executeMainThreadJobs() {
        while (true) {
            java.lang.Runnable runnable = (java.lang.Runnable) this.m_MainThreadJobs.poll();
            if (runnable == null) {
                return;
            } else {
                runnable.run();
            }
        }
    }

    void finish() {
        android.app.Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.mActivity.finish();
    }

    android.app.Activity getActivity() {
        return this.mActivity;
    }

    android.content.pm.ApplicationInfo getApplicationInfo() {
        return this.mContext.getPackageManager().getApplicationInfo(this.mContext.getPackageName(), 128);
    }

    boolean getAutoReportFullyDrawnEnabled() {
        try {
            return getApplicationInfo().metaData.getBoolean(AUTO_REPORT_FULLY_DRAWN_ENABLE_METADATA_NAME);
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    boolean getAutoSetGameStateEnabled() {
        try {
            return getApplicationInfo().metaData.getBoolean(AUTO_SET_GAME_STATE_ENABLE_METADATA_NAME);
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    protected java.lang.String getClipboardText() {
        android.content.ClipData primaryClip = this.m_ClipboardManager.getPrimaryClip();
        return primaryClip != null ? primaryClip.getItemAt(0).coerceToText(this.mContext).toString() : "";
    }

    public android.content.Context getContext() {
        return this.mContext;
    }

    com.unity3d.player.EnumC0066u getContextType() {
        return this.mContextType;
    }

    public android.widget.FrameLayout getFrameLayout() {
        return this.m_FrameLayout;
    }

    protected java.lang.String getKeyboardLayout() {
        android.view.inputmethod.InputMethodSubtype currentInputMethodSubtype = ((android.view.inputmethod.InputMethodManager) this.mContext.getSystemService("input_method")).getCurrentInputMethodSubtype();
        if (currentInputMethodSubtype == null) {
            return null;
        }
        java.lang.String locale = currentInputMethodSubtype.getLocale();
        if (locale != null && !locale.equals("")) {
            return locale;
        }
        return currentInputMethodSubtype.getMode() + " " + currentInputMethodSubtype.getExtraValue();
    }

    protected java.lang.String getLaunchURL() {
        android.net.Uri data;
        android.app.Activity activity = this.mActivity;
        if (activity == null || (data = activity.getIntent().getData()) == null) {
            return null;
        }
        return data.toString();
    }

    protected int getNetworkConnectivity() {
        com.unity3d.player.C0074y c0074y = this.m_NetworkConnectivity;
        if (c0074y != null) {
            return c0074y.b();
        }
        this.m_NetworkConnectivity = com.unity3d.player.PlatformSupport.NOUGAT_SUPPORT ? new com.unity3d.player.a.d(this.mContext) : new com.unity3d.player.C0074y(this.mContext);
        return this.m_NetworkConnectivity.b();
    }

    public java.lang.String getNetworkProxySettings(java.lang.String str) {
        java.lang.String str2;
        java.lang.String str3;
        if (!str.startsWith("http:")) {
            if (str.startsWith("https:")) {
                str2 = "https.proxyHost";
                str3 = "https.proxyPort";
            }
            return null;
        }
        str2 = "http.proxyHost";
        str3 = "http.proxyPort";
        java.lang.String property = java.lang.System.getProperties().getProperty(str2);
        if (property != null && !"".equals(property)) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(property);
            java.lang.String property2 = java.lang.System.getProperties().getProperty(str3);
            if (property2 != null && !"".equals(property2)) {
                sb.append(":");
                sb.append(property2);
            }
            java.lang.String property3 = java.lang.System.getProperties().getProperty("http.nonProxyHosts");
            if (property3 != null && !"".equals(property3)) {
                sb.append('\n');
                sb.append(property3);
            }
            return sb.toString();
        }
        return null;
    }

    boolean getSplashEnabled() {
        try {
            return getApplicationInfo().metaData.getBoolean(SPLASH_ENABLE_METADATA_NAME);
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    protected int getSplashMode() {
        try {
            return getApplicationInfo().metaData.getInt(SPLASH_MODE_METADATA_NAME);
        } catch (java.lang.Exception unused) {
            return 0;
        }
    }

    java.lang.String getState() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(this.mState.toString() + "\n");
        sb.append(java.lang.String.format("m_AudioVolumeHandler = %b", this.m_AudioVolumeHandler) + "\n");
        sb.append(java.lang.String.format("m_OrientationLockListener = %b", this.m_OrientationLockListener) + "\n");
        return sb.toString();
    }

    public abstract android.view.SurfaceView getSurfaceView();

    protected int getUaaLLaunchProcessType() {
        java.lang.String processName = getProcessName();
        return (processName == null || processName.equals(this.mContext.getPackageName())) ? 0 : 1;
    }

    public abstract android.view.View getView();

    abstract boolean handleFocus(boolean z);

    abstract void hidePreservedContent();

    protected void initialize(android.widget.FrameLayout frameLayout) {
        this.m_FrameLayout = frameLayout;
        EarlyEnableFullScreenIfEnabled();
        android.content.res.Configuration configuration = getFrameLayout().getResources().getConfiguration();
        this.prevConfig = configuration;
        this.mNaturalOrientation = getNaturalOrientation(configuration.orientation);
        if (this.mActivity != null && getSplashEnabled()) {
            com.unity3d.player.a.g gVar = new com.unity3d.player.a.g(this.mContext, com.unity3d.player.a.a.b(3)[getSplashMode()]);
            this.m_SplashScreen = gVar;
            this.m_FrameLayout.addView(gVar);
            this.m_FrameLayout.bringChildToFront(this.m_SplashScreen);
        }
        preloadJavaPlugins();
        java.lang.String strLoadNative = loadNative(getUnityNativeLibraryPath(this.mContext));
        if (!com.unity3d.player.v1.d()) {
            com.unity3d.player.AbstractC0072x.Log(6, "Your hardware does not support this application.");
            android.app.AlertDialog alertDialogCreate = new android.app.AlertDialog.Builder(this.mContext).setTitle("Failure to initialize!").setPositiveButton("OK", new com.unity3d.player.D0(this)).setMessage("Your hardware does not support this application.\n\n" + strLoadNative + "\n\n Press OK to quit.").create();
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.show();
            return;
        }
        initJni(this.mContext, this.mContextType.a);
        this.mState.d(true);
        this.mQuitting = false;
        developmentPlayerInitialize();
        hideStatusBar();
        this.m_TelephonyManager = (android.telephony.TelephonyManager) this.mContext.getSystemService("phone");
        this.m_ClipboardManager = (android.content.ClipboardManager) this.mContext.getSystemService("clipboard");
        this.m_Camera2Wrapper = new com.unity3d.player.Camera2Wrapper(this.mContext);
        this.m_HFPStatus = new com.unity3d.player.HFPStatus(this.mContext);
        this.m_Cursor = new com.unity3d.player.C0069v0(this);
        org.fmod.FmodAndroidAudioManager fmodAndroidAudioManager = org.fmod.FmodAndroidAudioManager.getInstance();
        this.m_FmodAndroidAudioManager = fmodAndroidAudioManager;
        fmodAndroidAudioManager.setActivity(this.mActivity);
        this.m_OnBackPressedDispatcher = com.unity3d.player.B.a(getContext(), 1, new com.unity3d.player.E0(this));
        android.app.Activity activity = this.mActivity;
        if (activity != null) {
            this.m_Window = activity.getWindow();
        }
    }

    protected boolean initializeGoogleAr() {
        if (this.m_ARCoreApi != null || this.mActivity == null || !getARCoreEnabled()) {
            return false;
        }
        com.unity3d.player.GoogleARCoreApi googleARCoreApi = new com.unity3d.player.GoogleARCoreApi();
        this.m_ARCoreApi = googleARCoreApi;
        googleARCoreApi.initializeARCore(this.mActivity);
        if (this.mState.b()) {
            return false;
        }
        this.m_ARCoreApi.resumeARCore();
        return false;
    }

    public boolean injectEvent(android.view.InputEvent inputEvent) {
        if (com.unity3d.player.v1.d()) {
            return nativeInjectEvent(inputEvent);
        }
        return false;
    }

    public void invokeOnMainThread(java.lang.Runnable runnable) {
        if (com.unity3d.player.v1.d()) {
            if (runningOnUIThread() || !runningOnMainThread()) {
                this.m_MainThreadJobs.add(runnable);
            } else {
                runnable.run();
            }
        }
    }

    protected boolean isFinishing() {
        if (this.mQuitting) {
            return true;
        }
        android.app.Activity activity = this.mActivity;
        if (activity != null) {
            this.mQuitting = activity.isFinishing();
        }
        return this.mQuitting;
    }

    boolean isNativeInitialized() {
        return com.unity3d.player.v1.d() && this.mState.a();
    }

    protected boolean isUaaLUseCase() {
        java.lang.String callingPackage;
        android.app.Activity activity = this.mActivity;
        return (activity == null || (callingPackage = activity.getCallingPackage()) == null || !callingPackage.equals(this.mContext.getPackageName())) ? false : true;
    }

    protected void kill() {
        com.unity3d.player.AbstractC0072x.Log(4, "Quitting process");
        android.os.Process.killProcess(android.os.Process.myPid());
    }

    protected boolean loadLibrary(java.lang.String str) {
        try {
            java.lang.System.loadLibrary(str);
            return true;
        } catch (java.lang.Exception | java.lang.UnsatisfiedLinkError unused) {
            return false;
        }
    }

    public void newIntent(android.content.Intent intent) {
        setLaunchURL(intent.getData());
    }

    abstract void onOrientationChanged(int i, int i2);

    public void onPause() {
        com.unity3d.player.MultiWindowSupport.saveMultiWindowMode(this.mActivity);
        if (com.unity3d.player.MultiWindowSupport.isInMultiWindowMode(this.mActivity)) {
            return;
        }
        setupUnityToBePaused();
    }

    public void onResume() {
        if (!com.unity3d.player.MultiWindowSupport.isInMultiWindowMode(this.mActivity) || com.unity3d.player.MultiWindowSupport.isMultiWindowModeChangedToTrue(this.mActivity)) {
            setupUnityToBeResumed();
        }
    }

    public void onStart() {
        if (com.unity3d.player.MultiWindowSupport.isInMultiWindowMode(this.mActivity)) {
            setupUnityToBeResumed();
        }
    }

    public void onStop() {
        if (com.unity3d.player.MultiWindowSupport.isInMultiWindowMode(this.mActivity)) {
            setupUnityToBePaused();
        }
    }

    @Override // com.unity3d.player.IUnityPlayerLifecycleEvents
    public void onUnityPlayerQuitted() {
    }

    @Override // com.unity3d.player.IUnityPlayerLifecycleEvents
    public void onUnityPlayerUnloaded() {
    }

    public void pause() {
        setupUnityToBePaused();
    }

    void pauseUnity() {
        this.mState.c(false);
        this.mState.e(true);
    }

    public synchronized void permissionResponse(android.app.Activity activity, int i, java.lang.String[] strArr, int[] iArr) {
        if (this.m_PermissionRequests == null) {
            return;
        }
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(i);
        com.unity3d.player.PermissionRequest permissionRequest = (com.unity3d.player.PermissionRequest) this.m_PermissionRequests.get(numValueOf);
        if (permissionRequest == null) {
            return;
        }
        this.m_PermissionRequests.remove(numValueOf);
        java.lang.String[] permissionNames = permissionRequest.getPermissionNames();
        int[] iArr2 = new int[permissionNames.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            java.lang.String str = strArr[i2];
            int i3 = 0;
            while (true) {
                if (i3 >= permissionNames.length) {
                    i3 = -1;
                    break;
                } else if (str.equals(permissionNames[i3])) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                com.unity3d.player.AbstractC0072x.Log(6, "Permission not found in request: " + str);
            } else {
                iArr2[i3] = iArr[i2] == 0 ? 1 : (android.os.Build.VERSION.SDK_INT < 30 && !com.unity3d.player.UnityPermissions.shouldShowRequestPermissionRationale(activity, str)) ? 3 : 2;
            }
        }
        invokeOnMainThread(new com.unity3d.player.G0(permissionRequest, permissionNames, iArr2));
        triggerNextPermissionRequest();
    }

    void postOnUiThread(java.lang.Runnable runnable) {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(runnable);
    }

    public void removeViewFromPlayer(android.view.View view) {
        android.view.View view2 = getView();
        swapViews(view2, view);
        boolean z = view.getParent() == null;
        boolean z2 = view2.getParent() == getFrameLayout();
        if (z && z2) {
            return;
        }
        if (!z) {
            com.unity3d.player.AbstractC0072x.Log(6, "removeViewFromPlayer: Failure removing view from hierarchy");
        }
        if (z2) {
            return;
        }
        com.unity3d.player.AbstractC0072x.Log(6, "removeViewFromPlayer: Failure adding old view to hierarchy");
    }

    public void reportError(java.lang.String str, java.lang.String str2) {
        com.unity3d.player.AbstractC0072x.Log(6, str + ": " + str2);
    }

    void reportFullyDrawn() {
        this.mActivity.reportFullyDrawn();
    }

    public void requestPermissionsFromActivity(java.lang.String[] strArr, int i) {
        this.mActivity.requestPermissions(strArr, i);
    }

    public void resume() {
        setupUnityToBeResumed();
    }

    void resumeUnity() {
        this.mState.c(true);
    }

    void runOnAnonymousThread(java.lang.Runnable runnable) {
        new java.lang.Thread(runnable).start();
    }

    void runOnUiThread(java.lang.Runnable runnable) {
        android.app.Activity activity = this.mActivity;
        if (activity != null) {
            activity.runOnUiThread(runnable);
        } else if (java.lang.Thread.currentThread() != android.os.Looper.getMainLooper().getThread()) {
            this.mHandler.post(runnable);
        } else {
            runnable.run();
        }
    }

    public abstract boolean runningOnMainThread();

    protected void setAccessibilityDelegate(com.unity3d.player.UnityAccessibilityDelegate unityAccessibilityDelegate) {
        this.m_AccessibilityDelegate = unityAccessibilityDelegate;
    }

    protected void setClipboardText(java.lang.String str) {
        this.m_ClipboardManager.setPrimaryClip(android.content.ClipData.newPlainText("Text", str));
    }

    void setLaunchURL(android.net.Uri uri) {
        invokeOnMainThread(new com.unity3d.player.H0(uri != null ? uri.toString() : null));
    }

    public abstract void setMainSurfaceViewAspectRatio(float f);

    protected void setupUnityToBePaused() {
        com.unity3d.player.GoogleARCoreApi googleARCoreApi = this.m_ARCoreApi;
        if (googleARCoreApi != null) {
            googleARCoreApi.pauseARCore();
        }
        com.unity3d.player.H1 h1 = this.mVideoPlayerProxy;
        if (h1 != null) {
            h1.b();
        }
        com.unity3d.player.AudioVolumeHandler audioVolumeHandler = this.m_AudioVolumeHandler;
        if (audioVolumeHandler != null) {
            audioVolumeHandler.a();
            this.m_AudioVolumeHandler = null;
        }
        com.unity3d.player.OrientationLockListener orientationLockListener = this.m_OrientationLockListener;
        if (orientationLockListener != null) {
            orientationLockListener.a();
            this.m_OrientationLockListener = null;
        }
        com.unity3d.player.A a = this.m_OnBackPressedDispatcher;
        if (a != null) {
            a.c = a.a != null;
            a.unregisterOnBackPressedCallback();
        }
        if (canPauseUnity()) {
            pauseUnity();
        }
    }

    protected void setupUnityToBeResumed() {
        com.unity3d.player.GoogleARCoreApi googleARCoreApi = this.m_ARCoreApi;
        if (googleARCoreApi != null) {
            googleARCoreApi.resumeARCore();
        }
        this.mState.e(false);
        com.unity3d.player.H1 h1 = this.mVideoPlayerProxy;
        if (h1 != null) {
            h1.c();
        }
        if (canResumeUnity()) {
            resumeUnity();
        }
        if (com.unity3d.player.v1.d()) {
            nativeRestartActivityIndicator();
        }
        if (this.m_AudioVolumeHandler == null) {
            this.m_AudioVolumeHandler = new com.unity3d.player.AudioVolumeHandler(this.mContext);
        }
        if (this.m_OrientationLockListener == null && com.unity3d.player.v1.d()) {
            this.m_OrientationLockListener = new com.unity3d.player.OrientationLockListener(this.mContext);
        }
        com.unity3d.player.A a = this.m_OnBackPressedDispatcher;
        if (a == null || !a.c) {
            return;
        }
        a.registerOnBackPressedCallback();
    }

    boolean shouldReportFullyDrawn() {
        if (this.mActivity == null) {
            return false;
        }
        return getAutoReportFullyDrawnEnabled();
    }

    boolean shouldSetGameState() {
        return com.unity3d.player.PlatformSupport.TIRAMISU_SUPPORT && this.mActivity != null && !isUaaLUseCase() && getAutoSetGameStateEnabled();
    }

    protected boolean showVideoPlayer(java.lang.String str, int i, int i2, int i3, boolean z, int i4, int i5) {
        if (this.mVideoPlayerProxy == null) {
            this.mVideoPlayerProxy = new com.unity3d.player.H1(this);
        }
        boolean zA = this.mVideoPlayerProxy.a(this.mContext, str, i, i2, i3, z, i4, i5, new com.unity3d.player.I0(this));
        if (zA) {
            runOnUiThread(new com.unity3d.player.J0(this));
        }
        return zA;
    }

    void shutdown() {
        this.mState.d(false);
    }

    protected boolean skipPermissionsDialog() {
        android.app.Activity activity = this.mActivity;
        if (activity != null) {
            return com.unity3d.player.UnityPermissions.skipPermissionsDialog(activity);
        }
        return false;
    }

    public boolean startOrientationListener(int i) {
        java.lang.String str;
        if (this.mOrientationListener != null) {
            str = "Orientation Listener already started.";
        } else {
            com.unity3d.player.K0 k0 = new com.unity3d.player.K0(this, this.mContext, i);
            this.mOrientationListener = k0;
            if (k0.canDetectOrientation()) {
                this.mOrientationListener.enable();
                return true;
            }
            str = "Orientation Listener cannot detect orientation.";
        }
        com.unity3d.player.AbstractC0072x.Log(5, str);
        return false;
    }

    public boolean stopOrientationListener() {
        android.view.OrientationEventListener orientationEventListener = this.mOrientationListener;
        if (orientationEventListener == null) {
            com.unity3d.player.AbstractC0072x.Log(5, "Orientation Listener was not started.");
            return false;
        }
        orientationEventListener.disable();
        this.mOrientationListener = null;
        return true;
    }

    protected void toggleGyroscopeSensor(boolean z) {
        android.hardware.SensorManager sensorManager = (android.hardware.SensorManager) this.mContext.getSystemService("sensor");
        android.hardware.Sensor defaultSensor = sensorManager.getDefaultSensor(11);
        if (z) {
            sensorManager.registerListener(this.m_FakeListener, defaultSensor, 1);
        } else {
            sensorManager.unregisterListener(this.m_FakeListener);
        }
    }

    public synchronized void triggerNextPermissionRequest() {
        java.util.Iterator it;
        java.util.HashMap map = this.m_PermissionRequests;
        if (map != null && (it = map.entrySet().iterator()) != null && it.hasNext()) {
            java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
            requestPermissionsFromActivity(((com.unity3d.player.PermissionRequest) entry.getValue()).getPermissionNames(), ((java.lang.Integer) entry.getKey()).intValue());
        }
    }

    public void unload() {
        nativeApplicationUnload();
    }

    public void windowFocusChanged(boolean z) {
        this.mState.b(z);
        if (handleFocus(z) && canResumeUnity()) {
            resumeUnity();
        }
    }
}
