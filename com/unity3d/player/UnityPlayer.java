package com.unity3d.player;

/* JADX INFO: loaded from: classes.dex */
public class UnityPlayer extends android.widget.FrameLayout implements com.unity3d.player.IUnityPlayerLifecycleEvents {
    private static final int ANR_TIMEOUT_SECONDS = 4;
    private static final java.lang.String ARCORE_ENABLE_METADATA_NAME = "unity.arcore-enable";
    private static final java.lang.String LAUNCH_FULLSCREEN = "unity.launch-fullscreen";
    private static final int RUN_STATE_CHANGED_MSG_CODE = 2269;
    private static final java.lang.String SPLASH_ENABLE_METADATA_NAME = "unity.splash-enable";
    private static final java.lang.String SPLASH_MODE_METADATA_NAME = "unity.splash-mode";
    public static android.app.Activity currentActivity;
    private android.app.Activity mActivity;
    private android.content.Context mContext;
    private android.view.SurfaceView mGlView;
    android.os.Handler mHandler;
    private int mInitialScreenOrientation;
    private boolean mIsFullscreen;
    private android.content.BroadcastReceiver mKillingIsMyBusiness;
    private boolean mMainDisplayOverride;
    private int mNaturalOrientation;
    private android.view.OrientationEventListener mOrientationListener;
    private boolean mProcessKillRequested;
    private boolean mQuitting;
    com.unity3d.player.i mSoftInputDialog;
    private com.unity3d.player.m mState;
    private com.unity3d.player.o mVideoPlayerProxy;
    private com.unity3d.player.GoogleARCoreApi m_ARCoreApi;
    private boolean m_AddPhoneCallListener;
    private com.unity3d.player.AudioVolumeHandler m_AudioVolumeHandler;
    private com.unity3d.player.Camera2Wrapper m_Camera2Wrapper;
    private android.content.ClipboardManager m_ClipboardManager;
    private final java.util.concurrent.ConcurrentLinkedQueue m_Events;
    private com.unity3d.player.UnityPlayer.a m_FakeListener;
    private com.unity3d.player.HFPStatus m_HFPStatus;
    com.unity3d.player.UnityPlayer.e m_MainThread;
    private com.unity3d.player.NetworkConnectivity m_NetworkConnectivity;
    private com.unity3d.player.OrientationLockListener m_OrientationLockListener;
    private com.unity3d.player.h m_PersistentUnitySurface;
    private com.unity3d.player.UnityPlayer.c m_PhoneCallListener;
    private com.unity3d.player.j m_SplashScreen;
    private android.telephony.TelephonyManager m_TelephonyManager;
    private com.unity3d.player.IUnityPlayerLifecycleEvents m_UnityPlayerLifecycleEvents;
    private android.net.Uri m_launchUri;

