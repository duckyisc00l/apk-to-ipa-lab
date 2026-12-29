# Android-lite: xVectorPinball

android.jar: /tmp/android-34.jar
assets: 25 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 2036 classes
libGDX natives: libgdx-box2d.so (iOS libraries 1.13.0 linked in the iPhone build)
ctorfix: 138 shared return tails copied onto their paths in 124 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 86 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 2035 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 304
compat: 5 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 14 files from the APK added to app.jar
coverage: 99.9% (1206 of 1207 framework uses), 1 missing classes, 0 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- dalvik.system.DexFile (1)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
- dalvik.system: 1
verify: 0 of 20013 app methods have code the JVM cannot map
autostub: 1 classes generated (2 overrides inherited from the runtime), 3 members added, 0 filled in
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
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable @layout/rounded_border (not in the build)

## Exploring (taps on the app's screens)
- tap 'Select Table' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 27 views measured
- one-view relayout: 0.02 ms, 9 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 0.8 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)
- GL context ES 2
- GL surface in GLFieldView (depth 16, stencil 0)

## Log (last 200 lines)
```
droid: start com.dozingcatsoftware.bouncy density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/BouncyActivity: os.arch: aarch64
I/BouncyActivity: API level: 34
I/BouncyActivity: Target frame rate: 60.6
droid-missing: drawable @layout/rounded_border (not in the build)
V/VPSoundPool: initSounds
V/VPSoundPool: loadSounds start
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/audio/bumper/dinga1.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/audio/bumper/dingc1.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/audio/bumper/dingc2.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/audio/bumper/dingd1.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/audio/bumper/dinge1.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/audio/bumper/dingg1.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/audio/misc/andBounce2.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/audio/misc/flipper1.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/audio/misc/message2.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/audio/misc/startup1.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/audio/misc/rolloverE.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/drumbassloop.ogg
droid: SurfaceView 0x0 attached, 0 callbacks: surface not yet
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/androidpad.ogg
V/VPSoundPool: loadSounds finished
droid: SurfaceView 1170x2121 attached, 1 callbacks: surface created
audio: can't read /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/drumbassloop.ogg: java.io.IOException: Failed to instantiate extractor.
audio: can't read /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/androidpad.ogg: java.io.IOException: Failed to instantiate extractor.

## Not covered yet: Android parts the app called while running (calls)
- drawable @layout/rounded_border (not in the build) (2)
