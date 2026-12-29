SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 8 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Search' -> opened a dialog
- tap '00:00' -> opened a dialog
- tap 'Previous' -> opened a dialog
- tap 'Play / Pause' -> opened a dialog
- tap 'Next' -> opened a dialog
- tap 'The recycle bin is empty' -> opened a dialog
- tap 'Player' -> opened a dialog
- tap 'Recycle bin' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 102 views measured
- one-view relayout: 0.13 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 0.2 ms, worst 2.4 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.voicerecorder density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_fossify_voicerecorder_helpers_MyWidgetRecordDisplayProvider-small drawn 510x510 px, 1 place(s) to tap, in 44 ms
droid: widget org_fossify_voicerecorder_helpers_MyWidgetRecordDisplayProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 32 ms
droid: widget org_fossify_voicerecorder_helpers_MyWidgetRecordDisplayProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 53 ms
D/ProfileInstaller: Installing profile for org.fossify.voicerecorder
droid: focus dh{2141a12 id 7f090375}
droid: focus dh{2141a12 id 7f090375}
droid: focus dh{2141a12 id 7f090375}
```
