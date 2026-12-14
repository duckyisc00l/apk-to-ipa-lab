SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- system service location
- system service sensor

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service location
droid-missing: system service sensor
droid-crash: start net.sourceforge.opencamera.MainActivity: java.lang.NullPointerException: Cannot invoke "android.hardware.SensorManager.getDefaultSensor(int)" because "<local1>" is null
	at net.sourceforge.opencamera.GyroSensor.<init>(Unknown Source)
	at net.sourceforge.opencamera.MyApplicationInterface.<init>(Unknown Source)
	at net.sourceforge.opencamera.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$7.run(Droid.java:141)
	at lab.droid.Droid.guard(Droid.java:247)
	at lab.droid.Droid.launch(Droid.java:128)
	at lab.droid.Droid.start(Droid.java:65)
	at lab.droid.headless.Main.main(Main.java:23)

D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
```
