SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 45000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 47% 66.5%` -> ok
- `wait 6000` -> ok
- `shot 1-checked` -> saved 1-checked.png
- `tapxy 47% 70.5%` -> ok
- `wait 6000` -> ok
- `shot 2-checked-again` -> saved 2-checked-again.png
- `tapxy 71% 70.5%` -> ok
- `wait 6000` -> ok
- `shot 3-bet` -> saved 3-bet.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 1918 in SurfaceView 648x1280, 64 or more colours on screen

## Missing Android features hit
- android.view.InputDevice.getVibratorManager()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Notes (system actions)
- GL context ES 2
- GL surface released after 0 frames

## Log (last 200 lines)
```
droid: start com.vagabondtours.cardgame density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/UE: [NetworkChangedManager] Network Available: 100
V/UE: [NetworkChangedManager] No network state set yet, setting naive network state checking connection fully.
V/UE: [NetworkChangedManager] Network connectivity changed. New connectivity state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Network Capabilities changed, has Internet: true
V/UE: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreate() called!, this=com.epicgames.unreal.GameActivity@6f45df59
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/UE: [GameActivity] Found ProjectName = CardGame
D/UE: [GameActivity] Found AppType = 
D/UE: [GameActivity] UI hiding set to true
D/UE: [GameActivity] BuildConfiguration set to Development
D/UE: [GameActivity] UseExternalFilesDir set to true
D/UE: [GameActivity] SupportsVulkan set to true
D/UE: [GameActivity] Using APK commandline
D/UE: [GameActivity] Parsing commandline: -project="../../../CardGame/CardGame.uproject"
E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.
D/PermissionHelper: checkPermission: android.permission.CHANGE_WIFI_MULTICAST_STATE has granted
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreateBody(), activityContext = com.epicgames.unreal.GameActivity@6f45df59
W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START
D/UE: [GameActivity] Target SDK is 34.  This may cause issues if permissions are denied by the user.
E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.
D/PermissionHelper: checkPermission: android.permission.WRITE_EXTERNAL_STORAGE has granted
headless: GL context ES 2
D/UE: [GameActivity] Vulkan version: 1.2.0
D/UE: [GameActivity] Vulkan level: 1
D/UE: [GameActivity] Found DepthBufferPreference = 0
D/UE: [GameActivity] Found PropagateAlpha = 0
D/UE: [GameActivity] Found bPackageDataInsideApk = 1
D/UE: [GameActivity] Found bHasOBBFiles = 1
D/UE: [GameActivity] Found bVerifyOBBOnStartUp = false
D/UE: [GameActivity] RoundedEdgeSafeZone set to None
D/UE: [GameActivity] PublicLogFiles set to false
D/UE: [GameActivity] AllowIMU set to false
D/UE: [GameActivity] --- memstats: 
memstat: Used memory:  (updated): 100000
memstat: VmSize:	10007996 kB
memstat: VmHWM:	  513044 kB
memstat: VmRSS:	  408248 kB
memstat: VmData:	 4221504 kB
memstat: VmSwap:	       0 kB

headless: GL surface released after 0 frames
D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png
D/UE: [GameActivity] $$$ configrules: run config rules
D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png
D/UE: [GameActivity] configrulesversion: no data
D/UE: [GameActivity] configrulesversion: no data
D/UE: [GameActivity] configrulesversion: no data
D/UE: [GameActivity] $$$ configrules: start parsing
D/UE: [GameActivity] $$$ configrules: run completed
D/UE: [GameActivity] $$$ configrules: apply config rules
D/UE: [GameActivity] ro.hardware: apple
D/UE: [GameActivity] Hardware: apple
D/UE: [GameActivity] Memory: 6144 MB
D/UE: [GameActivity] UseAffinity: false
D/UE: [GameActivity] BigCoreMask: 0xffff
D/UE: [GameActivity] LittleCoreMask: 0x0
D/UE: [GameActivity] $$$ configrules: finish config rules
D/UE: [GameActivity] APK path: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
D/UE: [GameActivity] OBB in APK: true
D/UE: [GameActivity] Android version is 14
D/UE: [GameActivity] Android manufacturer is Apple
D/UE: [GameActivity] Android model is iPhone
D/UE: [GameActivity] Android build number is android-lite
D/UE: [GameActivity] OS language is set to en
D/UE: [GameActivity] Product name is [not set]
D/UE: [GameActivity] Debugger attached is false
D/UE: [GameActivity] === Setting initial thermal status to 0
D/UE: [GameActivity] ==============> GameActive.onCreate complete!
D/UE: [GameActivity] Creating console command broadcast listener
D/UE: [GameActivity] ==================================> Inside onStart function in GameActivity
V/UE: [GameApp] App in foreground
D/UE: [GameActivity] === Restoring Transparent Bars ===
D/UE: [GameActivity] ==============> [JAVA] AndroidThunkJava_KeepScreenOn(false) - Enabled screen saver
D/UE: [GameActivity] ==============> [JAVA] AndroidThunkJava_DisableScreenCapture(false) - Enabled screen captures
D/UE: [GameActivity] === Restoring Transparent Bars ===
D/UE: [GameActivity] ==============> Resuming main init
D/UE: [GameActivity] ==============> GameActive.onResume complete!
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
D/UE: [GameActivity] === Thermal status changed to 0
droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly
droid: SurfaceView surface held 2002 ms for the app's threads
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
D/UE: [GameActivity] [JAVA] - SetDesiredViewSize width=648 and height=1280
V/UE: [NetworkChangedManager] Connectivity hasn't changed. Current state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Full network check complete. State: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
V/UE: [NetworkChangedManager] Connectivity hasn't changed. Current state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Full network check complete. State: CONNECTION_AVAILABLE
D/UE: [GameControllerManager] scanDevices stage 1, listDeviceId size: 2
D/UE: [GameControllerManager] scanDevices stage 2, listDeviceId size: 2
D/UE: [GameActivity] ==============> GetDeviceOrientation new orientation : 1
D/UE: [GameActivity] [JAVA] audiomanager.framesPerBuffer = 256
D/UE: [GameActivity] [JAVA] audiomanager.optimalSampleRate = 48000
D/UE: [GameActivity] [JAVA] audiomanager.framesPerBuffer = 256
D/UE: [GameActivity] Registering volume receiver
D/UE: [GameActivity] startVolumeReceiver: 10
D/UE: [GameActivity] Registering battery receiver
D/UE: [GameActivity] Registering headset receiver
D/UE: [GameActivity] startHeadsetReceiver: 0
droid-missing: android.view.InputDevice.getVibratorManager()
D/ProfileInstaller: Installing profile for com.vagabondtours.cardgame
D/UE: [GameActivity] --- memstats: 
memstat: Used memory: 100000
memstat: VmSize:	10895008 kB
memstat: VmHWM:	  799624 kB
memstat: VmRSS:	  798976 kB
memstat: VmData:	 5093500 kB
memstat: VmSwap:	       0 kB

D/UE: [GameActivity] --- memstats: 
memstat: Used memory: 100000
memstat: VmSize:	10895576 kB
memstat: VmHWM:	  821744 kB
memstat: VmRSS:	  821620 kB
memstat: VmData:	 5098572 kB
memstat: VmSwap:	       0 kB

```
