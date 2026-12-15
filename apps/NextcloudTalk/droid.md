# Android-lite: NextcloudTalk

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 158 files in the APK, 0 under names that start with a dot
own APK kept for native code: 17M
dex2jar: 8 dex files -> 66397 classes
ctorfix: 2800 interface-method calls fixed in 1159 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 2 methods with mixed-up value kinds repaired, 1397 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 66394 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 10; native methods with no stand-in: 2100
compat: 116 missing methods rewritten, 12 without helper, 27 classes absent from the rt
java resources: 697 files from the APK added to app.jar
coverage: 98.3% (131949 of 134172 framework uses), 244 missing classes, 409 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (107)
- android.view.inspector.PropertyMapper (103)
- android.hardware.HardwareBuffer (71)
- android.app.Instrumentation (69)
- android.transition.Transition (42)
- android.media.browse.MediaBrowser (37)
- android.graphics.Gainmap (32)
- android.media.metrics.MediaItemInfo$Builder (29)
- android.media.MediaParser (27)
- android.view.WindowInsetsAnimationController (27)
- android.media.MediaDrm (26)
- android.media.metrics.EditingEndedEvent$Builder (24)
- android.service.media.MediaBrowserService (22)
- android.transition.TransitionSet (22)
- android.opengl.GLException (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.hardware.usb.UsbRequest (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (17)
- android.app.RemoteAction (16)
- android.graphics.Movie (16)
- android.media.AudioRecordingConfiguration (16)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 397480 app methods have code the JVM cannot map
autostub: 326 classes generated (251 overrides inherited from the runtime), 412 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start com.nextcloud.talk.activities.MainActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.nextcloud.talk2 density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/NextcloudTalkApplication: onCreate
D/NextcloudTalkApplication: onCreate: processName=com.nextcloud.talk2
W/NextcloudTalkApplication: 
java.lang.UnsatisfiedLinkError: no jingle_peerconnection_so in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.webrtc.NativeLibrary$DefaultLoader.load(Unknown Source)
	at org.webrtc.NativeLibrary.initialize(Unknown Source)
	at org.webrtc.PeerConnectionFactory.initialize(Unknown Source)
	at com.nextcloud.talk.application.NextcloudTalkApplication.initializeWebRtc(Unknown Source)
	at com.nextcloud.talk.application.NextcloudTalkApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

droid: Conscrypt replaced by the platform TLS
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
- start com.nextcloud.talk.activities.MainActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
