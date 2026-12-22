# Android-lite: FossifyCamera

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.5M
dex2jar: 1 dex files -> 5734 classes
ctorfix: 45 interface-method calls fixed in 29 classes
ctorfix: 853 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1383 shared return tails copied onto their paths in 616 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 303 with too small a max stack, 289 new arrays given a slot of their own
ctorfix: 855 constructors put back in 816 classes
app classes: 5852 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 13
compat: 17 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 617 files from the APK added to app.jar
coverage: 99.3% (45042 of 45346 framework uses), 53 missing classes, 85 missing members
type limit: already in MobiVM's compiler
sootcheck: 6289 classes, 32378 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.EncoderProfiles$VideoProfile (17)
- android.graphics.Gainmap (16)
- android.media.MediaMuxer (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.EncoderProfiles (8)
- android.media.ImageWriter (8)
- android.graphics.YuvImage (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
- android.graphics.BitmapRegionDecoder (3)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.media.AudioRecordingConfiguration (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
verify: 0 of 32378 app methods have code the JVM cannot map
lx: translated and assembled on Linux (568K for both iPhone and Simulator)
autostub: 70 classes generated (98 overrides inherited from the runtime), 86 members added, 0 filled in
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
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.media.CamcorderProfile.getAll()

## Exploring (taps on the app's screens)
- tap 'Toggle the timer mode' -> the screen changed
- tap 'Video' -> the screen changed
- tap 'Toggle the flashlight mode' -> nothing changed
- tap 'Resolution' -> nothing changed
- tap 'Settings' -> opened SettingsActivity
- tap 'Photo' -> the screen changed
- tap 'View last captured media' -> nothing changed
- tap 'Shutter' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 55 views measured
- one-view relayout: 0.46 ms, 38 views measured

## Speed on the bench (taps)
- tap response: median 6.9 ms, worst 74.9 ms over 8 taps
- frame rate after taps: 59.7 fps (4 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
W/RecorderVideoCapabilities: Camera EncoderProfilesProvider doesn't contain any supported Quality.
W/VideoEncoderInfoImpl: Unable to find a VideoEncoderInfoImpl
androidx.camera.video.internal.encoder.InvalidConfigException: java.io.IOException: no encoder for video/avc
	at m0.a.a(Unknown Source)
	at l0.D.a(Unknown Source)
	at C3.k.M(Unknown Source)
	at C3.k.i(Unknown Source)
	at h3.a.p(Unknown Source)
	at h3.a.n(Unknown Source)
	at g0.c.n(Unknown Source)
	at n0.a.n(Unknown Source)
	at g0.c.h(Unknown Source)
	at e0.o.<init>(Unknown Source)
	at e0.J.<init>(Unknown Source)
	at e0.I.d(Unknown Source)
	at e0.I.h(Unknown Source)
	at e0.I.v(Unknown Source)
	at e0.I.u(Unknown Source)
	at e0.I.t(Unknown Source)
	at J4.c.run(Unknown Source)
	at M3.a.run(Unknown Source)
	at A3.d.a(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.media.CamcorderProfile.getAll() (1)
