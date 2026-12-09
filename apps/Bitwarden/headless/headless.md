SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.Context.getAttributionSource()
- ContentResolver.query content://com.brave.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.android.chrome.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.chrome.beta.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.vivaldi.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode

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
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.0 for com.x8bit.bitwarden
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
I/FirebaseCrashlytics: Saved version control info
D/FirebaseSessions: Initializing Firebase Sessions 4.0.0.
droid-missing: android.content.Context.getAttributionSource()
D/FirebaseSessions: Notified CRASHLYTICS of new session 96c0afa4115243f18b6846285968eeea
W/GooglePlayServicesUtil: com.x8bit.bitwarden requires the Google Play Store, but it is missing.
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
I/FirebaseInitProvider: FirebaseApp initialization successful
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/GoogleApiManager: The service for god is not available: m72{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.jar:/tmp/slf4j-api-2.0.16.jar:/tmp/wide/Bitwarden/out/work/app.jar)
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
	at aw8.<init>(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at com.x8bit.bitwarden.BitwardenApplication.b(Unknown Source)
	at com.x8bit.bitwarden.BitwardenApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start com.x8bit.bitwarden.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
	at com.sun.jna.Structure.setAlignType(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.bitwarden.sdk.UniffiRustCallStatus.<init>(Unknown Source)
	at com.bitwarden.sdk.Bitwarden_uniffiKt.initLogger(Unknown Source)
	at aw8.<init>(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at fy.a(Unknown Source)
	at r12.onCreate(Unknown Source)
	at gy.onCreate(Unknown Source)
	at go4.onCreate(Unknown Source)
	at com.x8bit.bitwarden.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.jar:/tmp/slf4j-api-2.0.16.jar:/tmp/wide/Bitwarden/out/work/app.jar) [in thread "main"]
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
	at aw8.<init>(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at mk2.a(Unknown Source)
	at mk2.get(Unknown Source)
	at e43.get(Unknown Source)
	at com.x8bit.bitwarden.BitwardenApplication.b(Unknown Source)
	at com.x8bit.bitwarden.BitwardenApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	... 1 more

droid-missing: ContentResolver.query content://com.brave.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode
droid-missing: ContentResolver.query content://com.android.chrome.AutofillThirdPartyModeContentProviderautofill_third_party_mode
droid-missing: ContentResolver.query content://com.chrome.beta.AutofillThirdPartyModeContentProviderautofill_third_party_mode
droid-missing: ContentResolver.query content://com.vivaldi.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode
D/FirebaseSessions: Fetching settings from server.
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
D/FirebaseSessions: Fetched settings: {"app":{"report_upload_variant":2,"native_report_upload_variant":2,"update_required":false,"status":"activated"},"features":{"collect_anrs":true,"collect_reports":true,"collect_metric_kit":false,"collect_build_ids":true,"collect_logged_exceptions":true},"fabric":{"org_id":"661d4c58cbb15cea8f03a999","bundle_id":"com.x8bit.bitwarden"},"on_demand_backoff_step_duration_seconds":60,"on_demand_upload_rate_per_minute":10,"cache_duration":155013,"settings_version":3,"app_quality":{"sampling_rate":1,"sessions_enabled":true,"session_timeout_seconds":1800},"on_demand_thread_recording_suspension_enabled":true,"on_demand_backoff_base":1.2}
D/ProfileInstaller: Installing profile for com.x8bit.bitwarden
```
