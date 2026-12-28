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
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 54 classes generated (63 overrides inherited from the runtime), 106 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Miroji 1.5.2 (10502), orientation portrait
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 11289 of 11654 classes (96%), 68474 of 70679 methods (96%) can run; 611 kept by name
case fix: 3096 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated appmodules c++_shared expo-modules-core fbjni gesturehandler gifimage hermes hermestooling image_processing_util_jni imagepipeline jsi native-filters native-imagetranscoder react_codegen_RNCSlider react_codegen_safeareacontext reactnative reanimated static-webp surface_util_jni worklets for MobiVM (21 archives per target)
    libc++_shared.so: code 1236 KB, data 86 KB, 4258 pointers, 2336 exports, ADRP re-aimed 2396, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libfbjni.so: code 167 KB, data 26 KB, 387 pointers, 345 exports, ADRP re-aimed 915, canary loads 0, thread pointer stubs 87, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libjsi.so: code 370 KB, data 93 KB, 910 pointers, 532 exports, ADRP re-aimed 861, canary loads 0, thread pointer stubs 199, unwind table fixes 4
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreactnative.so: code 5590 KB, data 286 KB, 17138 pointers, 6516 exports, ADRP re-aimed 15933, canary loads 0, thread pointer stubs 3325, unwind table fixes 98
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_codegen_safeareacontext.so: code 148 KB, data 27 KB, 579 pointers, 235 exports, ADRP re-aimed 347, canary loads 0, thread pointer stubs 58, unwind table fixes 3
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_codegen_RNCSlider.so: code 164 KB, data 25 KB, 494 pointers, 211 exports, ADRP re-aimed 378, canary loads 0, thread pointer stubs 96, unwind table fixes 8
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libappmodules.so: code 380 KB, data 38 KB, 1732 pointers, 790 exports, ADRP re-aimed 895, canary loads 0, thread pointer stubs 201, unwind table fixes 10
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libexpo-modules-core.so: code 1265 KB, data 57 KB, 4246 pointers, 2451 exports, ADRP re-aimed 3525, canary loads 0, thread pointer stubs 2263, unwind table fixes 10
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libgesturehandler.so: code 34 KB, data 21 KB, 91 pointers, 7 exports, ADRP re-aimed 126, canary loads 0, thread pointer stubs 4, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libgifimage.so: code 291 KB, data 40 KB, 1951 pointers, 385 exports, ADRP re-aimed 505, canary loads 0, thread pointer stubs 28, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermes.so: code 2050 KB, data 66 KB, 3476 pointers, 71 exports, ADRP re-aimed 1216, canary loads 0, thread pointer stubs 1795, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermestooling.so: code 126 KB, data 26 KB, 631 pointers, 152 exports, ADRP re-aimed 306, canary loads 0, thread pointer stubs 50, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libimage_processing_util_jni.so: code 28 KB, data 17 KB, 61 pointers, 8 exports, ADRP re-aimed 96, canary loads 0, thread pointer stubs 12, unwind table fixes 0
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 5
    libimagepipeline.so: code 5 KB, data 18 KB, 36 pointers, 1 exports, ADRP re-aimed 18, canary loads 0, thread pointer stubs 2, unwind table fixes 0
    libnative-filters.so: code 20 KB, data 17 KB, 29 pointers, 1 exports, ADRP re-aimed 37, canary loads 0, thread pointer stubs 5, unwind table fixes 0
    libnative-imagetranscoder.so: code 551 KB, data 40 KB, 1947 pointers, 297 exports, ADRP re-aimed 484, canary loads 0, thread pointer stubs 73, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libworklets.so: code 983 KB, data 53 KB, 3674 pointers, 1512 exports, ADRP re-aimed 1858, canary loads 0, thread pointer stubs 2118, unwind table fixes 5
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreanimated.so: code 1299 KB, data 70 KB, 5449 pointers, 154 exports, ADRP re-aimed 3190, canary loads 0, thread pointer stubs 2356, unwind table fixes 4
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libstatic-webp.so: code 470 KB, data 40 KB, 1887 pointers, 356 exports, ADRP re-aimed 647, canary loads 0, thread pointer stubs 55, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libsurface_util_jni.so: code 2 KB, data 4 KB, 12 pointers, 1 exports, ADRP re-aimed 10, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    imports: 304 bound (176 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2753 of 2754
Simulator build: exit 0 in 35 s
classes unchanged since the last arm64 build: 2753 of 2754
