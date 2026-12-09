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
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.torproject.torbrowser density 3.0 screen 1170x2289
W/FirebaseApp: Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.
I/FirebaseInitProvider: FirebaseApp initialization unsuccessful
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/glean/GleanCrashReporterService: No crashes to record, or file not found.
I/glean/Glean: Registering pings for org.mozilla.appservices.errorsupport.GleanMetrics.Pings
droid-crash: Application.onCreate: java.lang.IllegalArgumentException: Crash handler service must run in a separate process
	at org.mozilla.geckoview.GeckoRuntime.init(Unknown Source)
	at org.mozilla.geckoview.GeckoRuntime.create(Unknown Source)
	at org.mozilla.fenix.gecko.GeckoProvider.createRuntime(Unknown Source)
	at androidx.work.impl.WorkManagerImpl$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Core.getGeckoRuntime(Unknown Source)
	at org.mozilla.fenix.components.Core$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Core.getEngine(Unknown Source)
	at org.mozilla.fenix.FenixApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start org.mozilla.fenix.HomeActivity: java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed
	at org.mozilla.geckoview.GeckoRuntime.<init>(Unknown Source)
	at org.mozilla.geckoview.GeckoRuntime.create(Unknown Source)
	at org.mozilla.fenix.gecko.GeckoProvider.createRuntime(Unknown Source)
	at androidx.work.impl.WorkManagerImpl$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Core.getGeckoRuntime(Unknown Source)
	at org.mozilla.fenix.components.Core$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Core.getEngine(Unknown Source)
	at org.mozilla.fenix.perf.StrictModeManager.allowViolation(Unknown Source)
	at org.mozilla.fenix.HomeActivity.attachBaseContext(Unknown Source)
	at android.app.Activity.attach(Activity.java:38)
	at lab.droid.Droid$9.run(Droid.java:144)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

```
