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

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start io.loopstring.readme.MainActivity: java.lang.UnsatisfiedLinkError: no react_featureflagsjni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:33)
	at com.facebook.soloader.SoLoader.l(Unknown Source)
	at com.facebook.soloader.SoLoader.k(Unknown Source)
	at com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop.<clinit>(Unknown Source)
	at ks0.enableBridgelessArchitecture(Unknown Source)
	at np0.run(Unknown Source)
	at io.loopstring.readme.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$12.run(Droid.java:278)
	at lab.droid.Droid.guard(Droid.java:433)
	at lab.droid.Droid.create(Droid.java:262)
	at lab.droid.Droid$11.run(Droid.java:256)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)

D/ProfileInstaller: Installing profile for io.loopstring.readme
```
