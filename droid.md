# Android-lite: MaterialFilesL

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 7907 classes
ctorfix: 1388 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2137 shared return tails copied onto their paths in 634 methods
ctorfix: 5 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1693 new arrays given a slot of their own
ctorfix: 1393 constructors put back in 1267 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 8126 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 300
compat: 16 missing methods rewritten, 1 without helper, 15 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 99.6% (44955 of 45114 framework uses), 24 missing classes, 81 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 8563 classes, 41944 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Movie (12)
- android.view.RoundedCorner (5)
- android.drm.DrmManagerClient (4)
- android.media.MediaDrm (4)
- android.service.quicksettings.Tile (4)
- android.app.PictureInPictureUiState (3)
- android.graphics.pdf.PdfRenderer$Page (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.RegionIterator (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.pdf.PdfRenderer (2)
- android.graphics.text.PositionedGlyphs (2)
- android.icu.text.ListFormatter (2)
- android.content.Intent$ShortcutIconResource (1)
- android.database.MergeCursor (1)
- android.graphics.drawable.AnimatedImageDrawable (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.media.MediaScannerConnection (1)
- android.os.NetworkOnMainThreadException (1)
- android.view.SoundEffectConstants (1)
verify: 0 of 41944 app methods have code the JVM cannot map
lx: translated and assembled on Linux (6.1M for both iPhone and Simulator)
autostub: 33 classes generated (76 overrides inherited from the runtime), 81 members added, 0 filled in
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
- droid-crash: provider me.zhanghai.android.files.app.AppProvider: java.lang.UnsatisfiedLinkError: no hiddenapi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start me.zhanghai.android.files.filelist.FileListActivity: java.lang.Error: Must initialize with FileSystemProvider.installDefaultProvider()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 2 views measured
- one-view relayout: 0.01 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start me.zhanghai.android.files density 3.0 screen 1170x2289
droid-crash: provider me.zhanghai.android.files.app.AppProvider: java.lang.UnsatisfiedLinkError: no hiddenapi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:33)
	at jd.a(Unknown Source)
	at me.zhanghai.android.files.app.AppProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$8.run(Droid.java:176)
	at lab.droid.Droid.guard(Droid.java:402)
	at lab.droid.Droid.startProviders(Droid.java:168)
	at lab.droid.Droid.boot(Droid.java:147)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:66)

D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start me.zhanghai.android.files.filelist.FileListActivity: java.lang.Error: Must initialize with FileSystemProvider.installDefaultProvider()
	at nx0.run(Unknown Source)
	at java.base/java.security.AccessController.doPrivileged(AccessController.java:318)
	at ox0.<clinit>(Unknown Source)
	at h13.<clinit>(Unknown Source)
	at y9.l(Unknown Source)
	at la.attachBaseContext(Unknown Source)
	at android.app.Activity.attach(Activity.java:39)
	at lab.droid.Droid$11.run(Droid.java:241)
	at lab.droid.Droid.guard(Droid.java:402)
	at lab.droid.Droid.create(Droid.java:231)
	at lab.droid.Droid$10.run(Droid.java:225)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)

D/ProfileInstaller: Installing profile for me.zhanghai.android.files
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start me.zhanghai.android.files.filelist.FileListActivity: java.lang.Error: Must initialize with FileSystemProvider.installDefaultProvider() (3)
- provider me.zhanghai.android.files.app.AppProvider: java.lang.UnsatisfiedLinkError: no hiddenapi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
native code folders in the APK: arm64-v8a (4 files),armeabi-v7a (4 files),x86 (4 files),x86_64 (4 files)
download sha1 bf0df86244b07961621b7122963f4bd5be2c80cd, sha256 2fe900bf43d725b655008d438f5ca46d0da0f301e3784403b5b96c3fc2df6e8a
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: CB:30:66:DA:F5:5C:66:82:52:BC:67:9E:70:4C:55:0B:62:2A:03:86
signer SHA256: 9C:22:A7:42:FA:20:0C:85:BA:FB:C9:92:4A:02:DD:C8:F3:A0:B9:75:D4:D7:B5:A8:DA:21:D7:CF:34:CE:2B:20
