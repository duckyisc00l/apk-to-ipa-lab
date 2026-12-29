# Android-lite: wBreezyWeather

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
Detail Error Information in File ./classes-error.zip
dex2jar: 1 dex files -> 8822 classes
ctorfix: 274 interface-method calls fixed in 145 classes
ctorfix: 1178 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3046 shared return tails copied onto their paths in 1015 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 183 with too small a max stack, 451 new arrays given a slot of their own
ctorfix: 1182 constructors put back in 1152 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 8943 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 73
compat: 23 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 15 files from the APK added to app.jar
coverage: 99.3% (50870 of 51224 framework uses), 60 missing classes, 82 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.util.MeasureUnit (54)
- android.icu.text.DateTimePatternGenerator (10)
- android.service.wallpaper.WallpaperService$Engine (10)
- android.widget.Magnifier (10)
- android.icu.number.LocalizedNumberFormatter (8)
- android.icu.text.MeasureFormat (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.icu.util.Measure (6)
- android.service.quicksettings.TileService (6)
- android.app.RemoteAction (5)
- android.icu.util.ULocale$Builder (5)
- android.media.MediaDrm (5)
- android.text.BidiFormatter (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.service.quicksettings.Tile (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.icu.number.NumberFormatter$UnitWidth (3)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 49960 app methods have code the JVM cannot map
autostub: 79 classes generated (86 overrides inherited from the runtime), 84 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.icu.number.NumberFormatter.with()
- android.media.ThumbnailUtils.extractThumbnail()

## App errors (first line of each)
- droid-crash: uncaught on DefaultDispatcher-worker-4: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null
- droid-crash: uncaught on DefaultDispatcher-worker-6: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null
- droid-crash: uncaught on DefaultDispatcher-worker-8: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null
- droid-crash: uncaught on DefaultDispatcher-worker-7: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null

## Exploring (taps on the app's screens)
- tap 'Add a new location' -> opened a dialog
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{5b275174 id 7f0a019f} is not attached to a window

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 29 views measured
- one-view relayout: 0.09 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 71.1 ms, worst 71.1 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.breezyweather density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: 13 widget provider(s) drawing their iPhone widgets
droid-missing: android.icu.number.NumberFormatter.with()
droid-missing: android.media.ThumbnailUtils.extractThumbnail()
droid-crash: uncaught on DefaultDispatcher-worker-4: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null
	at t4.h(Unknown Source)
	at cw5.a(Unknown Source)
	at ud5.o(Unknown Source)
	at a81.c0(Unknown Source)
	at a81.f0(Unknown Source)
	at tp6.invokeSuspend(Unknown Source)
	at uw.resumeWith(Unknown Source)
	at tk1.run(Unknown Source)
	at j6.run(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.media.ThumbnailUtils.extractThumbnail() (2)
- android.icu.number.NumberFormatter.with() (2)

## Errors the runtime caught (the app kept going)
- uncaught on DefaultDispatcher-worker-6: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.Numb (3)
- uncaught on DefaultDispatcher-worker-4: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.Numb (3)
- uncaught on DefaultDispatcher-worker-8: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.Numb (2)
- uncaught on DefaultDispatcher-worker-7: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.Numb (2)
- layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{5b275174 id 7f0a019f} is not attached to a window (2)
- uncaught on DefaultDispatcher-worker-8: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumb (1)
