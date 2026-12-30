# Android-lite: CapybaraBridge

android.jar: /tmp/android-34.jar
assets: 34 files in the APK, 0 under names that start with a dot
own APK kept for native code: 17M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 787 classes
ctorfix: 113 shared return tails copied onto their paths in 62 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 52 with too small a max stack, 32 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 33 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM thread limit: ios/arm64/libgc.a: 8192 threads (was 1024)
MobiVM thread limit: ios/arm64-simulator/libgc.a: 8192 threads (was 1024)
app classes: 785 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 48
compat: 3 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.4% (3303 of 3322 framework uses), 4 missing classes, 11 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.http.SslError (3)
- android.webkit.ClientCertRequest (2)
- android.webkit.RenderProcessGoneDetail (2)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.AudioManager.startBluetoothSco()V (1)
- android.media.AudioManager.stopBluetoothSco()V (1)
- android.net.ConnectivityManager.getBackgroundDataSetting()Z (1)
- android.webkit.WebSettings.setLightTouchEnabled(Z)V (1)
- android.webkit.WebViewClient.onFormResubmission(Landroid/webkit/WebView;Landroid/os/Message;Landroid/os/Message;)V (1)
- android.webkit.WebViewClient.onReceivedClientCertRequest(Landroid/webkit/WebView;Landroid/webkit/ClientCertRequest;)V (1)
- android.webkit.WebViewClient.onReceivedHttpAuthRequest(Landroid/webkit/WebView;Landroid/webkit/HttpAuthHandler;Ljava/lang/String;Ljava/lang/String;)V (1)
- android.webkit.WebViewClient.onReceivedLoginRequest(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V (1)
- android.webkit.WebViewClient.onReceivedSslError(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V (1)
- android.webkit.WebViewClient.onUnhandledKeyEvent(Landroid/webkit/WebView;Landroid/view/KeyEvent;)V (1)
- android.webkit.WebViewClient.shouldOverrideKeyEvent(Landroid/webkit/WebView;Landroid/view/KeyEvent;)Z (1)

## Missing uses by package
- android.webkit: 12
- android.net.http: 3
- android.media: 2
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 5756 app methods have code the JVM cannot map
autostub: 7 classes generated (1 overrides inherited from the runtime), 11 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 30000` -> ok
- `jsbridge webviewbridge handleInvocation ["[[\"com.unity3d.services.core.api.Sdk\",\"loadComplete\",[],\"1\"]]"]` -> ok -> null
- `wait 15000` -> ok
- `jsbridge webviewbridge handleInvocation ["[[\"com.unity3d.services.core.api.Sdk\",\"loadComplete\",[],\"1\"]]"]` -> ok -> null
- `wait 5000` -> ok
- `threads` -> java 7, process 78 {Common-Cleaner=1, FMODAudioDevice=1, Finalizer=1, Java#D Disposer=1, Notification Thread=1, Reference Handler=1, Signal Dispatcher=1, UnityAdsInitializeThread=1, UnityChoreographer=1, UnityMain=1, droid-watch=1, lab-watchdog=1, main=1}

## The app's native code
native frames: 648 in SurfaceView 2289x1170, 64 or more colours on screen

## Missing Android features hit
- android.net.ConnectivityManager.getBackgroundDataSetting()
- android.webkit.WebSettings.setLightTouchEnabled()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.Revenko.org.CapybaraAdventure density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
audio: pcm stream 24000 Hz, 2 ch, buffer 2048 frames
audio: pcm peak 0.0 after 3 writes
audio: pcm peak 0.0 after 30 writes
audio: pcm peak 0.0 after 300 writes
D/UnityAds: com.unity3d.services.core.misc.Utilities.writeFile() (line:-1) :: Wrote file: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files/UnityAdsStorage-public-data.json
D/UnityAds: com.unity3d.services.core.misc.Utilities.writeFile() (line:-1) :: Wrote file: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files/UnityAdsStorage-private-data.json
D/UnityAds: com.unity3d.services.core.misc.Utilities.writeFile() (line:-1) :: Wrote file: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files/UnityAdsStorage-public-data.json
D/UnityAds: com.unity3d.services.core.device.Storage.sendEvent() (line:-1) :: Couldn't send storage event to WebApp
D/UnityAds: com.unity3d.services.core.misc.Utilities.writeFile() (line:-1) :: Wrote file: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files/UnityAdsStorage-public-data.json
D/UnityAds: com.unity3d.services.core.device.Storage.sendEvent() (line:-1) :: Couldn't send storage event to WebApp
D/UnityAds: com.unity3d.services.ads.UnityAdsImplementation.initialize() (line:-1) :: ENTERED METHOD
D/UnityAds: com.unity3d.services.UnityServices.initialize() (line:-1) :: ENTERED METHOD
I/UnityAds: com.unity3d.services.UnityServices.initialize() (line:-1) :: Initializing Unity Services 4.4.2 (4420) with game id 5253776 in production mode
I/UnityAds: com.unity3d.services.UnityServices.initialize() (line:-1) :: Unity Services environment check OK
droid-gms: advertising ID asked for: none on iPhone, answered as a deleted one (zeros, tracking limited)
I/UnityAds: com.unity3d.services.core.configuration.InitializeThread$InitializeStateConfig.execute() (line:-1) :: Unity Ads init: load configuration from https://configv2.unityads.unity3d.com/webview/4.4.2/release/config.json
droid-missing: android.net.ConnectivityManager.getBackgroundDataSetting()
W/UnityAds: com.unity3d.services.core.configuration.ExperimentObject.getAppliedRule() (line:-1) :: Invalid rule current for experiment
W/UnityAds: com.unity3d.services.core.configuration.ExperimentObject.getAppliedRule() (line:-1) :: Invalid rule current for experiment
W/UnityAds: com.unity3d.services.core.configuration.ExperimentObject.getAppliedRule() (line:-1) :: Invalid rule current for experiment
I/UnityAds: com.unity3d.services.core.configuration.InitializeThread$InitializeStateLoadWeb.execute() (line:-1) :: Unity Ads init: loading webapp from https://webview.unityads.unity3d.com/webview_test/4.0.0/a16db2e695545c16680062eb83fb5fa9f59bbc0b/release/index.html
W/UnityAds: com.unity3d.services.core.configuration.ExperimentObject.getAppliedRule() (line:-1) :: Invalid rule current for experiment
W/UnityAds: com.unity3d.services.core.configuration.ExperimentObject.getAppliedRule() (line:-1) :: Invalid rule current for experiment
droid-missing: android.webkit.WebSettings.setLightTouchEnabled()
W/UnityAds: com.unity3d.services.core.configuration.ExperimentObject.getAppliedRule() (line:-1) :: Invalid rule current for experiment
W/UnityAds: com.unity3d.services.core.configuration.ExperimentObject.getAppliedRule() (line:-1) :: Invalid rule current for experiment
```

## Not covered yet: Android parts the app called while running (calls)
- android.net.ConnectivityManager.getBackgroundDataSetting() (2)
- android.webkit.WebSettings.setLightTouchEnabled() (1)
