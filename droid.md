# Android-lite: rDemodulate

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.6M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 7375 classes
ctorfix: 109 interface-method calls fixed in 72 classes
ctorfix: 43 super calls on indirect superinterfaces routed through a direct one in 43 classes
ctorfix: 545 shared return tails copied onto their paths in 430 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 474 with too small a max stack, 287 new arrays given a slot of their own
ctorfix: 2 constructors put back in 2 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
app classes: 7373 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; threads given Android's stack size: 1; native methods with no stand-in: 342
compat: 19 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 57 files from the APK added to app.jar
coverage: 99.1% (34659 of 34986 framework uses), 42 missing classes, 101 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 8017 classes, 47082 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (16)
- android.media.MediaDrm (15)
- android.icu.text.RuleBasedCollator (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.icu.text.DateFormat$Field (13)
- android.icu.text.NumberFormat$Field (11)
- android.icu.util.ULocale$Builder (10)
- android.icu.text.NumberingSystem (7)
- android.media.ExifInterface (7)
- android.app.AppComponentFactory (6)
- android.icu.util.MeasureUnit (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.graphics.BitmapRegionDecoder (5)
- android.os.MemoryFile (5)
- android.os.SharedMemory (5)
- android.renderscript.Allocation (5)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.icu.number.UnlocalizedNumberFormatter (3)
- android.icu.text.MeasureFormat$FormatWidth (3)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 47082 app methods have code the JVM cannot map
lx: translated and assembled on Linux (31M for both iPhone and Simulator)
autostub: 74 classes generated (59 overrides inherited from the runtime), 105 members added, 0 filled in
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
- droid-crash: start dev.mateusznowak.demodulate.MainActivity: com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shar

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 5 views measured
- one-view relayout: 0.04 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.mateusznowak.demodulate density 3.0 screen 1170x2289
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
droid-crash: start dev.mateusznowak.demodulate.MainActivity: com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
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
- start dev.mateusznowak.demodulate.MainActivity: com.facebook.soloader.C: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner (2)
native code folders in the APK: arm64-v8a (9 files)
download sha1 222a248297857560d6355d096120ba60ac63f9ca, sha256 8ab1670e85e8439494413af8347c373ff7e32845a22855e59a82b5d5c601d49d
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: A3:32:31:69:A5:81:D8:E7:C8:EF:6A:CD:B0:97:54:1C:A8:7E:25:FF
signer SHA256: 94:AB:1E:A3:50:E3:45:B8:DB:AB:1B:61:CF:F7:C0:40:D4:A9:21:C0:34:38:9C:92:28:1D:EF:96:F3:FC:CA:CC
