SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- system service location
- android.app.Activity.setRecentsScreenshotEnabled()
- android.speech.tts.TextToSpeech.<init>

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service location
droid-missing: android.app.Activity.setRecentsScreenshotEnabled()
droid-missing: android.speech.tts.TextToSpeech.<init>
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/mybeep.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/mybeep_hi.ogg
av: camera 0 opened (test pattern)
camera: camera 0 (test pattern) opened (old camera API)
av: video writer /tmp/probe.mp4 30 fps, turned 0
camera: preview 1440x1080 on screen
av: surface 0 shows 1440x1080
camera: preview 1440x1080 on screen
camera: preview 1440x1080 on screen
av: surface 0 showed 1 frames
av: surface 0 showed 30 frames
D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
```
