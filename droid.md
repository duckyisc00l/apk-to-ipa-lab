# Android-lite: WaitingForDawn

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 244 files in the APK, 85 under names that start with a dot (e.g. assets/.godot/imported/ambient.wav-4da868391f8baff6168923c55226c2d6.sample)
  game data files: assets/.godot/imported/ArmChair_01.gltf-f019f9e104cc08600eaafd1daed7d114.scn, assets/.godot/imported/ClassicConsole_01.gltf-78bc666ff563da88716dc162e1e6f944.scn, assets/.godot/imported/dining.glb-f40874504eae745ddf22e7c5d3c90d3c.scn
own APK kept for native code: 59M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3907 classes
ctorfix: 1904 shared return tails copied onto their paths in 1032 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 157 with too small a max stack, 63 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 3907 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 62
compat: 17 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 10 files from the APK added to app.jar
coverage: 98.3% (13457 of 13687 framework uses), 26 missing classes, 97 missing members
sootcheck: 4551 classes, 30897 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (11)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.content.pm.PermissionInfo (8)
- android.location.GpsSatellite (8)
- android.app.AppComponentFactory (7)
- android.graphics.RegionIterator (5)
- android.view.SurfaceControlViewHost (5)
- android.location.GpsStatus (4)
- android.telephony.mbms.ServiceInfo (3)
- android.view.InputDevice$MotionRange (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.location.GnssStatus$Callback (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.hardware.HardwareBuffer (1)
- android.opengl.GLDebugHelper (1)
- android.opengl.GLException (1)
verify: 0 of 30897 app methods have code the JVM cannot map
lx: translated and assembled on Linux (159M for both iPhone and Simulator)
autostub: 37 classes generated (18 overrides inherited from the runtime), 98 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 3 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.hollowhouse.lastride density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Starting intent Intent { act=android.intent.action.MAIN cmp=org.hollowhouse.lastride/com.godot.game.GodotApp } with parameters null
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: InitEngine with params: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
D/Godot: background color = -16777216
droid-crash: start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.godotengine.godot.GodotLib.<clinit>(Unknown Source)
	at org.godotengine.godot.Godot.initEngine(Unknown Source)
	at org.godotengine.godot.GodotFragment.performEngineInitialization(Unknown Source)
	at org.godotengine.godot.GodotFragment.onCreate(Unknown Source)
	at androidx.fragment.app.Fragment.performCreate(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.create(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execSingleAction(Unknown Source)
	at androidx.fragment.app.BackStackRecord.commitNowAllowingStateLoss(Unknown Source)
	at org.godotengine.godot.GodotActivity.onCreate(Unknown Source)
	at com.godot.game.GodotApp.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:178)
	at lab.droid.Droid.guard(Droid.java:322)
	at lab.droid.Droid.create(Droid.java:162)
	at lab.droid.Droid$9.run(Droid.java:156)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

D/ProfileInstaller: Installing profile for org.hollowhouse.lastride
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
native code folders in the APK: arm64-v8a (2 files),x86_64 (2 files)
download sha1 be8256683494206e1171005e711c36e4a75281cd, sha256 e38221d1872960c781717a010fb29804c7301fd009718866796273eebe4a0bce
signer Owner: CN=Hollow House Local Distribution
signer SHA1: 4E:37:70:12:43:BF:0A:0A:8F:BA:8A:B9:6D:EB:31:79:9A:E9:4A:A5
signer SHA256: A6:03:46:EF:9F:A9:5C:93:1C:E6:7F:37:74:D9:D8:BB:A4:4E:02:BF:3C:1C:7A:7F:8E:52:6F:3A:2B:74:BB:76
