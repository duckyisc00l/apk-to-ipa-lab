# Android-lite: Librera

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 43 files in the APK, 0 under names that start with a dot, 1 apktool left out, taken from the APK
own APK kept for native code: 4.9M
dex2jar: 1 dex files -> 3695 classes
ctorfix: 6 interface-method calls fixed in 4 classes
ctorfix: 578 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 270 with too small a max stack
ctorfix: 581 constructors put back in 552 classes
app classes: 3817 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 161
compat: 27 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.6% (37459 of 37612 framework uses), 25 missing classes, 63 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (10)
- android.media.browse.MediaBrowser (6)
- android.service.media.MediaBrowserService$Result (6)
- android.service.media.MediaBrowserService (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.app.ActivityManager$RecentTaskInfo (4)
- android.app.ApplicationExitInfo (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.hardware.biometrics.BiometricPrompt$Builder (4)
- android.text.PrecomputedText$Params (4)
- android.app.PictureInPictureUiState (3)
- android.media.browse.MediaBrowser$MediaItem (3)
- android.view.RoundedCorner (3)
- android.view.ScrollFeedbackProvider (3)
- android.graphics.text.PositionedGlyphs (2)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.text.TextRunShaper (1)
- android.hardware.biometrics.BiometricPrompt (1)
- android.media.browse.MediaBrowser$ConnectionCallback (1)
- android.service.media.MediaBrowserService$BrowserRoot (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.SoundEffectConstants (1)
verify: stack sizes recomputed in 3 classes
stack sizes recomputed in 3 classes; verify: 0 of 21032 app methods have code the JVM cannot map
autostub: 37 classes generated (39 overrides inherited from the runtime), 67 members added, 0 filled in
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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start com.foobnix.ui2.MainTabs2: java.lang.NoClassDefFoundError: Could not initialize class q6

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
droid: start com.foobnix.pro.pdf.reader density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at q6.<clinit>(Unknown Source)
	at com.foobnix.LibreraApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

droid-crash: start com.foobnix.ui2.MainTabs2: java.lang.NoClassDefFoundError: Could not initialize class q6
	at u01.g(Unknown Source)
	at x42.G(Unknown Source)
	at n6.b(Unknown Source)
	at k6.e(Unknown Source)
	at gr0.a0(Unknown Source)
	at com.foobnix.ui2.MainTabs2.attachBaseContext(Unknown Source)
	at android.app.Activity.attach(Activity.java:39)
	at lab.droid.Droid$10.run(Droid.java:171)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.foobnix.ui2.MainTabs2: java.lang.NoClassDefFoundError: Could not initialize class q6 (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
