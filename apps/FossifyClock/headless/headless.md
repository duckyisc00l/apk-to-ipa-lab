SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 3 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.widget.AnalogClock.<init>

## Exploring (taps on the app's screens)
- tap '1:56:52 PM' -> nothing changed
- tap 'Tue, 22 Dec' -> nothing changed
- tap '1:56:53 PM' -> nothing changed
- tap '7:00 am' -> opened a dialog
- tap '1:56:54 PM' -> nothing changed
- tap 'Mon, Tue, Wed, Thu, Fri' -> opened a dialog
- tap '1:56:55 PM' -> nothing changed
- tap '9:00 am' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 1 in 1 s (12 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 2.4 ms, 101 views measured
- one-view relayout: 0.69 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 51.0 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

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
droid: 2 widget provider(s) drawing their iPhone widgets
droid-missing: android.widget.AnalogClock.<init>
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 40 ms
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 18 ms
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 46 ms
D/ProfileInstaller: Installing profile for org.fossify.clock
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
