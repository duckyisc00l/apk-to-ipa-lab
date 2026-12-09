SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.media.RingtoneManager.getDefaultUri()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.proninyaroslav.libretorrent density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for org.proninyaroslav.libretorrent, initializing...
E/MainApplication: Unable to increase CursorWindow size
java.lang.NoSuchFieldException: sCursorWindowSize
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at org.proninyaroslav.libretorrent.MainApplication.increaseCursorWindowSize(Unknown Source)
	at org.proninyaroslav.libretorrent.MainApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.media.RingtoneManager.getDefaultUri()
droid-crash: Application.onCreate: java.lang.ExceptionInInitializerError
	at org.proninyaroslav.libretorrent.core.settings.SettingsRepositoryImpl.theme(Unknown Source)
	at org.proninyaroslav.libretorrent.core.utils.Utils.applyNightMode(Unknown Source)
	at org.proninyaroslav.libretorrent.MainApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)" is null
	at org.proninyaroslav.libretorrent.core.settings.SettingsRepositoryImpl$Default.<clinit>(Unknown Source)
	... 7 more

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start org.proninyaroslav.libretorrent.MainActivity: java.lang.RuntimeException: Cannot create an instance of class org.proninyaroslav.libretorrent.ui.home.HomeViewModel
	at okio.Buffer$$ExternalSyntheticBUOutline0.m(Unknown Source)
	at androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.create(Unknown Source)
	at androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.create(Unknown Source)
	at androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.create(Unknown Source)
	at androidx.lifecycle.SavedStateViewModelFactory.create(Unknown Source)
	at androidx.lifecycle.SavedStateViewModelFactory.create(Unknown Source)
	at androidx.emoji2.text.MetadataRepo.getViewModel$lifecycle_viewmodel(Unknown Source)
	at org.proninyaroslav.libretorrent.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.reflect.InvocationTargetException
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	... 13 more
Caused by: java.lang.LinkageError: Look for your architecture binary instructions at: https://github.com/aldenml/libtorrent4j
	at org.libtorrent4j.swig.libtorrent_jni.<clinit>(Unknown Source)
	at org.libtorrent4j.swig.alert.<clinit>(Unknown Source)
	at org.libtorrent4j.alerts.AlertType.<clinit>(Unknown Source)
	at org.libtorrent4j.SessionManager.<clinit>(Unknown Source)
	at org.proninyaroslav.libretorrent.core.model.TorrentEngine.<init>(Unknown Source)
	at org.proninyaroslav.libretorrent.core.model.TorrentEngine.getInstance(Unknown Source)
	at org.proninyaroslav.libretorrent.core.model.TorrentInfoProvider.getInstance(Unknown Source)
	at org.proninyaroslav.libretorrent.ui.home.HomeViewModel.<init>(Unknown Source)
	... 18 more
Caused by: java.lang.UnsatisfiedLinkError: no torrent4j in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	... 26 more

D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ProfileInstaller: Installing profile for org.proninyaroslav.libretorrent
```
