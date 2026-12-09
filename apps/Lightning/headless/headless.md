SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- system service android.app.DownloadManager

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 5 views measured
- one-view relayout: 0.05 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start acr.browser.lightning density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: system service android.app.DownloadManager
droid-crash: start acr.browser.lightning.MainActivity: i.c
	at acr.browser.lightning.y.e.i(Unknown Source)
	at acr.browser.lightning.y.q.get(Unknown Source)
	at acr.browser.lightning.a0.f.get(Unknown Source)
	at e.c.a.get(Unknown Source)
	at acr.browser.lightning.z.f0.get(Unknown Source)
	at e.c.d.get(Unknown Source)
	at acr.browser.lightning.y.c0.a(Unknown Source)
	at acr.browser.lightning.browser.activity.BrowserActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

```
