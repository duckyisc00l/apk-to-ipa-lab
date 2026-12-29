# Android-lite: Grocy

android.jar: /tmp/android-34.jar
assets: 17 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.1M
dex2jar: 2 dex files -> 7824 classes
ctorfix: 1335 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 697 shared return tails copied onto their paths in 436 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 468 new arrays given a slot of their own
ctorfix: 1337 constructors put back in 1272 classes
app classes: 7997 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 288
compat: 14 missing methods rewritten, 3 without helper, 1 classes absent from the rt
java resources: 92 files from the APK added to app.jar
coverage: 99.8% (56437 of 56551 framework uses), 20 missing classes, 49 missing members
type limit: already in MobiVM's compiler
sootcheck: 8641 classes, 39477 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (17)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.text.style.TtsSpan$Builder (4)
- android.drm.DrmManagerClient (3)
- android.media.MediaDrm (3)
- android.security.KeyChain (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.YuvImage (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.security.KeyChainException (2)
- android.view.RoundedCorner (2)
- android.content.res.loader.ResourcesProvider (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
verify: 0 of 39477 app methods have code the JVM cannot map
lx: translated and assembled on Linux (5.3M for both iPhone and Simulator)
autostub: 28 classes generated (54 overrides inherited from the runtime), 47 members added, 0 filled in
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
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## App errors (first line of each)
- droid-crash: splash screen exit: java.lang.NoSuchMethodError: 'org.threeten.bp.Instant android.window.SplashScreenView.getIconAnimationStart()'

## Exploring (taps on the app's screens)
- tap 'Grocy for Android' -> the screen changed
- tap 'Next' -> the screen changed
- tap 'Intuitive design' -> nothing changed
- tap 'Open and consume with one swipe' -> nothing changed
- tap 'Previous' -> the screen changed
- tap 'Self-hosted grocery management' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 39 views measured
- one-view relayout: 0.13 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 4.8 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start xyz.zedler.patrick.grocy density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ColorResLoaderCreator: Table created, length: 9900
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at com.google.android.material.color.ResourcesLoaderUtils.addResourcesLoaderToContext(Unknown Source)
	at com.google.android.material.color.HarmonizedColors.applyToContextIfAvailable(Unknown Source)
	at xyz.zedler.patrick.grocy.util.UiUtil.setTheme(Unknown Source)
	at xyz.zedler.patrick.grocy.activity.MainActivity.onCreate(Unknown Source)
	at xyz.zedler.patrick.grocy.activity.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$13.run(Droid.java:312)
	at lab.droid.Droid.guard(Droid.java:467)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- splash screen exit: java.lang.NoSuchMethodError: 'org.threeten.bp.Instant android.window.SplashScreenView.getIconAnimationStart()' (2)
