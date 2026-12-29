# Android-lite: xSession

android.jar: /tmp/android-34.jar
assets: 304 files in the APK, 0 under names that start with a dot
own APK kept for native code: 29M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 18180 classes
ctorfix: 279 interface-method calls fixed in 175 classes
ctorfix: 3907 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5206 shared return tails copied onto their paths in 1637 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 1182 with too small a max stack, 760 new arrays given a slot of their own
ctorfix: 3916 constructors put back in 3849 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 18426 (dropped 13 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 900
compat: 47 missing methods rewritten, 4 without helper, 4 classes absent from the rt
java resources: 201 files from the APK added to app.jar
coverage: 99.2% (75702 of 76312 framework uses), 107 missing classes, 118 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.BitmapRegionDecoder (31)
- android.media.MediaDrm (30)
- android.opengl.GLException (19)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.graphics.Gainmap (16)
- android.media.AudioRecordingConfiguration (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.textclassifier.TextClassification (13)
- android.graphics.Movie (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (12)
- android.widget.Magnifier (10)
- android.os.SharedMemory (9)
- android.app.RemoteAction (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.media.EncoderProfiles (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.graphics.drawable.AnimatedImageDrawable (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
| In-app review | works as Apple's rating prompt (SKStoreReviewController); iPhone decides when it shows | nothing |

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
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 91704 app methods have code the JVM cannot map
autostub: 156 classes generated (135 overrides inherited from the runtime), 124 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to Session 👋' -> nothing changed
- tap 'Session is engineered to' -> nothing changed
- tap 'You don't even need a phone' -> nothing changed
- tap 'free, and anonymous 👇' -> nothing changed
- tap 'By using this service, you agr' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 13 views measured
- one-view relayout: 0.13 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.7 ms, worst 33.6 ms over 5 taps
- frame rate after taps: 59.9 fps (1 of 450 frames dropped)

## Notes (system actions)
- StoreKit observer added
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start network.loki.messenger density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
I/PartAndBlobProvider: onCreate()
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: Conscrypt replaced by the platform TLS
I/ApplicationContext: Installed Conscrypt provider: 15
I/org.webrtc.Logging: NativeLibrary: Loading native library: jingle_peerconnection_so
I/org.webrtc.Logging: NativeLibrary: Loading library: jingle_peerconnection_so
I/org.webrtc.Logging: PeerConnectionFactory: PeerConnectionFactory was initialized without an injected Loggable. Any existing Loggable will be deleted.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/ScreenLockActionBarActivity: ScreenLockActionBarActivity.onCreate(null)
D/LoginStateRepository: Loaded initial state: null
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/ScreenLockActionBarActivity: routeApplicationState() - STATE_WELCOME_SCREEN
V/NetworkConnectivity: Network become available
D/DatabaseMigrationManager: Starting migration step: Migrate cipher settings
I/DatabaseMigrationManager: No database to migrate
D/DatabaseMigrationManager: Completed migration step: Migrate cipher settings, time taken = 2ms

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
