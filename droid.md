# Android-lite: rHorus

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 12 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 2784 classes
ctorfix: 36 interface-method calls fixed in 13 classes
ctorfix: 9 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 466 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 448 shared return tails copied onto their paths in 248 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 272 with too small a max stack, 151 new arrays given a slot of their own
ctorfix: 467 constructors put back in 446 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 2860 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 428
compat: 26 missing methods rewritten, 2 without helper, 1 classes absent from the rt
java resources: 58 files from the APK added to app.jar
coverage: 99.0% (25282 of 25533 framework uses), 25 missing classes, 87 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3504 classes, 20113 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.util.ULocale$Builder (22)
- android.icu.text.RuleBasedCollator (14)
- android.icu.text.DateFormat$Field (13)
- android.icu.text.NumberFormat$Field (11)
- android.media.ExifInterface (9)
- android.icu.text.NumberingSystem (7)
- android.os.SharedMemory (5)
- android.widget.Magnifier$Builder (5)
- android.icu.util.MeasureUnit (4)
- android.media.MediaDrm (4)
- android.icu.text.MeasureFormat$FormatWidth (3)
- android.media.ThumbnailUtils (3)
- android.widget.Magnifier (3)
- android.icu.lang.UCharacter (2)
- android.icu.text.Collator (2)
- android.icu.util.Measure (2)
- android.icu.util.ULocale$Category (2)
- android.net.DnsResolver (2)
- android.view.FrameMetrics (2)
- android.view.PixelCopy (2)
- android.icu.text.MeasureFormat (1)
- android.media.MediaScannerConnection (1)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 20113 app methods have code the JVM cannot map
lx: translated and assembled on Linux (36M for both iPhone and Simulator)
autostub: 36 classes generated (18 overrides inherited from the runtime), 88 members added, 0 filled in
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
- droid-crash: Application.onCreate: cx0: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Pos
- droid-crash: start com.scariflabs.horus.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.scariflabs.horus density 3.0 screen 1170x2289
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
W/SoLoader: Running a recovery step for libreactnative.so due to cx0: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
W/soloader.recovery.CheckBaseApkExists: Base apk exists: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
W/SoLoader: Running a recovery step for libreactnative.so due to cx0: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
E/SoLoader: Checking /data/app missing libraries.
E/SoLoader: Successfully recovered from /data/app disk failure.
W/SoLoader: Running a recovery step for libreactnative.so due to cx0: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
E/SoLoader: Checking /data/data missing libraries.
E/SoLoader: No libraries missing from unpacking so paths while recovering /data/data failure
E/SoLoader: Reunpacking NonApk UnpackingSoSources due to cx0: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform), retrying for specific library libreactnative.so
W/SoLoader: Running a recovery step for libreactnative.so due to cx0: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
W/SoLoader: Running a recovery step for libreactnative.so due to cx0: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
W/SoLoader: Failed to recover
droid-crash: Application.onCreate: cx0: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at lj.j(Unknown Source)
	at el.c(Unknown Source)
	at u6.c(Unknown Source)
	at com.facebook.soloader.SoLoader.o(Unknown Source)
	at com.facebook.soloader.SoLoader.b(Unknown Source)
	at com.facebook.soloader.SoLoader.n(Unknown Source)
	at com.facebook.soloader.SoLoader.m(Unknown Source)
	at com.facebook.soloader.SoLoader.l(Unknown Source)
	at com.facebook.soloader.SoLoader.k(Unknown Source)
	at com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop.<clinit>(Unknown Source)
	at com.scariflabs.horus.MainApplication.onCreate(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.scariflabs.horus.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop (2)
- Application.onCreate: cx0: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/b (2)
native code folders in the APK: arm64-v8a (13 files)
download sha1 474fd8e006f33162fa20b28ddc934c70101cd9f8, sha256 7c68009aa4d9e7d0de4108a152b19b6b1a948ff4fc6997198f51b99a8a1887cc
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: 21:A8:00:0F:ED:18:83:3C:FE:F9:5D:E6:27:58:E0:9A:7E:48:3D:99
signer SHA256: 31:1E:3D:58:A6:F9:2B:27:04:AF:F6:FA:BB:5A:D2:F1:CE:DD:FE:8B:4B:DA:2E:D4:DA:FE:B7:28:19:B7:11:2C
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 36 classes generated (18 overrides inherited from the runtime), 88 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Horus 2.0.0 (11), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 22179 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated appmodules c++_shared fbjni hermestooling hermesvm horus_pty imagepipeline jsi native-filters native-imagetranscoder proot proot_loader reactnative for MobiVM (14 archives per target)
    libc++_shared.so: code 1236 KB, data 86 KB, 4258 pointers, 2336 exports, ADRP re-aimed 2396, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libfbjni.so: code 167 KB, data 26 KB, 387 pointers, 345 exports, ADRP re-aimed 915, canary loads 0, thread pointer stubs 87, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libjsi.so: code 391 KB, data 95 KB, 943 pointers, 568 exports, ADRP re-aimed 893, canary loads 0, thread pointer stubs 231, unwind table fixes 4
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreactnative.so: code 6570 KB, data 318 KB, 19094 pointers, 7585 exports, ADRP re-aimed 17622, canary loads 0, thread pointer stubs 3795, unwind table fixes 112
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libappmodules.so: code 90 KB, data 23 KB, 241 pointers, 82 exports, ADRP re-aimed 214, canary loads 0, thread pointer stubs 63, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermesvm.so: code 2377 KB, data 70 KB, 3707 pointers, 204 exports, ADRP re-aimed 1226, canary loads 0, thread pointer stubs 2253, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermestooling.so: code 129 KB, data 25 KB, 663 pointers, 155 exports, ADRP re-aimed 305, canary loads 0, thread pointer stubs 50, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhorus_pty.so: code 2284 KB, data 112 KB, 4112 pointers, 252 exports, ADRP re-aimed 1215, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: 4 raw system calls (svc): Linux system calls do not exist on iOS
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 5
    libimagepipeline.so: code 5 KB, data 18 KB, 36 pointers, 1 exports, ADRP re-aimed 18, canary loads 0, thread pointer stubs 2, unwind table fixes 0
    libnative-filters.so: code 253 KB, data 35 KB, 1707 pointers, 298 exports, ADRP re-aimed 421, canary loads 0, thread pointer stubs 5, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libnative-imagetranscoder.so: code 551 KB, data 40 KB, 1947 pointers, 297 exports, ADRP re-aimed 484, canary loads 0, thread pointer stubs 73, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    imports: 310 bound (176 shim), 1 missing: preadv64
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2639 of 2734
Simulator build: exit 0 in 78 s
classes unchanged since the last arm64 build: 2639 of 2734
