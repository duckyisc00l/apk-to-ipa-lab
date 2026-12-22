SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start com.epicgames.ue4.GameActivity: java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
- droid-crash: start com.epicgames.ue4.GameActivity (again, x2): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
- droid-crash: start com.epicgames.ue4.GameActivity (again, x3): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
- droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 5 views measured
- one-view relayout: 0.04 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.Raushan.indian_runner5 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/UE4: [NetworkChangedManager] Network Available: 100
V/UE4: [NetworkChangedManager] No network state set yet, setting naive network state checking connection fully.
V/UE4: [NetworkChangedManager] Network connectivity changed. New connectivity state: CONNECTION_AVAILABLE
V/UE4: [NetworkChangedManager] Network Capabilities changed, has Internet: true
V/UE4: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
V/UE4: [GameApp] App in foreground
droid-crash: start com.epicgames.ue4.GameActivity: java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
	at lab.droid.Droid$11.run(Droid.java:196)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.UnsatisfiedLinkError: no UE4 in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.epicgames.ue4.GameActivity.<clinit>(Unknown Source)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$11.run(Droid.java:195)
	... 5 more

droid-crash: start com.epicgames.ue4.GameActivity (again, x2): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
droid-crash: start com.epicgames.ue4.GameActivity (again, x3): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again
V/UE4: [NetworkChangedManager] Connectivity hasn't changed. Current state: CONNECTION_AVAILABLE
V/UE4: [NetworkChangedManager] Full network check complete. State: CONNECTION_AVAILABLE
```
