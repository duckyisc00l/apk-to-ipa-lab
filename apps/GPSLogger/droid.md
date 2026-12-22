# Android-lite: GPSLogger

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.8M
dex2jar: 1 dex files -> 9871 classes
ctorfix: 2 interface-method calls fixed in 2 classes
ctorfix: 2375 shared return tails copied onto their paths in 1402 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 814 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 9871 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 17 missing methods rewritten, 2 without helper, 18 classes absent from the rt
java resources: 98 files from the APK added to app.jar
coverage: 99.7% (42497 of 42617 framework uses), 15 missing classes, 81 missing members
type limit: already in MobiVM's compiler
sootcheck: 10515 classes, 58892 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.location.GnssStatus$Callback (5)
- android.app.ApplicationExitInfo (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.location.GnssStatus (2)
- android.location.GpsStatus (2)
- android.telephony.PhoneNumberFormattingTextWatcher (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.location.GpsSatellite (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
verify: 0 of 58836 app methods have code the JVM cannot map
lx: translated and assembled on Linux (440K for both iPhone and Simulator)
autostub: 24 classes generated (22 overrides inherited from the runtime), 83 members added, 0 filled in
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
- `explore 8` -> 8 taps, 6 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- BitmapFactory.decodeResource on a non-image drawable

## Exploring (taps on the app's screens)
- tap 'Simple View' -> opened a dialog
- tap 'GPS fix status' -> nothing changed
- tap 'Open navigation drawer' -> the screen changed
- tap 'Satellites:' -> opened a menu or pop-up
- tap 'Accuracy:' -> opened a menu or pop-up
- tap 'Altitude:' -> opened a menu or pop-up
- tap 'Duration:' -> opened a menu or pop-up
- tap 'Direction:' -> opened a menu or pop-up
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 266 views measured
- one-view relayout: 0.31 ms, 141 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 7.5 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.mendhak.gpslogger density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppSettings: onCreate:-1 - SLF4J logging configured

D/AppSettings: onCreate:-1 - EventBus configured

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/GpsMainActivity: populateProfilesList:-1 - Current profile:Default Profile

D/Systems: hasUserGrantedPermission:-1 - Permission android.permission.ACCESS_COARSE_LOCATION : true

D/Systems: hasUserGrantedPermission:-1 - Permission android.permission.ACCESS_FINE_LOCATION : true

D/Systems: hasUserGrantedPermission:-1 - Permission android.permission.POST_NOTIFICATIONS : true

D/Systems: hasUserGrantedPermission:-1 - Permission android.permission.ACCESS_BACKGROUND_LOCATION : true

## Not covered yet: Android parts the app called while running (calls)
- BitmapFactory.decodeResource on a non-image drawable (2)
