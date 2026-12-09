SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.app.Activity.setRecentsScreenshotEnabled()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 10 views measured
- one-view relayout: 0.20 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.mozilla.focus density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/glean/GleanCrashReporterService: No crashes to record, or file not found.
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.jar:/tmp/slf4j-api-2.0.16.jar:/tmp/wide/FirefoxFocus/out/work/app.jar)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.init_rust_components.Init_rust_componentsKt.initialize(Unknown Source)
	at mozilla.appservices.RustComponentsInitializer.init(Unknown Source)
	at org.mozilla.focus.FocusApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.app.Activity.setRecentsScreenshotEnabled()
droid-crash: start org.mozilla.focus.activity.MainActivity: java.lang.IllegalArgumentException: Crash handler service must run in a separate process
	at org.mozilla.geckoview.GeckoRuntime.init(Unknown Source)
	at org.mozilla.geckoview.GeckoRuntime.create(Unknown Source)
	at org.mozilla.focus.components.EngineProvider.getOrCreateRuntime$app$default(Unknown Source)
	at oz0.invoke(Unknown Source)
	at px7.getValue(Unknown Source)
	at org.mozilla.focus.Components.getClient(Unknown Source)
	at a01.invoke(Unknown Source)
	at px7.getValue(Unknown Source)
	at org.mozilla.focus.Components.a(Unknown Source)
	at b01.invoke(Unknown Source)
	at px7.getValue(Unknown Source)
	at org.mozilla.focus.Components.getStore(Unknown Source)
	at org.mozilla.focus.activity.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: onPreDraw: java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed
	at bs2.b(Unknown Source)
	at org.mozilla.geckoview.GeckoRuntime.<init>(Unknown Source)
	at org.mozilla.geckoview.GeckoRuntime.create(Unknown Source)
	at org.mozilla.focus.components.EngineProvider.getOrCreateRuntime$app$default(Unknown Source)
	at oz0.invoke(Unknown Source)
	at px7.getValue(Unknown Source)
	at org.mozilla.focus.Components.getClient(Unknown Source)
	at a01.invoke(Unknown Source)
	at px7.getValue(Unknown Source)
	at org.mozilla.focus.Components.a(Unknown Source)
	at b01.invoke(Unknown Source)
	at px7.getValue(Unknown Source)
	at org.mozilla.focus.Components.getStore(Unknown Source)
	at org.mozilla.focus.searchwidget.ExternalIntentNavigation.handleAppNavigation(Unknown Source)
	at org.mozilla.focus.activity.MainActivity$setSplashScreenPreDrawListener$2.onPreDraw(Unknown Source)
	at android.view.ViewTreeObserver$2.run(ViewTreeObserver.java:49)
	at lab.droid.Droid.guard(Droid.java:270)
	at android.view.ViewTreeObserver.dispatchOnPreDraw(ViewTreeObserver.java:49)
	at android.view.ViewTreeObserver.lab$afterLayout(ViewTreeObserver.java:56)
	at lab.droid.Droid.layoutNow0(Droid.java:261)
	at lab.droid.Droid.layoutNow(Droid.java:241)
	at lab.droid.headless.Main.smoothness(Main.java:111)
	at lab.droid.headless.Main.main(Main.java:54)

droid-crash: onPreDraw (again, x2): java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed
droid-crash: onPreDraw (again, x3): java.lang.IllegalStateException: Only one GeckoRuntime instance is allowed
```
