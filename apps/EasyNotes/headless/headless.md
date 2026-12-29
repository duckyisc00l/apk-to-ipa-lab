SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadius()

## Exploring (taps on the app's screens)
- tap 'No created notes.' -> nothing changed
- tap 'Search' -> nothing changed; keyboard came up, typed text showed
- tap 'No notes found.' -> nothing changed
- tap 'New Note' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 10.9 ms, worst 36.6 ms over 4 taps
- frame rate after taps: 59.7 fps (2 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.kin.easynotes density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 2 widget provider(s) drawing their iPhone widgets
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadius()
droid: widget com_kin_easynotes_widget_NotesWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 48 ms
droid: widget com_kin_easynotes_widget_NotesWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 15 ms
droid: widget com_kin_easynotes_widget_NotesWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 49 ms
droid: widget com_kin_easynotes_widget_AddNoteReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget com_kin_easynotes_widget_AddNoteReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 49 ms
droid: widget com_kin_easynotes_widget_AddNoteReceiver-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
D/ProfileInstaller: Installing profile for com.kin.easynotes
bench: keyboard up for G0.x (input type 0x8001, action 3)
bench: keyboard up for G0.x (input type 0x8001, action 3)
```
