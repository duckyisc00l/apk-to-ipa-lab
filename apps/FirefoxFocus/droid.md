# Android-lite: FirefoxFocus

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 555 files in the APK, 0 under names that start with a dot
own APK kept for native code: 23M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 19962 classes
ctorfix: 2034 interface-method calls fixed in 715 classes
ctorfix: 593 super calls on indirect superinterfaces routed through a direct one in 297 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 3053 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 539 with too small a max stack
ctorfix: 3059 constructors put back in 3015 classes
app classes: 20309 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 1168
compat: 42 missing methods rewritten, 0 without helper, 9 classes absent from the rt
java resources: 145 files from the APK added to app.jar
coverage: 99.1% (83255 of 83991 framework uses), 113 missing classes, 195 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (42)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.Transition (17)
- android.view.FrameMetrics (16)
- android.transition.TransitionSet (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.opengl.GLException (14)
- android.widget.Magnifier (13)
- android.view.textclassifier.TextClassification (12)
- android.media.MediaDrm$KeyRequest (9)
- android.app.ApplicationExitInfo (8)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.view.SurfaceControl$Transaction (8)
- android.media.ApplicationMediaCapabilities$Builder (7)
- android.os.SharedMemory (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.os.MemoryFile (6)
- android.os.ProfilingResult (6)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |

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
verify: stack sizes recomputed in 5 classes
stack sizes recomputed in 5 classes; verify: 0 of 91413 app methods have code the JVM cannot map
autostub: 163 classes generated (142 overrides inherited from the runtime), 199 members added, 0 filled in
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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/wide/FirefoxFocus/out/work/app.jar)
- droid-crash: start org.mozilla.focus.activity.MainActivity: java.lang.IllegalArgumentException: Crash handler service must run in a separate process
- droid-crash: onPreDraw: java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed
- droid-crash: onPreDraw (again, x2): java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed
- droid-crash: onPreDraw (again, x3): java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 10 views measured
- one-view relayout: 0.21 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.mozilla.focus density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/glean/GleanCrashReporterService: No crashes to record, or file not found.
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/wide/FirefoxFocus/out/work/app.jar)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.init_rust_components.Init_rust_componentsKt.initialize(Unknown Source)
	at mozilla.appservices.RustComponentsInitializer.init(Unknown Source)
	at org.mozilla.focus.FocusApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

droid-crash: start org.mozilla.focus.activity.MainActivity: java.lang.IllegalArgumentException: Crash handler service must run in a separate process
	at org.mozilla.geckoview.GeckoRuntime.init(Unknown Source)
	at org.mozilla.geckoview.GeckoRuntime.create(Unknown Source)
	at org.mozilla.focus.components.EngineProvider.getOrCreateRuntime$app$default(Unknown Source)
	at x0.invoke(Unknown Source)
	at fz7.getValue(Unknown Source)
	at org.mozilla.focus.Components.getClient(Unknown Source)
	at yz0.invoke(Unknown Source)
	at fz7.getValue(Unknown Source)
	at org.mozilla.focus.Components.a(Unknown Source)
	at zz0.invoke(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.mozilla.focus.activity.MainActivity: java.lang.IllegalArgumentException: Crash handler service must run in a separate process (3)
- onPreDraw: java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/wide/Fire (3)
- onPreDraw (again, x3): java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed (2)
- onPreDraw (again, x2): java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed (2)
