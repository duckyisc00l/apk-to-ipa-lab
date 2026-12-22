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
- droid-crash: Application.onCreate: java.lang.RuntimeException: can't load native libraries arm64-v8a lookup folder arm64-v8a
- droid-crash: start org.telegram.ui.LaunchActivity: java.lang.UnsatisfiedLinkError: 'int org.telegram.tgnet.ConnectionsManager.native_isTestBackend(int)'

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start org.telegram.messenger.web density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
W/GooglePlayServicesUtil: org.telegram.messenger.web requires the Google Play Store, but it is missing.
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/GoogleApiManager: The service for lnd is not available: hq2{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.RuntimeException: can't load native libraries arm64-v8a lookup folder arm64-v8a
	at org.telegram.messenger.a.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-crash: start org.telegram.ui.LaunchActivity: java.lang.UnsatisfiedLinkError: 'int org.telegram.tgnet.ConnectionsManager.native_isTestBackend(int)'
	at org.telegram.tgnet.ConnectionsManager.native_isTestBackend(Native Method)
	at d97.<init>(Unknown Source)
	at d97.s1(Unknown Source)
	at d97.e1(Unknown Source)
	at s76.<init>(Unknown Source)
	at s76.D0(Unknown Source)
	at org.telegram.messenger.a.u(Unknown Source)
	at org.telegram.ui.LaunchActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

W/Firebase-Installations: Error when communicating with the Firebase Installations server API. HTTP response: [403 Forbidden: {
  "error": {
    "code": 403,
    "message": "Permission denied on the service.",
    "status": "PERMISSION_DENIED",
    "details": [
      {
        "@type": "type.googleapis.com/google.rpc.ErrorInfo",
        "reason": "ACCESS_DENIED",
        "domain": "googleapis.com",
        "metadata": {
          "service": "firebaseinstallations.googleapis.com"
        }
      },
      {
        "@type": "type.googleapis.com/google.rpc.LocalizedMessage",
        "locale": "en-US",
        "message": "Permission denied on the service."
      }
    ]
  }
}
]
W/Firebase-Installations: Firebase options used while communicating with Firebase server APIs: AIzaSyA-t0jLPjUt2FxrA8VPK2EiYHcYcboIR6k, tmessages2, 1:760348033671:android:7396e651423888c3f66e22
E/Firebase-Installations: Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.
E/FirebaseMessaging: Failed to get FIS auth token
java.util.concurrent.ExecutionException: oe4
	at com.google.android.gms.tasks.Tasks.zza(Unknown Source)
	at com.google.android.gms.tasks.Tasks.await(Unknown Source)
	at pp.m(Unknown Source)
	at kj2.v(Unknown Source)
	at com.google.firebase.messaging.FirebaseMessaging.a(Unknown Source)
	at no0.b(Unknown Source)
	at no0.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at cq9.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: oe4
	at le4.run(Unknown Source)
	at cq9.run(Unknown Source)
	at io4.c(Unknown Source)
	at io4.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at ms2.run(Unknown Source)
	... 1 more

droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
droid: 2 widget provider(s) drawing their iPhone widgets
droid: widget list org.telegram.messenger.ChatsWidgetService: java.lang.UnsatisfiedLinkError: 'int org.telegram.tgnet.ConnectionsManager.native_isTestBackend(int)'
droid: widget org_telegram_messenger_ChatsWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 37 ms
droid: widget list org.telegram.messenger.ChatsWidgetService: java.lang.NoClassDefFoundError: Could not initialize class gkb
droid: widget org_telegram_messenger_ChatsWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 12 ms
droid: widget list org.telegram.messenger.ChatsWidgetService: java.lang.NoClassDefFoundError: Could not initialize class gkb
droid: widget org_telegram_messenger_ChatsWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 29 ms
droid: widget list org.telegram.messenger.ContactsWidgetService: java.lang.NoClassDefFoundError: Could not initialize class gkb
droid: widget org_telegram_messenger_ContactsWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 6 ms
droid: widget list org.telegram.messenger.ContactsWidgetService: java.lang.NoClassDefFoundError: Could not initialize class gkb
droid: widget org_telegram_messenger_ContactsWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 11 ms
droid: widget list org.telegram.messenger.ContactsWidgetService: java.lang.NoClassDefFoundError: Could not initialize class gkb
droid: widget org_telegram_messenger_ContactsWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 25 ms
D/ProfileInstaller: Installing profile for org.telegram.messenger.web
```
