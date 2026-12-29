SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.graphics.drawable.GradientDrawable.setPadding()
- android.graphics.drawable.LayerDrawable.setPadding()

## Exploring (taps on the app's screens)
- tap '1/7' -> opened PackageActivityM
- tap 'Open' -> the screen changed
- tap 'Settings' -> opened SettingsActivityM
- tap 'Search' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 117 views measured
- one-view relayout: 0.16 ms, 21 views measured

## Speed on the bench (taps)
- tap response: median 14.9 ms, worst 21.2 ms over 4 taps
- frame rate after taps: 59.8 fps (1 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.mirfatif.permissionmanagerx density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/DaemonHandler: Privileged daemon is not running
W/DaemonStarter: connectOrStartDaemon(): Root / ABD access unavailable
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
E/AppOpsParser: buildAppOpsList(): com.mirfatif.err.HiddenAPIsException: 'int android.app.AppOpsManager.getNumOps()'
E/PackageParser: buildRequiredData(): com.mirfatif.err.HiddenAPIsException: FLAG_PERMISSION_SYSTEM_FIXED
droid-toast: Cannot read AppOps without root / ADB
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for com.mirfatif.permissionmanagerx
droid-missing: android.graphics.drawable.GradientDrawable.setPadding()
droid-missing: android.graphics.drawable.LayerDrawable.setPadding()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{6b44435b id 7f09022d}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{6b44435b id 7f09022d}
```
