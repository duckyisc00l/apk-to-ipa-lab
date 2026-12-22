# Android-lite: Bitwarden

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 27 files in the APK, 0 under names that start with a dot
own APK kept for native code: 13M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 22184 classes
ctorfix: 3809 interface-method calls fixed in 1075 classes
ctorfix: 1278 super calls on indirect superinterfaces routed through a direct one in 639 classes
ctorfix: 3423 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 8664 shared return tails copied onto their paths in 1714 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 501 with too small a max stack, 677 new arrays given a slot of their own
ctorfix: 3428 constructors put back in 3402 classes
app classes: 22345 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 2098
compat: 35 missing methods rewritten, 4 without helper, 4 classes absent from the rt
java resources: 170 files from the APK added to app.jar
coverage: 97.4% (30456 of 31269 framework uses), 116 missing classes, 113 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 22989 classes, 113535 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.assist.AssistStructure$ViewNode (122)
- android.app.slice.Slice$Builder (76)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (25)
- android.app.ApplicationExitInfo (20)
- android.media.EncoderProfiles$VideoProfile (17)
- android.view.textclassifier.TextClassification (17)
- android.app.slice.SliceItem (16)
- android.service.quicksettings.TileService (16)
- android.service.credentials.CallingAppInfo (14)
- android.media.EncoderProfiles$AudioProfile (12)
- android.service.autofill.FillRequest (12)
- android.service.autofill.Dataset$Builder (11)
- android.view.SurfaceControl$Transaction (11)
- android.media.ImageWriter (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.media.EncoderProfiles (8)
- android.text.Annotation (8)
- android.app.slice.SliceSpec (7)
- android.security.KeyPairGeneratorSpec$Builder (7)
- android.service.autofill.Presentations$Builder (7)
- android.service.credentials.CreateCredentialRequest (7)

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
verify: stack sizes recomputed in 4 classes
stack sizes recomputed in 4 classes; verify: 0 of 113535 app methods have code the JVM cannot map
lx: translated and assembled on Linux (62M for both iPhone and Simulator)
autostub: 145 classes generated (104 overrides inherited from the runtime), 118 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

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
- ContentResolver.query content://com.brave.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.android.chrome.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.chrome.beta.AutofillThirdPartyModeContentProviderautofill_third_party_mode
- ContentResolver.query content://com.vivaldi.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/wide/Bitwarden/out/work/app.jar)
- droid-crash: start com.x8bit.bitwarden.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native

## Exploring (taps on the app's screens)
- errors after taps: 0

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
W/GooglePlayServicesUtil: com.x8bit.bitwarden requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for wld is not available: q62{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
D/FirebaseSessions: Initializing Firebase Sessions 4.0.1.
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 21.0.1 for com.x8bit.bitwarden
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
D/FirebaseSessions: Notified CRASHLYTICS of new session ee85e864269042b68da17e5e87217d17
I/FirebaseInitProvider: FirebaseApp initialization successful
I/FirebaseCrashlytics: Saved version control info
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/wide/Bitwarden/out/work/app.jar)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Structure.setAlignType(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query content://com.vivaldi.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode (1)
- ContentResolver.query content://com.chrome.beta.AutofillThirdPartyModeContentProviderautofill_third_party_mode (1)
- ContentResolver.query content://com.brave.browser.AutofillThirdPartyModeContentProviderautofill_third_party_mode (1)
- ContentResolver.query content://com.android.chrome.AutofillThirdPartyModeContentProviderautofill_third_party_mode (1)

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Bitwarden/out/work/rt-headless:/tmp/wide/Bitward (3)
- start com.x8bit.bitwarden.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native (2)
