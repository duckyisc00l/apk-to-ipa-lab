SUMMARY: FAIL (app errors logged)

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
- android.media.SoundPool$Builder.<init>
- android.media.SoundPool$Builder.setMaxStreams()
- android.media.SoundPool$Builder.setAudioAttributes()
- android.media.SoundPool$Builder.build()
- android.view.OrientationEventListener.<init>
- android.view.OrientationEventListener.enable()
- android.media.CamcorderProfile.hasProfile()
- android.app.KeyguardManager.inKeyguardRestrictedInputMode()

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service location
droid-missing: android.app.Activity.setRecentsScreenshotEnabled()
droid-missing: android.speech.tts.TextToSpeech.<init>
droid-missing: android.media.SoundPool$Builder.<init>
droid-missing: android.media.SoundPool$Builder.setMaxStreams()
droid-missing: android.media.SoundPool$Builder.setAudioAttributes()
droid-missing: android.media.SoundPool$Builder.build()
av: camera 0 opened (test pattern)
camera: camera 0 (test pattern) opened (old camera API)
droid-missing: android.view.OrientationEventListener.<init>
droid-missing: android.view.OrientationEventListener.enable()
droid-missing: android.media.CamcorderProfile.hasProfile()
E/Preview: no video qualities found
camera: preview 1440x1080 on screen
av: surface 0 shows 1440x1080
camera: preview 1440x1080 on screen
camera: preview 1440x1080 on screen
av: surface 0 showed 1 frames
droid-missing: android.app.KeyguardManager.inKeyguardRestrictedInputMode()
droid-crash: onDraw: java.lang.NullPointerException: Cannot invoke "android.content.Intent.getIntExtra(String, int)" because "<local33>" is null
	at net.sourceforge.opencamera.ui.DrawPreview.drawUI(Unknown Source)
	at net.sourceforge.opencamera.ui.DrawPreview.onDrawPreview(Unknown Source)
	at net.sourceforge.opencamera.MyApplicationInterface.onDrawPreview(Unknown Source)
	at net.sourceforge.opencamera.preview.Preview.draw(Unknown Source)
	at net.sourceforge.opencamera.preview.camerasurface.MySurfaceView.onDraw(Unknown Source)
	at android.view.View.draw(View.java:625)
	at android.view.SurfaceView.draw(SurfaceView.java:84)
	at android.view.View$13.run(View.java:642)
	at lab.droid.Droid.guard(Droid.java:248)
	at android.view.View.lab$drawNative(View.java:642)
	at lab.droid.headless.HNode.paint(HNode.java:45)
	at lab.droid.headless.HNode.paint(HNode.java:49)
	at lab.droid.headless.HNode.paint(HNode.java:49)
	at lab.droid.headless.HNode.paint(HNode.java:49)
	at lab.droid.headless.HNode.paint(HNode.java:49)
	at lab.droid.headless.HNode.paint(HNode.java:49)
	at lab.droid.headless.HNode.paint(HNode.java:49)
	at lab.droid.headless.HNode.paint(HNode.java:49)
	at lab.droid.headless.HNode.paint(HNode.java:49)
	at lab.droid.headless.HeadlessBackend.screenshot(HeadlessBackend.java:142)
	at lab.droid.headless.Main.main(Main.java:35)

av: surface 0 showed 30 frames
D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
droid-crash: onDraw (again, x2): java.lang.NullPointerException: Cannot invoke "android.content.Intent.getIntExtra(String, int)" because "<local33>" is null
```
