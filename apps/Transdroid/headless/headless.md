SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable ?activatable_background (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'Help' -> nothing changed
- tap 'Settings' -> opened MainSettingsActivity_
- tap 'torrent client you run at home' -> nothing changed
- tap 'Setting things up can be a bit' -> nothing changed
- tap 'step-by-step guides and promis' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 28 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 26.1 ms over 5 taps
- frame rate after taps: 59.9 fps (1 of 450 frames dropped)

## Notes (system actions)
- open http://www.transdroid.org/download/

## Log (last 200 lines)
```
droid: start org.transdroid.full density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid: 1 widget provider(s) drawing their iPhone widgets
D/ProfileInstaller: Installing profile for org.transdroid.full
headless: open http://www.transdroid.org/download/
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: drawable ?activatable_background (a theme attribute the theme doesn't set)
```
