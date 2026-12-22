# Android-lite: NextcloudTalk

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 158 files in the APK, 0 under names that start with a dot
own APK kept for native code: 16M
dex2jar: 2 dex files -> 14766 classes
ctorfix: 170 interface-method calls fixed in 87 classes
ctorfix: 8 super calls on indirect superinterfaces routed through a direct one in 4 classes
ctorfix: 2265 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5380 shared return tails copied onto their paths in 1564 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 558 with too small a max stack, 862 new arrays given a slot of their own
ctorfix: 2271 constructors put back in 2217 classes
app classes: 14977 (dropped 11 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 13; native methods with no stand-in: 1873
compat: 69 missing methods rewritten, 7 without helper, 7 classes absent from the rt
java resources: 694 files from the APK added to app.jar
coverage: 98.9% (74498 of 75297 framework uses), 138 missing classes, 182 missing members
type limit: already in MobiVM's compiler
sootcheck: 15621 classes, 82238 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.telecom.Connection (29)
- android.media.MediaDrm (27)
- android.media.metrics.MediaItemInfo$Builder (25)
- android.opengl.GLException (19)
- android.media.AudioRecordingConfiguration (17)
- android.media.metrics.EditingEndedEvent$Builder (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.telecom.DisconnectCause (17)
- android.hardware.usb.UsbRequest (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.app.ActivityManager$RecentTaskInfo (12)
- android.graphics.Movie (12)
- android.view.textclassifier.TextClassification (12)
- android.app.Notification$ProgressStyle (11)
- android.widget.Magnifier (10)
- android.graphics.Gainmap (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.app.RemoteAction (7)
- android.bluetooth.BluetoothHeadset (7)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.os.SharedMemory (7)
- android.widget.Magnifier$Builder (7)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 3 classes
stack sizes recomputed in 3 classes; verify: 0 of 82238 app methods have code the JVM cannot map
lx: translated and assembled on Linux (74M for both iPhone and Simulator)
autostub: 198 classes generated (180 overrides inherited from the runtime), 188 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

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
- android.telecom.ConnectionService.<init>
- android.telecom.PhoneAccountHandle.<init>
- android.telecom.PhoneAccount.builder()
- android.os.PowerManager.isWakeLockLevelSupported()

## App errors (first line of each)
- droid-crash: start com.nextcloud.talk.conversationlist.ConversationsListActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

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
I/org.webrtc.Logging: NativeLibrary: Loading native library: jingle_peerconnection_so
I/org.webrtc.Logging: NativeLibrary: Loading library: jingle_peerconnection_so
W/NextcloudTalkApplication: 
java.lang.UnsatisfiedLinkError: no jingle_peerconnection_so in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.webrtc.NativeLibrary$DefaultLoader.load(Unknown Source)
	at org.webrtc.NativeLibrary.initialize(Unknown Source)
	at org.webrtc.PeerConnectionFactory.initialize(Unknown Source)
	at com.nextcloud.talk.application.NextcloudTalkApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

I/dav4jvm: Registering DAV property factories
droid: Conscrypt replaced by the platform TLS

## Not covered yet: Android parts the app called while running (calls)
- android.telecom.PhoneAccountHandle.<init> (2)
- android.telecom.PhoneAccount.builder() (2)
- android.telecom.ConnectionService.<init> (2)
- android.os.PowerManager.isWakeLockLevelSupported() (1)

## Errors the runtime caught (the app kept going)
- start com.nextcloud.talk.conversationlist.ConversationsListActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
