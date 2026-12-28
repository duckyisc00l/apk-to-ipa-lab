# Android-lite: rSilverDict

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.0M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5421 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1375 shared return tails copied onto their paths in 789 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 160 new arrays given a slot of their own
ctorfix: 2 constructors put back in 2 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 5419 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; threads given Android's stack size: 1; native methods with no stand-in: 278
compat: 13 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 57 files from the APK added to app.jar
coverage: 99.5% (41763 of 41981 framework uses), 24 missing classes, 113 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5856 classes, 33704 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.text.DateFormat$Field (13)
- android.icu.text.RuleBasedCollator (13)
- android.icu.text.NumberFormat$Field (11)
- android.media.ExifInterface (7)
- android.icu.util.ULocale$Builder (6)
- android.graphics.BitmapRegionDecoder (5)
- android.os.MemoryFile (5)
- android.os.SharedMemory (5)
- android.icu.text.NumberingSystem (4)
- android.icu.text.MeasureFormat$FormatWidth (3)
- android.icu.util.MeasureUnit (3)
- android.view.ActionMode$Callback2 (3)
- android.icu.lang.UCharacter (2)
- android.net.http.SslError (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.icu.text.MeasureFormat (1)
- android.icu.util.Measure (1)
- android.icu.util.ULocale$Category (1)
- android.media.ThumbnailUtils (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.webkit.HttpAuthHandler (1)
verify: 0 of 33704 app methods have code the JVM cannot map
lx: translated and assembled on Linux (40M for both iPhone and Simulator)
autostub: 33 classes generated (22 overrides inherited from the runtime), 105 members added, 0 filled in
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
- droid-crash: start com.gmail.blandilyte.silverdict.MainActivity: java.lang.UnsatisfiedLinkError: no hermes in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 5 views measured
- one-view relayout: 0.04 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.gmail.blandilyte.silverdict density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/SoLoader: Init System Loader delegate
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start com.gmail.blandilyte.silverdict.MainActivity: java.lang.UnsatisfiedLinkError: no hermes in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:33)
	at p4.c.a(Unknown Source)
	at p4.a.e(Unknown Source)
	at p4.a.d(Unknown Source)
	at com.facebook.soloader.SoLoader.r(Unknown Source)
	at com.facebook.hermes.reactexecutor.HermesExecutor.a(Unknown Source)
	at com.facebook.hermes.reactexecutor.HermesExecutor.<clinit>(Unknown Source)
	at com.facebook.react.f0.c(Unknown Source)
	at com.facebook.react.f0.b(Unknown Source)
	at com.facebook.react.g0.a(Unknown Source)
	at com.facebook.react.g0.l(Unknown Source)
	at com.facebook.react.t.h(Unknown Source)
	at com.facebook.react.q.m(Unknown Source)
	at com.facebook.react.q.q(Unknown Source)
	at com.facebook.react.p.onCreate(Unknown Source)
	at com.gmail.blandilyte.silverdict.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:226)
	at lab.droid.Droid.guard(Droid.java:372)
	at lab.droid.Droid.create(Droid.java:210)
	at lab.droid.Droid$10.run(Droid.java:204)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)

