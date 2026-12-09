# Android-lite: InnerTune

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 7479 classes
ctorfix: 202 interface-method calls fixed in 105 classes
ctorfix: 11 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 1392 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 356 with too small a max stack
ctorfix: 1397 constructors put back in 1376 classes
app classes: 7610 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 20 missing methods rewritten, 3 without helper, 8 classes absent from the rt
java resources: 114 files from the APK added to app.jar
coverage: 97.9% (18318 of 18708 framework uses), 62 missing classes, 134 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.widget.Magnifier (10)
- android.service.media.MediaBrowserService (8)
- android.widget.Magnifier$Builder (7)
- android.hardware.display.DisplayManager (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.system.Os (5)
- android.app.AppOpsManager (4)
- android.graphics.SurfaceTexture (4)
- android.media.audiofx.AudioEffect (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.security.NetworkSecurityPolicy (4)
- android.system.OsConstants (4)
- android.view.inputmethod.BaseInputConnection (4)
- android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint (3)
- android.media.MediaDrm$KeyRequest (3)
autostub: 98 classes generated (88 overrides inherited from the runtime), 137 members added

## Linux test run (headless Android-lite)
exit 0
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
droid: start com.zionhuang.music density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.NoSuchMethodError: 'D6.a org.slf4j.ILoggerFactory.f(java.lang.String)'
	at D6.b.d(Unknown Source)
	at T4.h.<clinit>(Unknown Source)
	at X3.a.c(Unknown Source)
	at D4.c.b(Unknown Source)
	at X3.D.<clinit>(Unknown Source)
	at com.zionhuang.music.App.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start com.zionhuang.music.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class X3.D
	at q4.f.<init>(Unknown Source)
	at i4.q.get(Unknown Source)
	at M4.a.get(Unknown Source)
	at i4.u.a(Unknown Source)
	at d.l.onCreate(Unknown Source)
	at com.zionhuang.music.MainActivity.l(Unknown Source)
	at com.zionhuang.music.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.NoSuchMethodError: 'D6.a org.slf4j.ILoggerFactory.f(java.lang.String)' [in thread "main"]
	at D6.b.d(Unknown Source)
	at T4.h.<clinit>(Unknown Source)
	at X3.a.c(Unknown Source)
	at D4.c.b(Unknown Source)
	at X3.D.<clinit>(Unknown Source)
	at com.zionhuang.music.App.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	... 1 more

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.zionhuang.music.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class X3.D (2)
- Application.onCreate: java.lang.NoSuchMethodError: 'D6.a org.slf4j.ILoggerFactory.f(java.lang.String)' (2)
