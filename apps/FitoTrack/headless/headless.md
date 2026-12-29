SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ImageView.setImageIcon

## Exploring (taps on the app's screens)
- tap 'Could not launch' -> opened a dialog
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{68ace111} is not attached to a window

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 17 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 3.8 ms, worst 3.8 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.tadris.fitness density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
V/Instance: no Context Provided
I/Instance: Checking for unfinished workout. Result=false
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
droid-missing: ImageView.setImageIcon
D/ProfileInstaller: Installing profile for de.tadris.fitness
droid-crash: layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{68ace111} is not attached to a window
	at androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.resolveParentCompositionContext(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.resolveComposeViewContext(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.onMeasure(Unknown Source)
	at android.view.View.measure(View.java:756)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at androidx.appcompat.widget.ContentFrameLayout.onMeasure(Unknown Source)
	at android.view.View.measure(View.java:756)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)
	at android.widget.LinearLayout.measureVertical(LinearLayout.java:91)
	at android.widget.LinearLayout.onMeasure(LinearLayout.java:75)
	at android.view.View.measure(View.java:756)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at android.view.View.measure(View.java:756)
	at android.widget.LinearLayout.measureVertical(LinearLayout.java:111)
	at android.widget.LinearLayout.onMeasure(LinearLayout.java:75)
	at android.view.View.measure(View.java:756)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at android.view.View.measure(View.java:756)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at android.view.View.measure(View.java:756)
	at lab.droid.Droid.layoutNow0(Droid.java:373)
	at lab.droid.Droid.layoutNow(Droid.java:359)
	at lab.droid.Frames.frame(Frames.java:66)
	at lab.droid.Frames$1.run(Frames.java:46)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.explore(Main.java:268)
	at lab.droid.headless.Main.main(Main.java:98)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
