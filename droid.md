# Android-lite: rHorus

android.jar: /tmp/android-34.jar
assets: 12 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 2784 classes
ctorfix: 36 interface-method calls fixed in 13 classes
ctorfix: 9 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 466 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 448 shared return tails copied onto their paths in 248 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 272 with too small a max stack, 151 new arrays given a slot of their own
ctorfix: 467 constructors put back in 446 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 2860 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; threads given Android's stack size: 1; native methods with no stand-in: 428
compat: 26 missing methods rewritten, 2 without helper, 1 classes absent from the rt
java resources: 58 files from the APK added to app.jar
coverage: 99.0% (25282 of 25533 framework uses), 25 missing classes, 87 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.util.ULocale$Builder (22)
- android.icu.text.RuleBasedCollator (14)
- android.icu.text.DateFormat$Field (13)
- android.icu.text.NumberFormat$Field (11)
- android.media.ExifInterface (9)
- android.icu.text.NumberingSystem (7)
- android.os.SharedMemory (5)
- android.widget.Magnifier$Builder (5)
- android.icu.util.MeasureUnit (4)
- android.media.MediaDrm (4)
- android.icu.text.MeasureFormat$FormatWidth (3)
- android.media.ThumbnailUtils (3)
- android.widget.Magnifier (3)
- android.icu.lang.UCharacter (2)
- android.icu.text.Collator (2)
- android.icu.util.Measure (2)
- android.icu.util.ULocale$Category (2)
- android.net.DnsResolver (2)
- android.view.FrameMetrics (2)
- android.view.PixelCopy (2)
- android.icu.text.MeasureFormat (1)
- android.media.MediaScannerConnection (1)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 20113 app methods have code the JVM cannot map
autostub: 36 classes generated (18 overrides inherited from the runtime), 88 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> ok
- `wait 5000` -> ok
- `shot 02-after-tap` -> saved 02-after-tap.png
- `wait 10000` -> ok
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## App errors (first line of each)
- droid-crash: doFrame: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local3>" is null

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.11 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.scariflabs.horus density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/SoLoader: Initializing SoLoader: 0
W/SoLoader: Recording new base apk path: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
Previously recorded 0 base apk paths.
I/SoLoader: Preparing SO source: DirectorySoSource[root = /vendor/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectApkSoSource[root = [/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk!/lib/arm64-v8a]]
I/SoLoader: Preparing SO source: ApplicationSoSource[DirectorySoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle flags = 0]]
I/SoLoader: init finish: 4 SO sources prepared
W/SoLoader: SoLoader initialized: 8
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
W/unknown:BridgelessReact: ReactHost{0}.startSurface(surfaceId = 0): Schedule
W/unknown:BridgelessReact: ReactHost{0}.attachSurface(surfaceId = 0)
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Start
W/unknown:BridgelessReact: ReactHost{0}.getJSBundleLoader()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Creating BridgelessReactContext
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Creating ReactInstance
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/unknown:BridgelessReact: ReactHost{0}.onHostResume(activity)
W/unknown:BridgelessReact: ReactHost{0}.ReactContext.onHostResume()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Loading JS Bundle
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): DevSupportManager.onNewReactContextCreated()
W/unknown:BridgelessReact: ReactHost{0}.startSurface(surfaceId = 0): Execute
W/unknown:BridgelessReact: ReactHost{0}.ReactContext.onHostResume()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Executing ReactInstanceEventListeners
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.scariflabs.horus.terminal.TerminalCanvasViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class t50

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- doFrame: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local3>" is null (2)
