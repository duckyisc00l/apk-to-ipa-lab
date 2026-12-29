SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.telecom.PhoneAccountHandle.<init>
- android.telecom.PhoneAccount$Builder.<init>
- android.telecom.PhoneAccount$Builder.setCapabilities()
- android.telecom.PhoneAccount$Builder.setHighlightColor()
- android.telecom.PhoneAccount$Builder.addSupportedUriScheme()
- android.telecom.PhoneAccount$Builder.build()
- android.telecom.TelecomManager.registerPhoneAccount()
- android.app.BroadcastOptions.makeBasic()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 18 views measured
- one-view relayout: 0.04 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start cx.ring density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/i31: loadNativeLibrary
W/i31: System.loadLibrary
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.telecom.PhoneAccountHandle.<init>
droid-missing: android.telecom.PhoneAccount$Builder.<init>
droid-missing: android.telecom.PhoneAccount$Builder.setCapabilities()
droid-missing: android.telecom.PhoneAccount$Builder.setHighlightColor()
droid-missing: android.telecom.PhoneAccount$Builder.addSupportedUriScheme()
droid-missing: android.telecom.PhoneAccount$Builder.build()
droid-missing: android.telecom.TelecomManager.registerPhoneAccount()
D/a: Registered Telecom API with handle android.telecom.PhoneAccountHandle@2dc4b4c0
D/a: bootstrapDaemon
D/a: bootstrapDaemon: START
I/wx0: Starting daemon ...
I/wx0: DaemonService started
D/a: bootstrapDaemon: At least one camera available. Initializing video...
D/yw: Unmuting. ringtone.
I/DRingService: onCreate
I/v5: setAccountsActive() running… true
I/AndroidSharedServicesService: syncAllAccounts: syncing 0 account(s)
W/a: JobScheduler: scheduling job
W/JamiApplicationUnifiedPush: onCreate()
D/UnifiedPush: DBStore version 1
D/rb: Copied file: ringtones/1 AfroNigeria.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/1 AfroNigeria.opus
D/rb: Copied file: ringtones/10 UrbanTrap.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/10 UrbanTrap.opus
D/rb: Copied file: ringtones/2 AfroNigeria.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/2 AfroNigeria.opus
D/rb: Copied file: ringtones/3 AcousticGuitar.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/3 AcousticGuitar.opus
D/rb: Copied file: ringtones/4 ElectricGuitar.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/4 ElectricGuitar.opus
D/rb: Copied file: ringtones/5 AcousticIndia.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/5 AcousticIndia.opus
D/rb: Copied file: ringtones/6 RingSoft.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/6 RingSoft.opus
D/rb: Copied file: ringtones/7 RingTribal.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/7 RingTribal.opus
D/rb: Copied file: ringtones/8 RingFirefly.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/8 RingFirefly.opus
D/rb: Copied file: ringtones/9 ElectroCloud.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/9 ElectroCloud.opus
W/d50: Loading video devices: found 2
W/d50: JamiServiceJNI.addVideoDevice init 1
D/d50: getCameraInfo: 1 min size: 720x480
D/nx1: setParameters: 1, 17, 640, 480, 30
W/d50: setParameters() 1 17 640 480 30 0
W/d50: JamiServiceJNI.addVideoDevice init 0
D/d50: getCameraInfo: 0 min size: 720x480
D/nx1: setParameters: 0, 17, 640, 480, 30
W/d50: setParameters() 0 17 640 480 30 0
D/d50: getCameraInfo: desktop min size: 720x480
D/d50: fillCameraInfo >> Screen sharing resolution set to: 368x720
D/nx1: setParameters: desktop, 17, 368, 720, 0
W/d50: setParameters() desktop 17 368 720 0 0
W/d50: Found max resolution: 1440x1080
W/d50: onCameraAvailable 0
W/d50: onCameraAvailable 1
D/UnifiedPush: Creating unifiedpush-connector
D/yp3: Package=cx.ring
D/UnifiedPush: Generating WebPushKeys
droid-missing: android.app.BroadcastOptions.makeBasic()
E/JamiApplicationUnifiedPush: Can't start service
java.lang.NullPointerException: Cannot invoke "android.app.BroadcastOptions.setShareIdentityEnabled(boolean)" because "<parameter1>" is null
	at gc.f(Unknown Source)
	at qg4.e(Unknown Source)
	at qg4.d(Unknown Source)
	at yp3.q(Unknown Source)
	at ki2.f(Unknown Source)
	at yp3.t(Unknown Source)
	at yp3.r(Unknown Source)
	at cx.ring.application.a.l(Unknown Source)
	at cx.ring.client.HomeActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/HomeActivity: No conversation Restored
