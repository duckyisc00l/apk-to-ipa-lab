# Android-lite: TelegramX

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 3 dex files -> 12141 classes
ctorfix: 1221 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1229 constructors put back in 1173 classes
app classes: 12341 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 13; native methods with no stand-in: 409
compat: 7 missing methods rewritten, 5 without helper, 7 classes absent from the rt
java resources: 80 files from the APK added to app.jar
coverage: 98.0% (101548 of 103569 framework uses), 155 missing classes, 243 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (117)
- android.hardware.camera2.CaptureResult (86)
- android.media.AudioRecord (81)
- android.graphics.SurfaceTexture (68)
- android.hardware.Camera (57)
- android.hardware.Camera$Parameters (46)
- android.hardware.camera2.CaptureRequest (45)
- android.media.MediaExtractor (37)
- android.hardware.Camera$CameraInfo (33)
- android.hardware.Camera$Size (32)
- android.app.SearchableInfo (31)
- android.graphics.Gainmap (30)
- android.media.audiofx.AudioEffect (29)
- android.view.TextureView (29)
- android.graphics.BitmapRegionDecoder (28)
- android.media.metrics.MediaItemInfo$Builder (28)
- android.hardware.camera2.CameraDevice (26)
- android.hardware.camera2.CameraAccessException (25)
- android.hardware.camera2.CameraManager (24)
- android.media.metrics.EditingEndedEvent$Builder (23)
- android.media.Image (21)
- android.media.CamcorderProfile (20)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 230 classes generated (163 overrides inherited from the runtime), 229 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.thunderdog.challegram density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.thunderdog.challegram.N.init(Unknown Source)
	at d9.a(Unknown Source)
	at cp5.t(Unknown Source)
	at org.thunderdog.challegram.BaseApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start org.thunderdog.challegram.MainActivity: java.lang.UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.thunderdog.challegram.N.init(Unknown Source)
	at d9.a(Unknown Source)
	at fk.onCreate(Unknown Source)
	at org.thunderdog.challegram.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for org.thunderdog.challegram
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.thunderdog.challegram.MainActivity: java.lang.UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
