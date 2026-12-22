# Android-lite: FirefoxFocus

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 555 files in the APK, 0 under names that start with a dot
own APK kept for native code: 23M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 19962 classes
ctorfix: 2034 interface-method calls fixed in 715 classes
ctorfix: 593 super calls on indirect superinterfaces routed through a direct one in 297 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 3053 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1271 shared return tails copied onto their paths in 1019 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 537 with too small a max stack, 679 new arrays given a slot of their own
ctorfix: 3059 constructors put back in 3015 classes
app classes: 20309 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 1168
compat: 42 missing methods rewritten, 0 without helper, 9 classes absent from the rt
java resources: 145 files from the APK added to app.jar
coverage: 99.2% (83320 of 83991 framework uses), 102 missing classes, 190 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 20953 classes, 91413 methods read, 3 MobiVM can't read (first: io.sentry.android.core.e1 void c(io.sentry.x,bp3): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field requestedPermissionsFlags : int[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (42)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.FrameMetrics (16)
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
- android.accessibilityservice.AccessibilityServiceInfo (5)
- android.app.ApplicationStartInfo (5)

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
lx: translated and assembled on Linux (445M for both iPhone and Simulator)
autostub: 147 classes generated (116 overrides inherited from the runtime), 194 members added, 0 filled in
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
- `explore 8` -> 3 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.system.Os.socketpair()
- android.system.Os.setsockoptInt()
- android.widget.TextView.getCurrentHintTextColor()
- android.view.View.setScrollCaptureCallback()
- android.view.View.setScrollCaptureHint()
- android.net.InetAddresses.isNumericAddress()

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/wide/FirefoxFocus/out/work/app.jar)
- droid-crash: uncaught on Gecko: java.lang.ClassCastException: class jdk.internal.loader.ClassLoaders$AppClassLoader cannot be cast to class dalvik.system.BaseDexClassLoader (jdk.internal.loader.ClassLoaders$AppClassLoader is in module java.base of loader 'bootstrap'; dalvik.system.BaseDexClassLoader

## Exploring (taps on the app's screens)
- tap 'Welcome to Firefox Focus' -> the screen changed
- tap 'Fast. Private. No distractions' -> nothing changed
- tap 'Firefox cares about your priva' -> opened CustomTabActivity
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.09 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 16.2 ms, worst 179.7 ms over 3 taps
- frame rate after taps: 58.7 fps (6 of 270 frames dropped)

## Notes (system actions)
- notify Sorry. Firefox Focus had a problem and crashed.: 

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
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)

## Not covered yet: Android parts the app called while running (calls)
- android.system.Os.socketpair() (2)
- android.system.Os.setsockoptInt() (2)
- android.widget.TextView.getCurrentHintTextColor() (1)
- android.view.View.setScrollCaptureHint() (1)
- android.view.View.setScrollCaptureCallback() (1)
- android.net.InetAddresses.isNumericAddress() (1)

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/wide/Fire (3)
- uncaught on Gecko: java.lang.ClassCastException: class jdk.internal.loader.ClassLoaders$AppClassLoader cannot be cast to class dalvik.system.BaseDexClassLoader (jdk.internal.loader.ClassLoaders$AppCla (2)
