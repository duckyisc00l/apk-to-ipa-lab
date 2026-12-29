SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.app.ActivityManager.isBackgroundRestricted()
- android.view.WindowManager.addCrossWindowBlurEnabledListener()
- EGL window surface on android.graphics.SurfaceTexture
- android.view.inspector.WindowInspector.getGlobalWindowViews()
- android.content.Context.bindIsolatedService()
- android.view.PixelCopy.request()

## Exploring (taps on the app's screens)
- tap 'Fast' -> nothing changed
- tap 'Telegram' -> nothing changed
- tap 'Switch to night theme' -> the screen changed
- tap 'Switch to day theme' -> the screen changed
- tap 'The world's fastest messaging' -> nothing changed
- tap 'It is free and secure.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 47 views measured
- one-view relayout: 0.14 ms, 35 views measured

## Speed on the bench (taps)
- tap response: median 62.2 ms, worst 1063.7 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)
- GL context ES 2
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start org.telegram.messenger.web density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/GooglePlayServicesUtil: org.telegram.messenger.web requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for lnd is not available: hq2{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-missing: android.app.ActivityManager.isBackgroundRestricted()
droid-missing: android.view.WindowManager.addCrossWindowBlurEnabledListener()
headless: GL context ES 2
droid-missing: EGL window surface on android.graphics.SurfaceTexture
droid-missing: android.view.inspector.WindowInspector.getGlobalWindowViews()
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
droid: widget org_telegram_messenger_ChatsWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 52 ms
droid: widget org_telegram_messenger_ChatsWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 24 ms
droid: widget org_telegram_messenger_ChatsWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 51 ms
droid: widget org_telegram_messenger_ContactsWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 14 ms
droid: widget org_telegram_messenger_ContactsWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 34 ms
droid: widget org_telegram_messenger_ContactsWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 44 ms
droid-missing: android.content.Context.bindIsolatedService()
D/ProfileInstaller: Installing profile for org.telegram.messenger.web
droid-missing: android.view.PixelCopy.request()
```
