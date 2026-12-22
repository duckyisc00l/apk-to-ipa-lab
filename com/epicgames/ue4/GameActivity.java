package com.epicgames.ue4;

/* JADX INFO: loaded from: classes2.dex */
public class GameActivity extends android.app.NativeActivity implements android.view.SurfaceHolder.Callback2, com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks, com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener, android.hardware.SensorEventListener, com.epicgames.ue4.Logger.ILoggerCallback, android.content.ComponentCallbacks2 {
    private static final int ANDROID_CPU_FAMILY_ARM = 1;
    private static final int ANDROID_CPU_FAMILY_ARM64 = 4;
    private static final int ANDROID_CPU_FAMILY_MIPS = 3;
    private static final int ANDROID_CPU_FAMILY_MIPS64 = 6;
    private static final int ANDROID_CPU_FAMILY_UNKNOWN = 0;
    private static final int ANDROID_CPU_FAMILY_X86 = 2;
    private static final int ANDROID_CPU_FAMILY_X86_64 = 5;
    private static final int CONFIGRULES_STATE_EXECFALSE = 3;
    private static final int CONFIGRULES_STATE_EXECTRUE = 1;
    private static final int CONFIGRULES_STATE_FINDELSE = 2;
    private static final int CONFIGRULES_STATE_FINDEND = 4;
    private static final int CONFIGRULES_STATE_RUN = 0;
    private static final int CONNECTION_TYPE_AIRPLANEMODE = 1;
    private static final int CONNECTION_TYPE_BLUETOOTH = 6;
    private static final int CONNECTION_TYPE_CELL = 3;
    private static final int CONNECTION_TYPE_ETHERNET = 2;
    private static final int CONNECTION_TYPE_NONE = 0;
    private static final int CONNECTION_TYPE_WIFI = 4;
    private static final int CONNECTION_TYPE_WIMAX = 5;
    private static final java.lang.String DIALOG_ERROR = "dialog_error";
    public static final int DOWNLOAD_ACTIVITY_ID = 80001;
    public static final int DOWNLOAD_COMPLETED_OK = 2;
    public static final int DOWNLOAD_FAILED = 4;
    public static final int DOWNLOAD_FILES_PRESENT = 1;
    public static final int DOWNLOAD_INVALID = 5;
    public static final int DOWNLOAD_NO_PLAY_KEY = 6;
    public static final int DOWNLOAD_NO_RETURN_CODE = 0;
    public static final java.lang.String DOWNLOAD_RETURN_NAME = "Result";
    public static final int DOWNLOAD_USER_QUIT = 3;
    private static final int GOOGLE_SERVICES_REQUEST_RESOLVE_ERROR = 1001;
    private static final int MemoryAdvisorPollDelayMs = 5000;
    private static final int MemoryAdvisorStateDecreaseDelayMs = 10000;
    private static final int PLAY_SERVICES_DIALOG_ID = 1;
    private static final int ProcessMemoryInfoPollDelayMs = 10000;
    static final float SampleDecayRate = 0.85f;
    static android.os.Bundle _bundle = null;
    static android.os.Bundle _extrasBundle = null;
    public static final int checkLastVirtualKeyboardCommandDelay = 500;
    private static android.content.ClipboardManager clipboardManager = null;
    public static final int lastVirtualKeyboardCommandDelay = 200;
    private android.content.res.AssetManager AssetManagerReference;
    private java.lang.String[] CachedQueryProductIDs;
    public java.lang.String ExternalFilesDir;
    private com.epicgames.ue4.StoreHelper IapStoreHelper;
    public java.lang.String InternalFilesDir;
    private long LastMemAdvisorStateUpdateTime;
    private long LastMemoryInfoPollTime;
    private com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor MemAdvisor;
    private android.view.SurfaceView MySurfaceView;
    public int UsedMemory;
    private android.hardware.Sensor accelerometer;
    android.widget.LinearLayout activityLayout;
    private android.widget.LinearLayout adLayout;
    private android.widget.PopupWindow adPopupWindow;
    private com.google.android.gms.ads.AdView adView;
    private boolean bKeyboardShowing;
    android.app.AlertDialog consoleAlert;
    android.widget.LinearLayout consoleAlertLayout;
    com.epicgames.ue4.ConsoleCmdReceiver consoleCmdReceiver;
    com.epicgames.ue4.GameActivity.ConsoleKeyboardInput consoleInputBox;
    android.widget.Spinner consoleSpinner;
    private android.widget.FrameLayout containerFrameLayout;
    private com.google.android.gms.common.api.GoogleApiClient googleClient;
    private android.hardware.Sensor gyroscope;
    private com.google.android.gms.ads.InterstitialAd interstitialAd;
    private com.google.android.gms.ads.AdRequest interstitialAdRequest;
    protected android.app.ProgressDialog mProgressDialog;
    protected android.app.Dialog mSplashDialog;
    private android.hardware.Sensor magnetometer;
    private android.view.View mainDecorView;
    private android.graphics.Rect mainDecorViewRect;
    private android.view.View mainView;
    private android.os.Handler memoryHandler;
    private android.os.HandlerThread memoryHandlerThread;
    private java.lang.Runnable memoryRunnable;
    com.epicgames.ue4.GameActivity.VirtualKeyboardInput newVirtualKeyboardInput;
    private android.hardware.SensorManager sensorManager;
    android.app.AlertDialog virtualKeyboardAlert;
    private android.os.Handler virtualKeyboardHandler;
    android.widget.EditText virtualKeyboardInputBox;
    java.lang.String virtualKeyboardInputContent;
    int virtualKeyboardInputType;
    private android.widget.LinearLayout virtualKeyboardLayout;
    java.lang.String virtualKeyboardPreviousContents;
    static boolean first_acceleration_sample = true;
    static float[] current_accelerometer = {0.0f, 0.0f, 0.0f};
    static float[] current_gyroscope = {0.0f, 0.0f, 0.0f};
    static float[] current_magnetometer = {0.0f, 0.0f, 0.0f};
    static float[] filtered_gravity = {0.0f, 0.0f, 0.0f};
    static float[] last_gravity = {0.0f, 0.0f, 0.0f};
    static float[] last_tilt = {0.0f, 0.0f, 0.0f};
    static float[] current_rotation_rate = {0.0f, 0.0f, 0.0f};
    static float[] current_gravity = {0.0f, 0.0f, 0.0f};
    static float[] current_acceleration = {0.0f, 0.0f, 0.0f};
    public static com.epicgames.ue4.Logger Log = new com.epicgames.ue4.Logger("UE4", "GameActivity");
    public static com.epicgames.ue4.GameActivity.VirtualKeyboardCommand lastVirtualKeyboardCommand = com.epicgames.ue4.GameActivity.VirtualKeyboardCommand.VK_CMD_NONE;
    public static final boolean bSamsungDevice = android.os.Build.MANUFACTURER.equals("samsung");
    static com.epicgames.ue4.GameActivity _activity = null;
    private static final java.lang.String[] CONSOLE_SPINNER_ITEMS = {"Common Console Commands", "stat FPS", "stat Anim", "stat OpenGLRHI", "stat VulkanRHI", "stat DumpEvents", "stat DumpFrame", "stat DumpHitches", "stat Engine", "stat Game", "stat Grouped", "stat Hitches", "stat InitViews", "stat LightRendering", "stat Memory", "stat Particles", "stat SceneRendering", "stat SceneUpdate", "stat ShadowRendering", "stat Slow", "stat Streaming", "stat StreamingDetails", "stat Unit", "stat UnitGraph", "stat StartFile", "stat StopFile", "GameVer", "show PostProcessing", "stat AndroidCPU"};
    private static int PackageDataInsideApkValue = -1;
    private static int HasOBBFiles = -1;
    private static java.lang.String appPackageName = "";
    public static boolean bSupportedDevice = true;
    public static final int ANDROID_BUILD_VERSION = android.os.Build.VERSION.SDK_INT;
    private static final com.epicgames.ue4.GameActivity.DeviceInfoData[] DeviceInfoList = {new com.epicgames.ue4.GameActivity.DeviceInfoData(1256, 40960, "Samsung Game Pad EI-GP20"), new com.epicgames.ue4.GameActivity.DeviceInfoData(2389, 29187, "NVIDIA Corporation NVIDIA Controller v01.01"), new com.epicgames.ue4.GameActivity.DeviceInfoData(2389, 29200, "NVIDIA Corporation NVIDIA Controller v01.03"), new com.epicgames.ue4.GameActivity.DeviceInfoData(6473, 1028, "Amazon Fire TV Remote"), new com.epicgames.ue4.GameActivity.DeviceInfoData(6473, 1030, "Amazon Fire Game Controller"), new com.epicgames.ue4.GameActivity.DeviceInfoData(1848, 21091, "Mad Catz C.T.R.L.R (Smart)"), new com.epicgames.ue4.GameActivity.DeviceInfoData(1848, 21094, "Mad Catz C.T.R.L.R"), new com.epicgames.ue4.GameActivity.DeviceInfoData(1118, 654, "Xbox Wired Controller"), new com.epicgames.ue4.GameActivity.DeviceInfoData(1118, 736, "Xbox Wireless Controller"), new com.epicgames.ue4.GameActivity.DeviceInfoData(1118, com.google.android.gms.nearby.messages.NearbyMessagesStatusCodes.BLE_ADVERTISING_UNSUPPORTED, "Xbox Elite Wireless Controller"), new com.epicgames.ue4.GameActivity.DeviceInfoData(273, 5145, "SteelSeries Stratus XL"), new com.epicgames.ue4.GameActivity.DeviceInfoData(1356, 1476, "PS4 Wireless Controller"), new com.epicgames.ue4.GameActivity.DeviceInfoData(1356, 2508, "PS4 Wireless Controller (v2)"), new com.epicgames.ue4.GameActivity.DeviceInfoData(1356, 3302, "PS5 Wireless Controller"), new com.epicgames.ue4.GameActivity.DeviceInfoData(1452, 1386, "glap QXPGP001"), new com.epicgames.ue4.GameActivity.DeviceInfoData(1155, 22352, "STMicroelectronics Lenovo GamePad"), new com.epicgames.ue4.GameActivity.DeviceInfoData(5426, 1797, "Razer Razer Claire T1 Wired")};
    public int VersionCode = 0;
    private boolean bAllowIMU = true;
    private android.graphics.Rect safezone = new android.graphics.Rect(0, 0, 0, 0);
    private android.graphics.RectF safezoneF = new android.graphics.RectF(0.0f, 0.0f, 0.0f, 0.0f);
    private final float[] rotationMatrix = new float[9];
    private final float[] orientationAngles = new float[3];
    boolean bSensorDataUpdated = false;
    float[] current_tilt = {0.0f, 0.0f, 0.0f};
    private int noActionAnimID = -1;
    private boolean bHaveParsedCommandline = false;
    public java.lang.String CommandLineFull = "";
    public java.util.ArrayList<java.lang.String> CommandLineArguments = new java.util.ArrayList<>();
    public java.util.HashMap<java.lang.String, java.lang.String> CommandLineFlags = new java.util.HashMap<>();
    java.lang.String EngineBranch = "UE4";
    java.lang.String ProjectVersion = "1.0.0";
    private boolean bKeepScreenOn = false;
    private int NumTimesScreenCaptureDisabled = 0;
    int DepthBufferPreference = 0;
    private boolean HasAllFiles = false;
    public boolean VerifyOBBOnStartUp = false;
    private boolean UseExternalFilesDir = false;
    private boolean PublicLogFiles = false;
    private boolean InitCompletedOK = false;
    private boolean bConfigRulesError = false;
    private java.lang.String ConfigRulesStatus = "UNSET";
    private android.app.AlertDialog ForceGameDialog = null;
    private boolean bForceGameEndWithError = false;
    private boolean bForceGameEndWithWarning = false;
    private java.lang.String ForceExitCaption = "";
    private java.lang.String ForceExitMessage = "";
    private java.lang.String ForceExitQuitButtonText = "";
    private java.lang.String ForceExitHelpButtonText = "";
    private java.lang.String ForceExitContinueButtonText = "";
    private java.lang.String ForceExitUpdateButtonText = "";
    private java.lang.String ForceExitLink = "";
    private boolean SplashScreenLaunch = false;
    private boolean UseDisplayCutout = false;
    private boolean ShouldHideUI = false;
    private boolean IsForDistribution = false;
    private java.lang.String BuildConfiguration = "";
    private boolean IsInVRMode = false;
    private boolean bUsesVrKeyboard = false;
    private boolean bUseSurfaceView = false;
    private int DesiredHolderWidth = 0;
    private int DesiredHolderHeight = 0;
    private int VulkanVersion = 0;
    private int VulkanLevel = 0;
    private java.lang.String VulkanVersionString = com.google.ads.AdRequest.VERSION;
    private boolean bSupportsVulkan = false;
    public java.lang.String OpenGLVendor = "";
    public java.lang.String OpenGLDevice = "";
    public java.lang.String OpenGLVersion = "";
    public java.lang.String OpenGLDriver = "";
    public java.lang.String TextureFormats = "ETC1";
    public boolean bSupportsFloatingPointRenderTargets = false;
    private java.lang.String EGLErrorStatus = "UNSET";
    private boolean localNotificationAppLaunched = false;
    private java.lang.String localNotificationLaunchActivationEvent = "";
    private int localNotificationLaunchFireDate = 0;
    private com.epicgames.ue4.GameActivity.EAlertDialogType CurrentDialogType = com.epicgames.ue4.GameActivity.EAlertDialogType.None;
    private com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor.MemoryState MemState = com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor.MemoryState.UNKNOWN;
    com.epicgames.ue4.GooglePlayStoreHelper.PurchaseLaunchCallback purchaseLaunchCallback = null;
    public boolean PackagedForOculusMobile = false;
    private boolean adInit = false;
    private int adGravity = 48;
    private boolean isInterstitialAdLoaded = false;
    private boolean isInterstitialAdRequested = false;
    private java.lang.String advertisingID = null;
    private boolean adWantsToBeShown = false;
    private boolean adIsAvailable = false;
    private boolean adIsRequested = false;
    private com.epicgames.ue4.GameActivity.GetAdvertisingIdTask AdTask = null;
    private android.os.Handler mRestoreImmersiveModeHandler = new android.os.Handler();
    private java.lang.Runnable restoreImmersiveModeRunnable = new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.18
        @Override // java.lang.Runnable
        public void run() {
            com.epicgames.ue4.GameActivity.this.restoreTransparentBars();
        }
    };

    enum EAlertDialogType {
        None,
        Console,
        Keyboard
    }

    public enum VirtualKeyboardCommand {
        VK_CMD_NONE,
        VK_CMD_SHOW,
        VK_CMD_HIDE
    }

    public native void nativeConsoleCommand(java.lang.String str);

    public native int nativeGetCPUFamily();

    public native void nativeGoogleClientConnectCompleted(boolean z, java.lang.String str);

    public native void nativeHandleSensorEvents(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4);

    public native void nativeInitHMDs();

    public native boolean nativeIsShippingBuild();

    public native void nativeOnActivityResult(com.epicgames.ue4.GameActivity gameActivity, int i, int i2, android.content.Intent intent);

    public native void nativeOnConfigurationChanged(boolean z);

    public native void nativeOnInitialDownloadCompleted();

    public native void nativeOnInitialDownloadStarted();

    public native void nativeOnThermalStatusChangedListener(int i);

    public native void nativeOnTrimMemory(int i);

    public native void nativeResumeMainInit();

    public native void nativeSetAffinityInfo(boolean z, int i, int i2);

    public native void nativeSetAndroidStartupState(boolean z);

    public native void nativeSetAndroidVersionInformation(java.lang.String str, int i, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5);

    public native void nativeSetConfigRulesVariables(java.lang.String[] strArr);

    public native void nativeSetGlobalActivity(boolean z, boolean z2, java.lang.String str, java.lang.String str2, boolean z3, java.lang.String str3);

    public native void nativeSetMemoryAdvisorState(int i, int i2, int i3);

    public native void nativeSetObbFilePaths(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4);

    public native void nativeSetObbInfo(java.lang.String str, java.lang.String str2, int i, int i2, java.lang.String str3);

    public native void nativeSetSafezoneInfo(boolean z, float f, float f2, float f3, float f4);

    public native void nativeSetSurfaceViewInfo(int i, int i2);

    public native void nativeSetWindowInfo(boolean z, int i);

    public native boolean nativeSupportsNEON();

    public native void nativeVirtualKeyboardChanged(java.lang.String str);

    public native void nativeVirtualKeyboardResult(boolean z, java.lang.String str);

    public native void nativeVirtualKeyboardSendKey(int i);

    public native void nativeVirtualKeyboardSendSelection(int i, int i2);

    public native void nativeVirtualKeyboardSendTextSelection(java.lang.String str, int i, int i2);

    public native void nativeVirtualKeyboardShown(int i, int i2, int i3, int i4);

    public native void nativeVirtualKeyboardVisible(boolean z);

    static {
        java.lang.System.loadLibrary("UE4");
        try {
            java.lang.System.loadLibrary("vrapi");
        } catch (java.lang.UnsatisfiedLinkError e) {
            Log.debug(e.toString());
            Log.debug("vrapi library not loaded and may be required for Oculus VR.");
        }
        try {
            java.lang.System.loadLibrary("OVRPlugin");
        } catch (java.lang.UnsatisfiedLinkError e2) {
            Log.debug(e2.toString());
            Log.debug("OVRPlugin library not loaded and may be required for Oculus VR.");
        }
        java.lang.System.loadLibrary("c++_shared");
    }

    public boolean IsInVRMode() {
        return this.IsInVRMode;
    }

    public static com.epicgames.ue4.GameActivity Get() {
        return _activity;
    }

    public com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor GetMemoryAdvisor() {
        return this.MemAdvisor;
    }

    public com.epicgames.ue4.GooglePlayStoreHelper.PurchaseLaunchCallback getPurchaseLaunchCallback() {
        return this.purchaseLaunchCallback;
    }

    public void AndroidThunkJava_RegisterForRemoteNotifications() {
    }

    public void AndroidThunkJava_UnregisterForRemoteNotifications() {
    }

    public boolean AndroidThunkJava_GooglePAD_Available() {
        return false;
    }

    public boolean AndroidThunkJava_IsOculusMobileApplication() {
        return this.PackagedForOculusMobile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAdVisibility(boolean loadIfNeeded) {
        if (!this.adInit || this.adPopupWindow == null) {
            return;
        }
        if (this.adWantsToBeShown && !this.adIsAvailable && !this.adIsRequested && loadIfNeeded) {
            com.google.android.gms.ads.AdRequest adRequest = new com.google.android.gms.ads.AdRequest.Builder().build();
            _activity.adView.loadAd(adRequest);
            this.adIsRequested = true;
        }
        if (this.adIsAvailable && this.adWantsToBeShown) {
            if (this.adPopupWindow.isShowing()) {
                return;
            }
            this.adPopupWindow.showAtLocation(this.activityLayout, this.adGravity, 0, 0);
            if (ANDROID_BUILD_VERSION != 24) {
                this.adPopupWindow.update();
                return;
            }
            return;
        }
        if (!this.adPopupWindow.isShowing()) {
            return;
        }
        this.adPopupWindow.dismiss();
        this.adPopupWindow.update();
    }

    public void AndroidThunkJava_ShowAdBanner(java.lang.String AdMobAdUnitID, boolean bShowOnBottonOfScreen) {
        Log.debug("In AndroidThunkJava_ShowAdBanner");
        Log.debug("AdID: " + AdMobAdUnitID);
        this.adGravity = bShowOnBottonOfScreen ? 80 : 48;
        if (this.adInit) {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    if (com.epicgames.ue4.GameActivity.this.adPopupWindow != null && !com.epicgames.ue4.GameActivity.this.adPopupWindow.isShowing()) {
                        com.epicgames.ue4.GameActivity.this.adWantsToBeShown = true;
                        com.epicgames.ue4.GameActivity.this.updateAdVisibility(true);
                    }
                }
            });
            return;
        }
        com.google.android.gms.ads.AdView adView = new com.google.android.gms.ads.AdView(this);
        this.adView = adView;
        adView.setAdUnitId(AdMobAdUnitID);
        this.adView.setAdSize(com.google.android.gms.ads.AdSize.BANNER);
        if (this.adView != null) {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    com.epicgames.ue4.GameActivity.this.adInit = true;
                    android.util.DisplayMetrics dm = com.epicgames.ue4.GameActivity.this.getResources().getDisplayMetrics();
                    float scale = dm.density;
                    com.epicgames.ue4.GameActivity.this.adPopupWindow = new android.widget.PopupWindow(com.epicgames.ue4.GameActivity._activity);
                    com.epicgames.ue4.GameActivity.this.adPopupWindow.setWidth((int) (320.0f * scale));
                    com.epicgames.ue4.GameActivity.this.adPopupWindow.setHeight((int) (50.0f * scale));
                    com.epicgames.ue4.GameActivity.this.adPopupWindow.setClippingEnabled(false);
                    com.epicgames.ue4.GameActivity.this.adLayout = new android.widget.LinearLayout(com.epicgames.ue4.GameActivity._activity);
                    int padding = (int) ((-5.0f) * scale);
                    com.epicgames.ue4.GameActivity.this.adLayout.setPadding(padding, padding, padding, padding);
                    android.view.ViewGroup.MarginLayoutParams params = new android.view.ViewGroup.MarginLayoutParams(-2, -2);
                    params.setMargins(0, 0, 0, 0);
                    com.epicgames.ue4.GameActivity.this.adLayout.setOrientation(1);
                    com.epicgames.ue4.GameActivity.this.adLayout.addView(com.epicgames.ue4.GameActivity.this.adView, params);
                    com.epicgames.ue4.GameActivity.this.adPopupWindow.setContentView(com.epicgames.ue4.GameActivity.this.adLayout);
                    com.epicgames.ue4.GameActivity._activity.adView.setAdListener(new com.google.android.gms.ads.AdListener() { // from class: com.epicgames.ue4.GameActivity.2.1
                        @Override // com.google.android.gms.ads.AdListener
                        public void onAdLoaded() {
                            com.epicgames.ue4.GameActivity.this.adIsAvailable = true;
                            com.epicgames.ue4.GameActivity.this.adIsRequested = false;
                            com.epicgames.ue4.GameActivity.this.updateAdVisibility(true);
                        }

                        @Override // com.google.android.gms.ads.AdListener
                        public void onAdFailedToLoad(int errorCode) {
                            com.epicgames.ue4.GameActivity.this.adIsAvailable = false;
                            com.epicgames.ue4.GameActivity.this.adIsRequested = false;
                            com.epicgames.ue4.GameActivity.this.updateAdVisibility(false);
                        }
                    });
                    com.epicgames.ue4.GameActivity.this.adWantsToBeShown = true;
                    com.epicgames.ue4.GameActivity.this.updateAdVisibility(true);
                }
            });
        }
    }

    public void AndroidThunkJava_HideAdBanner() {
        Log.debug("In AndroidThunkJava_HideAdBanner");
        if (!this.adInit) {
            return;
        }
        _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.3
            @Override // java.lang.Runnable
            public void run() {
                com.epicgames.ue4.GameActivity.this.adWantsToBeShown = false;
                com.epicgames.ue4.GameActivity.this.updateAdVisibility(true);
            }
        });
    }

    public void AndroidThunkJava_CloseAdBanner() {
        Log.debug("In AndroidThunkJava_CloseAdBanner");
        if (!this.adInit) {
            return;
        }
        _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.4
            @Override // java.lang.Runnable
            public void run() {
                com.epicgames.ue4.GameActivity.this.adWantsToBeShown = false;
                com.epicgames.ue4.GameActivity.this.updateAdVisibility(true);
            }
        });
    }

    public void AndroidThunkJava_LoadInterstitialAd(java.lang.String AdMobAdUnitID) {
        this.interstitialAdRequest = new com.google.android.gms.ads.AdRequest.Builder().build();
        com.google.android.gms.ads.InterstitialAd interstitialAd = new com.google.android.gms.ads.InterstitialAd(this);
        this.interstitialAd = interstitialAd;
        this.isInterstitialAdLoaded = false;
        this.isInterstitialAdRequested = true;
        interstitialAd.setAdUnitId(AdMobAdUnitID);
        _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.5
            @Override // java.lang.Runnable
            public void run() {
                com.epicgames.ue4.GameActivity.this.interstitialAd.loadAd(com.epicgames.ue4.GameActivity.this.interstitialAdRequest);
            }
        });
        this.interstitialAd.setAdListener(new com.google.android.gms.ads.AdListener() { // from class: com.epicgames.ue4.GameActivity.6
            @Override // com.google.android.gms.ads.AdListener
            public void onAdFailedToLoad(int errorCode) {
                com.epicgames.ue4.GameActivity.Log.debug("Interstitial Ad failed to load, errocode: " + errorCode);
                com.epicgames.ue4.GameActivity.this.isInterstitialAdLoaded = false;
                com.epicgames.ue4.GameActivity.this.isInterstitialAdRequested = false;
            }

            @Override // com.google.android.gms.ads.AdListener
            public void onAdLoaded() {
                com.epicgames.ue4.GameActivity.this.isInterstitialAdLoaded = true;
                com.epicgames.ue4.GameActivity.this.isInterstitialAdRequested = false;
            }
        });
    }

    public boolean AndroidThunkJava_IsInterstitialAdAvailable() {
        return this.interstitialAd != null && this.isInterstitialAdLoaded;
    }

    public boolean AndroidThunkJava_IsInterstitialAdRequested() {
        return this.interstitialAd != null && this.isInterstitialAdRequested;
    }

    public void AndroidThunkJava_ShowInterstitialAd() {
        if (this.isInterstitialAdLoaded) {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.7
                @Override // java.lang.Runnable
                public void run() {
                    com.epicgames.ue4.GameActivity.this.interstitialAd.show();
                }
            });
        } else {
            Log.debug("Interstitial Ad is not available to show - call LoadInterstitialAd or wait for it to finish loading");
        }
    }

    private class GetAdvertisingIdTask extends android.os.AsyncTask<java.lang.String, java.lang.Integer, java.lang.String> {
        private GetAdvertisingIdTask() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public java.lang.String doInBackground(java.lang.String... values) {
            com.google.android.gms.ads.identifier.AdvertisingIdClient.Info adInfo = null;
            try {
                adInfo = com.google.android.gms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(com.epicgames.ue4.GameActivity.Get().getApplicationContext());
                if (adInfo.isLimitAdTrackingEnabled()) {
                    com.epicgames.ue4.GameActivity.Log.debug("GetAdvertisingId: User opted out of ad tracking");
                    adInfo = null;
                }
                com.epicgames.ue4.GameActivity.Log.debug("GetAdvertisingID: success");
            } catch (java.lang.Exception e) {
                com.epicgames.ue4.GameActivity.Log.debug("GetAdvertisingId failed: " + e.getMessage());
            }
            return adInfo == null ? "" : adInfo.getId();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(java.lang.String s) {
            com.epicgames.ue4.GameActivity.this.advertisingID = s;
        }
    }

    public java.lang.String AndroidThunkJava_GetAdvertisingId() {
        try {
            this.AdTask.get();
        } catch (java.lang.Exception e) {
            this.advertisingID = null;
        }
        return this.advertisingID;
    }

    @Override // android.app.NativeActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (!this.BuildConfiguration.equals("Shipping")) {
            Log.debug("Creating console command broadcast listener");
            com.epicgames.ue4.ConsoleCmdReceiver consoleCmdReceiver = new com.epicgames.ue4.ConsoleCmdReceiver(this);
            this.consoleCmdReceiver = consoleCmdReceiver;
            registerReceiver(consoleCmdReceiver, new android.content.IntentFilter("android.intent.action.RUN"));
        }
        Log.debug("==================================> Inside onStart function in GameActivity");
    }

    public int getDeviceDefaultOrientation() {
        android.view.WindowManager windowManager = getWindowManager();
        android.content.res.Configuration config = getResources().getConfiguration();
        int rotation = windowManager.getDefaultDisplay().getRotation();
        return (((rotation == 0 || rotation == 2) && config.orientation == 2) || ((rotation == 1 || rotation == 3) && config.orientation == 1)) ? 2 : 1;
    }

    public int getCurrentDeviceRotationDegree() {
        int orientation = AndroidThunkJava_GetDeviceOrientation();
        if (orientation == 1) {
            return 90;
        }
        if (orientation == 2) {
            return 180;
        }
        if (orientation == 3) {
            return 270;
        }
        return 0;
    }

    private int getResourceId(java.lang.String VariableName, java.lang.String ResourceName, java.lang.String PackageName) {
        try {
            return getResources().getIdentifier(VariableName, ResourceName, PackageName);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    private java.lang.String getResourceStringOrDefault(java.lang.String PackageName, java.lang.String ResourceName, java.lang.String DefaultString) {
        int resourceId = getResourceId(ResourceName, "string", PackageName);
        return resourceId < 1 ? DefaultString : getString(resourceId);
    }

    public static java.util.List<java.lang.String> getInstalledPackages(android.content.Context context) {
        java.util.List<java.lang.String> result = new java.util.ArrayList<>();
        android.content.pm.PackageManager pm = context.getPackageManager();
        try {
            java.util.List<android.content.pm.PackageInfo> apps = pm.getInstalledPackages(0);
            for (android.content.pm.PackageInfo packageInfo : apps) {
                result.add(packageInfo.packageName);
            }
            return result;
        } catch (java.lang.Exception e) {
            java.io.BufferedReader bufferedReader = null;
            try {
                java.lang.Process process = java.lang.Runtime.getRuntime().exec("pm list packages");
                bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(process.getInputStream()));
                while (true) {
                    java.lang.String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    java.lang.String packageName = line.substring(line.indexOf(58) + 1);
                    result.add(packageName);
                }
                bufferedReader.close();
                process.waitFor();
            } catch (java.lang.Exception e2) {
                e2.printStackTrace();
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (java.lang.Exception e3) {
                }
            }
            return result;
        }
    }

    public boolean AndroidThunkJava_IsPackageInstalled(java.lang.String packagename) {
        java.util.List<java.lang.String> packages = getInstalledPackages(getApplicationContext());
        return packages.contains(packagename);
    }

    public java.lang.String AndroidThunkJava_GetCommandLine() {
        return "";
    }

    private java.io.BufferedReader TryOpenFileReader(java.lang.String Filename) {
        java.io.File file = new java.io.File(Filename);
        if (!file.exists()) {
            return null;
        }
        try {
            java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(file));
            return reader;
        } catch (java.io.IOException e) {
            return null;
        }
    }

    public void ParseCommandline(java.lang.String ProjectName, boolean bUseExternalFilesDir) {
        if (this.bHaveParsedCommandline) {
            return;
        }
        this.bHaveParsedCommandline = true;
        java.lang.String tempCommandLine = AndroidThunkJava_GetCommandLine();
        if (!android.text.TextUtils.isEmpty(tempCommandLine)) {
            Log.debug("Using alternative commandline source");
            this.CommandLineFull = tempCommandLine;
            parseCommandLineParams(tempCommandLine);
            return;
        }
        java.lang.String BaseDirectory = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        if (bUseExternalFilesDir) {
            BaseDirectory = getExternalFilesDir(null).getAbsolutePath();
            if (nativeIsShippingBuild()) {
                BaseDirectory = getFilesDir().getAbsolutePath();
            }
        }
        java.lang.String filename = BaseDirectory + "/UE4Game/" + ProjectName + "/UE4CommandLine.txt";
        java.io.BufferedReader reader = TryOpenFileReader(filename);
        if (reader == null) {
            filename = BaseDirectory + "/UE4Game/" + ProjectName + "/ue4commandline.txt";
            reader = TryOpenFileReader(filename);
        }
        if (reader == null) {
            try {
                java.io.InputStream stream = this.AssetManagerReference.open("UE4CommandLine.txt");
                reader = new java.io.BufferedReader(new java.io.InputStreamReader(stream));
                Log.debug("Using APK commandline");
            } catch (java.io.FileNotFoundException e) {
            } catch (java.io.IOException e2) {
            }
        } else {
            Log.debug("Using commandline from: " + filename);
        }
        if (reader != null) {
            try {
                java.lang.String line = reader.readLine();
                if (line != null) {
                    java.lang.String line2 = line.trim();
                    if (line2.length() > 0) {
                        this.CommandLineFull = line2;
                        parseCommandLineParams(line2);
                    }
                }
            } catch (java.io.IOException ie) {
                Log.debug("failed to read commandline: " + ie);
            }
            if (reader != null) {
                try {
                    reader.close();
                } catch (java.io.IOException e3) {
                }
            }
        }
    }

    private void parseCommandLineParams(java.lang.String line) {
        Log.debug("Parsing commandline: " + line);
        java.util.ArrayList<java.lang.String> sets = ParseSegments(line, " ", "\"", "\"");
        for (java.lang.String set : sets) {
            java.lang.String argument = set.trim();
            if (argument.startsWith(com.google.android.vending.expansion.downloader.Constants.FILENAME_SEQUENCE_SEPARATOR)) {
                java.lang.String argument2 = argument.substring(1);
                java.util.ArrayList<java.lang.String> keyvalues = ParseSegments(argument2, "=", "\"", "\"");
                if (keyvalues.size() == 2) {
                    this.CommandLineFlags.put(keyvalues.get(0).toLowerCase(), RemoveSurrounds(keyvalues.get(1), "\"", "\""));
                } else {
                    this.CommandLineFlags.put(argument2.toLowerCase(), "");
                }
            } else {
                this.CommandLineArguments.add(RemoveSurrounds(argument, "\"", "\""));
            }
        }
    }

    public static byte[] getByteArrayFromFile(java.lang.String filename) {
        try {
            java.io.File file = new java.io.File(filename);
            if (file.exists()) {
                long fileLength = file.length();
                byte[] buffer = new byte[(int) fileLength];
                java.io.InputStream inStream = new java.io.FileInputStream(file);
                inStream.read(buffer);
                inStream.close();
                return buffer;
            }
            return null;
        } catch (java.io.IOException e) {
            return null;
        }
    }

    private byte[] getByteArrayFromAssets(java.lang.String filename) {
        try {
            java.io.InputStream stream = this.AssetManagerReference.open("configrules.bin.png");
            byte[] fileBytes = new byte[stream.available()];
            stream.read(fileBytes);
            stream.close();
            return fileBytes;
        } catch (java.io.FileNotFoundException | java.io.IOException e) {
            return null;
        }
    }

    private int getConfigRulesVersion(byte[] bytesToDecompress) {
        if (bytesToDecompress == null) {
            return -1;
        }
        int sizeCompressed = bytesToDecompress.length - 10;
        if (sizeCompressed < 0) {
            return -1;
        }
        java.nio.ByteBuffer buffer = java.nio.ByteBuffer.wrap(bytesToDecompress);
        int signature = buffer.getShort();
        if (signature != 14808) {
            return -1;
        }
        return buffer.getInt();
    }

    private javax.crypto.SecretKey generateAESKey(java.lang.String password) {
        byte[] salt = {35, 113, -45, -93, 48, 113, 99, -29};
        try {
            javax.crypto.SecretKey secret = javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new javax.crypto.spec.PBEKeySpec(password.toCharArray(), salt, 1000, 128));
            return new javax.crypto.spec.SecretKeySpec(secret.getEncoded(), "AES");
        } catch (java.lang.Exception e) {
            return new javax.crypto.spec.SecretKeySpec(salt, "AES");
        }
    }

    private java.io.InputStream getConfigRulesDecompressed(byte[] bytesToDecompress) {
        int sizeCompressed;
        if (bytesToDecompress == null || (sizeCompressed = bytesToDecompress.length - 10) < 0) {
            return null;
        }
        java.nio.ByteBuffer buffer = java.nio.ByteBuffer.wrap(bytesToDecompress);
        int signature = buffer.getShort();
        if (signature != 14808) {
            return null;
        }
        buffer.getInt();
        int sizeUncompressed = buffer.getInt();
        byte[] bytesDecompressed = new byte[sizeUncompressed];
        try {
            java.lang.reflect.Field keyField = getClass().getDeclaredField("CONFIGRULES_KEY");
            java.lang.String key = (java.lang.String) keyField.get(this);
            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES");
            cipher.init(2, generateAESKey(key));
            byte[] decrypted = cipher.doFinal(bytesToDecompress, 10, sizeCompressed);
            sizeCompressed = decrypted.length;
            java.util.zip.Inflater inflater = new java.util.zip.Inflater();
            inflater.setInput(decrypted, 0, sizeCompressed);
            int resultLength = inflater.inflate(bytesDecompressed);
            inflater.end();
            if (resultLength != sizeUncompressed) {
                return null;
            }
        } catch (java.lang.Exception e) {
            try {
                java.util.zip.Inflater inflater2 = new java.util.zip.Inflater();
                inflater2.setInput(bytesToDecompress, 10, sizeCompressed);
                int resultLength2 = inflater2.inflate(bytesDecompressed);
                inflater2.end();
                if (resultLength2 != sizeUncompressed) {
                    return null;
                }
            } catch (java.lang.Exception e2) {
                return null;
            }
        }
        try {
            java.io.InputStream inputStream = new java.io.ByteArrayInputStream(bytesDecompressed);
            return inputStream;
        } catch (java.lang.Exception e3) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009c A[PHI: r7
      0x009c: PHI (r7v4 'result' java.io.InputStream) = 
      (r7v2 'result' java.io.InputStream)
      (r7v2 'result' java.io.InputStream)
      (r7v5 'result' java.io.InputStream)
      (r7v5 'result' java.io.InputStream)
     binds: [B:24:0x0093, B:25:0x0095, B:17:0x007e, B:18:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    private java.io.InputStream getConfigRulesStream(java.lang.String ProjectName) {
        java.io.InputStream result;
        java.io.InputStream result2;
        this.ConfigRulesStatus = "";
        byte[] configBytesAssets = getByteArrayFromAssets("configrules.bin.png");
        byte[] configBytesInternal = getByteArrayFromFile(this.InternalFilesDir + "configrules.bin.png");
        byte[] configBytesExternal = getByteArrayFromFile(android.os.Environment.getExternalStorageDirectory().getAbsolutePath() + "/UE4Game/" + ProjectName + "/configrules.bin.png");
        int assetsVersion = getConfigRulesVersion(configBytesAssets);
        int internalVersion = getConfigRulesVersion(configBytesInternal);
        int externalVersion = getConfigRulesVersion(configBytesExternal);
        if (assetsVersion == -1 && internalVersion == -1 && externalVersion == -1) {
            this.ConfigRulesStatus = "Not found. ";
            return null;
        }
        if (this.CommandLineFlags.containsKey("noconfigrulesdownload")) {
            result2 = getConfigRulesDecompressed(configBytesAssets);
        } else if (assetsVersion >= internalVersion && assetsVersion >= externalVersion) {
            result2 = getConfigRulesDecompressed(configBytesAssets);
        } else if (internalVersion >= assetsVersion && internalVersion >= externalVersion) {
            result = getConfigRulesDecompressed(configBytesInternal);
            if (result == null && assetsVersion != -1) {
                result2 = getConfigRulesDecompressed(configBytesAssets);
            } else {
                result2 = result;
            }
        } else {
            result = getConfigRulesDecompressed(configBytesExternal);
            if (result == null && internalVersion != -1) {
                result = getConfigRulesDecompressed(configBytesInternal);
            }
            if (result == null && assetsVersion != -1) {
                result2 = getConfigRulesDecompressed(configBytesAssets);
            } else {
                result2 = result;
            }
        }
        if (result2 == null) {
            this.ConfigRulesStatus = "failed to find config rules. ";
            this.bConfigRulesError = true;
        }
        return result2;
    }

    private java.util.Map<java.lang.String, java.lang.String> getCpuInfo() {
        java.lang.String str;
        java.util.Map<java.lang.String, java.lang.String> cpuInfo = new java.util.HashMap<>();
        java.io.File file = new java.io.File("/proc/cpuinfo");
        if (file.exists()) {
            java.io.BufferedReader reader = null;
            try {
                reader = new java.io.BufferedReader(new java.io.FileReader(file));
                int processorId = -1;
                int processorCount = 0;
                while (true) {
                    java.lang.String line = reader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.length() > 1) {
                        java.lang.String[] keyvalue = line.split(": ");
                        if (keyvalue.length > 1) {
                            keyvalue[0] = keyvalue[0].trim();
                            keyvalue[1] = keyvalue[1].trim();
                            if (keyvalue[0].equals("processor")) {
                                try {
                                    processorId = java.lang.Integer.parseInt(keyvalue[1]);
                                    processorCount = processorId > processorCount ? processorId : processorCount;
                                } catch (java.lang.NumberFormatException e) {
                                    processorId = -1;
                                }
                            } else {
                                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                                if (processorId == -1) {
                                    str = "";
                                } else {
                                    str = processorId + ":";
                                }
                                sb.append(str);
                                sb.append(keyvalue[0]);
                                cpuInfo.put(sb.toString(), keyvalue[1]);
                            }
                        }
                    } else {
                        processorId = -1;
                    }
                }
                cpuInfo.put("processorCount", java.lang.Integer.toString(processorCount + 1));
            } catch (java.io.IOException ie) {
                Log.debug("failed to read /proc/cpuinfo: " + ie);
            }
            if (reader != null) {
                try {
                    reader.close();
                } catch (java.io.IOException e2) {
                }
            }
        } else {
            Log.debug("failed to open /proc/cpuinfo!");
        }
        return cpuInfo;
    }

    private java.lang.String getProp(java.lang.String property) {
        try {
            java.lang.reflect.Method get = java.lang.Class.forName("android.os.SystemProperties").getMethod("get", java.lang.String.class);
            java.lang.String propValue = (java.lang.String) get.invoke(null, property);
            return propValue != null ? propValue : "";
        } catch (java.lang.Exception e) {
            java.lang.Process process = null;
            java.io.BufferedReader reader = null;
            java.lang.String result = "";
            try {
                process = new java.lang.ProcessBuilder(new java.lang.String[0]).command("/system/bin/getprop", property).redirectErrorStream(true).start();
                reader = new java.io.BufferedReader(new java.io.InputStreamReader(process.getInputStream()));
                java.lang.String line = reader.readLine();
                result = line != null ? line : "";
            } catch (java.lang.Exception e2) {
                Log.debug("Unable to use getprop: " + e2);
            }
            if (reader != null) {
                try {
                    reader.close();
                } catch (java.io.IOException e3) {
                }
            }
            if (process != null) {
                process.destroy();
            }
            return result;
        }
    }

    private void getGraphicsInformation() {
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3;
        java.lang.String str4;
        java.lang.String str5;
        java.lang.String str6;
        java.lang.String str7;
        int initialError = android.opengl.EGL14.eglGetError();
        if (initialError == 12288) {
            str = "";
        } else {
            str = "InitialEGLError = " + initialError + " ";
        }
        this.EGLErrorStatus = str;
        android.opengl.EGLDisplay display = android.opengl.EGL14.eglGetDisplay(0);
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(this.EGLErrorStatus);
        if (display != android.opengl.EGL14.EGL_NO_DISPLAY) {
            str2 = "";
        } else {
            str2 = "eglGetDisplay = " + android.opengl.EGL14.eglGetError() + " ";
        }
        sb.append(str2);
        this.EGLErrorStatus = sb.toString();
        int[] version = new int[2];
        boolean bEglInitialized = android.opengl.EGL14.eglInitialize(display, version, 0, version, 1);
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        sb2.append(this.EGLErrorStatus);
        if (bEglInitialized) {
            str3 = "";
        } else {
            str3 = "eglInitialize = " + android.opengl.EGL14.eglGetError() + " ";
        }
        sb2.append(str3);
        this.EGLErrorStatus = sb2.toString();
        int[] configAttr = {12351, 12430, 12329, 0, 12352, 4, 12339, 1, 12344};
        android.opengl.EGLConfig[] configs = new android.opengl.EGLConfig[1];
        int[] numConfig = new int[1];
        android.opengl.EGL14.eglChooseConfig(display, configAttr, 0, configs, 0, 1, numConfig, 0);
        if (numConfig[0] == 0) {
            this.EGLErrorStatus += "eglChooseConfig = " + android.opengl.EGL14.eglGetError() + " ";
            Log.debug("Did not find an EGL config");
            return;
        }
        android.opengl.EGLConfig config = configs[0];
        int[] surfAttr = {12375, 8, 12374, 8, 12344};
        android.opengl.EGLSurface surface = android.opengl.EGL14.eglCreatePbufferSurface(display, config, surfAttr, 0);
        java.lang.StringBuilder sb3 = new java.lang.StringBuilder();
        sb3.append(this.EGLErrorStatus);
        if (surface != android.opengl.EGL14.EGL_NO_SURFACE) {
            str4 = "";
        } else {
            str4 = "eglCreatePbufferSurface = " + android.opengl.EGL14.eglGetError() + " ";
        }
        sb3.append(str4);
        this.EGLErrorStatus = sb3.toString();
        int[] contextAttr = {12440, 2, 12344};
        android.opengl.EGLContext context = android.opengl.EGL14.eglCreateContext(display, config, android.opengl.EGL14.EGL_NO_CONTEXT, contextAttr, 0);
        java.lang.StringBuilder sb4 = new java.lang.StringBuilder();
        sb4.append(this.EGLErrorStatus);
        if (context != android.opengl.EGL14.EGL_NO_CONTEXT) {
            str5 = "";
        } else {
            str5 = "eglCreateContext = " + android.opengl.EGL14.eglGetError() + " ";
        }
        sb4.append(str5);
        this.EGLErrorStatus = sb4.toString();
        boolean bMakeCurrent = android.opengl.EGL14.eglMakeCurrent(display, surface, surface, context);
        java.lang.StringBuilder sb5 = new java.lang.StringBuilder();
        sb5.append(this.EGLErrorStatus);
        if (bMakeCurrent) {
            str6 = "";
        } else {
            str6 = "eglMakeCurrent = " + android.opengl.EGL14.eglGetError() + " ";
        }
        sb5.append(str6);
        this.EGLErrorStatus = sb5.toString();
        java.lang.String Extensions = android.opengl.GLES20.glGetString(7939);
        this.OpenGLVendor = android.opengl.GLES20.glGetString(7936);
        this.OpenGLDevice = android.opengl.GLES20.glGetString(7937);
        java.lang.String strGlGetString = android.opengl.GLES20.glGetString(7938);
        this.OpenGLDriver = strGlGetString;
        boolean bES30Support = strGlGetString.contains("OpenGL ES 3.");
        int finalGLESError = android.opengl.GLES20.glGetError();
        java.lang.StringBuilder sb6 = new java.lang.StringBuilder();
        sb6.append(this.EGLErrorStatus);
        if (finalGLESError == 0) {
            str7 = "getGraphicsInformation completed. ";
        } else {
            str7 = "gl error = " + finalGLESError;
        }
        sb6.append(str7);
        this.EGLErrorStatus = sb6.toString();
        android.opengl.EGL14.eglMakeCurrent(display, android.opengl.EGL14.EGL_NO_SURFACE, android.opengl.EGL14.EGL_NO_SURFACE, android.opengl.EGL14.EGL_NO_CONTEXT);
        android.opengl.EGL14.eglDestroySurface(display, surface);
        android.opengl.EGL14.eglDestroyContext(display, context);
        android.opengl.EGL14.eglTerminate(display);
        this.OpenGLDevice.contains("NVIDIA");
        this.OpenGLDevice.contains("PowerVR");
        this.OpenGLDevice.contains("Adreno");
        this.OpenGLDevice.contains("Mali");
        this.OpenGLDevice.contains("VideoCore");
        this.OpenGLVersion = "";
        int index = this.OpenGLDriver.indexOf("OpenGL ES ");
        if (index >= 0) {
            java.lang.String strSubstring = this.OpenGLDriver.substring(index + 10);
            this.OpenGLVersion = strSubstring;
            int index2 = strSubstring.indexOf(" ");
            if (index2 > 0) {
                this.OpenGLVersion = this.OpenGLVersion.substring(0, index2);
            }
        }
        this.bSupportsFloatingPointRenderTargets = Extensions.contains("GL_EXT_color_buffer_half_float") || (bES30Support && Extensions.contains("GL_EXT_color_buffer_float"));
        this.TextureFormats = "";
        if (Extensions.contains("GL_KHR_texture_compression_astc_ldr")) {
            this.TextureFormats += "ASTC,";
        }
        if (Extensions.contains("GL_IMG_texture_compression_pvrtc")) {
            this.TextureFormats += "PVRTC,";
        }
        if (Extensions.contains("GL_NV_texture_compression_s3tc") || Extensions.contains("GL_EXT_texture_compression_s3tc")) {
            this.TextureFormats += "DXT,";
        }
        if (Extensions.contains("GL_ATI_texture_compression_atitc") || Extensions.contains("GL_AMD_compressed_ATC_texture")) {
            this.TextureFormats += "ATC,";
        }
        if (this.OpenGLVersion.charAt(0) >= '3') {
            this.TextureFormats += "ETC2,";
        }
        this.TextureFormats += "ETC1";
    }

    private java.lang.String RemoveSurrounds(java.lang.String input, java.lang.String entry, java.lang.String exit) {
        int entryLength = entry.length();
        int exitLength = exit.length();
        int inputLength = input.length();
        if (inputLength >= 2 && entryLength > 0 && entryLength == exitLength) {
            java.lang.String start = input.substring(0, 1);
            java.lang.String end = input.substring(inputLength - 1);
            for (int index = 0; index < entryLength; index++) {
                if (entry.substring(index, index + 1).equals(start) && exit.substring(index, index + 1).equals(end)) {
                    return input.substring(1, inputLength - 1);
                }
            }
        }
        return input;
    }

    private java.util.ArrayList<java.lang.String> ParseSegments(java.lang.String input, java.lang.String split, java.lang.String entry, java.lang.String exit) {
        java.util.ArrayList<java.lang.String> output = new java.util.ArrayList<>();
        java.util.ArrayList<java.lang.Integer> entryStack = new java.util.ArrayList<>();
        int startIndex = 0;
        int scanIndex = 0;
        int exitIndex = -1;
        int inputLength = input.length();
        while (scanIndex < inputLength) {
            java.lang.String scan = input.substring(scanIndex, scanIndex + 1);
            if (scan.equals(split) && entryStack.size() == 0) {
                output.add(input.substring(startIndex, scanIndex).trim());
                scanIndex++;
                startIndex = scanIndex;
            } else {
                scanIndex++;
                if (scan.equals("\\")) {
                    scanIndex++;
                } else if (entryStack.size() > 0 && exit.indexOf(scan) == exitIndex) {
                    int stackLength = entryStack.size() - 1;
                    entryStack.remove(stackLength);
                    exitIndex = stackLength > 0 ? entryStack.get(stackLength - 1).intValue() : -1;
                } else {
                    int entryIndex = entry.indexOf(scan);
                    if (entryIndex >= 0) {
                        entryStack.add(java.lang.Integer.valueOf(entryIndex));
                        exitIndex = entryIndex;
                    }
                }
            }
        }
        if (startIndex < inputLength) {
            output.add(input.substring(startIndex).trim());
        }
        return output;
    }

    private java.lang.String ExpandVariables(java.util.Map<java.lang.String, java.lang.String> variables, java.lang.String input) {
        int EndIdx;
        java.lang.String Result = input;
        int Idx = Result.indexOf("$(");
        while (Idx != -1 && (EndIdx = Result.indexOf(41, Idx + 2)) != -1) {
            java.lang.String Name = Result.substring(Idx + 2, EndIdx);
            if (!variables.containsKey(Name)) {
                Idx = EndIdx + 1;
            } else {
                Result = Result.substring(0, Idx) + variables.get(Name) + Result.substring(EndIdx + 1);
            }
            Idx = Result.indexOf("$(", Idx);
        }
        return Result;
    }

    private boolean EvaluateConditions(java.util.Map<java.lang.String, java.lang.String> variables, java.util.ArrayList<java.lang.String> conditions, java.lang.String PreviousRegexMatch) {
        boolean bSourceIsCommandLine;
        java.lang.String Source;
        java.lang.String PreviousRegexMatch2 = PreviousRegexMatch;
        for (java.lang.String condition : conditions) {
            java.util.ArrayList<java.lang.String> groups = ParseSegments(RemoveSurrounds(condition, "(", ")"), ",", "\"", "\"");
            java.lang.String MatchString = "";
            java.lang.String MatchString2 = "";
            java.lang.String CompareType = "";
            for (java.lang.String group : groups) {
                java.util.ArrayList<java.lang.String> keyvalue = ParseSegments(group, "=", "\"", "\"");
                if (keyvalue.size() == 2) {
                    java.lang.String key = RemoveSurrounds(keyvalue.get(0), "\"", "\"");
                    java.lang.String value = RemoveSurrounds(keyvalue.get(1), "\"", "\"");
                    if (key.equals("SourceType")) {
                        CompareType = value;
                    } else if (key.equals("CompareType")) {
                        MatchString2 = value;
                    } else if (key.equals("MatchString")) {
                        MatchString = value;
                    }
                }
            }
            if (CompareType.equals("SRC_PreviousRegexMatch")) {
                java.lang.String Source2 = PreviousRegexMatch2;
                bSourceIsCommandLine = false;
                Source = Source2;
            } else if (CompareType.equals("SRC_CommandLine")) {
                java.lang.String Source3 = this.CommandLineFull;
                bSourceIsCommandLine = true;
                Source = Source3;
            } else if (variables.containsKey(CompareType)) {
                java.lang.String Source4 = variables.get(CompareType);
                java.lang.String Source5 = Source4;
                bSourceIsCommandLine = false;
                Source = Source5;
            } else if (CompareType.equals("[EXIST]")) {
                java.lang.String Source6 = MatchString;
                bSourceIsCommandLine = false;
                Source = Source6;
            } else {
                return false;
            }
            if (MatchString2.equals("CMP_Exist")) {
                if (!variables.containsKey(Source)) {
                    return false;
                }
            } else if (MatchString2.equals("CMP_NotExist")) {
                if (variables.containsKey(Source)) {
                    return false;
                }
            } else if (MatchString2.equals("CMP_Equal")) {
                if (bSourceIsCommandLine) {
                    if (!this.CommandLineFlags.containsKey(MatchString)) {
                        return false;
                    }
                } else if (!Source.equals(MatchString)) {
                    return false;
                }
            } else if (MatchString2.equals("CMP_NotEqual")) {
                if (bSourceIsCommandLine) {
                    if (this.CommandLineFlags.containsKey(MatchString)) {
                        return false;
                    }
                } else if (Source.equals(MatchString)) {
                    return false;
                }
            } else if (MatchString2.equals("CMP_EqualIgnore")) {
                if (!Source.toLowerCase().equals(MatchString.toLowerCase())) {
                    return false;
                }
            } else if (MatchString2.equals("CMP_NotEqualIgnore")) {
                if (Source.toLowerCase().equals(MatchString.toLowerCase())) {
                    return false;
                }
            } else if (MatchString2.equals("CMP_Regex")) {
                java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(MatchString);
                java.util.regex.Matcher matcher = pattern.matcher(Source);
                if (matcher.find()) {
                    int groupCount = matcher.groupCount();
                    PreviousRegexMatch2 = matcher.group(groupCount < 1 ? 0 : 1);
                } else {
                    return false;
                }
            } else {
                boolean bNumericOperands = true;
                float SourceFloat = 0.0f;
                float MatchFloat = 0.0f;
                try {
                    SourceFloat = java.lang.Float.parseFloat(Source);
                } catch (java.lang.NumberFormatException e) {
                    bNumericOperands = false;
                }
                try {
                    MatchFloat = java.lang.Float.parseFloat(MatchString);
                } catch (java.lang.NumberFormatException e2) {
                    bNumericOperands = false;
                }
                if (MatchString2.endsWith("Ignore")) {
                    bNumericOperands = false;
                    MatchString2 = MatchString2.substring(0, MatchString2.length() - 6);
                    Source = Source.toLowerCase();
                    MatchString = MatchString.toLowerCase();
                }
                if (MatchString2.equals("CMP_Less")) {
                    if ((bNumericOperands && SourceFloat >= MatchFloat) || (!bNumericOperands && Source.compareTo(MatchString) >= 0)) {
                        return false;
                    }
                } else if (MatchString2.equals("CMP_LessEqual")) {
                    if ((bNumericOperands && SourceFloat > MatchFloat) || (!bNumericOperands && Source.compareTo(MatchString) > 0)) {
                        return false;
                    }
                } else if (MatchString2.equals("CMP_Greater")) {
                    if ((bNumericOperands && SourceFloat <= MatchFloat) || (!bNumericOperands && Source.compareTo(MatchString) <= 0)) {
                        return false;
                    }
                } else if (MatchString2.equals("CMP_GreaterEqual")) {
                    if ((bNumericOperands && SourceFloat < MatchFloat) || (!bNumericOperands && Source.compareTo(MatchString) < 0)) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 37971. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private boolean processSystemInfo(java.lang.String r60, java.lang.String r61) {
        /*
            Method dump skipped, instruction units count: 3797
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.epicgames.ue4.GameActivity.processSystemInfo(java.lang.String, java.lang.String):boolean");
    }

    @Override // com.epicgames.ue4.Logger.ILoggerCallback
    public void LoggerCallback(java.lang.String Level, java.lang.String Tag, java.lang.String Message) {
    }

    protected android.view.View GetMainView() {
        return this.mainView;
    }

    protected android.graphics.Rect GetSafezone() {
        return this.safezone;
    }

    protected android.widget.FrameLayout GetContainerFrameLayout() {
        return this.containerFrameLayout;
    }

    protected java.lang.String FindLineFromStatus(java.lang.String fieldToReport) {
        java.lang.String line;
        java.io.File file = new java.io.File("/proc/self/status");
        if (file.exists()) {
            try {
                java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(file));
                do {
                    try {
                        line = reader.readLine();
                        if (line == null) {
                            reader.close();
                            return "";
                        }
                    } catch (java.lang.Throwable th) {
                        try {
                            throw th;
                        } catch (java.lang.Throwable th2) {
                            try {
                                reader.close();
                            } catch (java.lang.Throwable th3) {
                                th.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                    Log.debug("failed to read status: " + ie);
                    return "";
                } while (!line.contains(fieldToReport));
                reader.close();
                return line;
            } catch (java.io.IOException ie) {
                Log.debug("failed to read status: " + ie);
                return "";
            }
        }
        return "";
    }

    @Override // android.app.NativeActivity, android.app.Activity
    public void onCreate(android.os.Bundle savedInstanceState) {
        int targetSdkVersion;
        android.view.ViewGroup.MarginLayoutParams params;
        java.lang.String ProjectName;
        java.lang.String AppType;
        java.lang.String dump;
        int index;
        java.lang.String dump2;
        int index2;
        java.lang.String dump3;
        int index3;
        com.epicgames.ue4.Logger.RegisterCallback(this);
        this.AssetManagerReference = getAssets();
        _activity = this;
        super.onCreate(savedInstanceState);
        android.hardware.SensorManager sensorManager = (android.hardware.SensorManager) getSystemService("sensor");
        this.sensorManager = sensorManager;
        this.accelerometer = sensorManager.getDefaultSensor(1);
        this.magnetometer = this.sensorManager.getDefaultSensor(2);
        this.gyroscope = this.sensorManager.getDefaultSensor(4);
        this.InternalFilesDir = getFilesDir().getAbsolutePath() + "/";
        this.ExternalFilesDir = getExternalFilesDir(null).getAbsolutePath() + "/";
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setImportantForAutofill(8);
        }
        android.os.Bundle extras = getIntent().getExtras();
        _extrasBundle = extras;
        int i = 0;
        if (extras != null) {
            this.ShouldHideUI = extras.getString("ShouldHideUI") != null;
            this.UseDisplayCutout = _extrasBundle.getString("UseDisplayCutout") != null;
            if (_extrasBundle.getString("UseSplashScreen") != null) {
                this.SplashScreenLaunch = true;
                try {
                    int SplashThemeId = getResources().getIdentifier("UE4SplashTheme", "style", getPackageName());
                    android.app.Dialog dialog = new android.app.Dialog(this, SplashThemeId);
                    this.mSplashDialog = dialog;
                    dialog.setCancelable(false);
                    this.mSplashDialog.getWindow().setFlags(8, 8);
                    if (this.ShouldHideUI) {
                        android.view.View decorView = this.mSplashDialog.getWindow().getDecorView();
                        if (android.os.Build.VERSION.SDK_INT >= 19) {
                            decorView.setSystemUiVisibility(3846);
                        }
                    }
                    this.mSplashDialog.show();
                } catch (java.lang.Exception e) {
                    e.printStackTrace();
                }
                try {
                    this.noActionAnimID = getResources().getIdentifier("noaction", "anim", getPackageName());
                } catch (java.lang.Exception e2) {
                    e2.printStackTrace();
                }
            }
            try {
                this.noActionAnimID = getResources().getIdentifier("noaction", "anim", getPackageName());
            } catch (java.lang.Exception e3) {
                e3.printStackTrace();
            }
            if (this.UseDisplayCutout) {
                android.view.WindowManager.LayoutParams params2 = getWindow().getAttributes();
                params2.layoutInDisplayCutoutMode = 1;
                getWindow().setAttributes(params2);
            }
        }
        try {
            android.content.pm.PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            int targetSdkVersion2 = packageInfo.applicationInfo.targetSdkVersion;
            targetSdkVersion = targetSdkVersion2;
        } catch (android.content.pm.PackageManager.NameNotFoundException e4) {
            Log.debug(e4.getMessage());
            targetSdkVersion = 0;
        }
        boolean bIsShipping = nativeIsShippingBuild();
        if (ANDROID_BUILD_VERSION >= 23 && targetSdkVersion >= 23) {
            Log.debug("Target SDK is " + targetSdkVersion + ".  This may cause issues if permissions are denied by the user.");
            if (!bIsShipping && !com.google.vr.sdk.samples.permission.PermissionHelper.checkPermission("android.permission.WRITE_EXTERNAL_STORAGE")) {
                Log.debug("android.permission.WRITE_EXTERNAL_STORAGE was not granted; this may cause issues with file access.");
            }
        }
        if (bIsShipping) {
            com.epicgames.ue4.Logger.SuppressLogs();
        }
        this.MemAdvisor = new com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor(this);
        this.LastMemoryInfoPollTime = java.lang.System.currentTimeMillis();
        this.memoryRunnable = new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.8
            /* JADX WARN: Code duplicated, block: B:38:0x0159  */
            /* JADX WARN: Code duplicated, block: B:48:0x01b3 A[Catch: all -> 0x01c0, TryCatch #0 {, blocks: (B:45:0x01a7, B:46:0x01ab, B:48:0x01b3, B:49:0x01be), top: B:54:0x01a7 }] */
            @Override // java.lang.Runnable
            public void run() {
                int ProcessMemory;
                int ProcessMemory2;
                org.json.JSONObject Advice = com.epicgames.ue4.GameActivity.this.MemAdvisor.getAdvice();
                com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor.MemoryState CurrentMemoryState = com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor.getMemoryState(Advice);
                int AvailableEstimateMB = (int) (com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor.availabilityEstimate(Advice) / android.support.v4.media.session.PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
                int OOMScore = Advice.optJSONObject("metrics").optJSONObject("proc").optInt("oom_score", -1);
                long CurrentTimeMs = java.lang.System.currentTimeMillis();
                boolean StateChanged = CurrentMemoryState != com.epicgames.ue4.GameActivity.this.MemState;
                boolean NewStateIsHigher = CurrentMemoryState.ordinal() > com.epicgames.ue4.GameActivity.this.MemState.ordinal();
                boolean StateDecreaseTimePassed = CurrentTimeMs - com.epicgames.ue4.GameActivity.this.LastMemAdvisorStateUpdateTime >= 10000;
                if (StateChanged && (NewStateIsHigher || StateDecreaseTimePassed)) {
                    int i2 = com.epicgames.ue4.GameActivity.AnonymousClass50.$SwitchMap$com$google$android$apps$internal$games$memoryadvice$MemoryAdvisor$MemoryState[CurrentMemoryState.ordinal()];
                    if (i2 == 1) {
                        com.epicgames.ue4.GameActivity.Log.debug("[MemoryAdvisor] Significant amount of memory is available for allocation. Estimate is " + AvailableEstimateMB + " MB");
                    } else if (i2 == 2) {
                        com.epicgames.ue4.GameActivity.Log.warn("[MemoryAdvisor] Approaching memory limit. Estimated available memory is " + AvailableEstimateMB + " MB");
                    } else if (i2 == 3) {
                        com.epicgames.ue4.GameActivity.Log.warn("[MemoryAdvisor] Critical memory limit. Estimated available memory is " + AvailableEstimateMB + " MB");
                    } else {
                        com.epicgames.ue4.GameActivity.Log.error("[MemoryAdvisor] Unexpected memory state: " + CurrentMemoryState);
                    }
                    com.epicgames.ue4.GameActivity.this.MemState = CurrentMemoryState;
                    com.epicgames.ue4.GameActivity.this.LastMemAdvisorStateUpdateTime = CurrentTimeMs;
                }
                com.epicgames.ue4.GameActivity.this.nativeSetMemoryAdvisorState(CurrentMemoryState.ordinal() - 1, AvailableEstimateMB, OOMScore);
                if (CurrentTimeMs - com.epicgames.ue4.GameActivity.this.LastMemoryInfoPollTime < 10000) {
                    ProcessMemory = 0;
                } else {
                    android.app.ActivityManager activityManager = (android.app.ActivityManager) com.epicgames.ue4.GameActivity._activity.getSystemService("activity");
                    int pid = android.os.Process.myPid();
                    int[] pids = {pid};
                    android.os.Debug.MemoryInfo[] memoryInfo = activityManager.getProcessMemoryInfo(pids);
                    int ProcessMemory3 = memoryInfo.length;
                    if (ProcessMemory3 <= 0) {
                        ProcessMemory2 = 0;
                    } else {
                        int ProcessMemory4 = memoryInfo[0].dalvikPss + memoryInfo[0].nativePss + memoryInfo[0].otherPss;
                        if (android.os.Build.VERSION.SDK_INT >= 23) {
                            java.util.Map<java.lang.String, java.lang.String> memstats = memoryInfo[0].getMemoryStats();
                            if (memstats.containsKey("summary.total-pss")) {
                                int ProcessMemory5 = java.lang.Integer.parseInt(memstats.get("summary.total-pss"));
                                ProcessMemory2 = ProcessMemory5;
                            } else {
                                ProcessMemory2 = ProcessMemory4;
                            }
                        } else {
                            ProcessMemory2 = ProcessMemory4;
                        }
                    }
                    com.epicgames.ue4.GameActivity.Log.debug("Used memory: " + ProcessMemory2 + " (" + com.epicgames.ue4.GameActivity.this.FindLineFromStatus("VmRSS:") + ")");
                    com.epicgames.ue4.GameActivity.this.LastMemoryInfoPollTime = CurrentTimeMs;
                    ProcessMemory = ProcessMemory2;
                }
                synchronized (com.epicgames.ue4.GameActivity._activity) {
                    if (ProcessMemory <= 0) {
                        if (com.epicgames.ue4.GameActivity._activity.memoryHandler != null) {
                            com.epicgames.ue4.GameActivity._activity.memoryHandler.postDelayed(this, com.google.android.vending.expansion.downloader.Constants.ACTIVE_THREAD_WATCHDOG);
                        }
                    } else {
                        com.epicgames.ue4.GameActivity._activity.UsedMemory = ProcessMemory;
                        if (com.epicgames.ue4.GameActivity._activity.memoryHandler != null) {
                            com.epicgames.ue4.GameActivity._activity.memoryHandler.postDelayed(this, com.google.android.vending.expansion.downloader.Constants.ACTIVE_THREAD_WATCHDOG);
                        }
                    }
                    throw th;
                }
            }
        };
        android.os.HandlerThread handlerThread = new android.os.HandlerThread("MemoryUsageThread", 19);
        this.memoryHandlerThread = handlerThread;
        handlerThread.start();
        android.os.Handler handler = new android.os.Handler(this.memoryHandlerThread.getLooper());
        this.memoryHandler = handler;
        handler.postDelayed(this.memoryRunnable, 1L);
        android.view.ViewGroup.MarginLayoutParams params3 = new android.view.ViewGroup.MarginLayoutParams(-2, -2);
        params3.setMargins(0, 0, 0, 0);
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(_activity);
        this.activityLayout = linearLayout;
        _activity.setContentView(linearLayout, params3);
        setVolumeControlStream(3);
        if (ANDROID_BUILD_VERSION < 24) {
            params = params3;
        } else {
            android.content.pm.FeatureInfo[] features = getPackageManager().getSystemAvailableFeatures();
            int length = features.length;
            int i2 = 0;
            while (i2 < length) {
                android.content.pm.FeatureInfo feature = features[i2];
                if (feature.name != null) {
                    if (feature.name.equals("android.hardware.vulkan.level")) {
                        java.lang.String dump4 = feature.toString();
                        int index4 = dump4.indexOf("v=");
                        if (index4 >= 0 && (index3 = (dump3 = dump4.substring(index4 + 2)).indexOf(" ")) >= 0) {
                            this.VulkanLevel = java.lang.Integer.parseInt(dump3.substring(i, index3));
                            Log.debug("Vulkan level: " + this.VulkanLevel);
                        }
                    } else if (feature.name.equals("android.hardware.vulkan.version") && (index = (dump = feature.toString()).indexOf("v=")) >= 0 && (index2 = (dump2 = dump.substring(index + 2)).indexOf(" ")) >= 0) {
                        int i3 = java.lang.Integer.parseInt(dump2.substring(0, index2));
                        this.VulkanVersion = i3;
                        int VersionMajor = (i3 >> 22) & 1023;
                        int VersionMinor = (i3 >> 12) & 1023;
                        int VersionPatch = i3 & 4095;
                        this.VulkanVersionString = VersionMajor + "." + VersionMinor + "." + VersionPatch;
                        Log.debug("Vulkan version: " + VersionMajor + "." + VersionMinor + "." + VersionPatch);
                    }
                }
                i2++;
                features = features;
                length = length;
                params3 = params3;
                i = 0;
            }
            params = params3;
        }
        if (getDeviceDefaultOrientation() == 2) {
            boolean bForceLandscape = false;
            if (getPackageManager().hasSystemFeature("com.google.android.tv")) {
                Log.debug("Detected Google TV, will default to landscape");
                bForceLandscape = true;
            } else if (android.os.Build.MANUFACTURER.equals("NVIDIA")) {
                if (android.os.Build.MODEL.equals("SHIELD")) {
                    Log.debug("Detected NVidia Shield, will default to landscape");
                    bForceLandscape = true;
                }
            } else if (android.os.Build.MANUFACTURER.equals("OUYA")) {
                if (android.os.Build.MODEL.toLowerCase().startsWith("ouya_")) {
                    Log.debug("Detected Ouya console (" + android.os.Build.MODEL + "), will default to landscape");
                    bForceLandscape = true;
                }
            } else if (android.os.Build.MANUFACTURER.equals("Amazon") && android.os.Build.MODEL.startsWith("AFT")) {
                Log.debug("Detected Kindle Fire TV (" + android.os.Build.MODEL + "), will default to landscape");
                bForceLandscape = true;
            }
            if (bForceLandscape) {
                Log.debug("Setting screen orientation to landscape because we have detected landscape device");
                _activity.setRequestedOrientation(0);
            }
        }
        appPackageName = getPackageName();
        java.lang.String ProjectName2 = getPackageName();
        java.lang.String ProjectName3 = ProjectName2.substring(ProjectName2.lastIndexOf(46) + 1);
        java.lang.String AppType2 = "";
        try {
            android.content.pm.ApplicationInfo ai = getPackageManager().getApplicationInfo(getPackageName(), 128);
            android.os.Bundle bundle = ai.metaData;
            _bundle = bundle;
            if ((ai.flags & 2) == 0) {
                this.IsForDistribution = true;
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.DepthBufferPreference")) {
                this.DepthBufferPreference = bundle.getInt("com.epicgames.ue4.GameActivity.DepthBufferPreference");
                Log.debug("Found DepthBufferPreference = " + this.DepthBufferPreference);
            } else {
                Log.debug("Did not find DepthBufferPreference, using default.");
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.bPackageDataInsideApk")) {
                PackageDataInsideApkValue = bundle.getBoolean("com.epicgames.ue4.GameActivity.bPackageDataInsideApk") ? 1 : 0;
                Log.debug("Found bPackageDataInsideApk = " + PackageDataInsideApkValue);
            } else {
                PackageDataInsideApkValue = 0;
                Log.debug("Did not find bPackageDataInsideApk, using default.");
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.ProjectName")) {
                ProjectName3 = bundle.getString("com.epicgames.ue4.GameActivity.ProjectName");
                Log.debug("Found ProjectName = " + ProjectName3);
            } else {
                Log.debug("Did not find ProjectName, using package name = " + ProjectName3);
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.AppType")) {
                AppType2 = bundle.getString("com.epicgames.ue4.GameActivity.AppType");
                Log.debug("Found AppType = " + AppType2);
            } else {
                Log.debug("Did not find AppType, using default application type");
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.bHasOBBFiles")) {
                HasOBBFiles = bundle.getBoolean("com.epicgames.ue4.GameActivity.bHasOBBFiles") ? 1 : 0;
                Log.debug("Found bHasOBBFiles = " + HasOBBFiles);
            } else {
                HasOBBFiles = 0;
                Log.debug("Did not find bHasOBBFiles, using default.");
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.bVerifyOBBOnStartUp")) {
                this.VerifyOBBOnStartUp = bundle.getBoolean("com.epicgames.ue4.GameActivity.bVerifyOBBOnStartUp");
                Log.debug("Found bVerifyOBBOnStartUp = " + this.VerifyOBBOnStartUp);
            } else {
                this.VerifyOBBOnStartUp = false;
                Log.debug("Did not find bVerifyOBBOnStartUp, using default.");
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.bShouldHideUI")) {
                this.ShouldHideUI = bundle.getBoolean("com.epicgames.ue4.GameActivity.bShouldHideUI");
                Log.debug("UI hiding set to " + this.ShouldHideUI);
            } else {
                Log.debug("UI hiding not found. Leaving as " + this.ShouldHideUI);
            }
            if (!this.SplashScreenLaunch && android.os.Build.VERSION.SDK_INT >= 28) {
                if (bundle.containsKey("com.epicgames.ue4.GameActivity.bUseDisplayCutout")) {
                    this.UseDisplayCutout = bundle.getBoolean("com.epicgames.ue4.GameActivity.bUseDisplayCutout");
                    Log.debug("Display cutout set to " + this.UseDisplayCutout);
                } else {
                    Log.debug("Display cutout not found. Leaving as " + this.UseDisplayCutout);
                }
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.BuildConfiguration")) {
                this.BuildConfiguration = bundle.getString("com.epicgames.ue4.GameActivity.BuildConfiguration");
                Log.debug("BuildConfiguration set to " + this.BuildConfiguration);
            } else {
                Log.debug("BuildConfiguration not found");
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.bUseExternalFilesDir")) {
                this.UseExternalFilesDir = bundle.getBoolean("com.epicgames.ue4.GameActivity.bUseExternalFilesDir");
                Log.debug("UseExternalFilesDir set to " + this.UseExternalFilesDir);
            } else {
                Log.debug("bUseExternalFilesDir not found. Leaving as " + this.UseExternalFilesDir);
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.bPublicLogFiles")) {
                this.PublicLogFiles = bundle.getBoolean("com.epicgames.ue4.GameActivity.bPublicLogFiles");
                Log.debug("PublicLogFiles set to " + this.PublicLogFiles);
            } else {
                Log.debug("PublicLogFiles not found. Leaving as " + this.PublicLogFiles);
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.bAllowIMU")) {
                this.bAllowIMU = bundle.getBoolean("com.epicgames.ue4.GameActivity.bAllowIMU");
                Log.debug("AllowIMU set to " + this.bAllowIMU);
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.bSupportsVulkan")) {
                this.bSupportsVulkan = bundle.getBoolean("com.epicgames.ue4.GameActivity.bSupportsVulkan");
                Log.debug("SupportsVulkan set to " + this.bSupportsVulkan);
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.EngineBranch")) {
                this.EngineBranch = bundle.getString("com.epicgames.ue4.GameActivity.EngineBranch");
            }
            if (bundle.containsKey("com.epicgames.ue4.GameActivity.ProjectVersion")) {
                this.ProjectVersion = bundle.getString("com.epicgames.ue4.GameActivity.ProjectVersion");
            }
            boolean hasVR = false;
            android.content.Intent vrIntent = new android.content.Intent("android.intent.action.MAIN", (android.net.Uri) null);
            vrIntent.addCategory("com.oculus.intent.category.VR");
            vrIntent.addFlags(32);
            vrIntent.setPackage(getApplicationContext().getPackageName());
            android.content.pm.PackageManager pkgManager = getApplicationContext().getPackageManager();
            if (pkgManager != null && !pkgManager.queryIntentActivities(vrIntent, 32).isEmpty()) {
                hasVR = true;
            }
            if (bundle.containsKey("com.samsung.android.vr.application.mode")) {
                hasVR = true;
            }
            if (hasVR) {
                this.PackagedForOculusMobile = true;
                this.bUsesVrKeyboard = true;
                Log.debug("Found Oculus Mobile mode.");
            } else {
                this.PackagedForOculusMobile = false;
                Log.debug("No Oculus Mobile mode detected.");
            }
        } catch (android.content.pm.PackageManager.NameNotFoundException e5) {
            Log.debug("Failed to load meta-data: NameNotFound: " + e5.getMessage());
        } catch (java.lang.NullPointerException e6) {
            Log.debug("Failed to load meta-data: NullPointer: " + e6.getMessage());
            ProjectName = ProjectName3;
            AppType = "";
        }
        ProjectName = ProjectName3;
        AppType = AppType2;
        ParseCommandline(ProjectName, this.UseExternalFilesDir);
        if (!processSystemInfo(ProjectName, appPackageName)) {
            return;
        }
        java.lang.String APKPath = getPackageResourcePath();
        Log.debug("APK path: " + APKPath);
        com.epicgames.ue4.Logger logger = Log;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("OBB in APK: ");
        sb.append(PackageDataInsideApkValue == 1);
        logger.debug(sb.toString());
        nativeSetGlobalActivity(this.UseExternalFilesDir, this.PublicLogFiles, getFilesDir().getPath(), getExternalFilesDir(null).getPath(), PackageDataInsideApkValue == 1, APKPath);
        nativeSetWindowInfo(getResources().getConfiguration().orientation == 1, this.DepthBufferPreference);
        java.lang.String Language = java.util.Locale.getDefault().toString();
        boolean bDebuggerAttached = android.os.Debug.isDebuggerConnected();
        nativeSetAndroidStartupState(bDebuggerAttached);
        Log.debug("Android version is " + android.os.Build.VERSION.RELEASE);
        Log.debug("Android manufacturer is " + android.os.Build.MANUFACTURER);
        Log.debug("Android model is " + android.os.Build.MODEL);
        Log.debug("Android build number is " + android.os.Build.DISPLAY);
        Log.debug("OS language is set to " + Language);
        Log.debug("Debugger attached is " + bDebuggerAttached);
        nativeSetAndroidVersionInformation(android.os.Build.VERSION.RELEASE, targetSdkVersion, android.os.Build.MANUFACTURER, android.os.Build.MODEL, android.os.Build.DISPLAY, Language);
        try {
            this.VersionCode = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
            nativeSetObbInfo(ProjectName, getApplicationContext().getPackageName(), this.VersionCode, 0, AppType);
        } catch (java.lang.Exception e7) {
            Log.debug("==================================> PackageInfo failure getting .obb info: " + e7.getMessage());
        }
        setVolumeControlStream(3);
        com.epicgames.ue4.GameActivity.ConsoleKeyboardInput consoleKeyboardInput = new com.epicgames.ue4.GameActivity.ConsoleKeyboardInput(this);
        this.consoleInputBox = consoleKeyboardInput;
        consoleKeyboardInput.setInputType(524289);
        android.widget.RelativeLayout consoleInputLayout = new android.widget.RelativeLayout(this);
        android.widget.ImageButton consoleHistoryButton = this.consoleInputBox.getButton();
        this.consoleInputBox.setId(1);
        consoleHistoryButton.setId(2);
        android.widget.RelativeLayout.LayoutParams lpCIB = new android.widget.RelativeLayout.LayoutParams(-1, -2);
        lpCIB.addRule(9);
        lpCIB.addRule(0, 2);
        android.widget.RelativeLayout.LayoutParams lpCHB = new android.widget.RelativeLayout.LayoutParams(-2, -2);
        lpCHB.addRule(11);
        consoleInputLayout.addView(this.consoleInputBox, lpCIB);
        consoleInputLayout.addView(consoleHistoryButton, lpCHB);
        this.consoleSpinner = new android.widget.Spinner(this);
        android.widget.ArrayAdapter<java.lang.String> adapter = new android.widget.ArrayAdapter<>(this, android.R.layout.simple_spinner_item, CONSOLE_SPINNER_ITEMS);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        this.consoleSpinner.setAdapter((android.widget.SpinnerAdapter) adapter);
        this.consoleSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() { // from class: com.epicgames.ue4.GameActivity.9
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(android.widget.AdapterView<?> adapterView, android.view.View view, int pos, long id) {
                if (pos > 0) {
                    com.epicgames.ue4.GameActivity.this.consoleInputBox.setText(adapterView.getItemAtPosition(pos).toString());
                }
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(android.widget.AdapterView<?> adapterView) {
                com.epicgames.ue4.GameActivity.this.consoleInputBox.setText("");
                com.epicgames.ue4.GameActivity.this.consoleSpinner.setSelection(0);
            }
        });
        android.widget.LinearLayout linearLayout2 = new android.widget.LinearLayout(this);
        this.consoleAlertLayout = linearLayout2;
        linearLayout2.setOrientation(1);
        this.consoleAlertLayout.addView(this.consoleSpinner);
        this.consoleAlertLayout.addView(consoleInputLayout);
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("Console Window - Enter Command").setMessage("").setView(this.consoleAlertLayout).setPositiveButton("Ok", new android.content.DialogInterface.OnClickListener() { // from class: com.epicgames.ue4.GameActivity.11
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(android.content.DialogInterface dialog2, int id) {
                java.lang.String message = com.epicgames.ue4.GameActivity.this.consoleInputBox.getText().toString().trim();
                com.epicgames.ue4.GameActivity.this.consoleInputBox.removeHistory(message);
                com.epicgames.ue4.GameActivity.this.consoleInputBox.addHistory(message);
                com.epicgames.ue4.GameActivity.this.nativeConsoleCommand(message);
                com.epicgames.ue4.GameActivity.this.consoleInputBox.setText(" ");
                com.epicgames.ue4.GameActivity.this.consoleSpinner.setSelection(0);
                com.epicgames.ue4.GameActivity.this.consoleInputBox.setText("");
                dialog2.dismiss();
                com.epicgames.ue4.GameActivity.this.CurrentDialogType = com.epicgames.ue4.GameActivity.EAlertDialogType.None;
            }
        }).setNegativeButton("Cancel", new android.content.DialogInterface.OnClickListener() { // from class: com.epicgames.ue4.GameActivity.10
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(android.content.DialogInterface dialog2, int id) {
                com.epicgames.ue4.GameActivity.this.consoleInputBox.setText(" ");
                com.epicgames.ue4.GameActivity.this.consoleSpinner.setSelection(0);
                com.epicgames.ue4.GameActivity.this.consoleInputBox.setText("");
                dialog2.dismiss();
                com.epicgames.ue4.GameActivity.this.CurrentDialogType = com.epicgames.ue4.GameActivity.EAlertDialogType.None;
            }
        });
        this.consoleAlert = builder.create();
        android.widget.EditText editText = new android.widget.EditText(this);
        this.virtualKeyboardInputBox = editText;
        editText.addTextChangedListener(new android.text.TextWatcher() { // from class: com.epicgames.ue4.GameActivity.12
            @Override // android.text.TextWatcher
            public void beforeTextChanged(java.lang.CharSequence charSequence, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(android.text.Editable s) {
                java.lang.String message = com.epicgames.ue4.GameActivity.this.virtualKeyboardInputBox.getText().toString();
                com.epicgames.ue4.GameActivity.this.nativeVirtualKeyboardChanged(message);
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(java.lang.CharSequence charSequence, int start, int before, int count) {
            }
        });
        android.app.AlertDialog.Builder builder2 = new android.app.AlertDialog.Builder(this);
        builder2.setTitle("").setView(this.virtualKeyboardInputBox).setPositiveButton("Ok", new android.content.DialogInterface.OnClickListener() { // from class: com.epicgames.ue4.GameActivity.14
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(android.content.DialogInterface dialog2, int id) {
                java.lang.String message = com.epicgames.ue4.GameActivity.this.virtualKeyboardInputBox.getText().toString();
                com.epicgames.ue4.GameActivity.this.nativeVirtualKeyboardResult(true, message);
                com.epicgames.ue4.GameActivity.this.virtualKeyboardInputBox.setText(" ");
                dialog2.dismiss();
                com.epicgames.ue4.GameActivity.this.CurrentDialogType = com.epicgames.ue4.GameActivity.EAlertDialogType.None;
            }
        }).setNegativeButton("Cancel", new android.content.DialogInterface.OnClickListener() { // from class: com.epicgames.ue4.GameActivity.13
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(android.content.DialogInterface dialog2, int id) {
                com.epicgames.ue4.GameActivity gameActivity = com.epicgames.ue4.GameActivity.this;
                gameActivity.nativeVirtualKeyboardChanged(gameActivity.virtualKeyboardPreviousContents);
                com.epicgames.ue4.GameActivity.this.nativeVirtualKeyboardResult(false, " ");
                com.epicgames.ue4.GameActivity.this.virtualKeyboardInputBox.setText(" ");
                dialog2.dismiss();
                com.epicgames.ue4.GameActivity.this.CurrentDialogType = com.epicgames.ue4.GameActivity.EAlertDialogType.None;
            }
        });
        this.virtualKeyboardAlert = builder2.create();
        com.epicgames.ue4.GooglePlayLicensing.GoogleLicensing = new com.epicgames.ue4.GooglePlayLicensing();
        com.epicgames.ue4.GooglePlayLicensing.GoogleLicensing.Init(this, Log);
        if (PackageDataInsideApkValue == 1 || HasOBBFiles == 0) {
            this.HasAllFiles = true;
        }
        if (!this.HasAllFiles && !this.VerifyOBBOnStartUp) {
            this.HasAllFiles = com.epicgames.ue4.DownloadShim.expansionFilesDelivered(this, this.VersionCode);
        }
        this.containerFrameLayout = new android.widget.FrameLayout(_activity);
        this.virtualKeyboardLayout = new android.widget.LinearLayout(_activity);
        getWindow().takeSurface(null);
        android.view.SurfaceView surfaceView = new android.view.SurfaceView(this);
        this.MySurfaceView = surfaceView;
        surfaceView.setBackgroundColor(0);
        this.MySurfaceView.getHolder().addCallback(this);
        this.containerFrameLayout.addView(this.MySurfaceView);
        this.containerFrameLayout.addView(this.virtualKeyboardLayout);
        setContentView(this.containerFrameLayout);
        android.view.View viewFindViewById = findViewById(android.R.id.content);
        this.mainView = viewFindViewById;
        viewFindViewById.setFocusable(true);
        this.mainView.setFocusableInTouchMode(true);
        this.mainDecorView = getWindow().getDecorView();
        this.mainDecorViewRect = new android.graphics.Rect();
        android.view.View mainRootView = this.mainDecorView.findViewById(android.R.id.content).getRootView();
        if (android.os.Build.VERSION.SDK_INT > 19) {
            mainRootView.setOnApplyWindowInsetsListener(new android.view.View.OnApplyWindowInsetsListener() { // from class: com.epicgames.ue4.GameActivity.15
                @Override // android.view.View.OnApplyWindowInsetsListener
                public android.view.WindowInsets onApplyWindowInsets(android.view.View v, android.view.WindowInsets insets) {
                    android.view.DisplayCutout cutout;
                    if (android.os.Build.VERSION.SDK_INT >= 28 && (cutout = insets.getDisplayCutout()) != null) {
                        new android.graphics.Rect();
                        com.epicgames.ue4.GameActivity.this.mainDecorView.getDrawingRect(com.epicgames.ue4.GameActivity.this.mainDecorViewRect);
                        android.view.Display display = com.epicgames.ue4.GameActivity.this.getWindowManager().getDefaultDisplay();
                        android.graphics.Point displaySize = new android.graphics.Point();
                        display.getRealSize(displaySize);
                        float invX = 1.0f / (((float) displaySize.x) != 0.0f ? displaySize.x : 1.0f);
                        float invY = 1.0f / (((float) displaySize.y) != 0.0f ? displaySize.y : 1.0f);
                        android.graphics.RectF rectF = com.epicgames.ue4.GameActivity.this.safezoneF;
                        android.graphics.Rect rect = com.epicgames.ue4.GameActivity.this.safezone;
                        int safeInsetLeft = cutout.getSafeInsetLeft();
                        rect.left = safeInsetLeft;
                        rectF.left = safeInsetLeft * invX;
                        android.graphics.RectF rectF2 = com.epicgames.ue4.GameActivity.this.safezoneF;
                        android.graphics.Rect rect2 = com.epicgames.ue4.GameActivity.this.safezone;
                        int safeInsetTop = cutout.getSafeInsetTop();
                        rect2.top = safeInsetTop;
                        rectF2.top = safeInsetTop * invY;
                        android.graphics.RectF rectF3 = com.epicgames.ue4.GameActivity.this.safezoneF;
                        android.graphics.Rect rect3 = com.epicgames.ue4.GameActivity.this.safezone;
                        int safeInsetRight = cutout.getSafeInsetRight();
                        rect3.right = safeInsetRight;
                        rectF3.right = safeInsetRight * invX;
                        android.graphics.RectF rectF4 = com.epicgames.ue4.GameActivity.this.safezoneF;
                        android.graphics.Rect rect4 = com.epicgames.ue4.GameActivity.this.safezone;
                        int safeInsetBottom = cutout.getSafeInsetBottom();
                        rect4.bottom = safeInsetBottom;
                        rectF4.bottom = safeInsetBottom * invY;
                        com.epicgames.ue4.GameActivity.this.nativeSetSafezoneInfo(displaySize.y > displaySize.x, com.epicgames.ue4.GameActivity.this.safezoneF.left, com.epicgames.ue4.GameActivity.this.safezoneF.top, com.epicgames.ue4.GameActivity.this.safezoneF.right, com.epicgames.ue4.GameActivity.this.safezoneF.bottom);
                    }
                    return insets;
                }
            });
        }
        createVirtualKeyboardInput();
        this.mainView.getViewTreeObserver().addOnGlobalLayoutListener(new android.view.ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.epicgames.ue4.GameActivity.16
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                android.graphics.Rect visibleRect = new android.graphics.Rect();
                android.view.View visibleView = com.epicgames.ue4.GameActivity.this.mainView.getRootView();
                visibleView.getWindowVisibleDisplayFrame(visibleRect);
                com.epicgames.ue4.GameActivity.this.mainDecorView.getDrawingRect(com.epicgames.ue4.GameActivity.this.mainDecorViewRect);
                int leftDiff = java.lang.Math.abs(com.epicgames.ue4.GameActivity.this.mainDecorViewRect.left - visibleRect.left);
                int topDiff = java.lang.Math.abs(com.epicgames.ue4.GameActivity.this.mainDecorViewRect.top - visibleRect.top);
                int rightDiff = java.lang.Math.abs(com.epicgames.ue4.GameActivity.this.mainDecorViewRect.right - visibleRect.right);
                int bottomDiff = java.lang.Math.abs(com.epicgames.ue4.GameActivity.this.mainDecorViewRect.bottom - visibleRect.bottom);
                android.graphics.Rect keyboardRect = new android.graphics.Rect();
                keyboardRect.left = rightDiff > 0 ? visibleRect.right : com.epicgames.ue4.GameActivity.this.mainDecorViewRect.left;
                keyboardRect.top = bottomDiff > 0 ? visibleRect.bottom : com.epicgames.ue4.GameActivity.this.mainDecorViewRect.top;
                keyboardRect.right = leftDiff > 0 ? visibleRect.left : com.epicgames.ue4.GameActivity.this.mainDecorViewRect.right;
                keyboardRect.bottom = topDiff > 0 ? visibleRect.top : com.epicgames.ue4.GameActivity.this.mainDecorViewRect.bottom;
                int keyboardYPos = visibleRect.bottom - com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.getHeight();
                if (keyboardYPos < 0) {
                    keyboardYPos = visibleRect.top + com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.getHeight();
                }
                int visibleScreenYOffset = java.lang.Math.max(bottomDiff, topDiff);
                boolean bSoftKeyboardPopup = visibleScreenYOffset > 200;
                boolean bFloatingKeyboardPopup = visibleScreenYOffset >= 0 && visibleScreenYOffset <= 200;
                if (bSoftKeyboardPopup || bFloatingKeyboardPopup) {
                    if (com.epicgames.ue4.GameActivity.this.bKeyboardShowing) {
                        com.epicgames.ue4.GameActivity.this.nativeVirtualKeyboardShown(keyboardRect.left, keyboardRect.top, keyboardRect.right, keyboardRect.bottom);
                        com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.getLayoutParams().width = java.lang.Math.abs(visibleRect.right - visibleRect.left);
                        com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.setX(leftDiff);
                        com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.setY(keyboardYPos);
                        com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.setVisibility(0);
                        com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.requestFocus();
                    }
                    com.epicgames.ue4.GameActivity.this.AndroidThunkJava_ResizeKeyboard(true, keyboardRect, visibleRect);
                    return;
                }
                if (com.epicgames.ue4.GameActivity.this.bKeyboardShowing) {
                    com.epicgames.ue4.GameActivity.this.nativeVirtualKeyboardShown(keyboardRect.left, keyboardRect.top, keyboardRect.right, keyboardRect.bottom);
                    if (com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.getY() > 0.0f) {
                        com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.setVisibility(8);
                        com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.setY(-1000.0f);
                    }
                }
                com.epicgames.ue4.GameActivity.this.AndroidThunkJava_ResizeKeyboard(false, keyboardRect, visibleRect);
            }
        });
        clipboardManager = (android.content.ClipboardManager) getSystemService("clipboard");
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            android.os.PowerManager powerManager = (android.os.PowerManager) getSystemService("power");
            powerManager.addThermalStatusListener(getMainExecutor(), new android.os.PowerManager.OnThermalStatusChangedListener() { // from class: com.epicgames.ue4.GameActivity.17
                @Override // android.os.PowerManager.OnThermalStatusChangedListener
                public void onThermalStatusChanged(int status) {
                    com.epicgames.ue4.GameActivity.Log.debug("=== Thermal status changed to " + status);
                    com.epicgames.ue4.GameActivity.this.nativeOnThermalStatusChangedListener(status);
                }
            });
        }
        try {
            com.google.android.gms.common.api.GoogleApiClient.Builder gbuilder = new com.google.android.gms.common.api.GoogleApiClient.Builder(this);
            gbuilder.addConnectionCallbacks(this);
            gbuilder.addOnConnectionFailedListener(this);
            gbuilder.addApiIfAvailable(com.google.android.gms.games.Games.API, com.google.android.gms.games.Games.SCOPE_GAMES);
            this.googleClient = gbuilder.build();
        } catch (java.lang.Exception e8) {
            Log.debug("GoogleApiClient exception caught: " + e8.toString());
        }
        com.epicgames.ue4.Logger logger2 = Log;
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        sb2.append("googleClient is ");
        sb2.append(this.googleClient == null ? "disabled" : "valid");
        logger2.debug(sb2.toString());
        Log.debug("==============> GameActive.onCreate complete!");
    }

    public void AndroidThunkJava_ResizeKeyboard(boolean bShow, android.graphics.Rect keyboardRect, android.graphics.Rect visibleRect) {
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(android.hardware.Sensor sensor, int accuracy) {
    }

    public void restoreTranslucentBarsDelayed() {
        restoreTransparentBars();
        this.mRestoreImmersiveModeHandler.postDelayed(this.restoreImmersiveModeRunnable, 500L);
    }

    public void restoreTransparentBars() {
        if (android.os.Build.VERSION.SDK_INT >= 19) {
            try {
                android.view.View decorView = getWindow().getDecorView();
                Log.debug("=== Restoring Transparent Bars ===");
                decorView.setSystemUiVisibility(1798);
                decorView.setSystemUiVisibility(5894);
            } catch (java.lang.Exception e) {
            }
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, android.view.KeyEvent event) {
        if ((keyCode == 4 || keyCode == 25 || keyCode == 24) && this.ShouldHideUI) {
            Log.debug("=== Restoring Transparent Bars due to KeyCode ===");
            restoreTranslucentBarsDelayed();
        }
        return super.onKeyDown(keyCode, event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onResumeBody() {
        if (this.bAllowIMU) {
            Log.debug("Registering sensor listeners");
            android.hardware.Sensor sensor = this.accelerometer;
            if (sensor != null) {
                this.sensorManager.registerListener(this, sensor, 1);
            }
            android.hardware.Sensor sensor2 = this.magnetometer;
            if (sensor2 != null) {
                this.sensorManager.registerListener(this, sensor2, 1);
            }
            android.hardware.Sensor sensor3 = this.gyroscope;
            if (sensor3 != null) {
                this.sensorManager.registerListener(this, sensor3, 1);
            }
        }
        nativeSetWindowInfo(getResources().getConfiguration().orientation == 1, this.DepthBufferPreference);
        if (this.ShouldHideUI) {
            restoreTransparentBars();
            android.view.View decorView = getWindow().getDecorView();
            decorView.setOnSystemUiVisibilityChangeListener(new android.view.View.OnSystemUiVisibilityChangeListener() { // from class: com.epicgames.ue4.GameActivity.19
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public void onSystemUiVisibilityChange(int visibility) {
                    com.epicgames.ue4.GameActivity.Log.debug("=== Restoring Transparent Bars due to Visibility Change ===");
                    com.epicgames.ue4.GameActivity.this.restoreTransparentBars();
                }
            });
            decorView.setOnFocusChangeListener(new android.view.View.OnFocusChangeListener() { // from class: com.epicgames.ue4.GameActivity.20
                @Override // android.view.View.OnFocusChangeListener
                public void onFocusChange(android.view.View v, boolean hasFocus) {
                    com.epicgames.ue4.GameActivity.Log.debug("=== Restoring Transparent Bars due to Focus Change ===");
                    com.epicgames.ue4.GameActivity.this.restoreTransparentBars();
                }
            });
        }
        if (this.UseDisplayCutout) {
            android.view.WindowManager.LayoutParams params = getWindow().getAttributes();
            if (params.layoutInDisplayCutoutMode != 1) {
                params.layoutInDisplayCutoutMode = 1;
                getWindow().setAttributes(params);
            }
        }
        if (this.HasAllFiles) {
            Log.debug("==============> Resuming main init");
            nativeResumeMainInit();
            this.InitCompletedOK = true;
        } else {
            nativeOnInitialDownloadStarted();
            Log.debug("==============> Posting request for downloader activity");
            android.os.Handler downloadHandler = new android.os.Handler();
            downloadHandler.post(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.21
                @Override // java.lang.Runnable
                public void run() {
                    com.epicgames.ue4.GameActivity.Log.debug("==============> Starting activity to check files and download if required");
                    android.content.Intent intent = new android.content.Intent(com.epicgames.ue4.GameActivity._activity, com.epicgames.ue4.DownloadShim.GetDownloaderType());
                    intent.addFlags(65536);
                    com.epicgames.ue4.GameActivity.this.startActivityForResult(intent, com.epicgames.ue4.GameActivity.DOWNLOAD_ACTIVITY_ID);
                    if (com.epicgames.ue4.GameActivity.this.noActionAnimID != -1) {
                        com.epicgames.ue4.GameActivity gameActivity = com.epicgames.ue4.GameActivity.this;
                        gameActivity.overridePendingTransition(gameActivity.noActionAnimID, com.epicgames.ue4.GameActivity.this.noActionAnimID);
                    }
                }
            });
        }
        LocalNotificationCheckAppOpen();
        this.bKeyboardShowing = false;
        Log.debug("==============> GameActive.onResume complete!");
    }

    @Override // android.app.NativeActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        synchronized (this) {
            if (this.memoryHandler == null && this.memoryRunnable != null) {
                Log.debug("onResume: start memory reporter runnable");
                android.os.Handler handler = new android.os.Handler(this.memoryHandlerThread.getLooper());
                this.memoryHandler = handler;
                handler.postDelayed(this.memoryRunnable, 1000L);
            }
        }
        if (this.ShouldHideUI) {
            restoreTransparentBars();
            android.view.View decorView = getWindow().getDecorView();
            decorView.setOnSystemUiVisibilityChangeListener(new android.view.View.OnSystemUiVisibilityChangeListener() { // from class: com.epicgames.ue4.GameActivity.22
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public void onSystemUiVisibilityChange(int visibility) {
                    com.epicgames.ue4.GameActivity.Log.debug("=== Restoring Transparent Bars due to Visibility Change ===");
                    com.epicgames.ue4.GameActivity.this.restoreTransparentBars();
                }
            });
            decorView.setOnFocusChangeListener(new android.view.View.OnFocusChangeListener() { // from class: com.epicgames.ue4.GameActivity.23
                @Override // android.view.View.OnFocusChangeListener
                public void onFocusChange(android.view.View v, boolean hasFocus) {
                    com.epicgames.ue4.GameActivity.Log.debug("=== Restoring Transparent Bars due to Focus Change ===");
                    com.epicgames.ue4.GameActivity.this.restoreTransparentBars();
                }
            });
        }
        if (this.UseDisplayCutout) {
            android.view.WindowManager.LayoutParams params = getWindow().getAttributes();
            if (params.layoutInDisplayCutoutMode != 1) {
                params.layoutInDisplayCutoutMode = 1;
                getWindow().setAttributes(params);
            }
        }
        AndroidThunkJava_KeepScreenOn(this.bKeepScreenOn);
        SetDisableScreenCaptureInternal(AndroidThunkJava_IsScreenCaptureDisabled());
        if (this.bForceGameEndWithError || this.bForceGameEndWithWarning) {
            boolean z = this.bForceGameEndWithWarning;
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.24
                @Override // java.lang.Runnable
                public void run() {
                    if (com.epicgames.ue4.GameActivity.this.ForceGameDialog != null) {
                        return;
                    }
                    android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(com.epicgames.ue4.GameActivity._activity);
                    dialog.setCancelable(false);
                    dialog.setTitle(com.epicgames.ue4.GameActivity.this.ForceExitCaption);
                    dialog.setMessage(com.epicgames.ue4.GameActivity.this.ForceExitMessage);
                    if (!com.epicgames.ue4.GameActivity.this.ForceExitLink.equals("")) {
                        dialog.setNeutralButton(com.epicgames.ue4.GameActivity.this.ForceExitHelpButtonText, new android.content.DialogInterface.OnClickListener() { // from class: com.epicgames.ue4.GameActivity.24.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(android.content.DialogInterface dialog2, int id) {
                                dialog2.dismiss();
                                com.epicgames.ue4.GameActivity.this.AndroidThunkJava_LaunchURL(com.epicgames.ue4.GameActivity.this.ForceExitLink);
                                com.epicgames.ue4.GameActivity.this.AndroidThunkJava_ForceQuit();
                            }
                        });
                    }
                    if (com.epicgames.ue4.GameActivity.this.bForceGameEndWithWarning) {
                        dialog.setNegativeButton(com.epicgames.ue4.GameActivity.this.ForceExitContinueButtonText, new android.content.DialogInterface.OnClickListener() { // from class: com.epicgames.ue4.GameActivity.24.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(android.content.DialogInterface dialog2, int id) {
                                dialog2.dismiss();
                                com.epicgames.ue4.GameActivity.this.ForceGameDialog = null;
                                com.epicgames.ue4.GameActivity.this.bForceGameEndWithWarning = false;
                                com.epicgames.ue4.GameActivity.this.onResumeBody();
                            }
                        });
                    }
                    if (!com.epicgames.ue4.GameActivity.this.ForceExitUpdateButtonText.equals("")) {
                        dialog.setPositiveButton(com.epicgames.ue4.GameActivity.this.ForceExitUpdateButtonText, new android.content.DialogInterface.OnClickListener() { // from class: com.epicgames.ue4.GameActivity.24.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(android.content.DialogInterface dialog2, int id) {
                                dialog2.dismiss();
                                if ((com.epicgames.ue4.GameActivity.ANDROID_BUILD_VERSION < 16 || com.epicgames.ue4.GameActivity.ANDROID_BUILD_VERSION >= 19) && com.epicgames.ue4.GameActivity.this.AndroidThunkJava_isIntentActionAvailable("android.settings.SYSTEM_UPDATE_SETTINGS")) {
                                    com.epicgames.ue4.GameActivity.this.AndroidThunkJava_OpenIntentAction("android.settings.SYSTEM_UPDATE_SETTINGS");
                                } else {
                                    com.epicgames.ue4.GameActivity.this.AndroidThunkJava_OpenIntentAction("android.settings.SETTINGS");
                                }
                                com.epicgames.ue4.GameActivity.this.AndroidThunkJava_ForceQuit();
                            }
                        });
                    } else {
                        dialog.setPositiveButton(com.epicgames.ue4.GameActivity.this.ForceExitQuitButtonText, new android.content.DialogInterface.OnClickListener() { // from class: com.epicgames.ue4.GameActivity.24.4
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(android.content.DialogInterface dialog2, int id) {
                                dialog2.dismiss();
                                com.epicgames.ue4.GameActivity.this.AndroidThunkJava_ForceQuit();
                            }
                        });
                    }
                    com.epicgames.ue4.GameActivity.this.ForceGameDialog = dialog.create();
                    com.epicgames.ue4.GameActivity.this.ForceGameDialog.show();
                }
            });
        } else {
            onResumeBody();
        }
    }

    @Override // android.app.NativeActivity, android.app.Activity
    protected void onPause() {
        synchronized (this) {
            if (this.memoryHandler != null) {
                Log.debug("onPause: stop memory reporter runnable");
                this.memoryHandler.removeCallbacks(this.memoryRunnable);
                this.memoryHandler = null;
            }
        }
        if (this.bAllowIMU) {
            Log.debug("Unregistering sensor listeners");
            this.sensorManager.unregisterListener(this);
        }
        if (this.bKeyboardShowing) {
            AndroidThunkJava_HideVirtualKeyboardInput();
        }
        if (this.CurrentDialogType != com.epicgames.ue4.GameActivity.EAlertDialogType.None) {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.25
                @Override // java.lang.Runnable
                public void run() {
                    int i = com.epicgames.ue4.GameActivity.AnonymousClass50.$SwitchMap$com$epicgames$ue4$GameActivity$EAlertDialogType[com.epicgames.ue4.GameActivity.this.CurrentDialogType.ordinal()];
                    if (i == 1) {
                        com.epicgames.ue4.GameActivity.this.virtualKeyboardAlert.hide();
                    } else if (i == 2) {
                        com.epicgames.ue4.GameActivity.this.consoleAlert.hide();
                    } else {
                        com.epicgames.ue4.GameActivity.Log.debug("ERROR: Unknown EAlertDialogType!");
                    }
                }
            });
        }
        super.onPause();
        Log.debug("==============> GameActive.onPause complete!");
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(android.os.Bundle outState, android.os.PersistableBundle outPersistentState) {
        super.onSaveInstanceState(outState, outPersistentState);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, java.lang.String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(android.hardware.SensorEvent event) {
        if (this.bAllowIMU && this.accelerometer != null && this.magnetometer != null) {
            boolean bUpdate = false;
            boolean bGyroUpdate = false;
            if (event.sensor.getType() == 1) {
                java.lang.System.arraycopy(event.values, 0, current_accelerometer, 0, 3);
                bUpdate = true;
                if (!first_acceleration_sample) {
                    float[] fArr = filtered_gravity;
                    float[] fArr2 = last_gravity;
                    float f = fArr2[0] * SampleDecayRate;
                    float[] fArr3 = current_accelerometer;
                    fArr[0] = f + (fArr3[0] * 0.14999998f);
                    fArr[1] = (fArr2[1] * SampleDecayRate) + (fArr3[1] * 0.14999998f);
                    fArr[2] = (fArr2[2] * SampleDecayRate) + (fArr3[2] * 0.14999998f);
                }
                first_acceleration_sample = false;
                last_gravity = filtered_gravity;
            } else if (event.sensor.getType() == 2) {
                java.lang.System.arraycopy(event.values, 0, current_magnetometer, 0, 3);
                bUpdate = true;
            } else if (event.sensor.getType() == 4) {
                java.lang.System.arraycopy(event.values, 0, current_gyroscope, 0, 3);
                bUpdate = true;
                bGyroUpdate = true;
            }
            if (bUpdate) {
                android.hardware.SensorManager.getRotationMatrix(this.rotationMatrix, null, current_accelerometer, current_magnetometer);
                android.hardware.SensorManager.getOrientation(this.rotationMatrix, this.orientationAngles);
                synchronized (this) {
                    float[] fArr4 = filtered_gravity;
                    current_gravity = fArr4;
                    this.current_tilt[0] = this.orientationAngles[1];
                    this.current_tilt[1] = this.orientationAngles[2];
                    this.current_tilt[2] = this.orientationAngles[0];
                    current_acceleration[0] = current_accelerometer[0] - fArr4[0];
                    current_acceleration[1] = current_accelerometer[1] - fArr4[1];
                    current_acceleration[2] = current_accelerometer[2] - fArr4[2];
                    if (bGyroUpdate) {
                        current_rotation_rate = current_gyroscope;
                    } else if (this.gyroscope == null) {
                        current_rotation_rate[0] = this.current_tilt[0] - last_tilt[0];
                        current_rotation_rate[1] = this.current_tilt[1] - last_tilt[1];
                        current_rotation_rate[2] = this.current_tilt[2] - last_tilt[2];
                    }
                    last_tilt = this.current_tilt;
                }
                this.bSensorDataUpdated = true;
            }
        }
    }

    public void AndroidThunkJava_PushSensorEvents() {
        if (this.bAllowIMU) {
            synchronized (this) {
                if (this.bSensorDataUpdated) {
                    nativeHandleSensorEvents(this.current_tilt, current_rotation_rate, current_gravity, current_acceleration);
                    this.bSensorDataUpdated = false;
                }
            }
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(android.content.Intent newIntent) {
        super.onNewIntent(newIntent);
        setIntent(newIntent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        if (level == 5) {
            Log.debug("==============> GameActive.onTrimMemory(TRIM_MEMORY_RUNNING_MODERATE) called!");
        } else if (level == 10) {
            Log.debug("==============> GameActive.onTrimMemory(TRIM_MEMORY_RUNNING_LOW) called!");
        } else if (level == 15) {
            Log.debug("==============> GameActive.onTrimMemory(TRIM_MEMORY_RUNNING_CRITICAL) called!");
        } else if (level == 20) {
            Log.debug("==============> GameActive.onTrimMemory(TRIM_MEMORY_UI_HIDDEN) called!");
        } else if (level == 40) {
            Log.debug("==============> GameActive.onTrimMemory(TRIM_MEMORY_BACKGROUND) called!");
        } else if (level == 60) {
            Log.debug("==============> GameActive.onTrimMemory(TRIM_MEMORY_MODERATE) called!");
        } else if (level == 80) {
            Log.debug("==============> GameActive.onTrimMemory(TRIM_MEMORY_COMPLETE) called!");
        } else {
            Log.debug("==============> GameActive.onTrimMemory(" + level + ") called!");
        }
        nativeOnTrimMemory(level);
    }

    @Override // android.app.NativeActivity, android.app.Activity
    public void onStop() {
        com.epicgames.ue4.ConsoleCmdReceiver consoleCmdReceiver = this.consoleCmdReceiver;
        if (consoleCmdReceiver != null) {
            unregisterReceiver(consoleCmdReceiver);
        }
        super.onStop();
        Log.debug("==============> GameActive.onStop complete!");
    }

    @Override // android.app.NativeActivity, android.app.Activity
    public void onDestroy() {
        synchronized (this) {
            if (this.memoryHandler != null) {
                Log.debug("onDestroy: destroy memoryHandler");
                this.memoryHandler.removeCallbacks(this.memoryRunnable);
                this.memoryHandler = null;
            }
            if (this.memoryHandlerThread != null) {
                Log.debug("onDestroy: destroy memoryHandlerThread");
                this.memoryHandlerThread.quit();
                this.memoryHandlerThread = null;
            }
        }
        com.epicgames.ue4.StoreHelper storeHelper = this.IapStoreHelper;
        if (storeHelper != null) {
            storeHelper.onDestroy();
        }
        super.onDestroy();
        Log.debug("==============> GameActive.onDestroy complete!");
    }

    @Override // android.app.NativeActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        boolean bPortrait = newConfig.orientation == 1;
        nativeOnConfigurationChanged(bPortrait);
    }

    @Override // android.app.NativeActivity, android.view.SurfaceHolder.Callback
    public void surfaceChanged(android.view.SurfaceHolder holder, int format, int width, int height) {
        if (this.bUseSurfaceView) {
            int newWidth = this.DesiredHolderWidth;
            if (newWidth <= 0) {
                newWidth = width;
            }
            int newHeight = this.DesiredHolderHeight;
            if (newHeight <= 0) {
                newHeight = height;
            }
            super.surfaceChanged(holder, format, newWidth, newHeight);
            holder.setFixedSize(newWidth, newHeight);
            nativeSetSurfaceViewInfo(holder.getSurfaceFrame().width(), holder.getSurfaceFrame().height());
            return;
        }
        super.surfaceChanged(holder, format, width, height);
    }

    public void AndroidThunkJava_ShowHiddenAlertDialog() {
        if (this.CurrentDialogType != com.epicgames.ue4.GameActivity.EAlertDialogType.None) {
            Log.debug("==============> [JAVA] AndroidThunkJava_ShowHiddenAlertDialog() - Showing " + this.CurrentDialogType);
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.26
                @Override // java.lang.Runnable
                public void run() {
                    int i = com.epicgames.ue4.GameActivity.AnonymousClass50.$SwitchMap$com$epicgames$ue4$GameActivity$EAlertDialogType[com.epicgames.ue4.GameActivity.this.CurrentDialogType.ordinal()];
                    if (i == 1) {
                        com.epicgames.ue4.GameActivity.this.virtualKeyboardAlert.show();
                    } else if (i == 2) {
                        com.epicgames.ue4.GameActivity.this.consoleAlert.show();
                    } else {
                        com.epicgames.ue4.GameActivity.Log.debug("ERROR: Unknown EAlertDialogType!");
                    }
                }
            });
        }
    }

    public boolean AndroidThunkJava_IsScreensaverEnabled() {
        return !this.bKeepScreenOn;
    }

    public void AndroidThunkJava_KeepScreenOn(boolean Enable) {
        this.bKeepScreenOn = Enable;
        if (Enable) {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.27
                @Override // java.lang.Runnable
                public void run() {
                    com.epicgames.ue4.GameActivity.Log.debug("==============> [JAVA] AndroidThunkJava_KeepScreenOn(true) - Disabled screen saver");
                    com.epicgames.ue4.GameActivity._activity.getWindow().addFlags(128);
                }
            });
        } else {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.28
                @Override // java.lang.Runnable
                public void run() {
                    com.epicgames.ue4.GameActivity.Log.debug("==============> [JAVA] AndroidThunkJava_KeepScreenOn(false) - Enabled screen saver");
                    com.epicgames.ue4.GameActivity._activity.getWindow().clearFlags(128);
                }
            });
        }
    }

    public boolean AndroidThunkJava_IsScreenCaptureDisabled() {
        return this.NumTimesScreenCaptureDisabled != 0;
    }

    private void SetDisableScreenCaptureInternal(boolean bDisable) {
        if (bDisable) {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.29
                @Override // java.lang.Runnable
                public void run() {
                    com.epicgames.ue4.GameActivity.Log.debug("==============> [JAVA] AndroidThunkJava_DisableScreenCapture(true) - Disabled screen captures");
                    com.epicgames.ue4.GameActivity._activity.getWindow().addFlags(8192);
                }
            });
        } else {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.30
                @Override // java.lang.Runnable
                public void run() {
                    com.epicgames.ue4.GameActivity.Log.debug("==============> [JAVA] AndroidThunkJava_DisableScreenCapture(false) - Enabled screen captures");
                    com.epicgames.ue4.GameActivity._activity.getWindow().clearFlags(8192);
                }
            });
        }
    }

    public void AndroidThunkJava_DisableScreenCapture(boolean bDisable) {
        boolean bWasDisabled = AndroidThunkJava_IsScreenCaptureDisabled();
        this.NumTimesScreenCaptureDisabled += bDisable ? 1 : -1;
        if (AndroidThunkJava_IsScreenCaptureDisabled() != bWasDisabled) {
            SetDisableScreenCaptureInternal(!bWasDisabled);
        }
    }

    private class VibrateRunnable implements java.lang.Runnable {
        private int duration;
        private android.os.Vibrator vibrator;

        VibrateRunnable(int Duration, android.os.Vibrator vibrator) {
            this.duration = Duration;
            this.vibrator = vibrator;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.duration;
            if (i < 1) {
                this.vibrator.cancel();
            } else {
                this.vibrator.vibrate(i);
            }
        }
    }

    public void AndroidThunkJava_Vibrate(int Duration) {
        android.os.Vibrator vibrator = (android.os.Vibrator) getSystemService("vibrator");
        if (vibrator != null) {
            _activity.runOnUiThread(new com.epicgames.ue4.GameActivity.VibrateRunnable(Duration, vibrator));
        }
    }

    public void AndroidThunkJava_ShowConsoleWindow(java.lang.String Formats) {
        if (this.consoleAlert.isShowing()) {
            Log.debug("Console already showing.");
            return;
        }
        this.consoleInputBox.setHistoryEnd();
        this.consoleAlert.setMessage("[Available texture formats: " + Formats + "]");
        _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.31
            @Override // java.lang.Runnable
            public void run() {
                if (!com.epicgames.ue4.GameActivity.this.consoleAlert.isShowing()) {
                    com.epicgames.ue4.GameActivity.Log.debug("Console not showing yet");
                    com.epicgames.ue4.GameActivity.this.consoleAlert.show();
                    com.epicgames.ue4.GameActivity.this.CurrentDialogType = com.epicgames.ue4.GameActivity.EAlertDialogType.Console;
                }
            }
        });
    }

    public void AndroidThunkJava_HideVirtualKeyboardInputDialog() {
        if (!this.virtualKeyboardAlert.isShowing()) {
            Log.debug("Virtual keyboard already hidden.");
        } else {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.32
                @Override // java.lang.Runnable
                public void run() {
                    if (com.epicgames.ue4.GameActivity.this.virtualKeyboardAlert.isShowing()) {
                        com.epicgames.ue4.GameActivity.Log.debug("Virtual keyboard hiding");
                        com.epicgames.ue4.GameActivity.this.virtualKeyboardInputBox.setText(" ");
                        com.epicgames.ue4.GameActivity.this.virtualKeyboardAlert.dismiss();
                        com.epicgames.ue4.GameActivity.this.CurrentDialogType = com.epicgames.ue4.GameActivity.EAlertDialogType.None;
                    }
                }
            });
        }
    }

    public void AndroidThunkJava_ShowVirtualKeyboardInputDialog(final int inInputType, final java.lang.String inLabel, final java.lang.String inContents) {
        if (this.virtualKeyboardAlert.isShowing()) {
            Log.debug("Virtual keyboard already showing.");
        } else {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.33
                @Override // java.lang.Runnable
                public void run() {
                    com.epicgames.ue4.GameActivity.this.virtualKeyboardAlert.setTitle(inLabel);
                    com.epicgames.ue4.GameActivity.this.virtualKeyboardInputBox.setRawInputType(inInputType);
                    com.epicgames.ue4.GameActivity.this.virtualKeyboardInputBox.setTransformationMethod((inInputType & 128) == 0 ? null : android.text.method.PasswordTransformationMethod.getInstance());
                    com.epicgames.ue4.GameActivity.this.virtualKeyboardInputBox.setText("");
                    com.epicgames.ue4.GameActivity.this.virtualKeyboardInputBox.append(inContents);
                    com.epicgames.ue4.GameActivity.this.virtualKeyboardPreviousContents = inContents;
                    if (!com.epicgames.ue4.GameActivity.this.virtualKeyboardAlert.isShowing()) {
                        com.epicgames.ue4.GameActivity.Log.debug("Virtual keyboard not showing yet");
                        com.epicgames.ue4.GameActivity.this.virtualKeyboardAlert.show();
                        com.epicgames.ue4.GameActivity.this.CurrentDialogType = com.epicgames.ue4.GameActivity.EAlertDialogType.Keyboard;
                    }
                }
            });
        }
    }

    public void AndroidThunkJava_HideVirtualKeyboardInput() {
        lastVirtualKeyboardCommand = com.epicgames.ue4.GameActivity.VirtualKeyboardCommand.VK_CMD_HIDE;
        this.virtualKeyboardHandler.removeCallbacksAndMessages(null);
        this.virtualKeyboardHandler.postDelayed(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.34
            @Override // java.lang.Runnable
            public void run() {
                if (com.epicgames.ue4.GameActivity.lastVirtualKeyboardCommand == com.epicgames.ue4.GameActivity.VirtualKeyboardCommand.VK_CMD_HIDE) {
                    com.epicgames.ue4.GameActivity.this.processLastVirtualKeyboardCommand();
                }
            }
        }, 200L);
    }

    public void AndroidThunkJava_ShowVirtualKeyboardInput(int inInputType, java.lang.String Label, java.lang.String Contents) {
        this.virtualKeyboardInputContent = Contents;
        this.virtualKeyboardInputType = inInputType;
        lastVirtualKeyboardCommand = com.epicgames.ue4.GameActivity.VirtualKeyboardCommand.VK_CMD_SHOW;
        this.virtualKeyboardHandler.removeCallbacksAndMessages(null);
        this.virtualKeyboardHandler.postDelayed(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.35
            @Override // java.lang.Runnable
            public void run() {
                if (com.epicgames.ue4.GameActivity.lastVirtualKeyboardCommand == com.epicgames.ue4.GameActivity.VirtualKeyboardCommand.VK_CMD_SHOW) {
                    com.epicgames.ue4.GameActivity.this.processLastVirtualKeyboardCommand();
                }
            }
        }, 200L);
    }

    public void processLastVirtualKeyboardCommand() {
        int imeOptions;
        Log.debug("VK: process last command " + lastVirtualKeyboardCommand);
        synchronized (this) {
            int i = com.epicgames.ue4.GameActivity.AnonymousClass50.$SwitchMap$com$epicgames$ue4$GameActivity$VirtualKeyboardCommand[lastVirtualKeyboardCommand.ordinal()];
            if (i == 1) {
                this.newVirtualKeyboardInput.setVisibility(0);
                this.newVirtualKeyboardInput.setY(-1000.0f);
                this.newVirtualKeyboardInput.setText(this.virtualKeyboardInputContent);
                int newVirtualKeyboardInputType = this.virtualKeyboardInputType | 524288;
                this.newVirtualKeyboardInput.setInputType(newVirtualKeyboardInputType);
                this.newVirtualKeyboardInput.setRawInputType(newVirtualKeyboardInputType);
                int imeOptions2 = com.google.android.gms.drive.DriveFile.MODE_READ_ONLY;
                if (ANDROID_BUILD_VERSION >= 11) {
                    imeOptions2 = 268435456 | 33554432;
                }
                if ((this.virtualKeyboardInputType & 131072) != 0) {
                    this.newVirtualKeyboardInput.setSingleLine(false);
                    this.newVirtualKeyboardInput.setMaxLines(5);
                    imeOptions = (imeOptions2 | 1073741824) & (-7);
                } else {
                    this.newVirtualKeyboardInput.setSingleLine(true);
                    this.newVirtualKeyboardInput.setMaxLines(1);
                    imeOptions = (imeOptions2 & (-1073741825)) | 6;
                }
                this.newVirtualKeyboardInput.setImeOptions(imeOptions);
                this.newVirtualKeyboardInput.setTransformationMethod((this.virtualKeyboardInputType & 128) == 0 ? null : android.text.method.PasswordTransformationMethod.getInstance());
                this.newVirtualKeyboardInput.setSelection(this.newVirtualKeyboardInput.getText().length());
                if (this.newVirtualKeyboardInput.requestFocus()) {
                    android.view.inputmethod.InputMethodManager imm = (android.view.inputmethod.InputMethodManager) getSystemService("input_method");
                    imm.showSoftInput(this.newVirtualKeyboardInput, 0);
                    nativeVirtualKeyboardVisible(true);
                    this.bKeyboardShowing = true;
                    CheckKeyboardDisplayed();
                }
            } else if (i == 2 && (this.bKeyboardShowing || this.newVirtualKeyboardInput.getVisibility() != 8)) {
                if (this.newVirtualKeyboardInput.hasFocus()) {
                    try {
                        this.newVirtualKeyboardInput.clearFocus();
                    } catch (java.lang.Exception e) {
                        Log.warn("Unable to clear focus from virtualKeyboardInput");
                    }
                }
                this.newVirtualKeyboardInput.setY(-1000.0f);
                this.newVirtualKeyboardInput.setVisibility(8);
                android.view.inputmethod.InputMethodManager imm2 = (android.view.inputmethod.InputMethodManager) getSystemService("input_method");
                imm2.hideSoftInputFromWindow(this.newVirtualKeyboardInput.getWindowToken(), 0);
                nativeVirtualKeyboardVisible(false);
                this.bKeyboardShowing = false;
            }
        }
        lastVirtualKeyboardCommand = com.epicgames.ue4.GameActivity.VirtualKeyboardCommand.VK_CMD_NONE;
    }

    /* JADX INFO: renamed from: com.epicgames.ue4.GameActivity$50, reason: invalid class name */
    static /* synthetic */ class AnonymousClass50 {
        static final /* synthetic */ int[] $SwitchMap$com$epicgames$ue4$GameActivity$EAlertDialogType;
        static final /* synthetic */ int[] $SwitchMap$com$epicgames$ue4$GameActivity$VirtualKeyboardCommand;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$apps$internal$games$memoryadvice$MemoryAdvisor$MemoryState;

        static {
            int[] iArr = new int[com.epicgames.ue4.GameActivity.VirtualKeyboardCommand.values().length];
            $SwitchMap$com$epicgames$ue4$GameActivity$VirtualKeyboardCommand = iArr;
            try {
                iArr[com.epicgames.ue4.GameActivity.VirtualKeyboardCommand.VK_CMD_SHOW.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$epicgames$ue4$GameActivity$VirtualKeyboardCommand[com.epicgames.ue4.GameActivity.VirtualKeyboardCommand.VK_CMD_HIDE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            int[] iArr2 = new int[com.epicgames.ue4.GameActivity.EAlertDialogType.values().length];
            $SwitchMap$com$epicgames$ue4$GameActivity$EAlertDialogType = iArr2;
            try {
                iArr2[com.epicgames.ue4.GameActivity.EAlertDialogType.Keyboard.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$epicgames$ue4$GameActivity$EAlertDialogType[com.epicgames.ue4.GameActivity.EAlertDialogType.Console.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            int[] iArr3 = new int[com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor.MemoryState.values().length];
            $SwitchMap$com$google$android$apps$internal$games$memoryadvice$MemoryAdvisor$MemoryState = iArr3;
            try {
                iArr3[com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor.MemoryState.OK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$apps$internal$games$memoryadvice$MemoryAdvisor$MemoryState[com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor.MemoryState.APPROACHING_LIMIT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$apps$internal$games$memoryadvice$MemoryAdvisor$MemoryState[com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor.MemoryState.CRITICAL.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$apps$internal$games$memoryadvice$MemoryAdvisor$MemoryState[com.google.android.apps.internal.games.memoryadvice.MemoryAdvisor.MemoryState.UNKNOWN.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e8) {
            }
        }
    }

    private void CheckKeyboardDisplayed() {
        this.virtualKeyboardHandler.postDelayed(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.36
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    if (com.epicgames.ue4.GameActivity.this.bKeyboardShowing && com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.getY() < 0.0f) {
                        com.epicgames.ue4.GameActivity.this.mainView.requestLayout();
                    }
                }
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean AndroidThunkJava_isIntentActionAvailable(java.lang.String intentAction) {
        android.content.Intent intent = new android.content.Intent(intentAction, (android.net.Uri) null);
        java.util.List<android.content.pm.ResolveInfo> activities = getPackageManager().queryIntentActivities(intent, 65536);
        return activities != null && activities.size() > 0;
    }

    public void AndroidThunkJava_OpenIntentAction(java.lang.String intentAction) {
        android.content.Intent intent = new android.content.Intent(intentAction, (android.net.Uri) null);
        intent.addFlags(com.google.android.gms.drive.DriveFile.MODE_READ_ONLY);
        startActivity(intent);
    }

    public void AndroidThunkJava_LaunchURL(java.lang.String URL) {
        Log.debug("[JAVA} AndroidThunkJava_LaunchURL: URL = " + URL);
        if (!URL.contains("://") && URL.indexOf(":") < 1) {
            URL = "http://" + URL;
            Log.debug("[JAVA} AndroidThunkJava_LaunchURL: corrected URL = " + URL);
        }
        try {
            android.content.Intent BrowserIntent = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(URL));
            BrowserIntent.addCategory("android.intent.category.BROWSABLE");
            BrowserIntent.addFlags(1074266112);
            BrowserIntent.addFlags(402653184);
            if (BrowserIntent.resolveActivity(getPackageManager()) != null) {
                Log.debug("[JAVA} AndroidThunkJava_LaunchURL: Starting activity");
                startActivity(BrowserIntent);
            } else {
                Log.debug("[JAVA} AndroidThunkJava_LaunchURL: Could not find an application to receive the URL intent");
            }
        } catch (java.lang.Exception e) {
            Log.debug("[JAVA} AndroidThunkJava_LaunchURL: Failed with exception " + e.getMessage());
        }
    }

    public java.lang.String AndroidThunkJava_GetAndroidId() {
        try {
            java.lang.String androidId = android.provider.Settings.Secure.getString(getApplicationContext().getContentResolver(), "android_id");
            return androidId;
        } catch (java.lang.Exception e) {
            Log.debug("GetAndroidId failed: " + e.getMessage());
            return null;
        }
    }

    public java.lang.String AndroidThunkJava_GetFunnelId() {
        return "";
    }

    public java.lang.String AndroidThunkJava_GetLoginId() {
        java.io.File file = new java.io.File(this.InternalFilesDir + "login-identifier.txt");
        if (file.exists()) {
            try {
                java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(file));
                java.lang.String loginId = reader.readLine();
                reader.close();
                return loginId;
            } catch (java.io.IOException ie) {
                Log.debug("failed to read login-identifier.txt: " + ie);
            }
        }
        java.io.File file2 = new java.io.File(this.ExternalFilesDir + "login-identifier.txt");
        if (file2.exists()) {
            try {
                java.io.BufferedReader reader2 = new java.io.BufferedReader(new java.io.FileReader(file2));
                java.lang.String loginId2 = reader2.readLine();
                reader2.close();
                writeLoginId(this.InternalFilesDir, loginId2);
                return loginId2;
            } catch (java.io.IOException ie2) {
                Log.debug("failed to read login-identifier.txt: " + ie2);
            }
        }
        java.util.UUID uuid = java.util.UUID.randomUUID();
        java.lang.String loginId3 = uuid.toString();
        writeLoginId(this.InternalFilesDir, loginId3);
        return loginId3;
    }

    public static boolean writeFile(java.lang.String filename, java.lang.String contents) {
        java.io.File file = new java.io.File(filename);
        try {
            java.io.FileWriter outputWriter = new java.io.FileWriter(file);
            outputWriter.write(contents);
            outputWriter.close();
            return true;
        } catch (java.io.IOException e) {
            Log.debug("Exception: " + e);
            return false;
        }
    }

    public void writeLoginId(java.lang.String path, java.lang.String id) {
        if (!writeFile(path + "/login-identifier.txt", id)) {
            Log.debug("failed to create login-identifier.txt");
        }
    }

    public void AndroidThunkJava_ShareURL(java.lang.String URL, java.lang.String Description, java.lang.String Prompt, int LocationX, int LocationY) throws java.lang.Throwable {
        Log.debug("[JAVA} AndroidThunkJava_ShareURL: URL = " + URL);
        java.io.File SharedFile = new java.io.File(URL);
        boolean bIsFile = SharedFile.exists();
        if (!bIsFile && !URL.contains("://")) {
            URL = "http://" + URL;
            Log.debug("[JAVA} AndroidThunkJava_ShareURL: corrected URL = " + URL);
        }
        try {
            android.content.Intent SendIntent = new android.content.Intent("android.intent.action.SEND");
            if (bIsFile) {
                java.lang.String Authority = getApplicationContext().getPackageName() + ".fileprovider";
                android.net.Uri FileUri = androidx.core.content.FileProvider.getUriForFile(this, Authority, SharedFile);
                SendIntent.putExtra("android.intent.extra.STREAM", FileUri);
                SendIntent.setType(java.net.URLConnection.guessContentTypeFromName(URL));
                SendIntent.putExtra("android.intent.extra.TEXT", Description);
            } else {
                SendIntent.setType("text/plain");
                SendIntent.putExtra("android.intent.extra.SUBJECT", Description);
                SendIntent.putExtra("android.intent.extra.TEXT", URL);
            }
            Log.debug("[JAVA} AndroidThunkJava_ShareURL: Sharing URL");
            startActivity(android.content.Intent.createChooser(SendIntent, Prompt));
        } catch (java.lang.Exception e) {
            Log.debug("[JAVA} AndroidThunkJava_ShareURL: Failed with exception " + e.getMessage());
        }
    }

    public void AndroidThunkJava_ResetAchievements() {
        Log.debug("AndroidThunkJava_ResetAchievements: disabled");
    }

    private java.lang.String GetAccessToken() {
        try {
            if (!com.google.vr.sdk.samples.permission.PermissionHelper.checkPermission("android.permission.GET_ACCOUNTS") || this.googleClient == null) {
                return "";
            }
            java.lang.String email = com.google.android.gms.plus.Plus.AccountApi.getAccountName(this.googleClient);
            Log.debug("GetAccessToken: using email " + email);
            java.lang.String accesstoken = com.google.android.gms.auth.GoogleAuthUtil.getToken(this, email, "oauth2:https://www.googleapis.com/auth/games");
            return accesstoken;
        } catch (java.lang.Exception e) {
            Log.debug("GetAccessToken failed: " + e.getMessage());
            return "";
        }
    }

    public void AndroidThunkJava_GoogleClientConnect() {
        com.google.android.gms.common.api.GoogleApiClient googleApiClient = this.googleClient;
        if (googleApiClient != null) {
            googleApiClient.connect();
        }
    }

    public void AndroidThunkJava_GoogleClientDisconnect() {
        com.google.android.gms.common.api.GoogleApiClient googleApiClient = this.googleClient;
        if (googleApiClient != null) {
            googleApiClient.disconnect();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnected(android.os.Bundle connectionHint) {
        com.google.android.gms.common.api.GoogleApiClient googleApiClient = this.googleClient;
        if (googleApiClient != null && googleApiClient.isConnected()) {
            new java.lang.Thread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.37
                @Override // java.lang.Runnable
                public void run() {
                    com.epicgames.ue4.GameActivity.this.nativeGoogleClientConnectCompleted(true, "NOT_ACQUIRED");
                }
            }).start();
        } else {
            nativeGoogleClientConnectCompleted(false, "");
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public void onConnectionFailed(com.google.android.gms.common.ConnectionResult connectionResult) {
        Log.debug("Google Client Connect failed. Error Code: " + connectionResult.getErrorCode() + " Description: " + connectionResult.getErrorMessage());
        nativeGoogleClientConnectCompleted(false, "");
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnectionSuspended(int cause) {
        Log.debug("Google Client Connect Suspended: " + cause);
    }

    public android.content.res.AssetManager AndroidThunkJava_GetAssetManager() {
        if (this.AssetManagerReference == null) {
            Log.debug("No reference to asset manager found!");
        }
        return this.AssetManagerReference;
    }

    public static boolean isOBBInAPK() {
        com.epicgames.ue4.Logger logger = Log;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Asking if osOBBInAPK? ");
        sb.append(PackageDataInsideApkValue == 1);
        logger.debug(sb.toString());
        return PackageDataInsideApkValue == 1;
    }

    public void AndroidThunkJava_Minimize() {
        android.content.Intent startMain = new android.content.Intent("android.intent.action.MAIN");
        startMain.addCategory("android.intent.category.HOME");
        startMain.setFlags(com.google.android.gms.drive.DriveFile.MODE_READ_ONLY);
        startActivity(startMain);
    }

    public void AndroidThunkJava_ForceQuit() {
        java.lang.System.exit(0);
    }

    public void AndroidThunkJava_SetOrientation(final int value) {
        _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.38
            @Override // java.lang.Runnable
            public void run() {
                com.epicgames.ue4.GameActivity._activity.setRequestedOrientation(value);
            }
        });
    }

    public void AndroidThunkJava_InitHMDs() {
        _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.39
            @Override // java.lang.Runnable
            public void run() {
                com.epicgames.ue4.GameActivity.this.nativeInitHMDs();
            }
        });
    }

    public static java.lang.String AndroidThunkJava_GetFontDirectory() {
        java.lang.String[] fontdirs = {"/system/fonts", "/system/font", "/data/fonts"};
        java.lang.String targetDir = null;
        for (java.lang.String fontdir : fontdirs) {
            java.io.File dir = new java.io.File(fontdir);
            if (dir.exists()) {
                targetDir = fontdir;
                break;
            }
        }
        return targetDir + "/";
    }

    public static java.lang.String getAppPackageName() {
        return appPackageName;
    }

    public boolean AndroidThunkJava_IsMusicActive() {
        android.media.AudioManager audioManager = (android.media.AudioManager) getSystemService("audio");
        return audioManager.isMusicActive();
    }

    public void AndroidThunkJava_IapSetupService(java.lang.String InProductKey) {
        int iCheckPermission = getPackageManager().checkPermission("com.android.vending.BILLING", getPackageName());
        getPackageManager();
        if (iCheckPermission == 0) {
            com.epicgames.ue4.GooglePlayStoreHelper googlePlayStoreHelper = new com.epicgames.ue4.GooglePlayStoreHelper(InProductKey, this, Log);
            this.IapStoreHelper = googlePlayStoreHelper;
            if (googlePlayStoreHelper != null) {
                Log.debug("[JAVA] - AndroidThunkJava_IapSetupService - Setup started");
                return;
            } else {
                Log.debug("[JAVA] - AndroidThunkJava_IapSetupService - Failed to setup IAP service");
                return;
            }
        }
        Log.debug("[JAVA] - AndroidThunkJava_IapSetupService - You do not have the appropriate permission setup.");
        Log.debug("[JAVA] - AndroidThunkJava_IapSetupService - Please ensure com.android.vending.BILLING is added to the manifest.");
    }

    public boolean AndroidThunkJava_IapQueryInAppPurchases(java.lang.String[] ProductIDs) {
        Log.debug("[JAVA] - AndroidThunkJava_IapQueryInAppPurchases");
        this.CachedQueryProductIDs = ProductIDs;
        if (this.IapStoreHelper != null) {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.40
                @Override // java.lang.Runnable
                public void run() {
                    com.epicgames.ue4.GameActivity.this.IapStoreHelper.QueryInAppPurchases(com.epicgames.ue4.GameActivity.this.CachedQueryProductIDs);
                }
            });
            return true;
        }
        Log.debug("[JAVA] - Store Helper is invalid");
        return false;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, android.content.Intent data) {
        int errorCode;
        java.lang.String logMsg;
        if (requestCode == 80001) {
            if (resultCode == -1) {
                errorCode = data.getIntExtra(DOWNLOAD_RETURN_NAME, 0);
                switch (errorCode) {
                    case 0:
                        logMsg = "DownloadActivity Returned with Download No Return Code";
                        break;
                    case 1:
                        logMsg = "DownloadActivity Returned with Download Files Present";
                        break;
                    case 2:
                        logMsg = "DownloadActivity Returned with Download Completed OK";
                        break;
                    case 3:
                        logMsg = "DownloadActivity Returned with Download User Quit";
                        break;
                    case 4:
                        logMsg = "DownloadActivity Returned with Download Failed";
                        break;
                    case 5:
                        logMsg = "DownloadActivity Returned with Download Invalid";
                        break;
                    case 6:
                        logMsg = "DownloadActivity Returned with Download No Play Key";
                        break;
                    default:
                        logMsg = "DownloadActivity Returned with Unknown message!";
                        break;
                }
                Log.debug(logMsg);
            } else {
                Log.debug("Download activity cancelled by user.");
                errorCode = 3;
            }
            nativeOnInitialDownloadCompleted();
            this.HasAllFiles = errorCode == 1 || errorCode == 2;
            if (errorCode == 0 || errorCode == 3 || errorCode == 4 || errorCode == 5 || errorCode == 6) {
                finish();
                return;
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
        if (this.InitCompletedOK) {
            nativeOnActivityResult(this, requestCode, resultCode, data);
        }
    }

    public boolean AndroidThunkJava_IapBeginPurchase(java.lang.String ProductId, java.lang.String AccountId) {
        Log.debug("[JAVA] - AndroidThunkJava_IapBeginPurchase");
        if (this.IapStoreHelper != null) {
            java.lang.String ObfuscatedAccountId = null;
            if (AccountId != null) {
                try {
                    java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
                    byte[] sha256hash = md.digest(AccountId.getBytes("UTF-8"));
                    java.lang.StringBuilder builder = new java.lang.StringBuilder(sha256hash.length * 2);
                    for (byte b : sha256hash) {
                        builder.append(java.lang.String.format("%02x", java.lang.Byte.valueOf(b)));
                    }
                    ObfuscatedAccountId = builder.toString();
                } catch (java.io.UnsupportedEncodingException e) {
                } catch (java.security.NoSuchAlgorithmException e2) {
                }
            }
            boolean bTriggeredPurchase = this.IapStoreHelper.BeginPurchase(ProductId, ObfuscatedAccountId);
            return bTriggeredPurchase;
        }
        Log.debug("[JAVA] - Store Helper is invalid");
        return false;
    }

    public boolean AndroidThunkJava_IapIsAllowedToMakePurchases() {
        Log.debug("[JAVA] - AndroidThunkJava_IapIsAllowedToMakePurchases");
        com.epicgames.ue4.StoreHelper storeHelper = this.IapStoreHelper;
        if (storeHelper != null) {
            boolean bIsAllowedToMakePurchase = storeHelper.IsAllowedToMakePurchases();
            return bIsAllowedToMakePurchase;
        }
        Log.debug("[JAVA] - Store Helper is invalid");
        return false;
    }

    public boolean AndroidThunkJava_IapConsumePurchase(java.lang.String purchaseToken) {
        Log.debug("[JAVA] - AndroidThunkJava_IapConsumePurchase " + purchaseToken);
        com.epicgames.ue4.StoreHelper storeHelper = this.IapStoreHelper;
        if (storeHelper != null) {
            storeHelper.ConsumePurchase(purchaseToken);
            return true;
        }
        Log.debug("[JAVA] - Store Helper is invalid");
        return false;
    }

    public boolean AndroidThunkJava_IapQueryExistingPurchases() {
        Log.debug("[JAVA] - AndroidThunkJava_IapQueryExistingPurchases");
        if (this.IapStoreHelper != null) {
            Log.debug("[JAVA] - AndroidThunkJava_IapQueryExistingPurchases - Kick off logic here!");
            boolean bTriggeredQuery = this.IapStoreHelper.QueryExistingPurchases();
            return bTriggeredQuery;
        }
        Log.debug("[JAVA] - Store Helper is invalid");
        return false;
    }

    public boolean AndroidThunkJava_IapRestorePurchases(java.lang.String[] InProductIDs, boolean[] bConsumable) {
        Log.debug("[JAVA] - AndroidThunkJava_IapRestorePurchases");
        if (this.IapStoreHelper != null) {
            Log.debug("[JAVA] - AndroidThunkJava_IapRestorePurchases - Kick off logic here!");
            boolean bTriggeredRestore = this.IapStoreHelper.RestorePurchases(InProductIDs, bConsumable);
            return bTriggeredRestore;
        }
        Log.debug("[JAVA] - Store Helper is invalid");
        return false;
    }

    public void AndroidThunkJava_DismissSplashScreen() {
        android.app.Dialog dialog = this.mSplashDialog;
        if (dialog != null) {
            dialog.dismiss();
            this.mSplashDialog = null;
        }
    }

    public void AndroidThunkJava_ShowProgressDialog(final boolean bShow, final java.lang.String message, final boolean bHorizontal, final int maxValue) {
        _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.41
            @Override // java.lang.Runnable
            public void run() {
                if (bShow) {
                    com.epicgames.ue4.GameActivity.this.mProgressDialog = new android.app.ProgressDialog(com.epicgames.ue4.GameActivity._activity);
                    com.epicgames.ue4.GameActivity.this.mProgressDialog.setMessage(message);
                    com.epicgames.ue4.GameActivity.this.mProgressDialog.setProgress(0);
                    com.epicgames.ue4.GameActivity.this.mProgressDialog.setMax(maxValue);
                    com.epicgames.ue4.GameActivity.this.mProgressDialog.setProgressStyle(bHorizontal ? 1 : 0);
                    com.epicgames.ue4.GameActivity.this.mProgressDialog.getWindow().setFlags(8, 8);
                    com.epicgames.ue4.GameActivity.this.mProgressDialog.show();
                    return;
                }
                com.epicgames.ue4.GameActivity.this.mProgressDialog.dismiss();
                com.epicgames.ue4.GameActivity.this.mProgressDialog = null;
            }
        });
    }

    public void AndroidThunkJava_UpdateProgressDialog(final int value) {
        if (this.mProgressDialog == null) {
            return;
        }
        _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.42
            @Override // java.lang.Runnable
            public void run() {
                if (com.epicgames.ue4.GameActivity.this.mProgressDialog != null) {
                    com.epicgames.ue4.GameActivity.this.mProgressDialog.setProgress(value);
                }
            }
        });
    }

    private static class DeviceInfoData {
        public final java.lang.String name;
        public final int productId;
        public final int vendorId;

        DeviceInfoData(int vid, int pid, java.lang.String inName) {
            this.vendorId = vid;
            this.productId = pid;
            this.name = inName;
        }

        boolean IsMatch(int vid, int pid) {
            return this.vendorId == vid && this.productId == pid;
        }
    }

    private void LocalNotificationCheckAppOpen() {
        this.localNotificationAppLaunched = false;
        this.localNotificationLaunchActivationEvent = "";
        this.localNotificationLaunchFireDate = 0;
        android.content.Intent launchIntent = getIntent();
        if (launchIntent != null) {
            android.os.Bundle extrasBundle = launchIntent.getExtras();
            boolean booleanExtra = launchIntent.getBooleanExtra("localNotificationAppLaunched", false);
            this.localNotificationAppLaunched = booleanExtra;
            if (booleanExtra) {
                java.lang.String string = extrasBundle.getString("localNotificationLaunchActivationEvent");
                this.localNotificationLaunchActivationEvent = string;
                if (string != null) {
                    int notificationID = extrasBundle.getInt("localNotificationID");
                    LocalNotificationRemoveID(this, notificationID);
                    this.localNotificationLaunchFireDate = 0;
                } else {
                    this.localNotificationAppLaunched = false;
                    this.localNotificationLaunchActivationEvent = "";
                }
            }
        }
    }

    public static int LocalNotificationGetID(android.content.Context context) {
        android.content.SharedPreferences preferences = context.getSharedPreferences("LocalNotificationPreferences", 0);
        android.content.SharedPreferences.Editor editor = preferences.edit();
        java.lang.String notificationIDs = preferences.getString("notificationIDs", "");
        int idToReturn = 1;
        if (notificationIDs.length() == 0) {
            editor.putString("notificationIDs", java.lang.Integer.toString(1));
        } else {
            java.lang.String[] parts = notificationIDs.split(com.google.android.vending.expansion.downloader.Constants.FILENAME_SEQUENCE_SEPARATOR);
            java.util.ArrayList<java.lang.Integer> iParts = new java.util.ArrayList<>();
            for (java.lang.String part : parts) {
                if (part.length() > 0) {
                    iParts.add(java.lang.Integer.valueOf(java.lang.Integer.parseInt(part)));
                }
            }
            while (iParts.contains(java.lang.Integer.valueOf(idToReturn))) {
                idToReturn++;
            }
            editor.putString("notificationIDs", notificationIDs + com.google.android.vending.expansion.downloader.Constants.FILENAME_SEQUENCE_SEPARATOR + idToReturn);
        }
        editor.commit();
        return idToReturn;
    }

    private java.util.ArrayList<java.lang.Integer> LocalNotificationGetIDList() {
        android.content.SharedPreferences preferences = getApplicationContext().getSharedPreferences("LocalNotificationPreferences", 0);
        preferences.edit();
        java.lang.String notificationIDs = preferences.getString("notificationIDs", "");
        java.util.ArrayList<java.lang.Integer> iParts = new java.util.ArrayList<>();
        java.lang.String[] parts = notificationIDs.split(com.google.android.vending.expansion.downloader.Constants.FILENAME_SEQUENCE_SEPARATOR);
        for (java.lang.String part : parts) {
            if (part.length() > 0) {
                iParts.add(java.lang.Integer.valueOf(java.lang.Integer.parseInt(part)));
            }
        }
        return iParts;
    }

    private boolean LocalNotificationIDExists(int notificationID) {
        if (notificationID == -1) {
            return false;
        }
        java.util.ArrayList<java.lang.Integer> notificationIDs = LocalNotificationGetIDList();
        java.util.Iterator<java.lang.Integer> it = notificationIDs.iterator();
        while (it.hasNext()) {
            int id = it.next().intValue();
            if (id == notificationID) {
                return true;
            }
        }
        return false;
    }

    public static void LocalNotificationRemoveID(android.content.Context context, int notificationID) {
        android.content.SharedPreferences preferences = context.getSharedPreferences("LocalNotificationPreferences", 0);
        android.content.SharedPreferences.Editor editor = preferences.edit();
        java.lang.String notificationIDs = preferences.getString("notificationIDs", "");
        java.util.ArrayList<java.lang.String> iParts = new java.util.ArrayList<>();
        if (notificationIDs.length() == 0) {
            return;
        }
        java.lang.String[] parts = notificationIDs.split(com.google.android.vending.expansion.downloader.Constants.FILENAME_SEQUENCE_SEPARATOR);
        for (java.lang.String part : parts) {
            if (part.length() > 0) {
                iParts.add(part);
            }
        }
        iParts.remove(java.lang.Integer.toString(notificationID));
        java.lang.String newNotificationIDs = "";
        for (java.lang.String notifID : iParts) {
            newNotificationIDs = newNotificationIDs.length() == 0 ? notifID : newNotificationIDs + com.google.android.vending.expansion.downloader.Constants.FILENAME_SEQUENCE_SEPARATOR + notifID;
        }
        editor.putString("notificationIDs", newNotificationIDs);
        editor.commit();
    }

    public static void LocalNotificationRemoveDetails(android.content.Context context, int notificationID) {
        android.content.SharedPreferences preferences = context.getSharedPreferences("LocalNotificationPreferences", 0);
        android.content.SharedPreferences.Editor editor = preferences.edit();
        try {
            org.json.JSONObject notificationDetails = new org.json.JSONObject(preferences.getString("notificationDetails", "{}"));
            notificationDetails.remove(java.lang.String.valueOf(notificationID));
            editor.putString("notificationDetails", notificationDetails.toString());
            editor.commit();
        } catch (org.json.JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public int AndroidThunkJava_LocalNotificationScheduleAtTime(java.lang.String targetDateTime, boolean localTime, java.lang.String title, java.lang.String body, java.lang.String action, java.lang.String activationEvent) {
        org.json.JSONObject notificationDetails;
        int notificationID = LocalNotificationGetID(this);
        if (!LocalNotificationScheduleAtTime(this, notificationID, targetDateTime, localTime, title, body, action, activationEvent)) {
            return -1;
        }
        android.content.SharedPreferences preferences = getSharedPreferences("LocalNotificationPreferences", 0);
        android.content.SharedPreferences.Editor editor = preferences.edit();
        try {
            org.json.JSONObject notificationDetails2 = new org.json.JSONObject(preferences.getString("notificationDetails", "{}"));
            notificationDetails = notificationDetails2;
        } catch (org.json.JSONException e) {
            e.printStackTrace();
            notificationDetails = new org.json.JSONObject();
        }
        org.json.JSONObject details = new org.json.JSONObject();
        try {
            details.put("local-notification-targetDateTime", targetDateTime);
            try {
                details.put("local-notification-localTime", localTime);
                try {
                    details.put(com.epicgames.ue4.LocalNotificationReceiver.KEY_LOCAL_NOTIFICATION_TITLE, title);
                    try {
                        details.put(com.epicgames.ue4.LocalNotificationReceiver.KEY_LOCAL_NOTIFICATION_BODY, body);
                        try {
                            details.put(com.epicgames.ue4.LocalNotificationReceiver.KEY_LOCAL_NOTIFICATION_ACTION, action);
                            try {
                                details.put(com.epicgames.ue4.LocalNotificationReceiver.KEY_LOCAL_NOTIFICATION_ACTION_EVENT, activationEvent);
                                notificationDetails.put(java.lang.String.valueOf(notificationID), details);
                                editor.putString("notificationDetails", notificationDetails.toString());
                                editor.commit();
                            } catch (org.json.JSONException e2) {
                                e = e2;
                                e.printStackTrace();
                            }
                        } catch (org.json.JSONException e3) {
                            e = e3;
                            e.printStackTrace();
                            return notificationID;
                        }
                    } catch (org.json.JSONException e4) {
                        e = e4;
                        e.printStackTrace();
                        return notificationID;
                    }
                } catch (org.json.JSONException e5) {
                    e = e5;
                    e.printStackTrace();
                    return notificationID;
                }
            } catch (org.json.JSONException e6) {
                e = e6;
                e.printStackTrace();
                return notificationID;
            }
        } catch (org.json.JSONException e7) {
            e = e7;
        }
        return notificationID;
    }

    public static boolean LocalNotificationScheduleAtTime(android.content.Context context, int notificationID, java.lang.String targetDateTime, boolean localTime, java.lang.String title, java.lang.String body, java.lang.String action, java.lang.String activationEvent) {
        java.util.TimeZone targetTimeZone;
        android.content.Intent notificationIntent = new android.content.Intent(context, (java.lang.Class<?>) com.epicgames.ue4.LocalNotificationReceiver.class);
        notificationIntent.putExtra(com.epicgames.ue4.LocalNotificationReceiver.KEY_LOCAL_NOTIFICATION_ID, notificationID);
        notificationIntent.putExtra(com.epicgames.ue4.LocalNotificationReceiver.KEY_LOCAL_NOTIFICATION_TITLE, title);
        notificationIntent.putExtra(com.epicgames.ue4.LocalNotificationReceiver.KEY_LOCAL_NOTIFICATION_BODY, body);
        notificationIntent.putExtra(com.epicgames.ue4.LocalNotificationReceiver.KEY_LOCAL_NOTIFICATION_ACTION, action);
        notificationIntent.putExtra(com.epicgames.ue4.LocalNotificationReceiver.KEY_LOCAL_NOTIFICATION_ACTION_EVENT, activationEvent);
        android.app.PendingIntent pendingIntent = android.app.PendingIntent.getBroadcast(context, notificationID, notificationIntent, 134217728);
        java.util.TimeZone targetTimeZone2 = java.util.TimeZone.getTimeZone("UTC");
        if (!localTime) {
            targetTimeZone = targetTimeZone2;
        } else {
            java.util.TimeZone targetTimeZone3 = java.util.TimeZone.getDefault();
            targetTimeZone = targetTimeZone3;
        }
        java.text.DateFormat targetDateFormat = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        targetDateFormat.setTimeZone(targetTimeZone);
        new java.util.Date();
        try {
            java.util.Date targetDate = targetDateFormat.parse(targetDateTime);
            java.util.Date currentDate = new java.util.Date();
            long msDiff = targetDate.getTime() - currentDate.getTime();
            if (msDiff < 0) {
                LocalNotificationRemoveID(context, notificationID);
                return false;
            }
            long futureTimeInMillis = android.os.SystemClock.elapsedRealtime() + msDiff;
            android.app.AlarmManager alarmManager = (android.app.AlarmManager) context.getSystemService(androidx.core.app.NotificationCompat.CATEGORY_ALARM);
            alarmManager.set(2, futureTimeInMillis, pendingIntent);
            return true;
        } catch (java.text.ParseException e) {
            e.printStackTrace();
            LocalNotificationRemoveID(context, notificationID);
            return false;
        }
    }

    public class LaunchNotification {
        public java.lang.String event;
        public int fireDate;
        public boolean used;

        LaunchNotification(boolean inUsed, java.lang.String inEvent, int inFireDate) {
            this.used = inUsed;
            this.event = inEvent;
            this.fireDate = inFireDate;
        }
    }

    public com.epicgames.ue4.GameActivity.LaunchNotification AndroidThunkJava_LocalNotificationGetLaunchNotification() {
        return new com.epicgames.ue4.GameActivity.LaunchNotification(this.localNotificationAppLaunched, this.localNotificationLaunchActivationEvent, this.localNotificationLaunchFireDate);
    }

    public void AndroidThunkJava_LocalNotificationClearAll() {
        java.util.ArrayList<java.lang.Integer> idList = LocalNotificationGetIDList();
        java.util.Iterator<java.lang.Integer> it = idList.iterator();
        while (it.hasNext()) {
            int curID = it.next().intValue();
            android.app.AlarmManager alarmManager = (android.app.AlarmManager) getSystemService(androidx.core.app.NotificationCompat.CATEGORY_ALARM);
            android.app.PendingIntent pendingIntent = android.app.PendingIntent.getBroadcast(this, curID, new android.content.Intent(this, (java.lang.Class<?>) com.epicgames.ue4.LocalNotificationReceiver.class), 134217728);
            pendingIntent.cancel();
            alarmManager.cancel(pendingIntent);
        }
        android.content.SharedPreferences preferences = getApplicationContext().getSharedPreferences("LocalNotificationPreferences", 0);
        android.content.SharedPreferences.Editor editor = preferences.edit();
        editor.putString("notificationIDs", "");
        editor.putString("notificationDetails", "{}");
        editor.commit();
    }

    public boolean AndroidThunkJava_LocalNotificationExists(int notificationId) {
        return LocalNotificationIDExists(notificationId);
    }

    public boolean AndroidThunkJava_LocalNotificationDestroyIfExists(int notificationId) {
        if (AndroidThunkJava_LocalNotificationExists(notificationId)) {
            LocalNotificationRemoveID(this, notificationId);
            LocalNotificationRemoveDetails(this, notificationId);
            android.app.AlarmManager alarmManager = (android.app.AlarmManager) getSystemService(androidx.core.app.NotificationCompat.CATEGORY_ALARM);
            android.app.PendingIntent pendingIntent = android.app.PendingIntent.getBroadcast(this, notificationId, new android.content.Intent(this, (java.lang.Class<?>) com.epicgames.ue4.LocalNotificationReceiver.class), 134217728);
            pendingIntent.cancel();
            alarmManager.cancel(pendingIntent);
            android.app.NotificationManager notificationManager = (android.app.NotificationManager) getSystemService("notification");
            notificationManager.cancel(notificationId);
            return true;
        }
        return false;
    }

    public class InputDeviceInfo {
        public int controllerId;
        public java.lang.String descriptor;
        public int deviceId;
        public java.lang.String name;
        public int productId;
        public int vendorId;

        InputDeviceInfo(int did, int vid, int pid, int cid, java.lang.String inName, java.lang.String inDescriptor) {
            this.deviceId = did;
            this.vendorId = vid;
            this.productId = pid;
            this.controllerId = cid;
            this.name = inName;
            this.descriptor = inDescriptor;
        }
    }

    public com.epicgames.ue4.GameActivity.InputDeviceInfo AndroidThunkJava_GetInputDeviceInfo(int deviceId) {
        int[] deviceIds = android.view.InputDevice.getDeviceIds();
        for (int i : deviceIds) {
            android.view.InputDevice inputDevice = android.view.InputDevice.getDevice(i);
            if (inputDevice != null && inputDevice.getId() == deviceId) {
                int vendorId = 0;
                int productId = 0;
                int controllerNumber = 0;
                java.lang.String descriptor = ANDROID_BUILD_VERSION >= 16 ? inputDevice.getDescriptor() : java.lang.Integer.toString(deviceId);
                if (ANDROID_BUILD_VERSION >= 19) {
                    vendorId = inputDevice.getVendorId();
                    int productId2 = inputDevice.getProductId();
                    int controllerNumber2 = inputDevice.getControllerNumber();
                    for (com.epicgames.ue4.GameActivity.DeviceInfoData deviceInfo : DeviceInfoList) {
                        if (deviceInfo.IsMatch(vendorId, productId2)) {
                            return new com.epicgames.ue4.GameActivity.InputDeviceInfo(deviceId, vendorId, productId2, controllerNumber2, deviceInfo.name, descriptor);
                        }
                    }
                    productId = productId2;
                    controllerNumber = controllerNumber2;
                }
                return new com.epicgames.ue4.GameActivity.InputDeviceInfo(deviceId, vendorId, productId, controllerNumber, inputDevice.getName(), descriptor);
            }
        }
        return new com.epicgames.ue4.GameActivity.InputDeviceInfo(deviceId, 0, 0, -1, "Unknown", "Unknown");
    }

    public void AndroidThunkJava_UseSurfaceViewWorkaround() {
        if (this.bUseSurfaceView) {
            return;
        }
        this.bUseSurfaceView = true;
        Log.debug("[JAVA] Using SurfaceView sizing workaround for this device");
        if (this.DesiredHolderWidth > 0 && this.DesiredHolderHeight > 0 && this.MySurfaceView != null) {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.43
                @Override // java.lang.Runnable
                public void run() {
                    com.epicgames.ue4.GameActivity.this.MySurfaceView.getHolder().setFixedSize(com.epicgames.ue4.GameActivity.this.DesiredHolderWidth, com.epicgames.ue4.GameActivity.this.DesiredHolderHeight);
                }
            });
        }
    }

    public boolean AndroidThunkJava_IsAllowedRemoteNotifications() {
        return 0 != 0 && androidx.core.app.NotificationManagerCompat.from(getApplicationContext()).areNotificationsEnabled();
    }

    public void AndroidThunkJava_SetDesiredViewSize(int width, int height) {
        if (width == this.DesiredHolderWidth && height == this.DesiredHolderHeight) {
            return;
        }
        Log.debug("[JAVA] - SetDesiredViewSize width=" + width + " and height=" + height);
        this.DesiredHolderWidth = width;
        this.DesiredHolderHeight = height;
        if (this.bUseSurfaceView && this.MySurfaceView != null) {
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.44
                @Override // java.lang.Runnable
                public void run() {
                    com.epicgames.ue4.GameActivity.this.MySurfaceView.getHolder().setFixedSize(com.epicgames.ue4.GameActivity.this.DesiredHolderWidth, com.epicgames.ue4.GameActivity.this.DesiredHolderHeight);
                }
            });
        }
    }

    public boolean AndroidThunkJava_IsGamepadAttached() {
        int[] deviceIds = android.view.InputDevice.getDeviceIds();
        for (int i : deviceIds) {
            android.view.InputDevice inputDevice = android.view.InputDevice.getDevice(i);
            if ((inputDevice.getSources() & androidx.core.view.InputDeviceCompat.SOURCE_GAMEPAD) == 1025 || (inputDevice.getSources() & androidx.core.view.InputDeviceCompat.SOURCE_JOYSTICK) == 16777232) {
                return true;
            }
        }
        return false;
    }

    public int[] AndroidThunkJava_GetSupportedNativeDisplayRefreshRates() {
        if (ANDROID_BUILD_VERSION >= 24) {
            android.view.WindowManager windowManager = getWindowManager();
            android.view.Display display = windowManager.getDefaultDisplay();
            android.view.Display.Mode currentmode = display.getMode();
            android.view.Display.Mode[] modes = display.getSupportedModes();
            java.util.ArrayList<java.lang.Integer> refreshlist = new java.util.ArrayList<>();
            for (int i = 0; i < modes.length; i++) {
                if (modes[i].getPhysicalHeight() == currentmode.getPhysicalHeight() && modes[i].getPhysicalWidth() == currentmode.getPhysicalWidth()) {
                    refreshlist.add(java.lang.Integer.valueOf((int) modes[i].getRefreshRate()));
                }
            }
            int i2 = refreshlist.size();
            if (i2 == 0) {
                refreshlist.add(60);
            }
            int[] result = new int[refreshlist.size()];
            for (int i3 = 0; i3 < result.length; i3++) {
                result[i3] = refreshlist.get(i3).intValue();
            }
            return result;
        }
        return new int[]{60};
    }

    public boolean AndroidThunkJava_SetNativeDisplayRefreshRate(int RefreshRate) {
        if (ANDROID_BUILD_VERSION < 24) {
            return RefreshRate == 60;
        }
        android.view.WindowManager windowManager = getWindowManager();
        android.view.Display display = windowManager.getDefaultDisplay();
        android.view.Display.Mode currentmode = display.getMode();
        int currentmodeid = currentmode.getModeId();
        android.view.Display.Mode[] modes = display.getSupportedModes();
        for (int i = 0; i < modes.length; i++) {
            if (modes[i].getPhysicalHeight() == currentmode.getPhysicalHeight() && modes[i].getPhysicalWidth() == currentmode.getPhysicalWidth() && ((int) modes[i].getRefreshRate()) == RefreshRate) {
                final int modeid = modes[i].getModeId();
                if (currentmodeid != modeid) {
                    _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.45
                        @Override // java.lang.Runnable
                        public void run() {
                            android.view.Window w = com.epicgames.ue4.GameActivity.this.getWindow();
                            android.view.WindowManager.LayoutParams l = w.getAttributes();
                            l.preferredDisplayModeId = modeid;
                            w.setAttributes(l);
                        }
                    });
                    Log.debug("Found mode " + modeid + " for native refresh rate " + RefreshRate);
                }
                return true;
            }
        }
        return false;
    }

    public int AndroidThunkJava_GetNativeDisplayRefreshRate() {
        if (ANDROID_BUILD_VERSION >= 24) {
            android.view.WindowManager windowManager = getWindowManager();
            android.view.Display display = windowManager.getDefaultDisplay();
            android.view.Display.Mode currentmode = display.getMode();
            return (int) currentmode.getRefreshRate();
        }
        return 60;
    }

    public void AndroidThunkJava_EnableMotion(boolean Enable) {
        if (this.bAllowIMU != Enable) {
            this.bAllowIMU = Enable;
            if (Enable) {
                android.hardware.Sensor sensor = this.accelerometer;
                if (sensor != null) {
                    this.sensorManager.registerListener(this, sensor, 1);
                }
                android.hardware.Sensor sensor2 = this.magnetometer;
                if (sensor2 != null) {
                    this.sensorManager.registerListener(this, sensor2, 1);
                }
                android.hardware.Sensor sensor3 = this.gyroscope;
                if (sensor3 != null) {
                    this.sensorManager.registerListener(this, sensor3, 1);
                    return;
                }
                return;
            }
            this.sensorManager.unregisterListener(this);
        }
    }

    public static boolean isAirplaneModeOn(android.content.Context context) {
        if (android.os.Build.VERSION.SDK_INT < 17) {
            return android.provider.Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        }
        return android.provider.Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    public java.lang.String getConnectionType() {
        boolean bAirplaneMode = isAirplaneModeOn(getApplicationContext());
        android.net.ConnectivityManager cm = (android.net.ConnectivityManager) getSystemService("connectivity");
        android.net.NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        boolean isConnected = activeNetwork != null && activeNetwork.isAvailable() && activeNetwork.isConnectedOrConnecting();
        if (!isConnected) {
            return bAirplaneMode ? "AirplaneMode" : "None";
        }
        int connType = activeNetwork.getType();
        if (connType == 1) {
            return "WiFi";
        }
        if (connType == 9) {
            return "Ethernet";
        }
        if (connType == 6) {
            return bAirplaneMode ? "AirplaneMode" : "WiMAX";
        }
        if (connType != 7) {
            return bAirplaneMode ? "AirplaneMode" : "Cell";
        }
        return bAirplaneMode ? "AirplaneMode" : "Bluetooth";
    }

    public int AndroidThunkJava_GetNetworkConnectionType() {
        boolean zIsAirplaneModeOn = isAirplaneModeOn(getApplicationContext());
        android.net.NetworkInfo activeNetworkInfo = ((android.net.ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        if (!(activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnectedOrConnecting())) {
            return zIsAirplaneModeOn ? 1 : 0;
        }
        int type = activeNetworkInfo.getType();
        if (type == 1) {
            return 4;
        }
        if (type == 9) {
            return 2;
        }
        if (type == 6) {
            return zIsAirplaneModeOn ? 1 : 5;
        }
        if (type != 7) {
            return zIsAirplaneModeOn ? 1 : 3;
        }
        return zIsAirplaneModeOn ? 1 : 6;
    }

    public boolean AndroidThunkJava_HasMetaDataKey(java.lang.String key) {
        android.os.Bundle bundle = _bundle;
        if (bundle == null || key == null) {
            return false;
        }
        return bundle.containsKey(key);
    }

    public boolean AndroidThunkJava_GetMetaDataBoolean(java.lang.String key) {
        android.os.Bundle bundle = _bundle;
        if (bundle == null || key == null) {
            return false;
        }
        return bundle.getBoolean(key);
    }

    public int AndroidThunkJava_GetMetaDataInt(java.lang.String key) {
        int framesPerBufferInt;
        int ProcessMemory;
        if (key.equals("ue4.http.proxy.proxyPort")) {
            if (ANDROID_BUILD_VERSION >= 14) {
                java.lang.String ProxyPort = java.lang.System.getProperty("http.proxyPort");
                if (ProxyPort == null) {
                    return -1;
                }
                return java.lang.Integer.parseInt(ProxyPort);
            }
            return android.net.Proxy.getPort(getApplicationContext());
        }
        if (key.equals("android.hardware.vulkan.version")) {
            return this.VulkanVersion;
        }
        if (key.equals("android.hardware.vulkan.level")) {
            return this.VulkanLevel;
        }
        if (key.equals("ue4.getUsedMemory")) {
            synchronized (_activity) {
                ProcessMemory = _activity.UsedMemory;
            }
            return ProcessMemory;
        }
        if (key.equals("audiomanager.framesPerBuffer")) {
            android.media.AudioManager am = (android.media.AudioManager) getSystemService("audio");
            java.lang.String framesPerBuffer = am.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
            framesPerBufferInt = framesPerBuffer != null ? java.lang.Integer.parseInt(framesPerBuffer) : 0;
            if (framesPerBufferInt == 0) {
                framesPerBufferInt = 256;
            }
            Log.debug("[JAVA] audiomanager.framesPerBuffer = " + framesPerBufferInt);
            return framesPerBufferInt;
        }
        if (key.equals("audiomanager.optimalSampleRate")) {
            android.media.AudioManager am2 = (android.media.AudioManager) getSystemService("audio");
            java.lang.String sampleRateStr = am2.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
            framesPerBufferInt = sampleRateStr != null ? java.lang.Integer.parseInt(sampleRateStr) : 0;
            if (framesPerBufferInt == 0) {
                framesPerBufferInt = 44100;
            }
            Log.debug("[JAVA] audiomanager.optimalSampleRate = " + framesPerBufferInt);
            return framesPerBufferInt;
        }
        android.os.Bundle bundle = _bundle;
        if (bundle == null || key == null) {
            return 0;
        }
        return bundle.getInt(key);
    }

    public long AndroidThunkJava_GetMetaDataLong(java.lang.String key) {
        if (key.equals("ue4.display.PresentationDeadlineNanos")) {
            if (android.os.Build.VERSION.SDK_INT < 21) {
                return -1L;
            }
            android.view.WindowManager windowManager = (android.view.WindowManager) getSystemService("window");
            android.view.Display display = windowManager.getDefaultDisplay();
            return display.getPresentationDeadlineNanos();
        }
        if (key.equals("ue4.display.AppVsyncOffsetNanos")) {
            if (android.os.Build.VERSION.SDK_INT < 21) {
                return -1L;
            }
            android.view.WindowManager windowManager2 = (android.view.WindowManager) getSystemService("window");
            android.view.Display display2 = windowManager2.getDefaultDisplay();
            return display2.getAppVsyncOffsetNanos();
        }
        return 0L;
    }

    public float AndroidThunkJava_GetMetaDataFloat(java.lang.String key) {
        if (key.equals("ue4.display.getRefreshRate")) {
            android.view.WindowManager windowManager = (android.view.WindowManager) getSystemService("window");
            android.view.Display display = windowManager.getDefaultDisplay();
            float rate = display.getRefreshRate();
            if (rate < 15.0f) {
                return 60.0f;
            }
            return rate;
        }
        return 0.0f;
    }

    public java.lang.String AndroidThunkJava_GetMetaDataString(java.lang.String key) {
        if (key.startsWith("getprop:")) {
            return getProp(key.substring(8));
        }
        if (key.equals("ue4.http.proxy.proxyHost")) {
            if (ANDROID_BUILD_VERSION >= 14) {
                return java.lang.System.getProperty("http.proxyHost");
            }
            return android.net.Proxy.getHost(getApplicationContext());
        }
        if (key.equals("ue4.displaymetrics.dpi")) {
            android.util.DisplayMetrics metrics = new android.util.DisplayMetrics();
            if (android.os.Build.VERSION.SDK_INT >= 17) {
                getWindowManager().getDefaultDisplay().getRealMetrics(metrics);
            } else {
                getWindowManager().getDefaultDisplay().getMetrics(metrics);
            }
            java.text.DecimalFormatSymbols symbols = new java.text.DecimalFormatSymbols();
            symbols.setDecimalSeparator('.');
            java.text.DecimalFormat decimalFormat = new java.text.DecimalFormat("###.##", symbols);
            java.lang.String screenDPI = decimalFormat.format(metrics.xdpi) + "," + decimalFormat.format(metrics.ydpi) + "," + decimalFormat.format(metrics.densityDpi);
            return screenDPI;
        }
        android.os.Bundle bundle = _bundle;
        if (bundle == null || key == null) {
            return null;
        }
        return bundle.getString(key);
    }

    public boolean AndroidThunkJava_HasIntentExtrasKey(java.lang.String key) {
        android.os.Bundle bundle = _extrasBundle;
        if (bundle == null || key == null) {
            return false;
        }
        return bundle.containsKey(key);
    }

    public boolean AndroidThunkJava_GetIntentExtrasBoolean(java.lang.String key) {
        android.os.Bundle bundle = _extrasBundle;
        if (bundle == null || key == null) {
            return false;
        }
        return bundle.getBoolean(key);
    }

    public int AndroidThunkJava_GetIntentExtrasInt(java.lang.String key) {
        android.os.Bundle bundle = _extrasBundle;
        if (bundle == null || key == null) {
            return 0;
        }
        return bundle.getInt(key);
    }

    public java.lang.String AndroidThunkJava_GetIntentExtrasString(java.lang.String key) {
        android.os.Bundle bundle = _extrasBundle;
        if (bundle == null || key == null) {
            return null;
        }
        return bundle.getString(key);
    }

    public void AndroidThunkJava_SetSustainedPerformanceMode(final boolean bEnable) {
        if (ANDROID_BUILD_VERSION >= 24) {
            Log.debug("==================================> SetSustainedPerformanceMode:" + bEnable);
            _activity.runOnUiThread(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.46
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        android.view.Window ActivityWindow = com.epicgames.ue4.GameActivity._activity.getWindow();
                        java.lang.reflect.Method m = android.view.Window.class.getMethod("setSustainedPerformanceMode", java.lang.Boolean.TYPE);
                        m.invoke(ActivityWindow, java.lang.Boolean.valueOf(bEnable));
                    } catch (java.lang.Exception e) {
                        com.epicgames.ue4.GameActivity.Log.debug("SetSustainedPerformanceMode: failed " + e.getMessage());
                    }
                }
            });
            return;
        }
        Log.debug("==================================> API<24, cannot use SetSustainedPerformanceMode");
    }

    public class ConsoleKeyboardInput extends android.widget.EditText {
        private android.widget.ImageButton historyButton;
        private java.util.ArrayList<java.lang.String> historyList;

        public ConsoleKeyboardInput(android.content.Context context, android.util.AttributeSet attrs, int defStyle) {
            super(context, attrs, defStyle);
            init(context);
        }

        public ConsoleKeyboardInput(android.content.Context context, android.util.AttributeSet attrs) {
            super(context, attrs);
            init(context);
        }

        public ConsoleKeyboardInput(android.content.Context context) {
            super(context);
            init(context);
        }

        private void init(android.content.Context context) {
            this.historyList = new java.util.ArrayList<>();
            android.widget.ImageButton imageButton = new android.widget.ImageButton(context);
            this.historyButton = imageButton;
            imageButton.setImageResource(android.R.drawable.ic_menu_revert);
            this.historyButton.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.epicgames.ue4.GameActivity.ConsoleKeyboardInput.1
                @Override // android.view.View.OnClickListener
                public void onClick(android.view.View v) {
                    if (com.epicgames.ue4.GameActivity.ConsoleKeyboardInput.this.historyList.size() > 0) {
                        java.lang.String[] history = (java.lang.String[]) com.epicgames.ue4.GameActivity.ConsoleKeyboardInput.this.historyList.toArray(new java.lang.String[com.epicgames.ue4.GameActivity.ConsoleKeyboardInput.this.historyList.size()]);
                        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(com.epicgames.ue4.GameActivity.ConsoleKeyboardInput.this.getContext());
                        builder.setTitle("History");
                        builder.setCancelable(true);
                        builder.setItems(history, new android.content.DialogInterface.OnClickListener() { // from class: com.epicgames.ue4.GameActivity.ConsoleKeyboardInput.1.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(android.content.DialogInterface dialog, int which) {
                                java.lang.String selected = (java.lang.String) com.epicgames.ue4.GameActivity.ConsoleKeyboardInput.this.historyList.get(which);
                                com.epicgames.ue4.GameActivity.this.consoleInputBox.removeHistory(selected);
                                com.epicgames.ue4.GameActivity.this.consoleInputBox.addHistory(selected);
                                com.epicgames.ue4.GameActivity.this.consoleInputBox.setText(selected);
                                dialog.dismiss();
                            }
                        });
                        builder.show();
                    }
                }
            });
            this.historyButton.setEnabled(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public android.widget.ImageButton getButton() {
            return this.historyButton;
        }

        public void setHistoryList(java.util.ArrayList<java.lang.String> inHistoryList) {
            this.historyList = inHistoryList;
        }

        public void removeHistory(java.lang.String value) {
            int index = this.historyList.indexOf(value);
            if (index >= 0) {
                this.historyList.remove(index);
            }
            this.historyButton.setEnabled(this.historyList.size() > 0);
        }

        public void addHistory(java.lang.String value) {
            this.historyList.add(0, value);
            this.historyButton.setEnabled(this.historyList.size() > 0);
        }

        public void setHistoryEnd() {
            this.historyButton.setEnabled(this.historyList.size() > 0);
        }
    }

    public class VirtualKeyboardInput extends android.widget.EditText {
        private com.epicgames.ue4.GameActivity.VirtualKeyboardInput.EmojiExcludeFilter emojiExcludeFilter;

        public VirtualKeyboardInput(android.content.Context context, android.util.AttributeSet attrs, int defStyle) {
            super(context, attrs, defStyle);
            init();
        }

        public VirtualKeyboardInput(android.content.Context context, android.util.AttributeSet attrs) {
            super(context, attrs);
            init();
        }

        public VirtualKeyboardInput(android.content.Context context) {
            super(context);
            init();
        }

        private void init() {
            if (this.emojiExcludeFilter == null) {
                this.emojiExcludeFilter = new com.epicgames.ue4.GameActivity.VirtualKeyboardInput.EmojiExcludeFilter();
            }
        }

        @Override // android.widget.TextView
        public void setFilters(android.text.InputFilter[] filters) {
            if (filters.length != 0 && this.emojiExcludeFilter != null) {
                boolean add = true;
                for (android.text.InputFilter inputFilter : filters) {
                    if (inputFilter == this.emojiExcludeFilter) {
                        add = false;
                        break;
                    }
                }
                if (add) {
                    filters = (android.text.InputFilter[]) java.util.Arrays.copyOf(filters, filters.length + 1);
                    filters[filters.length - 1] = this.emojiExcludeFilter;
                }
            }
            super.setFilters(filters);
        }

        private class EmojiExcludeFilter implements android.text.InputFilter {
            private EmojiExcludeFilter() {
            }

            @Override // android.text.InputFilter
            public java.lang.CharSequence filter(java.lang.CharSequence source, int start, int end, android.text.Spanned dest, int dstart, int dend) {
                for (int i = start; i < end; i++) {
                    int type = java.lang.Character.getType(source.charAt(i));
                    if (type == 19 || type == 28) {
                        return "";
                    }
                }
                return null;
            }
        }

        @Override // android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int keyCode, android.view.KeyEvent event) {
            if (keyCode == 4 && event.getAction() == 0) {
                com.epicgames.ue4.GameActivity.this.AndroidThunkJava_HideVirtualKeyboardInput();
                com.epicgames.ue4.GameActivity.this.nativeVirtualKeyboardSendKey(4);
            }
            return super.dispatchKeyEvent(event);
        }

        @Override // android.widget.TextView
        protected void onSelectionChanged(int selStart, int selEnd) {
            com.epicgames.ue4.GameActivity.this.nativeVirtualKeyboardSendSelection(selStart, selEnd);
        }

        @Override // android.widget.TextView, android.view.View
        public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo outAttrs) {
            return new com.epicgames.ue4.GameActivity.VirtualKeyboardInput.VirtualKeyboardInputConnection(super.onCreateInputConnection(outAttrs), true, this);
        }

        private class VirtualKeyboardInputConnection extends android.view.inputmethod.InputConnectionWrapper {
            com.epicgames.ue4.GameActivity.VirtualKeyboardInput owner;

            public VirtualKeyboardInputConnection(android.view.inputmethod.InputConnection target, boolean mutable, com.epicgames.ue4.GameActivity.VirtualKeyboardInput editText) {
                super(target, mutable);
                this.owner = editText;
            }

            private void replaceSubstring(java.lang.String newString) {
                java.lang.StringBuffer text = new java.lang.StringBuffer(this.owner.getText().toString());
                int a = this.owner.getSelectionStart();
                int b = this.owner.getSelectionEnd();
                int selStart = java.lang.Math.min(a, b);
                int selEnd = java.lang.Math.max(a, b);
                if (selStart != selEnd) {
                    text.replace(selStart, selEnd, newString);
                } else if (newString.length() > 0) {
                    text.insert(selStart, newString);
                } else if (selStart > 0) {
                    java.text.BreakIterator finder = java.text.BreakIterator.getCharacterInstance();
                    finder.setText(this.owner.getText().toString());
                    selStart = finder.preceding(selStart);
                    if (selStart == -1) {
                        selStart = 0;
                    }
                    text.replace(selStart, selEnd, "");
                }
                if (newString.length() == 0) {
                    selStart--;
                }
                this.owner.getText().clear();
                this.owner.append(text.toString());
                this.owner.setSelection(selStart + 1);
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public boolean sendKeyEvent(android.view.KeyEvent event) {
                if (event.getAction() == 0) {
                    if (event.getKeyCode() >= 7 && event.getKeyCode() <= 16) {
                        char numChar = (char) ((event.getKeyCode() - 7) + 48);
                        replaceSubstring(java.lang.String.valueOf(numChar));
                        return true;
                    }
                    if (event.getKeyCode() >= 144 && event.getKeyCode() <= 153) {
                        char numChar2 = (char) ((event.getKeyCode() - 144) + 48);
                        replaceSubstring(java.lang.String.valueOf(numChar2));
                        return true;
                    }
                    if (event.getKeyCode() == 67) {
                        replaceSubstring("");
                        return true;
                    }
                    if (event.getKeyCode() == 66) {
                        if ((com.epicgames.ue4.GameActivity.VirtualKeyboardInput.this.getInputType() & 131072) != 0) {
                            replaceSubstring("\n");
                            return true;
                        }
                        com.epicgames.ue4.GameActivity.this.AndroidThunkJava_HideVirtualKeyboardInput();
                        com.epicgames.ue4.GameActivity.this.nativeVirtualKeyboardSendKey(66);
                        return true;
                    }
                    return true;
                }
                return true;
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public boolean deleteSurroundingText(int beforeLength, int afterLength) {
                if (beforeLength == 1 && afterLength == 0) {
                    return sendKeyEvent(new android.view.KeyEvent(0, 67)) && sendKeyEvent(new android.view.KeyEvent(1, 67));
                }
                return super.deleteSurroundingText(beforeLength, afterLength);
            }
        }
    }

    private void createVirtualKeyboardInput() {
        getWindow().setSoftInputMode(16);
        com.epicgames.ue4.GameActivity.VirtualKeyboardInput virtualKeyboardInput = new com.epicgames.ue4.GameActivity.VirtualKeyboardInput(this);
        this.newVirtualKeyboardInput = virtualKeyboardInput;
        virtualKeyboardInput.setSingleLine(false);
        this.newVirtualKeyboardInput.setBackgroundColor(-1);
        this.newVirtualKeyboardInput.setLayoutParams(new android.widget.RelativeLayout.LayoutParams(-1, -2));
        this.newVirtualKeyboardInput.setVisibility(8);
        if (ANDROID_BUILD_VERSION < 11) {
            this.newVirtualKeyboardInput.setImeOptions(com.google.android.gms.drive.DriveFile.MODE_READ_ONLY);
        } else {
            this.newVirtualKeyboardInput.setImeOptions(301989888);
        }
        this.newVirtualKeyboardInput.setOnEditorActionListener(new android.widget.TextView.OnEditorActionListener() { // from class: com.epicgames.ue4.GameActivity.47
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(android.widget.TextView view, int actionId, android.view.KeyEvent event) {
                int result = actionId & 255;
                if (result == 6) {
                    com.epicgames.ue4.GameActivity.this.AndroidThunkJava_HideVirtualKeyboardInput();
                    com.epicgames.ue4.GameActivity.this.nativeVirtualKeyboardSendKey(66);
                    return true;
                }
                return false;
            }
        });
        this.newVirtualKeyboardInput.addTextChangedListener(new android.text.TextWatcher() { // from class: com.epicgames.ue4.GameActivity.48
            @Override // android.text.TextWatcher
            public void beforeTextChanged(java.lang.CharSequence charSequence, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(android.text.Editable s) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(java.lang.CharSequence charSequence, int start, int before, int count) {
                if (com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.getY() > 0.0f || com.epicgames.ue4.GameActivity.this.bUsesVrKeyboard) {
                    if (charSequence.length() == 0) {
                        com.epicgames.ue4.GameActivity.this.virtualKeyboardHandler.postDelayed(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.48.1
                            @Override // java.lang.Runnable
                            public void run() {
                                java.lang.String message = com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.getText().toString();
                                com.epicgames.ue4.GameActivity.this.nativeVirtualKeyboardChanged(message);
                            }
                        }, 100L);
                    } else {
                        com.epicgames.ue4.GameActivity.this.virtualKeyboardHandler.postDelayed(new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.48.2
                            @Override // java.lang.Runnable
                            public void run() {
                                java.lang.String message = com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.getText().toString();
                                if (com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.getMaxLines() == 1 && message.contains("\n")) {
                                    message = message.replaceAll("\n", " ");
                                    com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.setText(message);
                                }
                                com.epicgames.ue4.GameActivity.this.nativeVirtualKeyboardChanged(message);
                            }
                        }, 100L);
                    }
                }
                downgradeEasyCorrectionSpans();
            }

            private void downgradeEasyCorrectionSpans() {
                android.text.Spannable text = com.epicgames.ue4.GameActivity.this.newVirtualKeyboardInput.getText();
                if (android.os.Build.VERSION.SDK_INT >= 14 && (text instanceof android.text.Spannable)) {
                    android.text.Spannable spannable = text;
                    android.text.style.SuggestionSpan[] suggestionSpans = (android.text.style.SuggestionSpan[]) spannable.getSpans(0, spannable.length(), android.text.style.SuggestionSpan.class);
                    for (int i = 0; i < suggestionSpans.length; i++) {
                        int flags = suggestionSpans[i].getFlags();
                        if ((flags & 1) != 0 && (flags & 2) == 0) {
                            suggestionSpans[i].setFlags(flags & (-2));
                        }
                    }
                }
            }
        });
        this.virtualKeyboardLayout.addView(this.newVirtualKeyboardInput);
        this.virtualKeyboardHandler = new android.os.Handler(android.os.Looper.getMainLooper());
    }

    protected java.util.List<android.view.View> GetExtraIgnoreViews() {
        return null;
    }

    public boolean AndroidThunkJava_VirtualInputIgnoreClick(int x, int y) {
        android.view.View view = getCurrentFocus();
        if (view == this.newVirtualKeyboardInput) {
            android.graphics.Rect r = new android.graphics.Rect();
            view.getGlobalVisibleRect(r);
            return r.contains(x, y) || this.newVirtualKeyboardInput.getY() < 0.0f;
        }
        java.util.List<android.view.View> ExtraIgnoreViews = GetExtraIgnoreViews();
        if (ExtraIgnoreViews != null) {
            for (int i = 0; i < ExtraIgnoreViews.size(); i++) {
                android.graphics.Rect r2 = new android.graphics.Rect();
                ExtraIgnoreViews.get(i).getGlobalVisibleRect(r2);
                if (r2.contains(x, y)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean AndroidThunkJava_LaunchPackage(java.lang.String packageName, java.lang.String extraKey, java.lang.String extraValue) {
        android.content.Intent intent;
        java.lang.String intentAction = "";
        java.lang.String intentComponent = "";
        int intentActionIndex = packageName.indexOf(":");
        if (intentActionIndex >= 0) {
            intentAction = packageName.substring(intentActionIndex + 1);
            packageName = packageName.substring(0, intentActionIndex);
            int intentActionIndex2 = intentAction.indexOf(":");
            if (intentActionIndex2 >= 0) {
                intentComponent = intentAction.substring(intentActionIndex2 + 1);
                intentAction = intentAction.substring(0, intentActionIndex2);
            }
        }
        if (!AndroidThunkJava_IsPackageInstalled(packageName)) {
            return false;
        }
        if (intentAction.equals("")) {
            intent = getPackageManager().getLaunchIntentForPackage(packageName);
            if (intent == null) {
                return false;
            }
        } else {
            intent = new android.content.Intent(intentAction);
            intent.setPackage(packageName);
            intent.setFlags(com.google.android.gms.drive.DriveFile.MODE_READ_ONLY);
        }
        if (!extraKey.equals("")) {
            intent.putExtra(extraKey, extraValue);
        }
        if (!intentComponent.equals("")) {
            intent.setComponent(new android.content.ComponentName(packageName, intentComponent));
        }
        if (intent.resolveActivity(getPackageManager()) == null) {
            return false;
        }
        startActivity(intent);
        AndroidThunkJava_ForceQuit();
        return true;
    }

    public boolean AndroidThunkJava_SendBroadcast(java.lang.String packageName, java.lang.String extraKey, java.lang.String extraValue, boolean bExit) {
        android.content.Intent intent;
        java.lang.String intentAction = "";
        java.lang.String intentComponent = "";
        int intentActionIndex = packageName.indexOf(":");
        if (intentActionIndex >= 0) {
            intentAction = packageName.substring(intentActionIndex + 1);
            packageName = packageName.substring(0, intentActionIndex);
            int intentActionIndex2 = intentAction.indexOf(":");
            if (intentActionIndex2 >= 0) {
                intentComponent = intentAction.substring(intentActionIndex2 + 1);
                intentAction = intentAction.substring(0, intentActionIndex2);
            }
        }
        if (!AndroidThunkJava_IsPackageInstalled(packageName)) {
            return false;
        }
        if (intentAction.equals("")) {
            intent = getPackageManager().getLaunchIntentForPackage(packageName);
            if (intent == null) {
                return false;
            }
        } else {
            intent = new android.content.Intent(intentAction);
            intent.setPackage(packageName);
            intent.setFlags(com.google.android.gms.drive.DriveFile.MODE_READ_ONLY);
        }
        if (!extraKey.equals("")) {
            intent.putExtra(extraKey, extraValue);
        }
        if (!intentComponent.equals("")) {
            intent.setComponent(new android.content.ComponentName(packageName, intentComponent));
        }
        getApplicationContext().sendBroadcast(intent);
        if (bExit) {
            AndroidThunkJava_ForceQuit();
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void RestartApplication(java.lang.String RestartExtra) {
        android.content.Context context = getApplicationContext();
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        android.content.Intent intent = packageManager.getLaunchIntentForPackage(context.getPackageName());
        intent.addFlags(335577088);
        intent.putExtra("RestartExtra", RestartExtra);
        context.startActivity(intent);
        java.lang.Runtime.getRuntime().exit(0);
    }

    /* JADX INFO: Infinite loop detected, blocks: 10, insns: 0 */
    public void AndroidThunkJava_RestartApplication(final java.lang.String RestartExtra) {
        java.lang.Runnable restartRunnableUIThread = new java.lang.Runnable() { // from class: com.epicgames.ue4.GameActivity.49
            @Override // java.lang.Runnable
            public void run() {
                com.epicgames.ue4.GameActivity.this.RestartApplication(RestartExtra);
            }
        };
        Log.debug("app restart : " + RestartExtra);
        runOnUiThread(restartRunnableUIThread);
        while (true) {
            try {
                java.lang.Thread.sleep(Long.MAX_VALUE);
            } catch (java.lang.InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void AndroidThunkJava_ClipboardCopy(java.lang.String text) {
        android.content.ClipData clip = android.content.ClipData.newPlainText("Copied Text", text);
        clipboardManager.setPrimaryClip(clip);
    }

    public java.lang.String AndroidThunkJava_ClipboardPaste() {
        if (clipboardManager.hasPrimaryClip()) {
            android.content.ClipData.Item item = clipboardManager.getPrimaryClip().getItemAt(0);
            return item.getText().toString();
        }
        return "";
    }

    public int AndroidThunkJava_GetDeviceOrientation() {
        return getWindowManager().getDefaultDisplay().getRotation();
    }

    public boolean AndroidThunkJava_CookieManager_SetCookie(java.lang.String Url, java.lang.String Value) {
        if (android.os.Build.VERSION.SDK_INT >= 21) {
            android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
            if (cookieManager != null) {
                cookieManager.setAcceptCookie(true);
                cookieManager.setCookie(Url, Value);
                cookieManager.flush();
                return true;
            }
            return false;
        }
        android.content.Context context = getApplicationContext();
        android.webkit.CookieSyncManager syncManager = android.webkit.CookieSyncManager.createInstance(context);
        syncManager.sync();
        android.webkit.CookieManager cookieManager2 = android.webkit.CookieManager.getInstance();
        if (cookieManager2 != null) {
            cookieManager2.setAcceptCookie(true);
            cookieManager2.setCookie(Url, Value);
            syncManager.sync();
            return true;
        }
        return false;
    }

    public java.lang.String AndroidThunkJava_CookieManager_GetCookies(java.lang.String Url) {
        if (android.os.Build.VERSION.SDK_INT < 21) {
            android.content.Context context = getApplicationContext();
            android.webkit.CookieSyncManager syncManager = android.webkit.CookieSyncManager.createInstance(context);
            syncManager.sync();
        }
        android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
        if (cookieManager != null) {
            cookieManager.setAcceptCookie(true);
            return cookieManager.getCookie(Url);
        }
        return null;
    }

    public boolean AndroidThunkJava_CookieManager_RemoveCookies(java.lang.String Url) {
        if (android.os.Build.VERSION.SDK_INT < 21) {
            android.content.Context context = getApplicationContext();
            android.webkit.CookieSyncManager syncManager = android.webkit.CookieSyncManager.createInstance(context);
            syncManager.sync();
            android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
            if (cookieManager == null) {
                return false;
            }
            cookieManager.setAcceptCookie(true);
            java.lang.String cookies = cookieManager.getCookie(Url);
            if (cookies == null) {
                return false;
            }
            cookieManager.setCookie(Url, "expires=Sat, 1 Jan 2000 00:00:01 UTC;");
            cookieManager.removeExpiredCookie();
            syncManager.sync();
            return true;
        }
        android.webkit.CookieManager cookieManager2 = android.webkit.CookieManager.getInstance();
        if (cookieManager2 == null) {
            return false;
        }
        cookieManager2.setAcceptCookie(true);
        java.lang.String cookies2 = cookieManager2.getCookie(Url);
        if (cookies2 == null) {
            return false;
        }
        cookieManager2.setCookie(Url, "expires=Sat, 1 Jan 2000 00:00:01 UTC;");
        cookieManager2.flush();
        return true;
    }
}
