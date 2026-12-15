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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Firefox/out/work/rt-headless:/tmp/wide/Firefox/out/work/app.jar)
- droid-crash: start org.mozilla.fenix.HomeActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
- droid-crash: uncaught on Firebase-Messaging-Intent-Handle: java.lang.IllegalStateException: You need to call PushProcessor.install() on your Push instance from Application.onCreate().

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.03 ms, 2 views measured

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start org.mozilla.firefox density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
I/FirebaseInitProvider: FirebaseApp initialization successful
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Firefox/out/work/rt-headless:/tmp/wide/Firefox/out/work/app.jar)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.remotesettings.RemoteSettingsService.<init>(Unknown Source)
	at j4f.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at k4f.a(Unknown Source)
	at org.mozilla.fenix.components.Components.g(Unknown Source)
	at ea3.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getNimbus(Unknown Source)
	at org.mozilla.fenix.components.Components.L(Unknown Source)
	at tb1.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getAnalytics(Unknown Source)
	at org.mozilla.fenix.FenixApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

droid-crash: start org.mozilla.fenix.HomeActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.remotesettings.RemoteSettingsService.<init>(Unknown Source)
	at j4f.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at k4f.a(Unknown Source)
	at org.mozilla.fenix.components.Components.g(Unknown Source)
	at ea3.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getNimbus(Unknown Source)
	at org.mozilla.fenix.components.Components.L(Unknown Source)
	at tb1.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getAnalytics(Unknown Source)
	at org.mozilla.fenix.components.Components.F(Unknown Source)
	at l93.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getCore(Unknown Source)
	at org.mozilla.fenix.perf.StrictModeManager.allowViolation(Unknown Source)
	at org.mozilla.fenix.HomeActivity.attachBaseContext(Unknown Source)
	at android.app.Activity.attach(Activity.java:39)
	at lab.droid.Droid$10.run(Droid.java:171)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Firefox/out/work/rt-headless:/tmp/wide/Firefox/out/work/app.jar) [in thread "main"]
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.remotesettings.RemoteSettingsService.<init>(Unknown Source)
	at j4f.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at k4f.a(Unknown Source)
	at org.mozilla.fenix.components.Components.g(Unknown Source)
	at ea3.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getNimbus(Unknown Source)
	at org.mozilla.fenix.components.Components.L(Unknown Source)
	at tb1.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getAnalytics(Unknown Source)
	at org.mozilla.fenix.FenixApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	... 1 more

droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
I/AbstractFirebasePushService: Got new Firebase token: 1abpus4700000000000000000000000000000000000000000000000000000001
droid-crash: uncaught on Firebase-Messaging-Intent-Handle: java.lang.IllegalStateException: You need to call PushProcessor.install() on your Push instance from Application.onCreate().
	at id2.a(Unknown Source)
	at s4.onNewToken(Unknown Source)
	at com.google.firebase.messaging.FirebaseMessagingService.handleIntent(Unknown Source)
	at hm6.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at fok.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

```
