SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.transition.Transition.<init>
- android.transition.Visibility.<init>
- android.transition.Fade.<init>
- android.view.Window.setExitTransition()

## Exploring (taps on the app's screens)
- tap 'MORE INFORMATION' -> opened a dialog
- tap 'NEXT' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 30 views measured
- one-view relayout: 1.08 ms, 29 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.briarproject.briar.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.transition.Transition.<init>
droid-missing: android.transition.Visibility.<init>
droid-missing: android.transition.Fade.<init>
droid-missing: android.view.Window.setExitTransition()
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.briarproject.briar.android
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
