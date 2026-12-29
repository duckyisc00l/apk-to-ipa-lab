# Android-lite: wBrave

android.jar: /tmp/android-34.jar
assets: 341 files in the APK, 0 under names that start with a dot
own APK kept for native code: 103M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 27516 classes
ctorfix: 158 interface-method calls fixed in 97 classes
ctorfix: 7 super calls on indirect superinterfaces routed through a direct one in 6 classes
ctorfix: static initialiser taken out of 9 annotation types (0 reads of their fields redirected)
ctorfix: 15096 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 13554 shared return tails copied onto their paths in 5775 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 741 with too small a max stack, 1215 new arrays given a slot of their own
ctorfix: 15102 constructors put back in 15026 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 28062 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; threads given Android's stack size: 2; native methods with no stand-in: 704
compat: 52 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.0% (172184 of 173906 framework uses), 218 missing classes, 296 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (45)
- android.view.SurfaceControl$Transaction (37)
- android.app.assist.AssistStructure$ViewNode (36)
- android.nfc.NdefRecord (34)
- android.app.RemoteAction (20)
- android.graphics.HardwareRenderer (20)
- android.animation.TimeAnimator (19)
- android.app.ActivityManager$RecentTaskInfo (19)
- android.bluetooth.BluetoothDevice (18)
- android.hardware.HardwareBuffer (17)
- android.hardware.biometrics.BiometricPrompt$Builder (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.net.MailTo (17)
- android.view.ViewStructure$HtmlInfo$Builder (17)
- android.bluetooth.BluetoothGatt (15)
- android.media.MediaRoute2Info (15)
- android.media.MediaRouter2$RoutingController (15)
- android.accessibilityservice.AccessibilityServiceInfo (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.net.VpnService$Builder (14)
- android.media.MediaRouter2 (13)
- android.view.SurfaceControl$Builder (13)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
| Play Integrity | not available: the call fails (no faking Google's verdict) | App Attest on iPhone, checked by your server |
| SafetyNet | not available: the call fails | App Attest / DeviceCheck on iPhone |
| Google Cast | not available | AirPlay |
| ML Kit | only the parts bundled in the app work | Vision framework |
| In-app review | works as Apple's rating prompt (SKStoreReviewController); iPhone decides when it shows | nothing |
| In-app updates | not available: updates come from the App Store | - |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `aps-environment`: push (APNs); use development for Xcode test builds
- `com.apple.developer.applesignin`: Sign in with Apple
- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>aps-environment</key><string>production</string>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:brave.com</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 102604 app methods have code the JVM cannot map
autostub: 281 classes generated (207 overrides inherited from the runtime), 294 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0
