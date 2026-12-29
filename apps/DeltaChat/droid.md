# Android-lite: DeltaChat

android.jar: /tmp/android-34.jar
assets: 315 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.4M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 8334 classes
ctorfix: 678 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1347 shared return tails copied onto their paths in 839 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 545 new arrays given a slot of their own
ctorfix: 678 constructors put back in 620 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 8480 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 396
compat: 11 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 87 files from the APK added to app.jar
coverage: 99.2% (73992 of 74608 framework uses), 99 missing classes, 88 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 8917 classes, 56975 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (49)
- android.media.MediaDrm (28)
- android.telecom.Connection (28)
- android.graphics.BitmapRegionDecoder (25)
- android.media.MediaParser (25)
- android.media.MediaMuxer (19)
- android.opengl.GLException (19)
- android.media.browse.MediaBrowser (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.AudioRecordingConfiguration (16)
- android.telecom.DisconnectCause (16)
- android.net.http.UrlResponseInfo (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.media.MediaBrowserService (10)
- android.bluetooth.BluetoothDevice (8)
- android.net.http.UrlRequest$Builder (8)
- android.telecom.CallAudioState (7)
- android.telecom.CallEndpoint (7)
- android.media.MediaParser$SeekMap (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.media.projection.MediaProjection (6)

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
verify: 0 of 56975 app methods have code the JVM cannot map
lx: translated and assembled on Linux (59M for both iPhone and Simulator)
autostub: 143 classes generated (124 overrides inherited from the runtime), 86 members added, 0 filled in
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
- `explore 8` -> 3 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.telecom.ConnectionService.<init>
- android.telecom.PhoneAccountHandle.<init>
- android.telecom.PhoneAccount.builder()

## Exploring (taps on the app's screens)
- tap 'CREATE NEW PROFILE' -> opened InstantOnboardingActivity
- tap 'I ALREADY HAVE A PROFILE' -> opened a dialog
- tap 'Welcome to Delta Chat' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 23 views measured
- one-view relayout: 0.06 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 4.5 ms, worst 43.7 ms over 3 taps
- frame rate after taps: 59.6 fps (2 of 270 frames dropped)

## Notes (system actions)
- GL context ES 2

## Log (last 200 lines)
```
droid: start com.b44t.messenger density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/DeltaChat: ++++++++++++++++++ ApplicationContext.onCreate() ++++++++++++++++++
I/ApplicationContext: Starting event loop
I/DeltaChat: *** KeepAliveService.onCreate()
I/DeltaChat: *** KeepAliveService.onStartCommand()
audio: player /tmp/wide/DeltaChat/out/work/bundle/res/raw/sound_in.wav
audio: player /tmp/wide/DeltaChat/out/work/bundle/res/raw/sound_out.wav
I/ApplicationContext: DcAccounts created
headless: GL context ES 2
I/ApplicationContext: Rpc created
I/ApplicationContext: Number of profiles: 0
I/DeltaChat: [accId=1] src/sql/migrations.rs:2875: Created new database. Migration done from v68.
I/DeltaChat: [accId=1] src/sql/migrations.rs:2877: Database version: v173.
I/DeltaChat: [accId=1] src/sql.rs:270: Opened database "/tmp/wide/DeltaChat/out/headless/data/files/accounts/a1a9a9d8-6c32-4aab-9015-dea894f52345/dc.db".
I/ApplicationContext: DcAccounts initialization complete

## Not covered yet: Android parts the app called while running (calls)
- android.telecom.PhoneAccountHandle.<init> (2)
- android.telecom.PhoneAccount.builder() (2)
- android.telecom.ConnectionService.<init> (2)
