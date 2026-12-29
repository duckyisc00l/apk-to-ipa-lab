# Android-lite: MaterialFiles

android.jar: /tmp/android-34.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 7907 classes
ctorfix: 1388 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2137 shared return tails copied onto their paths in 634 methods
ctorfix: 5 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1693 new arrays given a slot of their own
ctorfix: 1393 constructors put back in 1267 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 8126 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 300
compat: 16 missing methods rewritten, 1 without helper, 15 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 99.6% (44931 of 45095 framework uses), 24 missing classes, 71 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 8563 classes, 41944 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.BitmapRegionDecoder (19)
- android.graphics.Movie (12)
- android.view.RoundedCorner (5)
- android.drm.DrmManagerClient (4)
- android.media.MediaDrm (4)
- android.service.quicksettings.Tile (4)
- android.graphics.pdf.PdfRenderer$Page (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.PictureInPictureUiState (2)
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
autostub: 33 classes generated (76 overrides inherited from the runtime), 71 members added, 0 filled in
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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start me.zhanghai.android.files.filelist.FileListActivity: java.lang.RuntimeException: java.lang.NoSuchMethodException: android.content.Context.getThemeResId()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start me.zhanghai.android.files density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start me.zhanghai.android.files.filelist.FileListActivity: java.lang.RuntimeException: java.lang.NoSuchMethodException: android.content.Context.getThemeResId()
	at lab.droid.Droid.rethrow(Droid.java:216)
	at lab.droid.Droid$11.run(Droid.java:241)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)
Caused by: java.lang.NoSuchMethodException: android.content.Context.getThemeResId()
	at java.base/java.lang.Class.getDeclaredMethod(Class.java:2677)
	at ry.a(Unknown Source)
	at se3.getValue(Unknown Source)
	at y9.onCreate(Unknown Source)
	at me.zhanghai.android.files.filelist.FileListActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:236)
	... 7 more

D/ProfileInstaller: Installing profile for me.zhanghai.android.files
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start me.zhanghai.android.files.filelist.FileListActivity: java.lang.RuntimeException: java.lang.NoSuchMethodException: android.content.Context.getThemeResId() (3)
