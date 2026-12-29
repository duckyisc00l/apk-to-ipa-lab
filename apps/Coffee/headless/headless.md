SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 3 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.service.quicksettings.TileService.requestListeningState()
- system service android.app.StatusBarManager

## Exploring (taps on the app's screens)
- tap 'TOGGLE COFFEE' -> opened a menu or pop-up
- tap 'ADD TOGGLE TO HOME SCREEN' -> opened a menu or pop-up
- tap 'ADD TILE' -> nothing changed
- tap 'SETTINGS' -> opened PreferenceActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 20 views measured
- one-view relayout: 0.07 ms, 9 views measured

## Speed on the bench (taps)
- tap response: median 7.0 ms, worst 30.3 ms over 4 taps
- frame rate after taps: 59.8 fps (1 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.muellerma.coffee density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: onCreate()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MainActivity: getShortcutInfo(true)
D/MainActivity: onResume()
D/MainActivity: requestNotificationPermissionIfRequired()
D/ProfileInstaller: Installing profile for com.github.muellerma.coffee
D/ForegroundService: changeState(TOGGLE)
D/ForegroundService: onCreate()
D/ForegroundService: onStartCommand()
D/ForegroundService: Acquire wakelock with level 10
D/ForegroundService: No timeout set
D/ToggleTile: requestTileStateUpdate()
droid-missing: android.service.quicksettings.TileService.requestListeningState()
D/TimeoutTile: requestTileStateUpdate()
D/ForegroundService: getTimeoutAction()
droid-toast: Turned on
D/MainActivity: getShortcutInfo(false)
shortcut: pinned toggle-1798566670855 (shown as a quick action on the app icon)
droid-toast: Pinned to home
droid-missing: system service android.app.StatusBarManager
D/MainActivity: onPause()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MainActivity: onResume()
D/MainActivity: requestNotificationPermissionIfRequired()
```
