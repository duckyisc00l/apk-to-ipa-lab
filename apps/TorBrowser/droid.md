# Android-lite: TorBrowser

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 64 files in the APK, 0 under names that start with a dot
own APK kept for native code: 26M
dex2jar: 3 dex files -> 34144 classes
ctorfix: 1569 interface-method calls fixed in 550 classes
ctorfix: 318 super calls on indirect superinterfaces routed through a direct one in 118 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 6250 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 735 with too small a max stack
ctorfix: 6255 constructors put back in 6208 classes
app classes: 34624 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 724
compat: 46 missing methods rewritten, 0 without helper, 8 classes absent from the rt
java resources: 182 files from the APK added to app.jar
coverage: 99.3% (87250 of 87835 framework uses), 102 missing classes, 159 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (24)
- android.app.assist.AssistStructure$ViewNode (18)
- android.view.textclassifier.TextClassification (13)
- android.widget.Magnifier (13)
- android.service.autofill.Dataset$Builder (9)
- android.service.autofill.FillResponse$Builder (9)
- android.app.ApplicationExitInfo (8)
- android.app.slice.SliceItem (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.service.chooser.ChooserAction$Builder (8)
- android.app.RemoteAction (7)
- android.app.slice.Slice$Builder (7)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.os.MemoryFile (7)
- android.widget.Magnifier$Builder (7)
- android.view.ActionMode$Callback2 (6)
- android.view.SurfaceControl$Transaction (6)
- android.accessibilityservice.AccessibilityServiceInfo (5)
- android.credentials.GetCredentialRequest$Builder (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.credentials.CreateCredentialRequest$Builder (4)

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
verify: stack sizes recomputed in 5 classes
stack sizes recomputed in 5 classes; verify: 0 of 127855 app methods have code the JVM cannot map
autostub: 149 classes generated (153 overrides inherited from the runtime), 161 members added, 0 filled in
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
- droid-crash: Application.onCreate: java.lang.IllegalArgumentException: Crash handler service must run in a separate process
- droid-crash: start org.mozilla.fenix.HomeActivity: java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed

## Exploring (taps on the app's screens)
- errors after taps: 0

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
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

droid-crash: start org.mozilla.fenix.HomeActivity: java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed
	at org.mozilla.geckoview.GeckoRuntime.<init>(Unknown Source)
	at org.mozilla.geckoview.GeckoRuntime.create(Unknown Source)
	at org.mozilla.fenix.gecko.GeckoProvider.createRuntime(Unknown Source)
	at androidx.work.impl.WorkManagerImpl$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Core.getGeckoRuntime(Unknown Source)
	at org.mozilla.fenix.components.Core$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.mozilla.fenix.HomeActivity: java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed (3)
- Application.onCreate: java.lang.IllegalArgumentException: Crash handler service must run in a separate process (3)