D/HomeActivity: handleIntent: Intent { act=android.intent.action.MAIN cmp=cx.ring/.client.HomeActivity }
D/HomeActivity: onStart
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
I/hx1: connectivityChange() true
D/a: onServiceConnected: cx.ring.service.DRingService
D/a: onServiceConnected: cx.ring.service.DRingService
I/v5: setAccountsActive() running… true
W/cx.ring.service.JamiJobService: onStartJob() android.app.job.JobParameters@3301500b
W/JamiApplicationUnifiedPush: onCreate()
D/UnifiedPush: There was a distributor, but it isn't installed anymore
D/yp3: Package=cx.ring
E/JamiApplicationUnifiedPush: Can't start service
java.lang.NullPointerException: Cannot invoke "android.app.BroadcastOptions.setShareIdentityEnabled(boolean)" because "<parameter1>" is null
	at gc.f(Unknown Source)
	at qg4.e(Unknown Source)
	at qg4.d(Unknown Source)
	at yp3.q(Unknown Source)
	at ki2.f(Unknown Source)
	at yp3.t(Unknown Source)
	at yp3.r(Unknown Source)
	at cx.ring.application.a.l(Unknown Source)
	at cx.ring.service.SyncService.onStartCommand(Unknown Source)
	at lab.droid.Services$2$1.run(Services.java:43)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Services$2.run(Services.java:43)
	at lab.droid.Droid.runOnMain(Droid.java:387)
	at lab.droid.Services.start(Services.java:40)
	at android.content.Context.startForegroundService(Context.java:230)
	at cx.ring.service.JamiJobService.onStartJob(Unknown Source)
	at android.app.job.JobScheduler$4.run(JobScheduler.java:80)
	at lab.droid.Droid.guard(Droid.java:391)
	at android.app.job.JobScheduler.startWith(JobScheduler.java:76)
	at android.app.job.JobScheduler.start(JobScheduler.java:73)
	at android.app.job.JobScheduler.access$600(JobScheduler.java:12)
	at android.app.job.JobScheduler$3.run(JobScheduler.java:69)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

W/JamiApplicationUnifiedPush: onCreate()
D/UnifiedPush: There was a distributor, but it isn't installed anymore
D/yp3: Package=cx.ring
E/JamiApplicationUnifiedPush: Can't start service
java.lang.NullPointerException: Cannot invoke "android.app.BroadcastOptions.setShareIdentityEnabled(boolean)" because "<parameter1>" is null
	at gc.f(Unknown Source)
	at qg4.e(Unknown Source)
	at qg4.d(Unknown Source)
	at yp3.q(Unknown Source)
	at ki2.f(Unknown Source)
	at yp3.t(Unknown Source)
	at yp3.r(Unknown Source)
	at cx.ring.application.a.l(Unknown Source)
	at cx.ring.service.JamiJobService.onStartJob(Unknown Source)
	at android.app.job.JobScheduler$4.run(JobScheduler.java:80)
	at lab.droid.Droid.guard(Droid.java:391)
	at android.app.job.JobScheduler.startWith(JobScheduler.java:76)
	at android.app.job.JobScheduler.start(JobScheduler.java:73)
	at android.app.job.JobScheduler.access$600(JobScheduler.java:12)
	at android.app.job.JobScheduler$3.run(JobScheduler.java:69)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

D/HomeActivity: onStop
D/HomeActivity: onDestroy
W/JamiApplicationUnifiedPush: onCreate()
D/UnifiedPush: There was a distributor, but it isn't installed anymore
D/yp3: Package=cx.ring
E/JamiApplicationUnifiedPush: Can't start service
java.lang.NullPointerException: Cannot invoke "android.app.BroadcastOptions.setShareIdentityEnabled(boolean)" because "<parameter1>" is null
	at gc.f(Unknown Source)
	at qg4.e(Unknown Source)
	at qg4.d(Unknown Source)
	at yp3.q(Unknown Source)
	at ki2.f(Unknown Source)
	at yp3.t(Unknown Source)
	at yp3.r(Unknown Source)
	at cx.ring.application.a.l(Unknown Source)
	at cx.ring.account.AccountWizardActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/DaemonNetworkMonitor: Default network changed to 100
D/ProfileInstaller: Installing profile for cx.ring
W/cx.ring.service.JamiJobService: jobFinished() android.app.job.JobParameters@3301500b
```
