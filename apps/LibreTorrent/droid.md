# Android-lite: LibreTorrent

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.1M
dex2jar: 2 dex files -> 4634 classes
ctorfix: 56 interface-method calls fixed in 28 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 8 classes
ctorfix: 709 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1164 shared return tails copied onto their paths in 450 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 296 with too small a max stack, 243 new arrays given a slot of their own
ctorfix: 711 constructors put back in 662 classes
app classes: 4746 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 3665
compat: 38 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 112 files from the APK added to app.jar
coverage: 99.8% (50720 of 50822 framework uses), 13 missing classes, 53 missing members
type limit: already in MobiVM's compiler
sootcheck: 5183 classes, 29638 methods read, 1 MobiVM can't read (first: org.acra.builder.ReportBuilder void build(org.acra.builder.ReportExecutor): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.app.ActivityManager$RunningServiceInfo doesn't have field pid : int; failed to resolve in superclasses and interfacesLooking in android.app.ActivityManager$RunningServiceInfo which has fields []
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.RoundedCorner (9)
- android.media.MediaDrm (5)
- android.os.DropBoxManager$Entry (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.app.PictureInPictureUiState (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.os.DropBoxManager (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (6)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.app.ActivityManager$RunningServiceInfo.service:Landroid/content/ComponentName; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 29638 app methods have code the JVM cannot map
lx: translated and assembled on Linux (39M for both iPhone and Simulator)
autostub: 18 classes generated (37 overrides inherited from the runtime), 51 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'No torrents' -> opened a dialog
- tap 'Add torrent' -> opened a menu or pop-up
- tap 'Pause all' -> nothing changed
- tap 'Resume all' -> nothing changed
- tap 'Select or add a torrent' -> nothing changed
- tap 'Torrents' -> nothing changed
- tap 'RSS' -> the screen changed
- tap 'Refresh' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 164 views measured
- one-view relayout: 0.22 ms, 31 views measured

## Speed on the bench (taps)
- tap response: median 1.1 ms, worst 43.7 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)
- notify Session error: Error: Operation not supported, code 95

## Log (last 200 lines)
```
droid: start org.proninyaroslav.libretorrent density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for org.proninyaroslav.libretorrent, initializing...
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
