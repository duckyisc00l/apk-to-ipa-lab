# Android-lite: KeyguardBW

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 4 dex files -> 26893 classes
ctorfix: 345 interface-method calls fixed in 189 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 5872 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 820 with too small a max stack
ctorfix: 5879 constructors put back in 5844 classes
app classes: 27094 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; native methods with no stand-in: 111
compat: 36 missing methods rewritten, 11 without helper, 32 classes absent from the rt
java resources: 302 files from the APK added to app.jar
coverage: 94.9% (33425 of 35211 framework uses), 205 missing classes, 277 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (83)
- android.app.slice.Slice$Builder (66)
- android.app.assist.AssistStructure$ViewNode (44)
- android.service.autofill.Dataset$Builder (38)
- android.hardware.camera2.CaptureRequest (36)
- android.hardware.camera2.CaptureResult (36)
- android.preference.Preference (36)
- android.graphics.SurfaceTexture (31)
- android.media.Image$Plane (31)
- android.media.Image (29)
- android.hardware.camera2.CameraAccessException (25)
- android.hardware.camera2.CameraDevice (23)
- android.app.ApplicationExitInfo (21)
- android.app.ActivityOptions (20)
- android.media.MediaDrm (19)
- android.hardware.camera2.CameraManager (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.view.textclassifier.TextClassification (17)
- android.app.slice.SliceItem (16)
- android.service.credentials.CallingAppInfo (16)
- android.service.quicksettings.TileService (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (14)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
| Wear OS | not available | - |
| ML Kit | only the parts bundled in the app work | Vision framework |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.applesignin`: Sign in with Apple

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 268 classes generated (198 overrides inherited from the runtime), 279 members added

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
- android.content.pm.PackageManager.isInstantApp()
- system service appops

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 3 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.artemchep.keyguard density 3.0 screen 1170x2289
droid: application class com.artemchep.keyguard.Main failed: wre: Native crypto failed: operation=bootstrap.abi, code=LIBRARY_UNAVAILABLE
D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.1 for com.artemchep.keyguard
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
I/DynamiteModule: Considering local module com.google.android.gms.measurement.dynamite:216 and remote module com.google.android.gms.measurement.dynamite:0
I/DynamiteModule: Selected local version of com.google.android.gms.measurement.dynamite
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
droid-missing: android.content.Context.getAttributionSource()
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for vdq is not available: hh5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for vdq is not available: hh5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
droid-missing: android.content.pm.PackageManager.isInstantApp()
I/FA: App measurement disabled via the manifest
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for vdq is not available: hh5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for vdq is not available: hh5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
I/FA: App measurement initialized, version: 192000
I/FA: To enable debug logging run: adb shell setprop log.tag.FA VERBOSE
E/FA: Could not find SystemProperties class: java.lang.ClassNotFoundException: android.os.SystemProperties: l7p.U(Unknown Source)
I/FA: To enable faster debug mode event logging run:
  adb shell setprop debug.firebase.analytics.app com.artemchep.keyguard
W/FlagStore: Unable to update local snapshot for com.google.android.gms.measurement#com.artemchep.keyguard, may result in stale flags.
java.util.concurrent.ExecutionException: rhq: 17: 17: API: Phenotype.API is not available on this device. Connection failed with: hh5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at g2.h(Unknown Source)
	at g2.get(Unknown Source)
	at u2c.o(Unknown Source)
	at ms6.e(Unknown Source)
	at ms6.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)

## Not covered yet: Android parts the app called while running (calls)
- android.content.pm.PackageManager.isInstantApp() (2)
- android.content.Context.getAttributionSource() (2)
- system service appops (1)

## Errors the runtime caught (the app kept going)
- start com.artemchep.keyguard.android.MainActivity: java.lang.ClassCastException: class android.app.Application cannot be cast to class ywc (android.app.Application and ywc are in unnamed module of loa (1)
