# Android-lite: Plutonic

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3933 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 0 methods with mixed-up value kinds repaired, 160 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 3933 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 66
compat: 17 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 37 files from the APK added to app.jar
coverage: 96.9% (13364 of 13793 framework uses), 45 missing classes, 151 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (27)
- android.transition.TransitionSet (20)
- android.widget.TabHost (19)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.view.WindowInsetsAnimationController (11)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.content.pm.PermissionInfo (8)
- android.location.GpsSatellite (8)
- android.util.AtomicFile (8)
- android.app.AppComponentFactory (7)
- android.text.PrecomputedText (7)
- android.view.ContentInfo (6)
- android.view.inputmethod.InputContentInfo (6)
- android.graphics.RegionIterator (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.SurfaceControlViewHost (5)
- android.location.GpsStatus (4)
- android.text.PrecomputedText$Params (4)
- android.view.inputmethod.InputConnectionWrapper (4)
- android.telephony.mbms.ServiceInfo (3)
verify: 0 of 31004 app methods have code the JVM cannot map
autostub: 62 classes generated (41 overrides inherited from the runtime), 145 members added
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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.05 ms, 3 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.game.plutonic density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Project command line parameters: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
D/GodotActivity: Launch intent Intent { act=android.intent.action.MAIN cmp=com.game.plutonic/com.godot.game.GodotApp } with parameters []
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: InitEngine with params: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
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
	at android.app.Activity.performCreate(Activity.java:81)
	at lab.droid.Droid$10.run(Droid.java:169)
	at lab.droid.Droid.guard(Droid.java:301)
	at lab.droid.Droid.create(Droid.java:156)
	at lab.droid.Droid$9.run(Droid.java:151)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:124)
	at lab.droid.headless.Main.main(Main.java:42)

D/ProfileInstaller: Installing profile for com.game.plutonic
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
autostub: 62 classes generated (41 overrides inherited from the runtime), 145 members added
app: Plutonic 1.1.1 (73), orientation portrait
icon: lab-appicon.png, with an asset catalog
Simulator build: exit 0 in 239 s
iPhone build: exit 0 in 268 s
total 59976
drwxr-xr-x   5 runner  staff       160 Dec 15 00:21 .
drwxr-xr-x  10 runner  staff       320 Dec 15 00:17 ..
drwxrwxrwx  17 runner  staff       544 Dec 15 00:21 Plutonic.app
drwxrwxrwx   3 runner  staff        96 Dec 15 00:21 Plutonic.app.dSYM
-rw-rw-rw-   1 runner  staff  30202833 Dec 15 00:21 Plutonic.ipa
