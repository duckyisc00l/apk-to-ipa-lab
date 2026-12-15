# Android-lite: Nextcloud

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 12M
dex2jar: 6 dex files -> 52072 classes
ctorfix: 2573 interface-method calls fixed in 1108 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 3 methods with mixed-up value kinds repaired, 1895 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 52069 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 421
compat: 139 missing methods rewritten, 8 without helper, 69 classes absent from the rt
java resources: 1507 files from the APK added to app.jar
coverage: 98.6% (134403 of 136324 framework uses), 230 missing classes, 373 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (107)
- android.view.inspector.PropertyMapper (103)
- android.transition.Transition (44)
- android.media.browse.MediaBrowser (37)
- android.media.MediaParser (27)
- android.view.WindowInsetsAnimationController (27)
- android.hardware.HardwareBuffer (25)
- android.media.MediaDrm (25)
- android.service.media.MediaBrowserService (22)
- android.transition.TransitionSet (22)
- android.content.AbstractThreadedSyncAdapter (21)
- android.print.PrintAttributes$Builder (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.graphics.Gainmap (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.print.PrintDocumentInfo$Builder (17)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (17)
- android.transition.TransitionValues (16)
- android.view.textclassifier.TextClassification (16)
- android.app.RemoteAction (15)
- android.location.GnssStatus (15)
- android.net.http.UrlResponseInfo (15)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 325908 app methods have code the JVM cannot map
autostub: 296 classes generated (242 overrides inherited from the runtime), 377 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.inject.Provider, java.lang.reflect.RecordComponent)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- framework drawable @android:drawable/stat_notify_sync

## Exploring (taps on the app's screens)
- tap 'What's new image' -> nothing changed
- tap 'Host your own server' -> nothing changed
- tap 'Keep your data secure and' -> nothing changed
- tap 'under your control' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 38 views measured
- one-view relayout: 0.30 ms, 33 views measured

## Notes (system actions)
- open https://nextcloud.com/install

## Log (last 200 lines)
```
droid: start com.nextcloud.client density 3.0 screen 1170x2289
D/ConnectivityServiceImpl: network capability changed - notifying listeners
D/ConnectivityServiceImpl: network structurally capability changed - clearing walled cache as well
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
droid: Conscrypt replaced by the platform TLS
I/MainApp: Using Conscrypt/2.5.2 for TLS
I/MainApp: Enabled protocols: [TLSv1.3, TLSv1.2] }
I/MainApp: Enabled ciphers: [TLS_AES_256_GCM_SHA384, TLS_AES_128_GCM_SHA256, TLS_CHACHA20_POLY1305_SHA256, TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, TLS_DHE_RSA_WITH_AES_256_GCM_SHA384, TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256, TLS_DHE_DSS_WITH_AES_256_GCM_SHA384, TLS_DHE_RSA_WITH_AES_128_GCM_SHA256, TLS_DHE_DSS_WITH_AES_128_GCM_SHA256, TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384, TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384, TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256, TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256, TLS_DHE_RSA_WITH_AES_256_CBC_SHA256, TLS_DHE_DSS_WITH_AES_256_CBC_SHA256, TLS_DHE_RSA_WITH_AES_128_CBC_SHA256, TLS_DHE_DSS_WITH_AES_128_CBC_SHA256, TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, TLS_DHE_RSA_WITH_AES_256_CBC_SHA, TLS_DHE_DSS_WITH_AES_256_CBC_SHA, TLS_DHE_RSA_WITH_AES_128_CBC_SHA, TLS_DHE_DSS_WITH_AES_128_CBC_SHA, TLS_EMPTY_RENEGOTIATION_INFO_SCSV] }
I/MainApp: Started 4 migrations
I/Migrations: Migrate user id: success = true
D/Debug: start logging
D/ThumbnailsCacheManager: thumbnail cache dir: /tmp/wide/Nextcloud/out/headless/data/cache/thumbnailCache
D/Debug: Failed to disable uri exposure
D/MainApp: scheduleContentObserverJob, called
I/MainApp: Migrate synced_folders records for image/video split
I/Migrations: Migration 1: Migrate content observer job: enabled
I/Migrations: Migration 2: Restart contacts backup job: skipped deprecated migration
I/Migrations: Migration 3: Restart contacts backup job: no users to migrate
D/FileSyncHelper: restartUploadsIfNeeded, called
W/WM-WorkSpec: Interval duration lesser than minimum allowed value; Changed to 900000
D/ConnectivityServiceImpl: resolving network capabilities to compare
E/ConnectivityServiceImpl: no base server address, relying on current connectivity
E/UserAccountManagerExtensions: account is not registered, cannot create client for: Anonymous
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID 06311d27-aa77-479b-a1e9-e3116afa220a (com.nextcloud.client.jobs.ContentObserverWork), Job ID 0

## Not covered yet: Android parts the app called while running (calls)
- framework drawable @android:drawable/stat_notify_sync (1)
