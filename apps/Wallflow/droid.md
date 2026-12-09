# Android-lite: Wallflow

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 7222 classes
ctorfix: 188 interface-method calls fixed in 82 classes
ctorfix: 17 super calls on indirect superinterfaces routed through a direct one in 13 classes
ctorfix: 1475 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 232 with too small a max stack
ctorfix: 1477 constructors put back in 1465 classes
app classes: 7330 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 19 missing methods rewritten, 11 without helper, 8 classes absent from the rt
java resources: 100 files from the APK added to app.jar
coverage: 97.3% (9671 of 9938 framework uses), 30 missing classes, 118 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.DocumentsContract (15)
- android.app.WallpaperManager (11)
- android.widget.Magnifier (10)
- android.hardware.display.DisplayManager (9)
- android.service.quicksettings.TileService (8)
- android.widget.Magnifier$Builder (7)
- android.graphics.BitmapRegionDecoder (5)
- android.system.Os (5)
- android.system.OsConstants (5)
- android.app.AppOpsManager (4)
- android.content.UriPermission (4)
- android.media.MediaScannerConnection (4)
- android.security.NetworkSecurityPolicy (4)
- android.service.quicksettings.Tile (4)
- android.view.inputmethod.BaseInputConnection (4)
- android.text.Annotation (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.app.ApplicationExitInfo (2)
- android.database.AbstractWindowedCursor (2)
- android.view.inputmethod.ExtractedTextRequest (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.os.NetworkOnMainThreadException (1)
autostub: 46 classes generated (49 overrides inherited from the runtime), 121 members added

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- android.content.ContentResolver.getPersistedUriPermissions() (2)
