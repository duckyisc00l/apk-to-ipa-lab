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
- tap 'PassAndroid' -> nothing changed
- tap 'open' -> nothing changed
- tap 'Help' -> opened HelpActivity
- tap 'Open File' -> nothing changed
- tap 'Add Demo-Pass' -> nothing changed
- tap 'Create Pass' -> nothing changed
- tap 'No pass yet"' -> nothing changed
- tap 'You can search your phone for' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 54 views measured
- one-view relayout: 0.27 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 27.5 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.ligi.passandroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.ligi.passandroid
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
