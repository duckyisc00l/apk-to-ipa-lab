SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'you like:' -> nothing changed
- tap 'Root based' -> nothing changed
- tap 'Run in' -> nothing changed
- tap 'background' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.3 ms, 66 views measured
- one-view relayout: 1.08 ms, 55 views measured

## Speed on the bench (taps)
- tap response: median 0.0 ms, worst 0.1 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.adaway density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/Sentry: io.sentry.auto-init read: false
I/Sentry: Retrieving auto-init from AndroidManifest.xml
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=88df5541-b8f1-475c-9486-d23d2e57a480, tags={ org.adaway.model.update.ApkUpdateService$ApkUpdateWorker } ]
D/ProfileInstaller: Installing profile for org.adaway
```
