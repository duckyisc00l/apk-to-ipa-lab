SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable ?suwNavBarBackgroundColor (a theme attribute the theme doesn't set)
- drawable ?suwNavBarButtonBackground (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 30 views measured
- one-view relayout: 0.13 ms, 27 views measured

## Speed on the bench (taps)
- tap response: median 9.2 ms, worst 9.2 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.typeblog.shelter density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: drawable ?suwNavBarBackgroundColor (a theme attribute the theme doesn't set)
droid-missing: drawable ?suwNavBarButtonBackground (a theme attribute the theme doesn't set)
D/ProfileInstaller: Installing profile for net.typeblog.shelter
```
