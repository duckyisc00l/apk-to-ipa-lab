# Android-lite: Wikipedia

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 13156 classes
ctorfix: 214 interface-method calls fixed in 126 classes
ctorfix: 20 super calls on indirect superinterfaces routed through a direct one in 13 classes
ctorfix: 2305 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 367 with too small a max stack
ctorfix: 2310 constructors put back in 2249 classes
app classes: 13369 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 885
compat: 32 missing methods rewritten, 10 without helper, 16 classes absent from the rt
java resources: 136 files from the APK added to app.jar
coverage: 98.4% (76814 of 78045 framework uses), 133 missing classes, 430 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.app.ActivityOptions (22)
- android.view.TextureView (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.text.Annotation (13)
- android.graphics.Movie (12)
- android.media.ImageReader (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.app.Notification$ProgressStyle (11)
- android.view.ContentInfo$Builder (10)
- android.view.inputmethod.InputConnectionWrapper (10)
- android.widget.Magnifier (10)
- android.view.KeyCharacterMap (9)
- android.hardware.display.DisplayManager (8)
- android.media.Image (8)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.widget.Magnifier$Builder (7)
- android.widget.VideoView (7)
autostub: 183 classes generated (212 overrides inherited from the runtime), 425 members added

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
- system service permission_controller
- android.system.Os.gettid()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 9 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.wikipedia density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-missing: system service permission_controller
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/org.wikipedia: Configuration is missing, enqueued events are not sent.
D/org.wikipedia: >>> InitialOnboardingActivity.show
droid-missing: android.system.Os.gettid()
droid-crash: start org.wikipedia.main.MainActivity: android.view.InflateException: Error inflating class org.wikipedia.navtab.NavTabLayout: android.content.res.Resources$NotFoundException: Resource ID #0x0
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at org.wikipedia.main.MainFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment$$ExternalSyntheticLambda25.run(Unknown Source)
	at androidx.fragment.app.Fragment$8.trace(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.execPendingActions(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.dispatchStateChange(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart$androidx$fragment$app$FragmentActivity(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)
	at org.wikipedia.activity.BaseActivity.onStart(Unknown Source)
	at android.app.Activity.performResume(Activity.java:94)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$9.run(Droid.java:147)

## Not covered yet: Android parts the app called while running (calls)
- system service permission_controller (2)
- android.system.Os.gettid() (2)

## Errors the runtime caught (the app kept going)
- start org.wikipedia.main.MainActivity: android.view.InflateException: Error inflating class org.wikipedia.navtab.NavTabLayout: android.content.res.Resources$NotFoundException: Resource ID #0x0 (2)
