# Android-lite: Seafile

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 1 dex files -> 5553 classes
ctorfix: 17 interface-method calls fixed in 10 classes
ctorfix: 971 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 460 with too small a max stack
ctorfix: 974 constructors put back in 918 classes
app classes: 5716 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 6
compat: 29 missing methods rewritten, 9 without helper, 18 classes absent from the rt
java resources: 88 files from the APK added to app.jar
coverage: 98.7% (57413 of 58150 framework uses), 75 missing classes, 241 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.text.PrecomputedText$Params (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.net.http.SslCertificate (11)
- android.view.accessibility.CaptioningManager$CaptionStyle (11)
- android.view.inputmethod.InputConnectionWrapper (11)
- android.graphics.SurfaceTexture (10)
- android.media.MediaExtractor (9)
- android.app.DownloadManager$Request (8)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.content.AbstractThreadedSyncAdapter (7)
- android.view.TextureView (7)
- android.hardware.display.DisplayManager (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.KeyCharacterMap (6)
- android.view.accessibility.CaptioningManager (6)
- android.app.AppOpsManager (5)
- android.provider.DocumentsContract (5)
- android.system.OsConstants (5)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 113 classes generated (137 overrides inherited from the runtime), 241 members added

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

## Not covered yet: Android parts the app called while running (calls)
- android.provider.DocumentsProvider.<init> (2)
- android.provider.DocumentsContract.buildRootsUri() (2)

## Errors the runtime caught (the app kept going)
- start com.seafile.seadroid2.ui.data_migrate.DataMigrationActivity: java.lang.IllegalStateException: Do you forget to initialize XLog? (2)
- provider com.seafile.seadroid2.provider.SeafileProvider: java.lang.NullPointerException: reflect failed. (2)
- Application.onCreate: java.lang.IllegalStateException: Do you forget to initialize XLog? (2)
