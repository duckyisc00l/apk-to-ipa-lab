# Android-lite: BitwardenAuth

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 15430 classes
ctorfix: 214 interface-method calls fixed in 104 classes
ctorfix: 4 super calls on indirect superinterfaces routed through a direct one in 2 classes
ctorfix: 1203 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 680 with too small a max stack
ctorfix: 1207 constructors put back in 1185 classes
app classes: 15556 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 10; native methods with no stand-in: 2064
compat: 23 missing methods rewritten, 11 without helper, 35 classes absent from the rt
java resources: 155 files from the APK added to app.jar
coverage: 95.7% (24082 of 25163 framework uses), 118 missing classes, 230 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (78)
- android.hardware.camera2.CaptureResult (36)
- android.hardware.camera2.CaptureRequest (34)
- android.graphics.SurfaceTexture (28)
- android.hardware.camera2.CameraAccessException (25)
- android.hardware.camera2.CameraDevice (23)
- android.app.ApplicationExitInfo (20)
- android.media.EncoderProfiles$VideoProfile (17)
- android.view.textclassifier.TextClassification (17)
- android.media.Image (15)
- android.hardware.camera2.CameraManager (14)
- android.hardware.camera2.params.OutputConfiguration (14)
- android.media.CamcorderProfile (14)
- android.hardware.camera2.params.StreamConfigurationMap (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.Image$Plane (12)
- android.media.ImageReader (12)
- android.view.SurfaceControl$Transaction (11)
- android.view.TextureView (11)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.hardware.camera2.CameraCaptureSession (10)
- android.hardware.camera2.CameraCaptureSession$CaptureCallback (10)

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
autostub: 155 classes generated (140 overrides inherited from the runtime), 232 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.Context.getAttributionSource()
- system service android.hardware.biometrics.BiometricManager

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 9 views measured
- one-view relayout: 0.08 ms, 8 views measured

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start com.bitwarden.authenticator density 3.0 screen 1170x2289
D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
droid-missing: android.content.Context.getAttributionSource()
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.0 for com.bitwarden.authenticator
W/GooglePlayServicesUtil: com.bitwarden.authenticator requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for np6 is not available: e31{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
I/FirebaseCrashlytics: Saved version control info
D/FirebaseSessions: Initializing Firebase Sessions 4.0.0.
I/FirebaseInitProvider: FirebaseApp initialization successful
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/FirebaseSessions: Notified CRASHLYTICS of new session 590804f15a1e410183e1d0f88b5de729
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service android.hardware.biometrics.BiometricManager
E/BiometricManager: Failure in canAuthenticate(). BiometricManager was null.
D/FirebaseSessions: App foregrounded on com.bitwarden.authenticator
D/FirebaseSessions: Session 590804f15a1e410183e1d0f88b5de729 has not backgrounded yet
D/FirebaseSessions: No process data for com.bitwarden.authenticator
D/FirebaseSessions: Session 90c7c414d62f42929675ebfcc4d92a0f has not backgrounded yet
D/FirebaseSessions: No process data map
D/FirebaseSessions: No process data for com.bitwarden.authenticator
E/BiometricManager: Failure in canAuthenticate(). BiometricManager was null.
D/FirebaseSessions: Notified CRASHLYTICS of new session bf304751470c4a4390fe262dee297962
E/BiometricManager: Failure in canAuthenticate(). BiometricManager was null.
E/ComposeInternal: Error was captured in composition.
android.content.res.Resources$NotFoundException: xml drawable/ill_authenticator is not a bundled XML file
	at android.content.res.Resources.lab$parser(Resources.java:110)
	at android.content.res.Resources.getXml(Resources.java:114)

## Not covered yet: Android parts the app called while running (calls)
- system service android.hardware.biometrics.BiometricManager (2)
- android.content.Context.getAttributionSource() (2)

## Errors the runtime caught (the app kept going)
- layout: android.content.res.Resources$NotFoundException: xml drawable/ill_authenticator is not a bundled XML file (1)
