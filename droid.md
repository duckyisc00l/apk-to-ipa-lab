# Android-lite: rLessPass

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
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
coverage: 99.1% (77454 of 78162 framework uses), 92 missing classes, 208 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 13663 classes, 95475 methods read, 0 MobiVM can't read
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
lx: translated and assembled on Linux (35M for both iPhone and Simulator)
autostub: 121 classes generated (64 overrides inherited from the runtime), 199 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object fi
- droid-crash: start com.lesspass.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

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
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
W/soloader.recovery.CheckBaseApkExists: Base apk exists: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
E/SoLoader: Checking /data/app missing libraries.
E/SoLoader: Successfully recovered from /data/app disk failure.
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
E/SoLoader: Checking /data/data missing libraries.
E/SoLoader: No libraries missing from unpacking so paths while recovering /data/data failure
E/SoLoader: Reunpacking NonApk UnpackingSoSources due to com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform), retrying for specific library libreactnative.so
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
W/SoLoader: Failed to recover
droid-crash: Application.onCreate: com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at com.facebook.soloader.SoLoaderULErrorFactory.create(Unknown Source)
	at com.facebook.soloader.DirectorySoSource.loadLibraryFrom(Unknown Source)
	at com.facebook.soloader.DirectorySoSource.loadLibrary(Unknown Source)
	at com.facebook.soloader.ApplicationSoSource.loadLibrary(Unknown Source)
	at com.facebook.soloader.SoLoader.loadLibraryFromSoSource(Unknown Source)
	at com.facebook.soloader.SoLoader.doLoadLibraryBySoName(Unknown Source)
	at com.facebook.soloader.SoLoader.loadLibraryBySoNameImpl(Unknown Source)
	at com.facebook.soloader.SoLoader.loadLibraryBySoName(Unknown Source)
	at com.facebook.soloader.SoLoader.loadLibraryOnAndroid(Unknown Source)
	at com.facebook.soloader.SoLoader.loadLibrary(Unknown Source)
	at com.facebook.soloader.SoLoader.loadLibrary(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.lesspass.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop (2)
- Application.onCreate: com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to (2)
native code folders in the APK: arm64-v8a (16 files)
download sha1 2df4ce42d998aa132c30b56588788d018353a07d, sha256 387b6114c40d70201b3159bf3acbc8ecbb2837d7e124ee9bc903860d415ace3e
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: 50:A4:BB:52:6C:1D:26:08:62:BC:B4:E9:6D:46:2E:EB:04:EF:3F:D2
signer SHA256: 91:03:D2:1B:16:AC:E2:1B:40:E6:B3:60:08:A3:8C:97:5B:4E:43:A9:79:CE:C0:E0:E8:BD:56:0B:15:72:1F:C3
