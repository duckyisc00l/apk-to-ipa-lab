# Android-lite: rReadMe

android.jar: /tmp/android-34.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.4M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 2953 classes
ctorfix: 37 interface-method calls fixed in 14 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 10 classes
ctorfix: 490 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 621 shared return tails copied onto their paths in 275 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 300 with too small a max stack, 140 new arrays given a slot of their own
ctorfix: 491 constructors put back in 472 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 3041 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; threads given Android's stack size: 1; native methods with no stand-in: 385
compat: 18 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 59 files from the APK added to app.jar
coverage: 99.0% (24028 of 24259 framework uses), 21 missing classes, 86 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.util.ULocale$Builder (22)
- android.icu.text.RuleBasedCollator (14)
- android.icu.text.DateFormat$Field (13)
- android.icu.text.NumberFormat$Field (11)
- android.icu.text.NumberingSystem (7)
- android.media.ExifInterface (7)
- android.os.SharedMemory (5)
- android.icu.util.MeasureUnit (4)
- android.icu.text.MeasureFormat$FormatWidth (3)
- android.media.ThumbnailUtils (3)
- android.app.ApplicationExitInfo (2)
- android.icu.lang.UCharacter (2)
- android.icu.text.Collator (2)
- android.icu.util.Measure (2)
- android.icu.util.ULocale$Category (2)
- android.media.MediaDrm (2)
- android.view.FrameMetrics (2)
- android.view.PixelCopy (2)
- android.icu.text.MeasureFormat (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 20254 app methods have code the JVM cannot map
autostub: 32 classes generated (22 overrides inherited from the runtime), 87 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 12000` -> ok
- `shot 0-start` -> saved 0-start.png
- `wait 2000` -> ok
- `wait 2000` -> ok
- `shot 1-after-scroll` -> saved 1-after-scroll.png
- `tapxy 50% 50%` -> ok
- `wait 4000` -> ok
- `shot 2-after-tap` -> saved 2-after-tap.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.view.View.setRenderEffect()
- android.widget.TextView.getJustificationMode()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.06 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.loopstring.readme density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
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

## Not covered yet: Android parts the app called while running (calls)
- android.widget.TextView.getJustificationMode() (1)
- android.view.View.setRenderEffect() (1)
