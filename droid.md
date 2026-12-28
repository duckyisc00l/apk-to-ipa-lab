# Android-lite: rPiggy

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 16 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.2M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3710 classes
ctorfix: 749 shared return tails copied onto their paths in 479 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 79 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 3710 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; threads given Android's stack size: 1; native methods with no stand-in: 188
compat: 7 missing methods rewritten, 0 without helper, 7 classes absent from the rt
java resources: 29 files from the APK added to app.jar
coverage: 99.6% (59554 of 59817 framework uses), 33 missing classes, 94 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4354 classes, 28305 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.print.PrintAttributes$Builder (17)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.media.ExifInterface (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.graphics.BitmapRegionDecoder (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.os.MemoryFile (6)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.print.PrintAttributes$MediaSize (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.content.pm.PermissionInfo (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.print.PrintDocumentAdapter (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)
- android.graphics.pdf.PdfDocument$PageInfo (2)
- android.print.PrintManager (2)
- android.support.v7.widget.Toolbar (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
verify: 0 of 28305 app methods have code the JVM cannot map
lx: translated and assembled on Linux (23M for both iPhone and Simulator)
autostub: 43 classes generated (26 overrides inherited from the runtime), 95 members added, 0 filled in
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
- droid-crash: uncaught on create_react_context: java.lang.UnsatisfiedLinkError: couldn't find DSO to load: libreactnativejni.so caused by: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnativejni.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnati

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.07 ms, 5 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.php_tech.piggybudget density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/SoLoader: init start
D/SoLoader: adding system library source: /vendor/lib
D/SoLoader: adding system library source: /system/lib
D/SoLoader: adding application source: com.facebook.soloader.DirectorySoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle flags = 0]
D/SoLoader: adding backup source from : com.facebook.soloader.ApkSoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main flags = 1]
D/SoLoader: Preparing SO source: com.facebook.soloader.DirectorySoSource[root = /system/lib flags = 2]
D/SoLoader: Preparing SO source: com.facebook.soloader.DirectorySoSource[root = /vendor/lib flags = 2]
D/SoLoader: Preparing SO source: com.facebook.soloader.DirectorySoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle flags = 0]
D/SoLoader: Preparing SO source: com.facebook.soloader.ApkSoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main flags = 1]
V/fb-UnpackingSoSource: locked dso store /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main
V/fb-UnpackingSoSource: deps mismatch on deps store: regenerating
V/fb-UnpackingSoSource: so store dirty: regenerating
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libfb.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libfolly_json.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libglog.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libglog_init.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libgnustl_shared.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libicu_common.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libimagepipeline.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libjsc.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libjscexecutor.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libjsinspector.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libreactnativejni.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libyoga.so: deferring to libdir
V/fb-UnpackingSoSource: regenerating DSO store com.facebook.soloader.ApkSoSource
V/fb-UnpackingSoSource: Finished regenerating DSO store com.facebook.soloader.ApkSoSource
V/fb-UnpackingSoSource: starting syncer worker
V/fb-UnpackingSoSource: releasing dso store lock for /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main (from syncer thread)
V/fb-UnpackingSoSource: not releasing dso store lock for /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main (syncer thread started)
D/SoLoader: init finish: 4 SO sources prepared
D/SoLoader: init exiting
D/ReactNative: ReactInstanceManager.ctor()
D/SoLoader: init exiting
D/ReactNative: ReactInstanceManager.createReactContextInBackground()

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- uncaught on create_react_context: java.lang.UnsatisfiedLinkError: couldn't find DSO to load: libreactnativejni.so caused by: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnat (2)
native code folders in the APK: arm64-v8a (12 files),armeabi-v7a (12 files),armeabi (1 files),x86 (12 files),x86_64 (12 files)
download sha1 0d2a402e0c6f1b285d558e2a6c475b119f615995, sha256 1c9cf93663281863099c2a85e5d22a320e5882726c76b8ae3938a343b9ffb6fb
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: 75:A1:1B:5B:37:29:E1:B4:F0:59:63:B3:DB:E4:15:E5:CC:51:32:AF
signer SHA256: 70:7F:72:D7:C9:F4:5E:9A:29:2D:8E:71:6A:A7:2C:AD:66:10:9A:3C:8D:B9:2D:76:7B:71:69:D7:85:29:6E:4F
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 43 classes generated (26 overrides inherited from the runtime), 95 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: piggybudget 2.5 (25), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
iPhone extensions: share
reach: 30784 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated fb folly_json glog glog_init gnustl_shared icu_common imagepipeline jsc jscexecutor jsinspector reactnativejni yoga for MobiVM (13 archives per target)
    libgnustl_shared.so: code 1047 KB, data 111 KB, 2623 pointers, 4130 exports, ADRP re-aimed 2565, canary loads 0, thread pointer stubs 0, unwind table fixes 112
      note: x18 (cleared by Apple's kernel): 7 instructions moved to stubs that keep it per thread
    libfb.so: code 142 KB, data 9 KB, 227 pointers, 235 exports, ADRP re-aimed 730, canary loads 0, thread pointer stubs 0, unwind table fixes 13
      note: x18 (cleared by Apple's kernel): 3 instructions moved to stubs that keep it per thread
    libglog.so: code 95 KB, data 68 KB, 413 pointers, 204 exports, ADRP re-aimed 575, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libfolly_json.so: code 281 KB, data 8 KB, 532 pointers, 360 exports, ADRP re-aimed 937, canary loads 0, thread pointer stubs 0, unwind table fixes 8
      note: x18 (cleared by Apple's kernel): 8 instructions moved to stubs that keep it per thread
    libglog_init.so: code 27 KB, data 4 KB, 64 pointers, 22 exports, ADRP re-aimed 91, canary loads 0, thread pointer stubs 0, unwind table fixes 2
    libicu_common.so: code 1337 KB, data 74 KB, 5195 pointers, 2561 exports, ADRP re-aimed 974, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 54 instructions moved to stubs that keep it per thread
    libimagepipeline.so: code 377 KB, data 80 KB, 674 pointers, 140 exports, ADRP re-aimed 373, canary loads 0, thread pointer stubs 60, unwind table fixes 2
      note: x18 (cleared by Apple's kernel): 2105 instructions moved to stubs that keep it per thread
    libjsc.so: code 4340 KB, data 235 KB, 8160 pointers, 1927 exports, ADRP re-aimed 2855, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 47 instructions moved to stubs that keep it per thread
    libyoga.so: code 213 KB, data 5 KB, 288 pointers, 265 exports, ADRP re-aimed 721, canary loads 0, thread pointer stubs 0, unwind table fixes 1
    libjsinspector.so: code 35 KB, data 4 KB, 72 pointers, 31 exports, ADRP re-aimed 108, canary loads 0, thread pointer stubs 0, unwind table fixes 1
    libreactnativejni.so: code 747 KB, data 19 KB, 1535 pointers, 1168 exports, ADRP re-aimed 4212, canary loads 0, thread pointer stubs 0, unwind table fixes 65
    libjscexecutor.so: code 246 KB, data 8 KB, 824 pointers, 414 exports, ADRP re-aimed 1186, canary loads 0, thread pointer stubs 0, unwind table fixes 7
    imports: 237 bound (135 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2741 of 2741
Simulator build: exit 0 in 19 s
appex: swiftc failed: <unknown>:0: error: unable to load standard library for target 'x86_64-apple-ios14.0-simulator'

classes unchanged since the last arm64 build: 2741 of 2741
