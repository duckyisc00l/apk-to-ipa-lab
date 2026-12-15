# Android-lite: Telegram

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 197 files in the APK, 0 under names that start with a dot
own APK kept for native code: 15M
dex2jar: 4 dex files -> 22385 classes
ctorfix: 2 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 2489 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 2499 constructors put back in 2441 classes
app classes: 22716 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 516
compat: 14 missing methods rewritten, 1 without helper, 4 classes absent from the rt
java resources: 128 files from the APK added to app.jar
coverage: 99.8% (546157 of 547509 framework uses), 130 missing classes, 203 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.TransitionSet (93)
- android.graphics.RuntimeShader (72)
- android.transition.TransitionValues (60)
- android.telecom.Connection (39)
- android.telephony.SubscriptionManager (29)
- android.telephony.SubscriptionInfo (28)
- android.transition.Transition (26)
- android.transition.Fade (25)
- android.transition.TransitionManager (24)
- android.opengl.GLException (23)
- android.media.MediaRouter2$RoutingController (21)
- android.transition.ChangeBounds (21)
- android.media.MediaDrm (18)
- android.media.MediaRoute2Info (18)
- android.view.RoundedCorner (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.AudioRecordingConfiguration (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.media.MediaRouter2 (13)
- android.os.SharedMemory (13)
- android.hardware.biometrics.BiometricPrompt$Builder (12)
- android.media.RemoteControlClient$MetadataEditor (12)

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
| Google Cast | not available | AirPlay |
| Google Pay | not available | Apple Pay |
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
  <key>com.apple.developer.associated-domains</key><array><string>applinks:telegram.me</string><string>applinks:telegram.dog</string><string>applinks:t.me</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 120011 app methods have code the JVM cannot map
autostub: 180 classes generated (120 overrides inherited from the runtime), 189 members added, 0 filled in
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
- droid-crash: Application.onCreate: java.lang.RuntimeException: can't load native libraries arm64-v8a lookup folder arm64-v8a
- droid-crash: start org.telegram.ui.LaunchActivity: java.lang.UnsatisfiedLinkError: 'int org.telegram.tgnet.ConnectionsManager.native_isTestBackend(int)'

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.07 ms, 4 views measured

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start org.telegram.messenger.web density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
W/GooglePlayServicesUtil: org.telegram.messenger.web requires the Google Play Store, but it is missing.
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/GoogleApiManager: The service for lnd is not available: hq2{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.RuntimeException: can't load native libraries arm64-v8a lookup folder arm64-v8a
	at org.telegram.messenger.a.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-crash: start org.telegram.ui.LaunchActivity: java.lang.UnsatisfiedLinkError: 'int org.telegram.tgnet.ConnectionsManager.native_isTestBackend(int)'
	at org.telegram.tgnet.ConnectionsManager.native_isTestBackend(Native Method)
	at d97.<init>(Unknown Source)
	at d97.s1(Unknown Source)
	at d97.e1(Unknown Source)
	at s76.<init>(Unknown Source)
	at s76.D0(Unknown Source)
	at org.telegram.messenger.a.u(Unknown Source)
	at org.telegram.ui.LaunchActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.telegram.ui.LaunchActivity: java.lang.UnsatisfiedLinkError: 'int org.telegram.tgnet.ConnectionsManager.native_isTestBackend(int)' (3)
- Application.onCreate: java.lang.RuntimeException: can't load native libraries arm64-v8a lookup folder arm64-v8a (3)
