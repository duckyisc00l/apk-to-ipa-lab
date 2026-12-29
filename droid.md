# Android-lite: LabCheckXAPK

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 1 files in the APK, 0 under names that start with a dot
own APK kept for native code: 16K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 45 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 5 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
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
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 2389 app methods have code the JVM cannot map
lx: assembling on Linux failed (the Mac tries again): lx: left out liblabcheck.so (not an arm64 shared library) lx: no arm64 shared libraries to translate 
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
- full relayout: 0.2 ms, 42 views measured
- one-view relayout: 0.05 ms, 9 views measured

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
missing parts: 0 Android parts called but not translated; 1 native libraries; 100.0% of Android uses covered
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
app: Lab Check 1.2 (3), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 2750 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: left out liblabcheck.so (not an arm64 shared library)
lx: no arm64 shared libraries to translate
native libraries: translation failed, the app is built without them
angle: lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (388 KB) for the iPhone (6416 KB), lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (356 KB) for the Simulator
the app's Java side draws with OpenGL ES: through Metal (ANGLE)
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 2808 (no earlier build here)
Simulator build: exit 0 in 164 s
OpenGL ES through Metal: libLabGL.dylib (6468 KB) in LabCheckXAPK.app
