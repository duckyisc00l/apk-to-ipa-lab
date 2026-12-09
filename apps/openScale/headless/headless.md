SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.os.ParcelUuid.fromString()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.health.openscale density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/openScaleLog: LogManager initialized. Logging to file: disabled.
I/DatabaseProvider: DatabaseProvider initialized with file logging = false
W/openScaleLog: LogManager already initialized. Ignoring subsequent init call.
D/OpenScaleApp: Checking for first app start. isFirstAppStart: true
I/OpenScaleApp: LogManager initialized. File logging enabled: false
I/OpenScaleApp: First app start detected. Inserting default measurement types...
I/DatabaseRepository: Found 32 new measurement types to insert.
D/UserSettingsRepository: Setting current user ID to: null
D/UserSettingsRepository: Setting first app start completed to: false
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
I/OpenScaleApp: Default measurement types inserted and first start marked as completed.
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-missing: android.os.ParcelUuid.fromString()
I/BluetoothFacade: User context updated -> none
D/ProfileInstaller: Installing profile for com.health.openscale
```
