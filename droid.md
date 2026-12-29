# Android-lite: xNextcloudTalk

android.jar: /tmp/android-34.jar
assets: 158 files in the APK, 0 under names that start with a dot
own APK kept for native code: 16M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 14766 classes
ctorfix: 170 interface-method calls fixed in 87 classes
ctorfix: 8 super calls on indirect superinterfaces routed through a direct one in 4 classes
ctorfix: 2265 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5380 shared return tails copied onto their paths in 1564 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 558 with too small a max stack, 862 new arrays given a slot of their own
ctorfix: 2271 constructors put back in 2217 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 14977 (dropped 11 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 13; native methods with no stand-in: 1873
compat: 69 missing methods rewritten, 7 without helper, 7 classes absent from the rt
java resources: 694 files from the APK added to app.jar
coverage: 99.1% (74507 of 75185 framework uses), 120 missing classes, 153 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.telecom.Connection (29)
- android.media.MediaDrm (27)
- android.opengl.GLException (19)
- android.media.AudioRecordingConfiguration (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.telecom.DisconnectCause (17)
- android.hardware.usb.UsbRequest (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.app.ActivityManager$RecentTaskInfo (12)
- android.graphics.Movie (12)
- android.view.textclassifier.TextClassification (12)
- android.widget.Magnifier (10)
- android.graphics.Gainmap (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.app.RemoteAction (7)
- android.bluetooth.BluetoothHeadset (7)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.os.SharedMemory (7)
- android.widget.Magnifier$Builder (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 3 classes
stack sizes recomputed in 3 classes; verify: 0 of 82238 app methods have code the JVM cannot map
autostub: 172 classes generated (146 overrides inherited from the runtime), 159 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.telecom.ConnectionService.<init>
- android.telecom.PhoneAccountHandle.<init>
- android.telecom.PhoneAccount.builder()
- android.security.KeyChain.choosePrivateKeyAlias()

## Exploring (taps on the app's screens)
- tap 'Select authentication certificate' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 77 views measured
- one-view relayout: 0.24 ms, 75 views measured

## Speed on the bench (taps)
- tap response: median 1.1 ms, worst 1.1 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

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
I/org.webrtc.Logging: PeerConnectionFactory: PeerConnectionFactory was initialized without an injected Loggable. Any existing Loggable will be deleted.
I/dav4jvm: Registering DAV property factories
droid: Conscrypt replaced by the platform TLS
droid-missing: android.telecom.ConnectionService.<init>
D/NextcloudTalkApplication: installExceptionHandler: defaultHandler=lab.droid.Droid$4@773f7880
I/vh8: hasInvalidBuildVersion: versionSdkInt=[34]
I/vh8: hasInvalidBuildVersion: versionSdkInt=[34]
I/vh8: hasPlatformV2Apis: versionSdkInt=[34]
droid-missing: android.telecom.PhoneAccountHandle.<init>
droid-missing: android.telecom.PhoneAccount.builder()
I/vh8: hasPlatformV2Apis: versionSdkInt=[34]
D/NextcloudTalkApplication: ExceptionHandler installed successfully
E/TelecomManager: Failed to register app with Core-Telecom

## Not covered yet: Android parts the app called while running (calls)
- android.telecom.PhoneAccountHandle.<init> (2)
- android.telecom.PhoneAccount.builder() (2)
- android.telecom.ConnectionService.<init> (2)
- android.security.KeyChain.choosePrivateKeyAlias() (1)
