# Android-lite: RedReader

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 9 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 7336 classes
ctorfix: 1446 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2147 shared return tails copied onto their paths in 813 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 710 new arrays given a slot of their own
ctorfix: 1446 constructors put back in 1384 classes
app classes: 7531 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 129
compat: 14 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 24 files from the APK added to app.jar
coverage: 99.3% (50942 of 51283 framework uses), 62 missing classes, 102 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 7968 classes, 43123 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.widget.Magnifier (10)
- android.graphics.Movie (9)
- android.app.RemoteAction (8)
- android.media.MediaMuxer (8)
- android.widget.Magnifier$Builder (7)
- android.media.LoudnessCodecController (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.text.Annotation (3)
- android.view.ScrollCaptureSession (3)
verify: 0 of 43123 app methods have code the JVM cannot map
lx: translated and assembled on Linux (2.2M for both iPhone and Simulator)
autostub: 92 classes generated (86 overrides inherited from the runtime), 103 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'RedReader' -> nothing changed
- tap 'DECLINE' -> opened a menu or pop-up
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 29 views measured
- one-view relayout: 0.21 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 80.1 ms, worst 80.1 ms over 2 taps
- frame rate after taps: 58.7 fps (4 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.quantumbadger.redreader density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/RedReader: Application created.
I/Fonts: Fonts created
I/RedditOAuth: Got exception during init
java.io.FileNotFoundException: reddit_auth.txt
	at android.content.res.AssetManager.open(AssetManager.java:11)
	at org.quantumbadger.redreader.RedReader.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

I/RedReader: Config: org.quantumbadger.redreader (release)
I/RedditChangeDataIO: Running initial read...
I/RedditChangeDataIO: Data file at '/tmp/wide/RedReader/out/headless/data/files/rr_change_data.dat'
I/RedditChangeDataIO: Data file does not exist. Aborting read.
I/RedditChangeDataManager: Pruning for all users...
I/RedditChangeDataManager: Pruning complete.
I/RedReader: Checking for new messages.
I/CacheManager: Pruning 0 files
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
E/AnnouncementDownloader: Error downloading announcements: Reddit authentication failure: If you compiled this copy of RedReader yourself, you must specify the Reddit client ID. Please see CONTRIBUTING.md for more details, or contact the developer. (http: null, thrown: null)
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/RedReader: Checking for new messages.
I/RegularCachePruner: Pruning cache...

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
