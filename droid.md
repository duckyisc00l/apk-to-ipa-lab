# Android-lite: xSignal

android.jar: /tmp/android-34.jar
assets: 37 files in the APK, 0 under names that start with a dot
own APK kept for native code: 39M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 43896 classes
ctorfix: 2 interface-method calls fixed in 1 classes
ctorfix: 4870 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 14836 shared return tails copied onto their paths in 3527 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1706 new arrays given a slot of their own
ctorfix: 4881 constructors put back in 4761 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 44229 (dropped 14 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; threads given Android's stack size: 1; native methods with no stand-in: 1795
compat: 22 missing methods rewritten, 4 without helper, 6 classes absent from the rt
java resources: 771 files from the APK added to app.jar
coverage: 99.1% (128205 of 129338 framework uses), 166 missing classes, 214 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (30)
- android.telecom.Connection (30)
- android.graphics.BitmapRegionDecoder (25)
- android.media.AudioRecordingConfiguration (25)
- android.text.Annotation (23)
- android.telecom.DisconnectCause (21)
- android.net.wifi.p2p.WifiP2pManager (19)
- android.opengl.GLException (19)
- android.graphics.Gainmap (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (16)
- android.media.MediaMuxer (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.app.ApplicationExitInfo (13)
- android.drm.DrmManagerClient (13)
- android.os.SharedMemory (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (12)
- android.media.browse.MediaBrowser (12)
- android.view.SurfaceControl$Transaction (12)
- android.view.inputmethod.DeleteRangeGesture (12)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| One Tap / Identity sign-in | not mapped: fails cleanly | use the Google Sign-In client, which becomes Sign in with Apple |
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
| Google Maps | works on Apple Maps (MapKit): camera, markers, lines, polygons, circles, taps, drags and my location; Street View, tile and ground overlays, JSON map styles and custom info windows aren't drawn | nothing: no Google Maps API key or Maps billing (MapKit is free with the app) |
| Google Pay | not available | Apple Pay |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `aps-environment`: push (APNs); use development for Xcode test builds
- `com.apple.developer.applesignin`: Sign in with Apple
- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>aps-environment</key><string>production</string>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:signal.art</string><string>applinks:signal.group</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 264673 app methods have code the JVM cannot map
autostub: 227 classes generated (213 overrides inherited from the runtime), 217 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.inject.Provider, java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.app.Activity.registerScreenCaptureCallback()
- android.app.Activity.unregisterScreenCaptureCallback()
- android.media.audiofx.AcousticEchoCanceler.isAvailable()
- android.media.audiofx.NoiseSuppressor.isAvailable()

## Exploring (taps on the app's screens)
- tap 'Be yourself in every' -> nothing changed
- tap 'message.' -> nothing changed
- tap 'Continue' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 7.5 ms, worst 13.6 ms over 3 taps
- frame rate after taps: 59.6 fps (2 of 270 frames dropped)

## Notes (system actions)
- GL context ES 2

## Log (last 200 lines)
```
I/JobRunner: [JOB::af129f21-b8b5-4d1b-a21e-ae8fb7440617][StickerDownloadJob][JobRunner-Core-1] Running job. (Time Since Submission: 454 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::1e0eef41-33f4-42d9-873d-5fc4d9795054][StickerDownloadJob][JobRunner-Temp-4] Job finished with result SUCCESS in 31 ms. (Time Since Submission: 458 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::76d00d16-700d-4f41-a60c-0b5642070d9d][StickerDownloadJob][JobRunner-Temp-1] Running job. (Time Since Submission: 454 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::10ea56d1-3fac-419f-b44c-454217bd0f3e][StickerDownloadJob][JobRunner-Temp-4] Running job. (Time Since Submission: 451 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::ac62e83b-32aa-48f2-8862-ccfbdd24baaa][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 73 ms. (Time Since Submission: 464 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/FontVersion: Wrote version 2 to disk.
W/FontManifest: Failed to load manifest from disk
java.io.FileNotFoundException: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_story-fonts/9f24f196-4b14-4159-a111-4fcf6fab7442/.manifest (No such file or directory)
	at java.base/java.io.FileInputStream.open0(Native Method)
	at java.base/java.io.FileInputStream.open(FileInputStream.java:216)
	at java.base/java.io.FileInputStream.<init>(FileInputStream.java:157)
	at kotlin.text.StringsKt__IndentKt.createFor(Unknown Source)
	at org.thoughtcrime.securesms.util.EncryptedStreamUtils.getInputStream(Unknown Source)
	at org.thoughtcrime.securesms.fonts.FontManifest$Companion.fromDisk(Unknown Source)
	at org.thoughtcrime.securesms.fonts.FontManifest$Companion.get(Unknown Source)
	at org.thoughtcrime.securesms.fonts.Fonts.resolveFont(Unknown Source)
	at org.thoughtcrime.securesms.jobs.FontDownloaderJob.onRun(Unknown Source)
	at org.thoughtcrime.securesms.jobs.BaseJob.run(Unknown Source)
	at org.thoughtcrime.securesms.jobmanager.JobRunner.run(Unknown Source)
	at org.thoughtcrime.securesms.jobmanager.JobRunner.run(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.media.audiofx.NoiseSuppressor.isAvailable() (1)
- android.media.audiofx.AcousticEchoCanceler.isAvailable() (1)
- android.app.Activity.unregisterScreenCaptureCallback() (1)
- android.app.Activity.registerScreenCaptureCallback() (1)
