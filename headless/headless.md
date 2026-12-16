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
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 5 views measured

## Notes (system actions)
- GL context ES 2
- GL surface in GLSurfaceView20 (depth 16, stencil 0)

## Log (last 200 lines)
```
droid: start com.agateau.tinywheels.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/AndroidInput: sensor listener setup
W/GL2JNIView: creating OpenGL ES 2.0 context
headless: GL context ES 2
W/GL2JNIView: Returning a GLES 2 context
headless: GL surface in GLSurfaceView20 (depth 16, stencil 0)
I/AndroidGraphics: OGL renderer: Headless GL
I/AndroidGraphics: OGL vendor: Lab
I/AndroidGraphics: OGL version: OpenGL ES 3.0 Headless
I/AndroidGraphics: OGL extensions: 
I/AndroidGraphics: framebuffer: (8, 8, 8, 0)
I/AndroidGraphics: depthbuffer: (16)
I/AndroidGraphics: stencilbuffer: (0)
I/AndroidGraphics: samples: (0)
I/AndroidGraphics: coverage sampling: (false)
I/AndroidGraphics: Managed meshes/app: { }
I/AndroidGraphics: Managed textures/app: { }
I/AndroidGraphics: Managed cubemap/app: { }
I/AndroidGraphics: Managed shaders/app: { }
I/AndroidGraphics: Managed buffers/app: { }
I/PwGame.logStartup: -------------------------------------------
I/PwGame.logStartup: Pixel Wheels: version='1.0.1'
I/PwGame.logStartup: Java: vendor='Eclipse Adoptium' version='17.0.21.1'
I/PwGame.logStartup: OS: name='Linux' version='7.0.0-1020-azure' arch='amd64'
I/PwGame.logStartup: Android: version='14' sdk='34'
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/loop_1_0.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/loop_2_0.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/loop_3_0.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/loop_4_0.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/loop_5_0.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/drifting.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/bonus.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/explosion.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/shoot.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/impact.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/turbo.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/impact.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/helicopter.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/missile.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/countdown1.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/countdown2.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/splash.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/points-increase.wav
I/GameConfig.setupInputHandlers: 
I/Controllers: added manager for application, 1 managers active
I/GameConfig.setupInputHandlers: P1: no predefined config, or predefined config not available. Looking for a fallback.
I/GameConfig.setupInputHandlers: P1: using pie (PieTouchInputHandler@70196595)
I/GameConfig.setupInputHandlers: P2: no predefined config, or predefined config not available. Looking for a fallback.
I/GameConfig.setupInputHandlers: P2: using sides (SidesTouchInputHandler@31ef53bf)
I/GameConfig.setupInputHandlers: P3: no predefined config, or predefined config not available. Looking for a fallback.
I/GameConfig.setupInputHandlers: P3: using keyboard (KeyboardInputHandler@42ba5100)
I/GameConfig.setupInputHandlers: P4: no predefined config, or predefined config not available. Looking for a fallback.
I/GameConfig.setupInputHandlers: P4: using keyboard (KeyboardInputHandler@10f8d681)
I/PwGame.loadTranslations: Loading translations for language 'en'
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/musics/menu.mp3
I/ScreenStack.setScreen: screen=MainMenuScreen
headless: GL frame 1 (79 GL calls so far)
headless: GL frame 60 (3678 GL calls so far)
D/ProfileInstaller: Installing profile for com.agateau.tinywheels.android
```
