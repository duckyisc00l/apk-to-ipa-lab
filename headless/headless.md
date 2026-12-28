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
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.05 ms, 3 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.canvoki.godot_dice_roller density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Starting intent Intent { act=android.intent.action.MAIN cmp=net.canvoki.godot_dice_roller/com.godot.game.GodotApp } with parameters null
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: OnCreate: GodotFragment{6d3a388c} (1fb642c9-e612-4b88-926a-f077b5d9c9f1 id=0x7f070033)
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
V/Godot: OnInitNativeLayer: GodotFragment{6d3a388c} (1fb642c9-e612-4b88-926a-f077b5d9c9f1 id=0x7f070033)
droid-crash: start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:28)
	at org.godotengine.godot.GodotLib.<clinit>(Unknown Source)
	at org.godotengine.godot.Godot.onInitNativeLayer(Unknown Source)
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
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:226)
	at lab.droid.Droid.guard(Droid.java:372)
	at lab.droid.Droid.create(Droid.java:210)
	at lab.droid.Droid$10.run(Droid.java:204)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)

D/ProfileInstaller: Installing profile for net.canvoki.godot_dice_roller
```
