SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 17 views measured
- one-view relayout: 0.05 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.seafile.seadroid2 density 3.0 screen 1170x2289
I/Utils: com.seafile.seadroid2 reflect app success.
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/SLog: App Env Info
D/SLog: SDK: 34
D/SLog: Brand: Apple
D/SLog: Model: iPhone
D/SLog: Release: 14
D/SLog: Build Version: 4.0.16
D/SLog: Build Code:460
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/SLog: DataMigrationActivity, finishMigration
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/AccountsActivity: AccountsActivity.onCreate is called
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/AccountsActivity: onResume
D/AccountsActivity: refreshView
D/ProfileInstaller: Installing profile for com.seafile.seadroid2
```
