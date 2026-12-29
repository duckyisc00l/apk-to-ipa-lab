SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.widget.RemoteViews.setColorStateListAttr()

## Exploring (taps on the app's screens)
- tap 'FairEmail' -> nothing changed
- tap 'Welcome' -> nothing changed
- tap 'FairEmail is an open source em' -> nothing changed
- tap 'and security. For this reason' -> nothing changed
- tap 'differently from what you are' -> nothing changed
- tap 'For example, messages are refo' -> nothing changed
- tap 'opening links needs to be conf' -> nothing changed
- tap 'be disabled if desired.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 26 views measured
- one-view relayout: 0.26 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 59.7 ms, worst 61.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.faircode.email density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID 9c54cf21-35ac-4add-9682-94806addb1adJob ID 0
D/WM-SystemJobScheduler: Scheduling work ID 52b24a55-af46-4258-8d3c-5a7823bc8846Job ID 1
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 3 widget provider(s) drawing their iPhone widgets
droid-missing: android.widget.RemoteViews.setColorStateListAttr()
droid: widget eu_faircode_email_WidgetSync-small drawn 510x510 px, 1 place(s) to tap, in 78 ms
droid: widget eu_faircode_email_WidgetSync-medium drawn 1092x510 px, 1 place(s) to tap, in 20 ms
droid: widget eu_faircode_email_WidgetSync-large drawn 1092x1146 px, 1 place(s) to tap, in 44 ms
droid: widget eu_faircode_email_Widget-small drawn 510x510 px, 1 place(s) to tap, in 14 ms
droid: widget eu_faircode_email_Widget-medium drawn 1092x510 px, 1 place(s) to tap, in 25 ms
droid: widget eu_faircode_email_WidgetUnified-small drawn 510x510 px, 1 place(s) to tap, in 10 ms
droid: widget eu_faircode_email_WidgetUnified-medium drawn 1092x510 px, 1 place(s) to tap, in 17 ms
droid: widget eu_faircode_email_WidgetUnified-large drawn 1092x1146 px, 1 place(s) to tap, in 37 ms
droid: widget eu_faircode_email_Widget-large drawn 1092x1146 px, 1 place(s) to tap, in 36 ms
D/ProfileInstaller: Installing profile for eu.faircode.email
```
