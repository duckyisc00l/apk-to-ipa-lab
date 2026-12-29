SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.view.WindowManager$LayoutParams.setBlurBehindRadius()

## Exploring (taps on the app's screens)
- tap 'Navigate next' -> the screen changed
- tap 'Concept' -> nothing changed
- tap '0.2.13' -> nothing changed
- tap 'Version' -> nothing changed
- tap 'Usage' -> nothing changed
- tap 'μLauncher is designed to be' -> nothing changed
- tap 'minimal, efficient and free' -> nothing changed
- tap 'of distraction.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 23 views measured
- one-view relayout: 0.30 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 14.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.jrpie.android.launcher density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/Preferences ? -> 1: Unknown preference version, trying to restore preferences from old version.
I/Preferences ? -> 1: No old preferences found. Probably this is a fresh installation.
I/Launcher - Preferences: migration of preferences  complete (-1 -> 101).
I/Launcher - Preferences: Resetting preferences
I/Launcher - Preferences: Hiding AppInfo(packageName=de.jrpie.android.launcher, activityName=de.jrpie.android.launcher.ui.HomeActivity, user=0)
W/Launcher: using icon pack DefaultIconPack
I/Launcher: 1 apps loaded (1ms)
I/WidgetContainer: updating ui.HomeActivity
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.view.WindowManager$LayoutParams.setBlurBehindRadius()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.jrpie.android.launcher
```
