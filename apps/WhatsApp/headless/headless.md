SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.app.Activity.setRecentsScreenshotEnabled()
- android.widget.TextView.getMaxWidth()
- android.view.View.invalidateOutline()
- android.graphics.Paint.isFakeBoldText()
- android.widget.TextView.getMinWidth()
- android.content.Intent.setExtrasClassLoader()
- android.content.Intent.setSelector()
- android.app.ActivityOptions.makeBasic()
- android.app.job.JobServiceEngine.<init>

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 19 views measured
- one-view relayout: 0.07 ms, 9 views measured

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start com.whatsapp density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
droid: provider com.whatsapp.accesslibraryprovider.provider.FamilyAppsUserValuesProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.accesslibraryprovider.credentials.FamilyAppsCredentialsProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.accountlinking.ipc.handler.quicksends.QuickSendsContactsProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.orbitmessages.OrbitMessagesProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.orbitsso.OrbitSsoProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
droid: provider com.whatsapp.pixel.besties.provider.PixelBestiesApiContentProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid: provider com.whatsapp.stickers.command.StickerCommandProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.stickers.ui.storage.WhitelistPackQueryContentProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.stickers.submission.StickerPackSubmissionProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.facebook.secure.fileprovider.SecureFileProvider not created: java.lang.IncompatibleClassChangeError: class X.04w overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.registration.directmigration.MigrationContentProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.registration.directmigration.DirectMigrationContentProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ProcessNameUtil: getMyProcessName
I/ProcessNameUtil: isSecondaryProcess/process name: com.whatsapp/processing time: 0 ms
W/SoLoader: Initializing SoLoader: 0
E/SysUtil: Cannot get primaryCpuAbi
java.lang.NoSuchFieldException: primaryCpuAbi
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at X.0CO.A01(Unknown Source)
	at X.0C4.A01(Unknown Source)
	at X.0C0.A00(Unknown Source)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.onCreate(Unknown Source)
	at X.005.onCreateWithUltralightReady(Unknown Source)
	at X.005.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

W/SysUtil: Falling back to device supported ABIs: [arm64-v8a], nativeLibraryDir: /tmp/wide/WhatsApp/out/work/bundle
I/SoLoader: Recording new base apk path: /tmp/wide/WhatsApp/out/work/bundle
Previously recorded 0 base apk paths.
E/SysUtil: Cannot get primaryCpuAbi
java.lang.NoSuchFieldException: primaryCpuAbi
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at X.0CO.A01(Unknown Source)
	at X.Mrc.<init>(Unknown Source)
	at X.0C4.A01(Unknown Source)
	at X.0C0.A00(Unknown Source)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.onCreate(Unknown Source)
	at X.005.onCreateWithUltralightReady(Unknown Source)
	at X.005.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

W/SysUtil: Falling back to device supported ABIs: [arm64-v8a], nativeLibraryDir: /tmp/wide/WhatsApp/out/work/bundle
I/SoLoader: Preparing SO source: DirectorySoSource[root = /vendor/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system_ext/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectApkSoSource[root = [/tmp/wide/WhatsApp/out/work/bundle!/lib/arm64-v8a]]
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: 'boolean com.whatsapp.infra.crash.breakpad.BreakpadManager.setUpBreakpad(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, boolean)'
	at com.whatsapp.infra.crash.breakpad.BreakpadManager.setUpBreakpad(Native Method)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.lambda$installAnrDetector$0$com_whatsapp_app_shell_AbstractAppShellDelegate(Unknown Source)
	at X.0EB.run(Unknown Source)
	at X.0E8.A01(Unknown Source)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.installAnrDetector(Unknown Source)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.onCreate(Unknown Source)
	at X.005.onCreateWithUltralightReady(Unknown Source)
	at X.005.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.app.Activity.setRecentsScreenshotEnabled()
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatDelegate: You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.widget.TextView.getMaxWidth()
droid-missing: android.view.View.invalidateOutline()
droid-missing: android.graphics.Paint.isFakeBoldText()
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
java.util.concurrent.ExecutionException: X.02Z
	at com.google.android.gms.tasks.Tasks.await(Unknown Source)
	at X.03l.A00(Unknown Source)
	at com.google.firebase.messaging.FirebaseMessaging.A04(Unknown Source)
	at X.05G.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at X.03v.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: X.02Z
	at X.Orq.run(Unknown Source)
	at X.5YH.A1M(Unknown Source)
	at X.RuO.run(Unknown Source)
	at X.02X.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at X.1iK.run(Unknown Source)
	... 1 more

droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatDelegate: You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.widget.TextView.getMinWidth()
droid-missing: android.content.Intent.setExtrasClassLoader()
droid-missing: android.content.Intent.setSelector()
droid-missing: android.app.ActivityOptions.makeBasic()
droid-crash: Handler: java.lang.NullPointerException: Cannot invoke "android.app.ActivityOptions.setShareIdentityEnabled(boolean)" because "<local2>" is null
	at X.0bk.A00(Unknown Source)
	at X.0bk.A0A(Unknown Source)
	at X.1ys.A15(Unknown Source)
	at X.ET9.run(Unknown Source)
	at X.3Jr.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:32)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
droid-missing: android.app.job.JobServiceEngine.<init>
droid: job service com.whatsapp.infra.push.RegistrationIntentService not created
```
