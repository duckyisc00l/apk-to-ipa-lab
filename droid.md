# Android-lite: AntennaPodNet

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
java library: 35 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM thread limit: ios/arm64/libgc.a: 8192 threads (was 1024)
MobiVM thread limit: ios/arm64-simulator/libgc.a: 8192 threads (was 1024)
app classes: 8592 (dropped 12 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 288
compat: 31 missing methods rewritten, 2 without helper, 1 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 99.6% (68509 of 68775 framework uses), 44 missing classes, 88 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 9236 classes, 48935 methods read, 0 MobiVM can't read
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
verify: 0 of 48935 app methods have code the JVM cannot map
lx: translated and assembled on Linux (5.3M for both iPhone and Simulator)
autostub: 69 classes generated (93 overrides inherited from the runtime), 92 members added, 0 filled in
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

## Missing Android features hit
- android.view.Window.getNavigationBarDividerColor()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 119 views measured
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
D/WM-SystemJobScheduler: Scheduling work ID b511b54a-853e-4546-b7ae-2ceb6fb766feJob ID 0
D/WM-GreedyScheduler: Starting tracking for b511b54a-853e-4546-b7ae-2ceb6fb766fe
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=b511b54a-853e-4546-b7ae-2ceb6fb766fe, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b511b54a-853e-4546-b7ae-2ceb6fb766fe, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 64251999-64d9-4de7-8683-839c9cbf3f92Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 8df5d787-b56a-4619-b15c-54559977f2bbJob ID 2
D/WM-GreedyScheduler: Starting work for 8df5d787-b56a-4619-b15c-54559977f2bb
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=8df5d787-b56a-4619-b15c-54559977f2bb, generation=0)
droid: line height -1 px, spacing +-49.0 x1.0 for 42.0 px text ignored (lines would overlap)
java.lang.Throwable
	at android.widget.TextView.lab$lineExtra(TextView.java:318)
	at android.widget.TextView.lab$pushStyle(TextView.java:136)
	at android.widget.TextView.lab$initNative(TextView.java:132)
	at android.view.View.nv(View.java:225)
	at android.view.ViewGroup.lab$addViewInner(ViewGroup.java:116)
	at android.view.ViewGroup.addView(ViewGroup.java:106)
	at android.view.ViewGroup.addView(ViewGroup.java:105)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:151)

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.getNavigationBarDividerColor() (1)
native code folders in the APK: arm64-v8a (1 files),armeabi-v7a (1 files),x86 (1 files),x86_64 (1 files)
download sha1 d28343bde6ad363aa5403ea51fd2fdd3a81ec173, sha256 61ebc5e7fba80c671e227363dd43b62ee0a1b572a5dcb66593877a9131765b95
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: A5:C4:6B:E7:68:89:49:BB:85:53:4C:E3:16:C0:BE:09:E7:D8:6D:26
signer SHA256: 17:94:30:56:5A:4A:04:BF:E7:82:74:83:24:30:99:BD:10:87:04:10:80:0C:D7:C4:C7:B4:8D:8D:32:26:DF:55
MobiVM thread limit: ios/arm64/libgc.a: 8192 threads (was 1024)
MobiVM thread limit: ios/arm64-simulator/libgc.a: 8192 threads (was 1024)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 69 classes generated (93 overrides inherited from the runtime), 92 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: AntennaPod 3.13.0 (3130095), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
iPhone extensions: widgets share
reach: 51968 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated conscrypt_jni for MobiVM (2 archives per target)
    libconscrypt_jni.so: code 1954 KB, data 107 KB, 8282 pointers, 3343 exports, ADRP re-aimed 3913, canary loads 0, thread pointer stubs 993, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    imports: 117 bound (83 shim), 0 missing
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
tree shaker: off (native code looks Java up by name)
compiled-class cache: the runtime's classes changed shape, so every class is compiled anew
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 3223 (no earlier build here)
sim build: MobiVM crashed (exit 134), trying again
Simulator build: exit 0 in 510 s
appex: swiftc failed: <unknown>:0: error: unable to load standard library for target 'x86_64-apple-ios14.0-simulator'

appex: swiftc failed: <unknown>:0: error: unable to load standard library for target 'x86_64-apple-ios14.0-simulator'

classes unchanged since the last arm64 build: 0 of 3223 (no earlier build here)
