# Android-lite: DeltaChat

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 6285 classes
ctorfix: 773 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 773 constructors put back in 707 classes
app classes: 6451 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 404
compat: 9 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 87 files from the APK added to app.jar
coverage: 98.0% (68664 of 70078 framework uses), 149 missing classes, 308 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (47)
- android.hardware.Camera (46)
- android.media.AudioRecord (36)
- android.hardware.Camera$Parameters (33)
- android.app.SearchableInfo (31)
- android.hardware.camera2.CameraCharacteristics (28)
- android.media.metrics.MediaItemInfo$Builder (28)
- android.telecom.Connection (28)
- android.graphics.SurfaceTexture (26)
- android.graphics.BitmapRegionDecoder (25)
- android.media.MediaExtractor (23)
- android.view.TextureView (22)
- android.media.MediaMuxer (21)
- android.media.MediaDrm (19)
- android.opengl.GLException (19)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.hardware.Camera$CameraInfo (16)
- android.media.AudioRecordingConfiguration (16)
- android.telecom.DisconnectCause (16)
- android.media.metrics.EditingEndedEvent$Builder (15)
- android.media.audiofx.AudioEffect (14)
- android.media.metrics.PlaybackMetrics$Builder (14)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:i.delta.chat</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 221 classes generated (173 overrides inherited from the runtime), 280 members added

## Hung: where the main thread was stuck
    droid-watch: step 'start' running 270 s, heap 25 of 2048 MB; main thread WAITING
    	at java.base@17.0.21.1/java.lang.Object.wait(Native Method)
    	at java.base@17.0.21.1/java.lang.Object.wait(Object.java:338)
    	at app//org.thoughtcrime.securesms.ApplicationContext.a(Unknown Source)
    	at app//a90.h(Unknown Source)
    	at app//qz1.onCreate(Unknown Source)
    	at app//android.app.Activity.performCreate(Activity.java:80)
    	at app//lab.droid.Droid$9.run(Droid.java:147)
    	at app//lab.droid.Droid.guard(Droid.java:270)
    	at app//lab.droid.Droid.launch(Droid.java:134)
    	at app//lab.droid.Droid.start(Droid.java:70)
    	at app//lab.droid.headless.Main.main(Main.java:24)

## Linux test run (headless Android-lite)
exit 137
	at app//lab.droid.Droid.guard(Droid.java:270)
	at app//lab.droid.Droid.launch(Droid.java:134)
	at app//lab.droid.Droid.start(Droid.java:70)
	at app//lab.droid.headless.Main.main(Main.java:24)
droid-watch: step 'start' running 210 s, heap 25 of 2048 MB; main thread WAITING
	at java.base@17.0.21.1/java.lang.Object.wait(Native Method)
	at java.base@17.0.21.1/java.lang.Object.wait(Object.java:338)
	at app//org.thoughtcrime.securesms.ApplicationContext.a(Unknown Source)
	at app//a90.h(Unknown Source)
	at app//qz1.onCreate(Unknown Source)
	at app//android.app.Activity.performCreate(Activity.java:80)
	at app//lab.droid.Droid$9.run(Droid.java:147)
	at app//lab.droid.Droid.guard(Droid.java:270)
	at app//lab.droid.Droid.launch(Droid.java:134)
	at app//lab.droid.Droid.start(Droid.java:70)
	at app//lab.droid.headless.Main.main(Main.java:24)
droid-watch: step 'start' running 240 s, heap 25 of 2048 MB; main thread WAITING
	at java.base@17.0.21.1/java.lang.Object.wait(Native Method)
	at java.base@17.0.21.1/java.lang.Object.wait(Object.java:338)
	at app//org.thoughtcrime.securesms.ApplicationContext.a(Unknown Source)
	at app//a90.h(Unknown Source)
	at app//qz1.onCreate(Unknown Source)
	at app//android.app.Activity.performCreate(Activity.java:80)
	at app//lab.droid.Droid$9.run(Droid.java:147)
	at app//lab.droid.Droid.guard(Droid.java:270)
	at app//lab.droid.Droid.launch(Droid.java:134)
	at app//lab.droid.Droid.start(Droid.java:70)
	at app//lab.droid.headless.Main.main(Main.java:24)
droid-watch: step 'start' running 270 s, heap 25 of 2048 MB; main thread WAITING
	at java.base@17.0.21.1/java.lang.Object.wait(Native Method)
	at java.base@17.0.21.1/java.lang.Object.wait(Object.java:338)
	at app//org.thoughtcrime.securesms.ApplicationContext.a(Unknown Source)
	at app//a90.h(Unknown Source)
	at app//qz1.onCreate(Unknown Source)
	at app//android.app.Activity.performCreate(Activity.java:80)
	at app//lab.droid.Droid$9.run(Droid.java:147)
	at app//lab.droid.Droid.guard(Droid.java:270)
	at app//lab.droid.Droid.launch(Droid.java:134)
	at app//lab.droid.Droid.start(Droid.java:70)
	at app//lab.droid.headless.Main.main(Main.java:24)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no native-utils in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (1)
