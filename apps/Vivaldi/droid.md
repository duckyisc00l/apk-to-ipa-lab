# Android-lite: Vivaldi

android.jar: /tmp/android-34.jar
assets: 880 files in the APK, 0 under names that start with a dot
own APK kept for native code: 125M
dex2jar: 2 dex files -> 21358 classes
ctorfix: 110 interface-method calls fixed in 73 classes
ctorfix: 7 super calls on indirect superinterfaces routed through a direct one in 6 classes
ctorfix: static initialiser taken out of 9 annotation types (0 reads of their fields redirected)
ctorfix: 11688 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1360 shared return tails copied onto their paths in 877 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 479 with too small a max stack, 570 new arrays given a slot of their own
ctorfix: 11693 constructors put back in 11633 classes
app classes: 21787 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; threads given Android's stack size: 2; native methods with no stand-in: 685
compat: 45 missing methods rewritten, 2 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.1% (143055 of 144339 framework uses), 172 missing classes, 238 missing members
type limit: already in MobiVM's compiler
sootcheck: 22431 classes, 78463 methods read, 1 MobiVM can't read (first: dk8 ck8 d(android.nfc.NdefMessage): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.SurfaceControl$Transaction (37)
- android.nfc.NdefRecord (34)
- android.media.MediaDrm (25)
- android.app.ActivityManager$RecentTaskInfo (19)
- android.app.RemoteAction (19)
- android.bluetooth.BluetoothDevice (18)
- android.net.MailTo (17)
- android.view.ViewStructure$HtmlInfo$Builder (17)
- android.graphics.HardwareRenderer (16)
- android.bluetooth.BluetoothGatt (15)
- android.accessibilityservice.AccessibilityServiceInfo (14)
- android.hardware.HardwareBuffer (14)
- android.animation.TimeAnimator (13)
- android.view.DragAndDropPermissions (13)
- android.view.SurfaceControl$Builder (13)
- android.view.textclassifier.TextClassification (12)
- android.bluetooth.le.ScanResult (11)
- android.credentials.Credential (11)
- android.nfc.NdefMessage (11)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.net.http.SslCertificate (10)
- android.view.textclassifier.TextClassifier (10)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Google Cast | not available | AirPlay |
| ML Kit | only the parts bundled in the app work | Vision framework |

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
verify: 0 of 78463 app methods have code the JVM cannot map
lx: translated and assembled on Linux (438M for both iPhone and Simulator)
autostub: 224 classes generated (165 overrides inherited from the runtime), 238 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0
