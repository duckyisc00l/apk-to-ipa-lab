SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- ContentResolver.query content://com.brave.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.android.chrome.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.chrome.beta.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.vivaldi.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/wide/Bitwarden/out/work/app.jar)
- droid-crash: start com.x8bit.bitwarden.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start com.x8bit.bitwarden density 3.0 screen 1170x2289
D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
W/GooglePlayServicesUtil: com.x8bit.bitwarden requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for wld is not available: q62{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
D/FirebaseSessions: Initializing Firebase Sessions 4.0.1.
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.1 for com.x8bit.bitwarden
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
D/FirebaseSessions: Notified CRASHLYTICS of new session ee85e864269042b68da17e5e87217d17
I/FirebaseInitProvider: FirebaseApp initialization successful
I/FirebaseCrashlytics: Saved version control info
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/wide/Bitwarden/out/work/app.jar)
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
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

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
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/wide/Bitwarden/out/work/app.jar) [in thread "main"]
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
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	... 1 more

droid-missing: ContentResolver.query content://com.android.chrome.AutofillThirdPartyModeContentProviderautofill_third_party_mode
droid-missing: ContentResolver.query content://com.chrome.beta.AutofillThirdPartyModeContentProviderautofill_third_party_mode
droid-missing: ContentResolver.query content://com.vivaldi.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode
D/FirebaseSessions: Fetching settings from server.
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
D/FirebaseSessions: Fetched settings: {"app":{"report_upload_variant":2,"native_report_upload_variant":2,"update_required":false,"status":"activated"},"features":{"collect_anrs":true,"collect_reports":true,"collect_metric_kit":false,"collect_build_ids":true,"collect_logged_exceptions":true},"fabric":{"org_id":"661d4c58cbb15cea8f03a999","bundle_id":"com.x8bit.bitwarden"},"on_demand_backoff_step_duration_seconds":60,"on_demand_upload_rate_per_minute":10,"cache_duration":160203,"settings_version":3,"app_quality":{"sampling_rate":1,"sessions_enabled":true,"session_timeout_seconds":1800},"on_demand_thread_recording_suspension_enabled":true,"on_demand_backoff_base":1.2}
D/ProfileInstaller: Installing profile for com.x8bit.bitwarden
```
