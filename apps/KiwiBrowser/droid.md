# Android-lite: KiwiBrowser

android.jar: /tmp/android-34.jar
assets: 86 files in the APK, 0 under names that start with a dot
own APK kept for native code: 73M
dex2jar: 1 dex files -> 13071 classes
ctorfix: 64 interface-method calls fixed in 50 classes
ctorfix: 2099 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2377 shared return tails copied onto their paths in 1193 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 548 with too small a max stack, 306 new arrays given a slot of their own
ctorfix: 2108 constructors put back in 2060 classes
app classes: 13311 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; threads given Android's stack size: 1; native methods with no stand-in: 2090
compat: 15 missing methods rewritten, 1 without helper, 2 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.2% (96994 of 97759 framework uses), 124 missing classes, 183 missing members
type limit: already in MobiVM's compiler
sootcheck: 13955 classes, 49911 methods read, 1 MobiVM can't read (first: uL0 tL0 d(android.nfc.NdefMessage): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.nfc.NdefRecord (34)
- android.media.MediaDrm (24)
- android.bluetooth.BluetoothGatt (14)
- android.net.MailTo (12)
- android.view.ViewStructure$HtmlInfo$Builder (12)
- android.accessibilityservice.AccessibilityServiceInfo (11)
- android.bluetooth.le.ScanResult (11)
- android.nfc.NdefMessage (11)
- android.net.http.SslCertificate (10)
- android.bluetooth.BluetoothDevice (9)
- android.bluetooth.BluetoothGattCharacteristic (9)
- android.hardware.usb.UsbRequest (9)
- android.app.ActivityManager$RecentTaskInfo (8)
- android.app.RemoteAction (8)
- android.speech.SpeechRecognizer (8)
- android.view.textclassifier.TextClassifier (8)
- android.widget.Magnifier (8)
- android.animation.TimeAnimator (7)
- android.app.Presentation (7)
- android.net.http.SslCertificate$DName (7)
- android.view.textclassifier.SelectionEvent (7)
- android.adservices.measurement.DeletionRequest$Builder (6)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Google Cast | not available | AirPlay |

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
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 49911 app methods have code the JVM cannot map
lx: translated and assembled on Linux (334M for both iPhone and Simulator)
autostub: 170 classes generated (136 overrides inherited from the runtime), 181 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0
