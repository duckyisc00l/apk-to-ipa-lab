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
droid: SurfaceView 1170x2121 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2121 attached, 1 callbacks: surface created
headless: GL context ES 2
headless: GL surface in GLFieldView (depth 16, stencil 0)
headless: GL frame 1 (19 GL calls so far)
```
