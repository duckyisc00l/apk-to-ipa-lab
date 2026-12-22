# Android-lite: Seal

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 6124 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 1057 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 4457 shared return tails copied onto their paths in 1553 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 283 new arrays given a slot of their own
ctorfix: 1057 constructors put back in 998 classes
app classes: 6274 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 83
compat: 13 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 111 files from the APK added to app.jar
coverage: 99.6% (33146 of 33295 framework uses), 23 missing classes, 91 missing members
type limit: already in MobiVM's compiler
sootcheck: 6918 classes, 35728 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (10)
- android.widget.Magnifier$Builder (7)
- android.text.Annotation (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.media.MediaScannerConnection (2)
- android.view.ScrollCaptureTarget (2)
- android.app.AppComponentFactory (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.os.NetworkOnMainThreadException (1)
- android.text.method.MetaKeyKeyListener (1)
- android.text.style.TtsSpan$Builder (1)
- android.text.style.TtsSpan$VerbatimBuilder (1)
- android.view.ActionMode$Callback2 (1)
- android.view.RoundedCorner (1)
- android.view.ScrollCaptureSession (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.view.translation.TranslationRequestValue (1)
- android.view.translation.TranslationResponseValue (1)
verify: 0 of 35728 app methods have code the JVM cannot map
autostub: 39 classes generated (46 overrides inherited from the runtime), 95 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no mmkv in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start com.junkfood.seal.MainActivity: java.lang.RuntimeException: java.lang.reflect.InvocationTargetException
- droid-crash: layout: java.lang.reflect.InvocationTargetException
- droid-crash: layout (again, x2): java.lang.reflect.InvocationTargetException
- droid-crash: layout (again, x3): java.lang.reflect.InvocationTargetException

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 7 views measured
- one-view relayout: 0.43 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.junkfood.seal density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MMKV: Disable checkProcessMode()
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no mmkv in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.tencent.mmkv.MMKV.initialize(Unknown Source)
	at com.junkfood.seal.App.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start com.junkfood.seal.MainActivity: java.lang.RuntimeException: java.lang.reflect.InvocationTargetException
	at lab.droid.Droid.rethrow(Droid.java:189)
	at lab.droid.Droid$11.run(Droid.java:212)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.reflect.InvocationTargetException
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.junkfood.seal.MainActivity: java.lang.RuntimeException: java.lang.reflect.InvocationTargetException (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no mmkv in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
- layout: java.lang.reflect.InvocationTargetException (2)
- layout (again, x3): java.lang.reflect.InvocationTargetException (2)
- layout (again, x2): java.lang.reflect.InvocationTargetException (2)
