SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'LOGS' -> opened LogsActivity
- tap 'CHECK URL' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 21 views measured
- one-view relayout: 0.95 ms, 19 views measured

## Speed on the bench (taps)
- tap response: median 66.9 ms, worst 66.9 ms over 2 taps
- frame rate after taps: 59.0 fps (3 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.gotify density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/GotifyApplication: GotifyApplication: onCreate
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/InitializationActivity: Entering InitializationActivity
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/LoginActivity: Entering LoginActivity
D/ProfileInstaller: Installing profile for com.github.gotify
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/LogsActivity: Entering LogsActivity
```
