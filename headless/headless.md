SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.content.Context.bindService()

## App errors (first line of each)
- droid-crash: uncaught on Firebase Background Thread #3: java.io.IOException: Bad file descriptor

## Exploring (taps on the app's screens)
- tap 'Keyguard' -> the screen changed
- tap 'Create an encrypted vault wher' -> nothing changed
- tap 'local data will be stored.' -> nothing changed
- tap 'App password' -> nothing changed; keyboard came up, typed text didn't show
- tap 'Must be at least 6' -> nothing changed
- tap 'symbols long' -> nothing changed
- tap 'Create a vault' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 9 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 60.9 ms, worst 75.8 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.artemchep.keyguard density 3.0 screen 1170x2289
D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
D/FirebaseSessions: Initializing Firebase Sessions 4.0.1.
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.1 for com.artemchep.keyguard
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
D/FirebaseSessions: No Sessions subscribers. Not listening to lifecycle events.
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
I/DynamiteModule: Considering local module com.google.android.gms.measurement.dynamite:216 and remote module com.google.android.gms.measurement.dynamite:0
I/DynamiteModule: Selected local version of com.google.android.gms.measurement.dynamite
droid-crash: uncaught on Firebase Background Thread #3: java.io.IOException: Bad file descriptor
	at androidx.datastore.core.NativeSharedCounter.nativeTruncateFile(Native Method)
	at hmf.a(Unknown Source)
	at t8p.getValue(Unknown Source)
	at ns9.w(Unknown Source)
	at ns9.q(Unknown Source)
	at g1s.E(Unknown Source)
	at u2s.i0(Unknown Source)
	at lmf.c(Unknown Source)
	at hn6.w(Unknown Source)
	at hn6.c(Unknown Source)
	at lt6.T(Unknown Source)
	at wm6.w(Unknown Source)
	at aq2.j(Unknown Source)
	at k67.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at jw0.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	Suppressed: c37: [clo{Cancelling}@2243e192, xz6@63add7c9]

D/FirebaseSessions: Init session datastore failed with exception message: Bad file descriptor. Emit fallback session 85a474faa7aa460f8074edd2c388024e
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
D/FirebaseSessions: Notified CRASHLYTICS of new session 85a474faa7aa460f8074edd2c388024e
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for iut is not available: fn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for iut is not available: fn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
I/FirebaseInitProvider: FirebaseApp initialization successful
I/FirebaseCrashlytics: Saved version control info
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for iut is not available: fn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for iut is not available: fn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
I/FA: App measurement disabled via the manifest
I/FA: App measurement initialized, version: 192000
I/FA: To enable debug logging run: adb shell setprop log.tag.FA VERBOSE
I/FA: To enable faster debug mode event logging run:
  adb shell setprop debug.firebase.analytics.app com.artemchep.keyguard
W/FlagStore: Unable to update local snapshot for com.google.android.gms.measurement#com.artemchep.keyguard, may result in stale flags.
java.util.concurrent.ExecutionException: eyt: 17: 17: API: Phenotype.API is not available on this device. Connection failed with: fn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at h2.h(Unknown Source)
	at h2.get(Unknown Source)
	at dxq.x(Unknown Source)
	at kz6.e(Unknown Source)
	at kz6.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: eyt: 17: 17: API: Phenotype.API is not available on this device. Connection failed with: fn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at hyt.apply(Unknown Source)
	at r0.r(Unknown Source)
	at r0.run(Unknown Source)
	at w47.execute(Unknown Source)
	at h2.g(Unknown Source)
	at h2.f(Unknown Source)
	at h2.n(Unknown Source)
	at g4q.g(Unknown Source)
	at kz6.a(Unknown Source)
	at kz6.run(Unknown Source)
	at w47.execute(Unknown Source)
	at fat.b(Unknown Source)
	at elh.b(Unknown Source)
	at y8u.n(Unknown Source)
	at kz6.run(Unknown Source)
	at w47.execute(Unknown Source)
	at fxs.b(Unknown Source)
	at elh.b(Unknown Source)
	at jcp.c(Unknown Source)
	at vds.a(Unknown Source)
	at ads.i(Unknown Source)
	at ads.j(Unknown Source)
	at ads.o(Unknown Source)
	at ads.r(Unknown Source)
	at ads.p(Unknown Source)
	at rua.handleMessage(Unknown Source)
	at android.os.Handler.dispatchMessage(Handler.java:83)
	at android.os.Handler$Task.run(Handler.java:38)
	at android.os.Looper.loop(Looper.java:45)
	at android.os.HandlerThread.run(HandlerThread.java:14)
Caused by: dv0: 17: API: Phenotype.API is not available on this device. Connection failed with: fn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at rxn.m(Unknown Source)
	... 11 more

