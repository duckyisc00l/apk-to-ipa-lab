# Android-lite: BitwardenAuth

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 16M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 15627 classes
ctorfix: 3328 interface-method calls fixed in 976 classes
ctorfix: 1278 super calls on indirect superinterfaces routed through a direct one in 639 classes
ctorfix: 1209 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3477 shared return tails copied onto their paths in 1178 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 433 with too small a max stack, 591 new arrays given a slot of their own
ctorfix: 1213 constructors put back in 1191 classes
app classes: 15752 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 10; native methods with no stand-in: 2085
compat: 35 missing methods rewritten, 3 without helper, 3 classes absent from the rt
java resources: 154 files from the APK added to app.jar
coverage: 98.4% (24592 of 24984 framework uses), 66 missing classes, 108 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 16396 classes, 93037 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.ApplicationExitInfo (20)
- android.media.EncoderProfiles$VideoProfile (17)
- android.view.textclassifier.TextClassification (17)
- android.media.EncoderProfiles$AudioProfile (12)
- android.view.SurfaceControl$Transaction (11)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.media.ImageWriter (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.media.EncoderProfiles (8)
- android.text.Annotation (8)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.hardware.camera2.CameraExtensionCharacteristics (5)
- android.view.SurfaceControl$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.hardware.camera2.CameraExtensionSession (4)
- android.os.ProfilingTrigger$Builder (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.BroadcastOptions (3)
- android.app.PictureInPictureUiState (3)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |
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
verify: stack sizes recomputed in 4 classes
stack sizes recomputed in 4 classes; verify: 0 of 93037 app methods have code the JVM cannot map
lx: translated and assembled on Linux (39M for both iPhone and Simulator)
autostub: 87 classes generated (71 overrides inherited from the runtime), 113 members added, 0 filled in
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
- `explore 8` -> 5 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'with Bitwarden' -> nothing changed
- tap 'Authenticator' -> nothing changed
- tap 'Get verification codes for all' -> nothing changed
- tap 'support 2-step verification.' -> nothing changed
- tap 'Continue' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.12 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 14.2 ms, worst 53.7 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start com.bitwarden.authenticator density 3.0 screen 1170x2289
D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.1 for com.bitwarden.authenticator
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
I/FirebaseCrashlytics: Saved version control info
D/FirebaseSessions: Initializing Firebase Sessions 4.0.1.
D/FirebaseSessions: Notified CRASHLYTICS of new session db2be161bede4a3d9fe8d4005f428009
I/FirebaseInitProvider: FirebaseApp initialization successful
W/GooglePlayServicesUtil: com.bitwarden.authenticator requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for jo6 is not available: k21{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/FirebaseSessions: App foregrounded on com.bitwarden.authenticator
D/FirebaseSessions: Session db2be161bede4a3d9fe8d4005f428009 has not backgrounded yet
D/FirebaseSessions: No process data for com.bitwarden.authenticator
D/FirebaseSessions: Session a0577fc690a3432e9d567da2b0a4a564 has not backgrounded yet
D/FirebaseSessions: No process data map

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
