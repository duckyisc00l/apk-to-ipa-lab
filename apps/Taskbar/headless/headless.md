SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 6 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Taskbar' -> nothing changed
- tap 'General settings' -> the screen changed
- tap 'Grid' -> opened a dialog
- tap 'Position on screen' -> opened a dialog
- tap 'Bottom left (horizontal)' -> opened a dialog
- tap 'Search bar visibility' -> opened a dialog
- tap 'Always show search bar' -> opened a dialog
- tap '0 apps hidden 0 top apps' -> opened SelectAppActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 25 views measured
- one-view relayout: 0.07 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 1.9 ms, worst 15.3 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.farmerbb.taskbar density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/ProfileInstaller: Installing profile for com.farmerbb.taskbar
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
