# Android-lite: rLessPass

android.jar: /tmp/android-34.jar
assets: 6 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.3M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 13019 classes
ctorfix: 35 interface-method calls fixed in 15 classes
ctorfix: static initialiser taken out of 12 annotation types (0 reads of their fields redirected)
ctorfix: 4536 shared return tails copied onto their paths in 2449 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 473 with too small a max stack, 777 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 13019 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 9; switches up to MAX_VALUE made lookupswitches: 1; threads given Android's stack size: 1; native methods with no stand-in: 353
compat: 29 missing methods rewritten, 0 without helper, 8 classes absent from the rt
java resources: 73 files from the APK added to app.jar
coverage: 99.1% (77473 of 78181 framework uses), 92 missing classes, 208 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.app.slice.SliceItem (16)
- android.icu.text.RuleBasedCollator (16)
- android.location.GnssStatus (15)
- android.icu.text.DateFormat$Field (13)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.app.slice.Slice$Builder (12)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.icu.text.NumberFormat$Field (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.icu.text.DateFormat$HourCycle (10)
- android.icu.util.ULocale$Builder (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.location.GpsSatellite (8)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 95475 app methods have code the JVM cannot map
autostub: 121 classes generated (65 overrides inherited from the runtime), 199 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.inject.Provider, java.nio.file.Files)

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
- android.widget.TextView.getShowSoftInputOnFocus()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.05 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.lesspass.android density 3.0 screen 1170x2289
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
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/unknown:BridgelessReact: ReactHost{0}.onHostResume(activity)
W/unknown:BridgelessReact: ReactContext.onHostResume()
V/RNKeychainManager: warming up started at 234123397388
D/RNKeychainManager: Probe cipher storage: FacebookConceal
D/RNKeychainManager: Probe cipher storage: KeystoreAESCBC
D/RNKeychainManager: Probe cipher storage: KeystoreRSAECB

## Not covered yet: Android parts the app called while running (calls)
- android.widget.TextView.getShowSoftInputOnFocus() (1)
- android.widget.TextView.getJustificationMode() (1)
- android.view.View.setRenderEffect() (1)
