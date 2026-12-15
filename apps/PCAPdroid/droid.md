# Android-lite: PCAPdroid

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.4M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 2846 classes
ctorfix: 459 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 462 constructors put back in 398 classes
app classes: 2929 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 28
compat: 12 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 70 files from the APK added to app.jar
coverage: 99.6% (46879 of 47060 framework uses), 23 missing classes, 62 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (22)
- android.net.VpnService$Builder (16)
- android.transition.TransitionSet (16)
- android.net.VpnService (14)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.text.PrecomputedText$Params (4)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.view.RoundedCorner (2)
- android.drm.DrmManagerClient (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.media.MediaDrm (1)
- android.net.InetAddresses (1)
- android.security.KeyChain (1)
- android.text.method.MetaKeyKeyListener (1)
- android.transition.Transition$EpicenterCallback (1)
- android.transition.TransitionManager (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
verify: 0 of 22125 app methods have code the JVM cannot map
autostub: 29 classes generated (36 overrides inherited from the runtime), 59 members added, 0 filled in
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
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: 'int com.emanuelef.remote_capture.CaptureService.initLogger(java.lang.String, int)'

## Exploring (taps on the app's screens)
- tap 'Welcome to PCAPdroid' -> the screen changed
- tap 'graphics' -> nothing changed
- tap 'Next' -> the screen changed
- tap 'Traffic inspection' -> nothing changed
- tap 'PCAPdroid' -> nothing changed
- tap 'device' -> nothing changed
- tap 'traffic, extract metadata and' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.6 ms, 34 views measured
- one-view relayout: 0.95 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.emanuelef.remote_capture density 3.0 screen 1170x2289
E/CustomActivityOnCrash: IMPORTANT WARNING! You already have an UncaughtExceptionHandler, are you sure this is correct? If you use a custom UncaughtExceptionHandler, you must initialize it AFTER CustomActivityOnCrash! Installing anyway, but your original handler will not be called.
I/CustomActivityOnCrash: CustomActivityOnCrash has been installed.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: 'int com.emanuelef.remote_capture.CaptureService.initLogger(java.lang.String, int)'
	at com.emanuelef.remote_capture.CaptureService.initLogger(Native Method)
	at com.emanuelef.remote_capture.Log.init(Unknown Source)
	at com.emanuelef.remote_capture.PCAPdroid.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/Log: AppIntroBaseFragm: Slide Welcome to PCAPdroid has been selected.
D/ProfileInstaller: Installing profile for com.emanuelef.remote_capture
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBaseFragm: Slide Welcome to PCAPdroid has been deselected.

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.UnsatisfiedLinkError: 'int com.emanuelef.remote_capture.CaptureService.initLogger(java.lang.String, int)' (3)
