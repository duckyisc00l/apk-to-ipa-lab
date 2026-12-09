SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.widget.CompoundButton.getButtonTintList()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 49 views measured
- one-view relayout: 0.10 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.omgodse.notally density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.widget.CompoundButton.getButtonTintList()
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=8e7492b2-1b6c-4f0f-8ecb-e9bd9316fd40, tags={ com.omgodse.notally.AutoBackupWorker } ]
```
