# Android-lite: PipePipe

android.jar: /tmp/android-34.jar
assets: 9 files in the APK, 0 under names that start with a dot
own APK kept for native code: 19M
dex2jar: 3 dex files -> 11909 classes
ctorfix: 472 interface-method calls fixed in 226 classes
ctorfix: 24 super calls on indirect superinterfaces routed through a direct one in 13 classes
ctorfix: 1260 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: org.lsposed.hiddenapibypass.HiddenApiBypass is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: 2227 shared return tails copied onto their paths in 1111 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 789 with too small a max stack, 642 new arrays given a slot of their own
ctorfix: 1266 constructors put back in 1214 classes
app classes: 12096 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 26
compat: 107 missing methods rewritten, 9 without helper, 2 classes absent from the rt
java resources: 149 files from the APK added to app.jar
coverage: 99.4% (67988 of 68403 framework uses), 67 missing classes, 99 missing members
type limit: already in MobiVM's compiler
sootcheck: 12740 classes, 75131 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaParser (42)
- android.media.MediaDrm (26)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.widget.Magnifier (10)
- android.app.RemoteAction (8)
- android.media.MediaParser$SeekMap (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.service.media.MediaBrowserService$Result (5)
- android.view.RoundedCorner (5)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 75131 app methods have code the JVM cannot map
lx: translated and assembled on Linux (49M for both iPhone and Simulator)
autostub: 94 classes generated (80 overrides inherited from the runtime), 102 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 4 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ContentResolver.query content://androidx.car.app.connection

## Exploring (taps on the app's screens)
- tap 'Recommended Lives' -> opened a dialog
- tap 'Bookmarked Playlists' -> opened a dialog
- tap 'LIVE' -> opened a dialog
- tap 'Watch Sky News live' -> opened a dialog
- tap 'Sky News' -> nothing changed
- tap '8.6K watching' -> nothing changed
- tap 'TRAPPED IN LAST ELEVATOR' -> the screen changed
- tap 'Kapten Clix' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 3.6 ms, 233 views measured
- one-view relayout: 0.24 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 6.5 ms, worst 59.4 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start InfinityLoop1309.NewPipeEnhanced density 3.0 screen 1170x2289
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
I/ACRA: ACRA is enabled for InfinityLoop1309.NewPipeEnhanced, initializing...
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
W/WindowManagerSpy: 
java.lang.ClassNotFoundException: android.view.WindowManagerGlobal
	at java.base/java.net.URLClassLoader.findClass(URLClassLoader.java:445)
	at lab.droid.headless.BenchLoader.findClass(BenchLoader.java:26)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:592)
	at lab.droid.headless.BenchLoader.loadClass(BenchLoader.java:23)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at curtains.internal.WindowSpy$windowField$2.invoke(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query content://androidx.car.app.connection (2)
