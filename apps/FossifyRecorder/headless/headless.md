SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.provider.DocumentsContract.buildTreeDocumentUri()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 21 views measured
- one-view relayout: 0.22 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.voicerecorder density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.provider.DocumentsContract.buildTreeDocumentUri()
droid-crash: start org.fossify.voicerecorder.activities.MainActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local0>" is null
	at y40.d(Unknown Source)
	at y40.l(Unknown Source)
	at k90.o(Unknown Source)
	at of1.invoke(Unknown Source)
	at bn.G(Unknown Source)
	at org.fossify.voicerecorder.activities.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at xy.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivity(Activity.java:235)
	at k3.invoke(Unknown Source)
	at dw2.k0(Unknown Source)
	at org.fossify.voicerecorder.activities.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for org.fossify.voicerecorder
```
