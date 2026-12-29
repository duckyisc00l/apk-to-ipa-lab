# Android-lite: Oeffi

android.jar: /tmp/android-34.jar
assets: 4 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 2604 classes
ctorfix: 41 interface-method calls fixed in 17 classes
ctorfix: 217 shared return tails copied onto their paths in 181 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 108 with too small a max stack, 51 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 2604 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 18 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 46 files from the APK added to app.jar
coverage: 99.7% (16332 of 16380 framework uses), 5 missing classes, 14 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3041 classes, 17011 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Gallery (19)
- android.app.AppComponentFactory (6)
- android.view.RoundedCorner (3)
- android.app.PictureInPictureUiState (2)
- android.content.Intent$ShortcutIconResource (1)

## Missing methods and fields in classes the runtime has (uses)
- android.widget.LinearLayout.setBaselineAlignedChildIndex(I)V (3)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.Activity.onPictureInPictureUiStateChanged(Landroid/app/PictureInPictureUiState;)V (1)
- android.app.ActivityManager.getLauncherLargeIconSize()I (1)
- android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroid/graphics/drawable/Icon; (1)
- android.graphics.drawable.Icon.getResPackage()Ljava/lang/String; (1)
- android.graphics.drawable.Icon.getUri()Landroid/net/Uri; (1)
- android.graphics.drawable.Icon.setTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Icon; (1)
- android.os.Environment.getStorageState(Ljava/io/File;)Ljava/lang/String; (1)
- android.view.Display.getRoundedCorner(I)Landroid/view/RoundedCorner; (1)
- android.view.ViewGroup.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)
- android.view.ViewGroup.onTrackballEvent(Landroid/view/MotionEvent;)Z (1)

verify: 0 of 17011 app methods have code the JVM cannot map
autostub: 6 classes generated (23 overrides inherited from the runtime), 16 members added, 0 filled in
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
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Nearby' -> nothing changed
- tap 'Europe' -> the app closed its screen
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 45 views measured
- one-view relayout: 0.09 ms, 18 views measured

## Speed on the bench (taps)
- tap response: median 7.3 ms, worst 7.3 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)
- geocode 51.50073,-0.12463
- location updates started (accuracy 0 m, every 0 ms)
- location updates stopped
- geocode 51.50073,-0.12463
- location updates started (accuracy 0 m, every 0 ms)
- location updates stopped

## Log (last 200 lines)
```
droid: start de.schildbach.oeffi density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/Application: [main] === Starting app version 14.0.12 (140012)

I/OsmDroid: Using tile source: Mapnik
I/OsmDroid: Tile cache increased from 0 to 9
I/ConnectivityBroadcastReceiver: [main] active network is up, type: WIFI, state: CONNECTED/CONNECTED

I/OsmDroid: Using tile source: Mapnik
I/OsmDroid: Tile cache increased from 0 to 9
I/LocationHelper: [main] LocationHelper returned last known Location[gps 51.500730,-0.124630 hAcc=8.0 et=1114579410]

headless: geocode 51.50073,-0.12463
headless: location updates started (accuracy 0 m, every 0 ms)
I/GeocoderThread: [Thread-1] Geocoder took 0 ms, for 51.50073/-0.12463 returned Address[addressLines=[Westminster, London, SW1A 0AA, United Kingdom],feature=Palace of Westminster,locality=London,countryCode=GB]

I/NetworkPickerActivity: [main] cc=GB, admin=England, subAdmin=null, locality=London

headless: location updates stopped
I/LocationHelper: [main] LocationHelper took 248 ms, returned Location[gps 51.500730,-0.124630 hAcc=8.0 et=1362867592]

headless: geocode 51.50073,-0.12463

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
