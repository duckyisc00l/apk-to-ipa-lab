# Android-lite: Wire

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 23343 classes
ctorfix: 261 interface-method calls fixed in 125 classes
ctorfix: 66 super calls on indirect superinterfaces routed through a direct one in 43 classes
ctorfix: 6159 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 1302 with too small a max stack
ctorfix: 6165 constructors put back in 6122 classes
app classes: 23612 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 14; native methods with no stand-in: 188
compat: 39 missing methods rewritten, 16 without helper, 38 classes absent from the rt
java resources: 194 files from the APK added to app.jar
coverage: 96.3% (39228 of 40739 framework uses), 158 missing classes, 318 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (53)
- android.hardware.camera2.CameraCaptureSession$CaptureCallback (45)
- android.graphics.SurfaceTexture (39)
- android.hardware.camera2.CaptureRequest (37)
- android.media.AudioRecord (33)
- android.hardware.camera2.CameraCaptureSession$StateCallback (30)
- android.media.Image (21)
- android.hardware.camera2.CameraDevice (20)
- android.hardware.camera2.CaptureResult (19)
- android.app.ApplicationExitInfo (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (17)
- android.media.AudioRecordingConfiguration (16)
- android.media.ImageReader (16)
- android.graphics.pdf.PdfRenderer$Page (15)
- android.hardware.camera2.CameraDevice$StateCallback (14)
- android.hardware.camera2.params.OutputConfiguration (14)
- android.media.MediaExtractor (14)
- android.media.audiofx.AudioEffect (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.hardware.camera2.params.StreamConfigurationMap (13)
- android.media.Image$Plane (13)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |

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
autostub: 215 classes generated (215 overrides inherited from the runtime), 322 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.02 ms, 3 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.wire density 3.0 screen 1170x2289
W/GooglePlayServicesUtil: com.wire requires the Google Play Store, but it is missing.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/WireApplication: startup:application.onCreate.begin
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at eu1.a(Unknown Source)
	at a85.<init>(Unknown Source)
	at t70.a(Unknown Source)
	at jl6.getValue(Unknown Source)
	at jl6.a(Unknown Source)
	at h11.a(Unknown Source)
	at jl6.getValue(Unknown Source)
	at jl6.a(Unknown Source)
	at xv1.a(Unknown Source)
	at ysm.d(Unknown Source)
	at b0.a(Unknown Source)
	at jl6.getValue(Unknown Source)
	at jl6.a(Unknown Source)
	at com.wire.android.WireApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/WireActivity: startup:activity.onCreate.begin
droid-crash: start com.wire.android.ui.WireActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at eu1.a(Unknown Source)
	at a85.<init>(Unknown Source)
	at t70.a(Unknown Source)
	at jl6.getValue(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.wire.android.ui.WireActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
