# Android-lite: InnerTune

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.5M
dex2jar: 2 dex files -> 7479 classes
ctorfix: 202 interface-method calls fixed in 105 classes
ctorfix: 11 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 1392 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 356 with too small a max stack
ctorfix: 1397 constructors put back in 1376 classes
app classes: 7610 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 26 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 114 files from the APK added to app.jar
coverage: 98.7% (18470 of 18706 framework uses), 47 missing classes, 63 missing members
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
autostub: 76 classes generated (74 overrides inherited from the runtime), 70 members added, 0 filled in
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
- android.media.AudioManager.getAudioDevicesForAttributes()
- audio effects (Loudness Enhancer): settings kept, the sound is not changed

## Exploring (taps on the app's screens)
- tap 'History' -> nothing changed
- tap 'Stats' -> nothing changed
- tap 'GET INTO THE SPIRIT' -> nothing changed
- tap 'The holiday season' -> nothing changed
- tap 'Christmas Hits' -> the screen changed
- tap '89 songs' -> nothing changed
- tap 'Shuffle' -> the screen changed
- tap 'Radio' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.zionhuang.music density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ExoPlayerImpl: Init 16eccb2e [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init 126945f9 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
W/MediaSessionCompat: Couldn't find a unique registered media button receiver in the given context.
I/MediaController: Init 6ebf0f36 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
I/MediaController: Init 1cb37ee4 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: audio effects (Loudness Enhancer): settings kept, the sound is not changed
D/ProfileInstaller: Installing profile for com.zionhuang.music
E/LoadTask: Unexpected exception loading stream
  D1.X: Unknown error
      at L2.I.h(Unknown Source)
      at J1.F.c(Unknown Source)
      at J1.G.c(Unknown Source)
      at W1.J.a(Unknown Source)
      at Z1.j.run(Unknown Source)
      at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
      at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
      at java.base/java.lang.Thread.run(Thread.java:840)
  Caused by: T4.e: Client request(POST https://music.youtube.com/youtubei/v1/player?key=AIzaSyAOghZGza2MQSZkY_zfZ370N-PUdXEo8AI&prettyPrint=false) invalid: 400 Bad Request. Text: "{
    "error": {
      "code": 400,
      "message": "Precondition check failed.",

## Not covered yet: Android parts the app called while running (calls)
- audio effects (Loudness Enhancer): settings kept, the sound is not changed (2)
- android.media.AudioManager.getAudioDevicesForAttributes() (2)
