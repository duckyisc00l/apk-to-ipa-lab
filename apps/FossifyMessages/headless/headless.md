SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## App errors (first line of each)
- droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again

## Exploring (taps on the app's screens)
- tap 'Search' -> the app closed its screen
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 24 views measured
- one-view relayout: 0.13 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 1.1 ms, worst 1.1 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.messages density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
W/RecyclerView: No adapter attached; skipping layout
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
W/RecyclerView: No adapter attached; skipping layout
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
W/RecyclerView: No adapter attached; skipping layout
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
W/RecyclerView: No adapter attached; skipping layout
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for org.fossify.messages
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
droid: focus eh{4218500f id 7f09044e}
droid: focus eh{4218500f id 7f09044e}
droid: focus eh{4218500f id 7f09044e}
```
