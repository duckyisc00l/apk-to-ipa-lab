SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ContentResolver.query content://com.google.android.gms.chimeraapi_force_staging
- ContentResolver.query content://com.google.android.gsf.gservices
- android.net.VpnService.<init>

## Exploring (taps on the app's screens)
- tap 'Profiles' -> nothing changed
- tap 'Add Profile' -> opened a menu or pop-up
- tap 'Search' -> the screen changed
- tap '▲ 0 B' -> nothing changed
- tap '0 B/s' -> nothing changed
- tap '▼ 0 B' -> nothing changed
- tap 'search_go' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 77 views measured
- one-view relayout: 0.12 ms, 18 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 9.2 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.shadowsocks density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 18.2.1 for com.github.shadowsocks
droid-missing: ContentResolver.query content://com.google.android.gms.chimeraapi_force_staging
W/DynamiteModule: Failed to retrieve remote module version.
E/DynamiteModule: Failed to load IDynamiteLoader from GmsCore: com.google.android.gms.chimera.container.DynamiteLoaderImpl
I/DynamiteModule: Considering local module com.google.android.gms.measurement.dynamite:51 and remote module com.google.android.gms.measurement.dynamite:0
I/DynamiteModule: Selected local version of com.google.android.gms.measurement.dynamite
E/DynamiteModule: Failed to load IDynamiteLoader from GmsCore: com.google.android.gms.chimera.container.DynamiteLoaderImpl
droid-missing: ContentResolver.query content://com.google.android.gsf.gservices
I/FA: App measurement initialized, version: 42097
I/FA: To enable debug logging run: adb shell setprop log.tag.FA VERBOSE
I/FA: To enable faster debug mode event logging run:
  adb shell setprop debug.firebase.analytics.app com.github.shadowsocks
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/FA: Tag Manager is not found and thus will not be used
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-gms: Play services API 93 (com.google.android.gms.measurement.START): not available on iPhone, the app's call fails cleanly
droid-missing: android.net.VpnService.<init>
droid: can't create service com.github.shadowsocks.bg.VpnService: java.lang.ExceptionInInitializerError
W/FA: Service connection failed: ConnectionResult{statusCode=API_UNAVAILABLE, resolution=null, message=null}
E/FA: Discarding data. Failed to send app launch
E/FA: Discarding data. Failed to set user property
E/FA: Discarding data. Failed to send event to service
E/FA: Failed to get app instance id
E/FA: Failed to send default event parameters to service
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{458544e0 id 7f0a01a7}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{458544e0 id 7f0a01a7}
```
