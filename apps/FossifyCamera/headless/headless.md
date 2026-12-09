SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.media.SoundPool$Builder.<init>
- android.media.SoundPool$Builder.setMaxStreams()
- android.media.SoundPool$Builder.setAudioAttributes()
- android.media.SoundPool$Builder.build()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 5 views measured
- one-view relayout: 0.04 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.camera density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
droid-missing: android.media.SoundPool$Builder.<init>
droid-missing: android.media.SoundPool$Builder.setMaxStreams()
droid-missing: android.media.SoundPool$Builder.setAudioAttributes()
droid-missing: android.media.SoundPool$Builder.build()
droid-crash: start org.fossify.camera.activities.MainActivity: java.lang.NullPointerException
	at b6.m.<init>(Unknown Source)
	at V1.y.<init>(Unknown Source)
	at org.fossify.camera.activities.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at b.i.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivity(Activity.java:235)
	at g6.h.a(Unknown Source)
	at Z.e.T(Unknown Source)
	at org.fossify.camera.activities.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for org.fossify.camera
```
