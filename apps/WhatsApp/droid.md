# Android-lite: WhatsApp

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 231 files in the APK, 0 under names that start with a dot
own APK kept for native code: 53M
dex2jar: 16 dex files -> 132885 classes
ctorfix: static initialiser taken out of 1 annotation types (1 reads of their fields redirected)
ctorfix: 22256 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 20 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 22256 constructors put back in 22170 classes
app classes: 133681 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 15; native methods with no stand-in: 3390
compat: 55 missing methods rewritten, 4 without helper, 10 classes absent from the rt
java resources: 102 files from the APK added to app.jar
coverage: 99.5% (629841 of 633169 framework uses), 325 missing classes, 478 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (164)
- android.graphics.RuntimeShader (132)
- android.telecom.Connection (80)
- android.transition.TransitionSet (75)
- android.app.ApplicationExitInfo (72)
- android.media.MediaMuxer (65)
- android.net.wifi.p2p.WifiP2pManager (46)
- android.telephony.SubscriptionInfo (40)
- android.telephony.SubscriptionManager (40)
- android.speech.SpeechRecognizer (39)
- android.bluetooth.BluetoothDevice (38)
- android.transition.TransitionValues (35)
- android.graphics.BitmapRegionDecoder (32)
- android.graphics.pdf.PdfRenderer$Page (28)
- android.telecom.DisconnectCause (23)
- android.graphics.pdf.PdfRenderer (21)
- android.transition.Fade (21)
- android.media.MediaDrm (18)
- android.telephony.PhoneNumberUtils (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.telecom.CallAudioState (17)
- android.view.textclassifier.TextClassifier (17)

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
| Google Maps | works on Apple Maps (MapKit): camera, markers, lines, polygons, circles, taps, drags and my location; Street View, tile and ground overlays, JSON map styles and custom info windows aren't drawn | nothing: no Google Maps API key or Maps billing (MapKit is free with the app) |
| Wear OS | not available | - |
| Nearby | not available | Multipeer Connectivity |
| ML Kit | only the parts bundled in the app work | Vision framework |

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
  <key>com.apple.developer.associated-domains</key><array><string>applinks:whatsapp.com</string><string>applinks:www.whatsapp.com</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 533745 app methods have code the JVM cannot map
autostub: 440 classes generated (376 overrides inherited from the runtime), 470 members added, 0 filled in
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
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: 'boolean com.whatsapp.infra.crash.breakpad.BreakpadManager.setUpBreakpad(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, boolean)'
- droid-crash: start com.whatsapp.registration.app.EULA: java.lang.IllegalStateException: Dependencies are not set. Call setDependencies() first.

## Exploring (taps on the app's screens)
- tap 'Welcome to WhatsApp' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 17 views measured
- one-view relayout: 0.87 ms, 11 views measured

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start com.whatsapp density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ProcessNameUtil: getMyProcessName
I/ProcessNameUtil: isSecondaryProcess/process name: com.whatsapp/processing time: 1 ms
W/SoLoader: Initializing SoLoader: 0
E/SysUtil: Cannot get primaryCpuAbi
java.lang.NoSuchFieldException: primaryCpuAbi
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at X.0CB.A01(Unknown Source)
	at X.0C5.A01(Unknown Source)
	at X.0Bw.A00(Unknown Source)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.onCreate(Unknown Source)
	at X.005.onCreateWithUltralightReady(Unknown Source)
	at X.005.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

W/SysUtil: Falling back to device supported ABIs: [arm64-v8a], nativeLibraryDir: /tmp/wide/WhatsApp/out/work/bundle
I/SoLoader: Recording new base apk path: /tmp/wide/WhatsApp/out/work/bundle/base.apk
Previously recorded 0 base apk paths.
E/SysUtil: Cannot get primaryCpuAbi
java.lang.NoSuchFieldException: primaryCpuAbi
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.whatsapp.registration.app.EULA: java.lang.IllegalStateException: Dependencies are not set. Call setDependencies() first. (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: 'boolean com.whatsapp.infra.crash.breakpad.BreakpadManager.setUpBreakpad(java.lang.String, java.lang.String, java.lang.String, java.lang.String, i (2)
