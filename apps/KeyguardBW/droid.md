# Android-lite: KeyguardBW

android.jar: /tmp/android-34.jar
assets: 128 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.8M
dex2jar: 4 dex files -> 30135 classes
ctorfix: 351 interface-method calls fixed in 191 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 6606 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 28423 shared return tails copied onto their paths in 4458 methods
ctorfix: 8 methods with mixed-up value kinds repaired, 872 with too small a max stack, 1116 new arrays given a slot of their own
ctorfix: 6613 constructors put back in 6578 classes
app classes: 30337 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; native methods with no stand-in: 112
compat: 51 missing methods rewritten, 3 without helper, 2 classes absent from the rt
java resources: 302 files from the APK added to app.jar
coverage: 97.7% (34703 of 35538 framework uses), 128 missing classes, 95 missing members
type limit: already in MobiVM's compiler
	at soot.SootMethod.getBodyFromMethodSource(SootMethod.java:87)
	at soot.SootMethod.retrieveActiveBody(SootMethod.java:321)
	at SootCheck.main(SootCheck.java:75)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.slice.Slice$Builder (66)
- android.app.assist.AssistStructure$ViewNode (46)
- android.service.autofill.Dataset$Builder (44)
- android.app.ApplicationExitInfo (21)
- android.media.MediaDrm (19)
- android.media.EncoderProfiles$VideoProfile (17)
- android.view.textclassifier.TextClassification (17)
- android.app.slice.SliceItem (16)
- android.service.autofill.Presentations$Builder (16)
- android.service.credentials.CallingAppInfo (16)
- android.service.quicksettings.TileService (16)
- android.service.autofill.Field$Builder (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.service.autofill.FillRequest (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.media.ImageWriter (11)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.nfc.tech.IsoDep (9)
- android.media.EncoderProfiles (8)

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
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 126848 app methods have code the JVM cannot map
lx: translated and assembled on Linux (44M for both iPhone and Simulator)
autostub: 172 classes generated (110 overrides inherited from the runtime), 100 members added, 0 filled in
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
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.content.Context.bindService()

## Exploring (taps on the app's screens)
- tap 'Keyguard' -> nothing changed
- tap 'Create an encrypted vault wher' -> nothing changed
- tap 'local data will be stored.' -> nothing changed
- tap 'App password' -> nothing changed; keyboard came up, typed text didn't show
- tap 'Must be at least 6' -> nothing changed
- tap 'symbols long' -> nothing changed
- tap 'Create a vault' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 1.2 ms, worst 14.1 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.artemchep.keyguard density 3.0 screen 1170x2289
D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.1 for com.artemchep.keyguard
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
I/DynamiteModule: Considering local module com.google.android.gms.measurement.dynamite:216 and remote module com.google.android.gms.measurement.dynamite:0
I/DynamiteModule: Selected local version of com.google.android.gms.measurement.dynamite
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
W/FA: Failed to register event listener on calling thread. Trying again on the dynamite thread.
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for iut is not available: fn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for iut is not available: fn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for iut is not available: fn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for iut is not available: fn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
I/FA: App measurement disabled via the manifest

## Not covered yet: Android parts the app called while running (calls)
- android.content.Context.bindService() (1)
