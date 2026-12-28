# Android-lite: rWakeLan

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.3M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5728 classes
ctorfix: 50 interface-method calls fixed in 30 classes
ctorfix: 17 super calls on indirect superinterfaces routed through a direct one in 17 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 459 shared return tails copied onto their paths in 368 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 342 with too small a max stack, 145 new arrays given a slot of their own
ctorfix: 2 constructors put back in 2 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
app classes: 5724 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; threads given Android's stack size: 1; native methods with no stand-in: 352
compat: 16 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 65 files from the APK added to app.jar
coverage: 99.5% (42410 of 42640 framework uses), 24 missing classes, 101 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 6368 classes, 38539 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.text.RuleBasedCollator (14)
- android.icu.text.DateFormat$Field (13)
- android.icu.text.NumberFormat$Field (11)
- android.icu.util.ULocale$Builder (10)
- android.icu.text.NumberingSystem (7)
- android.media.ExifInterface (7)
- android.graphics.BitmapRegionDecoder (5)
- android.os.MemoryFile (5)
- android.os.SharedMemory (5)
- android.icu.util.MeasureUnit (4)
- android.icu.text.MeasureFormat$FormatWidth (3)
- android.media.ThumbnailUtils (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.icu.lang.UCharacter (2)
- android.icu.text.Collator (2)
- android.icu.util.Measure (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.icu.text.MeasureFormat (1)
- android.icu.util.ULocale$Category (1)
- android.media.MediaScannerConnection (1)
- android.view.RoundedCorner (1)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 38539 app methods have code the JVM cannot map
lx: translated and assembled on Linux (31M for both iPhone and Simulator)
autostub: 34 classes generated (45 overrides inherited from the runtime), 102 members added, 0 filled in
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
- droid-crash: Application.onCreate: com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such fi
- droid-crash: start com.awakeonlanmobile.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.awakeonlanmobile density 3.0 screen 1170x2289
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
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
W/soloader.recovery.CheckBaseApkExists: Base apk exists: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
E/SoLoader: Checking /data/app missing libraries.
E/SoLoader: Successfully recovered from /data/app disk failure.
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
E/SoLoader: Checking /data/data missing libraries.
E/SoLoader: No libraries missing from unpacking so paths while recovering /data/data failure
E/SoLoader: Reunpacking NonApk UnpackingSoSources due to com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform), retrying for specific library libreactnative.so
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
W/SoLoader: Failed to recover
droid-crash: Application.onCreate: com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at com.facebook.soloader.D.b(Unknown Source)
	at com.facebook.soloader.f.g(Unknown Source)
	at com.facebook.soloader.f.d(Unknown Source)
	at com.facebook.soloader.a.d(Unknown Source)
	at com.facebook.soloader.SoLoader.x(Unknown Source)
	at com.facebook.soloader.SoLoader.g(Unknown Source)
	at com.facebook.soloader.SoLoader.w(Unknown Source)
	at com.facebook.soloader.SoLoader.v(Unknown Source)
	at com.facebook.soloader.SoLoader.y(Unknown Source)
	at com.facebook.soloader.SoLoader.u(Unknown Source)
	at com.facebook.soloader.SoLoader.t(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.awakeonlanmobile.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop (2)
- Application.onCreate: com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-t (2)
native code folders in the APK: arm64-v8a (13 files)
download sha1 617e5f97b52bbbdd80e15709fd5f6df7abe09c8b, sha256 a5539c04a357c7ca0f669584b215a2156d698d157e421c965d918314d6f8e7be
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 34 classes generated (45 overrides inherited from the runtime), 102 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: AwakeOnLANMobile 1.0.2 (10000202), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 41833 methods, under 60000: every class is kept
case fix: 1126 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated appmodules c++_shared fbjni hermes hermestooling imagepipeline jsi native-filters native-imagetranscoder react_codegen_rnscreens react_codegen_safeareacontext reactnative rnscreens for MobiVM (14 archives per target)
    libc++_shared.so: code 1236 KB, data 86 KB, 4258 pointers, 2336 exports, ADRP re-aimed 2396, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libfbjni.so: code 167 KB, data 26 KB, 387 pointers, 345 exports, ADRP re-aimed 915, canary loads 0, thread pointer stubs 87, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libjsi.so: code 361 KB, data 92 KB, 883 pointers, 527 exports, ADRP re-aimed 835, canary loads 0, thread pointer stubs 197, unwind table fixes 4
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreactnative.so: code 5556 KB, data 258 KB, 17527 pointers, 6417 exports, ADRP re-aimed 15604, canary loads 0, thread pointer stubs 3280, unwind table fixes 113
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_codegen_safeareacontext.so: code 160 KB, data 25 KB, 665 pointers, 277 exports, ADRP re-aimed 378, canary loads 0, thread pointer stubs 61, unwind table fixes 3
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_codegen_rnscreens.so: code 525 KB, data 42 KB, 2523 pointers, 1041 exports, ADRP re-aimed 1084, canary loads 0, thread pointer stubs 308, unwind table fixes 23
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libappmodules.so: code 652 KB, data 49 KB, 3382 pointers, 1545 exports, ADRP re-aimed 1508, canary loads 0, thread pointer stubs 275, unwind table fixes 3
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermes.so: code 2044 KB, data 63 KB, 3395 pointers, 81 exports, ADRP re-aimed 1209, canary loads 0, thread pointer stubs 1794, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermestooling.so: code 124 KB, data 23 KB, 619 pointers, 146 exports, ADRP re-aimed 294, canary loads 0, thread pointer stubs 47, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libimagepipeline.so: code 5 KB, data 18 KB, 36 pointers, 1 exports, ADRP re-aimed 18, canary loads 0, thread pointer stubs 2, unwind table fixes 0
    libnative-filters.so: code 20 KB, data 17 KB, 29 pointers, 1 exports, ADRP re-aimed 37, canary loads 0, thread pointer stubs 5, unwind table fixes 0
    libnative-imagetranscoder.so: code 551 KB, data 40 KB, 1947 pointers, 297 exports, ADRP re-aimed 484, canary loads 0, thread pointer stubs 73, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    librnscreens.so: code 87 KB, data 25 KB, 373 pointers, 129 exports, ADRP re-aimed 291, canary loads 0, thread pointer stubs 39, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    imports: 300 bound (172 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2666 of 2734
Simulator build: exit 0 in 48 s
classes unchanged since the last arm64 build: 2666 of 2734
