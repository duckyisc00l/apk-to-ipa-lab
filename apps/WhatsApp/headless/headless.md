SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- vector drawable that wasn't turned into an image at build time

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: 'boolean com.whatsapp.infra.crash.breakpad.BreakpadManager.setUpBreakpad(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, boolean)'
- droid-crash: start com.whatsapp.registration.app.EULA: java.lang.IllegalStateException: Dependencies are not set. Call setDependencies() first.

## Exploring (taps on the app's screens)
- tap 'Welcome to WhatsApp' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 17 views measured
- one-view relayout: 0.61 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 1.3 ms, worst 1.3 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start com.whatsapp density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ProcessNameUtil: getMyProcessName
I/ProcessNameUtil: isSecondaryProcess/process name: com.whatsapp/processing time: 0 ms
W/SoLoader: Initializing SoLoader: 0
I/SoLoader: Recording new base apk path: /tmp/wide/WhatsApp/out/work/bundle/base.apk
Previously recorded 0 base apk paths.
I/SoLoader: Preparing SO source: DirectorySoSource[root = /vendor/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system_ext/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectApkSoSource[root = [/tmp/wide/WhatsApp/out/work/bundle/base.apk!/lib/arm64-v8a]]
I/SoLoader: Preparing SO source: ApplicationSoSource[DirectorySoSource[root = /tmp/wide/WhatsApp/out/work/bundle flags = 0]]
W/SoLoader: SoLoader initialized: 8
W/SoLoader: Loading superpack on the main thread
W/SoLoader: Running a recovery step for libsuperpack.so due to com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /tmp/wide/WhatsApp/out/work/bundle/libsuperpack.so: /tmp/wide/WhatsApp/out/work/bundle/libsuperpack.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform) (soName: libsuperpack.so)
W/soloader.recovery.CheckBaseApkExists: Base apk exists: /tmp/wide/WhatsApp/out/work/bundle/base.apk
W/SoLoader: Running a recovery step for libsuperpack.so due to com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /tmp/wide/WhatsApp/out/work/bundle/libsuperpack.so: /tmp/wide/WhatsApp/out/work/bundle/libsuperpack.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform) (soName: libsuperpack.so)
E/SoLoader: Checking /data/app missing libraries.
E/SoLoader: Successfully recovered from /data/app disk failure.
W/SoLoader: Running a recovery step for libsuperpack.so due to com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /tmp/wide/WhatsApp/out/work/bundle/libsuperpack.so: /tmp/wide/WhatsApp/out/work/bundle/libsuperpack.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform) (soName: libsuperpack.so)
E/SoLoader: Checking /data/data missing libraries.
E/SoLoader: No libraries missing from unpacking so paths while recovering /data/data failure
E/SoLoader: Reunpacking NonApk UnpackingSoSources due to com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /tmp/wide/WhatsApp/out/work/bundle/libsuperpack.so: /tmp/wide/WhatsApp/out/work/bundle/libsuperpack.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform) (soName: libsuperpack.so), retrying for specific library libsuperpack.so
W/SoLoader: Running a recovery step for libsuperpack.so due to com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /tmp/wide/WhatsApp/out/work/bundle/libsuperpack.so: /tmp/wide/WhatsApp/out/work/bundle/libsuperpack.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform) (soName: libsuperpack.so)
W/SoLoader: Running a recovery step for libsuperpack.so due to com.facebook.soloader.SoLoaderULError: java.lang.UnsatisfiedLinkError: /tmp/wide/WhatsApp/out/work/bundle/libsuperpack.so: /tmp/wide/WhatsApp/out/work/bundle/libsuperpack.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform) (soName: libsuperpack.so)
W/SoLoader: Failed to recover
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: 'boolean com.whatsapp.infra.crash.breakpad.BreakpadManager.setUpBreakpad(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, boolean)'
	at com.whatsapp.infra.crash.breakpad.BreakpadManager.setUpBreakpad(Native Method)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.lambda$installAnrDetector$0$com_whatsapp_app_shell_AbstractAppShellDelegate(Unknown Source)
	at X.1hF.run(Unknown Source)
	at X.0EP.A01(Unknown Source)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.installAnrDetector(Unknown Source)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.onCreate(Unknown Source)
	at X.005.onCreateWithUltralightReady(Unknown Source)
	at X.005.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatDelegate: You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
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
W/Firebase-Installations: Firebase options used while communicating with Firebase server APIs: AIzaSyCGOJbGQ95SWrXxl8wk-_cRQZcJl42bvDU, whatsapp-messenger, 1:293955441834:android:7373a2d0bdfa3228
E/Firebase-Installations: Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.
E/FirebaseMessaging: Failed to get FIS auth token
java.util.concurrent.ExecutionException: X.02C
	at com.google.android.gms.tasks.Tasks.await(Unknown Source)
	at X.03O.A00(Unknown Source)
	at com.google.firebase.messaging.FirebaseMessaging.A04(Unknown Source)
	at X.04w.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at X.03Y.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: X.02C
	at X.PH4.run(Unknown Source)
	at X.3mk.A1H(Unknown Source)
	at X.Uen.run(Unknown Source)
	at X.02A.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at X.1h9.run(Unknown Source)
	... 1 more

droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start com.whatsapp.registration.app.EULA: java.lang.IllegalStateException: Dependencies are not set. Call setDependencies() first.
	at com.whatsapp.wamsys.JniBridge.getInstance(Unknown Source)
	at X.1fp.A00(Unknown Source)
	at X.03z.A02(Unknown Source)
	at X.03z.A01(Unknown Source)
	at X.0hw.<init>(Unknown Source)
	at X.1fp.A00(Unknown Source)
	at X.048.A03(Unknown Source)
	at X.048.A02(Unknown Source)
	at X.0nB.<init>(Unknown Source)
	at X.1fp.A00(Unknown Source)
	at X.048.A03(Unknown Source)
	at X.048.A02(Unknown Source)
	at X.0ms.<init>(Unknown Source)
	at X.1fp.A00(Unknown Source)
	at X.048.A03(Unknown Source)
	at X.048.A02(Unknown Source)
	at X.0m7.<init>(Unknown Source)
	at X.1fp.A00(Unknown Source)
	at X.048.A03(Unknown Source)
	at X.048.A02(Unknown Source)
	at X.1fp.A00(Unknown Source)
	at X.03z.A02(Unknown Source)
	at X.03z.A01(Unknown Source)
	at com.whatsapp.registration.registrationmessagehandler.RegistrationManager.<init>(Unknown Source)
	at X.ML1.A00(Unknown Source)
	at X.1fp.A00(Unknown Source)
	at X.048.A03(Unknown Source)
	at X.048.A02(Unknown Source)
	at X.04C.get(Unknown Source)
	at X.04C.BJA(Unknown Source)
	at X.MKw.A0m(Unknown Source)
	at com.whatsapp.registration.app.EULA.A0X(Unknown Source)
	at com.whatsapp.registration.app.EULA.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

W/LOTTIE: Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().
droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
droid-gms: Install Referrer: no Play referrer on iPhone; reported as an organic App Store install
W/LOTTIE: Animation contains merge paths but they are disabled.
droid: job service com.whatsapp.infra.push.RegistrationIntentService not created
droid: 3 widget provider(s) drawing their iPhone widgets
droid-missing: vector drawable that wasn't turned into an image at build time
droid: widget com_whatsapp_metaai_ui_widget_MetaAiAppWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 50 ms
droid: widget com_whatsapp_metaai_ui_widget_MetaAiAppWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 26 ms
droid: widget com_whatsapp_metaai_ui_widget_MetaAiAppWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 43 ms
droid: widget com_whatsapp_appwidget_WidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 27 ms
droid: widget com_whatsapp_appwidget_WidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 22 ms
droid: widget com_whatsapp_appwidget_WidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 40 ms
droid: widget com_whatsapp_consumer_widget_StatusOnlyWidgetProvider-small drawn 510x510 px, 3 place(s) to tap, in 18 ms
droid: widget com_whatsapp_consumer_widget_StatusOnlyWidgetProvider-medium drawn 1092x510 px, 3 place(s) to tap, in 23 ms
droid: widget com_whatsapp_consumer_widget_StatusOnlyWidgetProvider-large drawn 1092x1146 px, 3 place(s) to tap, in 42 ms
```
