SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Search' -> the screen changed
- tap 'Create a new note' -> opened a dialog
- tap 'Previous' -> nothing changed
- tap 'Next' -> nothing changed
- tap 'Insert text here' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 22 views measured
- one-view relayout: 0.15 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 65.4 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.notes density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus org.fossify.commons.views.MyEditText{20c0a64d id 7f0903b7}
droid: focus org.fossify.commons.views.MyEditText{20c0a64d id 7f0903b7}
droid: 1 widget provider(s) drawing their iPhone widgets
D/ProfileInstaller: Installing profile for org.fossify.notes
droid: focus org.fossify.commons.views.MyEditText{4c1f22f3 id 7f09030e}
droid: focus org.fossify.commons.views.MyEditText{4c1f22f3 id 7f09030e}
droid: focus org.fossify.commons.views.MyEditText{20c0a64d id 7f0903b7}
droid: focus org.fossify.commons.views.MyEditText{4c1f22f3 id 7f09030e}
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus com.google.android.material.textfield.TextInputEditText{149dd36b id 7f090204}
```
