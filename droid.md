# Android-lite: xMonoclesChat

android.jar: /tmp/android-34.jar
assets: 549 files in the APK, 0 under names that start with a dot
own APK kept for native code: 19M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 12538 classes
ctorfix: 161 interface-method calls fixed in 92 classes
ctorfix: 18 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 1765 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3011 shared return tails copied onto their paths in 1268 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 738 with too small a max stack, 1503 new arrays given a slot of their own
ctorfix:   gnu/inet/encoding/NFKC.class: org.objectweb.asm.MethodTooLargeException: Method too large: gnu/inet/encoding/NFKC.<clinit> ()V
ctorfix: 1772 constructors put back in 1682 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 12777 (dropped 10 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 14; native methods with no stand-in: 738
compat: Method too large: gnu/inet/encoding/NFKC.<clinit> ()V, class kept as it was
compat: 67 missing methods rewritten, 7 without helper, 5 classes absent from the rt
java resources: 157 files from the APK added to app.jar
coverage: 99.4% (110768 of 111468 framework uses), 95 missing classes, 135 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.telecom.Connection (74)
- android.media.MediaDrm (28)
- android.telecom.DisconnectCause (28)
- android.media.MediaMuxer (25)
- android.media.EncoderProfiles$VideoProfile (20)
- android.opengl.GLException (19)
- android.media.AudioRecordingConfiguration (18)
- android.graphics.Gainmap (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.graphics.drawable.AnimatedImageDrawable (13)
- android.os.SharedMemory (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ToneGenerator (12)
- android.media.EncoderProfiles (9)
- android.security.KeyChain (9)
- android.telecom.PhoneAccount$Builder (9)
- android.media.ImageWriter (8)
- android.graphics.pdf.PdfRenderer$Page (7)
- android.service.media.MediaBrowserService (7)
- android.telecom.ConnectionRequest (7)
- android.graphics.BitmapRegionDecoder (6)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: could not resize gnu/inet/encoding/NFKC.class: org.objectweb.asm.MethodTooLargeException: Method too large: gnu/inet/encoding/NFKC.<clinit> ()V
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 1 of 80441 app methods have code the JVM cannot map (see verify.md)
autostub: 136 classes generated (134 overrides inherited from the runtime), 144 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.media.MediaScannerConnection.scanFile()
- bindService org.openintents.openpgp.IOpenPgpService2 org.sufficientlysecure.keychain

## Exploring (taps on the app's screens)
- tap 'Welcome to monocles chat' -> nothing changed
- tap 'How the XMPP network works' -> nothing changed
- tap 'username@monocles.eu' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Set preferences' -> nothing changed
- tap 'Typing notifications' -> nothing changed
- tap 'Explain: Typing notifications' -> opened a dialog
- tap 'Last seen' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 53 views measured
- one-view relayout: 0.10 ms, 20 views measured

## Speed on the bench (taps)
- tap response: median 0.0 ms, worst 8.5 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.monocles.chat density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/monocles chat: action: null
D/monocles chat: creating incoming call channel with id incoming_calls_channel#0
W/monocles chat: unable to build filtered CA store, using platform default
java.security.KeyStoreException: system CA store is empty
	at eu.siacs.conversations.crypto.TrustManagers.getFilteredKeyStore(Unknown Source)
	at eu.siacs.conversations.crypto.TrustManagers.createDefaultTrustManager(Unknown Source)
	at eu.siacs.conversations.http.HttpConnectionManager.okHttpClient(Unknown Source)
	at eu.siacs.conversations.services.ChannelDiscoveryService.initializeMuclumbusService(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService.onCreate(Unknown Source)
	at lab.droid.Services$1.run(Services.java:29)

## Not covered yet: Android parts the app called while running (calls)
- bindService org.openintents.openpgp.IOpenPgpService2 org.sufficientlysecure.keychain (1)
- android.media.MediaScannerConnection.scanFile() (1)
