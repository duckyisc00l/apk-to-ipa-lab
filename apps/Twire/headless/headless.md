SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 23 views measured
- one-view relayout: 0.05 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.perflyst.twire density 3.0 screen 1170x2289
D/Sentry: io.sentry.auto-init read: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Sentry: Unable to get the frame timestamp from the choreographer: 
java.lang.NoSuchFieldException: mLastFrameTimeNanos
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at io.sentry.android.core.internal.util.SentryFrameMetricsCollector.<init>(Unknown Source)
	at io.sentry.android.core.internal.util.SentryFrameMetricsCollector.<init>(Unknown Source)
	at io.sentry.android.core.AndroidOptionsInitializer.loadDefaultAndMetadataOptions(Unknown Source)
	at io.sentry.android.core.SentryAndroid.$r8$lambda$u9xsdYYlOSkKyF7dlRFyeBgNhY4(Unknown Source)
	at io.sentry.android.core.SentryAndroid$$ExternalSyntheticLambda2.configure(Unknown Source)
	at io.sentry.Sentry.applyOptionsConfiguration(Unknown Source)
	at io.sentry.Sentry.init(Unknown Source)
	at io.sentry.android.core.SentryAndroid.init(Unknown Source)
	at io.sentry.android.core.SentryAndroid.init(Unknown Source)
	at com.perflyst.twire.TwireApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:144)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.boot(Droid.java:144)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:70)

D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for com.perflyst.twire
```