D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/FA: Service invalid
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/ContextProvider: ContextProvider initialized with context: com.artemchep.keyguard.Main@2654635
D/ContextInitProvider: ContextProvider initialized
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: Conscrypt replaced by the platform TLS
I/SecureStorage: state=ready
droid: Conscrypt replaced by the platform TLS
I/DataStoreStore: Initializing store 'settings' took 125.708071ms
I/DataStoreStore: Initializing store 'master_key' took 117.494350ms
D/WM-SystemJobScheduler: Scheduling work ID 9167b29b-691a-4894-838e-a864002a23e5 (com.artemchep.keyguard.android.downloader.worker.AttachmentDownloadAllWorker), Job ID 0
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
V/FA: AppMeasurementService is starting up.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/FirebaseSessions: App foregrounded on com.artemchep.keyguard
D/FirebaseSessions: Session 85a474faa7aa460f8074edd2c388024e has not backgrounded yet
D/FirebaseSessions: No process data for com.artemchep.keyguard
D/FirebaseSessions: App foregrounded, failed to update data. Message: Bad file descriptor
D/FirebaseSessions: Session 85a474faa7aa460f8074edd2c388024e has not backgrounded yet
W/FA: Callable skipped the worker queue.
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-gms: advertising ID asked for: none on iPhone, answered as a deleted one (zeros, tracking limited)
I/DataStoreStore: Initializing store 'fingerprint' took 1.323288ms
I/BiometricStatus: Strong biometric authentication status: ERROR_NO_HARDWARE
I/UnlockFlow: Fetching the biometric status took 5.294051ms
I/UnlockFlow: Fetching the vault info took 5.960175ms
I/UnlockFlow: Initializing the app took 8.465998ms
droid: Conscrypt replaced by the platform TLS
D/GenerateMasterHashUseCaseImpl: Generated a master hash v0 (Pbkdf2Legacy) in 11.836764ms
D/GenerateMasterKeyUseCaseImpl: Generated a master key v0 (Pbkdf2Legacy) in 1.352873ms
I/SQLiteConnection: Database keying operation returned:0
bench: keyboard up for of0 (input type 0x81, action 2)
bench: keyboard up for of0 (input type 0x81, action 2)
D/ExposedDatabaseManager: Adding 'SshAgentPublicKeyRepository.clear' database lock.
D/ExposedDatabaseManager: Adding 'AutofillIndex.reconcile' database lock.
D/ExposedDatabaseManager: Removing 'SshAgentPublicKeyRepository.clear' database lock.
D/ExposedDatabaseManager: Adding 'GpgPublicKeyRepository.clear' database lock.
D/ExposedDatabaseManager: Removing 'AutofillIndex.reconcile' database lock.
W/CredentialExchangeRegistry: Failed to unregister from credential exchange export: clearExport: no provider dependencies found - please ensure the desired provider dependencies are added
D/ExposedDatabaseManager: Removing 'GpgPublicKeyRepository.clear' database lock.
V/FA: onUnbind called for intent. action: com.google.android.gms.measurement.START
D/ProfileInstaller: Installing profile for com.artemchep.keyguard
droid-missing: android.content.Context.bindService()
W/GmsClient: unable to connect to service: com.google.android.gms.phenotype.service.START on com.google.android.gms
W/GoogleApiManager: Not showing notification since connectionResult is not user-facing: fn5{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
bench: keyboard up for of0 (input type 0x81, action 2)
bench: keyboard up for of0 (input type 0x81, action 2)
I/TemporaryArtifactMaintenance: event=root_deduplicated root=cache duplicateOf=private-temporary
I/TemporaryArtifactMaintenance: event=sweep_result root=android-files attempt=1 maxAttempts=3 status=Complete entriesSeen=4 candidateNames=0 removed=0 skippedYoung=0 skippedBusy=0 skippedUnsafe=0 skippedChanged=0 inspectionFailed=0 removalFailed=0 firstFailureKind=none firstFailureDomain=none firstFailureCode=none retry=false
I/TemporaryArtifactMaintenance: event=sweep_result root=android-downloads attempt=1 maxAttempts=3 status=Complete entriesSeen=0 candidateNames=0 removed=0 skippedYoung=0 skippedBusy=0 skippedUnsafe=0 skippedChanged=0 inspectionFailed=0 removalFailed=0 firstFailureKind=none firstFailureDomain=none firstFailureCode=none retry=false
I/TemporaryArtifactMaintenance: event=sweep_result root=private-temporary attempt=1 maxAttempts=3 status=Complete entriesSeen=1 candidateNames=0 removed=0 skippedYoung=0 skippedBusy=0 skippedUnsafe=0 skippedChanged=0 inspectionFailed=0 removalFailed=0 firstFailureKind=none firstFailureDomain=none firstFailureCode=none retry=false
```
