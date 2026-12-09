# Android-lite: Bitwarden

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 22001 classes
ctorfix: 703 interface-method calls fixed in 205 classes
ctorfix: 4 super calls on indirect superinterfaces routed through a direct one in 2 classes
ctorfix: 3410 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 788 with too small a max stack
ctorfix: 3415 constructors put back in 3389 classes
app classes: 22166 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 2077
compat: 23 missing methods rewritten, 12 without helper, 37 classes absent from the rt
java resources: 171 files from the APK added to app.jar
coverage: 95.0% (29946 of 31510 framework uses), 170 missing classes, 234 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.assist.AssistStructure$ViewNode (122)
- android.hardware.camera2.CameraCharacteristics (80)
- android.app.slice.Slice$Builder (76)
- android.hardware.camera2.CaptureResult (36)
- android.hardware.camera2.CaptureRequest (34)
- android.media.Image$Plane (34)
- android.media.Image (33)
- android.graphics.SurfaceTexture (28)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (25)
- android.hardware.camera2.CameraAccessException (25)
- android.app.ActivityOptions (24)
- android.hardware.camera2.CameraDevice (23)
- android.app.ApplicationExitInfo (20)
- android.media.EncoderProfiles$VideoProfile (17)
- android.view.textclassifier.TextClassification (17)
- android.app.slice.SliceItem (16)
- android.service.quicksettings.TileService (16)
- android.hardware.camera2.CameraManager (14)
- android.hardware.camera2.params.OutputConfiguration (14)
- android.media.CamcorderProfile (14)
- android.service.credentials.CallingAppInfo (14)
- android.hardware.camera2.params.StreamConfigurationMap (12)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
| ML Kit | only the parts bundled in the app work | Vision framework |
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
autostub: 217 classes generated (176 overrides inherited from the runtime), 236 members added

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
- ContentResolver.query content://com.brave.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.android.chrome.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.chrome.beta.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.vivaldi.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start com.x8bit.bitwarden density 3.0 screen 1170x2289
D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.0 for com.x8bit.bitwarden
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
I/FirebaseCrashlytics: Saved version control info
D/FirebaseSessions: Initializing Firebase Sessions 4.0.0.
droid-missing: android.content.Context.getAttributionSource()
D/FirebaseSessions: Notified CRASHLYTICS of new session 96c0afa4115243f18b6846285968eeea
W/GooglePlayServicesUtil: com.x8bit.bitwarden requires the Google Play Store, but it is missing.
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
I/FirebaseInitProvider: FirebaseApp initialization successful
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/GoogleApiManager: The service for god is not available: m72{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.jar:/tmp/slf4j-api-2.0.16.jar:/tmp/wide/Bitwarden/out/work/app.jar)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Structure.setAlignType(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.bitwarden.sdk.UniffiRustCallStatus.<init>(Unknown Source)
	at com.bitwarden.sdk.Bitwarden_uniffiKt.initLogger(Unknown Source)
	at aw8.<init>(Unknown Source)
	at mk2.a(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.content.Context.getAttributionSource() (2)
- ContentResolver.query content://com.vivaldi.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode (1)
- ContentResolver.query content://com.chrome.beta.AutofillThirdPartyModeContentProviderautofill_third_party_mode (1)
- ContentResolver.query content://com.brave.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode (1)
- ContentResolver.query content://com.android.chrome.AutofillThirdPartyModeContentProviderautofill_third_party_mode (1)

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/sqlite-jdbc- (2)
- start com.x8bit.bitwarden.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native (1)
