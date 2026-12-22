SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- bindService com.android.launcher3.WINDOW_OVERLAY com.google.android.googlequicksearchbox
- ContentResolver.openInputStream content://com.android.calendar

## Exploring (taps on the app's screens)
- tap 'December22' -> nothing changed
- tap 'TUESDAY, 2026' -> nothing changed
- tap 'Apps list' -> the screen changed
- tap 'Search Apps' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 39 views measured
- one-view relayout: 0.10 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 5.2 ms, worst 13.5 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)
- openUrl content://com.android.calendar/time/1797947933255
- openUrl content://com.android.calendar/time/1797947933777

## Log (last 200 lines)
```
droid: start ch.deletescape.lawnchair density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/Launcher: LauncherAppState inited
V/LauncherClient: version: 1
droid-missing: bindService com.android.launcher3.WINDOW_OVERLAY com.google.android.googlequicksearchbox
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
V/GridSizeMigrationTask: Workspace migration completed in 7
D/Launcher.Model: loadWorkspace: loading default favorites
D/LauncherProvider: loading default workspace
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.CALL_BUTTON }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.MAIN }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.media.action.STILL_IMAGE_CAMERA }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.CAMERA_BUTTON }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.MAIN }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.MAIN }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.MAIN }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.MAIN }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.MAIN }
V/GridSizeMigrationTask: Workspace migration completed in 4
I/Launcher.Model: not binding apps: no Launcher activity
D/Launcher.Model: loadWorkspace: loading default favorites
droid-missing: ContentResolver.openInputStream content://com.android.calendar
links: can't read content://com.android.calendar/time/1797947933255: java.io.FileNotFoundException: No content provider: content://com.android.calendar/time/1797947933255
headless: open content://com.android.calendar/time/1797947933255
links: can't read content://com.android.calendar/time/1797947933777: java.io.FileNotFoundException: No content provider: content://com.android.calendar/time/1797947933777
headless: open content://com.android.calendar/time/1797947933777
```
