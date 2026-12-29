# Android-lite: GPSCockpit

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 1389 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 240 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 563 shared return tails copied onto their paths in 297 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 64 with too small a max stack, 80 new arrays given a slot of their own
ctorfix: 242 constructors put back in 216 classes
app classes: 1444 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 7 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 55 files from the APK added to app.jar
coverage: 99.6% (28886 of 28997 framework uses), 12 missing classes, 62 missing members
type limit: already in MobiVM's compiler
sootcheck: 1881 classes, 10467 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.quicksettings.TileService (13)
- android.location.GnssStatus (7)
- android.service.quicksettings.Tile (5)
- android.location.GnssStatus$Callback (3)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.res.loader.ResourcesProvider (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.location.LocationManager.addNmeaListener(Landroid/location/OnNmeaMessageListener;Landroid/os/Handler;)Z (2)
- android.location.LocationManager.registerGnssStatusCallback(Landroid/location/GnssStatus$Callback;Landroid/os/Handler;)Z (2)
- android.location.LocationManager.removeNmeaListener(Landroid/location/OnNmeaMessageListener;)V (2)
- android.location.LocationManager.unregisterGnssStatusCallback(Landroid/location/GnssStatus$Callback;)V (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
verify: 0 of 10467 app methods have code the JVM cannot map
autostub: 16 classes generated (14 overrides inherited from the runtime), 60 members added, 0 filled in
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

## Missing Android features hit
- android.location.GnssStatus$Callback.<init>
- android.location.LocationManager.registerGnssStatusCallback()
- android.location.LocationManager.addNmeaListener()
- android.location.LocationManager.unregisterGnssStatusCallback()
- android.location.LocationManager.removeNmeaListener()

## Exploring (taps on the app's screens)
- tap '--' -> opened a dialog
- tap 'Map' -> nothing changed
- tap 'Copy' -> opened a menu or pop-up
- tap '51.50073' -> nothing changed
- tap '-0.12463' -> nothing changed
- tap '8 m' -> nothing changed
- tap '00:00' -> nothing changed
- tap '0.00 km' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 74 views measured
- one-view relayout: 0.08 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 3.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- location updates started (accuracy 0 m, every 2000 ms)
- location updates stopped
- location updates started (accuracy 0 m, every 2000 ms)
- open https://maps.apple.com/?ll=51.50073,-0.12463

## Log (last 200 lines)
```
droid: start org.woheller69.gpscockpit density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
headless: location updates started (accuracy 0 m, every 2000 ms)
droid-missing: android.location.GnssStatus$Callback.<init>
droid-missing: android.location.LocationManager.registerGnssStatusCallback()
droid-missing: android.location.LocationManager.addNmeaListener()
headless: location updates stopped
droid-missing: android.location.LocationManager.unregisterGnssStatusCallback()
droid-missing: android.location.LocationManager.removeNmeaListener()
headless: location updates started (accuracy 0 m, every 2000 ms)
headless: open https://maps.apple.com/?ll=51.50073,-0.12463

## Not covered yet: Android parts the app called while running (calls)
- android.location.LocationManager.unregisterGnssStatusCallback() (2)
- android.location.LocationManager.removeNmeaListener() (2)
- android.location.LocationManager.registerGnssStatusCallback() (2)
- android.location.LocationManager.addNmeaListener() (2)
- android.location.GnssStatus$Callback.<init> (2)
