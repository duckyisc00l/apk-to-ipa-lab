SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'HeliBoard Settings' -> nothing changed
- tap 'Languages & Layouts' -> nothing changed
- tap 'English (US)' -> nothing changed
- tap 'Preferences' -> nothing changed
- tap 'Appearance' -> nothing changed
- tap 'Toolbar' -> nothing changed
- tap 'Text correction' -> nothing changed
- tap 'Secondary layouts' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 3.6 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start helium314.keyboard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/DeviceProtectedUtils: Device encrypted storage is empty, copying values from credential encrypted storage
I/FoldableUtils: foldable
W/Settings: onSharedPreferenceChanged called before loadSettings.
I/startup: Starting helium314.keyboard version 4.2 (4201) on Android 14 (SDK 34)
I/InputAttributes: InputType.TYPE_NULL is specified
I/Settings: loadSettings
I/Settings: loadSettings
D/ProfileInstaller: Installing profile for helium314.keyboard
```
