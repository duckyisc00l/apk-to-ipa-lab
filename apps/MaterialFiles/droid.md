# Android-lite: MaterialFiles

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
app classes: 8126 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 300
compat: 16 missing methods rewritten, 1 without helper, 15 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 99.6% (44926 of 45114 framework uses), 27 missing classes, 86 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 8563 classes, 41944 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.BitmapRegionDecoder (19)
- android.graphics.Movie (12)
- android.view.RoundedCorner (5)
- android.drm.DrmManagerClient (4)
- android.media.MediaDrm (4)
- android.service.quicksettings.Tile (4)
- android.app.PictureInPictureUiState (3)
- android.content.pm.PermissionInfo (3)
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
verify: 0 of 41944 app methods have code the JVM cannot map
lx: translated and assembled on Linux (6.1M for both iPhone and Simulator)
autostub: 37 classes generated (77 overrides inherited from the runtime), 86 members added, 0 filled in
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
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: provider me.zhanghai.android.files.app.AppProvider: java.lang.UnsatisfiedLinkError: no hiddenapi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start me.zhanghai.android.files.filelist.FileListActivity: java.lang.Error: Must initialize with FileSystemProvider.installDefaultProvider()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 2 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start me.zhanghai.android.files density 3.0 screen 1170x2289
droid-crash: provider me.zhanghai.android.files.app.AppProvider: java.lang.UnsatisfiedLinkError: no hiddenapi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at jd.a(Unknown Source)
	at me.zhanghai.android.files.app.AppProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$8.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.startProviders(Droid.java:132)
	at lab.droid.Droid.boot(Droid.java:113)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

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
	at lab.droid.Droid$11.run(Droid.java:203)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start me.zhanghai.android.files.filelist.FileListActivity: java.lang.Error: Must initialize with FileSystemProvider.installDefaultProvider() (3)
- provider me.zhanghai.android.files.app.AppProvider: java.lang.UnsatisfiedLinkError: no hiddenapi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
