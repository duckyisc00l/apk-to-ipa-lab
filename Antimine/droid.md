# Android-lite: Antimine

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 30 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4181 classes
libGDX natives: libgdx.so (iOS libraries 1.12.1 linked in the iPhone build)
ctorfix: 3 interface-method calls fixed in 2 classes
ctorfix: 1332 shared return tails copied onto their paths in 713 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 116 new arrays given a slot of their own
ctorfix: 292 constructors put back in 283 classes
java library: 33 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 4181 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 16
compat: 16 missing methods rewritten, 0 without helper, 4 classes absent from the rt
java resources: 86 files from the APK added to app.jar
coverage: 99.8% (48361 of 48478 framework uses), 17 missing classes, 76 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4618 classes, 28497 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.app.SharedElementCallback (3)
- android.os.DropBoxManager$Entry (3)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.os.DropBoxManager (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.res.loader.ResourcesProvider (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.transition.PatternPathMotion (1)
- android.view.RoundedCorner (1)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (1)
- android.view.inspector.PropertyMapper (1)
- android.view.inspector.PropertyReader (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
verify: 0 of 28497 app methods have code the JVM cannot map
lx: translated and assembled on Linux (1.6M for both iPhone and Simulator)
autostub: 26 classes generated (26 overrides inherited from the runtime), 74 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 3 (javax.microedition.khronos.egl.EGLContext, javax.microedition.khronos.egl.EGL10, javax.microedition.khronos.egl.EGLConfig)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 1 opened a screen, dialog or menu, 1 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'NEW GAME' -> the screen changed
- tap 'PROGRESSIVE' -> opened a menu or pop-up; error: droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 35 views measured
- one-view relayout: 0.12 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 33.7 ms, worst 33.7 ms over 2 taps
- frame rate after taps: 0.0 fps (442 of 180 frames dropped)

## Notes (system actions)
- open mailto:me@lucasnlm.dev?subject=%5Bantimine%5D%20crash%20report&body=&subject=%5Bantimine%5D%20crash%20report&body=
- open mailto:me@lucasnlm.dev?subject=%5Bantimine%5D%20crash%20report&body=&subject=%5Bantimine%5D%20crash%20report&body=

## Log (last 200 lines)
```
droid: start dev.lucanlm.antimine density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 has multidex support
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/a: ACRA is enabled for dev.lucanlm.antimine, initializing...
W/AppLocalesStorageHelper: Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for dev.lucanlm.antimine
audio: pcm stream 44100 Hz, 1 ch, buffer 11025 frames
audio: pcm peak 0.0 after 3 writes
audio: pcm stream 44100 Hz, 1 ch, buffer 11025 frames
audio: pcm peak 0.0 after 3 writes
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/a: ACRA caught a UnsatisfiedLinkError for dev.lucanlm.antimine
java.lang.UnsatisfiedLinkError: no sgtatham in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:33)
	at dev.lucasnlm.antimine.sgtatham.SgTathamMines.<clinit>(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "logcat": an iPhone app can't start other programs (2)
- Cannot run program "dumpsys": an iPhone app can't start other programs (2)

## Errors the runtime caught (the app kept going)
- the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running (4)
