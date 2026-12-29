SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to OSMTracker for Android™ 👋' -> nothing changed
- tap 'graphics' -> nothing changed
- tap 'Happy tracking 🗺 😎' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'DONE' -> the app closed its screen
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 26 views measured
- one-view relayout: 0.32 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.6 ms, worst 6.5 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.osmtracker density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
V/TrackContentProvider: query(), uri=content://net.osmtracker.provider/track
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/Log: AppIntroBaseFragm: Slide Welcome to OSMTracker for Android™ 👋 has been selected.
D/ProfileInstaller: Installing profile for net.osmtracker
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBaseFragm: Slide Welcome to OSMTracker for Android™ 👋 has been deselected.
D/Log: AppIntroBaseFragm: Slide Happy tracking 🗺 😎 has been selected.
D/Log: AppIntroBase: Change request will be allowed.
V/TrackContentProvider: query(), uri=content://net.osmtracker.provider/track
```
