SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 6 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- BitmapFactory.decodeResource on a non-image drawable

## Exploring (taps on the app's screens)
- tap 'Simple View' -> opened a dialog
- tap 'GPS fix status' -> nothing changed
- tap 'Open navigation drawer' -> the screen changed
- tap 'Satellites:' -> opened a menu or pop-up
- tap 'Accuracy:' -> opened a menu or pop-up
- tap 'Altitude:' -> opened a menu or pop-up
- tap 'Duration:' -> opened a menu or pop-up
- tap 'Direction:' -> opened a menu or pop-up
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 266 views measured
- one-view relayout: 0.18 ms, 141 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 4.2 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.mendhak.gpslogger density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppSettings: onCreate:-1 - SLF4J logging configured

D/AppSettings: onCreate:-1 - EventBus configured

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/GpsMainActivity: populateProfilesList:-1 - Current profile:Default Profile

D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/Systems: hasUserGrantedPermission:-1 - Permission android.permission.ACCESS_COARSE_LOCATION : true

D/Systems: hasUserGrantedPermission:-1 - Permission android.permission.ACCESS_FINE_LOCATION : true

D/Systems: hasUserGrantedPermission:-1 - Permission android.permission.POST_NOTIFICATIONS : true

D/Systems: hasUserGrantedPermission:-1 - Permission android.permission.ACCESS_BACKGROUND_LOCATION : true

D/Systems: hasUserGrantedAllNecessaryPermissions:-1 - Permission ignore battery optimization : true

D/GpsMainActivity: onCreate:-1 - Permission check - OK

droid-missing: BitmapFactory.decodeResource on a non-image drawable
D/GpsMainActivity: populateProfilesList:-1 - Current profile:Default Profile

D/GpsMainActivity: onServiceConnected:-1 - Connected to GPSLoggingService from MainActivity

D/GpsMainActivity: onServiceConnected:-1 - Connected to GPSLoggingService from MainActivity

D/GpsMainActivity: onServiceConnected:-1 - Connected to GPSLoggingService from MainActivity

D/ProfileInstaller: Installing profile for com.mendhak.gpslogger
droid-toast: Satellites
droid-toast: Accuracy
droid-toast: Altitude
droid-toast: Duration
droid-toast: Direction
```
