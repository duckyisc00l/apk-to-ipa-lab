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
W/UnityAds: com.unity3d.services.core.configuration.ExperimentObject.getAppliedRule() (line:-1) :: Invalid rule current for experiment
```
