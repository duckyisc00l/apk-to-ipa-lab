SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ContentResolver.query content://com.brave.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.android.chrome.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.chrome.beta.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.vivaldi.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode

## App errors (first line of each)
- droid-crash: uncaught on Firebase Background Thread #3: java.io.IOException: Bad file descriptor
- droid-crash: uncaught on Firebase Background Thread #2: java.io.IOException: Bad file descriptor
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-aarch64/libjnidispatch.so) not found in resource path ([file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/rt-headless/, file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/app.j
- droid-crash: start com.x8bit.bitwarden.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start com.x8bit.bitwarden density 3.0 screen 1170x2289
D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
D/FirebaseSessions: Initializing Firebase Sessions 4.0.1.
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.1 for com.x8bit.bitwarden
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
D/FirebaseSessions: Init session datastore failed with exception message: Bad file descriptor. Emit fallback session d55e20a665a4486eba10c62f46c3998c
D/FirebaseSessions: Notified CRASHLYTICS of new session d55e20a665a4486eba10c62f46c3998c
droid-crash: uncaught on Firebase Background Thread #3: java.io.IOException: Bad file descriptor
	at androidx.datastore.core.NativeSharedCounter.nativeTruncateFile(Native Method)
	at vn6.invoke(Unknown Source)
	at n4a.getValue(Unknown Source)
	at un6.invokeSuspend(Unknown Source)
	at un6.invoke(Unknown Source)
	at ugd.e(Unknown Source)
	at dde.e(Unknown Source)
	at yn6.c(Unknown Source)
	at rm2.g(Unknown Source)
	at km2.invokeSuspend(Unknown Source)
	at fs0.resumeWith(Unknown Source)
	at z23.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at sa.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [xs9{Cancelling}@25bc549e, fv2@4830bf38]

droid-crash: uncaught on Firebase Background Thread #2: java.io.IOException: Bad file descriptor
	at androidx.datastore.core.NativeSharedCounter.nativeTruncateFile(Native Method)
	at vn6.invoke(Unknown Source)
	at n4a.getValue(Unknown Source)
	at un6.invokeSuspend(Unknown Source)
	at un6.invoke(Unknown Source)
	at ugd.e(Unknown Source)
	at dde.e(Unknown Source)
	at yn6.c(Unknown Source)
	at rm2.g(Unknown Source)
	at km2.invokeSuspend(Unknown Source)
	at fs0.resumeWith(Unknown Source)
	at z23.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at sa.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [xs9{Cancelling}@2814f08f, fv2@4830bf38]

I/FirebaseCrashlytics: Saved version control info
I/FirebaseInitProvider: FirebaseApp initialization successful
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/GooglePlayServicesUtil: com.x8bit.bitwarden requires the Google Play Store, but it is missing.
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/GoogleApiManager: The service for wld is not available: q62{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-aarch64/libjnidispatch.so) not found in resource path ([file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/rt-headless/, file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/app.jar])
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Structure.setAlignType(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.bitwarden.sdk.UniffiRustCallStatus.<init>(Unknown Source)
	at com.bitwarden.sdk.Bitwarden_uniffiKt.initLogger(Unknown Source)
	at yu8.<init>(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at com.x8bit.bitwarden.BitwardenApplication.b(Unknown Source)
	at com.x8bit.bitwarden.BitwardenApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.boot(Droid.java:140)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:66)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: ContentResolver.query content://com.brave.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode
droid-crash: start com.x8bit.bitwarden.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
	at com.sun.jna.Structure.setAlignType(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.bitwarden.sdk.UniffiRustCallStatus.<init>(Unknown Source)
	at com.bitwarden.sdk.Bitwarden_uniffiKt.initLogger(Unknown Source)
	at yu8.<init>(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at xx.a(Unknown Source)
	at c12.onCreate(Unknown Source)
	at b64.onCreate(Unknown Source)
	at zn4.onCreate(Unknown Source)
	at com.x8bit.bitwarden.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:230)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.create(Droid.java:214)
	at lab.droid.Droid$10.run(Droid.java:208)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:130)
	at lab.droid.headless.Main.main(Main.java:66)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-aarch64/libjnidispatch.so) not found in resource path ([file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/rt-headless/, file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/app.jar]) [in thread "main"]
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Structure.setAlignType(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.bitwarden.sdk.UniffiRustCallStatus.<init>(Unknown Source)
	at com.bitwarden.sdk.Bitwarden_uniffiKt.initLogger(Unknown Source)
	at yu8.<init>(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at vj2.a(Unknown Source)
	at vj2.get(Unknown Source)
	at n43.get(Unknown Source)
	at com.x8bit.bitwarden.BitwardenApplication.b(Unknown Source)
	at com.x8bit.bitwarden.BitwardenApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.boot(Droid.java:140)
	at lab.droid.Droid.start(Droid.java:58)
	... 1 more

droid-missing: ContentResolver.query content://com.android.chrome.AutofillThirdPartyModeContentProviderautofill_third_party_mode
droid-missing: ContentResolver.query content://com.chrome.beta.AutofillThirdPartyModeContentProviderautofill_third_party_mode
droid-missing: ContentResolver.query content://com.vivaldi.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
D/ProfileInstaller: Installing profile for com.x8bit.bitwarden
```
