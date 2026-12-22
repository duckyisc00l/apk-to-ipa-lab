# Android-lite: Signal

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 37 files in the APK, 0 under names that start with a dot
own APK kept for native code: 39M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 43896 classes
ctorfix: 2 interface-method calls fixed in 1 classes
ctorfix: 4870 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 14836 shared return tails copied onto their paths in 3527 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1706 new arrays given a slot of their own
ctorfix: 4881 constructors put back in 4761 classes
app classes: 44229 (dropped 14 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 1795
compat: 22 missing methods rewritten, 4 without helper, 6 classes absent from the rt
java resources: 771 files from the APK added to app.jar
coverage: 99.1% (128194 of 129390 framework uses), 172 missing classes, 248 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 44873 classes, 264673 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (30)
- android.telecom.Connection (30)
- android.graphics.BitmapRegionDecoder (25)
- android.media.AudioRecordingConfiguration (25)
- android.text.Annotation (23)
- android.telecom.DisconnectCause (21)
- android.net.wifi.p2p.WifiP2pManager (19)
- android.opengl.GLException (19)
- android.graphics.Gainmap (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (16)
- android.media.MediaMuxer (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.app.ApplicationExitInfo (13)
- android.drm.DrmManagerClient (13)
- android.os.SharedMemory (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (12)
- android.media.browse.MediaBrowser (12)
- android.view.SurfaceControl$Transaction (12)
- android.view.inputmethod.DeleteRangeGesture (12)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| One Tap / Identity sign-in | not mapped: fails cleanly | use the Google Sign-In client, which becomes Sign in with Apple |
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
| Google Maps | works on Apple Maps (MapKit): camera, markers, lines, polygons, circles, taps, drags and my location; Street View, tile and ground overlays, JSON map styles and custom info windows aren't drawn | nothing: no Google Maps API key or Maps billing (MapKit is free with the app) |
| Google Pay | not available | Apple Pay |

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
  <key>com.apple.developer.associated-domains</key><array><string>applinks:signal.art</string><string>applinks:signal.group</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 264673 app methods have code the JVM cannot map
lx: translated and assembled on Linux (65M for both iPhone and Simulator)
autostub: 235 classes generated (213 overrides inherited from the runtime), 251 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.inject.Provider, java.lang.ClassValue)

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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start org.thoughtcrime.securesms.MainActivity: androidx.startup.StartupException: lateinit property _application has not been initialized
- droid-crash: uncaught on signal-bounded-0: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-2: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-3: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-5: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-6: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-4: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-7: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-1: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-11: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-10: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-8: java.lang.ExceptionInInitializerError
- droid-crash: uncaught on signal-bounded-12: androidx.startup.StartupException: lateinit property _application has not been initialized
- droid-crash: uncaught on signal-bounded-13: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-9: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-16: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-17: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-14: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-20: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-15: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-18: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-19: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-24: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-23: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-25: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-22: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.04 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.thoughtcrime.securesms density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- uncaught on signal-bounded-9: androidx.startup.StartupException: lateinit property provider has not been initialized (2)
- uncaught on signal-bounded-8: java.lang.ExceptionInInitializerError (2)
- uncaught on signal-bounded-7: androidx.startup.StartupException: lateinit property provider has not been initialized (2)
- uncaught on signal-bounded-6: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (2)
- uncaught on signal-bounded-5: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (2)
- uncaught on signal-bounded-4: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (2)
- uncaught on signal-bounded-3: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (2)
- uncaught on signal-bounded-2: androidx.startup.StartupException: lateinit property provider has not been initialized (2)
- uncaught on signal-bounded-24: androidx.startup.StartupException: lateinit property provider has not been initialized (2)
- uncaught on signal-bounded-23: androidx.startup.StartupException: lateinit property provider has not been initialized (2)
- uncaught on signal-bounded-20: androidx.startup.StartupException: lateinit property provider has not been initialized (2)
- uncaught on signal-bounded-1: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (2)
- uncaught on signal-bounded-19: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (2)
- uncaught on signal-bounded-18: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (2)
- uncaught on signal-bounded-17: androidx.startup.StartupException: lateinit property provider has not been initialized (2)
