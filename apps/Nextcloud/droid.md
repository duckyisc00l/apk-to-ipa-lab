# Android-lite: Nextcloud

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 6 dex files -> 52072 classes
ctorfix: 2573 interface-method calls fixed in 1108 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 3 methods with mixed-up value kinds repaired, 1895 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 52069 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 421
compat: 98 missing methods rewritten, 41 without helper, 157 classes absent from the rt
java resources: 1507 files from the APK added to app.jar
coverage: 97.5% (132937 of 136336 framework uses), 308 missing classes, 732 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.preference.PreferenceActivity (151)
- android.view.inspector.PropertyReader (107)
- android.view.inspector.PropertyMapper (103)
- android.view.TextureView (52)
- android.transition.Transition (44)
- android.preference.Preference (40)
- android.media.browse.MediaBrowser (37)
- android.preference.PreferenceCategory (33)
- android.system.Os (33)
- android.app.SearchableInfo (31)
- android.app.ActivityOptions (27)
- android.media.MediaParser (27)
- android.view.WindowInsetsAnimationController (27)
- android.hardware.HardwareBuffer (25)
- android.media.MediaDrm (25)
- android.provider.DocumentsContract (25)
- android.app.DatePickerDialog (24)
- android.widget.PopupMenu (23)
- android.service.media.MediaBrowserService (22)
- android.transition.TransitionSet (22)
- android.content.AbstractThreadedSyncAdapter (21)
- android.hardware.Camera$Parameters (19)
autostub: 416 classes generated (361 overrides inherited from the runtime), 604 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.provider.DocumentsProvider.<init>
- system service restrictions
- ContentResolver.query content://media
- android.view.KeyCharacterMap.load()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 13 views measured
- one-view relayout: 0.19 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.nextcloud.client density 3.0 screen 1170x2289
D/ConnectivityServiceImpl: network capability changed - notifying listeners
D/ConnectivityServiceImpl: network structurally capability changed - clearing walled cache as well
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-missing: android.provider.DocumentsProvider.<init>
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
droid: Conscrypt replaced by the platform TLS
I/MainApp: Using Conscrypt/2.5.2 for TLS
I/MainApp: Enabled protocols: [TLSv1.3, TLSv1.2] }
I/MainApp: Enabled ciphers: [TLS_AES_256_GCM_SHA384, TLS_AES_128_GCM_SHA256, TLS_CHACHA20_POLY1305_SHA256, TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, TLS_DHE_RSA_WITH_AES_256_GCM_SHA384, TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256, TLS_DHE_DSS_WITH_AES_256_GCM_SHA384, TLS_DHE_RSA_WITH_AES_128_GCM_SHA256, TLS_DHE_DSS_WITH_AES_128_GCM_SHA256, TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384, TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384, TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256, TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256, TLS_DHE_RSA_WITH_AES_256_CBC_SHA256, TLS_DHE_DSS_WITH_AES_256_CBC_SHA256, TLS_DHE_RSA_WITH_AES_128_CBC_SHA256, TLS_DHE_DSS_WITH_AES_128_CBC_SHA256, TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, TLS_DHE_RSA_WITH_AES_256_CBC_SHA, TLS_DHE_DSS_WITH_AES_256_CBC_SHA, TLS_DHE_RSA_WITH_AES_128_CBC_SHA, TLS_DHE_DSS_WITH_AES_128_CBC_SHA, TLS_EMPTY_RENEGOTIATION_INFO_SCSV] }
I/MainApp: Started 4 migrations
I/Migrations: Migrate user id: success = true
I/Migrations: Migration 1: Migrate content observer job: enabled
I/Migrations: Migration 2: Restart contacts backup job: skipped deprecated migration
I/Migrations: Migration 3: Restart contacts backup job: no users to migrate
D/ThumbnailsCacheManager: thumbnail cache dir: /tmp/wide/Nextcloud/out/headless/data/cache/thumbnailCache
droid-missing: system service restrictions
D/Debug: start logging
D/Debug: Failed to disable uri exposure
D/MainApp: scheduleContentObserverJob, called
I/MainApp: Migrate synced_folders records for image/video split
droid-missing: ContentResolver.query content://media
D/FileSyncHelper: restartUploadsIfNeeded, called
W/WM-WorkSpec: Interval duration lesser than minimum allowed value; Changed to 900000
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
E/ConnectivityServiceImpl: no base server address, relying on current connectivity
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/UserAccountManagerExtensions: account is not registered, cannot create client for: Anonymous
droid-crash: uncaught on main: kotlin.UninitializedPropertyAccessException: lateinit property accountManager has not been initialized
	at com.nmc.android.ui.LauncherActivity.getAccountManager(Unknown Source)
	at com.nmc.android.ui.LauncherActivity.openNextScreen(Unknown Source)
	at com.nmc.android.ui.LauncherActivity.access$openNextScreen(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- system service restrictions (2)
- android.provider.DocumentsProvider.<init> (2)
- ContentResolver.query content://media (2)
- android.view.KeyCharacterMap.load() (1)

## Errors the runtime caught (the app kept going)
- uncaught on main: kotlin.UninitializedPropertyAccessException: lateinit property accountManager has not been initialized (2)
- posted: java.lang.NullPointerException: Cannot invoke "android.view.KeyCharacterMap.getKeyboardType()" because the return value of "android.view.KeyCharacterMap.load(int)" is null (1)
