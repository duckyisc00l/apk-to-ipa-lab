# Android-lite: Pachli

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 82 files in the APK, 0 under names that start with a dot
own APK kept for native code: 7.8M
java.lang.IllegalArgumentException
java.lang.IllegalArgumentException
Detail Error Information in File ./classes-error.zip
dex2jar: 3 dex files -> 15093 classes
ctorfix: 2 interface-method calls fixed in 1 classes
ctorfix: 1003 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1152 shared return tails copied onto their paths in 877 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 664 new arrays given a slot of their own
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 1008 constructors put back in 943 classes
app classes: 15281 (dropped 11 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 7; native methods with no stand-in: 388
compat: 21 missing methods rewritten, 5 without helper, 4 classes absent from the rt
java resources: 154 files from the APK added to app.jar
coverage: 99.5% (67845 of 68203 framework uses), 61 missing classes, 117 missing members
type limit: already in MobiVM's compiler
sootcheck: 15925 classes, 67435 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.app.Notification$ProgressStyle (11)
- android.renderscript.Allocation (8)
- android.app.ActivityManager$RecentTaskInfo (6)
- android.app.BroadcastOptions (6)
- android.graphics.BitmapRegionDecoder (6)
- android.media.LoudnessCodecController (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.RoundedCorner (5)
- android.app.Notification$ProgressStyle$Point (4)
- android.app.Notification$ProgressStyle$Segment (4)
- android.drm.DrmManagerClient (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.icu.text.BreakIterator (4)
- android.media.AudioDescriptor (4)
- android.media.MediaDrm (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.renderscript.ScriptIntrinsicBlur (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 67435 app methods have code the JVM cannot map
lx: translated and assembled on Linux (13M for both iPhone and Simulator)
autostub: 93 classes generated (118 overrides inherited from the runtime), 118 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.inject.Provider, java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- BitmapFactory.decodeResource on a non-image drawable

## Exploring (taps on the app's screens)
- tap 'What's an instance?' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 23 views measured
- one-view relayout: 0.30 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 14.2 ms, worst 14.2 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start app.pachli density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: Conscrypt replaced by the platform TLS
droid-missing: BitmapFactory.decodeResource on a non-image drawable
```

## Not covered yet: Android parts the app called while running (calls)
- BitmapFactory.decodeResource on a non-image drawable (2)
