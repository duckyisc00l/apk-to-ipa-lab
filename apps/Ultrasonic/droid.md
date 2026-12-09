# Android-lite: Ultrasonic

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 7835 classes
ctorfix: 40 interface-method calls fixed in 8 classes
ctorfix: 629 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 445 with too small a max stack
ctorfix: 633 constructors put back in 596 classes
app classes: 7958 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 19 missing methods rewritten, 29 without helper, 17 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 98.4% (47510 of 48276 framework uses), 71 missing classes, 247 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.PopupMenu (36)
- android.app.SearchableInfo (31)
- android.transition.Transition (22)
- android.media.MediaDrm (20)
- android.media.audiofx.Equalizer (19)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.provider.DocumentsContract (10)
- android.hardware.display.DisplayManager (8)
- android.service.media.MediaBrowserService (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.media.audiofx.AudioEffect (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.view.KeyCharacterMap (6)
- android.app.AppOpsManager (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.graphics.SurfaceTexture (4)
autostub: 106 classes generated (93 overrides inherited from the runtime), 249 members added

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
- android.content.SearchRecentSuggestionsProvider.<init>
- android.content.SearchRecentSuggestionsProvider.setupSuggestions()
- android.content.SearchRecentSuggestionsProvider.onCreate()
- android.view.View.setScrollIndicators()
- android.widget.TextView.getMinHeight()
- android.widget.TextView.getMinWidth()
- android.view.View.getBackgroundTintMode()
- system service search
- android.view.View.invalidateOutline()
- android.content.Context.registerDeviceIdChangeListener()
- system service media_metrics
- android.media.audiofx.AudioEffect.<init>
- android.media.audiofx.Equalizer.<init>
- android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
- android.media.AudioAttributes$Builder.setHapticChannelsMuted()
- android.media.AudioAttributes$Builder.setSpatializationBehavior()
- android.media.AudioAttributes$Builder.setIsContentSpatialized()
- ContentResolver.query content://androidx.car.app.connection

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.6 ms, 115 views measured
- one-view relayout: 0.29 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.moire.ultrasonic density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 has multidex support
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
droid-missing: android.content.SearchRecentSuggestionsProvider.<init>
droid-missing: android.content.SearchRecentSuggestionsProvider.setupSuggestions()
droid-missing: android.content.SearchRecentSuggestionsProvider.onCreate()
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.view.View.setScrollIndicators()
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
W/Chip: Do not set the background; Chip manages its own background drawable.
droid-missing: android.widget.TextView.getMinHeight()
droid-missing: android.widget.TextView.getMinWidth()
droid-missing: android.view.View.getBackgroundTintMode()
I/MediaController: Init 8ad6665 [AndroidXMedia3/1.9.2] [iphone, iPhone, Apple, 34]
droid-missing: system service search
droid-crash: posted: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local5>" is null
	at org.moire.ultrasonic.fragment.PlayerFragment$menuProvider$1.onPrepareMenu(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- system service search (2)
- system service media_metrics (2)
- android.widget.TextView.getMinWidth() (2)
- android.widget.TextView.getMinHeight() (2)
- android.view.View.setScrollIndicators() (2)
- android.view.View.invalidateOutline() (2)
- android.view.View.getBackgroundTintMode() (2)
- android.media.audiofx.Equalizer.<init> (2)
- android.media.audiofx.AudioEffect.<init> (2)
- android.content.SearchRecentSuggestionsProvider.setupSuggestions() (2)
- android.content.SearchRecentSuggestionsProvider.onCreate() (2)
- android.content.SearchRecentSuggestionsProvider.<init> (2)
- android.content.Context.registerDeviceIdChangeListener() (2)
- android.media.AudioAttributes$Builder.setSpatializationBehavior() (1)
- android.media.AudioAttributes$Builder.setIsContentSpatialized() (1)
- android.media.AudioAttributes$Builder.setHapticChannelsMuted() (1)
- android.media.AudioAttributes$Builder.setAllowedCapturePolicy() (1)
- android.medi (1)
- ContentResolver.query content://androidx.car.app.connection (1)

## Errors the runtime caught (the app kept going)
- posted: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local5>" is null (2)
