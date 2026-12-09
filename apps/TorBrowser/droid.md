# Android-lite: TorBrowser

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 3 dex files -> 34144 classes
ctorfix: 1569 interface-method calls fixed in 550 classes
ctorfix: 318 super calls on indirect superinterfaces routed through a direct one in 118 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 6250 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 735 with too small a max stack
ctorfix: 6255 constructors put back in 6208 classes
app classes: 34625 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 724
compat: 34 missing methods rewritten, 8 without helper, 26 classes absent from the rt
java resources: 182 files from the APK added to app.jar
coverage: 98.3% (86307 of 87835 framework uses), 159 missing classes, 395 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.NumberPicker (49)
- android.util.AtomicFile (36)
- android.app.SearchableInfo (31)
- android.provider.DocumentsContract (30)
- android.media.MediaDrm (24)
- android.view.inputmethod.BaseInputConnection (24)
- android.view.inputmethod.InputConnectionWrapper (21)
- android.app.assist.AssistStructure$ViewNode (18)
- android.media.ImageReader (17)
- android.media.Image (16)
- android.view.inputmethod.InputContentInfo (16)
- android.app.ActivityOptions (14)
- android.hardware.camera2.CameraCharacteristics (14)
- android.hardware.camera2.CaptureRequest$Builder (14)
- android.view.TextureView (13)
- android.view.textclassifier.TextClassification (13)
- android.widget.Magnifier (13)
- android.hardware.camera2.CameraDevice (12)
- android.graphics.SurfaceTexture (11)
- android.speech.tts.TextToSpeech (11)
- android.view.KeyCharacterMap (11)
- android.content.UriPermission (9)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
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
autostub: 225 classes generated (243 overrides inherited from the runtime), 393 members added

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
droid: start org.torproject.torbrowser density 3.0 screen 1170x2289
W/FirebaseApp: Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.
I/FirebaseInitProvider: FirebaseApp initialization unsuccessful
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/glean/GleanCrashReporterService: No crashes to record, or file not found.
I/glean/Glean: Registering pings for org.mozilla.appservices.errorsupport.GleanMetrics.Pings
droid-crash: Application.onCreate: java.lang.IllegalArgumentException: Crash handler service must run in a separate process
	at org.mozilla.geckoview.GeckoRuntime.init(Unknown Source)
	at org.mozilla.geckoview.GeckoRuntime.create(Unknown Source)
	at org.mozilla.fenix.gecko.GeckoProvider.createRuntime(Unknown Source)
	at androidx.work.impl.WorkManagerImpl$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Core.getGeckoRuntime(Unknown Source)
	at org.mozilla.fenix.components.Core$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Core.getEngine(Unknown Source)
	at org.mozilla.fenix.FenixApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start org.mozilla.fenix.HomeActivity: java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed
	at org.mozilla.geckoview.GeckoRuntime.<init>(Unknown Source)
	at org.mozilla.geckoview.GeckoRuntime.create(Unknown Source)
	at org.mozilla.fenix.gecko.GeckoProvider.createRuntime(Unknown Source)
	at androidx.work.impl.WorkManagerImpl$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Core.getGeckoRuntime(Unknown Source)
	at org.mozilla.fenix.components.Core$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Core.getEngine(Unknown Source)
	at org.mozilla.fenix.perf.StrictModeManager.allowViolation(Unknown Source)
	at org.mozilla.fenix.HomeActivity.attachBaseContext(Unknown Source)
	at android.app.Activity.attach(Activity.java:38)
	at lab.droid.Droid$9.run(Droid.java:144)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.mozilla.fenix.HomeActivity: java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed (2)
- Application.onCreate: java.lang.IllegalArgumentException: Crash handler service must run in a separate process (2)
