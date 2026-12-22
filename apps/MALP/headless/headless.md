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
- tap 'Profiles' -> opened a dialog
- tap 'Open navigation drawer' -> the screen changed
- tap 'Add profile' -> the screen changed
- tap 'Edit profile' -> nothing changed
- tap 'Save profile' -> the screen changed
- tap 'New Profile' -> nothing changed
- tap ':6600' -> nothing changed
- tap 'Track No.:' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 157 views measured
- one-view relayout: 0.16 ms, 40 views measured

## Speed on the bench (taps)
- tap response: median 8.3 ms, worst 59.7 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.gateshipone.malp density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_gateshipone_malp_application_background_WidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 102 ms
droid: widget org_gateshipone_malp_application_background_WidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 16 ms
droid: widget org_gateshipone_malp_application_background_WidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 35 ms
D/ProfileInstaller: Installing profile for org.gateshipone.malp
```
