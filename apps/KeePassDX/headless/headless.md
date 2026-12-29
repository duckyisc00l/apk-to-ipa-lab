SUMMARY: PASS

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

## Exploring (taps on the app's screens)
- tap 'About' -> nothing changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 25 views measured
- one-view relayout: 0.50 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 27.0 ms, worst 27.0 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)
- open https://github.com/Kunzisoft/KeePassDX/wiki/File-Manager-and-Sync

## Log (last 200 lines)
```
droid: start com.kunzisoft.keepass.libre density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/com.kunzisoft.keepass.activities.stylish.Stylish: Attaching to com.kunzisoft.keepass.libre
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED
D/com.kunzisoft.keepass.utils.MagikeyboardUtil: Setting service state: true
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/com.kunzisoft.keepass.viewmodels.DatabaseFilesViewModel: No default database to prepare
D/ProfileInstaller: Installing profile for com.kunzisoft.keepass.libre
headless: open https://github.com/Kunzisoft/KeePassDX/wiki/File-Manager-and-Sync
D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED
D/com.kunzisoft.keepass.utils.MagikeyboardUtil: Setting service state: true
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/com.kunzisoft.keepass.viewmodels.DatabaseFilesViewModel: No default database to prepare
```
