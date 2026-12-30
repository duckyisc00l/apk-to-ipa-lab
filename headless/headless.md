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
