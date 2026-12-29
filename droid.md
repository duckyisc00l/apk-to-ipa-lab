# Android-lite: wWire

android.jar: /tmp/android-34.jar
assets: 7 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 23490 classes
ctorfix: 261 interface-method calls fixed in 124 classes
ctorfix: 66 super calls on indirect superinterfaces routed through a direct one in 43 classes
ctorfix: 6194 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 25752 shared return tails copied onto their paths in 3630 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 1304 with too small a max stack, 744 new arrays given a slot of their own
ctorfix: 6200 constructors put back in 6157 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 23757 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 14; native methods with no stand-in: 188
compat: 57 missing methods rewritten, 1 without helper, 4 classes absent from the rt
java resources: 192 files from the APK added to app.jar
coverage: 98.8% (40203 of 40693 framework uses), 78 missing classes, 111 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (17)
- android.media.AudioRecordingConfiguration (16)
- android.graphics.pdf.PdfRenderer$Page (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.graphics.Movie (12)
- android.media.MediaMuxer (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.widget.Magnifier (10)
- android.graphics.pdf.PdfRenderer (9)
- android.media.ImageWriter (9)
- android.app.ApplicationExitInfo (8)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.media.MediaDrm (5)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `aps-environment`: push (APNs); use development for Xcode test builds
- `com.apple.developer.applesignin`: Sign in with Apple

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>aps-environment</key><string>production</string>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 3 classes
stack sizes recomputed in 3 classes; verify: 0 of 101796 app methods have code the JVM cannot map
autostub: 114 classes generated (108 overrides inherited from the runtime), 120 members added, 0 filled in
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
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Next' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 65.8 ms, worst 65.8 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.wire density 3.0 screen 1170x2289
W/GooglePlayServicesUtil: com.wire requires the Google Play Store, but it is missing.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/WireApplication: startup:application.onCreate.begin
I/SQLiteConnection: Database keying operation returned:0
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/WireApplication: startup:application.onCreate.afterSetup (+214ms)
I/WireApplication: startup:deferred.startup.begin
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/WireActivity: startup:activity.onCreate.begin
E/CoreLogic: DataNotFound
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/WireActivity: startup:activity.onCreate.afterSuper (+27ms)
I/WireActivity: startup:activity.startupCoroutine.begin (+31ms)
I/WireActivity: startup:activity.observePersistentConnectionStatus.start (+31ms)
I/WireActivity: startup:activity.initialAppState.start (+39ms)
E/CoreLogic: DataNotFound
E/CoreLogic: DataNotFound
I/WireApplication: startup:activity.started:WireActivity
I/WireApplication: startup:activity.resumed:WireActivity
I/WireApplication: startup:deferred.lifecycleObserver.attach
I/WireApplication: startup:deferred.globalObservers.observe.start
I/WireApplication: startup:deferred.syncLifecycle.observe.start
I/WireApplication: startup:deferred.callBackground.observe.start
E/CoreLogic: DataNotFound

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
