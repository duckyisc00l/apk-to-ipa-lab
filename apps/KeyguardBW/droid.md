# Android-lite: KeyguardBW

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 124 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.5M
dex2jar: 4 dex files -> 27279 classes
ctorfix: 347 interface-method calls fixed in 191 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 5949 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 826 with too small a max stack
ctorfix: 5956 constructors put back in 5921 classes
app classes: 27480 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; native methods with no stand-in: 111
compat: 50 missing methods rewritten, 3 without helper, 2 classes absent from the rt
java resources: 302 files from the APK added to app.jar
coverage: 97.3% (34522 of 35486 framework uses), 148 missing classes, 144 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.slice.Slice$Builder (66)
- android.app.assist.AssistStructure$ViewNode (44)
- android.service.autofill.Dataset$Builder (38)
- android.app.ApplicationExitInfo (21)
- android.media.MediaDrm (19)
- android.inputmethodservice.InputMethodService (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.view.textclassifier.TextClassification (17)
- android.app.slice.SliceItem (16)
- android.service.credentials.CallingAppInfo (16)
- android.service.quicksettings.TileService (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (14)
- android.service.autofill.FillRequest (14)
- android.service.autofill.Presentations$Builder (14)
- android.media.EncoderProfiles$AudioProfile (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.app.Notification$ProgressStyle (11)
- android.media.ImageWriter (11)
- android.service.autofill.Field$Builder (11)
- android.widget.Magnifier (10)
- android.nfc.tech.IsoDep (9)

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
stack sizes recomputed in 1 classes; verify: 0 of 114536 app methods have code the JVM cannot map
autostub: 198 classes generated (143 overrides inherited from the runtime), 149 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application com.artemchep.keyguard.Main: r0f: Native crypto failed: operation=bootstrap.abi, code=LIBRARY_UNAVAILABLE
- droid-crash: start com.artemchep.keyguard.android.MainActivity: java.lang.ClassCastException: class android.app.Application cannot be cast to class p5d (android.app.Application and p5d are in unnamed module of loader 'app')

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 5 views measured
- one-view relayout: 0.04 ms, 3 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.artemchep.keyguard density 3.0 screen 1170x2289
droid-crash: Application com.artemchep.keyguard.Main: r0f: Native crypto failed: operation=bootstrap.abi, code=LIBRARY_UNAVAILABLE
	at qac.k(Unknown Source)
	at eod.a(Unknown Source)
	at yfm.getValue(Unknown Source)
	at p0f.g(Unknown Source)
	at com.artemchep.keyguard.Main.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at lab.droid.Droid$1.run(Droid.java:65)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:62)
	at lab.droid.headless.Main.main(Main.java:45)

D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
I/DynamiteModule: Considering local module com.google.android.gms.measurement.dynamite:216 and remote module com.google.android.gms.measurement.dynamite:0
I/DynamiteModule: Selected local version of com.google.android.gms.measurement.dynamite
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for psq is not available: tn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for psq is not available: tn5{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: com.artemchep.keyguard requires the Google Play Store, but it is missing.

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- Application com.artemchep.keyguard.Main: r0f: Native crypto failed: operation=bootstrap.abi, code=LIBRARY_UNAVAILABLE (3)
- start com.artemchep.keyguard.android.MainActivity: java.lang.ClassCastException: class android.app.Application cannot be cast to class p5d (android.app.Application and p5d are in unnamed module of loa (2)
