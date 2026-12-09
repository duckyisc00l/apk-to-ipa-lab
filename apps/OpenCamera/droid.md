# Android-lite: OpenCamera

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 5349 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 9 constructors put back in 9 classes
app classes: 5343 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 9 missing methods rewritten, 6 without helper, 15 classes absent from the rt
java resources: 54 files from the APK added to app.jar
coverage: 94.0% (40244 of 42806 framework uses), 156 missing classes, 393 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.preference.PreferenceFragment (243)
- android.hardware.camera2.CaptureRequest$Builder (217)
- android.hardware.camera2.CaptureRequest (192)
- android.hardware.camera2.CameraCharacteristics (111)
- android.hardware.Camera$Parameters (108)
- android.media.CamcorderProfile (85)
- android.preference.PreferenceGroup (52)
- android.preference.Preference (49)
- android.media.MediaRecorder (42)
- android.hardware.camera2.CaptureResult (40)
- android.preference.ListPreference (37)
- android.provider.DocumentsContract (37)
- android.app.SearchableInfo (31)
- android.preference.DialogPreference (27)
- android.hardware.Camera (25)
- android.transition.Transition (25)
- android.media.ImageReader (22)
- android.transition.TransitionSet (20)
- android.widget.TabHost (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.hardware.camera2.CameraCaptureSession (17)
- android.print.PrintAttributes$Builder (17)
autostub: 233 classes generated (150 overrides inherited from the runtime), 314 members added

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
- system service camera

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 19 views measured
- one-view relayout: 0.16 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service camera
droid-crash: start net.sourceforge.opencamera.MainActivity: java.lang.NoSuchMethodError: 'void net.sourceforge.opencamera.MainActivity.setRecentsScreenshotEnabled(boolean)'
	at net.sourceforge.opencamera.Preshots$$ExternalSyntheticApiModelOutline0.m(Unknown Source)
	at net.sourceforge.opencamera.MainActivity.setWindowFlagsForCamera(Unknown Source)
	at net.sourceforge.opencamera.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
```

## Not covered yet: Android parts the app called while running (calls)
- system service camera (2)

## Errors the runtime caught (the app kept going)
- start net.sourceforge.opencamera.MainActivity: java.lang.NoSuchMethodError: 'void net.sourceforge.opencamera.MainActivity.setRecentsScreenshotEnabled(boolean)' (2)
