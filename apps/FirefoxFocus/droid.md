# Android-lite: FirefoxFocus

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 19923 classes
ctorfix: 2034 interface-method calls fixed in 715 classes
ctorfix: 593 super calls on indirect superinterfaces routed through a direct one in 297 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 3054 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 541 with too small a max stack
ctorfix: 3060 constructors put back in 3016 classes
app classes: 20271 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 1168
compat: 32 missing methods rewritten, 4 without helper, 20 classes absent from the rt
java resources: 145 files from the APK added to app.jar
coverage: 98.0% (82296 of 83959 framework uses), 167 missing classes, 431 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.NumberPicker (49)
- android.media.MediaDrm (42)
- android.app.SearchableInfo (31)
- android.hardware.camera2.CameraCharacteristics (26)
- android.graphics.SurfaceTexture (25)
- android.hardware.Camera (25)
- android.provider.DocumentsContract (25)
- android.view.inputmethod.BaseInputConnection (24)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.Transition (17)
- android.hardware.display.DisplayManager (16)
- android.view.FrameMetrics (16)
- android.transition.TransitionSet (15)
- android.view.inputmethod.InputConnectionWrapper (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.opengl.GLException (14)
- android.hardware.Camera$Parameters (13)
- android.widget.Magnifier (13)
- android.view.textclassifier.TextClassification (12)
- android.speech.tts.TextToSpeech (11)
- android.system.Os (11)
- android.view.KeyCharacterMap (11)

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
autostub: 239 classes generated (236 overrides inherited from the runtime), 431 members added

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
- android.app.Activity.setRecentsScreenshotEnabled()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 10 views measured
- one-view relayout: 0.20 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.mozilla.focus density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/glean/GleanCrashReporterService: No crashes to record, or file not found.
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.jar:/tmp/slf4j-api-2.0.16.jar:/tmp/wide/FirefoxFocus/out/work/app.jar)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.init_rust_components.Init_rust_componentsKt.initialize(Unknown Source)
	at mozilla.appservices.RustComponentsInitializer.init(Unknown Source)
	at org.mozilla.focus.FocusApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.app.Activity.setRecentsScreenshotEnabled()
droid-crash: start org.mozilla.focus.activity.MainActivity: java.lang.IllegalArgumentException: Crash handler service must run in a separate process
	at org.mozilla.geckoview.GeckoRuntime.init(Unknown Source)
	at org.mozilla.geckoview.GeckoRuntime.create(Unknown Source)
	at org.mozilla.focus.components.EngineProvider.getOrCreateRuntime$app$default(Unknown Source)
	at oz0.invoke(Unknown Source)
	at px7.getValue(Unknown Source)
	at org.mozilla.focus.Components.getClient(Unknown Source)
	at a01.invoke(Unknown Source)
	at px7.getValue(Unknown Source)
	at org.mozilla.focus.Components.a(Unknown Source)
	at b01.invoke(Unknown Source)
	at px7.getValue(Unknown Source)
	at org.mozilla.focus.Components.getStore(Unknown Source)
	at org.mozilla.focus.activity.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

## Not covered yet: Android parts the app called while running (calls)
- android.app.Activity.setRecentsScreenshotEnabled() (2)

## Errors the runtime caught (the app kept going)
- start org.mozilla.focus.activity.MainActivity: java.lang.IllegalArgumentException: Crash handler service must run in a separate process (2)
- onPreDraw: java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/sqlite-jd (2)
- onPreDraw (again, x3): java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed (1)
- onPreDraw (again, x2): java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed (1)
