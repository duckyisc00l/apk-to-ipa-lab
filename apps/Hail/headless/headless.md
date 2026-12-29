SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 1 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Hail' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Tap to multiselect' -> opened a menu or pop-up
- tap 'Collapse' -> the screen changed
- tap 'Selected: 0' -> nothing changed
- tap 'Nothing here' -> nothing changed
- tap 'Home' -> nothing changed
- tap 'Apps' -> the screen changed; error: droid-crash: uncaught on main: java.lang.NoSuchFieldException: privateFlags
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: uncaught on main: java.lang.NoSuchFieldException: privateFlags

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 73 views measured
- one-view relayout: 0.44 ms, 25 views measured

## Speed on the bench (taps)
- tap response: median 1.8 ms, worst 23.3 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.aistra.hail density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/ProfileInstaller: Installing profile for com.aistra.hail
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{6f0ca692 id 7f0901e1}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{6f0ca692 id 7f0901e1}
droid-toast: Tap to multiselect
droid-crash: uncaught on main: java.lang.NoSuchFieldException: privateFlags
	at java.base/java.lang.Class.getField(Class.java:2119)
	at uc0.s(Unknown Source)
	at mv0.x(Unknown Source)
	at sh.r(Unknown Source)
	at ik.f(Unknown Source)
	at v80.run(Unknown Source)
	at x20.run(Unknown Source)
	Suppressed: r70: [fc2{Cancelling}@2575f671, Dispatchers.Main.immediate]

```
