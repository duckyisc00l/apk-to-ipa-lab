SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: 'boolean com.whatsapp.infra.crash.breakpad.BreakpadManager.setUpBreakpad(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, boolean)'
- droid-crash: start com.whatsapp.registration.app.EULA: java.lang.IllegalStateException: Dependencies are not set. Call setDependencies() first.

## Exploring (taps on the app's screens)
- tap 'Welcome to WhatsApp' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 17 views measured
- one-view relayout: 0.87 ms, 11 views measured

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
I/ProcessNameUtil: isSecondaryProcess/process name: com.whatsapp/processing time: 1 ms
W/SoLoader: Initializing SoLoader: 0
E/SysUtil: Cannot get primaryCpuAbi
java.lang.NoSuchFieldException: primaryCpuAbi
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at X.0CB.A01(Unknown Source)
	at X.0C5.A01(Unknown Source)
	at X.0Bw.A00(Unknown Source)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.onCreate(Unknown Source)
	at X.005.onCreateWithUltralightReady(Unknown Source)
	at X.005.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

W/SysUtil: Falling back to device supported ABIs: [arm64-v8a], nativeLibraryDir: /tmp/wide/WhatsApp/out/work/bundle
I/SoLoader: Recording new base apk path: /tmp/wide/WhatsApp/out/work/bundle/base.apk
Previously recorded 0 base apk paths.
E/SysUtil: Cannot get primaryCpuAbi
java.lang.NoSuchFieldException: primaryCpuAbi
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at X.0CB.A01(Unknown Source)
	at X.SUa.<init>(Unknown Source)
	at X.0C5.A01(Unknown Source)
	at X.0Bw.A00(Unknown Source)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.onCreate(Unknown Source)
	at X.005.onCreateWithUltralightReady(Unknown Source)
	at X.005.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

