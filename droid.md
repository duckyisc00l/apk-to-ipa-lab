# Android-lite: AntennaPod

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
own APK kept for native code: 4.8M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 8427 classes
ctorfix: 13 interface-method calls fixed in 6 classes
ctorfix: 1255 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 1261 constructors put back in 1211 classes
app classes: 8593 (dropped 11 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 288
compat: 31 missing methods rewritten, 2 without helper, 1 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 99.4% (68359 of 68770 framework uses), 63 missing classes, 110 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (22)
- android.media.MediaDrm (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
- android.media.audiofx.AudioEffect (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.media.MediaBrowserService (14)
- android.service.media.MediaBrowserService$Result (12)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.media.audiofx.LoudnessEnhancer (8)
- android.os.SharedMemory (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.security.NetworkSecurityPolicy (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.LoudnessCodecController (4)
- android.media.browse.MediaBrowser$MediaItem (4)
- android.media.metrics.NetworkEvent$Builder (4)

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
autostub: 93 classes generated (107 overrides inherited from the runtime), 113 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 4000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `wait 8000` -> ok
- `shot 02-main` -> saved 02-main.png
- `dump 02-main` -> saved 02-main.tree.txt
- `wait 5000` -> ok
- `shot 03-later` -> saved 03-later.png
- `dump 03-later` -> saved 03-later.tree.txt

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 119 views measured
- one-view relayout: 0.06 ms, 11 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 01c871d7-8246-45cb-ba0e-c007b294554cJob ID 0
D/WM-GreedyScheduler: Starting tracking for 01c871d7-8246-45cb-ba0e-c007b294554c
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=01c871d7-8246-45cb-ba0e-c007b294554c, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=01c871d7-8246-45cb-ba0e-c007b294554c, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID c994f448-c2a7-4e40-bd08-9c17fb00a066Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 1728cd7f-4394-404c-beda-bc534a69b1adJob ID 2
D/WM-GreedyScheduler: Starting work for 1728cd7f-4394-404c-beda-bc534a69b1ad
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=1728cd7f-4394-404c-beda-bc534a69b1ad, generation=0)
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 1 native libraries; 99.4% of Android uses covered
autostub: 93 classes generated (107 overrides inherited from the runtime), 113 members added, 0 filled in
app: AntennaPod 3.13.0 (3130095), orientation any
icon: lab-appicon.png, with an asset catalog
lx: translated conscrypt_jni for MobiVM (2 archives per target)
    libconscrypt_jni.so: code 1954 KB, data 107 KB, 8282 pointers, 3343 exports, ADRP re-aimed 3913, canary loads 0, thread pointer stubs 993, unwind table fixes 1
    imports: 117 bound (82 shim), 0 missing
native libraries: in the iPhone build only (this Mac's Simulator is Intel)
Simulator build: exit 0 in 610 s
iPhone build: exit 0 in 466 s
total 85344
drwxr-xr-x   5 runner  staff       160 Dec 15 03:00 .
drwxr-xr-x  12 runner  staff       384 Dec 15 02:53 ..
drwxrwxrwx  17 runner  staff       544 Dec 15 03:00 AntennaPod.app
drwxrwxrwx   3 runner  staff        96 Dec 15 03:00 AntennaPod.app.dSYM
-rw-rw-rw-   1 runner  staff  43299148 Dec 15 03:00 AntennaPod.ipa
missing parts: 0 Android parts called but not translated; 1 native libraries; 99.4% of Android uses covered; IPA built