    class a implements android.hardware.SensorEventListener {
        a() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(android.hardware.Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(android.hardware.SensorEvent sensorEvent) {
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class b {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        private static final /* synthetic */ int[] d = {1, 2, 3};
    }

    private class c extends android.telephony.PhoneStateListener {
        private c() {
        }

        /* synthetic */ c(com.unity3d.player.UnityPlayer unityPlayer, byte b) {
            this();
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCallStateChanged(int i, java.lang.String str) {
            com.unity3d.player.UnityPlayer.this.nativeMuteMasterAudio(i == 1);
        }
    }

    enum d {
        PAUSE,
        RESUME,
        QUIT,
        SURFACE_LOST,
        SURFACE_ACQUIRED,
        FOCUS_LOST,
        FOCUS_GAINED,
        NEXT_FRAME,
        URL_ACTIVATED,
        ORIENTATION_ANGLE_CHANGE
    }

    private class e extends java.lang.Thread {
        android.os.Handler a;
        boolean b;
        boolean c;
        int d;
        int e;
        int f;
        int g;
        int h;

        private e() {
            this.b = false;
            this.c = false;
            this.d = com.unity3d.player.UnityPlayer.b.b;
            this.e = 0;
            this.h = 5;
        }

        /* synthetic */ e(com.unity3d.player.UnityPlayer unityPlayer, byte b) {
            this();
        }

        private void a(com.unity3d.player.UnityPlayer.d dVar) {
            android.os.Handler handler = this.a;
            if (handler != null) {
                android.os.Message.obtain(handler, com.unity3d.player.UnityPlayer.RUN_STATE_CHANGED_MSG_CODE, dVar).sendToTarget();
            }
        }

        public final void a() {
            a(com.unity3d.player.UnityPlayer.d.QUIT);
        }

        public final void a(int i, int i2) {
            this.f = i;
            this.g = i2;
            a(com.unity3d.player.UnityPlayer.d.ORIENTATION_ANGLE_CHANGE);
        }

        public final void a(java.lang.Runnable runnable) {
            if (this.a == null) {
                return;
            }
            a(com.unity3d.player.UnityPlayer.d.PAUSE);
            android.os.Message.obtain(this.a, runnable).sendToTarget();
        }

        public final void b() {
            a(com.unity3d.player.UnityPlayer.d.RESUME);
        }

        public final void b(java.lang.Runnable runnable) {
            if (this.a == null) {
                return;
            }
            a(com.unity3d.player.UnityPlayer.d.SURFACE_LOST);
            android.os.Message.obtain(this.a, runnable).sendToTarget();
        }

        public final void c() {
            a(com.unity3d.player.UnityPlayer.d.FOCUS_GAINED);
        }

        public final void c(java.lang.Runnable runnable) {
            android.os.Handler handler = this.a;
            if (handler == null) {
                return;
            }
            android.os.Message.obtain(handler, runnable).sendToTarget();
            a(com.unity3d.player.UnityPlayer.d.SURFACE_ACQUIRED);
        }

        public final void d() {
            a(com.unity3d.player.UnityPlayer.d.FOCUS_LOST);
        }

        public final void d(java.lang.Runnable runnable) {
            android.os.Handler handler = this.a;
            if (handler != null) {
                android.os.Message.obtain(handler, runnable).sendToTarget();
            }
        }

        public final void e() {
            a(com.unity3d.player.UnityPlayer.d.URL_ACTIVATED);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            setName("UnityMain");
            android.os.Looper.prepare();
            this.a = new android.os.Handler(new android.os.Handler.Callback() { // from class: com.unity3d.player.UnityPlayer.e.1
                private void a() {
                    if (com.unity3d.player.UnityPlayer.e.this.d == com.unity3d.player.UnityPlayer.b.c && com.unity3d.player.UnityPlayer.e.this.c) {
                        com.unity3d.player.UnityPlayer.this.nativeFocusChanged(true);
                        com.unity3d.player.UnityPlayer.e.this.d = com.unity3d.player.UnityPlayer.b.a;
                    }
                }

                @Override // android.os.Handler.Callback
                public final boolean handleMessage(android.os.Message message) {
                    if (message.what != com.unity3d.player.UnityPlayer.RUN_STATE_CHANGED_MSG_CODE) {
                        return false;
                    }
                    com.unity3d.player.UnityPlayer.d dVar = (com.unity3d.player.UnityPlayer.d) message.obj;
                    if (dVar == com.unity3d.player.UnityPlayer.d.NEXT_FRAME) {
                        com.unity3d.player.UnityPlayer.e.this.e--;
                        com.unity3d.player.UnityPlayer.this.executeGLThreadJobs();
                        if (!com.unity3d.player.UnityPlayer.e.this.b || !com.unity3d.player.UnityPlayer.e.this.c) {
                            return true;
                        }
                        if (com.unity3d.player.UnityPlayer.e.this.h >= 0) {
                            if (com.unity3d.player.UnityPlayer.e.this.h == 0 && com.unity3d.player.UnityPlayer.this.getSplashEnabled()) {
                                com.unity3d.player.UnityPlayer.this.DisableStaticSplashScreen();
                            }
                            com.unity3d.player.UnityPlayer.e.this.h--;
                        }
                        if (!com.unity3d.player.UnityPlayer.this.isFinishing() && !com.unity3d.player.UnityPlayer.this.nativeRender()) {
                            com.unity3d.player.UnityPlayer.this.finish();
                        }
                    } else if (dVar == com.unity3d.player.UnityPlayer.d.QUIT) {
                        android.os.Looper.myLooper().quit();
                    } else if (dVar == com.unity3d.player.UnityPlayer.d.RESUME) {
                        com.unity3d.player.UnityPlayer.e.this.b = true;
                    } else if (dVar == com.unity3d.player.UnityPlayer.d.PAUSE) {
                        com.unity3d.player.UnityPlayer.e.this.b = false;
                    } else if (dVar == com.unity3d.player.UnityPlayer.d.SURFACE_LOST) {
                        com.unity3d.player.UnityPlayer.e.this.c = false;
                    } else {
                        if (dVar == com.unity3d.player.UnityPlayer.d.SURFACE_ACQUIRED) {
                            com.unity3d.player.UnityPlayer.e.this.c = true;
                        } else if (dVar == com.unity3d.player.UnityPlayer.d.FOCUS_LOST) {
                            if (com.unity3d.player.UnityPlayer.e.this.d == com.unity3d.player.UnityPlayer.b.a) {
                                com.unity3d.player.UnityPlayer.this.nativeFocusChanged(false);
                            }
                            com.unity3d.player.UnityPlayer.e.this.d = com.unity3d.player.UnityPlayer.b.b;
                        } else if (dVar == com.unity3d.player.UnityPlayer.d.FOCUS_GAINED) {
                            com.unity3d.player.UnityPlayer.e.this.d = com.unity3d.player.UnityPlayer.b.c;
                        } else if (dVar == com.unity3d.player.UnityPlayer.d.URL_ACTIVATED) {
                            com.unity3d.player.UnityPlayer.this.nativeSetLaunchURL(com.unity3d.player.UnityPlayer.this.getLaunchURL());
                        } else if (dVar == com.unity3d.player.UnityPlayer.d.ORIENTATION_ANGLE_CHANGE) {
                            com.unity3d.player.UnityPlayer.this.nativeOrientationChanged(com.unity3d.player.UnityPlayer.e.this.f, com.unity3d.player.UnityPlayer.e.this.g);
                        }
                        a();
                    }
                    if (com.unity3d.player.UnityPlayer.e.this.b && com.unity3d.player.UnityPlayer.e.this.e <= 0) {
                        android.os.Message.obtain(com.unity3d.player.UnityPlayer.e.this.a, com.unity3d.player.UnityPlayer.RUN_STATE_CHANGED_MSG_CODE, com.unity3d.player.UnityPlayer.d.NEXT_FRAME).sendToTarget();
                        com.unity3d.player.UnityPlayer.e.this.e++;
                    }
                    return true;
                }
            });
            android.os.Looper.loop();
        }
    }

    private abstract class f implements java.lang.Runnable {
        private f() {
        }

        /* synthetic */ f(com.unity3d.player.UnityPlayer unityPlayer, byte b) {
            this();
        }

        public abstract void a();

        @Override // java.lang.Runnable
        public final void run() {
            if (com.unity3d.player.UnityPlayer.this.isFinishing()) {
                return;
            }
            a();
        }
    }

    static {
        new com.unity3d.player.l().a();
    }

    public UnityPlayer(android.content.Context context) {
        this(context, null);
    }

    public UnityPlayer(android.content.Context context, com.unity3d.player.IUnityPlayerLifecycleEvents iUnityPlayerLifecycleEvents) {
        super(context);
        this.mHandler = new android.os.Handler();
        this.mInitialScreenOrientation = -1;
        byte b2 = 0;
        this.mMainDisplayOverride = false;
        this.mIsFullscreen = true;
        this.mState = new com.unity3d.player.m();
        this.m_Events = new java.util.concurrent.ConcurrentLinkedQueue();
        this.mKillingIsMyBusiness = null;
        this.mOrientationListener = null;
        this.m_MainThread = new com.unity3d.player.UnityPlayer.e(this, b2);
        this.m_AddPhoneCallListener = false;
        this.m_PhoneCallListener = new com.unity3d.player.UnityPlayer.c(this, b2);
        this.m_ARCoreApi = null;
        this.m_FakeListener = new com.unity3d.player.UnityPlayer.a();
        this.m_Camera2Wrapper = null;
        this.m_HFPStatus = null;
        this.m_AudioVolumeHandler = null;
        this.m_OrientationLockListener = null;
        this.m_launchUri = null;
        this.m_NetworkConnectivity = null;
        this.m_UnityPlayerLifecycleEvents = null;
        this.mProcessKillRequested = true;
        this.mSoftInputDialog = null;
        this.m_UnityPlayerLifecycleEvents = iUnityPlayerLifecycleEvents == null ? this : iUnityPlayerLifecycleEvents;
        if (context instanceof android.app.Activity) {
            android.app.Activity activity = (android.app.Activity) context;
            this.mActivity = activity;
            currentActivity = activity;
            this.mInitialScreenOrientation = activity.getRequestedOrientation();
            this.m_launchUri = this.mActivity.getIntent().getData();
        }
        this.mContext = context;
        EarlyEnableFullScreenIfEnabled();
        this.mNaturalOrientation = getNaturalOrientation(getResources().getConfiguration().orientation);
        if (this.mActivity != null && getSplashEnabled()) {
            com.unity3d.player.j jVar = new com.unity3d.player.j(this.mContext, com.unity3d.player.j.a.a()[getSplashMode()]);
            this.m_SplashScreen = jVar;
            addView(jVar);
        }
        if (currentActivity != null) {
            this.m_PersistentUnitySurface = new com.unity3d.player.h(this.mContext);
        }
        preloadJavaPlugins();
        java.lang.String strLoadNative = loadNative(getUnityNativeLibraryPath(this.mContext));
        if (!com.unity3d.player.m.c()) {
            com.unity3d.player.f.Log(6, "Your hardware does not support this application.");
            android.app.AlertDialog alertDialogCreate = new android.app.AlertDialog.Builder(this.mContext).setTitle("Failure to initialize!").setPositiveButton("OK", new android.content.DialogInterface.OnClickListener() { // from class: com.unity3d.player.UnityPlayer.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                    com.unity3d.player.UnityPlayer.this.finish();
                }
            }).setMessage("Your hardware does not support this application.\n\n" + strLoadNative + "\n\n Press OK to quit.").create();
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.show();
            return;
        }
        initJni(context);
        this.mState.c(true);
        android.view.SurfaceView surfaceViewCreateGlView = CreateGlView();
        this.mGlView = surfaceViewCreateGlView;
        surfaceViewCreateGlView.setContentDescription(GetGlViewContentDescription(context));
        addView(this.mGlView);
        bringChildToFront(this.m_SplashScreen);
        this.mQuitting = false;
        hideStatusBar();
        this.m_TelephonyManager = (android.telephony.TelephonyManager) this.mContext.getSystemService("phone");
        this.m_ClipboardManager = (android.content.ClipboardManager) this.mContext.getSystemService("clipboard");
        this.m_Camera2Wrapper = new com.unity3d.player.Camera2Wrapper(this.mContext);
        this.m_HFPStatus = new com.unity3d.player.HFPStatus(this.mContext);
        this.m_MainThread.start();
    }

    private android.view.SurfaceView CreateGlView() {
        android.view.SurfaceView surfaceView = new android.view.SurfaceView(this.mContext);
        surfaceView.setId(this.mContext.getResources().getIdentifier("unitySurfaceView", "id", this.mContext.getPackageName()));
        if (IsWindowTranslucent()) {
            surfaceView.getHolder().setFormat(-3);
            surfaceView.setZOrderOnTop(true);
        } else {
            surfaceView.getHolder().setFormat(-1);
        }
        surfaceView.getHolder().addCallback(new android.view.SurfaceHolder.Callback() { // from class: com.unity3d.player.UnityPlayer.19
            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(android.view.SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                com.unity3d.player.UnityPlayer.this.updateGLDisplay(0, surfaceHolder.getSurface());
                com.unity3d.player.UnityPlayer.this.sendSurfaceChangedEvent();
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(android.view.SurfaceHolder surfaceHolder) {
                com.unity3d.player.UnityPlayer.this.updateGLDisplay(0, surfaceHolder.getSurface());
                if (com.unity3d.player.UnityPlayer.this.m_PersistentUnitySurface != null) {
                    com.unity3d.player.UnityPlayer.this.m_PersistentUnitySurface.a(com.unity3d.player.UnityPlayer.this);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(android.view.SurfaceHolder surfaceHolder) {
                if (com.unity3d.player.UnityPlayer.this.m_PersistentUnitySurface != null) {
                    com.unity3d.player.UnityPlayer.this.m_PersistentUnitySurface.a(com.unity3d.player.UnityPlayer.this.mGlView);
                }
                com.unity3d.player.UnityPlayer.this.updateGLDisplay(0, null);
            }
        });
        surfaceView.setFocusable(true);
        surfaceView.setFocusableInTouchMode(true);
        return surfaceView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void DisableStaticSplashScreen() {
        runOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.18
            @Override // java.lang.Runnable
            public final void run() {
                com.unity3d.player.UnityPlayer unityPlayer = com.unity3d.player.UnityPlayer.this;
                unityPlayer.removeView(unityPlayer.m_SplashScreen);
                com.unity3d.player.UnityPlayer.this.m_SplashScreen = null;
            }
        });
    }

    private void EarlyEnableFullScreenIfEnabled() {
        android.view.View decorView;
        android.app.Activity activity = this.mActivity;
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        if ((getLaunchFullscreen() || this.mActivity.getIntent().getBooleanExtra("android.intent.extra.VR_LAUNCH", false)) && (decorView = this.mActivity.getWindow().getDecorView()) != null) {
            decorView.setSystemUiVisibility(7);
        }
    }

    private java.lang.String GetGlViewContentDescription(android.content.Context context) {
        return context.getResources().getString(context.getResources().getIdentifier("game_view_content_description", "string", context.getPackageName()));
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
        if (com.unity3d.player.m.c()) {
            try {
                nativeUnitySendMessage(str, str2, str3.getBytes("UTF-8"));
                return;
            } catch (java.io.UnsupportedEncodingException unused) {
                return;
            }
        }
        com.unity3d.player.f.Log(5, "Native libraries not loaded - dropping message for " + str + "." + str2);
    }

    private void checkResumePlayer() {
        android.app.Activity activity = this.mActivity;
        if (this.mState.e(activity != null ? com.unity3d.player.MultiWindowSupport.getAllowResizableWindow(activity) : false)) {
            this.mState.d(true);
            queueGLThreadEvent(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.3
                @Override // java.lang.Runnable
                public final void run() {
                    com.unity3d.player.UnityPlayer.this.nativeResume();
                    com.unity3d.player.UnityPlayer.this.runOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (com.unity3d.player.UnityPlayer.this.m_PersistentUnitySurface != null) {
                                com.unity3d.player.UnityPlayer.this.m_PersistentUnitySurface.b(com.unity3d.player.UnityPlayer.this);
                            }
                        }
                    });
                }
            });
            this.m_MainThread.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finish() {
        android.app.Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.mActivity.finish();
    }

    private boolean getARCoreEnabled() {
        try {
            return getApplicationInfo().metaData.getBoolean(ARCORE_ENABLE_METADATA_NAME);
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    private android.content.pm.ApplicationInfo getApplicationInfo() {
        return this.mContext.getPackageManager().getApplicationInfo(this.mContext.getPackageName(), 128);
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

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getSplashEnabled() {
        try {
            return getApplicationInfo().metaData.getBoolean(SPLASH_ENABLE_METADATA_NAME);
        } catch (java.lang.Exception unused) {
            return false;
        }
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

    private final native void initJni(android.content.Context context);

    private static java.lang.String loadNative(java.lang.String str) {
        java.lang.String str2 = str + "/libmain.so";
        try {
            try {
                try {
                    java.lang.System.load(str2);
                } catch (java.lang.SecurityException e2) {
                    return logLoadLibMainError(str2, e2.toString());
                }
            } catch (java.lang.UnsatisfiedLinkError e3) {
                return logLoadLibMainError(str2, e3.toString());
            }
        } catch (java.lang.UnsatisfiedLinkError unused) {
            java.lang.System.loadLibrary("main");
        }
        if (com.unity3d.player.NativeLoader.load(str)) {
            com.unity3d.player.m.a();
            return "";
        }
        com.unity3d.player.f.Log(6, "NativeLoader.load failure, Unity libraries were not loaded.");
        return "NativeLoader.load failure, Unity libraries were not loaded.";
    }

    private static java.lang.String logLoadLibMainError(java.lang.String str, java.lang.String str2) {
        java.lang.String str3 = "Failed to load 'libmain.so'\n\n" + str2;
        com.unity3d.player.f.Log(6, str3);
        return str3;
    }

    private final native void nativeApplicationUnload();

    private final native boolean nativeDone();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeFocusChanged(boolean z);

    private final native boolean nativeInjectEvent(android.view.InputEvent inputEvent);

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean nativeIsAutorotationOn();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeLowMemory();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeMuteMasterAudio(boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeOrientationChanged(int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean nativePause();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeRecreateGfxState(int i, android.view.Surface surface);

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean nativeRender();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeReportKeyboardConfigChanged();

    private final native void nativeRestartActivityIndicator();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeResume();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeSendSurfaceChangedEvent();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeSetInputArea(int i, int i2, int i3, int i4);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeSetInputSelection(int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeSetInputString(java.lang.String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeSetKeyboardIsVisible(boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeSetLaunchURL(java.lang.String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeSoftInputCanceled();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeSoftInputClosed();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeSoftInputLostFocus();

    private static native void nativeUnitySendMessage(java.lang.String str, java.lang.String str2, byte[] bArr);

    private void pauseUnity() {
        reportSoftInputStr(null, 1, true);
        if (this.mState.f()) {
            if (com.unity3d.player.m.c()) {
                final java.util.concurrent.Semaphore semaphore = new java.util.concurrent.Semaphore(0);
                this.m_MainThread.a(isFinishing() ? new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.23
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.unity3d.player.UnityPlayer.this.shutdown();
                        semaphore.release();
                    }
                } : new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.24
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!com.unity3d.player.UnityPlayer.this.nativePause()) {
                            semaphore.release();
                            return;
                        }
                        com.unity3d.player.UnityPlayer.this.mQuitting = true;
                        com.unity3d.player.UnityPlayer.this.shutdown();
                        semaphore.release(2);
                    }
                });
                try {
                    if (!semaphore.tryAcquire(4L, java.util.concurrent.TimeUnit.SECONDS)) {
                        com.unity3d.player.f.Log(5, "Timeout while trying to pause the Unity Engine.");
                    }
                } catch (java.lang.InterruptedException unused) {
                    com.unity3d.player.f.Log(5, "UI thread got interrupted while trying to pause the Unity Engine.");
                }
                if (semaphore.drainPermits() > 0) {
                    destroy();
                }
            }
            this.mState.d(false);
            this.mState.b(true);
            if (this.m_AddPhoneCallListener) {
                this.m_TelephonyManager.listen(this.m_PhoneCallListener, 0);
            }
        }
    }

    private static void preloadJavaPlugins() {
        try {
            java.lang.Class.forName("com.unity3d.JavaPluginPreloader");
        } catch (java.lang.ClassNotFoundException unused) {
        } catch (java.lang.LinkageError e2) {
            com.unity3d.player.f.Log(6, "Java class preloading failed: " + e2.getMessage());
        }
    }

    private void queueGLThreadEvent(com.unity3d.player.UnityPlayer.f fVar) {
        if (isFinishing()) {
            return;
        }
        queueGLThreadEvent((java.lang.Runnable) fVar);
    }

    private void queueGLThreadEvent(java.lang.Runnable runnable) {
        if (com.unity3d.player.m.c()) {
            if (java.lang.Thread.currentThread() == this.m_MainThread) {
                runnable.run();
            } else {
                this.m_Events.add(runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendSurfaceChangedEvent() {
        if (com.unity3d.player.m.c() && this.mState.e()) {
            this.m_MainThread.d(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.20
                @Override // java.lang.Runnable
                public final void run() {
                    com.unity3d.player.UnityPlayer.this.nativeSendSurfaceChangedEvent();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shutdown() {
        this.mProcessKillRequested = nativeDone();
        this.mState.c(false);
    }

    private void swapViews(android.view.View view, android.view.View view2) {
        boolean z;
        if (this.mState.d()) {
            z = false;
        } else {
            pause();
            z = true;
        }
        if (view != null) {
            android.view.ViewParent parent = view.getParent();
            if (!(parent instanceof com.unity3d.player.UnityPlayer) || ((com.unity3d.player.UnityPlayer) parent) != this) {
                if (parent instanceof android.view.ViewGroup) {
                    ((android.view.ViewGroup) parent).removeView(view);
                }
                addView(view);
                bringChildToFront(view);
                view.setVisibility(0);
            }
        }
        if (view2 != null && view2.getParent() == this) {
            view2.setVisibility(8);
            removeView(view2);
        }
        if (z) {
            resume();
        }
    }

    private static void unloadNative() {
        if (com.unity3d.player.m.c()) {
            if (!com.unity3d.player.NativeLoader.unload()) {
                throw new java.lang.UnsatisfiedLinkError("Unable to unload libraries from libmain.so");
            }
            com.unity3d.player.m.b();
        }
    }

    private boolean updateDisplayInternal(final int i, final android.view.Surface surface) {
        if (!com.unity3d.player.m.c() || !this.mState.e()) {
            return false;
        }
        final java.util.concurrent.Semaphore semaphore = new java.util.concurrent.Semaphore(0);
        java.lang.Runnable runnable = new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.21
            @Override // java.lang.Runnable
            public final void run() {
                com.unity3d.player.UnityPlayer.this.nativeRecreateGfxState(i, surface);
                semaphore.release();
            }
        };
        if (i == 0) {
            com.unity3d.player.UnityPlayer.e eVar = this.m_MainThread;
            if (surface == null) {
                eVar.b(runnable);
            } else {
                eVar.c(runnable);
            }
        } else {
            runnable.run();
        }
        if (surface != null || i != 0) {
            return true;
        }
        try {
            if (semaphore.tryAcquire(4L, java.util.concurrent.TimeUnit.SECONDS)) {
                return true;
            }
            com.unity3d.player.f.Log(5, "Timeout while trying detaching primary window.");
            return true;
        } catch (java.lang.InterruptedException unused) {
            com.unity3d.player.f.Log(5, "UI thread got interrupted while trying to detach the primary window from the Unity Engine.");
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateGLDisplay(int i, android.view.Surface surface) {
        if (this.mMainDisplayOverride) {
            return;
        }
        updateDisplayInternal(i, surface);
    }

    protected void addPhoneCallListener() {
        this.m_AddPhoneCallListener = true;
        this.m_TelephonyManager.listen(this.m_PhoneCallListener, 32);
    }

    public boolean addViewToPlayer(android.view.View view, boolean z) {
        swapViews(view, z ? this.mGlView : null);
        boolean z2 = true;
        boolean z3 = view.getParent() == this;
        boolean z4 = z && this.mGlView.getParent() == null;
        boolean z5 = this.mGlView.getParent() == this;
        if (!z3 || (!z4 && !z5)) {
            z2 = false;
        }
        if (!z2) {
            if (!z3) {
                com.unity3d.player.f.Log(6, "addViewToPlayer: Failure adding view to hierarchy");
            }
            if (!z4 && !z5) {
                com.unity3d.player.f.Log(6, "addViewToPlayer: Failure removing old view from hierarchy");
            }
        }
        return z2;
    }

    public void configurationChanged(android.content.res.Configuration configuration) {
        android.view.SurfaceView surfaceView = this.mGlView;
        if (surfaceView instanceof android.view.SurfaceView) {
            surfaceView.getHolder().setSizeFromLayout();
        }
        com.unity3d.player.o oVar = this.mVideoPlayerProxy;
        if (oVar != null) {
            oVar.c();
        }
    }

    public void destroy() {
        com.unity3d.player.h hVar = this.m_PersistentUnitySurface;
        if (hVar != null) {
            hVar.a();
            this.m_PersistentUnitySurface = null;
        }
        com.unity3d.player.Camera2Wrapper camera2Wrapper = this.m_Camera2Wrapper;
        if (camera2Wrapper != null) {
            camera2Wrapper.a();
            this.m_Camera2Wrapper = null;
        }
        com.unity3d.player.HFPStatus hFPStatus = this.m_HFPStatus;
        if (hFPStatus != null) {
            hFPStatus.a();
            this.m_HFPStatus = null;
        }
        com.unity3d.player.NetworkConnectivity networkConnectivity = this.m_NetworkConnectivity;
        if (networkConnectivity != null) {
            networkConnectivity.b();
            this.m_NetworkConnectivity = null;
        }
        this.mQuitting = true;
        if (!this.mState.d()) {
            pause();
        }
        this.m_MainThread.a();
        try {
            this.m_MainThread.join(4000L);
        } catch (java.lang.InterruptedException unused) {
            this.m_MainThread.interrupt();
        }
        android.content.BroadcastReceiver broadcastReceiver = this.mKillingIsMyBusiness;
        if (broadcastReceiver != null) {
            this.mContext.unregisterReceiver(broadcastReceiver);
        }
        this.mKillingIsMyBusiness = null;
        if (com.unity3d.player.m.c()) {
            removeAllViews();
        }
        if (this.mProcessKillRequested) {
            this.m_UnityPlayerLifecycleEvents.onUnityPlayerQuitted();
            kill();
        }
        unloadNative();
    }

    protected void disableLogger() {
        com.unity3d.player.f.a = true;
    }

    public boolean displayChanged(int i, android.view.Surface surface) {
        if (i == 0) {
            this.mMainDisplayOverride = surface != null;
            runOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.22
                @Override // java.lang.Runnable
                public final void run() {
                    if (com.unity3d.player.UnityPlayer.this.mMainDisplayOverride) {
                        com.unity3d.player.UnityPlayer unityPlayer = com.unity3d.player.UnityPlayer.this;
                        unityPlayer.removeView(unityPlayer.mGlView);
                    } else {
                        com.unity3d.player.UnityPlayer unityPlayer2 = com.unity3d.player.UnityPlayer.this;
                        unityPlayer2.addView(unityPlayer2.mGlView);
                    }
                }
            });
        }
        return updateDisplayInternal(i, surface);
    }

    protected void executeGLThreadJobs() {
        while (true) {
            java.lang.Runnable runnable = (java.lang.Runnable) this.m_Events.poll();
            if (runnable == null) {
                return;
            } else {
                runnable.run();
            }
        }
    }

    protected java.lang.String getClipboardText() {
        android.content.ClipData primaryClip = this.m_ClipboardManager.getPrimaryClip();
        return primaryClip != null ? primaryClip.getItemAt(0).coerceToText(this.mContext).toString() : "";
    }

    protected java.lang.String getKeyboardLayout() {
        com.unity3d.player.i iVar = this.mSoftInputDialog;
        if (iVar == null) {
            return null;
        }
        return iVar.a();
    }

    protected java.lang.String getLaunchURL() {
        android.net.Uri uri = this.m_launchUri;
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }

    protected int getNetworkConnectivity() {
        if (!com.unity3d.player.PlatformSupport.NOUGAT_SUPPORT) {
            return 0;
        }
        if (this.m_NetworkConnectivity == null) {
            this.m_NetworkConnectivity = new com.unity3d.player.NetworkConnectivity(this.mContext);
        }
        return this.m_NetworkConnectivity.a();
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

    public android.os.Bundle getSettings() {
        return android.os.Bundle.EMPTY;
    }

    protected int getSplashMode() {
        try {
            return getApplicationInfo().metaData.getInt(SPLASH_MODE_METADATA_NAME);
        } catch (java.lang.Exception unused) {
            return 0;
        }
    }

    protected int getUaaLLaunchProcessType() {
        java.lang.String processName = getProcessName();
        return (processName == null || processName.equals(this.mContext.getPackageName())) ? 0 : 1;
    }

    public android.view.View getView() {
        return this;
    }

    protected void hideSoftInput() {
        postOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.5
            @Override // java.lang.Runnable
            public final void run() {
                com.unity3d.player.UnityPlayer.this.reportSoftInputArea(new android.graphics.Rect());
                com.unity3d.player.UnityPlayer.this.reportSoftInputIsVisible(false);
                if (com.unity3d.player.UnityPlayer.this.mSoftInputDialog != null) {
                    com.unity3d.player.UnityPlayer.this.mSoftInputDialog.dismiss();
                    com.unity3d.player.UnityPlayer.this.mSoftInputDialog = null;
                    com.unity3d.player.UnityPlayer.this.nativeReportKeyboardConfigChanged();
                }
            }
        });
    }

    public void init(int i, boolean z) {
    }

    protected boolean initializeGoogleAr() {
        if (this.m_ARCoreApi != null || this.mActivity == null || !getARCoreEnabled()) {
            return false;
        }
        com.unity3d.player.GoogleARCoreApi googleARCoreApi = new com.unity3d.player.GoogleARCoreApi();
        this.m_ARCoreApi = googleARCoreApi;
        googleARCoreApi.initializeARCore(this.mActivity);
        if (this.mState.d()) {
            return false;
        }
        this.m_ARCoreApi.resumeARCore();
        return false;
    }

    public boolean injectEvent(android.view.InputEvent inputEvent) {
        if (com.unity3d.player.m.c()) {
            return nativeInjectEvent(inputEvent);
        }
        return false;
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

    protected boolean isUaaLUseCase() {
        java.lang.String callingPackage;
        android.app.Activity activity = this.mActivity;
        return (activity == null || (callingPackage = activity.getCallingPackage()) == null || !callingPackage.equals(this.mContext.getPackageName())) ? false : true;
    }

    protected void kill() {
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

    public void lowMemory() {
        if (com.unity3d.player.m.c()) {
            queueGLThreadEvent(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.2
                @Override // java.lang.Runnable
                public final void run() {
                    com.unity3d.player.UnityPlayer.this.nativeLowMemory();
                }
            });
        }
    }

    public void newIntent(android.content.Intent intent) {
        this.m_launchUri = intent.getData();
        this.m_MainThread.e();
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(android.view.MotionEvent motionEvent) {
        return injectEvent(motionEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, android.view.KeyEvent keyEvent) {
        return injectEvent(keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, android.view.KeyEvent keyEvent) {
        return injectEvent(keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int i, int i2, android.view.KeyEvent keyEvent) {
        return injectEvent(keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, android.view.KeyEvent keyEvent) {
        return injectEvent(keyEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent motionEvent) {
        return injectEvent(motionEvent);
    }

    @Override // com.unity3d.player.IUnityPlayerLifecycleEvents
    public void onUnityPlayerQuitted() {
    }

    @Override // com.unity3d.player.IUnityPlayerLifecycleEvents
    public void onUnityPlayerUnloaded() {
    }

    public void pause() {
        com.unity3d.player.GoogleARCoreApi googleARCoreApi = this.m_ARCoreApi;
        if (googleARCoreApi != null) {
            googleARCoreApi.pauseARCore();
        }
        com.unity3d.player.o oVar = this.mVideoPlayerProxy;
        if (oVar != null) {
            oVar.a();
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
        pauseUnity();
    }

    protected void pauseJavaAndCallUnloadCallback() {
        runOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.16
            @Override // java.lang.Runnable
            public final void run() {
                com.unity3d.player.UnityPlayer.this.pause();
                com.unity3d.player.UnityPlayer.this.windowFocusChanged(false);
                com.unity3d.player.UnityPlayer.this.m_UnityPlayerLifecycleEvents.onUnityPlayerUnloaded();
            }
        });
    }

    void postOnUiThread(java.lang.Runnable runnable) {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(runnable);
    }

    public void quit() {
        destroy();
    }

    public void removeViewFromPlayer(android.view.View view) {
        swapViews(this.mGlView, view);
        boolean z = view.getParent() == null;
        boolean z2 = this.mGlView.getParent() == this;
        if (z && z2) {
            return;
        }
        if (!z) {
            com.unity3d.player.f.Log(6, "removeViewFromPlayer: Failure removing view from hierarchy");
        }
        if (z2) {
            return;
        }
        com.unity3d.player.f.Log(6, "removeVireFromPlayer: Failure agging old view to hierarchy");
    }

    public void reportError(java.lang.String str, java.lang.String str2) {
        com.unity3d.player.f.Log(6, str + ": " + str2);
    }

    protected void reportSoftInputArea(final android.graphics.Rect rect) {
        queueGLThreadEvent(new com.unity3d.player.UnityPlayer.f() { // from class: com.unity3d.player.UnityPlayer.12
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(com.unity3d.player.UnityPlayer.this, (byte) 0);
            }

            @Override // com.unity3d.player.UnityPlayer.f
            public final void a() {
                com.unity3d.player.UnityPlayer.this.nativeSetInputArea(rect.left, rect.top, rect.right, rect.bottom);
            }
        });
    }

    protected void reportSoftInputIsVisible(final boolean z) {
        queueGLThreadEvent(new com.unity3d.player.UnityPlayer.f() { // from class: com.unity3d.player.UnityPlayer.13
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(com.unity3d.player.UnityPlayer.this, (byte) 0);
            }

            @Override // com.unity3d.player.UnityPlayer.f
            public final void a() {
                com.unity3d.player.UnityPlayer.this.nativeSetKeyboardIsVisible(z);
            }
        });
    }

    protected void reportSoftInputSelection(final int i, final int i2) {
        queueGLThreadEvent(new com.unity3d.player.UnityPlayer.f() { // from class: com.unity3d.player.UnityPlayer.11
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(com.unity3d.player.UnityPlayer.this, (byte) 0);
            }

            @Override // com.unity3d.player.UnityPlayer.f
            public final void a() {
                com.unity3d.player.UnityPlayer.this.nativeSetInputSelection(i, i2);
            }
        });
    }

    protected void reportSoftInputStr(final java.lang.String str, final int i, final boolean z) {
        if (i == 1) {
            hideSoftInput();
        }
        queueGLThreadEvent(new com.unity3d.player.UnityPlayer.f() { // from class: com.unity3d.player.UnityPlayer.10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(com.unity3d.player.UnityPlayer.this, (byte) 0);
            }

            @Override // com.unity3d.player.UnityPlayer.f
            public final void a() {
                if (z) {
                    com.unity3d.player.UnityPlayer.this.nativeSoftInputCanceled();
                } else {
                    java.lang.String str2 = str;
                    if (str2 != null) {
                        com.unity3d.player.UnityPlayer.this.nativeSetInputString(str2);
                    }
                }
                if (i == 1) {
                    com.unity3d.player.UnityPlayer.this.nativeSoftInputClosed();
                }
            }
        });
    }

    protected void requestUserAuthorization(java.lang.String str) {
        if (str == null || str.isEmpty() || this.mActivity == null) {
            return;
        }
        com.unity3d.player.UnityPermissions.ModalWaitForPermissionResponse modalWaitForPermissionResponse = new com.unity3d.player.UnityPermissions.ModalWaitForPermissionResponse();
        com.unity3d.player.UnityPermissions.requestUserPermissions(this.mActivity, new java.lang.String[]{str}, modalWaitForPermissionResponse);
        modalWaitForPermissionResponse.waitForResponse();
    }

    public void resume() {
        com.unity3d.player.GoogleARCoreApi googleARCoreApi = this.m_ARCoreApi;
        if (googleARCoreApi != null) {
            googleARCoreApi.resumeARCore();
        }
        this.mState.b(false);
        com.unity3d.player.o oVar = this.mVideoPlayerProxy;
        if (oVar != null) {
            oVar.b();
        }
        checkResumePlayer();
        if (com.unity3d.player.m.c()) {
            nativeRestartActivityIndicator();
        }
        if (this.m_AudioVolumeHandler == null) {
            this.m_AudioVolumeHandler = new com.unity3d.player.AudioVolumeHandler(this.mContext);
        }
        if (this.m_OrientationLockListener == null && com.unity3d.player.m.c()) {
            this.m_OrientationLockListener = new com.unity3d.player.OrientationLockListener(this.mContext);
        }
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

    protected void setCharacterLimit(final int i) {
        runOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.7
            @Override // java.lang.Runnable
            public final void run() {
                if (com.unity3d.player.UnityPlayer.this.mSoftInputDialog != null) {
                    com.unity3d.player.UnityPlayer.this.mSoftInputDialog.a(i);
                }
            }
        });
    }

    protected void setClipboardText(java.lang.String str) {
        this.m_ClipboardManager.setPrimaryClip(android.content.ClipData.newPlainText("Text", str));
    }

    protected void setHideInputField(final boolean z) {
        runOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.8
            @Override // java.lang.Runnable
            public final void run() {
                if (com.unity3d.player.UnityPlayer.this.mSoftInputDialog != null) {
                    com.unity3d.player.UnityPlayer.this.mSoftInputDialog.a(z);
                }
            }
        });
    }

    protected void setSelection(final int i, final int i2) {
        runOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.9
            @Override // java.lang.Runnable
            public final void run() {
                if (com.unity3d.player.UnityPlayer.this.mSoftInputDialog != null) {
                    com.unity3d.player.UnityPlayer.this.mSoftInputDialog.a(i, i2);
                }
            }
        });
    }

    protected void setSoftInputStr(final java.lang.String str) {
        runOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.6
            @Override // java.lang.Runnable
            public final void run() {
                if (com.unity3d.player.UnityPlayer.this.mSoftInputDialog == null || str == null) {
                    return;
                }
                com.unity3d.player.UnityPlayer.this.mSoftInputDialog.a(str);
            }
        });
    }

    protected void showSoftInput(final java.lang.String str, final int i, final boolean z, final boolean z2, final boolean z3, final boolean z4, final java.lang.String str2, final int i2, final boolean z5, final boolean z6) {
        postOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.4
            @Override // java.lang.Runnable
            public final void run() {
                com.unity3d.player.UnityPlayer.this.mSoftInputDialog = new com.unity3d.player.i(com.unity3d.player.UnityPlayer.this.mContext, this, str, i, z, z2, z3, str2, i2, z5, z6);
                com.unity3d.player.UnityPlayer.this.mSoftInputDialog.setOnCancelListener(new android.content.DialogInterface.OnCancelListener() { // from class: com.unity3d.player.UnityPlayer.4.1
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(android.content.DialogInterface dialogInterface) {
                        com.unity3d.player.UnityPlayer.this.nativeSoftInputLostFocus();
                        com.unity3d.player.UnityPlayer.this.reportSoftInputStr(null, 1, false);
                    }
                });
                com.unity3d.player.UnityPlayer.this.mSoftInputDialog.show();
                com.unity3d.player.UnityPlayer.this.nativeReportKeyboardConfigChanged();
            }
        });
    }

    protected boolean showVideoPlayer(java.lang.String str, int i, int i2, int i3, boolean z, int i4, int i5) {
        if (this.mVideoPlayerProxy == null) {
            this.mVideoPlayerProxy = new com.unity3d.player.o(this);
        }
        boolean zA = this.mVideoPlayerProxy.a(this.mContext, str, i, i2, i3, z, i4, i5, new com.unity3d.player.o.a() { // from class: com.unity3d.player.UnityPlayer.14
            @Override // com.unity3d.player.o.a
            public final void a() {
                com.unity3d.player.UnityPlayer.this.mVideoPlayerProxy = null;
            }
        });
        if (zA) {
            runOnUiThread(new java.lang.Runnable() { // from class: com.unity3d.player.UnityPlayer.15
                @Override // java.lang.Runnable
                public final void run() {
                    if (!com.unity3d.player.UnityPlayer.this.nativeIsAutorotationOn() || com.unity3d.player.UnityPlayer.this.mActivity == null) {
                        return;
                    }
                    ((android.app.Activity) com.unity3d.player.UnityPlayer.this.mContext).setRequestedOrientation(com.unity3d.player.UnityPlayer.this.mInitialScreenOrientation);
                }
            });
        }
        return zA;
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
            android.view.OrientationEventListener orientationEventListener = new android.view.OrientationEventListener(this.mContext, i) { // from class: com.unity3d.player.UnityPlayer.17
                @Override // android.view.OrientationEventListener
                public final void onOrientationChanged(int i2) {
                    com.unity3d.player.UnityPlayer.this.m_MainThread.a(com.unity3d.player.UnityPlayer.this.mNaturalOrientation, i2);
                }
            };
            this.mOrientationListener = orientationEventListener;
            if (orientationEventListener.canDetectOrientation()) {
                this.mOrientationListener.enable();
                return true;
            }
            str = "Orientation Listener cannot detect orientation.";
        }
        com.unity3d.player.f.Log(5, str);
        return false;
    }

    public boolean stopOrientationListener() {
        android.view.OrientationEventListener orientationEventListener = this.mOrientationListener;
        if (orientationEventListener == null) {
            com.unity3d.player.f.Log(5, "Orientation Listener was not started.");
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

    public void unload() {
        nativeApplicationUnload();
    }

    public void windowFocusChanged(boolean z) {
        this.mState.a(z);
        if (this.mState.e()) {
            com.unity3d.player.i iVar = this.mSoftInputDialog;
            if (iVar == null || iVar.a) {
                if (z) {
                    this.m_MainThread.c();
                } else {
                    this.m_MainThread.d();
                }
                checkResumePlayer();
            }
        }
    }
}
