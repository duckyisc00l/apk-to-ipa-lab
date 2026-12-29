SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Search' -> the screen changed
- tap 'Show all folders content' -> the screen changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 27 views measured
- one-view relayout: 0.16 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 30.7 ms, worst 30.7 ms over 2 taps
- frame rate after taps: 59.7 fps (1 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.gallery density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
droid: 1 widget provider(s) drawing their iPhone widgets
D/ProfileInstaller: Installing profile for org.fossify.gallery
droid: focus ll{232a7d73 id 7f090566}
droid: focus ll{232a7d73 id 7f090566}
droid: focus ll{232a7d73 id 7f090566}
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
```
