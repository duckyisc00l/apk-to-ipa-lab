# Android-lite: wTrackbook

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.3M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 2110 classes
ctorfix: 351 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 435 shared return tails copied onto their paths in 255 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 132 with too small a max stack, 100 new arrays given a slot of their own
ctorfix: 353 constructors put back in 327 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 2184 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 554
compat: 17 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 18 files from the APK added to app.jar
coverage: 99.7% (32308 of 32392 framework uses), 12 missing classes, 43 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.quicksettings.Tile (8)
- android.service.quicksettings.TileService (6)
- android.view.RoundedCorner (4)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.PictureInPictureUiState (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.media.MediaDrm (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.View.getDrawingCache()Landroid/graphics/Bitmap; (2)
- android.view.View.onGenericMotionEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.View.onTrackballEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 14698 app methods have code the JVM cannot map
autostub: 15 classes generated (34 overrides inherited from the runtime), 45 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 6 (javax.microedition.khronos.egl.EGLContext, javax.microedition.khronos.egl.EGL10, javax.microedition.khronos.egl.EGLDisplay, javax.microedition.khronos.egl.EGLConfig, javax.microedition.khronos.egl.EGLSurface, javax.microedition.khronos.opengles.GL10)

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
native frames: 85 in v30 1170x2097, 64 or more colours on screen

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Map' -> nothing changed
- tap 'Tracks' -> the screen changed
- tap 'Settings' -> the screen changed
- tap 'General' -> nothing changed
- tap 'Restrict to GPS' -> the screen changed
- tap 'Use Imperial Measurements' -> the screen changed
- tap 'App Theme' -> opened a dialog
- tap 'Current theme: Same as device' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 3 ms, 0 over 16 ms
- full relayout: 0.4 ms, 44 views measured
- one-view relayout: 0.14 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 7.3 ms, worst 100.3 ms over 8 taps
- frame rate after taps: 59.3 fps (8 of 720 frames dropped)

## Notes (system actions)
- location updates started (accuracy 0 m, every 0 ms)
- GL context ES 2
- GL surface in v30 (depth 24, stencil 8)
- location updates stopped
- location updates started (accuracy 100 m, every 0 ms)
- location updates stopped
- GL surface released after 85 frames
- location updates started (accuracy 100 m, every 0 ms)
- location updates stopped

## Log (last 200 lines)
```
droid: start org.y20k.trackbook density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/Trackbook: Trackbook application started.
I/sw: Theme: Follow System Mode activated.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/Mbgl-FontUtils: Couldn't load fonts from Typeface
java.lang.NoSuchFieldException: sSystemFontMap
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at aq.a(Unknown Source)
	at d40.a(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
