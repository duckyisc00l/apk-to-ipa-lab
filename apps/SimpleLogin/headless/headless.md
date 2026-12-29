SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Show password' -> nothing changed
- tap 'or' -> nothing changed
- tap 'Forgot password' -> nothing changed
- tap 'Change API URL' -> nothing changed
- tap 'SimpleLogin v1.22.0' -> nothing changed
- tap 'About Us' -> opened AboutActivity
- tap 'Enter API key' -> nothing changed
- tap 'SET API KEY' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 78 views measured
- one-view relayout: 0.15 ms, 20 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 579.7 ms over 8 taps
- frame rate after taps: 59.5 fps (6 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.simplelogin.android.fdroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for io.simplelogin.android.fdroid
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
