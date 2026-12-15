SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 3 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap '3:50:35 PM' -> nothing changed
- tap 'Tue, 15 Dec' -> nothing changed
- tap '3:50:36 PM' -> nothing changed
- tap '7:00 am' -> opened a dialog
- tap '3:50:37 PM' -> nothing changed
- tap 'Mon, Tue, Wed, Thu, Fri' -> opened a dialog
- tap '3:50:38 PM' -> nothing changed
- tap '9:00 am' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 1 in 1 s (12 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 2.1 ms, 101 views measured
- one-view relayout: 0.57 ms, 17 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.clock density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/EventBus: No subscribers registered for event class q5.e
D/EventBus: No subscribers registered for event class O5.g
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for org.fossify.clock
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
