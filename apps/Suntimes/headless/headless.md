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
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.forrestguice.suntimeswidget density 3.0 screen 1170x2289
I/TIME4A: Starting Time4A (v4.8-2021a published on 2021-03-27)
I/TIME4A: Main-Thread consumed in ms: 38
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start com.forrestguice.suntimeswidget.WelcomeActivity: java.lang.NullPointerException: Cannot invoke "android.net.Uri.toString()" because "android.provider.CalendarContract$Events.CONTENT_URI" is null
	at com.forrestguice.suntimeswidget.settings.WidgetActions$SuntimesAction.toContentValues(Unknown Source)
	at com.forrestguice.suntimeswidget.settings.WidgetActions$SuntimesAction.initDefaults(Unknown Source)
	at com.forrestguice.suntimeswidget.settings.WidgetActions.initDefaults(Unknown Source)
	at com.forrestguice.suntimeswidget.settings.WidgetSettings.initDefaults(Unknown Source)
	at com.forrestguice.suntimeswidget.WelcomeActivity.attachBaseContext(Unknown Source)
	at android.app.Activity.attach(Activity.java:38)
	at lab.droid.Droid$9.run(Droid.java:144)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at androidx.activity.ComponentActivity.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivityForResult(Activity.java:238)
	at androidx.activity.ComponentActivity.startActivityForResult(Unknown Source)
	at androidx.core.app.ActivityCompat$$ExternalSyntheticApiModelOutline3.m(Unknown Source)
	at androidx.core.app.ActivityCompat.startActivityForResult(Unknown Source)
	at androidx.activity.ComponentActivity$2.onLaunch(Unknown Source)
	at androidx.activity.result.ActivityResultRegistry$2.launch(Unknown Source)
	at androidx.activity.result.ActivityResultLauncher.launch(Unknown Source)
	at com.forrestguice.support.app.ActivityResultLaunchHelper$2.launch(Unknown Source)
	at com.forrestguice.suntimeswidget.SuntimesLaunchActivity.showWelcome(Unknown Source)
	at com.forrestguice.suntimeswidget.SuntimesLaunchActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
