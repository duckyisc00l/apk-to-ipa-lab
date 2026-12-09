# Android-lite: AudioRecorder

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 6799 classes
ctorfix: 83 interface-method calls fixed in 44 classes
ctorfix: 677 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 327 with too small a max stack
ctorfix: 682 constructors put back in 664 classes
app classes: 6894 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 18 missing methods rewritten, 3 without helper, 31 classes absent from the rt
java resources: 117 files from the APK added to app.jar
coverage: 96.9% (20358 of 21015 framework uses), 76 missing classes, 147 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaExtractor (82)
- android.media.MediaRecorder (58)
- android.media.MediaMuxer (44)
- android.media.AudioRecord (35)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.widget.PopupMenu (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.textclassifier.TextClassification (12)
- android.widget.Magnifier (10)
- android.hardware.display.DisplayManager (8)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.media.AudioRecord$Builder (5)
- android.media.MediaDrm (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.app.ActivityOptions (4)
- android.graphics.SurfaceTexture (4)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
autostub: 115 classes generated (96 overrides inherited from the runtime), 150 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.telephony.TelephonyCallback.<init>
- android.content.Context.registerDeviceIdChangeListener()
- system service media_metrics
- android.media.AudioManager.getAvailableCommunicationDevices()
- android.media.AudioManager.getCommunicationDevice()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.08 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.dimowner.audiorecorder density 3.0 screen 1170x2289
droid-missing: android.telephony.TelephonyCallback.<init>
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ExoPlayerImpl: Init d6da883 [AndroidXMedia3/1.11.0] [iphone, iPhone, Apple, 34]
droid-missing: android.content.Context.registerDeviceIdChangeListener()
droid-missing: system service media_metrics
W/ExoPlayerImpl: MediaMetricsService unavailable.
D/TrashDataSource: queryLocal: SELECT * FROM trash ORDER BY added DESC
droid-missing: android.media.AudioManager.getAvailableCommunicationDevices()
droid-missing: android.media.AudioManager.getCommunicationDevice()
D/ProfileInstaller: Installing profile for com.dimowner.audiorecorder
```

## Not covered yet: Android parts the app called while running (calls)
- system service media_metrics (2)
- android.telephony.TelephonyCallback.<init> (2)
- android.media.AudioManager.getCommunicationDevice() (2)
- android.media.AudioManager.getAvailableCommunicationDevices() (2)
- android.content.Context.registerDeviceIdChangeListener() (2)
