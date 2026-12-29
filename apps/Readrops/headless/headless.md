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

## Exploring (taps on the app's screens)
- tap 'Readrops' -> nothing changed
- tap 'Local' -> nothing changed
- tap 'External' -> nothing changed
- tap 'FreshRSS' -> the screen changed
- tap 'Please provide the service roo' -> nothing changed; keyboard came up, typed text showed
- tap 'Password' -> nothing changed; keyboard came up, typed text showed
- tap 'This is your FreshRSS API pass' -> nothing changed; keyboard came up, typed text showed
- tap '••' -> nothing changed; keyboard came up, typed text showed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 3.7 ms, worst 17.0 ms over 8 taps
- frame rate after taps: 59.8 fps (3 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.readrops.app density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ProfileInstaller: Installing profile for com.readrops.app
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8011, action 5)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8011, action 5)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8081, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8081, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8081, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8081, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8081, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8081, action 6)
```
