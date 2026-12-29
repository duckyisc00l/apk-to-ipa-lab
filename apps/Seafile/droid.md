# Android-lite: Seafile

android.jar: /tmp/android-34.jar
assets: 90 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.0M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5860 classes
ctorfix: 17 interface-method calls fixed in 11 classes
ctorfix: 845 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1150 shared return tails copied onto their paths in 467 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 454 with too small a max stack, 599 new arrays given a slot of their own
ctorfix: 848 constructors put back in 800 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 6009 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 6
compat: 37 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 88 files from the APK added to app.jar
coverage: 99.6% (58234 of 58458 framework uses), 38 missing classes, 75 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 6653 classes, 34123 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.net.http.SslCertificate (11)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.net.http.SslCertificate$DName (4)
- android.webkit.SslErrorHandler (3)
- android.window.SurfaceSyncGroup (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.content.AbstractThreadedSyncAdapter (2)
- android.content.SyncStats (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.net.http.SslError (2)
- android.app.AppComponentFactory (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 34123 app methods have code the JVM cannot map
lx: translated and assembled on Linux (15M for both iPhone and Simulator)
autostub: 61 classes generated (74 overrides inherited from the runtime), 79 members added, 0 filled in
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

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 17 views measured
- one-view relayout: 0.06 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.seafile.seadroid2 density 3.0 screen 1170x2289
I/Utils: com.seafile.seadroid2 reflect app success.
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/SLog: App Env Info
D/SLog: SDK: 34
D/SLog: Brand: Apple
D/SLog: Model: iPhone
D/SLog: Release: 14
D/SLog: Build Version: 4.0.17
D/SLog: Build Code:470
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/SLog: DataMigrationActivity, finishMigration
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/AccountsActivity: AccountsActivity.onCreate is called
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/AccountsActivity: onResume
D/AccountsActivity: refreshView
D/ProfileInstaller: Installing profile for com.seafile.seadroid2
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
