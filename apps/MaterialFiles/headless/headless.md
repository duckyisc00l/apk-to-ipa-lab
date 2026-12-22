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
	at lab.droid.headless.Main.main(Main.java:63)

D/ProfileInstaller: Installing profile for me.zhanghai.android.files
```
