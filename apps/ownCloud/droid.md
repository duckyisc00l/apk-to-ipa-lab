# Android-lite: ownCloud

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 6076 classes
ctorfix: 51 interface-method calls fixed in 37 classes
ctorfix: 939 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 414 with too small a max stack
ctorfix: 942 constructors put back in 892 classes
app classes: 6235 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 26 missing methods rewritten, 4 without helper, 4 classes absent from the rt
java resources: 25 files from the APK added to app.jar
coverage: 98.7% (57284 of 58050 framework uses), 73 missing classes, 240 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.widget.MediaController$MediaPlayerControl (26)
- android.provider.DocumentsContract (23)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.text.PrecomputedText$Params (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.accessibility.CaptioningManager$CaptionStyle (11)
- android.content.AbstractThreadedSyncAdapter (10)
- android.graphics.SurfaceTexture (10)
- android.media.MediaExtractor (9)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.hardware.display.DisplayManager (8)
- android.view.TextureView (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.DatePickerDialog (6)
- android.content.SyncResult (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.system.Os (6)
- android.view.KeyCharacterMap (6)
- android.view.accessibility.CaptioningManager (6)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 112 classes generated (125 overrides inherited from the runtime), 242 members added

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
- android.provider.DocumentsProvider.<init>
- system service restrictions

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.owncloud.android density 3.0 screen 1170x2289
droid-missing: android.provider.DocumentsProvider.<init>
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: system service restrictions
droid-crash: start com.owncloud.android.ui.activity.SplashActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at com.owncloud.android.ui.activity.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for com.owncloud.android
```

## Not covered yet: Android parts the app called while running (calls)
- system service restrictions (2)
- android.provider.DocumentsProvider.<init> (2)

## Errors the runtime caught (the app kept going)
- start com.owncloud.android.ui.activity.SplashActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (2)
