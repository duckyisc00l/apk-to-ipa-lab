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
