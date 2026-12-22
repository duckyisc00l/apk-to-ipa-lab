# Android-lite: StreetComplete

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4771 files in the APK, 0 under names that start with a dot
own APK kept for native code: 40M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 9262 classes
ctorfix: 212 interface-method calls fixed in 98 classes
ctorfix: 14 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 1820 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5567 shared return tails copied onto their paths in 1068 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 190 with too small a max stack, 432 new arrays given a slot of their own
ctorfix: 1823 constructors put back in 1811 classes
app classes: 9381 (dropped 4 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 4; native methods with no stand-in: 253
compat: 32 missing methods rewritten, 2 without helper, 0 classes absent from the rt
java resources: 107 files from the APK added to app.jar
coverage: 97.8% (9129 of 9337 framework uses), 42 missing classes, 60 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 9818 classes, 42445 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (16)
- android.widget.Magnifier (10)
- android.media.MediaDrm (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.view.accessibility.AccessibilityNodeInfo$ExtraRenderingInfo$Builder (5)
- android.text.Annotation (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.graphics.RuntimeShader (3)
- android.icu.util.LocaleData$MeasurementSystem (3)
- android.view.RoundedCorner (3)
- android.view.ScrollCaptureSession (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextClassifier (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.app.ApplicationExitInfo (2)
verify: 0 of 42445 app methods have code the JVM cannot map
lx: translated and assembled on Linux (28M for both iPhone and Simulator)
autostub: 52 classes generated (42 overrides inherited from the runtime), 61 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no maplibre-native-ffi-jni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- tap 'Welcome to' -> the screen changed
- tap 'OpenStreetMap' -> nothing changed
- tap 'the free wiki world map' -> nothing changed
- tap 'Next' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 7 views measured
- one-view relayout: 0.12 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 23.4 ms, worst 35.4 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.westnordost.streetcomplete density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no maplibre-native-ffi-jni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.maplibre.nativeffi.internal.c.Jni.<clinit>(Unknown Source)
	at i01.z(Unknown Source)
	at v51.I(Unknown Source)
	at u01.w(Unknown Source)
	at bj.i(Unknown Source)
	at oi2.a(Unknown Source)
	at zr5.a(Unknown Source)
	at zr5.b(Unknown Source)
	at lf5.f(Unknown Source)
	at lf5.g(Unknown Source)
	at lf5.e(Unknown Source)
	at i4.i(Unknown Source)
	at oi2.a(Unknown Source)
	at oi2.b(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no maplibre-native-ffi-jni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
