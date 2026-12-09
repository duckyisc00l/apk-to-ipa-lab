SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.2 ms, 21 views measured
- one-view relayout: 1.28 ms, 19 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.gotify density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/GotifyApplication: GotifyApplication: onCreate
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/InitializationActivity: Entering InitializationActivity
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/LoginActivity: Entering LoginActivity
D/ProfileInstaller: Installing profile for com.github.gotify
```
