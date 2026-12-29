# Android-lite: OrganicMaps

android.jar: /tmp/android-34.jar
assets: 178 files in the APK, 0 under names that start with a dot
own APK kept for native code: 35M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 7319 classes
ctorfix: 134 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 671 shared return tails copied onto their paths in 501 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 169 new arrays given a slot of their own
ctorfix: 134 constructors put back in 120 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 7347 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 457
compat: 13 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 86 files from the APK added to app.jar
coverage: 99.8% (51451 of 51564 framework uses), 22 missing classes, 55 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 7784 classes, 44655 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.net.MailTo (6)
- android.location.GnssStatus (4)
- android.location.GpsStatus (4)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.app.Presentation (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.location.GnssStatus$Callback (2)
- android.drm.DrmManagerClient (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.location.GpsSatellite (1)
- android.media.MediaDrm (1)
- android.os.ParcelFormatException (1)
- android.view.RoundedCorner (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.applesignin`: Sign in with Apple

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
</dict></plist>
```
verify: 0 of 44655 app methods have code the JVM cannot map
lx: translated and assembled on Linux (36M for both iPhone and Simulator)
autostub: 36 classes generated (57 overrides inherited from the runtime), 56 members added, 0 filled in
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
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.location.GnssStatus$Callback.<init>
- android.location.LocationManager.registerGnssStatusCallback()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 16 views measured
- one-view relayout: 0.15 ms, 10 views measured

## Notes (system actions)
- location updates started (accuracy 0 m, every 3000 ms)
- location updates stopped
- location updates started (accuracy 100 m, every 3000 ms)

## Log (last 200 lines)
```
droid: start app.organicmaps density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/LogsManager: Logging started
I/MwmApplication: (main) Initializing application
I/OMcore: (main) platform/string_storage_base.cpp:24 StringStorageBase(): Settings path: /tmp/wide/OrganicMaps/out/headless/data/files/settings.ini
W/OMcore: (main) platform/string_storage_base.cpp:49 StringStorageBase(): Loading settings: /tmp/wide/OrganicMaps/out/headless/data/files/settings.ini; READ; No such file or directory
I/LogsManager: Init file logging
I/LogsManager: isFileLoggingEnabled preference: false
I/LogsManager: Logging to system log
D/GmsApiAvailability: As we can't know right now if the later desired feature is available, we just pretend it to be.
I/NavigationService: (main) 
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/Utils: (main) showOnLockScreen = true window = android.view.Window@696f0212
I/SensorHelper: (main) rotation = 1
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/StoragePathManager: (main) Currently configured storage: N/A
I/StoragePathManager: (main) Begin scanning storages
I/StoragePathManager: (main) Accepted /tmp/wide/OrganicMaps/out/headless/data/external/files/ - external, 112414720000 available of 154894188544 bytes, emulated, state=mounted, primary, label='Internal storage'
I/StoragePathManager: (main) Accepted /tmp/wide/OrganicMaps/out/headless/data/files/ - internal, 112414715904 available of 154894188544 bytes
I/StoragePathManager: (main) End scanning storages
I/StoragePathManager: (main) Looking for map files in available storages...

## Not covered yet: Android parts the app called while running (calls)
- android.location.LocationManager.registerGnssStatusCallback() (1)
- android.location.GnssStatus$Callback.<init> (1)
