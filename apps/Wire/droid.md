# Android-lite: Wire

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 7 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 23490 classes
ctorfix: 261 interface-method calls fixed in 124 classes
ctorfix: 66 super calls on indirect superinterfaces routed through a direct one in 43 classes
ctorfix: 6194 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 25752 shared return tails copied onto their paths in 3630 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 1304 with too small a max stack, 745 new arrays given a slot of their own
ctorfix: 6200 constructors put back in 6157 classes
app classes: 23757 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 14; native methods with no stand-in: 188
compat: 57 missing methods rewritten, 1 without helper, 4 classes absent from the rt
java resources: 192 files from the APK added to app.jar
coverage: 98.6% (40197 of 40765 framework uses), 93 missing classes, 141 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 24401 classes, 101796 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (17)
- android.media.AudioRecordingConfiguration (16)
- android.graphics.pdf.PdfRenderer$Page (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.graphics.Movie (12)
- android.media.MediaMuxer (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.app.Notification$ProgressStyle (11)
- android.widget.Magnifier (10)
- android.graphics.pdf.PdfRenderer (9)
- android.media.ImageWriter (9)
- android.app.ApplicationExitInfo (8)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.media.LoudnessCodecController (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)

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
verify: stack sizes recomputed in 3 classes
stack sizes recomputed in 3 classes; verify: 0 of 101796 app methods have code the JVM cannot map
lx: translated and assembled on Linux (68M for both iPhone and Simulator)
autostub: 134 classes generated (138 overrides inherited from the runtime), 150 members added, 0 filled in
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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start com.wire.android.ui.WireActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.03 ms, 3 views measured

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
	at oa2.a(Unknown Source)
	at s85.<init>(Unknown Source)
	at u70.a(Unknown Source)
	at em6.getValue(Unknown Source)
	at em6.a(Unknown Source)
	at i11.a(Unknown Source)
	at em6.getValue(Unknown Source)
	at em6.a(Unknown Source)
	at dw1.a(Unknown Source)
	at oym.d(Unknown Source)
	at b0.a(Unknown Source)
	at em6.getValue(Unknown Source)
	at em6.a(Unknown Source)
	at com.wire.android.WireApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/WireActivity: startup:activity.onCreate.begin

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.wire.android.ui.WireActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
