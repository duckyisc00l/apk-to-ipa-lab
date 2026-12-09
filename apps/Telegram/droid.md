# Android-lite: Telegram

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 4 dex files -> 22385 classes
ctorfix: 2 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 2489 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 2499 constructors put back in 2441 classes
app classes: 22717 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 516
compat: 9 missing methods rewritten, 4 without helper, 7 classes absent from the rt
java resources: 128 files from the APK added to app.jar
coverage: 99.4% (544145 of 547508 framework uses), 213 missing classes, 409 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.TextureView (203)
- android.media.MediaExtractor (185)
- android.graphics.SurfaceTexture (101)
- android.transition.TransitionSet (93)
- android.hardware.Camera (79)
- android.media.AudioRecord (78)
- android.hardware.camera2.CameraCharacteristics (77)
- android.graphics.RuntimeShader (72)
- android.transition.TransitionValues (60)
- android.hardware.Camera$Parameters (56)
- android.widget.TableRow$LayoutParams (43)
- android.media.SoundPool (42)
- android.telecom.Connection (39)
- android.hardware.camera2.CameraDevice (34)
- android.app.SearchableInfo (31)
- android.hardware.camera2.CaptureRequest$Builder (29)
- android.telephony.SubscriptionManager (29)
- android.telephony.SubscriptionInfo (28)
- android.hardware.Camera$CameraInfo (26)
- android.system.OsConstants (26)
- android.transition.Transition (26)
- android.transition.Fade (25)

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
autostub: 309 classes generated (220 overrides inherited from the runtime), 367 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start org.telegram.messenger.web density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
droid-missing: android.content.Context.getAttributionSource()
I/FirebaseInitProvider: FirebaseApp initialization successful
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/GooglePlayServicesUtil: org.telegram.messenger.web requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for lnd is not available: hq2{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.RuntimeException: can't load native libraries arm64-v8a lookup folder arm64-v8a
	at org.telegram.messenger.a.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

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
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

W/Firebase-Installations: Error when communicating with the Firebase Installations server API. HTTP response: [403 Forbidden: {
  "error": {
    "code": 403,

## Not covered yet: Android parts the app called while running (calls)
- android.content.Context.getAttributionSource() (2)

## Errors the runtime caught (the app kept going)
- start org.telegram.ui.LaunchActivity: java.lang.UnsatisfiedLinkError: 'int org.telegram.tgnet.ConnectionsManager.native_isTestBackend(int)' (2)
- Application.onCreate: java.lang.RuntimeException: can't load native libraries arm64-v8a lookup folder arm64-v8a (2)
