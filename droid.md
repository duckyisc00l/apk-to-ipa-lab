# Android-lite: xConversations

android.jar: /tmp/android-34.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 15M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 7733 classes
ctorfix: 1049 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1653 shared return tails copied onto their paths in 609 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 1 with too small a max stack, 1121 new arrays given a slot of their own
ctorfix:   gnu/inet/encoding/NFKC.class: org.objectweb.asm.MethodTooLargeException: Method too large: gnu/inet/encoding/NFKC.<clinit> ()V
ctorfix: 1052 constructors put back in 972 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 7949 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 564
compat: Method too large: gnu/inet/encoding/NFKC.<clinit> ()V, class kept as it was
compat: 20 missing methods rewritten, 5 without helper, 4 classes absent from the rt
java resources: 100 files from the APK added to app.jar
coverage: 99.5% (59915 of 60198 framework uses), 41 missing classes, 63 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.telecom.Connection (42)
- android.opengl.GLException (19)
- android.telecom.DisconnectCause (17)
- android.media.AudioRecordingConfiguration (16)
- android.media.MediaMuxer (16)
- android.graphics.pdf.PdfRenderer$Page (7)
- android.security.KeyChain (7)
- android.graphics.BitmapRegionDecoder (6)
- android.graphics.pdf.PdfRenderer (6)
- android.view.RoundedCorner (6)
- android.bluetooth.BluetoothHeadset (5)
- android.media.ToneGenerator (4)
- android.media.projection.MediaProjection (4)
- android.telecom.ConnectionRequest (4)
- android.telecom.PhoneAccountHandle (4)
- android.bluetooth.BluetoothDevice (3)
- android.net.wifi.p2p.WifiP2pGroup (3)
- android.telecom.CallAudioState (3)
- android.telecom.ConnectionService (3)
- android.telecom.PhoneAccount$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:invite.joinjabber.org</string><string>applinks:xmpp.link</string></array>
</dict></plist>
```
verify: could not resize gnu/inet/encoding/NFKC.class: org.objectweb.asm.MethodTooLargeException: Method too large: gnu/inet/encoding/NFKC.<clinit> ()V
verify: 1 of 42585 app methods have code the JVM cannot map (see verify.md)
autostub: 57 classes generated (88 overrides inherited from the runtime), 67 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- bindService org.openintents.openpgp.IOpenPgpService2 org.sufficientlysecure.keychain

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 40 views measured
- one-view relayout: 0.08 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.siacs.conversations density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: Conscrypt replaced by the platform TLS
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/conversations: fetching accounts from database in 74.24 ms
D/conversations: setup state: None[]
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/conversations: creating incoming call channel with id incoming_calls_channel#0
D/conversations: ForegroundService: on, notification: 4194304
D/conversations: initializing database...
D/conversations: restoring accounts...
D/conversations: UnifiedPushDistributor has been disabled
D/conversations: restoring conversations...
D/conversations: finished restoring conversations in 2ms
D/conversations: restoring roster...
D/conversations: restoring messages...
D/conversations: update unread count to 0
D/conversations: starting file observer
D/conversations: start merging phone contacts with roster
D/conversations: finished merging phone contacts
D/conversations: finished restoring messages in 4ms
droid-missing: bindService org.openintents.openpgp.IOpenPgpService2 org.sufficientlysecure.keychain
E/conversations: could not bind to OpenKeyChain
java.lang.Exception: bindService() returned false!

## Not covered yet: Android parts the app called while running (calls)
- bindService org.openintents.openpgp.IOpenPgpService2 org.sufficientlysecure.keychain (2)
