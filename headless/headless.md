SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start com.epicgames.unreal.GameActivity: java.lang.UnsatisfiedLinkError: no Unreal in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)
- GL context ES 2

## Log (last 200 lines)
```
droid: start com.vagabondtours.shooter3d density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/UE: [NetworkChangedManager] Network Available: 100
V/UE: [NetworkChangedManager] No network state set yet, setting naive network state checking connection fully.
V/UE: [NetworkChangedManager] Network connectivity changed. New connectivity state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Network Capabilities changed, has Internet: true
V/UE: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
D/UE: [GameApp] java.lang.UnsatisfiedLinkError: no GPUCounters in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreate() called!, this=com.epicgames.unreal.GameActivity@762ef0ea
D/UE: [GameActivity] Found ProjectName = Shooter3D
D/UE: [GameActivity] Found AppType = 
D/UE: [GameActivity] UI hiding set to true
D/UE: [GameActivity] BuildConfiguration set to Development
D/UE: [GameActivity] UseExternalFilesDir set to true
D/UE: [GameActivity] SupportsVulkan set to true
D/UE: [GameActivity] Using APK commandline
D/UE: [GameActivity] Parsing commandline: -project="../../../Shooter3D/Shooter3D.uproject"
droid-crash: start com.epicgames.unreal.GameActivity: java.lang.UnsatisfiedLinkError: no Unreal in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:33)
	at com.epicgames.unreal.GameActivity.LoadLibraries(Unknown Source)
	at com.epicgames.unreal.GameActivity.LoadLibraries(Unknown Source)
	at com.epicgames.unreal.GameActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:107)
	at lab.droid.Droid$13.run(Droid.java:354)
	at lab.droid.Droid.guard(Droid.java:513)
	at lab.droid.Droid.create(Droid.java:337)
	at lab.droid.Droid$12.run(Droid.java:295)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

headless: GL context ES 2
D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png
D/UE: [GameActivity] $$$ configrules: run config rules
D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png
D/UE: [GameActivity] configrulesversion: no data
D/UE: [GameActivity] configrulesversion: no data
D/UE: [GameActivity] configrulesversion: no data
D/UE: [GameActivity] $$$ configrules: start parsing
D/UE: [GameActivity] $$$ configrules: run completed
droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly
V/UE: [NetworkChangedManager] Connectivity hasn't changed. Current state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Full network check complete. State: CONNECTION_AVAILABLE
D/ProfileInstaller: Installing profile for com.vagabondtours.shooter3d
```
