# Android-lite: wDroidFish

android.jar: /tmp/android-34.jar
assets: 28 files in the APK, 0 under names that start with a dot
own APK kept for native code: 60M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3137 classes
ctorfix: 939 shared return tails copied onto their paths in 579 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 120 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 3137 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; threads given Android's stack size: 2; native methods with no stand-in: 7
compat: 7 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 32 files from the APK added to app.jar
coverage: 99.6% (47861 of 48045 framework uses), 18 missing classes, 102 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.telephony.mbms.ServiceInfo (3)
- android.app.LoaderManager (2)
- android.content.CursorLoader (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.os.NetworkOnMainThreadException (1)
- android.text.method.DialerKeyListener (1)
- android.view.DragAndDropPermissions (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.content.pm.ResolveInfo.specificIndex:I (4)
- android.graphics.Color.getModel()Landroid/graphics/ColorSpace$Model; (4)
verify: 0 of 24624 app methods have code the JVM cannot map
autostub: 33 classes generated (15 overrides inherited from the runtime), 99 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap '■ 2:00' -> the screen changed
- tap 'Stockfish' -> the screen changed
- tap '□ 2:00' -> the screen changed
- tap '1. White's move' -> the screen changed
- tap 'Custom Button 3' -> the screen changed
- tap 'Custom Button 2' -> the screen changed
- tap 'Player' -> the screen changed
- tap 'Computer' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 39 views measured
- one-view relayout: 0.07 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 0.2 ms, worst 3.8 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.petero.droidfish density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/SVGAndroidRenderer: Fill reference '#radialGradient4010' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient3846' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient7850' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient3846' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient7850' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient4337' not found
E/SVGAndroidRenderer: Stroke reference '#linearGradient4339' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient4341' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient4343' not found
E/SVGAndroidRenderer: Stroke reference '#linearGradient4345' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient4347' not found
E/SVGAndroidRenderer: Stroke reference '#linearGradient4349' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient4351' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient3846' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient4010' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient3846' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient4010' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient3918' not found

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files/engine/engine.exe": an iPhone app can't start other programs (1)
