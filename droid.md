# Android-lite: rMiroji

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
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
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
app classes: 11010 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; threads given Android's stack size: 1; native methods with no stand-in: 496
compat: 24 missing methods rewritten, 3 without helper, 1 classes absent from the rt
java resources: 207 files from the APK added to app.jar
coverage: 99.3% (46604 of 46927 framework uses), 44 missing classes, 105 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 11654 classes, 65414 methods read, 0 MobiVM can't read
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
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.YuvImage (2)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 65414 app methods have code the JVM cannot map
lx: translated and assembled on Linux (42M for both iPhone and Simulator)
autostub: 54 classes generated (63 overrides inherited from the runtime), 106 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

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
- droid-crash: Application.onCreate: com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible caus
- droid-crash: uncaught on main: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop
- droid-crash: uncaught on main: java.lang.NullPointerException
- droid-crash: uncaught on main (again, x2): java.lang.NullPointerException

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 6 views measured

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
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
W/soloader.recovery.CheckBaseApkExists: Base apk exists: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
E/SoLoader: Checking /data/app missing libraries.
E/SoLoader: Successfully recovered from /data/app disk failure.
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
E/SoLoader: Checking /data/data missing libraries.
E/SoLoader: No libraries missing from unpacking so paths while recovering /data/data failure
E/SoLoader: Reunpacking NonApk UnpackingSoSources due to com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform), retrying for specific library libreactnative.so
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
W/SoLoader: Failed to recover
droid-crash: Application.onCreate: com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
	at com.facebook.soloader.D.b(Unknown Source)
	at com.facebook.soloader.f.g(Unknown Source)
	at com.facebook.soloader.f.d(Unknown Source)
	at com.facebook.soloader.a.d(Unknown Source)
	at com.facebook.soloader.SoLoader.x(Unknown Source)
	at com.facebook.soloader.SoLoader.g(Unknown Source)
	at com.facebook.soloader.SoLoader.w(Unknown Source)
	at com.facebook.soloader.SoLoader.v(Unknown Source)
	at com.facebook.soloader.SoLoader.y(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- uncaught on main: java.lang.NullPointerException (2)
- uncaught on main: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop (2)
- uncaught on main (again, x2): java.lang.NullPointerException (2)
- Application.onCreate: com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-t (2)
native code folders in the APK: arm64-v8a (20 files),armeabi-v7a (20 files)
download sha1 4a707fd60ddda33c015fe2672ee75960b1ed2f82, sha256 bd23668045331a686213a609fd1277bf2c8bba4b41da9d78183931461d81d2bf
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: D7:95:63:AA:92:4F:4D:9C:3E:2D:91:B5:AE:9F:9D:FA:A3:2D:FD:4C
signer SHA256: 8F:DD:CA:3B:46:22:EF:CF:53:0B:AE:02:0C:CD:14:E3:D9:12:8F:40:D6:95:E0:BC:43:1D:6C:92:92:8F:D9:2A
