# Android-lite: DroidFish

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 28 files in the APK, 0 under names that start with a dot
own APK kept for native code: 60M
dex2jar: 1 dex files -> 3137 classes
ctorfix: 939 shared return tails copied onto their paths in 579 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 120 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 3137 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 7
compat: 7 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 32 files from the APK added to app.jar
coverage: 99.6% (47837 of 48031 framework uses), 21 missing classes, 102 missing members
type limit: already in MobiVM's compiler
sootcheck: 3574 classes, 24624 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.content.pm.PermissionInfo (4)
- android.text.method.TextKeyListener$Capitalize (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.telephony.mbms.ServiceInfo (3)
- android.app.LoaderManager (2)
- android.content.CursorLoader (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.text.method.TextKeyListener (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.os.NetworkOnMainThreadException (1)
- android.text.method.DialerKeyListener (1)
- android.view.DragAndDropPermissions (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

verify: 0 of 24624 app methods have code the JVM cannot map
lx: translated and assembled on Linux (9.3M for both iPhone and Simulator)
autostub: 38 classes generated (14 overrides inherited from the runtime), 99 members added, 0 filled in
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
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 2 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start org.petero.droidfish.DroidFish: java.lang.UnsatisfiedLinkError: no nativeutil in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- tap 'DroidFish' -> the screen changed
- tap 'Custom Button 3' -> the screen changed
- tap 'Custom Button 2' -> nothing changed
- tap 'Custom Button 1' -> nothing changed
- tap 'Mode button' -> opened a dialog
- tap 'Backward button' -> nothing changed; error: droid-crash: onClick: java.lang.NullPointerException: Cannot invoke "org.petero.droidfish.gamelogic.Game.getLastMove()" because "this.game" is null
- tap 'Forward button' -> nothing changed; error: droid-crash: onClick: java.lang.NullPointerException: Cannot invoke "org.petero.droidfish.gamelogic.Game.canRedoMove()" because "this.game" is null
- tap 'New Game' -> opened a dialog
- errors after taps: 2

## Errors after taps (first line of each)
- droid-crash: onClick: java.lang.NullPointerException: Cannot invoke "org.petero.droidfish.gamelogic.Game.getLastMove()" because "this.game" is null
- droid-crash: onClick: java.lang.NullPointerException: Cannot invoke "org.petero.droidfish.gamelogic.Game.canRedoMove()" because "this.game" is null

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 42 views measured
- one-view relayout: 0.06 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 0.9 ms, worst 4.3 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.petero.droidfish density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start org.petero.droidfish.DroidFish: java.lang.UnsatisfiedLinkError: no nativeutil in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.petero.droidfish.engine.EngineUtil.<clinit>(Unknown Source)
	at org.petero.droidfish.DroidFish.setEngineTitle(Unknown Source)
	at org.petero.droidfish.DroidFish.setEngine(Unknown Source)
	at org.petero.droidfish.DroidFish.readPrefs(Unknown Source)
	at org.petero.droidfish.DroidFish.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- onClick: java.lang.NullPointerException: Cannot invoke "org.petero.droidfish.gamelogic.Game.getLastMove()" because "this.game" is null (4)
- start org.petero.droidfish.DroidFish: java.lang.UnsatisfiedLinkError: no nativeutil in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
- onClick: java.lang.NullPointerException: Cannot invoke "org.petero.droidfish.gamelogic.Game.canRedoMove()" because "this.game" is null (3)
