SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.system.Os.socketpair()
- android.system.Os.setsockoptInt()
- android.widget.TextView.getCurrentHintTextColor()
- android.view.View.setScrollCaptureCallback()
- android.view.View.setScrollCaptureHint()
- android.net.InetAddresses.isNumericAddress()

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/wide/FirefoxFocus/out/work/app.jar)
- droid-crash: uncaught on Gecko: java.lang.ClassCastException: class jdk.internal.loader.ClassLoaders$AppClassLoader cannot be cast to class dalvik.system.BaseDexClassLoader (jdk.internal.loader.ClassLoaders$AppClassLoader is in module java.base of loader 'bootstrap'; dalvik.system.BaseDexClassLoader

## Exploring (taps on the app's screens)
- tap 'Welcome to Firefox Focus' -> the screen changed
- tap 'Fast. Private. No distractions' -> nothing changed
- tap 'Firefox cares about your priva' -> opened CustomTabActivity
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.09 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 16.2 ms, worst 179.7 ms over 3 taps
- frame rate after taps: 58.7 fps (6 of 270 frames dropped)

## Notes (system actions)
- notify Sorry. Firefox Focus had a problem and crashed.: 

## Log (last 200 lines)
```
droid: start org.mozilla.focus density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/glean/GleanCrashReporterService: No crashes to record, or file not found.
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/wide/FirefoxFocus/out/work/app.jar)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.init_rust_components.Init_rust_componentsKt.initialize(Unknown Source)
	at mozilla.appservices.RustComponentsInitializer.init(Unknown Source)
	at org.mozilla.focus.FocusApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid-missing: android.system.Os.socketpair()
droid-missing: android.system.Os.setsockoptInt()
E/GeckoCrashHelper: Could not create the crash helper pipes: java.io.IOException: dup: unknown descriptor
E/GeckoRuntime: Could not create the crash reporter IPC pipes
E/ExceptionHandler: Uncaught exception handled: 
java.lang.ClassCastException: class jdk.internal.loader.ClassLoaders$AppClassLoader cannot be cast to class dalvik.system.BaseDexClassLoader (jdk.internal.loader.ClassLoaders$AppClassLoader is in module java.base of loader 'bootstrap'; dalvik.system.BaseDexClassLoader is in unnamed module of loader 'app')
	at org.mozilla.gecko.mozglue.GeckoLoader.b(Unknown Source)
	at org.mozilla.gecko.mozglue.GeckoLoader.a(Unknown Source)
	at org.mozilla.gecko.mozglue.GeckoLoader.e(Unknown Source)
	at org.mozilla.gecko.GeckoThread.run(Unknown Source)

I/mozac/CrashReporter: Received crash: UncaughtExceptionCrash(timestamp=1797945215417, throwable=java.lang.ClassCastException: class jdk.internal.loader.ClassLoaders$AppClassLoader cannot be cast to class dalvik.system.BaseDexClassLoader (jdk.internal.loader.ClassLoaders$AppClassLoader is in module java.base of loader 'bootstrap'; dalvik.system.BaseDexClassLoader is in unnamed module of loader 'app'), breadcrumbs=[], runtimeTags={}, uuid=d15d7218-d354-40d0-a654-fd6679ddd91c)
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
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/wide/FirefoxFocus/out/work/app.jar) [in thread "main"]
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.init_rust_components.Init_rust_componentsKt.initialize(Unknown Source)
	at mozilla.appservices.RustComponentsInitializer.init(Unknown Source)
	at org.mozilla.focus.FocusApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

I/mozac/CrashReporter: Showing notification
headless: notification Sorry. Firefox Focus had a problem and crashed. / 
droid-crash: uncaught on Gecko: java.lang.ClassCastException: class jdk.internal.loader.ClassLoaders$AppClassLoader cannot be cast to class dalvik.system.BaseDexClassLoader (jdk.internal.loader.ClassLoaders$AppClassLoader is in module java.base of loader 'bootstrap'; dalvik.system.BaseDexClassLoader is in unnamed module of loader 'app')
	at org.mozilla.gecko.mozglue.GeckoLoader.b(Unknown Source)
	at org.mozilla.gecko.mozglue.GeckoLoader.a(Unknown Source)
	at org.mozilla.gecko.mozglue.GeckoLoader.e(Unknown Source)
	at org.mozilla.gecko.GeckoThread.run(Unknown Source)

droid: killProcess ignored (iPhone apps can't quit themselves)
E/crash/NativeCrashTools: failed to load crashtools native library: java.lang.UnsatisfiedLinkError: no crashtools in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
I/mozac/CrashReporter: Crash report submitted to 1 telemetry services
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_mozilla_focus_searchwidget_SearchWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 88 ms
droid: widget org_mozilla_focus_searchwidget_SearchWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 32 ms
droid: widget org_mozilla_focus_searchwidget_SearchWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 45 ms
D/CreateEngineSessionMiddleware: Request to create engine session for tab ab279b58-191c-47cc-82ba-5486980b568d
droid-missing: android.widget.TextView.getCurrentHintTextColor()
W/GeckoViewActivityContextDelegate: A non-activity context was set.
D/TemporaryDownloadFeature: Deleting previous cache of shared files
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
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/wide/FirefoxFocus/out/work/app.jar) [in thread "main"]
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.init_rust_components.Init_rust_componentsKt.initialize(Unknown Source)
	at mozilla.appservices.RustComponentsInitializer.init(Unknown Source)
	at org.mozilla.focus.FocusApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid-missing: android.view.View.setScrollCaptureCallback()
droid-missing: android.view.View.setScrollCaptureHint()
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2121 attached, 1 callbacks: surface created
D/CreateEngineSessionMiddleware: Created engine session for tab ab279b58-191c-47cc-82ba-5486980b568d
droid-missing: android.net.InetAddresses.isNumericAddress()
droid-toast: Tab’s browsing history has been erased.
droid: SurfaceView 1170x2121 not attached, 1 callbacks: surface not yet
W/GeckoViewActivityContextDelegate: Activity context is null.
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
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/FirefoxFocus/out/work/rt-headless:/tmp/wide/FirefoxFocus/out/work/app.jar) [in thread "main"]
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.init_rust_components.Init_rust_componentsKt.initialize(Unknown Source)
	at mozilla.appservices.RustComponentsInitializer.init(Unknown Source)
	at org.mozilla.focus.FocusApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

```
