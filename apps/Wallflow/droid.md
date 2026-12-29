# Android-lite: Wallflow

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 640K
dex2jar: 2 dex files -> 7222 classes
ctorfix: 188 interface-method calls fixed in 82 classes
ctorfix: 17 super calls on indirect superinterfaces routed through a direct one in 13 classes
ctorfix: 1475 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3702 shared return tails copied onto their paths in 1444 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 232 with too small a max stack, 230 new arrays given a slot of their own
ctorfix: 1477 constructors put back in 1465 classes
app classes: 7330 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 28 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 100 files from the APK added to app.jar
coverage: 99.0% (9840 of 9936 framework uses), 18 missing classes, 37 missing members
type limit: already in MobiVM's compiler
sootcheck: 7974 classes, 34201 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (10)
- android.service.quicksettings.TileService (8)
- android.widget.Magnifier$Builder (7)
- android.graphics.BitmapRegionDecoder (5)
- android.media.MediaScannerConnection (4)
- android.service.quicksettings.Tile (4)
- android.text.Annotation (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.app.ApplicationExitInfo (2)
- android.database.AbstractWindowedCursor (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.os.NetworkOnMainThreadException (1)
- android.text.style.TtsSpan$Builder (1)
- android.text.style.TtsSpan$VerbatimBuilder (1)
- android.view.ActionMode$Callback2 (1)
- android.view.translation.TranslationRequestValue (1)
- android.view.translation.TranslationResponseValue (1)
- android.view.translation.ViewTranslationResponse (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (3)
- android.view.View.getClipToOutline()Z (2)
verify: 0 of 34201 app methods have code the JVM cannot map
lx: translated and assembled on Linux (1.4M for both iPhone and Simulator)
autostub: 27 classes generated (39 overrides inherited from the runtime), 44 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
