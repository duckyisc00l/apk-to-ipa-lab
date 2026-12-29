# Android-lite: vReadMe

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 2953 classes
ctorfix: 37 interface-method calls fixed in 14 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 10 classes
ctorfix: 490 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 621 shared return tails copied onto their paths in 275 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 300 with too small a max stack, 140 new arrays given a slot of their own
ctorfix: 491 constructors put back in 472 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 3041 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; threads given Android's stack size: 1; native methods with no stand-in: 385
compat: 18 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 59 files from the APK added to app.jar
coverage: 99.1% (24039 of 24260 framework uses), 16 missing classes, 89 missing members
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
- android.app.ApplicationExitInfo (2)
- android.icu.lang.UCharacter (2)
- android.icu.text.Collator (2)
- android.icu.util.ULocale$Category (2)
- android.media.MediaDrm (2)
- android.view.FrameMetrics (2)
- android.view.PixelCopy (2)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (10)
- android.icu.text.NumberFormat.getInstance(Landroid/icu/util/ULocale;)Landroid/icu/text/NumberFormat; (5)
- android.widget.TextView.getExtendedPaddingTop()I (5)
- android.view.View.setVerticalScrollbarPosition(I)V (4)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 20254 app methods have code the JVM cannot map
autostub: 27 classes generated (14 overrides inherited from the runtime), 90 members added, 0 filled in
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
- droid-crash: Application.onCreate: java.lang.RuntimeException: java.io.FileNotFoundException: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle (Is a directory)
- droid-crash: start io.loopstring.readme.MainActivity: java.lang.UnsatisfiedLinkError: no react_featureflagsjni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.04 ms, 4 views measured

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
W/SoLoader: Recording new base apk path: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle
Previously recorded 0 base apk paths.
I/SoLoader: Preparing SO source: DirectorySoSource[root = /vendor/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectApkSoSource[root = [/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle!/lib/arm64-v8a]]
droid-crash: Application.onCreate: java.lang.RuntimeException: java.io.FileNotFoundException: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle (Is a directory)
	at io.loopstring.readme.MainApplication.onCreate(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:186)
	at lab.droid.Droid.guard(Droid.java:433)
	at lab.droid.Droid.boot(Droid.java:186)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:66)
Caused by: java.io.FileNotFoundException: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle (Is a directory)
	at java.base/java.io.RandomAccessFile.open0(Native Method)
	at java.base/java.io.RandomAccessFile.open(RandomAccessFile.java:344)
	at java.base/java.io.RandomAccessFile.<init>(RandomAccessFile.java:259)
	at java.base/java.io.RandomAccessFile.<init>(RandomAccessFile.java:213)
	at java.base/java.util.zip.ZipFile$Source.<init>(ZipFile.java:1488)
	at java.base/java.util.zip.ZipFile$Source.get(ZipFile.java:1453)
	at java.base/java.util.zip.ZipFile$CleanableResource.<init>(ZipFile.java:717)
	at java.base/java.util.zip.ZipFile.<init>(ZipFile.java:251)
	at java.base/java.util.zip.ZipFile.<init>(ZipFile.java:180)
	at java.base/java.util.zip.ZipFile.<init>(ZipFile.java:151)
	at com.facebook.soloader.a.i(Unknown Source)
	at com.facebook.soloader.a.d(Unknown Source)
	at com.facebook.soloader.SoLoader.h(Unknown Source)
	at com.facebook.soloader.SoLoader.init(Unknown Source)
	... 6 more

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start io.loopstring.readme.MainActivity: java.lang.UnsatisfiedLinkError: no react_featureflagsjni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
- Application.onCreate: java.lang.RuntimeException: java.io.FileNotFoundException: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle (Is a directory) (3)
native code folders in the APK: x86_64 (11 files)
download sha1 07c1410d0397c89d388c8c2fc3320e6c4555dbd1, sha256 f6b4f1030b78b1dca7ebee820b0840479a640d477eb214896fcc1a53afd9cc09
no arm64-v8a or armeabi-v7a: this APK's native code is for other processors only, so it can't be translated (look for the APK built for ARM)
