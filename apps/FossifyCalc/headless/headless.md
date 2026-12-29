SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'History' -> opened a menu or pop-up
- tap 'Unit converter' -> opened UnitConverterPickerActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 177 views measured
- one-view relayout: 0.10 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 43.8 ms, worst 43.8 ms over 2 taps
- frame rate after taps: 59.3 fps (2 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.math density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_fossify_math_helpers_MyWidgetProvider-small drawn 510x510 px, 23 place(s) to tap, in 60 ms
droid: widget org_fossify_math_helpers_MyWidgetProvider-medium drawn 1092x510 px, 23 place(s) to tap, in 37 ms
droid: widget org_fossify_math_helpers_MyWidgetProvider-large drawn 1092x1146 px, 23 place(s) to tap, in 61 ms
D/ProfileInstaller: Installing profile for org.fossify.math
droid-toast: History is empty
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
