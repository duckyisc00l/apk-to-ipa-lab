# Android-lite: Firefox

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 570 files in the APK, 0 under names that start with a dot
own APK kept for native code: 39M
dex2jar: 3 dex files -> 41577 classes
ctorfix: 3410 interface-method calls fixed in 1179 classes
ctorfix: 1052 super calls on indirect superinterfaces routed through a direct one in 525 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 6393 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 825 with too small a max stack
ctorfix: 6399 constructors put back in 6343 classes
app classes: 42114 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 13; native methods with no stand-in: 1721
compat: 53 missing methods rewritten, 1 without helper, 10 classes absent from the rt
java resources: 188 files from the APK added to app.jar
coverage: 99.0% (99407 of 100369 framework uses), 149 missing classes, 244 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (45)
- android.app.assist.AssistStructure$ViewNode (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.app.slice.SliceItem (16)
- android.view.FrameMetrics (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.opengl.GLException (14)
- android.app.ApplicationExitInfo (13)
- android.widget.Magnifier (13)
- android.icu.text.BreakIterator (12)
- android.net.UrlQuerySanitizer (12)
- android.view.textclassifier.TextClassification (12)
- android.app.slice.Slice$Builder (9)
- android.media.MediaDrm$KeyRequest (9)
- android.service.autofill.Dataset$Builder (9)
- android.service.autofill.FillResponse$Builder (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.service.chooser.ChooserAction$Builder (8)
- android.view.SurfaceControl$Transaction (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.icu.text.ListFormatter (7)
- android.media.ApplicationMediaCapabilities$Builder (7)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Install Referrer | answers as an organic App Store install | nothing |
| Google Mobile Ads | not available (it loads code from Play services) | the Google Mobile Ads iOS SDK in a native app |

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
verify: stack sizes recomputed in 6 classes
stack sizes recomputed in 6 classes; verify: 0 of 172794 app methods have code the JVM cannot map
autostub: 207 classes generated (188 overrides inherited from the runtime), 248 members added, 0 filled in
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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Firefox/out/work/rt-headless:/tmp/wide/Firefox/out/work/app.jar)
- droid-crash: start org.mozilla.fenix.HomeActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
- droid-crash: uncaught on Firebase-Messaging-Intent-Handle: java.lang.IllegalStateException: You need to call PushProcessor.install() on your Push instance from Application.onCreate().

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.03 ms, 2 views measured

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start org.mozilla.firefox density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
I/FirebaseInitProvider: FirebaseApp initialization successful
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Firefox/out/work/rt-headless:/tmp/wide/Firefox/out/work/app.jar)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.remotesettings.RemoteSettingsService.<init>(Unknown Source)
	at j4f.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at k4f.a(Unknown Source)
	at org.mozilla.fenix.components.Components.g(Unknown Source)
	at ea3.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getNimbus(Unknown Source)
	at org.mozilla.fenix.components.Components.L(Unknown Source)
	at tb1.invoke(Unknown Source)
	at xrh.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getAnalytics(Unknown Source)
	at org.mozilla.fenix.FenixApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.mozilla.fenix.HomeActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Firefox/out/work/rt-headless:/tmp/wide/Firefox/o (3)
- uncaught on Firebase-Messaging-Intent-Handle: java.lang.IllegalStateException: You need to call PushProcessor.install() on your Push instance from Application.onCreate(). (2)
