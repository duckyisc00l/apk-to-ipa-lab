# Android-lite: Auxio

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 4490 classes
ctorfix: 56 interface-method calls fixed in 36 classes
ctorfix: 11 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 603 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 229 with too small a max stack
ctorfix: 607 constructors put back in 564 classes
app classes: 4591 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 10
compat: 16 missing methods rewritten, 0 without helper, 4 classes absent from the rt
java resources: 12 files from the APK added to app.jar
coverage: 98.7% (46272 of 46883 framework uses), 54 missing classes, 249 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.Transition (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.transition.TransitionSet (11)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.provider.DocumentsContract (8)
- android.service.media.MediaBrowserService (7)
- android.view.RoundedCorner (7)
- android.media.LoudnessCodecController (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.app.AppOpsManager (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.system.OsConstants (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap (4)
- android.view.KeyCharacterMap$KeyData (4)
autostub: 82 classes generated (78 overrides inherited from the runtime), 247 members added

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
- full relayout: 0.7 ms, 49 views measured
- one-view relayout: 0.20 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.oxycblt.auxio density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
droid-crash: start org.oxycblt.auxio.MainActivity: android.view.InflateException: Error inflating class org.oxycblt.auxio.ui.AuxioToolbar: android.view.InflateException: Error inflating class com.google.android.material.button.MaterialButtonGroup: java.lang.IllegalStateException: Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at org.oxycblt.auxio.home.HomeFragment.onCreateBinding(Unknown Source)
	at org.oxycblt.auxio.ui.ViewBindingFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart$androidx$fragment$app$FragmentActivity(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)
	at android.app.Activity.performResume(Activity.java:94)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.oxycblt.auxio.MainActivity: android.view.InflateException: Error inflating class org.oxycblt.auxio.ui.AuxioToolbar: android.view.InflateException: Error inflating class com.google.android.ma (2)
- onPreDraw: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (1)
- onPreDraw (again, x3): java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (1)
- onPreDraw (again, x2): java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (1)
- Handler: android.view.InflateException: Error inflating class com.google.android.material.button.MaterialButtonGroup: java.lang.IllegalStateException: Attempted to get ShapeAppearance from a MaterialB (1)
