SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- ContentResolver.query content://org.fossify.commons.contactsprovider

## Exploring (taps on the app's screens)
- tap 'Search' -> the screen changed
- tap 'Change view type' -> opened a dialog
- tap 'Favorites' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 84 views measured
- one-view relayout: 0.47 ms, 20 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.phone density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
droid-missing: ContentResolver.query content://org.fossify.commons.contactsprovider
D/ProfileInstaller: Installing profile for org.fossify.phone
droid: focus p.u{3f57bcad id 7f090410}
droid: focus p.u{3f57bcad id 7f090410}
droid: focus p.u{3f57bcad id 7f090410}
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
```
