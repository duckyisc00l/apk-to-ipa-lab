SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.telecom.ConnectionService.<init>
- android.telecom.PhoneAccountHandle.<init>
- android.telecom.PhoneAccount.builder()

## Exploring (taps on the app's screens)
- tap 'CREATE NEW PROFILE' -> opened InstantOnboardingActivity
- tap 'I ALREADY HAVE A PROFILE' -> opened a dialog
- tap 'Welcome to Delta Chat' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 23 views measured
- one-view relayout: 0.06 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 4.5 ms, worst 43.7 ms over 3 taps
- frame rate after taps: 59.6 fps (2 of 270 frames dropped)

## Notes (system actions)
- GL context ES 2

## Log (last 200 lines)
```
droid: start com.b44t.messenger density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/DeltaChat: ++++++++++++++++++ ApplicationContext.onCreate() ++++++++++++++++++
I/ApplicationContext: Starting event loop
I/DeltaChat: *** KeepAliveService.onCreate()
I/DeltaChat: *** KeepAliveService.onStartCommand()
audio: player /tmp/wide/DeltaChat/out/work/bundle/res/raw/sound_in.wav
audio: player /tmp/wide/DeltaChat/out/work/bundle/res/raw/sound_out.wav
I/ApplicationContext: DcAccounts created
headless: GL context ES 2
I/ApplicationContext: Rpc created
I/ApplicationContext: Number of profiles: 0
I/DeltaChat: [accId=1] src/sql/migrations.rs:2875: Created new database. Migration done from v68.
I/DeltaChat: [accId=1] src/sql/migrations.rs:2877: Database version: v173.
I/DeltaChat: [accId=1] src/sql.rs:270: Opened database "/tmp/wide/DeltaChat/out/headless/data/files/accounts/a1a9a9d8-6c32-4aab-9015-dea894f52345/dc.db".
I/ApplicationContext: DcAccounts initialization complete
W/DeltaChat: [accId=1] deltachat-ffi/src/lib.rs:308: Invalid stock message ID 35
W/DeltaChat: [accId=1] deltachat-ffi/src/lib.rs:308: Invalid stock message ID 119
W/DeltaChat: [accId=1] deltachat-ffi/src/lib.rs:308: Invalid stock message ID 120
W/DeltaChat: [accId=1] deltachat-ffi/src/lib.rs:308: Invalid stock message ID 162
W/DeltaChat: [accId=1] deltachat-ffi/src/lib.rs:308: Invalid stock message ID 201
W/DeltaChat: [accId=1] src/context.rs:531: can not start io on a context that is not configured
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
droid-missing: android.telecom.ConnectionService.<init>
I/s42: hasInvalidBuildVersion: versionSdkInt=[34]
I/s42: hasInvalidBuildVersion: versionSdkInt=[34]
I/s42: hasPlatformV2Apis: versionSdkInt=[34]
droid-missing: android.telecom.PhoneAccountHandle.<init>
droid-missing: android.telecom.PhoneAccount.builder()
I/s42: hasPlatformV2Apis: versionSdkInt=[34]
E/CallCoordinator: Failed to register with Telecom
java.lang.NullPointerException: Cannot invoke "android.telecom.PhoneAccount$Builder.setCapabilities(int)" because "<local4>" is null
	at ko.d(Unknown Source)
	at em.l(Unknown Source)
	at em.<init>(Unknown Source)
	at em.q(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:144)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.boot(Droid.java:144)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:70)

I/ApplicationContext: FCM disabled at build time
I/DeltaChat: +++++++++++ ApplicationContext.onCreate() finished ++++++++++
I/DeltaChat: ++++++++++++++++++ NetworkCallback.onAvailable() #0
I/DeltaChat: ++++++++++++++++++ NetworkCallback.onCapabilitiesChanged() #0
I/DeltaChat: ++++++++++++++++++ NetworkCallback.onLinkPropertiesChanged() #0
I/DeltaChat: ++++++++++++++++++ NetworkCallback.onBlockedStatusChanged(false) #0
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID 43ff67ce-d2e0-46d1-86fb-c0002dc58ae9Job ID 0
W/PassReqBarActivity: onCreate(null)
D/WM-SystemJobScheduler: Scheduling work ID 0344c33c-087e-4315-8c34-2dda7c374c7eJob ID 1
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/ForegroundDetector: ++++++++++++++++++ first onActivityStarted() ++++++++++++++++++
W/DeltaChat: [accId=1] src/context.rs:531: can not start io on a context that is not configured
I/ForegroundDetector: calling maybeNetwork()
I/ForegroundDetector: maybeNetwork() returned
D/ProfileInstaller: Installing profile for com.b44t.messenger
I/ForegroundDetector: ++++++++++++++++++ last onActivityStopped() ++++++++++++++++++
D/ForegroundDetector: background sending check
I/SendingNotifier: onAppBackgrounded()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
I/ForegroundDetector: ++++++++++++++++++ first onActivityStarted() ++++++++++++++++++
W/DeltaChat: [accId=1] src/context.rs:531: can not start io on a context that is not configured
I/ForegroundDetector: calling maybeNetwork()
I/ForegroundDetector: maybeNetwork() returned
I/ForegroundDetector: ++++++++++++++++++ last onActivityStopped() ++++++++++++++++++
D/ForegroundDetector: background sending check
I/SendingNotifier: onAppBackgrounded()
I/ForegroundDetector: ++++++++++++++++++ first onActivityStarted() ++++++++++++++++++
W/DeltaChat: [accId=1] src/context.rs:531: can not start io on a context that is not configured
I/ForegroundDetector: calling maybeNetwork()
I/ForegroundDetector: maybeNetwork() returned
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
