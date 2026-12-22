# Android-lite: Fennec

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 579 files in the APK, 0 under names that start with a dot
own APK kept for native code: 40M
dex2jar: 3 dex files -> 39404 classes
ctorfix: 3404 interface-method calls fixed in 1174 classes
ctorfix: 1052 super calls on indirect superinterfaces routed through a direct one in 525 classes
ctorfix: 5955 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2334 shared return tails copied onto their paths in 1856 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 570 with too small a max stack, 876 new arrays given a slot of their own
ctorfix: 5961 constructors put back in 5910 classes
app classes: 39910 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 1719
compat: 49 missing methods rewritten, 1 without helper, 10 classes absent from the rt
java resources: 167 files from the APK added to app.jar
coverage: 99.1% (97628 of 98473 framework uses), 136 missing classes, 207 missing members
type limit: already in MobiVM's compiler
sootcheck: 40554 classes, 164325 methods read, 2 MobiVM can't read (first: v08 void l(int,java.lang.String,byte[]): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.)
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
- android.app.ApplicationExitInfo (10)
- android.app.slice.Slice$Builder (9)
- android.media.MediaDrm$KeyRequest (9)
- android.service.autofill.Dataset$Builder (9)
- android.service.autofill.FillResponse$Builder (9)
- android.view.FrameMetrics (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.service.chooser.ChooserAction$Builder (8)
- android.view.SurfaceControl$Transaction (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.icu.text.ListFormatter (7)
- android.media.ApplicationMediaCapabilities$Builder (7)
- android.os.SharedMemory (7)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Google Mobile Ads | not swapped: the app's shrinker renamed Google's ads classes, so its ads don't show | keep com.google.android.gms.ads.** in the app's ProGuard rules and convert again |
| Google Pay | not available | Apple Pay |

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
stack sizes recomputed in 5 classes; verify: 0 of 164325 app methods have code the JVM cannot map
lx: translated and assembled on Linux (431M for both iPhone and Simulator)
autostub: 188 classes generated (161 overrides inherited from the runtime), 211 members added, 0 filled in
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
	at loe.invoke(Unknown Source)
	at z6h.getValue(Unknown Source)
	at moe.a(Unknown Source)
	at org.mozilla.fenix.components.Components.g(Unknown Source)
	at g60.invoke(Unknown Source)
	at z6h.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getNimbus(Unknown Source)
	at org.mozilla.fenix.components.Components.L(Unknown Source)
	at x33.invoke(Unknown Source)
	at z6h.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getAnalytics(Unknown Source)
	at org.mozilla.fenix.FenixApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid-crash: start org.mozilla.fenix.HomeActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.remotesettings.RemoteSettingsService.<init>(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.mozilla.fenix.HomeActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Fennec/out/work/rt-headless:/tmp/wide/Fennec/out (3)
