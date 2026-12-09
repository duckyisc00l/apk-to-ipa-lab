# Android-lite: FossifyCamera

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 5734 classes
ctorfix: 45 interface-method calls fixed in 29 classes
ctorfix: 853 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 303 with too small a max stack
ctorfix: 855 constructors put back in 816 classes
app classes: 5852 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 13
compat: 15 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 617 files from the APK added to app.jar
coverage: 97.3% (44120 of 45346 framework uses), 110 missing classes, 245 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (67)
- android.hardware.camera2.CaptureResult (53)
- android.hardware.camera2.CaptureRequest (46)
- android.hardware.camera2.CameraCaptureSession$CaptureCallback (38)
- android.provider.DocumentsContract (35)
- android.graphics.SurfaceTexture (29)
- android.hardware.camera2.CameraCaptureSession$StateCallback (23)
- android.media.AudioRecord (22)
- android.media.CamcorderProfile (20)
- android.hardware.camera2.params.StreamConfigurationMap (18)
- android.media.EncoderProfiles$VideoProfile (17)
- android.graphics.Gainmap (16)
- android.hardware.camera2.CameraDevice (16)
- android.hardware.camera2.params.OutputConfiguration (16)
- android.media.ImageReader (15)
- android.hardware.camera2.CameraManager (13)
- android.hardware.camera2.CaptureRequest$Builder (13)
- android.media.MediaMuxer (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.system.Os (11)
- android.hardware.camera2.CameraCaptureSession (10)
autostub: 162 classes generated (153 overrides inherited from the runtime), 246 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.media.SoundPool$Builder.<init>
- android.media.SoundPool$Builder.setMaxStreams()
- android.media.SoundPool$Builder.setAudioAttributes()
- android.media.SoundPool$Builder.build()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 5 views measured
- one-view relayout: 0.04 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.camera density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
droid-missing: android.media.SoundPool$Builder.<init>
droid-missing: android.media.SoundPool$Builder.setMaxStreams()
droid-missing: android.media.SoundPool$Builder.setAudioAttributes()
droid-missing: android.media.SoundPool$Builder.build()
droid-crash: start org.fossify.camera.activities.MainActivity: java.lang.NullPointerException
	at b6.m.<init>(Unknown Source)
	at V1.y.<init>(Unknown Source)
	at org.fossify.camera.activities.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at b.i.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivity(Activity.java:235)
	at g6.h.a(Unknown Source)
	at Z.e.T(Unknown Source)
	at org.fossify.camera.activities.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for org.fossify.camera
```

## Not covered yet: Android parts the app called while running (calls)
- android.media.SoundPool$Builder.setMaxStreams() (2)
- android.media.SoundPool$Builder.setAudioAttributes() (2)
- android.media.SoundPool$Builder.build() (2)
- android.media.SoundPool$Builder.<init> (2)

## Errors the runtime caught (the app kept going)
- start org.fossify.camera.activities.MainActivity: java.lang.NullPointerException (2)
