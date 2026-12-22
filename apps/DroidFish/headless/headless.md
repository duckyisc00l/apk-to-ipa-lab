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
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

droid-crash: onClick: java.lang.NullPointerException: Cannot invoke "org.petero.droidfish.gamelogic.Game.getLastMove()" because "this.game" is null
	at org.petero.droidfish.gamelogic.DroidChessController.undoMove(Unknown Source)
	at org.petero.droidfish.DroidFish.lambda$initUI$6$org_petero_droidfish_DroidFish(Unknown Source)
	at org.petero.droidfish.DroidFish$$ExternalSyntheticLambda29.onClick(Unknown Source)
	at android.view.View$17.run(View.java:691)
	at lab.droid.Droid.guard(Droid.java:355)
	at android.view.View.performClick(View.java:691)
	at android.view.View$14.run(View.java:231)
	at lab.droid.headless.HeadlessBackend.tapAt(HeadlessBackend.java:160)
	at lab.droid.headless.Main.explore(Main.java:215)
	at lab.droid.headless.Main.main(Main.java:89)

droid-crash: onClick: java.lang.NullPointerException: Cannot invoke "org.petero.droidfish.gamelogic.Game.canRedoMove()" because "this.game" is null
	at org.petero.droidfish.gamelogic.DroidChessController.redoMove(Unknown Source)
	at org.petero.droidfish.DroidFish.lambda$initUI$8$org_petero_droidfish_DroidFish(Unknown Source)
	at org.petero.droidfish.DroidFish$$ExternalSyntheticLambda30.onClick(Unknown Source)
	at android.view.View$17.run(View.java:691)
	at lab.droid.Droid.guard(Droid.java:355)
	at android.view.View.performClick(View.java:691)
	at android.view.View$14.run(View.java:231)
	at lab.droid.headless.HeadlessBackend.tapAt(HeadlessBackend.java:160)
	at lab.droid.headless.Main.explore(Main.java:215)
	at lab.droid.headless.Main.main(Main.java:89)

```
