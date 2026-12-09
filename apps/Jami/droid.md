# Android-lite: Jami

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 7076 classes
ctorfix: 41 interface-method calls fixed in 27 classes
ctorfix: 990 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 402 with too small a max stack
ctorfix: 995 constructors put back in 937 classes
app classes: 7238 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 716
compat: 32 missing methods rewritten, 3 without helper, 26 classes absent from the rt
java resources: 128 files from the APK added to app.jar
coverage: 97.2% (72422 of 74490 framework uses), 161 missing classes, 297 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (108)
- android.hardware.camera2.CaptureResult (88)
- android.media.MediaRecorder (66)
- android.transition.Transition (58)
- android.hardware.Camera$Parameters (54)
- android.hardware.Camera (45)
- android.view.TextureView (42)
- android.hardware.camera2.CaptureRequest (41)
- android.media.MediaExtractor (35)
- android.telecom.Connection (34)
- android.graphics.SurfaceTexture (33)
- android.app.SearchableInfo (31)
- android.hardware.camera2.CameraDevice (30)
- android.hardware.Camera$Size (29)
- android.transition.TransitionSet (29)
- android.hardware.camera2.CameraManager (27)
- android.hardware.camera2.CameraAccessException (25)
- android.hardware.camera2.CameraCaptureSession (20)
- android.media.MediaDrm (19)
- android.content.Loader (17)
- android.graphics.Gainmap (17)
- android.hardware.camera2.params.StreamConfigurationMap (17)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:ring.cx</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 213 classes generated (213 overrides inherited from the runtime), 295 members added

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
- android.system.Os.setenv()
- system service camera
- android.hardware.camera2.CameraManager$AvailabilityCallback.<init>
- android.media.RingtoneManager.getDefaultUri()
- android.util.AtomicFile.<init>
- android.util.AtomicFile.openRead()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 13 views measured
- one-view relayout: 0.09 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start cx.ring density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/ny0: loadNativeLibrary
droid-missing: android.system.Os.setenv()
W/ny0: System.loadLibrary
droid-missing: system service camera
droid-missing: android.hardware.camera2.CameraManager$AvailabilityCallback.<init>
droid-missing: android.media.RingtoneManager.getDefaultUri()
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.util.AtomicFile.<init>
droid-missing: android.util.AtomicFile.openRead()
E/a: Unable to complete device restore; runtime startup deferred
java.lang.NullPointerException: Cannot invoke "java.io.FileInputStream.getChannel()" because "<local0>" is null
	at cz2.b(Unknown Source)
	at cz2.a(Unknown Source)
	at cx.ring.application.a.j(Unknown Source)
	at cx.ring.application.a.b(Unknown Source)
	at c52.onActivityPreCreated(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:79)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

E/a: Unable to complete device restore; runtime startup deferred
java.lang.NullPointerException: Cannot invoke "java.io.FileInputStream.getChannel()" because "<local0>" is null
	at cz2.b(Unknown Source)
	at cz2.a(Unknown Source)
	at cx.ring.application.a.j(Unknown Source)
	at cx.ring.application.a.l(Unknown Source)
	at cx.ring.client.HomeActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)

## Not covered yet: Android parts the app called while running (calls)
- system service camera (2)
- android.util.AtomicFile.openRead() (2)
- android.util.AtomicFile.<init> (2)
- android.system.Os.setenv() (2)
- android.media.RingtoneManager.getDefaultUri() (2)
- android.hardware.camera2.CameraManager$AvailabilityCallback.<init> (2)

## Errors the runtime caught (the app kept going)
- start cx.ring.client.HomeActivity: android.view.InflateException: Error inflating class com.google.android.material.chip.Chip: android.content.res.Resources$NotFoundException: xml color/colorOnSurface (2)
