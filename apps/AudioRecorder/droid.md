# Android-lite: AudioRecorder

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 7079 classes
ctorfix: 100 interface-method calls fixed in 54 classes
ctorfix: 687 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2262 shared return tails copied onto their paths in 690 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 352 with too small a max stack, 593 new arrays given a slot of their own
ctorfix: 692 constructors put back in 674 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 7175 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 26 missing methods rewritten, 0 without helper, 7 classes absent from the rt
java resources: 117 files from the APK added to app.jar
coverage: 98.6% (21374 of 21682 framework uses), 56 missing classes, 69 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 7819 classes, 46491 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaMuxer (44)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.textclassifier.TextClassification (12)
- android.widget.Magnifier (10)
- android.widget.Magnifier$Builder (7)
- android.app.ApplicationExitInfo (6)
- android.app.RemoteAction (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.media.MediaDrm (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.media.AudioPlaybackCaptureConfiguration$Builder (3)
- android.media.projection.MediaProjection (3)
- android.media.projection.MediaProjectionManager (3)
- android.text.Annotation (3)
- android.view.RoundedCorner (3)
- android.view.inputmethod.SelectRangeGesture (3)
verify: 0 of 46491 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 79 classes generated (70 overrides inherited from the runtime), 72 members added, 0 filled in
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

## The app's native code
native frames: none (no window was asked for)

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
- one-view relayout: 0.08 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 7.3 ms, worst 7.3 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.dimowner.audiorecorder density 3.0 screen 1170x2289
droid-missing: android.telephony.TelephonyCallback.<init>
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ExoPlayerImpl: Init 6da21078 [AndroidXMedia3/1.11.0] [iphone, iPhone, Apple, 34]
droid-missing: android.content.Context.registerDeviceIdChangeListener()
W/ExoPlayerImpl: MediaMetricsService unavailable.
D/TrashDataSource: queryLocal: SELECT * FROM trash ORDER BY added DESC
droid-missing: android.media.AudioManager.getAvailableCommunicationDevices()
droid-missing: android.media.AudioManager.getCommunicationDevice()
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget com_dimowner_audiorecorder_RecordingWidget-small drawn 510x510 px, 1 place(s) to tap, in 40 ms
droid: widget com_dimowner_audiorecorder_RecordingWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 33 ms
droid: widget com_dimowner_audiorecorder_RecordingWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 44 ms
D/ProfileInstaller: Installing profile for com.dimowner.audiorecorder
```

## Not covered yet: Android parts the app called while running (calls)
- android.telephony.TelephonyCallback.<init> (2)
- android.media.AudioManager.getCommunicationDevice() (2)
- android.media.AudioManager.getAvailableCommunicationDevices() (2)
- android.content.Context.registerDeviceIdChangeListener() (2)
