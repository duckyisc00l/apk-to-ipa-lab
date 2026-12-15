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
- droid-crash: Application com.artemchep.keyguard.Main: r0f: Native crypto failed: operation=bootstrap.abi, code=LIBRARY_UNAVAILABLE
- droid-crash: start com.artemchep.keyguard.android.MainActivity: java.lang.ClassCastException: class android.app.Application cannot be cast to class p5d (android.app.Application and p5d are in unnamed module of loader 'app')

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 5 views measured
- one-view relayout: 0.04 ms, 3 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.artemchep.keyguard density 3.0 screen 1170x2289
droid-crash: Application com.artemchep.keyguard.Main: r0f: Native crypto failed: operation=bootstrap.abi, code=LIBRARY_UNAVAILABLE
	at qac.k(Unknown Source)
	at eod.a(Unknown Source)
	at yfm.getValue(Unknown Source)
	at p0f.g(Unknown Source)
	at com.artemchep.keyguard.Main.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at lab.droid.Droid$1.run(Droid.java:65)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:62)
	at lab.droid.headless.Main.main(Main.java:45)

D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
I/DynamiteModule: Considering local module com.google.android.gms.measurement.dynamite:216 and remote module com.google.android.gms.measurement.dynamite:0
I/DynamiteModule: Selected local version of com.google.android.gms.measurement.dynamite
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for psq is not available: tn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for psq is not available: tn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for psq is not available: tn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for psq is not available: tn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
I/FA: App measurement disabled via the manifest
I/FA: App measurement initialized, version: 192000
I/FA: To enable debug logging run: adb shell setprop log.tag.FA VERBOSE
I/FA: To enable faster debug mode event logging run:
  adb shell setprop debug.firebase.analytics.app com.artemchep.keyguard
W/FlagStore: Unable to update local snapshot for com.google.android.gms.measurement#com.artemchep.keyguard, may result in stale flags.
java.util.concurrent.ExecutionException: kwq: 17: 17: API: Phenotype.API is not available on this device. Connection failed with: tn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at g2.h(Unknown Source)
	at g2.get(Unknown Source)
	at v1p.r(Unknown Source)
	at cz6.e(Unknown Source)
	at cz6.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: kwq: 17: 17: API: Phenotype.API is not available on this device. Connection failed with: tn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at nwq.apply(Unknown Source)
	at r0.r(Unknown Source)
	at r0.run(Unknown Source)
	at c47.execute(Unknown Source)
	at g2.g(Unknown Source)
	at g2.a(Unknown Source)
	at rwq.b(Unknown Source)
	at v0r.b(Unknown Source)
	at hn0.run(Unknown Source)
	... 6 more
Caused by: s21: 17: API: Phenotype.API is not available on this device. Connection failed with: tn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at hhf.C(Unknown Source)
	at dcp.a(Unknown Source)
	at ibp.i(Unknown Source)
	at ibp.j(Unknown Source)
	at ibp.o(Unknown Source)
	at ibp.r(Unknown Source)
	at ibp.p(Unknown Source)
	at zda.handleMessage(Unknown Source)
	at android.os.Handler.dispatchMessage(Handler.java:83)
	at android.os.Handler$Task.run(Handler.java:38)
	at android.os.Looper.loop(Looper.java:39)
	at android.os.HandlerThread.run(HandlerThread.java:14)

D/FirebaseSessions: Initializing Firebase Sessions 4.0.1.
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.1 for com.artemchep.keyguard
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
D/FirebaseSessions: No Sessions subscribers. Not listening to lifecycle events.
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/FA: Service invalid
D/FirebaseSessions: Notified CRASHLYTICS of new session 9fcb9de9b3a042039a7b8b3f6b6446ff
I/FirebaseInitProvider: FirebaseApp initialization successful
I/FirebaseCrashlytics: Saved version control info
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/ContextProvider: ContextProvider initialized with context: android.app.Application@34c01041
D/ContextInitProvider: ContextProvider initialized
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/FA: AppMeasurementService is starting up.
droid-crash: start com.artemchep.keyguard.android.MainActivity: java.lang.ClassCastException: class android.app.Application cannot be cast to class p5d (android.app.Application and p5d are in unnamed module of loader 'app')
	at vo3.Y(Unknown Source)
	at is2.j(Unknown Source)
	at es2.a(Unknown Source)
	at yfm.getValue(Unknown Source)
	at is2.onCreate(Unknown Source)
	at com.artemchep.keyguard.android.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-gms: com.google.android.gms.common.internal.IGmsServiceBroker#1 failed: java.lang.SecurityException: Binder invocation to an incorrect interface: com.google.android.gms.ads.identifier.internal.IAdvertisingIdService != com.google.android.gms.common.internal.IGmsServiceBroker
V/FA: onUnbind called for intent. action: com.google.android.gms.measurement.START
D/ProfileInstaller: Installing profile for com.artemchep.keyguard
```
