SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.Context.getAttributionSource()
- android.content.pm.PackageManager.isInstantApp()
- system service appops

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 3 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.artemchep.keyguard density 3.0 screen 1170x2289
droid: application class com.artemchep.keyguard.Main failed: wre: Native crypto failed: operation=bootstrap.abi, code=LIBRARY_UNAVAILABLE
D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.1 for com.artemchep.keyguard
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
I/DynamiteModule: Considering local module com.google.android.gms.measurement.dynamite:216 and remote module com.google.android.gms.measurement.dynamite:0
I/DynamiteModule: Selected local version of com.google.android.gms.measurement.dynamite
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
droid-missing: android.content.Context.getAttributionSource()
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for vdq is not available: hh5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for vdq is not available: hh5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
droid-missing: android.content.pm.PackageManager.isInstantApp()
I/FA: App measurement disabled via the manifest
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for vdq is not available: hh5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for vdq is not available: hh5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
I/FA: App measurement initialized, version: 192000
I/FA: To enable debug logging run: adb shell setprop log.tag.FA VERBOSE
E/FA: Could not find SystemProperties class: java.lang.ClassNotFoundException: android.os.SystemProperties: l7p.U(Unknown Source)
I/FA: To enable faster debug mode event logging run:
  adb shell setprop debug.firebase.analytics.app com.artemchep.keyguard
W/FlagStore: Unable to update local snapshot for com.google.android.gms.measurement#com.artemchep.keyguard, may result in stale flags.
java.util.concurrent.ExecutionException: rhq: 17: 17: API: Phenotype.API is not available on this device. Connection failed with: hh5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at g2.h(Unknown Source)
	at g2.get(Unknown Source)
	at u2c.o(Unknown Source)
	at ms6.e(Unknown Source)
	at ms6.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: rhq: 17: 17: API: Phenotype.API is not available on this device. Connection failed with: hh5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at uhq.apply(Unknown Source)
	at r0.r(Unknown Source)
	at r0.run(Unknown Source)
	at jx6.execute(Unknown Source)
	at g2.g(Unknown Source)
	at g2.f(Unknown Source)
	at g2.n(Unknown Source)
	at x0l.g(Unknown Source)
	at ms6.a(Unknown Source)
	at ms6.run(Unknown Source)
	at jx6.execute(Unknown Source)
	at rtp.a(Unknown Source)
	at m4f.b(Unknown Source)
	at nsq.n(Unknown Source)
	at ms6.run(Unknown Source)
	at jx6.execute(Unknown Source)
	at ahp.a(Unknown Source)
	at m4f.b(Unknown Source)
	at n5m.c(Unknown Source)
	at ixo.a(Unknown Source)
	at owo.i(Unknown Source)
	at owo.j(Unknown Source)
	at owo.o(Unknown Source)
	at owo.r(Unknown Source)
	at owo.p(Unknown Source)
	at i6a.handleMessage(Unknown Source)
	at android.os.Handler.dispatchMessage(Handler.java:77)
	at android.os.Handler$Task.run(Handler.java:32)
	at android.os.Looper.loop(Looper.java:39)
	at android.os.HandlerThread.run(HandlerThread.java:14)
Caused by: q21: 17: API: Phenotype.API is not available on this device. Connection failed with: hh5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at msi.m(Unknown Source)
	... 11 more

E/FA: Error obtaining certificate: java.security.cert.CertificateException: Could not parse certificate: java.io.IOException: Empty input: xhq.B0(Unknown Source)
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/FA: Service invalid
E/FA: Error obtaining certificate: java.security.cert.CertificateException: Could not parse certificate: java.io.IOException: Empty input: xhq.B0(Unknown Source)
I/FirebaseCrashlytics: Saved version control info
D/FirebaseSessions: Initializing Firebase Sessions 4.0.1.
I/FirebaseInitProvider: FirebaseApp initialization successful
D/FirebaseSessions: No Sessions subscribers. Not listening to lifecycle events.
D/FirebaseSessions: Notified CRASHLYTICS of new session ba417a24a67e4a5086f1957ae5db0aa5
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/ContextProvider: ContextProvider initialized with context: android.app.Application@69e153c5
D/ContextInitProvider: ContextProvider initialized
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start com.artemchep.keyguard.android.MainActivity: java.lang.ClassCastException: class android.app.Application cannot be cast to class ywc (android.app.Application and ywc are in unnamed module of loader 'app')
	at tmi.z(Unknown Source)
	at lm2.j(Unknown Source)
	at hm2.a(Unknown Source)
	at z1m.getValue(Unknown Source)
	at lm2.onCreate(Unknown Source)
	at com.artemchep.keyguard.android.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

V/FA: AppMeasurementService is starting up.
droid-missing: system service appops
E/FA: Task exception while flushing queue: java.lang.NullPointerException: context.getSystemService(Context.APP_OPS_SERVICE) is null: lln.R(Unknown Source)
E/FA: Task exception while flushing queue: java.lang.NullPointerException: context.getSystemService(Context.APP_OPS_SERVICE) is null: lln.R(Unknown Source)
D/ProfileInstaller: Installing profile for com.artemchep.keyguard
V/FA: onUnbind called for intent. action: com.google.android.gms.measurement.START
```
