# Android-lite: TestApp

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 45 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 5 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 33 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 45 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 100.0% (470 of 470 framework uses), 0 missing classes, 0 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 482 classes, 2389 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 2389 app methods have code the JVM cannot map
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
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

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 42 views measured
- one-view relayout: 0.09 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.droid.check density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/LabCheck: obb dir /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/Android/obb/lab.droid.check: []
audio: pcm stream 44100 Hz, 1 ch, buffer 1764 frames
I/LabCheck: audiotrack played 11025 of 11025 frames
audio: decoder audio/mpeg 44100 Hz x1
I/LabCheck: mediacodec output {sample-rate=44100, pcm-encoding=2, mime=audio/raw, channel-count=1}
I/LabCheck: mediacodec decoded 21 mp3 frames to 24192 samples, peak 0
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/tone.wav
I/LabCheck: mediaplayer ready, duration 250 ms
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: none
download sha1 bd333ea1ad49f170e0a32c1a49a421293e4e2005, sha256 fb6df0bc042202d00ecbe126ca01edf976492bb76b5438d53c81c5878d8c5f80
signer Owner: CN=Lab
signer SHA1: 60:AC:DD:E6:3F:8E:77:A4:68:14:7C:FE:D5:82:1A:15:AE:4C:48:FB
signer SHA256: B2:B1:5D:CC:F4:BE:CF:C5:61:C4:AC:2F:24:AE:9B:F1:4B:22:7B:EB:E2:64:9B:57:2F:A3:AD:8E:EB:32:A5:74