```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.gmail.blandilyte.silverdict.MainActivity: java.lang.UnsatisfiedLinkError: no hermes in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
native code folders in the APK: arm64-v8a (44 files)
download sha1 d9ca1f03fd4ca8d31094a87481baae327bc2ca18, sha256 66a22251681e2221f18988e0a812fb64f7dc27d2caf6e1a0d6e674b616c4dabd
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: DE:5E:FF:26:DC:9A:FD:B1:1B:8F:50:7B:C9:B7:80:EE:02:5C:26:98
signer SHA256: EF:2C:33:D1:2A:B0:94:78:24:05:1E:DD:03:94:15:3F:92:D8:D9:DC:F0:CC:30:4E:E7:A9:F1:5F:92:DD:F9:51
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 33 classes generated (22 overrides inherited from the runtime), 105 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: SilverDict 1.5.0 (133), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 36805 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated c++_shared fabricjni fbjni folly_runtime glog hermes hermes_executor hermesinstancejni imagepipeline jscinstance jsi jsijniprofiler jsinspector mapbufferjni native-filters native-imagetranscoder react_codegen_rncore react_cxxreactpackage react_debug react_devsupportjni react_featureflags react_featureflagsjni react_nativemodule_core react_newarchdefaults react_render_componentregistry react_render_core react_render_debug react_render_graphics react_render_imagemanager react_render_mapbuffer react_utils reactnativeblob reactnativejni reactperfloggerjni reanimated rninstance rnscreens rrc_image rrc_legacyviewmanagerinterop rrc_view runtimeexecutor turbomodulejsijni uimanagerjni yoga for MobiVM (45 archives per target)
    libc++_shared.so: code 1262 KB, data 76 KB, 4159 pointers, 2358 exports, ADRP re-aimed 2580, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libglog.so: code 133 KB, data 75 KB, 505 pointers, 235 exports, ADRP re-aimed 550, canary loads 0, thread pointer stubs 64, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libfolly_runtime.so: code 666 KB, data 76 KB, 1263 pointers, 1169 exports, ADRP re-aimed 1272, canary loads 0, thread pointer stubs 403, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_render_debug.so: code 1 KB, data 2 KB, 6 pointers, 0 exports, ADRP re-aimed 4, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libfbjni.so: code 174 KB, data 14 KB, 446 pointers, 365 exports, ADRP re-aimed 925, canary loads 0, thread pointer stubs 89, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_debug.so: code 1 KB, data 2 KB, 8 pointers, 1 exports, ADRP re-aimed 6, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libreact_featureflags.so: code 49 KB, data 8 KB, 157 pointers, 70 exports, ADRP re-aimed 158, canary loads 0, thread pointer stubs 4, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libjsi.so: code 94 KB, data 11 KB, 314 pointers, 133 exports, ADRP re-aimed 260, canary loads 0, thread pointer stubs 40, unwind table fixes 4
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libruntimeexecutor.so: code 1 KB, data 2 KB, 6 pointers, 0 exports, ADRP re-aimed 4, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libjsinspector.so: code 305 KB, data 15 KB, 867 pointers, 553 exports, ADRP re-aimed 531, canary loads 0, thread pointer stubs 114, unwind table fixes 5
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_utils.so: code 34 KB, data 9 KB, 75 pointers, 22 exports, ADRP re-aimed 111, canary loads 0, thread pointer stubs 3, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_render_graphics.so: code 38 KB, data 9 KB, 62 pointers, 33 exports, ADRP re-aimed 108, canary loads 0, thread pointer stubs 3, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_render_mapbuffer.so: code 46 KB, data 9 KB, 79 pointers, 27 exports, ADRP re-aimed 119, canary loads 0, thread pointer stubs 19, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_render_core.so: code 168 KB, data 11 KB, 491 pointers, 309 exports, ADRP re-aimed 377, canary loads 0, thread pointer stubs 70, unwind table fixes 2
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libyoga.so: code 179 KB, data 14 KB, 589 pointers, 249 exports, ADRP re-aimed 373, canary loads 0, thread pointer stubs 38, unwind table fixes 3
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    librrc_view.so: code 360 KB, data 16 KB, 707 pointers, 379 exports, ADRP re-aimed 665, canary loads 0, thread pointer stubs 178, unwind table fixes 35
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    librrc_legacyviewmanagerinterop.so: code 82 KB, data 12 KB, 354 pointers, 166 exports, ADRP re-aimed 217, canary loads 0, thread pointer stubs 12, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_render_componentregistry.so: code 116 KB, data 11 KB, 428 pointers, 212 exports, ADRP re-aimed 273, canary loads 0, thread pointer stubs 27, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_render_imagemanager.so: code 43 KB, data 10 KB, 106 pointers, 45 exports, ADRP re-aimed 130, canary loads 0, thread pointer stubs 5, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    librrc_image.so: code 149 KB, data 14 KB, 507 pointers, 256 exports, ADRP re-aimed 377, canary loads 0, thread pointer stubs 63, unwind table fixes 7
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreactperfloggerjni.so: code 3 KB, data 3 KB, 27 pointers, 3 exports, ADRP re-aimed 11, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libreactnativejni.so: code 858 KB, data 40 KB, 3010 pointers, 1787 exports, ADRP re-aimed 3014, canary loads 0, thread pointer stubs 551, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_nativemodule_core.so: code 276 KB, data 16 KB, 915 pointers, 436 exports, ADRP re-aimed 853, canary loads 0, thread pointer stubs 104, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libturbomodulejsijni.so: code 134 KB, data 12 KB, 406 pointers, 212 exports, ADRP re-aimed 467, canary loads 0, thread pointer stubs 55, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_codegen_rncore.so: code 1053 KB, data 49 KB, 4540 pointers, 2362 exports, ADRP re-aimed 1483, canary loads 0, thread pointer stubs 703, unwind table fixes 16
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libmapbufferjni.so: code 70 KB, data 11 KB, 224 pointers, 122 exports, ADRP re-aimed 343, canary loads 0, thread pointer stubs 26, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libfabricjni.so: code 2100 KB, data 77 KB, 7474 pointers, 4013 exports, ADRP re-aimed 4441, canary loads 0, thread pointer stubs 922, unwind table fixes 38
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermes.so: code 2029 KB, data 51 KB, 3265 pointers, 114 exports, ADRP re-aimed 1673, canary loads 0, thread pointer stubs 2072, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermes_executor.so: code 215 KB, data 18 KB, 971 pointers, 392 exports, ADRP re-aimed 491, canary loads 0, thread pointer stubs 77, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_featureflagsjni.so: code 54 KB, data 11 KB, 189 pointers, 83 exports, ADRP re-aimed 192, canary loads 0, thread pointer stubs 30, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    librninstance.so: code 500 KB, data 24 KB, 1914 pointers, 881 exports, ADRP re-aimed 1445, canary loads 0, thread pointer stubs 210, unwind table fixes 4
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libhermesinstancejni.so: code 86 KB, data 11 KB, 282 pointers, 141 exports, ADRP re-aimed 208, canary loads 0, thread pointer stubs 17, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libimagepipeline.so: code 5 KB, data 6 KB, 36 pointers, 1 exports, ADRP re-aimed 23, canary loads 0, thread pointer stubs 2, unwind table fixes 0
    libjscinstance.so: code 106 KB, data 13 KB, 420 pointers, 182 exports, ADRP re-aimed 335, canary loads 0, thread pointer stubs 51, unwind table fixes 8
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libjsijniprofiler.so: code 31 KB, data 11 KB, 88 pointers, 14 exports, ADRP re-aimed 105, canary loads 0, thread pointer stubs 4, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libnative-filters.so: code 20 KB, data 5 KB, 29 pointers, 1 exports, ADRP re-aimed 41, canary loads 0, thread pointer stubs 5, unwind table fixes 0
    libnative-imagetranscoder.so: code 447 KB, data 24 KB, 1715 pointers, 370 exports, ADRP re-aimed 522, canary loads 0, thread pointer stubs 91, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_cxxreactpackage.so: code 3 KB, data 3 KB, 27 pointers, 3 exports, ADRP re-aimed 11, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libreact_devsupportjni.so: code 111 KB, data 12 KB, 326 pointers, 202 exports, ADRP re-aimed 429, canary loads 0, thread pointer stubs 59, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreact_newarchdefaults.so: code 168 KB, data 14 KB, 694 pointers, 377 exports, ADRP re-aimed 487, canary loads 0, thread pointer stubs 56, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreactnativeblob.so: code 42 KB, data 10 KB, 164 pointers, 6 exports, ADRP re-aimed 147, canary loads 0, thread pointer stubs 11, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libreanimated.so: code 907 KB, data 36 KB, 2959 pointers, 1827 exports, ADRP re-aimed 2031, canary loads 0, thread pointer stubs 1587, unwind table fixes 3
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    librnscreens.so: code 58 KB, data 10 KB, 218 pointers, 70 exports, ADRP re-aimed 185, canary loads 0, thread pointer stubs 22, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libuimanagerjni.so: code 116 KB, data 10 KB, 434 pointers, 176 exports, ADRP re-aimed 404, canary loads 0, thread pointer stubs 45, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    imports: 317 bound (180 shim), 55 missing: JSClassCreate JSContextGetGlobalObject JSEvaluateScript JSGlobalContextCreateInGroup JSGlobalContextRelease JSGlobalContextRetain JSObjectCallAsConstructor JSObjectCallAsFunction JSObjectCopyPropertyNames JSObjectGetArrayBufferByteLength JSObjectGetArrayBufferBytesPtr JSObjectGetPrivate JSObjectGetProperty JSObjectGetPropertyAtIndex JSObjectGetPropertyForKey JSObjectGetPrototype JSObjectHasProperty JSObjectIsFunction JSObjectMake JSObjectMakeArray JSObjectSetPrivate JSObjectSetProperty JSObjectSetPropertyAtIndex JSObjectSetPropertyForKey JSObjectSetPrototype JSPropertyNameAccumulatorAddName JSPropertyNameArrayGetCount JSPropertyNameArrayGetNameAtIndex JSPropertyNameArrayRelease JSStringCreateWithUTF8CString JSStringGetMaximumUTF8CStringSize JSStringGetUTF8CString JSStringIsEqual JSStringRelease JSStringRetain JSValueGetType JSValueGetTypedArrayType JSValueIsArray JSValueIsEqual JSValueIsInstanceOfConstructor
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2723 of 2731
Simulator build: exit 0 in 71 s
classes unchanged since the last arm64 build: 2723 of 2731
