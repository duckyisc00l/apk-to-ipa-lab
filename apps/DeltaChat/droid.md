# Android-lite: DeltaChat

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 315 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 6285 classes
ctorfix: 773 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 773 constructors put back in 707 classes
app classes: 6451 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 404
compat: 11 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 87 files from the APK added to app.jar
coverage: 99.2% (69490 of 70078 framework uses), 92 missing classes, 95 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (47)
- android.media.metrics.MediaItemInfo$Builder (28)
- android.telecom.Connection (28)
- android.graphics.BitmapRegionDecoder (25)
- android.media.MediaMuxer (21)
- android.media.MediaDrm (19)
- android.opengl.GLException (19)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.AudioRecordingConfiguration (16)
- android.telecom.DisconnectCause (16)
- android.media.metrics.EditingEndedEvent$Builder (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.bluetooth.BluetoothDevice (8)
- android.service.media.MediaBrowserService (7)
- android.telecom.CallAudioState (7)
- android.telecom.CallEndpoint (7)
- android.media.LoudnessCodecController (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.telecom.CallControl (6)
- android.media.metrics.EditingSession (5)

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
verify: 0 of 39810 app methods have code the JVM cannot map
autostub: 134 classes generated (126 overrides inherited from the runtime), 93 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Hung: where the main thread was stuck
    droid-watch: step 'start' running 180 s, heap 36 of 2048 MB; main thread WAITING
    	at java.base@17.0.21.1/java.lang.Object.wait(Native Method)
    	at java.base@17.0.21.1/java.lang.Object.wait(Object.java:338)
    	at app//org.thoughtcrime.securesms.ApplicationContext.a(Unknown Source)
    	at app//a90.h(Unknown Source)
    	at app//qz1.onCreate(Unknown Source)
    	at app//android.app.Activity.performCreate(Activity.java:82)
    	at app//lab.droid.Droid$10.run(Droid.java:177)
    	at app//lab.droid.Droid.guard(Droid.java:321)
    	at app//lab.droid.Droid.create(Droid.java:161)
    	at app//lab.droid.Droid$9.run(Droid.java:155)
    	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
    	at app//lab.droid.headless.Main.main(Main.java:45)

## Linux test run (headless Android-lite)
exit 137
timed out: the main thread's stack at 150 s
"main" WAITING
	at java.base@17.0.21.1/java.lang.Object.wait(Native Method)
	at java.base@17.0.21.1/java.lang.Object.wait(Object.java:338)
	at app//org.thoughtcrime.securesms.ApplicationContext.a(Unknown Source)
	at app//a90.h(Unknown Source)
	at app//qz1.onCreate(Unknown Source)
	at app//android.app.Activity.performCreate(Activity.java:82)
	at app//lab.droid.Droid$10.run(Droid.java:177)
	at app//lab.droid.Droid.guard(Droid.java:321)
	at app//lab.droid.Droid.create(Droid.java:161)
	at app//lab.droid.Droid$9.run(Droid.java:155)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at app//lab.droid.headless.Main.main(Main.java:45)
[90.064s] Safepoint "ThreadDump", Time since last: 30000354352 ns, Reaching safepoint: 32717 ns, Cleanup: 5012 ns, At safepoint: 30277 ns, Total: 68006 ns
[120.065s] Safepoint "ThreadDump", Time since last: 30000360316 ns, Reaching safepoint: 29490 ns, Cleanup: 12346 ns, At safepoint: 45591 ns, Total: 87427 ns
[150.062s] Safepoint "ThreadDump", Time since last: 29997197935 ns, Reaching safepoint: 7351 ns, Cleanup: 10631 ns, At safepoint: 184683 ns, Total: 202665 ns
[150.065s] Safepoint "ThreadDump", Time since last: 2912535 ns, Reaching safepoint: 2190 ns, Cleanup: 2656 ns, At safepoint: 22780 ns, Total: 27626 ns
[180.065s] Safepoint "ThreadDump", Time since last: 30000314279 ns, Reaching safepoint: 29879 ns, Cleanup: 14374 ns, At safepoint: 33084 ns, Total: 77337 ns
	at app//lab.droid.headless.Main.main(Main.java:45)
droid-watch: step 'start' running 120 s, heap 36 of 2048 MB; main thread WAITING
	at java.base@17.0.21.1/java.lang.Object.wait(Native Method)
	at java.base@17.0.21.1/java.lang.Object.wait(Object.java:338)
	at app//org.thoughtcrime.securesms.ApplicationContext.a(Unknown Source)
	at app//a90.h(Unknown Source)
	at app//qz1.onCreate(Unknown Source)
	at app//android.app.Activity.performCreate(Activity.java:82)
	at app//lab.droid.Droid$10.run(Droid.java:177)
	at app//lab.droid.Droid.guard(Droid.java:321)
	at app//lab.droid.Droid.create(Droid.java:161)
	at app//lab.droid.Droid$9.run(Droid.java:155)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at app//lab.droid.headless.Main.main(Main.java:45)
droid-watch: step 'start' running 150 s, heap 36 of 2048 MB; main thread WAITING
	at java.base@17.0.21.1/java.lang.Object.wait(Native Method)
	at java.base@17.0.21.1/java.lang.Object.wait(Object.java:338)
	at app//org.thoughtcrime.securesms.ApplicationContext.a(Unknown Source)
	at app//a90.h(Unknown Source)
	at app//qz1.onCreate(Unknown Source)
	at app//android.app.Activity.performCreate(Activity.java:82)
	at app//lab.droid.Droid$10.run(Droid.java:177)
	at app//lab.droid.Droid.guard(Droid.java:321)
	at app//lab.droid.Droid.create(Droid.java:161)
	at app//lab.droid.Droid$9.run(Droid.java:155)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at app//lab.droid.headless.Main.main(Main.java:45)
droid-watch: step 'start' running 180 s, heap 36 of 2048 MB; main thread WAITING
	at java.base@17.0.21.1/java.lang.Object.wait(Native Method)
	at java.base@17.0.21.1/java.lang.Object.wait(Object.java:338)
	at app//org.thoughtcrime.securesms.ApplicationContext.a(Unknown Source)
	at app//a90.h(Unknown Source)
	at app//qz1.onCreate(Unknown Source)
	at app//android.app.Activity.performCreate(Activity.java:82)
	at app//lab.droid.Droid$10.run(Droid.java:177)
	at app//lab.droid.Droid.guard(Droid.java:321)
	at app//lab.droid.Droid.create(Droid.java:161)
	at app//lab.droid.Droid$9.run(Droid.java:155)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at app//lab.droid.headless.Main.main(Main.java:45)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no native-utils in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (1)
