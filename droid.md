# Android-lite: rLibreStatus

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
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
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
app classes: 7306 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; threads given Android's stack size: 1; native methods with no stand-in: 370
compat: 20 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 57 files from the APK added to app.jar
coverage: 99.1% (35801 of 36137 framework uses), 46 missing classes, 113 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 7950 classes, 46381 methods read, 0 MobiVM can't read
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
lx: translated and assembled on Linux (29M for both iPhone and Simulator)
autostub: 77 classes generated (56 overrides inherited from the runtime), 114 members added, 0 filled in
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
- droid-crash: start com.vaishnavmandlik.librestatus.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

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
	at com.facebook.soloader.SoLoader.w(Unknown Source)
	at com.facebook.soloader.SoLoader.g(Unknown Source)
	at com.facebook.soloader.SoLoader.v(Unknown Source)
	at com.facebook.soloader.SoLoader.u(Unknown Source)
	at com.facebook.soloader.SoLoader.x(Unknown Source)
	at com.facebook.soloader.SoLoader.t(Unknown Source)
	at com.facebook.soloader.SoLoader.s(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.vaishnavmandlik.librestatus.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop (2)
- Application.onCreate: com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-t (2)
native code folders in the APK: arm64-v8a (11 files)
download sha1 e1c56325a12b91978f1d19a6ed852a7c1d80b3c3, sha256 74da459c5a5388c80c93b351a5a9f3dca9dee69387b16505351ac17100f6865f
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: AA:09:4F:AD:69:7D:62:A3:34:6A:3D:CF:8D:CA:15:35:21:93:E4:5F
signer SHA256: 41:84:20:1F:01:43:BB:6F:26:8E:40:3B:31:43:FD:89:8B:87:8C:B1:2F:E2:5D:27:35:C1:AD:94:23:77:B9:74
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 77 classes generated (56 overrides inherited from the runtime), 114 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: LibreStatus 1.0.1 (22), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 50476 methods, under 60000: every class is kept
case fix: 1843 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated appmodules c++_shared fbjni hermestooling hermesvm imagepipeline jsi native-filters native-imagetranscoder react_codegen_safeareacontext reactnative for MobiVM (12 archives per target)
    libc++_shared.so: code 1236 KB, data 86 KB, 4258 pointers, 2336 exports, ADRP re-aimed 2396, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libfbjni.so: code 167 KB, data 26 KB, 387 pointers, 345 exports, ADRP re-aimed 915, canary loads 0, thread pointer stubs 87, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libjsi.so: code 375 KB, data 94 KB, 916 pointers, 538 exports, ADRP re-aimed 869, canary loads 0, thread pointer stubs 205, unwind table fixes 4
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreactnative.so: code 5781 KB, data 295 KB, 17851 pointers, 6742 exports, ADRP re-aimed 16471, canary loads 0, thread pointer stubs 3457, unwind table fixes 100
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_codegen_safeareacontext.so: code 148 KB, data 27 KB, 579 pointers, 235 exports, ADRP re-aimed 347, canary loads 0, thread pointer stubs 58, unwind table fixes 3
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libappmodules.so: code 234 KB, data 29 KB, 986 pointers, 398 exports, ADRP re-aimed 626, canary loads 0, thread pointer stubs 155, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermesvm.so: code 2054 KB, data 65 KB, 3497 pointers, 71 exports, ADRP re-aimed 1223, canary loads 0, thread pointer stubs 1795, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermestooling.so: code 126 KB, data 26 KB, 636 pointers, 152 exports, ADRP re-aimed 304, canary loads 0, thread pointer stubs 49, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libimagepipeline.so: code 5 KB, data 18 KB, 36 pointers, 1 exports, ADRP re-aimed 18, canary loads 0, thread pointer stubs 2, unwind table fixes 0
    libnative-filters.so: code 20 KB, data 17 KB, 29 pointers, 1 exports, ADRP re-aimed 37, canary loads 0, thread pointer stubs 5, unwind table fixes 0
    libnative-imagetranscoder.so: code 551 KB, data 40 KB, 1947 pointers, 297 exports, ADRP re-aimed 484, canary loads 0, thread pointer stubs 73, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    imports: 289 bound (163 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2707 of 2777
Simulator build: exit 0 in 47 s
classes unchanged since the last arm64 build: 2707 of 2777
