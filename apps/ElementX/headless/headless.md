SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.pm.PackageManager$ApplicationInfoFlags.of()
- android.content.pm.PackageManager.getApplicationInfo()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.element.android.x density 3.0 screen 1170x2289
droid-missing: android.content.pm.PackageManager$ApplicationInfoFlags.of()
droid-missing: android.content.pm.PackageManager.getApplicationInfo()
droid-crash: provider io.sentry.android.core.SentryInitProvider: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.NOPLoggerFactory.<init>(lab.r8.java_slang_sObject)'
	at io.sentry.SentryOptions.<init>(Unknown Source)
	at io.sentry.SentryOptions.empty(Unknown Source)
	at io.sentry.Sentry.<clinit>(Unknown Source)
	at io.sentry.android.core.SentryAndroid.init(Unknown Source)
	at io.sentry.android.core.SentryInitProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at io.sentry.android.core.SentryInitProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: androidx.startup.StartupException: java.lang.NoSuchMethodError: 'java.lang.Object org.slf4j.helpers.Util.bindings(android.content.Context, java.lang.Class)'
	at androidx.startup.AppInitializer.doInitialize(Unknown Source)
	at androidx.startup.AppInitializer.doInitialize(Unknown Source)
	at io.element.android.x.ElementXApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.NoSuchMethodError: 'java.lang.Object org.slf4j.helpers.Util.bindings(android.content.Context, java.lang.Class)'
	at io.element.android.x.initializer.CrashInitializer.create(Unknown Source)
	... 7 more

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start io.element.android.x.MainActivity: java.lang.NoSuchMethodError: 'java.lang.Object org.slf4j.helpers.Util.bindings(android.content.Context, java.lang.Class)'
	at io.element.android.x.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for io.element.android.x
```
