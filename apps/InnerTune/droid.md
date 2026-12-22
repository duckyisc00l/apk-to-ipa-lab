# Android-lite: InnerTune

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.5M
dex2jar: 2 dex files -> 7479 classes
ctorfix: 202 interface-method calls fixed in 105 classes
ctorfix: 11 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 1392 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 4257 shared return tails copied onto their paths in 1427 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 353 with too small a max stack, 530 new arrays given a slot of their own
ctorfix: 1397 constructors put back in 1376 classes
app classes: 7610 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 26 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 114 files from the APK added to app.jar
coverage: 98.8% (18480 of 18706 framework uses), 47 missing classes, 57 missing members
type limit: already in MobiVM's compiler
sootcheck: 8254 classes, 38883 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.widget.Magnifier (10)
- android.service.media.MediaBrowserService (8)
- android.widget.Magnifier$Builder (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.text.Annotation (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.database.AbstractWindowedCursor (2)
- android.media.AudioRouting (2)
- android.media.MediaDrm$MediaDrmStateException (2)
- android.media.MediaDrm$ProvisionRequest (2)
verify: 0 of 38883 app methods have code the JVM cannot map
lx: translated and assembled on Linux (456K for both iPhone and Simulator)
autostub: 75 classes generated (73 overrides inherited from the runtime), 64 members added, 0 filled in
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
- `explore 8` -> 5 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.media.AudioManager.getAudioDevicesForAttributes()
- audio effects (Loudness Enhancer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet

## Exploring (taps on the app's screens)
- tap 'History' -> nothing changed
- tap 'Stats' -> nothing changed
- tap 'GET INTO THE SPIRIT' -> nothing changed
- tap 'The holiday season' -> nothing changed
- tap 'Christmas Hits' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 16.2 ms, worst 97.6 ms over 5 taps
- frame rate after taps: 59.6 fps (3 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.zionhuang.music density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ExoPlayerImpl: Init 36b4091c [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init 35229f85 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
W/MediaSessionCompat: Couldn't find a unique registered media button receiver in the given context.
I/MediaController: Init 72c28d64 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
I/MediaController: Init 385e36d4 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: audio effects (Loudness Enhancer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet
D/ProfileInstaller: Installing profile for com.zionhuang.music
```

## Not covered yet: Android parts the app called while running (calls)
- audio effects (Loudness Enhancer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet (2)
- android.media.AudioManager.getAudioDevicesForAttributes() (2)
