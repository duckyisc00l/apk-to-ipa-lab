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
- full relayout: 0.8 ms, 25 views measured
- one-view relayout: 0.40 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.kunzisoft.keepass.libre density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 does not have multidex support
I/MultiDex: Installing application
W/MultiDex: MultiDex is not guaranteed to work in SDK version 34: SDK version higher than 20 should be backed by runtime with built-in multidex capabilty but it's not the case here: java.vm.version="17.0.21.1+2"
I/MultiDex: MultiDexExtractor(/tmp/wide/KeePassDX/out/work/bundle, /tmp/wide/KeePassDX/out/headless/data/code_cache/secondary-dexes)
E/MultiDex: MultiDex installation failure
java.io.FileNotFoundException: /tmp/wide/KeePassDX/out/work/bundle (Is a directory)
	at java.base/java.io.RandomAccessFile.open0(Native Method)
	at java.base/java.io.RandomAccessFile.open(RandomAccessFile.java:344)
	at java.base/java.io.RandomAccessFile.<init>(RandomAccessFile.java:259)
	at java.base/java.io.RandomAccessFile.<init>(RandomAccessFile.java:213)
	at androidx.multidex.ZipUtil.getZipCrc(Unknown Source)
	at androidx.multidex.MultiDexExtractor.getZipCrc(Unknown Source)
	at androidx.multidex.MultiDexExtractor.<init>(Unknown Source)
	at androidx.multidex.MultiDex.doInstallation(Unknown Source)
	at androidx.multidex.MultiDex.install(Unknown Source)
	at androidx.multidex.MultiDexApplication.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:55)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:55)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: Application.attachBaseContext: java.lang.RuntimeException: MultiDex installation failed (/tmp/wide/KeePassDX/out/work/bundle (Is a directory)).
	at androidx.multidex.MultiDex.install(Unknown Source)
	at androidx.multidex.MultiDexApplication.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:55)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:55)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/com.kunzisoft.keepass.activities.stylish.Stylish: Attaching to com.kunzisoft.keepass.libre
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED
D/com.kunzisoft.keepass.utils.MagikeyboardUtil: Setting service state: true
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/com.kunzisoft.keepass.viewmodels.DatabaseFilesViewModel: No default database to prepare
D/ProfileInstaller: Installing profile for com.kunzisoft.keepass.libre
```
