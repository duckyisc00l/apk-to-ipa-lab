SUMMARY: FAIL (app errors logged)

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
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.amaze.filemanager density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 has multidex support
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
I/ACRA: ACRA is enabled for com.amaze.filemanager, initializing...
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.NoSuchMethodError: 'void org.slf4j.MDC.applyOptions(android.content.Context, com.bumptech.glide.GlideBuilder)'
	at com.bumptech.glide.Glide.initializeGlide(Unknown Source)
	at com.bumptech.glide.Glide.get(Unknown Source)
	at com.amaze.filemanager.application.GlideApplication.onCreate(Unknown Source)
	at com.amaze.filemanager.application.AppConfig.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start com.amaze.filemanager.ui.activities.MainActivity: java.lang.NullPointerException: Cannot invoke "androidx.cardview.widget.CardView$1.getAppTheme()" because "android.app.Activity.getApplication().utilsProvider" is null
	at com.amaze.filemanager.ui.activities.superclasses.ThemedActivity.getAppTheme(Unknown Source)
	at com.amaze.filemanager.ui.activities.superclasses.ThemedActivity.onCreate(Unknown Source)
	at com.amaze.filemanager.ui.activities.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for com.amaze.filemanager
```
