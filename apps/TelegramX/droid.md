# Android-lite: TelegramX

android.jar: /tmp/android-34.jar
assets: 28 files in the APK, 0 under names that start with a dot
own APK kept for native code: 11M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 12141 classes
ctorfix: 1221 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2014 shared return tails copied onto their paths in 732 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1177 new arrays given a slot of their own
ctorfix: 1229 constructors put back in 1173 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 12341 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 13; native methods with no stand-in: 409
compat: 12 missing methods rewritten, 3 without helper, 3 classes absent from the rt
java resources: 80 files from the APK added to app.jar
coverage: 99.5% (102983 of 103472 framework uses), 64 missing classes, 105 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 12778 classes, 66460 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (30)
- android.graphics.BitmapRegionDecoder (28)
- android.opengl.GLException (19)
- android.media.AudioRecordingConfiguration (18)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.MediaMuxer (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (12)
- android.drm.DrmManagerClient (11)
- android.media.MediaDrm (11)
- android.gesture.GestureOverlayView (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.media.EncoderProfiles (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.hardware.camera2.CameraExtensionSession (6)
- android.media.audiofx.AcousticEchoCanceler (6)
- android.media.audiofx.NoiseSuppressor (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.hardware.camera2.CameraExtensionCharacteristics (5)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 66460 app methods have code the JVM cannot map
lx: translated and assembled on Linux (137M for both iPhone and Simulator)
autostub: 103 classes generated (71 overrides inherited from the runtime), 107 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.microedition.khronos.opengles.GL10)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: 4 in pa2 1170x1144, 2 colours on screen

## Missing Android features hit
- android.icu.lang.UCharacter.getDirection()
- android.content.ContentResolver.getMasterSyncAutomatically()
- android.view.View.setVerticalScrollbarPosition()

## Exploring (taps on the app's screens)
- tap 'Telegram X' -> nothing changed
- tap 'The world's fastest messaging' -> nothing changed
- tap 'It is free and secure.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 48 views measured
- one-view relayout: 0.05 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 0.9 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

## Notes (system actions)
- GL context ES 2
- GL surface in pa2 (depth 16, stencil 0)

## Log (last 200 lines)
```
droid: start org.thunderdog.challegram density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.icu.lang.UCharacter.getDirection()
droid-missing: android.content.ContentResolver.getMasterSyncAutomatically()
droid-missing: android.view.View.setVerticalScrollbarPosition()
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x1144 attached, 1 callbacks: surface created
droid: SurfaceView surface held 2001 ms for the app's threads
droid: SurfaceView 1170x1144 attached, 1 callbacks: surface created
headless: GL context ES 2
headless: GL surface in pa2 (depth 16, stencil 0)
headless: GL frame 1, 1170x1144
D/ProfileInstaller: Installing profile for org.thunderdog.challegram
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.View.setVerticalScrollbarPosition() (2)
- android.icu.lang.UCharacter.getDirection() (2)
- android.content.ContentResolver.getMasterSyncAutomatically() (2)
