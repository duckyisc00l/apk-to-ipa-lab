# Android-lite: CPUInfo

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 26 files in the APK, 0 under names that start with a dot
own APK kept for native code: 536K
dex2jar: 1 dex files -> 4391 classes
ctorfix: 101 interface-method calls fixed in 40 classes
ctorfix: 746 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2964 shared return tails copied onto their paths in 633 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 163 with too small a max stack, 220 new arrays given a slot of their own
ctorfix: 749 constructors put back in 738 classes
app classes: 4487 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 16
compat: 18 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 103 files from the APK added to app.jar
coverage: 98.3% (10839 of 11030 framework uses), 42 missing classes, 63 missing members
type limit: already in MobiVM's compiler
sootcheck: 4924 classes, 21933 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (10)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (5)
- android.media.MediaDrm (5)
- android.service.quicksettings.TileService (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.service.quicksettings.Tile (3)
- android.text.Annotation (3)
- android.view.RoundedCorner (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.graphics.text.PositionedGlyphs (2)
- android.view.InputDevice$MotionRange (2)
- android.view.ScrollCaptureSession (2)
verify: 0 of 21933 app methods have code the JVM cannot map
lx: translated and assembled on Linux (672K for both iPhone and Simulator)
autostub: 52 classes generated (49 overrides inherited from the runtime), 64 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.microedition.khronos.opengles.GL10)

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
- ContentResolver.query content://com.google.android.gsf.gservices

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: /tmp/wide/CPUInfo/out/headless/data/app_lib/libcpuinfo-libs.so: /tmp/wide/CPUInfo/out/headless/data/app_lib/libcpuinfo-libs.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AM
- droid-crash: uncaught on main: java.lang.UnsatisfiedLinkError: 'java.lang.String com.kgurgul.cpuinfo.data.provider.CpuDataNativeProvider.getCpuName()'

## Exploring (taps on the app's screens)
- tap 'CPU' -> the screen changed
- tap 'GPU' -> the screen changed
- tap 'RAM' -> the screen changed
- tap 'Storage' -> the screen changed
- tap 'Screen' -> the screen changed
- tap 'OS' -> nothing changed
- tap 'Screen class' -> nothing changed
- tap 'Normal' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 28.5 ms, worst 42.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- GL context ES 1
- GL surface in GLSurfaceView (depth 16, stencil 0)
- GL surface released after 43 frames

## Log (last 200 lines)
```
droid: start com.kgurgul.cpuinfo density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: /tmp/wide/CPUInfo/out/headless/data/app_lib/libcpuinfo-libs.so: /tmp/wide/CPUInfo/out/headless/data/app_lib/libcpuinfo-libs.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at java.base/jdk.internal.loader.NativeLibraries.load(Native Method)
	at java.base/jdk.internal.loader.NativeLibraries$NativeLibraryImpl.open(NativeLibraries.java:388)
	at java.base/jdk.internal.loader.NativeLibraries.loadLibrary(NativeLibraries.java:232)
	at java.base/jdk.internal.loader.NativeLibraries.loadLibrary(NativeLibraries.java:174)
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2394)
	at java.base/java.lang.Runtime.load0(Runtime.java:755)
	at java.base/java.lang.System.load(System.java:1970)
	at lab.natives.Natives.load(Natives.java:22)
	at com.kgurgul.cpuinfo.CpuInfoApp.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "getprop": an iPhone app can't start other programs (2)
- ContentResolver.query content://com.google.android.gsf.gservices (1)
- Cannot run program "/system/xbin/which": an iPhone app can't start other programs (1)

## Errors the runtime caught (the app kept going)
- uncaught on main: java.lang.UnsatisfiedLinkError: 'java.lang.String com.kgurgul.cpuinfo.data.provider.CpuDataNativeProvider.getCpuName()' (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: /tmp/wide/CPUInfo/out/headless/data/app_lib/libcpuinfo-libs.so: /tmp/wide/CPUInfo/out/headless/data/app_lib/libcpuinfo-libs.so: cannot open shared (3)
