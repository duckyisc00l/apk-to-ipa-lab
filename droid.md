# Android-lite: rLibreStatus

android.jar: /tmp/android-34.jar
assets: 7 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.4M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 7310 classes
ctorfix: 108 interface-method calls fixed in 48 classes
ctorfix: 13 super calls on indirect superinterfaces routed through a direct one in 13 classes
ctorfix: 555 shared return tails copied onto their paths in 446 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 483 with too small a max stack, 264 new arrays given a slot of their own
ctorfix: 3 constructors put back in 3 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 7306 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; threads given Android's stack size: 1; native methods with no stand-in: 370
compat: 20 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 57 files from the APK added to app.jar
coverage: 99.1% (35801 of 36137 framework uses), 46 missing classes, 113 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (19)
- android.media.metrics.TrackChangeEvent$Builder (16)
- android.icu.text.RuleBasedCollator (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.icu.text.DateFormat$Field (13)
- android.icu.text.NumberFormat$Field (11)
- android.icu.util.ULocale$Builder (10)
- android.media.ExifInterface (9)
- android.icu.text.NumberingSystem (7)
- android.icu.util.MeasureUnit (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.graphics.BitmapRegionDecoder (5)
- android.os.MemoryFile (5)
- android.os.SharedMemory (5)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.icu.number.UnlocalizedNumberFormatter (3)
- android.icu.text.MeasureFormat$FormatWidth (3)
- android.media.MediaDrm$KeyRequest (3)
- android.media.ThumbnailUtils (3)
- android.window.SurfaceSyncGroup (3)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 46381 app methods have code the JVM cannot map
autostub: 77 classes generated (57 overrides inherited from the runtime), 114 members added, 0 filled in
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
- full relayout: 0.1 ms, 13 views measured
- one-view relayout: 0.05 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.vaishnavmandlik.librestatus density 3.0 screen 1170x2289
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
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactContext(): Creating BridgelessReactContext
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Creating ReactInstance
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/unknown:BridgelessReact: ReactHost{0}.onHostResume(activity)
W/unknown:BridgelessReact: ReactContext.onHostResume()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Loading JS Bundle
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Calling DevSupportManagerBase.onNewReactContextCreated(reactContext)
W/unknown:BridgelessReact: ReactHost{0}.startSurface(surfaceId = 0): Execute
W/unknown:BridgelessReact: ReactContext.onHostResume()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Executing ReactInstanceEventListeners
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager

## Not covered yet: Android parts the app called while running (calls)
- android.widget.TextView.getJustificationMode() (1)
- android.view.View.setRenderEffect() (1)
