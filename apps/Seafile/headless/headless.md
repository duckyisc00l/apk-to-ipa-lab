SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.provider.DocumentsContract.buildRootsUri()
- android.provider.DocumentsProvider.<init>

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 11 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.seafile.seadroid2 density 3.0 screen 1170x2289
droid-missing: android.provider.DocumentsContract.buildRootsUri()
droid-missing: android.provider.DocumentsProvider.<init>
E/Utils: app is null.
droid-crash: provider com.seafile.seadroid2.provider.SeafileProvider: java.lang.NullPointerException: reflect failed.
	at a6.c.g(Unknown Source)
	at com.bumptech.glide.c.C(Unknown Source)
	at com.seafile.seadroid2.provider.SeafileProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.IllegalStateException: Do you forget to initialize XLog?
	at w8.b.c(Unknown Source)
	at com.bumptech.glide.c.m(Unknown Source)
	at com.seafile.seadroid2.SeadroidApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start com.seafile.seadroid2.ui.data_migrate.DataMigrationActivity: java.lang.IllegalStateException: Do you forget to initialize XLog?
	at w8.b.c(Unknown Source)
	at com.bumptech.glide.c.m(Unknown Source)
	at com.bumptech.glide.c.n(Unknown Source)
	at com.seafile.seadroid2.ui.data_migrate.DataMigrationActivity.F(Unknown Source)
	at com.seafile.seadroid2.ui.data_migrate.DataMigrationActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at androidx.activity.q.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivityForResult(Activity.java:238)
	at androidx.activity.q.startActivityForResult(Unknown Source)
	at androidx.activity.l.b(Unknown Source)
	at c.h.a(Unknown Source)
	at com.seafile.seadroid2.ui.SplashActivity.C(Unknown Source)
	at af.t0.accept(Unknown Source)
	at io.reactivex.internal.observers.e.c(Unknown Source)
	at io.reactivex.internal.operators.observable.b.run(Unknown Source)
	at pi.d.run(Unknown Source)
	at android.os.Handler.dispatchMessage(Handler.java:76)
	at android.os.Handler$Task.run(Handler.java:32)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:32)

D/ProfileInstaller: Installing profile for com.seafile.seadroid2
```
