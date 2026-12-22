# Android-lite: AntennaPod

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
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
app classes: 8593 (dropped 11 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 288
compat: 31 missing methods rewritten, 2 without helper, 1 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 99.6% (68487 of 68770 framework uses), 47 missing classes, 98 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 9237 classes, 48937 methods read, 0 MobiVM can't read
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
- android.media.LoudnessCodecController (4)
- android.media.browse.MediaBrowser$MediaItem (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.view.ScrollFeedbackProvider (3)
- android.window.SurfaceSyncGroup (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)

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
lx: translated and assembled on Linux (5.3M for both iPhone and Simulator)
autostub: 75 classes generated (96 overrides inherited from the runtime), 101 members added, 0 filled in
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
- android.view.Window.getNavigationBarDividerColor()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 119 views measured
- one-view relayout: 0.09 ms, 11 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 2fcc239c-07e8-48bd-aad7-a50c69c99a77Job ID 0
D/WM-GreedyScheduler: Starting tracking for 2fcc239c-07e8-48bd-aad7-a50c69c99a77
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=2fcc239c-07e8-48bd-aad7-a50c69c99a77, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=2fcc239c-07e8-48bd-aad7-a50c69c99a77, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 714cc6c1-ed1a-4478-a47e-a51eef265a1fJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID a814e7a6-c924-4b1a-be6a-bd7af962be56Job ID 2
D/WM-GreedyScheduler: Starting work for a814e7a6-c924-4b1a-be6a-bd7af962be56
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a814e7a6-c924-4b1a-be6a-bd7af962be56, generation=0)
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.getNavigationBarDividerColor() (1)
missing parts: 1 Android part called but not translated; 1 native libraries; 99.6% of Android uses covered
abc limit: methods too big for MobiVM's array-bounds analysis keep their bounds checks
type limit: big methods are typed with Soot's older type assigner when it can
autostub: 75 classes generated (96 overrides inherited from the runtime), 101 members added, 0 filled in
app: AntennaPod 3.13.0 (3130095), orientation any
icon: lab-appicon.png, with an asset catalog
iPhone extensions: widgets share
reach: 51970 methods, under 60000: every class is kept
case fix: no class names that differ only in case
clang: warning: using sysroot for 'MacOSX' but targeting 'iPhone' [-Wincompatible-sysroot]
clang: warning: using sysroot for 'MacOSX' but targeting 'iPhone' [-Wincompatible-sysroot]
lx: translated conscrypt_jni for MobiVM (2 archives per target)
    libconscrypt_jni.so: code 1954 KB, data 107 KB, 8282 pointers, 3343 exports, ADRP re-aimed 3913, canary loads 0, thread pointer stubs 993, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    imports: 117 bound (83 shim), 0 missing
native libraries: in the iPhone build only (this Mac's Simulator is Intel)
MobiVM heap: 8601m
Simulator build: exit 0 in 516 s
appex: widget extension com.duckyisc00l.antennapod.widgets added (1 widget, small, medium and large)
appex: share sheet entry com.duckyisc00l.antennapod.share "OPML import" added (167 MB, a copy of the app's program)
iPhone build: exit 0 in 569 s
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/appex-w99n6wpe/Payload/AntennaPod.app/PlugIns/Share.appex: replacing existing signature
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/appex-w99n6wpe/Payload/AntennaPod.app: replacing existing signature
appex: widget extension com.duckyisc00l.antennapod.widgets added (1 widget, small, medium and large)
appex: share sheet entry com.duckyisc00l.antennapod.share "OPML import" added (78 MB, a copy of the app's program)
IPA: debug symbols moved out to AntennaPod-symbols.zip (65.2 MB -> 48.2 MB)
total 129816
drwxr-xr-x   6 runner  staff       192 Dec 22 09:52 .
drwxr-xr-x  16 runner  staff       512 Dec 22 09:42 ..
-rw-r--r--   1 runner  staff  16996736 Dec 22 09:52 AntennaPod-symbols.zip
drwxrwxrwx  17 runner  staff       544 Dec 22 09:51 AntennaPod.app
drwxrwxrwx   3 runner  staff        96 Dec 22 09:51 AntennaPod.app.dSYM
-rw-r--r--   1 runner  staff  48155419 Dec 22 09:52 AntennaPod.ipa
missing parts: 1 Android part called but not translated; 1 native libraries; 99.6% of Android uses covered; IPA built
