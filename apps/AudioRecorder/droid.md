# Android-lite: AudioRecorder

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 920K
dex2jar: 1 dex files -> 6799 classes
ctorfix: 83 interface-method calls fixed in 44 classes
ctorfix: 677 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 327 with too small a max stack
ctorfix: 682 constructors put back in 664 classes
app classes: 6893 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 23 missing methods rewritten, 0 without helper, 7 classes absent from the rt
java resources: 117 files from the APK added to app.jar
coverage: 98.4% (20681 of 21015 framework uses), 57 missing classes, 86 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaMuxer (44)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.textclassifier.TextClassification (12)
- android.widget.Magnifier (10)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.media.MediaDrm (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.media.AudioPlaybackCaptureConfiguration$Builder (3)
- android.media.projection.MediaProjection (3)
- android.media.projection.MediaProjectionManager (3)
- android.text.Annotation (3)
- android.view.RoundedCorner (3)
verify: 0 of 44509 app methods have code the JVM cannot map
autostub: 84 classes generated (80 overrides inherited from the runtime), 89 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.telephony.TelephonyCallback.<init>
- android.content.Context.registerDeviceIdChangeListener()
- android.media.AudioManager.getAvailableCommunicationDevices()
- android.media.AudioManager.getCommunicationDevice()

## Exploring (taps on the app's screens)
- tap 'Welcome to a simple and fast' -> nothing changed
- tap 'application' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.dimowner.audiorecorder density 3.0 screen 1170x2289
droid-missing: android.telephony.TelephonyCallback.<init>
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ExoPlayerImpl: Init 41fecb8b [AndroidXMedia3/1.11.0] [iphone, iPhone, Apple, 34]
droid-missing: android.content.Context.registerDeviceIdChangeListener()
W/ExoPlayerImpl: MediaMetricsService unavailable.
D/TrashDataSource: queryLocal: SELECT * FROM trash ORDER BY added DESC
droid-missing: android.media.AudioManager.getAvailableCommunicationDevices()
droid-missing: android.media.AudioManager.getCommunicationDevice()
D/ProfileInstaller: Installing profile for com.dimowner.audiorecorder
```

## Not covered yet: Android parts the app called while running (calls)
- android.telephony.TelephonyCallback.<init> (2)
- android.media.AudioManager.getCommunicationDevice() (2)
- android.media.AudioManager.getAvailableCommunicationDevices() (2)
- android.content.Context.registerDeviceIdChangeListener() (2)
