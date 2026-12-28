SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 45000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 50% 57%` -> ok
- `wait 5000` -> ok
- `shot 1-started` -> saved 1-started.png
- `tapxy 60% 40%` -> ok
- `wait 3000` -> ok
- `shot 2-fired` -> saved 2-fired.png
- `two 13% 73% 87% 73% 2500` -> ok
- `shot 3-two-sticks` -> saved 3-two-sticks.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 932 in SurfaceView 1408x720, 64 or more colours on screen

## Missing Android features hit
- android.view.InputDevice.getVibratorManager()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)
- GL context ES 2
- GL surface released after 0 frames

## Log (last 200 lines)
```
droid: start com.vagabondtours.shooter3d density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/UE: [NetworkChangedManager] Network Available: 100
V/UE: [NetworkChangedManager] No network state set yet, setting naive network state checking connection fully.
V/UE: [NetworkChangedManager] Network connectivity changed. New connectivity state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Network Capabilities changed, has Internet: true
V/UE: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreate() called!, this=com.epicgames.unreal.GameActivity@291b4bf5
D/UE: [GameActivity] Found ProjectName = Shooter3D
D/UE: [GameActivity] Found AppType = 
D/UE: [GameActivity] UI hiding set to true
D/UE: [GameActivity] BuildConfiguration set to Development
D/UE: [GameActivity] UseExternalFilesDir set to true
D/UE: [GameActivity] SupportsVulkan set to true
D/UE: [GameActivity] Using APK commandline
D/UE: [GameActivity] Parsing commandline: -project="../../../Shooter3D/Shooter3D.uproject"
E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.
D/PermissionHelper: checkPermission: android.permission.CHANGE_WIFI_MULTICAST_STATE has granted
W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreateBody(), activityContext = com.epicgames.unreal.GameActivity@291b4bf5
headless: GL context ES 2
D/UE: [GameActivity] Target SDK is 34.  This may cause issues if permissions are denied by the user.
E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.
D/PermissionHelper: checkPermission: android.permission.WRITE_EXTERNAL_STORAGE has granted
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
memstat: VmSize:	10005896 kB
memstat: VmHWM:	  510332 kB
memstat: VmRSS:	  407664 kB
memstat: VmData:	 4216596 kB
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
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
D/UE: [GameActivity] === Thermal status changed to 0
droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly
V/UE: [NetworkChangedManager] Connectivity hasn't changed. Current state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Full network check complete. State: CONNECTION_AVAILABLE
droid: SurfaceView surface held 2001 ms for the app's threads
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
D/UE: [GameActivity] [JAVA] - SetDesiredViewSize width=1408 and height=720
V/UE: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
V/UE: [NetworkChangedManager] Connectivity hasn't changed. Current state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Full network check complete. State: CONNECTION_AVAILABLE
D/UE: [GameControllerManager] scanDevices stage 1, listDeviceId size: 2
D/UE: [GameControllerManager] scanDevices stage 2, listDeviceId size: 2
D/UE: [GameActivity] ==============> GetDeviceOrientation new orientation : 3
D/UE: [GameActivity] [JAVA] audiomanager.framesPerBuffer = 256
D/UE: [GameActivity] [JAVA] audiomanager.optimalSampleRate = 48000
D/UE: [GameActivity] [JAVA] audiomanager.framesPerBuffer = 256
D/UE: [GameActivity] Registering volume receiver
D/UE: [GameActivity] startVolumeReceiver: 10
D/UE: [GameActivity] Registering battery receiver
D/UE: [GameActivity] Registering headset receiver
D/UE: [GameActivity] startHeadsetReceiver: 0
droid-missing: android.view.InputDevice.getVibratorManager()
D/ProfileInstaller: Installing profile for com.vagabondtours.shooter3d
D/UE: [GameActivity] --- memstats: 
memstat: Used memory: 100000
memstat: VmSize:	10882216 kB
memstat: VmHWM:	  881044 kB
memstat: VmRSS:	  881044 kB
memstat: VmData:	 5139436 kB
memstat: VmSwap:	       0 kB

D/UE: [GameActivity] --- memstats: 
memstat: Used memory: 100000
memstat: VmSize:	10882612 kB
memstat: VmHWM:	  922360 kB
memstat: VmRSS:	  922360 kB
memstat: VmData:	 5144260 kB
memstat: VmSwap:	       0 kB

```
