SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'with Bitwarden' -> nothing changed
- tap 'Authenticator' -> nothing changed
- tap 'Get verification codes for all' -> nothing changed
- tap 'support 2-step verification.' -> nothing changed
- tap 'Continue' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.12 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 14.2 ms, worst 53.7 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start com.bitwarden.authenticator density 3.0 screen 1170x2289
D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.1 for com.bitwarden.authenticator
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
I/FirebaseCrashlytics: Saved version control info
D/FirebaseSessions: Initializing Firebase Sessions 4.0.1.
D/FirebaseSessions: Notified CRASHLYTICS of new session db2be161bede4a3d9fe8d4005f428009
I/FirebaseInitProvider: FirebaseApp initialization successful
W/GooglePlayServicesUtil: com.bitwarden.authenticator requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for jo6 is not available: k21{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/FirebaseSessions: App foregrounded on com.bitwarden.authenticator
D/FirebaseSessions: Session db2be161bede4a3d9fe8d4005f428009 has not backgrounded yet
D/FirebaseSessions: No process data for com.bitwarden.authenticator
D/FirebaseSessions: Session a0577fc690a3432e9d567da2b0a4a564 has not backgrounded yet
D/FirebaseSessions: No process data map
D/FirebaseSessions: No process data for com.bitwarden.authenticator
D/FirebaseSessions: Notified CRASHLYTICS of new session fb8d6e34a7b04483b576def7af3594e1
D/FirebaseSessions: Fetching settings from server.
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
D/FirebaseSessions: Fetched settings: {"app":{"report_upload_variant":2,"native_report_upload_variant":2,"update_required":false,"status":"activated"},"features":{"collect_anrs":true,"collect_reports":true,"collect_metric_kit":false,"collect_build_ids":true,"collect_logged_exceptions":true},"fabric":{"org_id":"6628649cdc3e4100cfc51d81","bundle_id":"com.bitwarden.authenticator"},"on_demand_backoff_step_duration_seconds":60,"on_demand_upload_rate_per_minute":10,"cache_duration":153071,"settings_version":3,"app_quality":{"sampling_rate":1,"sessions_enabled":true,"session_timeout_seconds":1800},"on_demand_thread_recording_suspension_enabled":true,"on_demand_backoff_base":1.2}
D/FirebaseSessions: Remote settings cache not expired. Using cached values.
D/FirebaseSessions: Session Event Type: SESSION_START
D/FirebaseSessions: Successfully logged Session Start event.
D/ProfileInstaller: Installing profile for com.bitwarden.authenticator
```
