SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 8 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- dalvik.system.ZipPathValidator.clearCallback()

## Exploring (taps on the app's screens)
- tap 'KeyStore' -> opened a dialog
- tap 'Show password' -> opened a dialog
- tap '"The following is the App Mana' -> opened a dialog
- tap 'password. Please store it in a' -> opened a dialog
- tap 'KeyStore. "This message will n' -> opened a dialog
- tap 'again.' -> opened a dialog
- tap 'BRsbd0GMSaRbOZ5X' -> opened a dialog
- tap 'P1fj4Lc0JdQ7Je' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 52 views measured
- one-view relayout: 0.08 ms, 40 views measured

## Speed on the bench (taps)
- tap response: median 0.0 ms, worst 0.8 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.muntashirakon.AppManager density 3.0 screen 1170x2289
droid-missing: dalvik.system.ZipPathValidator.clearCallback()
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/KSManager: Using keystore BKS
I/CompatUtil: Loading local protection key
I/CompatUtil: Generating AES key with keystore
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 4 widget provider(s) drawing their iPhone widgets
droid: widget drawing (no widget placed yet) io.github.muntashirakon.AppManager.usage.ScreenTimeAppWidget: java.lang.NoSuchFieldError: UID_STATE_PERSISTENT
droid: widget drawing (no widget placed yet) io.github.muntashirakon.AppManager.usage.DataUsageAppWidget: java.lang.NoClassDefFoundError: Could not initialize class io.github.muntashirakon.AppManager.compat.AppOpsManagerCompat
droid: widget io_github_muntashirakon_AppManager_oneclickops_ClearCacheAppWidget-small drawn 510x510 px, 1 place(s) to tap, in 30 ms
droid: widget io_github_muntashirakon_AppManager_oneclickops_ClearCacheAppWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 27 ms
droid: widget io_github_muntashirakon_AppManager_oneclickops_ClearCacheAppWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 42 ms
droid: widget io_github_muntashirakon_AppManager_logcat_RecordingWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 9 ms
droid: widget io_github_muntashirakon_AppManager_logcat_RecordingWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget io_github_muntashirakon_AppManager_logcat_RecordingWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 33 ms
D/ProfileInstaller: Installing profile for io.github.muntashirakon.AppManager
```
