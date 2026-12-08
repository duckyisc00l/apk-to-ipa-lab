# Android-lite: MaterialFiles

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 7907 classes
ctorfix: 1388 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1393 constructors put back in 1267 classes
app classes: 8126 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 300
compat: 2 missing methods rewritten, 7 without helper, 62 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 98.0% (44219 of 45115 framework uses), 57 missing classes, 280 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.system.OsConstants (134)
- android.media.MediaMetadataRetriever (40)
- android.provider.DocumentsContract (32)
- android.app.SearchableInfo (31)
- android.graphics.BitmapRegionDecoder (19)
- android.system.Os (14)
- android.graphics.Movie (12)
- android.system.StructPollfd (10)
- android.view.KeyCharacterMap (10)
- android.app.AppOpsManager (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.location.Location (8)
- android.text.format.Time (8)
- android.location.Address (6)
- android.security.NetworkSecurityPolicy (6)
- android.system.StructStatVfs (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.RoundedCorner (5)
- android.view.inputmethod.InputContentInfo (5)
- android.content.UriPermission (4)
- android.drm.DrmManagerClient (4)
autostub: 70 classes generated (96 overrides inherited from the runtime), 255 members added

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
	at lab.droid.Droid$5.run(Droid.java:84)
	at lab.droid.Droid.guard(Droid.java:223)
	at lab.droid.Droid.startProviders(Droid.java:76)
	at lab.droid.Droid.start(Droid.java:54)
	at lab.droid.headless.Main.main(Main.java:24)

W/SystemServiceHelper: java.lang.ClassNotFoundException: android.os.ServiceManager
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at we3.<clinit>(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:84)
	at lab.droid.Droid.guard(Droid.java:223)
	at lab.droid.Droid.startProviders(Droid.java:76)
	at lab.droid.Droid.start(Droid.java:54)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: provider rikka.shizuku.ShizukuProvider: java.lang.NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "we3.b" is null
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:84)
	at lab.droid.Droid.guard(Droid.java:223)
	at lab.droid.Droid.startProviders(Droid.java:76)
	at lab.droid.Droid.start(Droid.java:54)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start me.zhanghai.android.files.filelist.FileListActivity: java.lang.Error: Must initialize with FileSystemProvider.installDefaultProvider() (2)
- provider rikka.shizuku.ShizukuProvider: java.lang.NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "we3.b" is null (2)
- provider me.zhanghai.android.files.app.AppProvider: java.lang.UnsatisfiedLinkError: no hiddenapi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
