SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
STOPPED: signal 11 at libmozglue.so+0x95c78 (putenv+0x104), address (nil)

## Missing Android features hit
- android.system.Os.socketpair()
- android.system.Os.setsockoptInt()

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-aarch64/libjnidispatch.so) not found in resource path ([file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/rt-headless/, file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/app.j
- droid-crash: native code stopped: signal 11 at libmozglue.so+0x95c78 (putenv+0x104), address (nil)

## Exploring (taps on the app's screens)
- tap 'Welcome to Firefox Focus' -> the screen changed
- tap 'Fast. Private. No distractions' -> nothing changed
- tap 'Firefox cares about your priva' -> nothing changed
- tap 'Continue' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 11 views measured
- one-view relayout: 0.04 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 6.5 ms, worst 8.2 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.mozilla.focus density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/glean/GleanCrashReporterService: No crashes to record, or file not found.
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-aarch64/libjnidispatch.so) not found in resource path ([file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/rt-headless/, file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/app.jar])
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.init_rust_components.Init_rust_componentsKt.initialize(Unknown Source)
	at mozilla.appservices.RustComponentsInitializer.init(Unknown Source)
	at org.mozilla.focus.FocusApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.boot(Droid.java:140)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:66)

droid-missing: android.system.Os.socketpair()
droid-missing: android.system.Os.setsockoptInt()
E/GeckoCrashHelper: Could not create the crash helper pipes: java.io.IOException: dup: unknown descriptor
E/GeckoRuntime: Could not create the crash reporter IPC pipes
E/ApplicationScope: Unhandled error: Could not initialize class com.sun.jna.Native
java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
	at com.sun.jna.Structure.setAlignType(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at mozilla.telemetry.glean.internal.UniffiRustCallStatus.<init>(Unknown Source)
	at mozilla.telemetry.glean.internal.LabeledCounter.<init>(Unknown Source)
	at mozilla.telemetry.glean.private.LabeledCounter.<init>(Unknown Source)
	at mozilla.telemetry.glean.private.LabeledMetricType.<init>(Unknown Source)
	at org.mozilla.focus.GleanMetrics.PerfStartup.a(Unknown Source)
	at xe.invoke(Unknown Source)
	at fz7.getValue(Unknown Source)
	at org.mozilla.focus.GleanMetrics.PerfStartup.getStartupType(Unknown Source)
	at org.mozilla.focus.telemetry.startuptelemetry.StartupTypeTelemetry$recordStartupTelemetry$1.invokeSuspend(Unknown Source)
	at w40.resumeWith(Unknown Source)
	at j42.run(Unknown Source)
	at ih4$a.run(Unknown Source)
	at q28.run(Unknown Source)
	at ei1$a.run(Unknown Source)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-aarch64/libjnidispatch.so) not found in resource path ([file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/rt-headless/, file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/app.jar]) [in thread "main"]
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.init_rust_components.Init_rust_componentsKt.initialize(Unknown Source)
	at mozilla.appservices.RustComponentsInitializer.init(Unknown Source)
	at org.mozilla.focus.FocusApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.boot(Droid.java:140)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:66)

droid-crash: native code stopped: signal 11 at libmozglue.so+0x95c78 (putenv+0x104), address (nil)
```
