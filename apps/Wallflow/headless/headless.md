SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'wallhaven.cc' -> the screen changed
- tap 'Popular tags:' -> nothing changed
- tap '#nature' -> the screen changed
- tap 'Home' -> the screen changed
- tap 'Search filters' -> opened a menu or pop-up
- tap 'Collections' -> the screen changed
- tap 'Local' -> the screen changed
- tap 'More' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 21.3 ms, worst 84.9 ms over 8 taps
- frame rate after taps: 59.3 fps (8 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.ammar.wallflow density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
I/StandaloneCoroutine: onCreate: Inserting default model
I/Size$Companion: Scheduling cleanup worker...
I/AutoWallpaperWorker$Com: Scheduling auto wallpaper worker for targets: [HOME, LOCKSCREEN]
I/AutoWallpaperWorker$Com: Auto wallpaper worker scheduled for targets: [HOME, LOCKSCREEN]
D/ProfileInstaller: Installing profile for com.ammar.wallflow
```
