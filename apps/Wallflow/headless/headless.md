SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.ContentResolver.getPersistedUriPermissions()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.ammar.wallflow density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-missing: android.content.ContentResolver.getPersistedUriPermissions()
I/StandaloneCoroutine: onCreate: Inserting default model
I/AutoWallpaperWorker$Com: Scheduling auto wallpaper worker for targets: [HOME, LOCKSCREEN]
I/AutoWallpaperWorker$Com: Auto wallpaper worker scheduled for targets: [HOME, LOCKSCREEN]
I/Size$Companion: Scheduling cleanup worker...
E/WM-BatteryChrgTracker: getInitialState - null intent received
D/ProfileInstaller: Installing profile for com.ammar.wallflow
```
