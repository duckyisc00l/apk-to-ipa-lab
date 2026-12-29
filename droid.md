# Android-lite: wTelegram

android.jar: /tmp/android-34.jar
assets: 197 files in the APK, 0 under names that start with a dot
own APK kept for native code: 15M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 4 dex files -> 22385 classes
ctorfix: 2 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 2489 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix:   b3e implements [ipe]
ctorfix: 1 classes given the empty interface they are stored as (R8 dropped it, ART does not check)
ctorfix: 1861 shared return tails copied onto their paths in 1087 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 2229 new arrays given a slot of their own
ctorfix: 2499 constructors put back in 2441 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 22716 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 516
compat: 14 missing methods rewritten, 0 without helper, 4 classes absent from the rt
java resources: 128 files from the APK added to app.jar
coverage: 99.8% (546496 of 547511 framework uses), 110 missing classes, 173 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.RuntimeShader (72)
- android.telecom.Connection (39)
- android.telephony.SubscriptionManager (29)
- android.telephony.SubscriptionInfo (28)
- android.opengl.GLException (23)
- android.media.MediaRouter2$RoutingController (21)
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
- android.media.RemoteControlClient (10)
- android.graphics.HardwareRenderer (9)
- android.animation.TimeAnimator (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.media.MediaMuxer (8)
- android.telephony.SmsManager (8)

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
autostub: 155 classes generated (102 overrides inherited from the runtime), 166 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 3 (javax.microedition.khronos.egl.EGLContext, javax.microedition.khronos.egl.EGL10, javax.microedition.khronos.egl.EGLConfig)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.app.ActivityManager.isBackgroundRestricted()
- android.view.WindowManager.addCrossWindowBlurEnabledListener()
- EGL window surface on android.graphics.SurfaceTexture
- android.view.inspector.WindowInspector.getGlobalWindowViews()
- android.content.Context.bindIsolatedService()
- android.view.PixelCopy.request()

## Exploring (taps on the app's screens)
- tap 'Fast' -> nothing changed
- tap 'Telegram' -> nothing changed
- tap 'Switch to night theme' -> the screen changed
- tap 'Switch to day theme' -> the screen changed
- tap 'The world's fastest messaging' -> nothing changed
- tap 'It is free and secure.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 47 views measured
- one-view relayout: 0.14 ms, 35 views measured

## Speed on the bench (taps)
- tap response: median 62.2 ms, worst 1063.7 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)
- GL context ES 2
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start org.telegram.messenger.web density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/GooglePlayServicesUtil: org.telegram.messenger.web requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for lnd is not available: hq2{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-missing: android.app.ActivityManager.isBackgroundRestricted()
droid-missing: android.view.WindowManager.addCrossWindowBlurEnabledListener()
headless: GL context ES 2
droid-missing: EGL window surface on android.graphics.SurfaceTexture

## Not covered yet: Android parts the app called while running (calls)
- android.view.inspector.WindowInspector.getGlobalWindowViews() (2)
- android.view.WindowManager.addCrossWindowBlurEnabledListener() (2)
- android.app.ActivityManager.isBackgroundRestricted() (2)
- EGL window surface on android.graphics.SurfaceTexture (2)
- android.view.PixelCopy.request() (1)
- android.content.Context.bindIsolatedService() (1)
- Cannot run program "/system/bin/netcfg": an iPhone app can't start other programs (1)
