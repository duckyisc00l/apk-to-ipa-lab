# Android-lite: CPUInfo

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 26 files in the APK, 0 under names that start with a dot
own APK kept for native code: 524K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4391 classes
ctorfix: 101 interface-method calls fixed in 40 classes
ctorfix: 746 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 163 with too small a max stack, 220 new arrays given a slot of their own
ctorfix: 749 constructors put back in 738 classes
app classes: 4487 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 16
compat: 18 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 103 files from the APK added to app.jar
coverage: 98.2% (10836 of 11030 framework uses), 42 missing classes, 65 missing members
sootcheck: 4924 classes, 21933 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (10)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (5)
- android.media.MediaDrm (5)
- android.service.quicksettings.TileService (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.service.quicksettings.Tile (3)
- android.text.Annotation (3)
- android.view.RoundedCorner (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.graphics.text.PositionedGlyphs (2)
- android.view.InputDevice$MotionRange (2)
- android.view.ScrollCaptureSession (2)
verify: 0 of 21933 app methods have code the JVM cannot map
autostub: 54 classes generated (61 overrides inherited from the runtime), 66 members added, 0 filled in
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
- droid-crash: Application.onCreate: eu: Could not find 'libcpuinfo-libs.so'. Looked for: [arm64-v8a], but only found: [].
- droid-crash: uncaught on main: java.lang.UnsatisfiedLinkError: 'java.lang.String com.kgurgul.cpuinfo.data.provider.CpuDataNativeProvider.getCpuName()'

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.kgurgul.cpuinfo density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: eu: Could not find 'libcpuinfo-libs.so'. Looked for: [arm64-v8a], but only found: [].
	at com.kgurgul.cpuinfo.CpuInfoApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

droid-crash: uncaught on main: java.lang.UnsatisfiedLinkError: 'java.lang.String com.kgurgul.cpuinfo.data.provider.CpuDataNativeProvider.getCpuName()'
	at com.kgurgul.cpuinfo.data.provider.CpuDataNativeProvider.getCpuName(Native Method)
	at p00.r(Unknown Source)
	at p00.g(Unknown Source)
	at i30.a(Unknown Source)
	at wp.i(Unknown Source)
	at wp.e(Unknown Source)
	at g.r(Unknown Source)
	at sj.h(Unknown Source)
	at x80.run(Unknown Source)
	at xo.run(Unknown Source)
	at z13.run(Unknown Source)
	at b00.run(Unknown Source)
	Suppressed: x70: [tu2{Cancelling}@fca387, Dispatchers.Main.immediate]

D/ProfileInstaller: Installing profile for com.kgurgul.cpuinfo
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- uncaught on main: java.lang.UnsatisfiedLinkError: 'java.lang.String com.kgurgul.cpuinfo.data.provider.CpuDataNativeProvider.getCpuName()' (3)
- Application.onCreate: eu: Could not find 'libcpuinfo-libs.so'. Looked for: [arm64-v8a], but only found: []. (3)
native code folders in the APK: arm64-v8a (3 files),armeabi-v7a (3 files),x86 (3 files),x86_64 (3 files)
autostub: 54 classes generated (61 overrides inherited from the runtime), 66 members added, 0 filled in
app: CPU Info 6.7.0 (60700), orientation any
icon: lab-appicon.png, with an asset catalog
reach: 23025 methods, under 60000: every class is kept
lx: translated androidx.graphics.path cpuinfo-libs datastore_shared_counter for MobiVM (4 archives per target)
    libandroidx.graphics.path.so: code 7 KB, data 19 KB, 55 pointers, 1 exports, ADRP re-aimed 16, canary loads 0, thread pointer stubs 6, unwind table fixes 0
    libcpuinfo-libs.so: code 42 KB, data 20 KB, 120 pointers, 47 exports, ADRP re-aimed 125, canary loads 0, thread pointer stubs 32, unwind table fixes 0
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 1
    libdatastore_shared_counter.so: code 23 KB, data 20 KB, 23 pointers, 11 exports, ADRP re-aimed 29, canary loads 2, thread pointer stubs 0, unwind table fixes 0
    imports: 30 bound (17 shim), 0 missing
Simulator build: exit 0 in 220 s
iPhone build: exit 0 in 239 s
total 59200
drwxr-xr-x   5 runner  staff       160 Dec 16 06:15 .
drwxr-xr-x  11 runner  staff       352 Dec 16 06:11 ..
drwxrwxrwx  17 runner  staff       544 Dec 16 06:15 CPUInfo.app
drwxrwxrwx   3 runner  staff        96 Dec 16 06:15 CPUInfo.app.dSYM
-rw-rw-rw-   1 runner  staff  29508013 Dec 16 06:15 CPUInfo.ipa
