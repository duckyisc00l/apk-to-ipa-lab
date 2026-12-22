# Android-lite: Auxio

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.8M
dex2jar: 2 dex files -> 4490 classes
ctorfix: 56 interface-method calls fixed in 36 classes
ctorfix: 11 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 603 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1222 shared return tails copied onto their paths in 389 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 228 with too small a max stack, 515 new arrays given a slot of their own
ctorfix: 607 constructors put back in 564 classes
app classes: 4591 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 10
compat: 17 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 12 files from the APK added to app.jar
coverage: 99.6% (46680 of 46883 framework uses), 32 missing classes, 77 missing members
type limit: already in MobiVM's compiler
	at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:124)
	at soot.jimple.toolkits.typing.LabTypeGuard.lambda$older$0(LabTypeGuard.java:29)
	at java.base/java.lang.Thread.run(Thread.java:840)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.media.MediaBrowserService (7)
- android.view.RoundedCorner (7)
- android.media.LoudnessCodecController (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.icu.util.Measure (3)
- android.icu.util.MeasureUnit (3)
- android.media.MediaDrm (3)
- android.service.media.MediaBrowserService$Result (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.media.RouteDiscoveryPreference$Builder (2)
- android.media.browse.MediaBrowser$MediaItem (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 26065 app methods have code the JVM cannot map
lx: translated and assembled on Linux (3.9M for both iPhone and Simulator)
autostub: 54 classes generated (61 overrides inherited from the runtime), 77 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.service.media.MediaBrowserService.<init>
- android.content.Context.registerDeviceIdChangeListener()
- android.service.media.MediaBrowserService.setSessionToken()
- android.service.media.MediaBrowserService.notifyChildrenChanged()

## Exploring (taps on the app's screens)
- tap 'Auxio' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Songs' -> the screen changed
- tap 'Albums' -> the screen changed
- tap 'Artists' -> the screen changed
- tap 'Genres' -> the screen changed
- tap 'Playlists' -> the screen changed
- tap 'Play or pause' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 2.7 ms, 167 views measured
- one-view relayout: 0.35 ms, 21 views measured

## Speed on the bench (taps)
- tap response: median 1.2 ms, worst 43.4 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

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
droid-missing: android.service.media.MediaBrowserService.<init>
I/ExoPlayerImpl: Init 1fe8d51b [AndroidXMedia3/1.9.1] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
droid-missing: android.service.media.MediaBrowserService.setSessionToken()
D/Musikr: Indexing took 259ms
droid-missing: android.service.media.MediaBrowserService.notifyChildrenChanged()
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_oxycblt_auxio_widgets_WidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 41 ms
droid: widget org_oxycblt_auxio_widgets_WidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 27 ms
droid: widget org_oxycblt_auxio_widgets_WidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 51 ms

## Not covered yet: Android parts the app called while running (calls)
- android.service.media.MediaBrowserService.setSessionToken() (2)
- android.service.media.MediaBrowserService.notifyChildrenChanged() (2)
- android.service.media.MediaBrowserService.<init> (2)
- android.content.Context.registerDeviceIdChangeListener() (2)
