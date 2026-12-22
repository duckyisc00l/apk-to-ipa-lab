# Android-lite: Tusky

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.5M
dex2jar: 1 dex files -> 8094 classes
ctorfix: 118 interface-method calls fixed in 55 classes
ctorfix: 1113 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3434 shared return tails copied onto their paths in 889 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 437 with too small a max stack, 696 new arrays given a slot of their own
ctorfix: 1118 constructors put back in 1071 classes
app classes: 8251 (dropped 14 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 307
compat: 28 missing methods rewritten, 7 without helper, 3 classes absent from the rt
java resources: 134 files from the APK added to app.jar
coverage: 99.4% (62342 of 62744 framework uses), 71 missing classes, 132 missing members
type limit: already in MobiVM's compiler
sootcheck: 8688 classes, 41426 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.graphics.Gainmap (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.graphics.Movie (12)
- android.widget.Magnifier (10)
- android.app.Notification$ProgressStyle (9)
- android.icu.text.BreakIterator (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.graphics.BitmapRegionDecoder (6)
- android.graphics.drawable.AnimatedImageDrawable (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.RemoteAction (4)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.BroadcastOptions (3)
- android.app.Notification$ProgressStyle$Point (3)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 41426 app methods have code the JVM cannot map
lx: translated and assembled on Linux (8.3M for both iPhone and Simulator)
autostub: 105 classes generated (129 overrides inherited from the runtime), 136 members added, 0 filled in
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
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'What's an instance?' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 33 views measured
- one-view relayout: 0.19 ms, 28 views measured

## Speed on the bench (taps)
- tap response: median 18.6 ms, worst 18.6 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.keylesspalace.tusky density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: Conscrypt replaced by the platform TLS
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
