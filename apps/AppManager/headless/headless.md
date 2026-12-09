SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- dalvik.system.ZipPathValidator.clearCallback()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.05 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.muntashirakon.AppManager density 3.0 screen 1170x2289
droid-missing: dalvik.system.ZipPathValidator.clearCallback()
droid-crash: Application.attachBaseContext: java.lang.NoSuchMethodError: 'int android.os.UserHandle.myUserId()'
	at io.github.muntashirakon.AppManager.misc.OsEnvironment.<clinit>(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.Utils.<clinit>(Unknown Source)
	at io.github.muntashirakon.AppManager.AppManager.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:55)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:55)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.RuntimeException: java.lang.ClassNotFoundException: android.app.ActivityThread
	at io.github.muntashirakon.AppManager.utils.ContextUtils.getContext(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.AppPref.getInstance(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.AppPref.get(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.AppPref.getInt(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.MultithreadedExecutor.getThreadCount(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.MultithreadedExecutor.<init>(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.MultithreadedExecutor.getNewInstance(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.ThreadUtils.getBackgroundThreadExecutor(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.ThreadUtils.postOnBackgroundThread(Unknown Source)
	at io.github.muntashirakon.AppManager.permission.PermissionOverrideManager.reconcileAll(Unknown Source)
	at io.github.muntashirakon.AppManager.AppManager.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ClassNotFoundException: android.app.ActivityThread
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	... 15 more

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start io.github.muntashirakon.AppManager.main.SplashActivity: java.lang.RuntimeException: java.lang.ClassNotFoundException: android.app.ActivityThread
	at io.github.muntashirakon.AppManager.utils.ContextUtils.getContext(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.AppPref.getInstance(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.AppPref.get(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.AppPref.getInt(Unknown Source)
	at io.github.muntashirakon.AppManager.settings.Prefs$Appearance.isPureBlackTheme(Unknown Source)
	at io.github.muntashirakon.AppManager.main.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ClassNotFoundException: android.app.ActivityThread
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	... 12 more

D/ProfileInstaller: Installing profile for io.github.muntashirakon.AppManager
```
