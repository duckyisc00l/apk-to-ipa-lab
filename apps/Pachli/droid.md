# Android-lite: Pachli

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
	at com.googlecode.dex2jar.tools.Dex2jarCmd.doCommandLine(Dex2jarCmd.java:112)
	at com.googlecode.dex2jar.tools.BaseCmd.doMain(BaseCmd.java:297)
	at com.googlecode.dex2jar.tools.Dex2jarCmd.main(Dex2jarCmd.java:16)
dex2jar: 3 dex files -> 8304 classes
ctorfix: 664 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 668 constructors put back in 615 classes
app classes: 8419 (dropped 7 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 3; native methods with no stand-in: 8
compat: 8 missing methods rewritten, 5 without helper, 8 classes absent from the rt
java resources: 154 files from the APK added to app.jar
coverage: 98.1% (36450 of 37168 framework uses), 76 missing classes, 263 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.transition.Transition (23)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.accessibility.CaptioningManager$CaptionStyle (11)
- android.app.Notification$ProgressStyle (10)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.graphics.SurfaceTexture (8)
- android.hardware.display.DisplayManager (8)
- android.app.ActivityOptions (7)
- android.view.TextureView (7)
- android.app.BroadcastOptions (6)
- android.media.LoudnessCodecController (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.KeyCharacterMap (6)
- android.view.accessibility.CaptioningManager (6)
- android.app.AppOpsManager (5)
- android.system.Os (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo (5)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 110 classes generated (110 overrides inherited from the runtime), 245 members added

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
- full relayout: 0.0 ms, 2 views measured
- one-view relayout: 0.01 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start app.pachli density 3.0 screen 1170x2289
droid: application class app.pachli.PachliApplication failed: java.lang.NoClassDefFoundError: dagger/hilt/android/internal/managers/ApplicationComponentManager
droid: provider com.canhub.cropper.CropFileProvider not created: java.lang.ClassNotFoundException: com.canhub.cropper.CropFileProvider
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start app.pachli.feature.intentrouter.IntentRouterActivity: java.lang.RuntimeException: can't create activity app.pachli.feature.intentrouter.IntentRouterActivity
	at lab.droid.Droid$9.run(Droid.java:137)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ClassNotFoundException: app.pachli.feature.intentrouter.IntentRouterActivity
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$9.run(Droid.java:136)
	... 4 more

```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start app.pachli.feature.intentrouter.IntentRouterActivity: java.lang.RuntimeException: can't create activity app.pachli.feature.intentrouter.IntentRouterActivity (2)
