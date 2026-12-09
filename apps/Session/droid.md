# Android-lite: Session

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 15093 classes
ctorfix: 266 interface-method calls fixed in 168 classes
ctorfix: 3433 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 1086 with too small a max stack
ctorfix: 3442 constructors put back in 3319 classes
app classes: 15314 (dropped 12 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 897
compat: 33 missing methods rewritten, 16 without helper, 43 classes absent from the rt
java resources: 201 files from the APK added to app.jar
coverage: 97.6% (76660 of 78519 framework uses), 188 missing classes, 316 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (118)
- android.hardware.camera2.CaptureResult (62)
- android.graphics.SurfaceTexture (48)
- android.hardware.camera2.CaptureRequest (45)
- android.graphics.BitmapRegionDecoder (31)
- android.media.AudioRecord (31)
- android.media.MediaDrm (30)
- android.hardware.camera2.CameraDevice (26)
- android.hardware.Camera (25)
- android.hardware.camera2.CameraManager (23)
- android.media.Image (21)
- android.media.MediaExtractor (21)
- android.media.audiofx.AudioEffect (21)
- android.view.TextureView (20)
- android.opengl.GLException (19)
- android.hardware.camera2.CaptureRequest$Builder (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.graphics.Gainmap (16)
- android.hardware.camera2.params.StreamConfigurationMap (16)
- android.media.AudioRecordingConfiguration (16)
- android.media.MediaRecorder (15)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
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
autostub: 264 classes generated (221 overrides inherited from the runtime), 319 members added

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
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start network.loki.messenger density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
I/PartAndBlobProvider: onCreate()
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.thoughtcrime.securesms.ApplicationContext.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start org.thoughtcrime.securesms.home.HomeActivity: androidx.startup.StartupException: lateinit property textSecurePreferences has not been initialized
	at org.thoughtcrime.securesms.BaseActionBarActivity.getPreferences(Unknown Source)
	at org.thoughtcrime.securesms.BaseActionBarActivity.getTheme(Unknown Source)
	at android.content.Context.setTheme(Context.java:35)
	at android.view.ContextThemeWrapper.setTheme(ContextThemeWrapper.java:14)
	at android.app.Activity.setTheme(Activity.java:52)
	at androidx.appcompat.app.AppCompatActivity.setTheme(Unknown Source)
	at android.app.Activity.attach(Activity.java:42)
	at lab.droid.Droid$9.run(Droid.java:144)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for network.loki.messenger
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.thoughtcrime.securesms.home.HomeActivity: androidx.startup.StartupException: lateinit property textSecurePreferences has not been initialized (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
