# Android-lite: Signal

android.jar: /tmp/android-34.jar
assets: 37 files in the APK, 0 under names that start with a dot
own APK kept for native code: 39M
dex2jar: 6 dex files -> 43896 classes
ctorfix: 2 interface-method calls fixed in 1 classes
ctorfix: 4870 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 14836 shared return tails copied onto their paths in 3527 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1706 new arrays given a slot of their own
ctorfix: 4881 constructors put back in 4761 classes
app classes: 44229 (dropped 14 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; threads given Android's stack size: 1; native methods with no stand-in: 1795
compat: 22 missing methods rewritten, 4 without helper, 6 classes absent from the rt
java resources: 771 files from the APK added to app.jar
coverage: 99.1% (128207 of 129338 framework uses), 165 missing classes, 214 missing members
type limit: already in MobiVM's compiler
sootcheck: 44873 classes, 264673 methods read, 0 MobiVM can't read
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
lx: translated and assembled on Linux (65M for both iPhone and Simulator)
autostub: 226 classes generated (213 overrides inherited from the runtime), 217 members added, 0 filled in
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
- tap response: median 7.3 ms, worst 13.3 ms over 3 taps
- frame rate after taps: 59.3 fps (3 of 270 frames dropped)

## Notes (system actions)
- GL context ES 2

## Log (last 200 lines)
```
I/JobRunner: [JOB::a2bd1575-f2f9-4f87-97cf-da43bf3cc806][StickerDownloadJob][JobRunner-Temp-1] Running job. (Time Since Submission: 455 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::2f6eed38-4ab3-47ae-a82a-c52388503c73][StickerDownloadJob][JobRunner-Temp-8] Job finished with result SUCCESS in 41 ms. (Time Since Submission: 456 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::eeb465b0-e8d0-44a6-8bea-ff381b7beef7][StickerDownloadJob][JobRunner-Temp-8] Running job. (Time Since Submission: 456 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::1c92b4dd-7e51-4dec-8b18-740054385d36][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 50 ms. (Time Since Submission: 457 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::eb83dcc5-7c92-4b09-b128-638da27ed722][StickerDownloadJob][JobRunner-Temp-5] Job finished with result SUCCESS in 35 ms. (Time Since Submission: 458 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::06a06e6a-25e1-4a99-ae31-e66e0a62e8e8][StickerDownloadJob][JobRunner-Temp-5] Running job. (Time Since Submission: 457 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
D/DownloadLatestEmojiData: Version does not support our density.
I/JobRunner: [JOB::0543e6e7-45a5-438b-801e-a9ca61503fc8][StickerDownloadJob][JobRunner-Temp-2] Job finished with result SUCCESS in 36 ms. (Time Since Submission: 459 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::553b27c5-3ef4-46b7-bf1a-db9dc22c3395][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 462 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::6bf146a8-af7b-407e-bd8a-1c2c798f1602][StickerDownloadJob][JobRunner-Temp-2] Running job. (Time Since Submission: 464 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::704f9fed-0877-4d9e-871c-b5cd9447b337][StickerDownloadJob][JobRunner-Temp-3] Job finished with result SUCCESS in 34 ms. (Time Since Submission: 465 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::97b8c730-fc07-476e-be48-90ae43852fd0][StickerDownloadJob][JobRunner-Temp-7] Job finished with result SUCCESS in 29 ms. (Time Since Submission: 466 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::913bc642-c1eb-4dbe-8342-d47c7ea9ef2b][StickerDownloadJob][JobRunner-Temp-3] Running job. (Time Since Submission: 471 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::b5971363-8108-4489-bc10-82aa558c22d2][StickerDownloadJob][JobRunner-Temp-7] Running job. (Time Since Submission: 472 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::d612de40-2068-4c0e-bea8-9d544f832442][StickerDownloadJob][JobRunner-Temp-6] Job finished with result SUCCESS in 55 ms. (Time Since Submission: 475 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::f1f96da1-7d20-4209-88f2-82732e799f00][StickerDownloadJob][JobRunner-Temp-6] Running job. (Time Since Submission: 474 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::553b27c5-3ef4-46b7-bf1a-db9dc22c3395][StickerDownloadJob][JobRunner-Temp-9] Job finished with result SUCCESS in 12 ms. (Time Since Submission: 474 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::329f5264-6a48-4305-af43-133bd0f1c383][StickerDownloadJob][JobRunner-Temp-9] Running job. (Time Since Submission: 473 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::9978fc4f-1ee1-43ab-b3fe-75cdd8bbf8b8][StickerDownloadJob][JobRunner-Temp-10] Job finished with result SUCCESS in 40 ms. (Time Since Submission: 479 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)
I/JobRunner: [JOB::a277e338-9aad-49cd-8867-00a384884923][StickerDownloadJob][JobRunner-Core-2] Job finished with result SUCCESS in 37 ms. (Time Since Submission: 482 ms, Lifespan: 2592000000 ms, Run Attempt: 1/1, Queue: null)

## Not covered yet: Android parts the app called while running (calls)
- android.media.audiofx.NoiseSuppressor.isAvailable() (1)
- android.media.audiofx.AcousticEchoCanceler.isAvailable() (1)
- android.app.Activity.unregisterScreenCaptureCallback() (1)
- android.app.Activity.registerScreenCaptureCallback() (1)
