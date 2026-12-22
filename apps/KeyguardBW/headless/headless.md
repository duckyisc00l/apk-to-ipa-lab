SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application com.artemchep.keyguard.Main: l3f: Native crypto failed: operation=bootstrap.abi, code=LIBRARY_UNAVAILABLE
- droid-crash: start com.artemchep.keyguard.android.MainActivity: java.lang.ClassCastException: class android.app.Application cannot be cast to class j8d (android.app.Application and j8d are in unnamed module of loader 'app')

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 3 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.artemchep.keyguard density 3.0 screen 1170x2289
droid-crash: Application com.artemchep.keyguard.Main: l3f: Native crypto failed: operation=bootstrap.abi, code=LIBRARY_UNAVAILABLE
	at jdc.k(Unknown Source)
	at ard.a(Unknown Source)
	at uim.getValue(Unknown Source)
	at j3f.g(Unknown Source)
	at com.artemchep.keyguard.Main.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at lab.droid.Droid$2.run(Droid.java:102)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:99)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
D/FirebaseSessions: Initializing Firebase Sessions 4.0.1.
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.1 for com.artemchep.keyguard
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
I/DynamiteModule: Considering local module com.google.android.gms.measurement.dynamite:216 and remote module com.google.android.gms.measurement.dynamite:0
I/DynamiteModule: Selected local version of com.google.android.gms.measurement.dynamite
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
D/FirebaseSessions: No Sessions subscribers. Not listening to lifecycle events.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
D/FirebaseSessions: Notified CRASHLYTICS of new session 0b298c4aef754929801a354615c62f8e
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for dwq is not available: uq5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for dwq is not available: uq5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
I/FirebaseInitProvider: FirebaseApp initialization successful
I/FirebaseCrashlytics: Saved version control info
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for dwq is not available: uq5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for dwq is not available: uq5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
I/FA: App measurement disabled via the manifest
I/FA: App measurement initialized, version: 192000
I/FA: To enable debug logging run: adb shell setprop log.tag.FA VERBOSE
I/FA: To enable faster debug mode event logging run:
  adb shell setprop debug.firebase.analytics.app com.artemchep.keyguard
W/FlagStore: Unable to update local snapshot for com.google.android.gms.measurement#com.artemchep.keyguard, may result in stale flags.
java.util.concurrent.ExecutionException: yzq: 17: 17: API: Phenotype.API is not available on this device. Connection failed with: uq5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at g2.h(Unknown Source)
	at g2.get(Unknown Source)
	at y1j.x(Unknown Source)
	at b27.e(Unknown Source)
	at b27.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: yzq: 17: 17: API: Phenotype.API is not available on this device. Connection failed with: uq5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at b0r.apply(Unknown Source)
	at r0.r(Unknown Source)
	at r0.run(Unknown Source)
	at c77.execute(Unknown Source)
	at g2.g(Unknown Source)
	at g2.a(Unknown Source)
	at f0r.b(Unknown Source)
	at g4r.b(Unknown Source)
	at fp0.run(Unknown Source)
	... 6 more
Caused by: q41: 17: API: Phenotype.API is not available on this device. Connection failed with: uq5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at cec.z(Unknown Source)
	at ofp.a(Unknown Source)
	at tep.i(Unknown Source)
	at tep.j(Unknown Source)
	at tep.o(Unknown Source)
	at tep.r(Unknown Source)
	at tep.p(Unknown Source)
	at sga.handleMessage(Unknown Source)
	at android.os.Handler.dispatchMessage(Handler.java:83)
	at android.os.Handler$Task.run(Handler.java:38)
	at android.os.Looper.loop(Looper.java:45)
	at android.os.HandlerThread.run(HandlerThread.java:14)

D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/FA: Service invalid
D/ContextProvider: ContextProvider initialized with context: android.app.Application@db57326
D/ContextInitProvider: ContextProvider initialized
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/FA: AppMeasurementService is starting up.
droid-crash: start com.artemchep.keyguard.android.MainActivity: java.lang.ClassCastException: class android.app.Application cannot be cast to class j8d (android.app.Application and j8d are in unnamed module of loader 'app')
	at c3o.M(Unknown Source)
	at hv2.j(Unknown Source)
	at dv2.a(Unknown Source)
	at uim.getValue(Unknown Source)
	at hv2.onCreate(Unknown Source)
	at com.artemchep.keyguard.android.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

W/FA: Callable skipped the worker queue.
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-gms: advertising ID asked for: none on iPhone, answered as a deleted one (zeros, tracking limited)
D/ProfileInstaller: Installing profile for com.artemchep.keyguard
V/FA: onUnbind called for intent. action: com.google.android.gms.measurement.START
```
