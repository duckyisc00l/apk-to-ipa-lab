# Android-lite: MediaCheck

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5427 classes
ctorfix: 26 interface-method calls fixed in 6 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 467 shared return tails copied onto their paths in 426 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 207 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 5427 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 10 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 96.9% (11999 of 12377 framework uses), 50 missing classes, 110 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaParser (25)
- android.media.MediaDrm (24)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.location.GnssStatus (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.net.http.UrlResponseInfo (12)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.net.http.UrlRequest$Builder (8)
- android.app.AppComponentFactory (7)
- android.net.http.UrlRequest (7)
- android.media.MediaParser$SeekMap (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.media.MediaParser$SeekPoint (5)
- android.media.MediaParser$TrackData (5)
- android.net.http.HeaderBlock (5)
- android.location.GpsStatus (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
verify: 0 of 37920 app methods have code the JVM cannot map
autostub: 77 classes generated (36 overrides inherited from the runtime), 111 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-exo` -> saved 01-exo.png
- `wait 8000` -> ok
- `shot 02-videoview` -> saved 02-videoview.png
- `wait 5000` -> ok
- `shot 03-mediaplayer` -> saved 03-mediaplayer.png
- `wait 5000` -> ok
- `shot 04-camera2` -> saved 04-camera2.png
- `wait 4000` -> ok
- `shot 05-oldcamera` -> saved 05-oldcamera.png
- `wait 4000` -> ok
- `shot 06-extractor` -> saved 06-extractor.png
- `waitfor 30000 text:all checks done` -> ok
- `shot 07-done` -> saved 07-done.png
- `dump 07-done` -> saved 07-done.tree.txt
- `expect text:exo: first frame` -> PASS
- `expect text:exo: ready` -> PASS
- `expect text:videoview: prepared 1280x720` -> PASS
- `expect text:mediaplayer: video 1280x720` -> PASS
- `expect text:mediaplayer: effects on session` -> PASS
- `expect text:camera2: photo 1920x1080` -> PASS
- `expect text:old camera: photo` -> PASS
- `expect text:all checks done` -> PASS
- `expect text:extractor: decoded` -> PASS
- `expect text:soundpool: loaded` -> PASS
- `expect text:soundpool: ogg loaded` -> PASS
- `expect text:mediaplayer: ogg played to the end` -> PASS
- `expect text:streams true true` -> PASS
- `expect text:enabled true` -> PASS
- `expect text:through four effects, 88200 samples` -> PASS
- `expect text:audiorecord: state 1, recording true` -> PASS
- `expect text:mediarecorder: recording is` -> PASS
- `expect text:videorecord: file` -> PASS
- `expect text:tts: finished` -> PASS
- `expect text:thumbnail: 320x180` -> PASS

## Missing Android features hit
- android.media.AudioManager.getAudioDevicesForAttributes()
- android.media.AudioManager.getPlaybackOffloadSupport()
- android.media.AudioTrack.addOnRoutingChangedListener()
- android.media.AudioTrack.removeOnRoutingChangedListener()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 9 views measured
- one-view relayout: 0.01 ms, 7 views measured

## Notes (system actions)
- GL context ES 2

## Log (last 200 lines)
```
droid: start lab.droid.media density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: SurfaceView 0x0 attached, 0 callbacks: surface not yet
I/ExoPlayerImpl: Init 14dd9eb7 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]

## Not covered yet: Android parts the app called while running (calls)
- android.media.AudioTrack.removeOnRoutingChangedListener() (2)
- android.media.AudioTrack.addOnRoutingChangedListener() (2)
- android.media.AudioManager.getPlaybackOffloadSupport() (2)
- android.media.AudioManager.getAudioDevicesForAttributes() (2)
missing parts: 4 Android parts called but not translated; 96.9% of Android uses covered
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 77 classes generated (36 overrides inherited from the runtime), 111 members added, 0 filled in
app: Media Check 1.0 (1), orientation any
icon: none (the app has no launcher icon this could draw)
reach: 40770 methods, under 60000: every class is kept
case fix: no class names that differ only in case
angle: chromium/8118.1 for the iPhone (6068 KB), lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (356 KB) for the Simulator
the app's Java side draws with OpenGL ES: through Metal (ANGLE)
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
MobiVM heap: 9589m
Simulator build: skipped (no Mac here; the iPhone build is the one that matters)
classes unchanged since the last arm64 build: 0 of 2878 (no earlier build here)
iPhone build: exit 0 in 179 s
OpenGL ES through Metal: libLabGL.dylib (6085 KB) in MediaCheck.ipa
IPA: debug symbols moved out to MediaCheck-symbols.zip (16.9 MB -> 16.9 MB)
total 16520
drwxr-xr-x 4 runner runner     4096 Dec 29 15:27 .
drwxr-xr-x 4 runner runner     4096 Dec 29 15:24 ..
-rw-r--r-- 1 runner runner      162 Dec 29 15:27 MediaCheck-symbols.zip
drwxr-xr-x 4 runner runner     4096 Dec 29 15:27 MediaCheck.app
drwxr-xr-x 3 runner runner     4096 Dec 29 15:27 MediaCheck.app.dSYM
-rw-r--r-- 1 runner runner 16894937 Dec 29 15:27 MediaCheck.ipa

## Simulator app (built on Linux)

classes unchanged since the last arm64-simulator build: 0 of 2878 (no earlier build here)
Simulator build: exit 0 in 226 s
OpenGL ES through Metal: libLabGL.dylib (6468 KB) in MediaCheck.app
missing parts: 4 Android parts called but not translated; 96.9% of Android uses covered; IPA built
