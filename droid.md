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
