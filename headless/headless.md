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
- system service display

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service location
droid-missing: android.app.Activity.setRecentsScreenshotEnabled()
droid-missing: android.speech.tts.TextToSpeech.<init>
droid-missing: system service display
droid-crash: start net.sourceforge.opencamera.MainActivity: java.lang.NullPointerException: Cannot invoke "android.hardware.display.DisplayManager.registerDisplayListener(android.hardware.display.DisplayManager$DisplayListener, android.os.Handler)" because the return value of "net.sourceforge.opencamera.MainActivity.getSystemService(String)" is null
	at net.sourceforge.opencamera.MainActivity.registerDisplayListener(Unknown Source)
	at net.sourceforge.opencamera.MainActivity.onResume(Unknown Source)
	at android.app.Activity.performResume(Activity.java:99)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$7.run(Droid.java:142)
	at lab.droid.Droid.guard(Droid.java:248)
	at lab.droid.Droid.launch(Droid.java:129)
	at lab.droid.Droid.start(Droid.java:65)
	at lab.droid.headless.Main.main(Main.java:23)

D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
```
