# Android-lite: xAntennaPod

android.jar: /tmp/android-34.jar
assets: 17 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.8M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 8427 classes
ctorfix: 13 interface-method calls fixed in 6 classes
ctorfix: 1255 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 677 shared return tails copied onto their paths in 512 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 656 new arrays given a slot of their own
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 1261 constructors put back in 1211 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 8593 (dropped 11 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 288
compat: 31 missing methods rewritten, 2 without helper, 1 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 99.6% (68493 of 68756 framework uses), 42 missing classes, 90 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.media.MediaBrowserService (14)
- android.service.media.MediaBrowserService$Result (12)
- android.os.SharedMemory (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.browse.MediaBrowser$MediaItem (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.window.SurfaceSyncGroup (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.media.AudioDescriptor (2)
- android.media.MediaDrm$MediaDrmStateException (2)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:antennapod.org</string></array>
</dict></plist>
```
verify: 0 of 48937 app methods have code the JVM cannot map
autostub: 68 classes generated (93 overrides inherited from the runtime), 93 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.view.Window.getNavigationBarDividerColor()

## Exploring (taps on the app's screens)
- tap 'Home' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Collapse' -> the screen changed
- tap 'Welcome to AntennaPod!' -> nothing changed
- tap 'Queue' -> the screen changed
- tap '0 episodes • 0 minutes left' -> nothing changed
- tap 'No queued episodes' -> nothing changed
- tap 'Inbox' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 119 views measured
- one-view relayout: 0.05 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 17.3 ms, worst 45.8 ms over 8 taps
- frame rate after taps: 59.8 fps (3 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.danoeh.antennapod density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/UserPreferences: Creating new instance of UserPreferences
D/UserPreferences: .nomedia file created
droid: Conscrypt replaced by the platform TLS
D/SleepTimerPreferences: Creating new instance of SleepTimerPreferences
D/UserPreferences: User data folder not writable or not set. Trying default.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 91c424eb-51a4-4ee2-ae48-3a296d0972e0Job ID 0
D/WM-GreedyScheduler: Starting tracking for 91c424eb-51a4-4ee2-ae48-3a296d0972e0
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.getNavigationBarDividerColor() (1)
