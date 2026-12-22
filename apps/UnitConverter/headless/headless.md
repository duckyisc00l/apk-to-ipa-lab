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
- tap 'Area' -> opened a dialog
- tap 'Sq Kilometre' -> the screen changed
- tap 'From' -> nothing changed
- tap 'To' -> nothing changed
- tap 'Sq Metre' -> the screen changed
- tap 'Sq Centimetre' -> the screen changed
- tap 'Hectare' -> the screen changed
- tap 'Sq Mile' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.2 ms, 130 views measured
- one-view relayout: 0.21 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 1.0 ms, worst 1.3 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.physphil.android.unitconverterultimate density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/phil: Default separator = 0
D/phil: Default separator = 0
D/phil: Default separator = 0
D/phil: Default separator = 0
D/phil: Default separator = 0
D/phil: Default separator = 0
D/phil: Default separator = 0
```
