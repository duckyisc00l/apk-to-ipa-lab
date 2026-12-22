SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Access Points' -> nothing changed
- tap 'Open navigation drawer' -> the screen changed
- tap 'Filter' -> opened a dialog
- tap 'Pause' -> the screen changed
- tap 'Play' -> the screen changed
- tap 'No Data' -> nothing changed
- tap 'Channel Rating' -> the screen changed
- tap '2.4 GHz' -> opened a menu or pop-up
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.1 ms, 115 views measured
- one-view relayout: 0.10 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 3.5 ms, worst 35.7 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.vrem.wifianalyzer density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for com.vrem.wifianalyzer
```
