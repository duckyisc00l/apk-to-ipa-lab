# Android-lite: NextPlayer

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 9 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.4M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 10709 classes
ctorfix: 144 interface-method calls fixed in 74 classes
ctorfix: 1 super calls on indirect superinterfaces routed through a direct one in 1 classes
ctorfix: 1717 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 397 with too small a max stack
ctorfix: 1723 constructors put back in 1647 classes
app classes: 10919 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 40
compat: 30 missing methods rewritten, 2 without helper, 21 classes absent from the rt
java resources: 126 files from the APK added to app.jar
coverage: 98.6% (29553 of 29980 framework uses), 82 missing classes, 126 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (22)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.os.SharedMemory (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.text.PrecomputedText$Params (4)
- android.view.inputmethod.DeleteGesture (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 54561 app methods have code the JVM cannot map
autostub: 120 classes generated (112 overrides inherited from the runtime), 131 members added, 0 filled in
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
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.view.WindowInsets.getRoundedCorner()

## Exploring (taps on the app's screens)
- tap 'No videos found' -> nothing changed
- tap 'Next Player' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.10 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.anilbeesetti.nextplayer density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.view.WindowInsets.getRoundedCorner()
D/ProfileInstaller: Installing profile for dev.anilbeesetti.nextplayer
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.WindowInsets.getRoundedCorner() (2)
