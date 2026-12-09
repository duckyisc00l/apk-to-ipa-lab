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
	at androidx.activity.ComponentActivity.onPreparePanel(Unknown Source)
	at androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback.onPreparePanel(Unknown Source)
	at androidx.appcompat.widget.Toolbar$2.run(Unknown Source)
	at lab.droid.Droid.guard(Droid.java:270)
	at android.view.View$13.run(View.java:680)
	at lab.droid.Frames.frame(Frames.java:52)
	at lab.droid.Frames$1.run(Frames.java:41)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.view.View.invalidateOutline()
I/ExoPlayerImpl: Init 12bfd80d [AndroidXMedia3/1.9.2] [iphone, iPhone, Apple, 34]
droid-missing: android.content.Context.registerDeviceIdChangeListener()
droid-missing: system service media_metrics
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.media.audiofx.AudioEffect.<init>
droid-missing: android.media.audiofx.Equalizer.<init>
I/MediaSessionImpl: Init 18a3962d [AndroidXMedia3/1.9.2] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
droid-missing: android.media.AudioAttributes$Builder.setHapticChannelsMuted()
droid-missing: android.media.AudioAttributes$Builder.setSpatializationBehavior()
droid-missing: android.media.AudioAttributes$Builder.setIsContentSpatialized()
I/MediaController: Init 7807ac2c [AndroidXMedia3/1.9.2] [iphone, iPhone, Apple, 34]
droid-missing: ContentResolver.query content://androidx.car.app.connection
W/CarApp.Conn: Null response from content provider when checking connection to the car, treating as disconnected
W/CarApp.Conn: Null response from content provider when checking connection to the car, treating as disconnected
D/ProfileInstaller: Installing profile for org.moire.ultrasonic
```
