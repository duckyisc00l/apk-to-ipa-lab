# Android-lite: StreetComplete

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 4762 files in the APK, 0 under names that start with a dot
own APK kept for native code: 40M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 11447 classes
ctorfix: 1233 interface-method calls fixed in 287 classes
ctorfix: 359 super calls on indirect superinterfaces routed through a direct one in 83 classes
ctorfix: 1376 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 374 with too small a max stack
ctorfix: 1379 constructors put back in 1358 classes
app classes: 11579 (dropped 4 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 6; native methods with no stand-in: 1128
compat: 34 missing methods rewritten, 2 without helper, 1 classes absent from the rt
java resources: 150 files from the APK added to app.jar
coverage: 98.5% (14950 of 15185 framework uses), 45 missing classes, 72 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (16)
- android.widget.Magnifier (10)
- android.media.MediaDrm (9)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.text.Annotation (4)
- android.text.PrecomputedText$Params (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.graphics.RuntimeShader (3)
- android.icu.util.LocaleData$MeasurementSystem (3)
- android.view.RoundedCorner (3)
- android.view.ScrollCaptureSession (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 75447 app methods have code the JVM cannot map
autostub: 61 classes generated (60 overrides inherited from the runtime), 73 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no jniMaplibreNativeC in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- tap 'Welcome to' -> the screen changed
- tap 'OpenStreetMap' -> nothing changed
- tap 'the free wiki world map' -> nothing changed
- tap 'Next' -> the screen changed
- tap 'StreetComplete makes it easy t' -> nothing changed
- tap 'OpenStreetMap.' -> nothing changed
- tap 'It automatically looks for mis' -> nothing changed
- tap 'vicinity: bicycle lanes, house' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.10 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.westnordost.streetcomplete density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no jniMaplibreNativeC in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.bytedeco.javacpp.Loader.loadLibrary(Unknown Source)
	at org.bytedeco.javacpp.Loader.load(Unknown Source)
	at org.bytedeco.javacpp.Loader.load(Unknown Source)
	at org.bytedeco.javacpp.Loader.load(Unknown Source)
	at org.maplibre.nativeffi.internal.javacpp.MaplibreNativeC.<clinit>(Unknown Source)
	at org.maplibre.nativeffi.NativeAccess.ensureLoaded(Unknown Source)
	at org.maplibre.compose.map.MapRuntimeKt.createMapRuntime$default(Unknown Source)
	at de.westnordost.streetcomplete.AndroidModuleKt.androidModule$lambda$0$13(Unknown Source)
	at de.westnordost.streetcomplete.AndroidModuleKt.$r8$lambda$l7ozxnd9FgaGDW1TZ_4XkOiYs04(Unknown Source)
	at com.charleskorn.kaml.YamlMap$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.koin.core.instance.InstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.get(Unknown Source)
	at org.koin.core.scope.Scope.resolveFromContext(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no jniMaplibreNativeC in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
