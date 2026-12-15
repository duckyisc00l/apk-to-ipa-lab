SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'No User Active' -> nothing changed
- tap 'Please create a new user or se' -> nothing changed
- tap 'existing one to see and manage' -> nothing changed
- tap 'measurements.' -> nothing changed
- tap 'Add User' -> the screen changed
- tap 'Name' -> the screen changed; keyboard came up, typed text showed
- tap 'Height' -> the screen changed; keyboard came up, typed text didn't show
- tap 'CM' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.health.openscale density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/OpenScaleApp: Checking for first app start. isFirstAppStart: true
I/OpenScaleApp: First app start detected. Inserting default measurement types...
I/openScaleLog: LogManager initialized. Logging to file: disabled.
I/DatabaseProvider: DatabaseProvider initialized with file logging = false
W/openScaleLog: LogManager already initialized. Ignoring subsequent init call.
I/OpenScaleApp: LogManager initialized. File logging enabled: false
I/DatabaseRepository: Found 32 new measurement types to insert.
D/UserSettingsRepository: Setting first app start completed to: false
D/UserSettingsRepository: Setting current user ID to: null
I/OpenScaleApp: Default measurement types inserted and first start marked as completed.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/BluetoothFacade: User context updated -> none
D/ProfileInstaller: Installing profile for com.health.openscale
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x28001, action 0)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x28001, action 0)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x2002, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x2002, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x2002, action 6)
```
