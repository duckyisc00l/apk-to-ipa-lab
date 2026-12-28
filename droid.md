# Android-lite: rReadMe

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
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
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
app classes: 3041 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; threads given Android's stack size: 1; native methods with no stand-in: 385
compat: 18 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 59 files from the APK added to app.jar
coverage: 99.0% (24028 of 24260 framework uses), 21 missing classes, 87 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3685 classes, 20254 methods read, 0 MobiVM can't read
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
lx: translated and assembled on Linux (32M for both iPhone and Simulator)
autostub: 32 classes generated (22 overrides inherited from the runtime), 88 members added, 0 filled in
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
- droid-crash: Application.onCreate: c31: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Pos
- droid-crash: start io.loopstring.readme.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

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
W/SoLoader: Running a recovery step for libreactnative.so due to c31: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
W/soloader.recovery.CheckBaseApkExists: Base apk exists: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
W/SoLoader: Running a recovery step for libreactnative.so due to c31: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
E/SoLoader: Checking /data/app missing libraries.
E/SoLoader: Successfully recovered from /data/app disk failure.
W/SoLoader: Running a recovery step for libreactnative.so due to c31: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
E/SoLoader: Checking /data/data missing libraries.
E/SoLoader: No libraries missing from unpacking so paths while recovering /data/data failure
E/SoLoader: Reunpacking NonApk UnpackingSoSources due to c31: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform), retrying for specific library libreactnative.so
W/SoLoader: Running a recovery step for libreactnative.so due to c31: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
W/SoLoader: Running a recovery step for libreactnative.so due to c31: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
W/SoLoader: Failed to recover
droid-crash: Application.onCreate: c31: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at ih0.i(Unknown Source)
	at ep.c(Unknown Source)
	at z6.c(Unknown Source)
	at com.facebook.soloader.SoLoader.o(Unknown Source)
	at com.facebook.soloader.SoLoader.b(Unknown Source)
	at com.facebook.soloader.SoLoader.n(Unknown Source)
	at com.facebook.soloader.SoLoader.m(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start io.loopstring.readme.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop (2)
- Application.onCreate: c31: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/b (2)
native code folders in the APK: arm64-v8a (11 files)
download sha1 a57ae6ffb0f9c6cb746a177023c1644633332871, sha256 af6befab1bcd30a7dcf2a7b5ef3d0f10e1c696740d796b2999d09ec6cc8c3a9b
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 32 classes generated (22 overrides inherited from the runtime), 88 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Read Me Offline 1.1.1 (82), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
iPhone extensions: share
reach: 22350 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated appmodules c++_shared fbjni hermestooling hermesvm imagepipeline jsi native-filters native-imagetranscoder react_codegen_safeareacontext reactnative for MobiVM (12 archives per target)
    libc++_shared.so: code 1236 KB, data 86 KB, 4258 pointers, 2336 exports, ADRP re-aimed 2396, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libfbjni.so: code 167 KB, data 26 KB, 387 pointers, 345 exports, ADRP re-aimed 915, canary loads 0, thread pointer stubs 87, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libjsi.so: code 391 KB, data 95 KB, 943 pointers, 568 exports, ADRP re-aimed 893, canary loads 0, thread pointer stubs 231, unwind table fixes 4
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreactnative.so: code 6570 KB, data 318 KB, 19094 pointers, 7585 exports, ADRP re-aimed 17622, canary loads 0, thread pointer stubs 3795, unwind table fixes 112
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_codegen_safeareacontext.so: code 141 KB, data 28 KB, 537 pointers, 216 exports, ADRP re-aimed 343, canary loads 0, thread pointer stubs 58, unwind table fixes 3
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libappmodules.so: code 173 KB, data 25 KB, 697 pointers, 283 exports, ADRP re-aimed 437, canary loads 0, thread pointer stubs 93, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermesvm.so: code 2379 KB, data 73 KB, 3707 pointers, 204 exports, ADRP re-aimed 1227, canary loads 0, thread pointer stubs 2258, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermestooling.so: code 129 KB, data 25 KB, 663 pointers, 155 exports, ADRP re-aimed 305, canary loads 0, thread pointer stubs 50, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libimagepipeline.so: code 5 KB, data 18 KB, 36 pointers, 1 exports, ADRP re-aimed 18, canary loads 0, thread pointer stubs 2, unwind table fixes 0
    libnative-filters.so: code 253 KB, data 35 KB, 1707 pointers, 298 exports, ADRP re-aimed 421, canary loads 0, thread pointer stubs 5, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libnative-imagetranscoder.so: code 551 KB, data 40 KB, 1947 pointers, 297 exports, ADRP re-aimed 484, canary loads 0, thread pointer stubs 73, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    imports: 292 bound (164 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2662 of 2732
Simulator build: exit 0 in 41 s
appex: swiftc failed: <unknown>:0: error: unable to load standard library for target 'x86_64-apple-ios14.0-simulator'

classes unchanged since the last arm64 build: 2662 of 2732
