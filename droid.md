# Android-lite: CapybaraAdventure

android.jar: none
assets: 34 files in the APK, 0 under names that start with a dot
own APK kept for native code: 17M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 787 classes
ctorfix: 113 shared return tails copied onto their paths in 62 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 52 with too small a max stack, 32 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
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
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 20000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 69% 80%` -> ok
- `wait 6000` -> ok
- `shot 1-after-play` -> saved 1-after-play.png
- `tapxy 50% 50%` -> ok
- `wait 2000` -> ok
- `tapxy 50% 50%` -> ok
- `wait 2000` -> ok
- `tapxy 50% 50%` -> ok
- `wait 2000` -> ok
- `shot 2-jumping` -> saved 2-jumping.png
- `wait 5000` -> ok
- `shot 3-later` -> saved 3-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 553 in SurfaceView 2289x1170, 64 or more colours on screen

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
droid: full screen on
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

## Not covered yet: Android parts the app called while running (calls)
- android.net.ConnectivityManager.getBackgroundDataSetting() (2)
- android.webkit.WebSettings.setLightTouchEnabled() (1)
