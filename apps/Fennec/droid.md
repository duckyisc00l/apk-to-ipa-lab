# Android-lite: Fennec

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 569 files in the APK, 0 under names that start with a dot
own APK kept for native code: 38M
dex2jar: 3 dex files -> 41692 classes
ctorfix: 3382 interface-method calls fixed in 1174 classes
ctorfix: 1044 super calls on indirect superinterfaces routed through a direct one in 521 classes
ctorfix: 7172 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 958 with too small a max stack
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 7178 constructors put back in 7127 classes
app classes: 42212 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 1699
compat: 50 missing methods rewritten, 1 without helper, 10 classes absent from the rt
java resources: 167 files from the APK added to app.jar
coverage: 99.1% (97958 of 98873 framework uses), 145 missing classes, 236 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (45)
- android.app.assist.AssistStructure$ViewNode (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.app.slice.SliceItem (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.opengl.GLException (14)
- android.widget.Magnifier (13)
- android.icu.text.BreakIterator (12)
- android.view.textclassifier.TextClassification (12)
- android.app.ApplicationExitInfo (11)
- android.app.slice.Slice$Builder (10)
- android.media.MediaDrm$KeyRequest (9)
- android.service.autofill.Dataset$Builder (9)
- android.service.autofill.FillResponse$Builder (9)
- android.view.FrameMetrics (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.service.chooser.ChooserAction$Builder (8)
- android.view.SurfaceControl$Transaction (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.media.ApplicationMediaCapabilities$Builder (7)
- android.os.MemoryFile (7)
- android.os.SharedMemory (7)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Install Referrer | answers as an organic App Store install | nothing |
| Play Integrity | not available: the call fails (no faking Google's verdict) | App Attest on iPhone, checked by your server |
| Google Mobile Ads | not available (it loads code from Play services) | the Google Mobile Ads iOS SDK in a native app |
| Google Pay | not available | Apple Pay |
| In-app review | works as Apple's rating prompt (SKStoreReviewController); iPhone decides when it shows | nothing |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.applesignin`: Sign in with Apple

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 5 classes
stack sizes recomputed in 5 classes; verify: 0 of 160861 app methods have code the JVM cannot map
autostub: 200 classes generated (184 overrides inherited from the runtime), 240 members added, 0 filled in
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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Fennec/out/work/rt-headless:/tmp/wide/Fennec/out/work/app.jar)
- droid-crash: start org.mozilla.fenix.HomeActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native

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
droid: start org.mozilla.fennec_fdroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Fennec/out/work/rt-headless:/tmp/wide/Fennec/out/work/app.jar)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.remotesettings.RemoteSettingsService.<init>(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService.getRemoteSettingsService(Unknown Source)
	at org.mozilla.fenix.home.HomeFragment$$ExternalSyntheticLambda37.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getNimbus(Unknown Source)
	at org.mozilla.fenix.components.Components$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getAnalytics(Unknown Source)
	at org.mozilla.fenix.FenixApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

droid-crash: start org.mozilla.fenix.HomeActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.remotesettings.RemoteSettingsService.<init>(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService.getRemoteSettingsService(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.mozilla.fenix.HomeActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Fennec/out/work/rt-headless:/tmp/wide/Fennec/out (3)
