# Android-lite: Gramophone

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 5545 classes
ctorfix: 2 interface-method calls fixed in 2 classes
ctorfix: 824 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 824 constructors put back in 795 classes
app classes: 5682 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 26
compat: 10 missing methods rewritten, 5 without helper, 11 classes absent from the rt
java resources: 12 files from the APK added to app.jar
coverage: 98.1% (54692 of 55751 framework uses), 109 missing classes, 351 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.UriPermission (51)
- android.provider.DocumentsContract (33)
- android.media.MediaRouter$RouteInfo (21)
- android.media.MediaRoute2Info (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.Transition (17)
- android.system.Os (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.media.MediaRouter (13)
- android.media.MediaRouter2$RoutingController (12)
- android.media.audiofx.AudioEffect (12)
- android.media.MediaRouter2 (11)
- android.transition.TransitionSet (11)
- android.view.TextureView (10)
- android.media.MediaRouter$UserRouteInfo (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.os.MemoryFile (8)
- android.system.OsConstants (8)
- android.media.ExifInterface (7)
- android.media.audiofx.DynamicsProcessing (7)
- android.media.browse.MediaBrowser (7)
- android.os.SharedMemory (7)
autostub: 176 classes generated (163 overrides inherited from the runtime), 325 members added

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
- drawable @drawable/album_art
- android.widget.TextView.setMarqueeRepeatLimit()
- android.view.View.setHorizontalFadingEdgeEnabled()
- drawable @drawable/play_anim

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.akanework.gramophone density 3.0 screen 1170x2289
droid: application class org.akanework.gramophone.logic.GramophoneApplication failed: java.lang.NoSuchMethodError: 'void org.lsposed.hiddenapibypass.HiddenApiBypass.setHiddenApiExemptions(java.lang.String[])'
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/MainActivity: onCreate(Intent { act=android.intent.action.MAIN cmp=org.akanework.gramophone/.ui.MainActivity })
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: drawable @drawable/album_art
droid-missing: android.widget.TextView.setMarqueeRepeatLimit()
droid-missing: android.view.View.setHorizontalFadingEdgeEnabled()
droid-missing: drawable @drawable/play_anim
droid-crash: start org.akanework.gramophone.ui.MainActivity: android.view.InflateException: Error inflating class org.akanework.gramophone.ui.components.PlayerBottomSheet: android.view.InflateException: Error inflating class org.akanework.gramophone.ui.components.PreviewBottomSheet: android.view.InflateException: Error inflating class com.google.android.material.button.MaterialButton: android.content.res.Resources$NotFoundException: Drawable @drawable/play_anim
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:68)
	at androidx.appcompat.app.AppCompatDelegateImpl.setContentView(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.setContentView(Unknown Source)
	at org.akanework.gramophone.ui.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: android.view.InflateException: Error inflating class org.akanework.gramophone.ui.components.PreviewBottomSheet: android.view.InflateException: Error inflating class com.google.android.material.button.MaterialButton: android.content.res.Resources$NotFoundException: Drawable @drawable/play_anim
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:96)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:68)

## Not covered yet: Android parts the app called while running (calls)
- drawable @drawable/play_anim (2)
- drawable @drawable/album_art (2)
- android.widget.TextView.setMarqueeRepeatLimit() (2)
- android.view.View.setHorizontalFadingEdgeEnabled() (2)

## Errors the runtime caught (the app kept going)
- start org.akanework.gramophone.ui.MainActivity: android.view.InflateException: Error inflating class org.akanework.gramophone.ui.components.PlayerBottomSheet: android.view.InflateException: Error infl (2)
