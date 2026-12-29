SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'OpenKeychain' -> nothing changed
- tap 'CREATE MY KEY' -> the screen changed
- tap 'NEXT' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 22 views measured
- one-view relayout: 0.04 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 6.3 ms, worst 7.6 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.sufficientlysecure.keychain density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=f712f231-4351-4eb9-b226-8fade10e26b2, tags={ org.sufficientlysecure.keychain.provider.TemporaryFileProvider$CleanupWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=35f35546-609e-4f92-971d-3565f023a5fb, tags={ org.sufficientlysecure.keychain.keysync.KeyserverSyncWorker } ]
D/ProfileInstaller: Installing profile for org.sufficientlysecure.keychain
droid: focus androidx.appcompat.widget.AppCompatEditText{384fc774 id 7f090126}
droid: focus androidx.appcompat.widget.AppCompatEditText{384fc774 id 7f090126}
droid: focus androidx.appcompat.widget.AppCompatEditText{29539e36 id 7f090120}
droid: focus androidx.appcompat.widget.AppCompatEditText{29539e36 id 7f090120}
```
