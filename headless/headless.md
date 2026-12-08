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
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.lucanlm.antimine density 3.0 screen 1170x2289
droid: application class dev.lucasnlm.antimine.MainApplication failed: java.lang.ExceptionInInitializerError
W/AppLocalesStorageHelper: Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file
droid-crash: start dev.lucasnlm.antimine.main.MainActivity: java.lang.IllegalStateException: KoinApplication has not been started
	at t5.c.q(Unknown Source)
	at dev.lucasnlm.antimine.ui.ext.ThemedActivity$special$$inlined$inject$default$1.b(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at dev.lucasnlm.antimine.ui.ext.ThemedActivity$usingTheme$2.b(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at dev.lucasnlm.antimine.ui.ext.a.s(Unknown Source)
	at dev.lucasnlm.antimine.ui.ext.a.onCreate(Unknown Source)
	at dev.lucasnlm.antimine.main.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$7.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:223)
	at lab.droid.Droid.launch(Droid.java:127)
	at lab.droid.Droid.start(Droid.java:64)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for dev.lucanlm.antimine
```
