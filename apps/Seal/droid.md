# Android-lite: Seal

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6124 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 1057 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 4457 shared return tails copied onto their paths in 1553 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 283 new arrays given a slot of their own
ctorfix: 1057 constructors put back in 998 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 6274 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 83
compat: 13 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 111 files from the APK added to app.jar
coverage: 99.6% (33151 of 33295 framework uses), 22 missing classes, 87 missing members
type limit: big methods are typed with Soot's older type assigner when it can
lab: older type assigner for <com.junkfood.seal.util.VideoInfo$$serializer: java.lang.Object deserialize(androidx.appcompat.widget.AppCompatBackgroundHelper)> (1006 statements, 538 locals; newer one ran over 4000 ms)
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
- android.text.style.TtsSpan$Builder (1)
- android.text.style.TtsSpan$VerbatimBuilder (1)
- android.view.ActionMode$Callback2 (1)
- android.view.RoundedCorner (1)
- android.view.ScrollCaptureSession (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.view.translation.TranslationRequestValue (1)
- android.view.translation.TranslationResponseValue (1)
- android.view.translation.ViewTranslationResponse (1)
verify: 0 of 35728 app methods have code the JVM cannot map
lx: translated and assembled on Linux (1.6M for both iPhone and Simulator)
autostub: 37 classes generated (48 overrides inherited from the runtime), 91 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Oops! Something went wrong' -> nothing changed
- tap 'App version: 1.13.1-(F-Droid)' -> nothing changed
- tap 'Device information: Android 14' -> nothing changed
- tap 'Supported ABIs: [arm64-v8a]' -> nothing changed
- tap 'Yt-dlp version:' -> nothing changed
- tap 'com.yausername.youtubedl_andro' -> nothing changed
- tap 'at com.yausername.youtubedl_a' -> nothing changed
- tap 'at com.junkfood.seal.App$onCr' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 0.6 ms, worst 9.1 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.junkfood.seal density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MMKV: Disable checkProcessMode()
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MainActivity: handleShareIntent: Intent { act=android.intent.action.MAIN cmp=com.junkfood.seal/.MainActivity }
D/DownloadService: onUnbind: 
D/ProfileInstaller: Installing profile for com.junkfood.seal
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
