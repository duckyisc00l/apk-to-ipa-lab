# Android-lite: rMiroji

android.jar: /tmp/android-34.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 11013 classes
ctorfix: 95 interface-method calls fixed in 63 classes
ctorfix: 14 super calls on indirect superinterfaces routed through a direct one in 14 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1080 shared return tails copied onto their paths in 897 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 533 with too small a max stack, 284 new arrays given a slot of their own
ctorfix: 2 constructors put back in 2 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 11010 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; threads given Android's stack size: 1; native methods with no stand-in: 496
compat: 24 missing methods rewritten, 3 without helper, 1 classes absent from the rt
java resources: 207 files from the APK added to app.jar
coverage: 99.3% (46601 of 46908 framework uses), 42 missing classes, 94 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.EncoderProfiles$VideoProfile (17)
- android.icu.text.RuleBasedCollator (14)
- android.icu.text.DateFormat$Field (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.icu.text.NumberFormat$Field (11)
- android.media.MediaMuxer (11)
- android.icu.util.ULocale$Builder (10)
- android.media.ImageWriter (10)
- android.media.EncoderProfiles (8)
- android.graphics.BitmapRegionDecoder (7)
- android.icu.text.NumberingSystem (7)
- android.media.ExifInterface (7)
- android.os.MemoryFile (6)
- android.os.SharedMemory (5)
- android.icu.util.MeasureUnit (4)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.icu.text.MeasureFormat$FormatWidth (3)
- android.icu.util.LocaleData$MeasurementSystem (3)
- android.media.ThumbnailUtils (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.YuvImage (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 65414 app methods have code the JVM cannot map
autostub: 52 classes generated (64 overrides inherited from the runtime), 95 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (java.lang.ClassValue, javax.inject.Provider)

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
- android.icu.util.LocaleData.getMeasurementSystem()
- android.widget.TextView.getJustificationMode()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.12 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.rogeriodocarmo.miroji density 3.0 screen 1170x2289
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
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/unknown:BridgelessReact: ReactHost{0}.startSurface(surfaceId = 0): Schedule
W/unknown:BridgelessReact: ReactHost{0}.attachSurface(surfaceId = 0)
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Start
W/unknown:BridgelessReact: ReactHost{0}.getJSBundleLoader()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactContext(): Creating BridgelessReactContext
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Creating ReactInstance
W/unknown:BridgelessReact: ReactHost{0}.onHostResume(activity)
W/unknown:BridgelessReact: ReactContext.onHostResume()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Loading JS Bundle
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Calling DevSupportManagerBase.onNewReactContextCreated(reactContext)
W/unknown:BridgelessReact: ReactHost{0}.startSurface(surfaceId = 0): Execute
W/unknown:BridgelessReact: ReactContext.onHostResume()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Executing ReactInstanceEventListeners

## Not covered yet: Android parts the app called while running (calls)
- android.widget.TextView.getJustificationMode() (1)
- android.view.View.setRenderEffect() (1)
- android.icu.util.LocaleData.getMeasurementSystem() (1)
