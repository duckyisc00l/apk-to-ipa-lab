# Android-lite: SwiFTP

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 9656 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1095 shared return tails copied onto their paths in 900 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 485 new arrays given a slot of their own
ctorfix: 7 constructors put back in 7 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 9647 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 19 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 66 files from the APK added to app.jar
coverage: 99.5% (73625 of 73964 framework uses), 39 missing classes, 163 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 10291 classes, 81026 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.icu.text.DateFormat$HourCycle (7)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.service.quicksettings.Tile (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.telephony.mbms.ServiceInfo (3)
- android.app.GrammaticalInflectionManager (2)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.icu.text.DateTimePatternGenerator (2)
- android.media.MediaScannerConnection (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.text.style.TtsSpan$Builder (2)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 81026 app methods have code the JVM cannot map
autostub: 64 classes generated (45 overrides inherited from the runtime), 160 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing

## Exploring (taps on the app's screens)
- tap 'FTP Server (Free)' -> nothing changed
- tap 'FTP Server' -> the screen changed
- tap 'at ftp://10.1.0.48:2121/' -> the screen changed
- tap 'Toggle the state of the FTP server' -> the screen changed
- tap 'Show server notification' -> nothing changed
- tap 'Market version' -> nothing changed
- tap 'Settings' -> nothing changed
- tap 'Manage users…' -> opened ManageUsersActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 77 views measured
- one-view relayout: 0.27 ms, 21 views measured

## Speed on the bench (taps)
- tap response: median 2.4 ms, worst 67.5 ms over 8 taps
- frame rate after taps: 59.7 fps (4 of 720 frames dropped)

## Notes (system actions)
- open Settings (this app's page)
- open https://play.google.com/store/apps/details?id=be.ppareit.swiftp

## Log (last 200 lines)
```
droid: start be.ppareit.swiftp_free density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/FsService: Server is not running (null serverThread)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: created
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/PreferenceGroup: Found duplicated key: "settings". This can cause unintended behaviour, please use unique keys for every preference.
D/FsService: Server is not running (null serverThread)
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/StorageProbe: Full sd card access probe: true
V/FsSettings: Using port: 2121
E/PreferenceGroup: Found duplicated key: "settings". This can cause unintended behaviour, please use unique keys for every preference.
D/FsService: Server is not running (null serverThread)
V/FsSettings: Using port: 2121
D/FsService: Server is not running (null serverThread)
D/FsService: Server is not running (null serverThread)
D/PreferenceFragment: onResume: Registering the FTP server actions
droid: 1 widget provider(s) drawing their iPhone widgets
V/FsWidgetProvider: Received broadcast: android.appwidget.action.APPWIDGET_ENABLED
V/FsWidgetProvider: Received broadcast: android.appwidget.action.APPWIDGET_UPDATE

## Not covered yet: Android parts the app called while running (calls)
- NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing (1)
