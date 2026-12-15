# Android-lite: Tusky

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.4M
dex2jar: 1 dex files -> 8094 classes
ctorfix: 118 interface-method calls fixed in 55 classes
ctorfix: 1113 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 438 with too small a max stack
ctorfix: 1118 constructors put back in 1071 classes
app classes: 8252 (dropped 13 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 307
compat: 28 missing methods rewritten, 7 without helper, 3 classes absent from the rt
java resources: 134 files from the APK added to app.jar
coverage: 99.3% (62318 of 62744 framework uses), 74 missing classes, 138 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.graphics.Gainmap (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.graphics.Movie (12)
- android.widget.Magnifier (10)
- android.app.Notification$ProgressStyle (9)
- android.icu.text.BreakIterator (7)
- android.view.ContentInfo$Builder (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.graphics.BitmapRegionDecoder (6)
- android.graphics.drawable.AnimatedImageDrawable (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.ContentInfo (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.RemoteAction (4)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 41427 app methods have code the JVM cannot map
autostub: 113 classes generated (145 overrides inherited from the runtime), 142 members added, 0 filled in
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
- full relayout: 0.3 ms, 33 views measured
- one-view relayout: 0.25 ms, 28 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.keylesspalace.tusky density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: Conscrypt replaced by the platform TLS
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