W/SysUtil: Falling back to device supported ABIs: [arm64-v8a], nativeLibraryDir: /tmp/wide/WhatsApp/out/work/bundle
I/SoLoader: Preparing SO source: DirectorySoSource[root = /vendor/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system_ext/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectApkSoSource[root = [/tmp/wide/WhatsApp/out/work/bundle/base.apk!/lib/arm64-v8a]]
I/SoLoader: Preparing SO source: ApplicationSoSource[DirectorySoSource[root = /tmp/wide/WhatsApp/out/work/bundle flags = 0]]
W/SoLoader: SoLoader initialized: 8
W/SoLoader: Loading superpack on the main thread
W/SoLoader: Running a recovery step for libsuperpack.so due to com.facebook.soloader.SoLoaderDSONotFoundError: couldn't find DSO to load: libsuperpack.so
	existing SO sources: 
		SoSource 0: ApplicationSoSource[DirectorySoSource[root = /tmp/wide/WhatsApp/out/work/bundle flags = 0]]
		SoSource 1: DirectApkSoSource[root = [/tmp/wide/WhatsApp/out/work/bundle/base.apk!/lib/arm64-v8a]]
		SoSource 2: DirectorySoSource[root = /system/lib64 flags = 2]
		SoSource 3: DirectorySoSource[root = /system_ext/lib64 flags = 2]
		SoSource 4: DirectorySoSource[root = /vendor/lib64 flags = 2]
	Native lib dir: /tmp/wide/WhatsApp/out/work/bundle

W/soloader.recovery.CheckBaseApkExists: Base apk exists: /tmp/wide/WhatsApp/out/work/bundle/base.apk
W/SoLoader: Running a recovery step for libsuperpack.so due to com.facebook.soloader.SoLoaderDSONotFoundError: couldn't find DSO to load: libsuperpack.so
	existing SO sources: 
		SoSource 0: ApplicationSoSource[DirectorySoSource[root = /tmp/wide/WhatsApp/out/work/bundle flags = 0]]
		SoSource 1: DirectApkSoSource[root = [/tmp/wide/WhatsApp/out/work/bundle/base.apk!/lib/arm64-v8a]]
		SoSource 2: DirectorySoSource[root = /system/lib64 flags = 2]
		SoSource 3: DirectorySoSource[root = /system_ext/lib64 flags = 2]
		SoSource 4: DirectorySoSource[root = /vendor/lib64 flags = 2]
	Native lib dir: /tmp/wide/WhatsApp/out/work/bundle

E/SoLoader: Checking /data/app missing libraries.
E/SoLoader: Successfully recovered from /data/app disk failure.
W/SoLoader: Running a recovery step for libsuperpack.so due to com.facebook.soloader.SoLoaderDSONotFoundError: couldn't find DSO to load: libsuperpack.so
	existing SO sources: 
		SoSource 0: ApplicationSoSource[DirectorySoSource[root = /tmp/wide/WhatsApp/out/work/bundle flags = 0]]
		SoSource 1: DirectApkSoSource[root = [/tmp/wide/WhatsApp/out/work/bundle/base.apk!/lib/arm64-v8a]]
		SoSource 2: DirectorySoSource[root = /system/lib64 flags = 3]
		SoSource 3: DirectorySoSource[root = /system_ext/lib64 flags = 3]
		SoSource 4: DirectorySoSource[root = /vendor/lib64 flags = 3]
	Native lib dir: /tmp/wide/WhatsApp/out/work/bundle

E/SoLoader: Checking /data/data missing libraries.
E/SoLoader: No libraries missing from unpacking so paths while recovering /data/data failure
W/SoLoader: Running a recovery step for libsuperpack.so due to com.facebook.soloader.SoLoaderDSONotFoundError: couldn't find DSO to load: libsuperpack.so
	existing SO sources: 
		SoSource 0: ApplicationSoSource[DirectorySoSource[root = /tmp/wide/WhatsApp/out/work/bundle flags = 0]]
		SoSource 1: DirectApkSoSource[root = [/tmp/wide/WhatsApp/out/work/bundle/base.apk!/lib/arm64-v8a]]
		SoSource 2: DirectorySoSource[root = /system/lib64 flags = 3]
		SoSource 3: DirectorySoSource[root = /system_ext/lib64 flags = 3]
		SoSource 4: DirectorySoSource[root = /vendor/lib64 flags = 3]
	Native lib dir: /tmp/wide/WhatsApp/out/work/bundle

W/SoLoader: Failed to recover
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: 'boolean com.whatsapp.infra.crash.breakpad.BreakpadManager.setUpBreakpad(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, boolean)'
	at com.whatsapp.infra.crash.breakpad.BreakpadManager.setUpBreakpad(Native Method)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.lambda$installAnrDetector$0$com_whatsapp_app_shell_AbstractAppShellDelegate(Unknown Source)
	at X.0EG.run(Unknown Source)
	at X.0ED.A01(Unknown Source)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.installAnrDetector(Unknown Source)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.onCreate(Unknown Source)
	at X.005.onCreateWithUltralightReady(Unknown Source)
	at X.005.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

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
	at X.04x.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at X.03Y.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: X.02C
	at X.OpL.run(Unknown Source)
	at X.2Gr.A19(Unknown Source)
	at X.Unx.run(Unknown Source)
	at X.02A.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at X.1hG.run(Unknown Source)
	... 1 more

droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
W/SoLoader: Running a recovery step for libwhatsappmerged.so due to com.facebook.soloader.SoLoaderDSONotFoundError: couldn't find DSO to load: libwhatsappmerged.so
	existing SO sources: 
		SoSource 0: ApplicationSoSource[DirectorySoSource[root = /tmp/wide/WhatsApp/out/work/bundle flags = 0]]
		SoSource 1: DirectApkSoSource[root = [/tmp/wide/WhatsApp/out/work/bundle/base.apk!/lib/arm64-v8a]]
		SoSource 2: DirectorySoSource[root = /system/lib64 flags = 3]
		SoSource 3: DirectorySoSource[root = /system_ext/lib64 flags = 3]
		SoSource 4: DirectorySoSource[root = /vendor/lib64 flags = 3]
	Native lib dir: /tmp/wide/WhatsApp/out/work/bundle

W/soloader.recovery.CheckBaseApkExists: Base apk exists: /tmp/wide/WhatsApp/out/work/bundle/base.apk
W/SoLoader: Running a recovery step for libwhatsappmerged.so due to com.facebook.soloader.SoLoaderDSONotFoundError: couldn't find DSO to load: libwhatsappmerged.so
	existing SO sources: 
		SoSource 0: ApplicationSoSource[DirectorySoSource[root = /tmp/wide/WhatsApp/out/work/bundle flags = 0]]
		SoSource 1: DirectApkSoSource[root = [/tmp/wide/WhatsApp/out/work/bundle/base.apk!/lib/arm64-v8a]]
		SoSource 2: DirectorySoSource[root = /system/lib64 flags = 3]
		SoSource 3: DirectorySoSource[root = /system_ext/lib64 flags = 3]
		SoSource 4: DirectorySoSource[root = /vendor/lib64 flags = 3]
	Native lib dir: /tmp/wide/WhatsApp/out/work/bundle

E/SoLoader: Checking /data/app missing libraries.
E/SoLoader: Successfully recovered from /data/app disk failure.
W/SoLoader: Running a recovery step for libwhatsappmerged.so due to com.facebook.soloader.SoLoaderDSONotFoundError: couldn't find DSO to load: libwhatsappmerged.so
	existing SO sources: 
		SoSource 0: ApplicationSoSource[DirectorySoSource[root = /tmp/wide/WhatsApp/out/work/bundle flags = 0]]
		SoSource 1: DirectApkSoSource[root = [/tmp/wide/WhatsApp/out/work/bundle/base.apk!/lib/arm64-v8a]]
		SoSource 2: DirectorySoSource[root = /system/lib64 flags = 3]
		SoSource 3: DirectorySoSource[root = /system_ext/lib64 flags = 3]
		SoSource 4: DirectorySoSource[root = /vendor/lib64 flags = 3]
	Native lib dir: /tmp/wide/WhatsApp/out/work/bundle

E/SoLoader: Checking /data/data missing libraries.
E/SoLoader: No libraries missing from unpacking so paths while recovering /data/data failure
W/SoLoader: Running a recovery step for libwhatsappmerged.so due to com.facebook.soloader.SoLoaderDSONotFoundError: couldn't find DSO to load: libwhatsappmerged.so
	existing SO sources: 
		SoSource 0: ApplicationSoSource[DirectorySoSource[root = /tmp/wide/WhatsApp/out/work/bundle flags = 0]]
		SoSource 1: DirectApkSoSource[root = [/tmp/wide/WhatsApp/out/work/bundle/base.apk!/lib/arm64-v8a]]
		SoSource 2: DirectorySoSource[root = /system/lib64 flags = 3]
		SoSource 3: DirectorySoSource[root = /system_ext/lib64 flags = 3]
		SoSource 4: DirectorySoSource[root = /vendor/lib64 flags = 3]
	Native lib dir: /tmp/wide/WhatsApp/out/work/bundle

W/SoLoader: Failed to recover
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start com.whatsapp.registration.app.EULA: java.lang.IllegalStateException: Dependencies are not set. Call setDependencies() first.
	at com.whatsapp.wamsys.JniBridge.getInstance(Unknown Source)
	at X.1fw.A00(Unknown Source)
	at X.040.A02(Unknown Source)
	at X.040.A01(Unknown Source)
	at X.0eq.<init>(Unknown Source)
	at X.1fw.A00(Unknown Source)
	at X.048.A03(Unknown Source)
	at X.048.A02(Unknown Source)
	at X.0lK.<init>(Unknown Source)
	at X.1fw.A00(Unknown Source)
	at X.048.A03(Unknown Source)
	at X.048.A02(Unknown Source)
	at X.0l7.<init>(Unknown Source)
	at X.1fw.A00(Unknown Source)
	at X.048.A03(Unknown Source)
	at X.048.A02(Unknown Source)
	at X.0ii.<init>(Unknown Source)
	at X.1fw.A00(Unknown Source)
	at X.048.A03(Unknown Source)
	at X.048.A02(Unknown Source)
	at X.1fw.A00(Unknown Source)
	at X.040.A02(Unknown Source)
	at X.040.A01(Unknown Source)
	at X.Lu5.<init>(Unknown Source)
	at X.Lrh.A00(Unknown Source)
	at X.1fw.A00(Unknown Source)
	at X.048.A03(Unknown Source)
	at X.048.A02(Unknown Source)
	at X.04C.get(Unknown Source)
	at X.04C.BIE(Unknown Source)
	at X.Lrd.A0n(Unknown Source)
	at com.whatsapp.registration.app.EULA.A05(Unknown Source)
	at com.whatsapp.registration.app.EULA.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

W/LOTTIE: Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().
droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
droid-gms: Install Referrer: no Play referrer on iPhone; reported as an organic App Store install
W/LOTTIE: Animation contains merge paths but they are disabled.
droid: job service com.whatsapp.infra.push.RegistrationIntentService not created
```
